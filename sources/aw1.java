// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class aw1 implements stb, s97 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final /* synthetic */ cw1 G;
    public SparseIntArray e;
    public i14 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public Bitmap j;
    public Bitmap k;
    public Canvas m;
    public BitmapShader n;
    public BitmapShader o;
    public boolean p;
    public AnimatorSet r;
    public boolean s;
    public t77 t;
    public t77 u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final Matrix c = new Matrix();
    public SparseIntArray d = new SparseIntArray();
    public final Paint l = new Paint();
    public final Rect E = new Rect();
    public final Rect F = new Rect();
    public boolean q = wtb.I.o();

    public aw1(cw1 cw1Var) {
        int i;
        int i2;
        zub zubVar;
        this.G = cw1Var;
        if (p(false)) {
            i = ((e) cw1Var).currentAccount;
            rg2 e = rg2.e(i);
            long j = cw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            zub zubVar2 = (zub) longSparseArray.get(j);
            if (zubVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        zubVar = new zub(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        zubVar = new zub(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        zubVar = new zub(string, null);
                    }
                    zubVar2 = zubVar;
                    longSparseArray.put(j, zubVar2);
                }
                zubVar2 = null;
                longSparseArray.put(j, zubVar2);
            }
            this.f = e.g(zubVar2);
            i2 = ((e) cw1Var).currentAccount;
            TLRPC.WallPaper c = rg2.e(i2).c(cw1Var.l6);
            this.g = c;
            i14 i14Var = this.f;
            if (i14Var != null || c != null) {
                r(i14Var, c, false);
                pl.e3(new sc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            wtb.r1(true, true);
            return;
        }
        pl.e3(new sc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return wtb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? wtb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // stb
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? wtb.I.o() : this.q;
    }

    @Override // stb
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h == null || (bitmap = this.j) == null || (bitmapShader = this.n) == null) {
            wtb.q(f, f2, i, i2);
            return;
        }
        boolean z = this.p;
        Matrix matrix = this.c;
        if (z) {
            wtb.r(this.k, this.o, matrix, i, i2, f, f2);
        } else {
            wtb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
        }
    }

    @Override // stb
    public final ColorFilter d() {
        return wtb.v3;
    }

    @Override // stb
    public final Paint e(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override // stb
    public final boolean f() {
        return this.G.T7();
    }

    @Override // stb
    public final int g(int i) {
        return i(i);
    }

    @Override // stb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // stb
    public final boolean h() {
        return (this.h != null || this.s) ? this.n != null : wtb.b1();
    }

    @Override // stb
    public final int i(int i) {
        int indexOfKey;
        Integer y0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (y0 = wtb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return wtb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = wtb.im.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? wtb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // stb
    public final void j(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // stb
    public final int k(int i) {
        return a(i, false);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : wtb.s0();
    }

    public final void m() {
        Drawable t77Var;
        for (Map.Entry entry : wtb.dm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    t77Var = new t77(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    t77Var = new t77(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    t77Var = new t77(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    t77Var = new t77(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    t77Var = new t77(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    t77Var = new t77(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    t77Var = new t77(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    t77Var = new t77(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    t77Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (t77Var != null) {
                        int intValue = ((Integer) wtb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            wtb.A1(i(intValue), t77Var);
                            break;
                        }
                    }
                    break;
            }
            if (t77Var != null) {
                this.a.put((String) entry.getKey(), t77Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : wtb.fm.entrySet()) {
            Paint paint2 = (Paint) entry.getValue();
            if (paint2 instanceof TextPaint) {
                paint = new TextPaint();
                paint.setTextSize(paint2.getTextSize());
                paint.setTypeface(paint2.getTypeface());
            } else {
                paint = new Paint();
            }
            if ((paint2.getFlags() & 1) != 0) {
                paint.setFlags(1);
            }
            int intValue = ((Integer) wtb.gm.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(i(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0307  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(Drawable drawable) {
        float f;
        boolean z;
        float f2;
        Paint e;
        Paint e2;
        int width;
        int i;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        Drawable drawable2 = drawable;
        cw1 cw1Var = this.G;
        if (cw1Var.Ba != null) {
            return;
        }
        int i2 = pl.q(drawable2)[0];
        int a = a(wtb.cd, false);
        int i3 = wtb.yd;
        int a2 = a(i3, false);
        if (a != 0 && this.g == null) {
            i2 = a;
        }
        boolean T7 = cw1Var.T7();
        if (T7) {
            i2 = mo2.k(a(wtb.Ea, false), a(wtb.ua, false));
        }
        this.B = i2;
        if (drawable2 instanceof v92) {
            v92 v92Var = (v92) drawable2;
            f = v92Var.f == null ? v92Var.d : 0.0f;
            drawable2 = v92Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !T7 && ((drawable2 instanceof nl7) || (drawable2 instanceof BitmapDrawable)) && mka.o() != 0;
        this.C = z2;
        i14 i14Var = this.f;
        if (i14Var != null) {
            TLRPC.ChatTheme chatTheme = i14Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    if (tL_starGiftUnique != null && this.q) {
                        z = true;
                        this.D = z2;
                        if (z2) {
                            boolean z3 = drawable2 instanceof BitmapDrawable;
                            Rect rect = this.F;
                            f2 = 0.0f;
                            Rect rect2 = this.E;
                            if (z3) {
                                Bitmap bitmap = ((BitmapDrawable) drawable2).getBitmap();
                                if (bitmap.getWidth() > bitmap.getHeight()) {
                                    i = (int) (bitmap.getHeight() * (40.0f / bitmap.getWidth()));
                                    width = 40;
                                } else {
                                    width = (int) (bitmap.getWidth() * (40.0f / bitmap.getHeight()));
                                    i = 40;
                                }
                                this.j = Bitmap.createBitmap(width, i, Bitmap.Config.ARGB_8888);
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(bitmap, rect2, rect, (Paint) null);
                                Utilities.blurBitmap(this.j, 3);
                                this.m.drawColor(mo2.o(-16777216, (int) (f * 255.0f)));
                                Bitmap bitmap2 = this.j;
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                this.n = new BitmapShader(bitmap2, tileMode, tileMode);
                                this.k = Bitmap.createBitmap(this.j);
                                this.o = new BitmapShader(this.k, tileMode, tileMode);
                                if (Build.VERSION.SDK_INT >= 33) {
                                    this.n.setFilterMode(2);
                                    this.o.setFilterMode(2);
                                }
                                this.p = true;
                            } else {
                                this.j = Bitmap.createBitmap(60, 80, Bitmap.Config.ARGB_8888);
                                Bitmap bitmap3 = ((nl7) drawable2).h;
                                this.k = bitmap3;
                                if (z) {
                                    this.k = Bitmap.createBitmap(bitmap3);
                                    new Canvas(this.k).drawColor(-870178270);
                                }
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                                this.m.drawColor(mo2.o(-16777216, (int) (f * 255.0f)));
                                if (z) {
                                    this.m.drawColor(-870178270);
                                }
                                Bitmap bitmap4 = this.j;
                                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                                this.n = new BitmapShader(bitmap4, tileMode2, tileMode2);
                                this.o = new BitmapShader(this.k, tileMode2, tileMode2);
                                if (Build.VERSION.SDK_INT >= 33) {
                                    this.n.setFilterMode(2);
                                    this.o.setFilterMode(2);
                                }
                                this.p = true;
                            }
                        } else {
                            f2 = 0.0f;
                            this.j = null;
                            this.n = null;
                            this.k = null;
                            this.m = null;
                            this.p = false;
                        }
                        e = e("paintChatActionBackground");
                        Paint e3 = e("paintChatActionBackgroundSelected");
                        e2 = e("paintChatMessageBackgroundSelected");
                        HashMap hashMap = this.b;
                        if (e != null) {
                            Paint paint = (Paint) hashMap.get("paintChatActionBackgroundDarken");
                            if (paint == null) {
                                paint = new Paint(1);
                                hashMap.put("paintChatActionBackgroundDarken", paint);
                                paint.setColor(0);
                            }
                            if (this.C) {
                                ColorMatrix colorMatrix = new ColorMatrix();
                                if (drawable2 instanceof nl7) {
                                    if (((nl7) drawable2).s >= f2) {
                                        colorMatrix.setSaturation(1.6f);
                                        pl.n2(colorMatrix, this.q ? 0.97f : 0.92f);
                                        pl.h(colorMatrix, this.q ? 0.12f : -0.06f);
                                    } else {
                                        colorMatrix.setSaturation(1.1f);
                                        pl.n2(colorMatrix, this.q ? 0.4f : 0.8f);
                                        pl.h(colorMatrix, this.q ? 0.08f : -0.06f);
                                    }
                                } else {
                                    colorMatrix.setSaturation(1.6f);
                                    pl.n2(colorMatrix, this.q ? 0.9f : 0.84f);
                                    pl.h(colorMatrix, this.q ? 0.04f : 0.06f);
                                }
                                e.setAlpha(es7.d4);
                                e.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                e.setShader(this.o);
                                e.setFilterBitmap(true);
                                e3.setAlpha(es7.d4);
                                ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                                pl.i(colorMatrix2, 0.26f);
                                pl.n2(colorMatrix2, 0.92f);
                                e3.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
                                e3.setShader(this.o);
                                e3.setFilterBitmap(true);
                                paint.setAlpha(0);
                            } else {
                                e.setColorFilter(null);
                                e.setShader(null);
                                e3.setColorFilter(null);
                                e3.setShader(null);
                                paint.setAlpha(21);
                            }
                        }
                        if (e2 == null) {
                            e2 = new Paint(1);
                            hashMap.put("paintChatMessageBackgroundSelected", e2);
                        }
                        if (!this.D) {
                            if (a2 == 0) {
                                a2 = i(i3);
                            }
                            e2.setColor(a2);
                            e2.setColorFilter(null);
                            e2.setShader(null);
                            return;
                        }
                        ColorMatrix colorMatrix3 = new ColorMatrix();
                        pl.i(colorMatrix3, 2.5f);
                        pl.n2(colorMatrix3, 0.75f);
                        e2.setAlpha(64);
                        e2.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
                        e2.setShader(this.o);
                        e2.setFilterBitmap(true);
                        return;
                    }
                }
            }
            tL_starGiftUnique = null;
            if (tL_starGiftUnique != null) {
                z = true;
                this.D = z2;
                if (z2) {
                }
                e = e("paintChatActionBackground");
                Paint e32 = e("paintChatActionBackgroundSelected");
                e2 = e("paintChatMessageBackgroundSelected");
                HashMap hashMap2 = this.b;
                if (e != null) {
                }
                if (e2 == null) {
                }
                if (!this.D) {
                }
            }
        }
        z = false;
        this.D = z2;
        if (z2) {
        }
        e = e("paintChatActionBackground");
        Paint e322 = e("paintChatActionBackgroundSelected");
        e2 = e("paintChatMessageBackgroundSelected");
        HashMap hashMap22 = this.b;
        if (e != null) {
        }
        if (e2 == null) {
        }
        if (!this.D) {
        }
    }

    public final boolean p(boolean z) {
        TLRPC.User user;
        cw1 cw1Var = this.G;
        if (cw1Var.h != null) {
            return false;
        }
        if (z) {
            return (cw1Var.e != null || (user = cw1Var.f) == null || user.bot) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r8 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (android.text.TextUtils.equals(rg2.h(r15), rg2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(i14 i14Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        so5 so5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        so5 so5Var2;
        boolean equals;
        cw1 cw1Var = this.G;
        so5Var = ((e) cw1Var).parentLayout;
        if (so5Var == null || cw1Var.Ba != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.q;
        zub zubVar = i14Var != null ? i14Var.c : null;
        i14 i14Var2 = this.f;
        zub zubVar2 = i14Var2 != null ? i14Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!p(false)) {
                return;
            }
            if (zub.a(zubVar2, zubVar) && this.q == booleanValue) {
                vq3 vq3Var = rg2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(v92.e(wallPaper.settings), v92.e(wallPaper2.settings))) {
                            }
                        }
                    }
                    equals = false;
                }
                if (equals) {
                    return;
                }
            }
        }
        this.q = booleanValue;
        vtb B0 = booleanValue ? wtb.J : wtb.B0();
        ro5 ro5Var = new ro5(B0, B0.Z, B0.o(), !z);
        i14 i14Var3 = this.f;
        if (i14Var3 == null && this.g == null) {
            Drawable s0 = wtb.s0();
            this.C = s0 instanceof nl7;
            o(s0);
            this.v = this.C ? -1 : wtb.w0(null, wtb.Zc, false);
            this.w = this.C ? -1 : wtb.w0(null, wtb.ad, false);
            this.x = this.C ? -1 : wtb.w0(null, wtb.ad, false);
            this.y = this.C ? -1 : wtb.w0(null, wtb.bd, false);
        } else {
            if (this.C) {
                Drawable drawable = this.h;
                if (drawable instanceof nl7) {
                    Bitmap bitmap = ((nl7) drawable).h;
                    this.A = bitmap;
                    if (i14Var3 != null) {
                        TLRPC.ChatTheme chatTheme = i14Var3.d;
                        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                            TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                if (tL_starGiftUnique != null && this.q) {
                                    this.A = Bitmap.createBitmap(bitmap);
                                    new Canvas(this.A).drawColor(-870178270);
                                }
                            }
                        }
                        tL_starGiftUnique = null;
                        if (tL_starGiftUnique != null) {
                            this.A = Bitmap.createBitmap(bitmap);
                            new Canvas(this.A).drawColor(-870178270);
                        }
                    }
                }
            }
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                o(drawable2);
            }
        }
        this.z = this.B;
        this.v = this.C ? -1 : a(wtb.Zc, true);
        this.w = this.C ? -1 : a(wtb.ad, true);
        this.x = this.C ? -1 : a(wtb.ad, true);
        this.y = this.C ? -1 : a(wtb.bd, true);
        if (i14Var != null || wallPaper != null) {
            int i = pl.q(this.h)[0];
            m();
            n();
        }
        ro5Var.f = false;
        if (cw1Var.l6 < 0) {
            ro5Var.g = false;
        }
        ro5Var.h = new tg((Object) this, (Object) i14Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            ro5Var.k = new xv1(this);
            ro5Var.i = new uv1(this, b2);
            ro5Var.j = new uv1(this, b);
        } else {
            if (cw1Var.m1 != null) {
                cw1Var.Kc();
            }
            ro5Var.h.run();
        }
        ro5Var.e = true;
        ro5Var.m = this;
        ro5Var.l = (short) 250;
        so5Var2 = ((e) cw1Var).parentLayout;
        ((ActionBarLayout) so5Var2).e(ro5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(i14 i14Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        utb utbVar;
        SparseIntArray R0;
        int indexOfKey2;
        vtb vtbVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        vtb O0;
        int i4;
        vtb O02;
        i14 i14Var2 = i14Var;
        cw1 cw1Var = this.G;
        if (cw1Var.Ba != null) {
            return;
        }
        this.f = i14Var2;
        this.g = wallPaper;
        Drawable backgroundImage = cw1Var.fragmentView != null ? cw1Var.m1.getBackgroundImage() : null;
        nl7 nl7Var = backgroundImage instanceof nl7 ? (nl7) backgroundImage : null;
        int i5 = nl7Var != null ? nl7Var.g : 0;
        if ((i14Var2 == null || i14Var2.a) && wallPaper == null && (indexOfKey = wtb.lm.indexOfKey(wtb.cd)) >= 0) {
            wtb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (i14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = wtb.s0();
            if (s0 instanceof nl7) {
                ((nl7) s0).w(i5);
            }
            this.h = null;
            if (wtb.I.o() == this.q) {
                O02 = wtb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (wtb.O0(string) != null && !wtb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (wtb.O0(string2) != null && wtb.O0(string2).o()) {
                    str = string2;
                }
                O02 = this.q ? wtb.O0(str) : wtb.O0(str2);
            }
            wtb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            wtb.J(a.b, false);
        }
        if (i14Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = i14Var2.f;
            vtb i6 = i14Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((h14) i14Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                h14 h14Var = (h14) ((dp5) i14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = h14Var.b(i7);
                TLRPC.TL_theme tL_theme = ((h14) i14Var2.f.get(z3 ? 1 : 0)).b;
                vtb vtbVar2 = new vtb(wtb.O0(wtb.q0(b)));
                arrayList = arrayList2;
                utbVar = vtbVar2.c(h14Var.a(), b, tL_theme, i, true);
                vtbVar2.u(utbVar.a);
                i6 = vtbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                utbVar = sparseArray != null ? (utb) sparseArray.get(((h14) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                R0 = wtb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                R0 = str3 != null ? wtb.R0(null, str3, strArr) : new SparseIntArray();
            }
            ((h14) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (utbVar != null) {
                SparseIntArray clone = R0.clone();
                utbVar.d(R0, clone);
                zub zubVar = i14Var2.c;
                if (zubVar != null && !TextUtils.isEmpty(zubVar.b) && (vtbVar = utbVar.b) != null && vtbVar.b == null && !vtbVar.o()) {
                    utb.g(clone);
                }
                R0 = clone;
            }
            SparseIntArray sparseIntArray = wtb.im;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (R0.indexOfKey(keyAt) < 0 && (indexOfKey2 = R0.indexOfKey(valueAt)) >= 0) {
                    R0.put(keyAt, R0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = wtb.hm;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (R0.indexOfKey(i9) < 0) {
                    R0.put(i9, iArr[i9]);
                }
            }
            this.d = R0;
        }
        if (!TextUtils.isEmpty(rg2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.G).currentAccount;
            this.h = tr8.e(drawable2, i4, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = v92.d(this.h, wallPaper, this.q);
        } else {
            if (i14Var2.a) {
                vtb d = i14.d(this.q);
                i3 = ((e) this.G).currentAccount;
                wtb.I(d, i14Var2.g(i3, this.q ? 1 : 0), ((h14) i14Var2.f.get(this.q ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int i10 = i(wtb.Ee);
                int i11 = i(wtb.Fe);
                int i12 = i(wtb.Ge);
                int i13 = i(wtb.He);
                nl7 nl7Var2 = new nl7();
                nl7Var2.u(i14Var2.j(this.q ? 1 : 0).settings.intensity, nl7Var2.t);
                TLRPC.Document e = i14Var2.e();
                if (nl7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    nl7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    nl7Var2.L.p0(nl7Var2.M);
                    if (nl7Var2.N) {
                        nl7Var2.L.I();
                    }
                }
                nl7Var2.L.d0(er5.b(e), "80_80", null, null, null, 0);
                nl7Var2.L.N(1);
                nl7Var2.L.M(1);
                nl7Var2.h();
                nl7Var2.p(true, i10, i11, i12, i13);
                nl7Var2.w(i5);
                int e2 = nl7Var2.e();
                boolean z4 = this.q;
                g11 g11Var = new g11((Object) this, (Object) nl7Var2, (byte) 19);
                h14 h14Var2 = (h14) i14Var2.f.get(z4 ? 1 : 0);
                if (h14Var2 == null || h14Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = i14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = h14Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i16;
                                i14 = i15;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    er5 b2 = er5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new i12((Object) g11Var, h, (byte) 4);
                    dr5.z().J(imageReceiver2, null);
                }
                i14Var2 = i14Var;
                i14Var2.n(this.q ? 1 : 0, new wv1(this, i14Var2, z2, nl7Var2, e2));
                drawable = nl7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (nl7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new vv1(nl7Var, (byte) 0));
                ofFloat.addListener(new yv1(nl7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof nl7) {
                nl7 nl7Var3 = (nl7) drawable3;
                nl7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new vv1(nl7Var3, (byte) 1));
                ofFloat2.addListener(new zv1(nl7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (i14Var2 != null || this.G.l6 < 0) {
            c = 0;
        } else {
            if (wtb.I.o() == this.q) {
                O0 = wtb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (wtb.O0(string3) != null && !wtb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (wtb.O0(string4) != null && wtb.O0(string4).o()) {
                    str = string4;
                }
                O0 = this.q ? wtb.O0(str) : wtb.O0(str2);
            }
            c = 0;
            wtb.t(O0, false, this.q);
        }
        int i17 = pl.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        cw1 cw1Var = this.G;
        if (cw1Var.Ba == null && this.f == null && this.g == null) {
            boolean z = cw1Var.T7() && !mka.C0;
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        wtb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(wtb.s0());
                t(1.0f);
            }
        }
    }

    public final void t(float f) {
        int a;
        int a2;
        int a3;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this.b.isEmpty()) {
            return;
        }
        Paint e = e("paintChatActionBackground");
        Paint e2 = e("paintChatActionBackgroundSelected");
        Paint e3 = e("paintChatMessageBackgroundSelected");
        int i = this.B;
        boolean T7 = this.G.T7();
        int i2 = -1;
        if (this.C) {
            a = -1;
        } else {
            a = a(T7 ? wtb.Fa : wtb.Zc, true);
        }
        if (this.C) {
            a2 = -1;
        } else {
            a2 = a(T7 ? wtb.Fa : wtb.ad, true);
        }
        if (this.C) {
            a3 = -1;
        } else {
            a3 = a(T7 ? wtb.Ha : wtb.ad, true);
        }
        if (!this.C) {
            i2 = a(T7 ? wtb.Ga : wtb.bd, true);
        }
        if (f != 1.0f) {
            i = mo2.f(f, this.z, i);
            a = mo2.f(f, this.v, a);
            a2 = mo2.f(f, this.w, a2);
            a3 = mo2.f(f, this.x, a3);
            i2 = mo2.f(f, this.y, i2);
        }
        if (e != null && !this.C) {
            e.setColor(i);
            e2.setColor(i);
        }
        Paint e4 = e("paintChatActionText");
        if (e4 != null) {
            ((TextPaint) e4).linkColor = a2;
            e("paintChatActionText").setColor(a);
            e("paintChatBotButton").setColor(a3);
        }
        wtb.A1(a, getDrawable("drawableMsgStickerCheck"));
        wtb.A1(a, getDrawable("drawableMsgStickerClock"));
        wtb.A1(a, getDrawable("drawableMsgStickerHalfCheck"));
        wtb.A1(a, getDrawable("drawableMsgStickerPinned"));
        wtb.A1(a, getDrawable("drawableMsgStickerReplies"));
        wtb.A1(a, getDrawable("drawableMsgStickerViews"));
        wtb.A1(i2, getDrawable("drawableBotInline"));
        wtb.A1(i2, getDrawable("drawableBotLink"));
        wtb.A1(i2, getDrawable("drawableBotLock"));
        wtb.A1(i2, getDrawable("drawable_botInvite"));
        wtb.A1(i2, getDrawable("drawableCommentSticker"));
        wtb.A1(i2, getDrawable("drawableGoIcon"));
        wtb.A1(i2, getDrawable("drawableReplyIcon"));
        wtb.A1(i2, getDrawable("drawableShareIcon"));
        if (this.m == null || (bitmap = this.k) == null) {
            return;
        }
        Rect rect = this.F;
        Rect rect2 = this.E;
        if (f == 1.0f || (bitmap2 = this.A) == null) {
            this.p = true;
            rect2.set(0, 0, bitmap.getWidth(), this.k.getHeight());
            rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
            this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
            if (e != null) {
                e.setShader(this.o);
                e2.setShader(this.o);
            }
            if (e3 != null) {
                e3.setShader(this.o);
                return;
            }
            return;
        }
        this.p = false;
        rect2.set(0, 0, bitmap2.getWidth(), this.A.getHeight());
        rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
        this.m.drawBitmap(this.A, rect2, rect, (Paint) null);
        Paint paint = this.l;
        paint.setAlpha((int) (f * 255.0f));
        rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
        rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
        this.m.drawBitmap(this.k, rect2, rect, paint);
        if (e != null) {
            e.setShader(this.n);
            e2.setShader(this.n);
        }
        if (e3 != null) {
            e3.setShader(this.n);
        }
    }
}
