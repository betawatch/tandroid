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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class iw1 implements iwb, nb7 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final /* synthetic */ kw1 G;
    public SparseIntArray e;
    public r14 f;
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
    public n97 t;
    public n97 u;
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
    public boolean q = nwb.I.o();

    public iw1(kw1 kw1Var) {
        int i;
        int i2;
        qxb qxbVar;
        this.G = kw1Var;
        if (q(false)) {
            i = ((e) kw1Var).currentAccount;
            zg2 e = zg2.e(i);
            long j = kw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            qxb qxbVar2 = (qxb) longSparseArray.get(j);
            if (qxbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        qxbVar = new qxb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        qxbVar = new qxb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        qxbVar = new qxb(string, null);
                    }
                    qxbVar2 = qxbVar;
                    longSparseArray.put(j, qxbVar2);
                }
                qxbVar2 = null;
                longSparseArray.put(j, qxbVar2);
            }
            this.f = e.g(qxbVar2);
            i2 = ((e) kw1Var).currentAccount;
            TLRPC.WallPaper c = zg2.e(i2).c(kw1Var.l6);
            this.g = c;
            r14 r14Var = this.f;
            if (r14Var != null || c != null) {
                s(r14Var, c, false);
                bm.f3(new vc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            nwb.t1(true, true);
            return;
        }
        bm.f3(new vc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return nwb.x0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? nwb.x0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // iwb
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? nwb.I.o() : this.q;
    }

    @Override // iwb
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h == null || (bitmap = this.j) == null || (bitmapShader = this.n) == null) {
            nwb.q(f, f2, i, i2);
            return;
        }
        boolean z = this.p;
        Matrix matrix = this.c;
        if (z) {
            nwb.r(this.k, this.o, matrix, i, i2, f, f2);
        } else {
            nwb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
        }
    }

    @Override // iwb
    public final ColorFilter d() {
        return nwb.v3;
    }

    @Override // iwb
    public final Paint e(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override // iwb
    public final boolean f() {
        return this.G.T7();
    }

    @Override // iwb
    public final int g(int i) {
        return j(i);
    }

    @Override // iwb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // iwb
    public final boolean h() {
        return (this.h != null || this.s) ? this.n != null : nwb.d1();
    }

    @Override // iwb
    public final int j(int i) {
        int indexOfKey;
        Integer z0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (z0 = nwb.z0(i, this)) != null) {
            return z0.intValue();
        }
        if (this.f == null) {
            return nwb.x0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = nwb.gm.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? nwb.x0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // iwb
    public final void k(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // iwb
    public final int l(int i) {
        return a(i, false);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : nwb.s0();
    }

    public final void n() {
        Drawable n97Var;
        for (Map.Entry entry : nwb.bm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    n97Var = new n97(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    n97Var = new n97(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    n97Var = new n97(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    n97Var = new n97(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    n97Var = new n97(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    n97Var = new n97(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    n97Var = new n97(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    n97Var = new n97(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    n97Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (n97Var != null) {
                        int intValue = ((Integer) nwb.cm.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            nwb.C1(j(intValue), n97Var);
                            break;
                        }
                    }
                    break;
            }
            if (n97Var != null) {
                this.a.put((String) entry.getKey(), n97Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : nwb.dm.entrySet()) {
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
            int intValue = ((Integer) nwb.em.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !"paintChatActionBackgroundDarken".equals(entry.getKey())) {
                paint.setColor(j(intValue));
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
    public final void p(Drawable drawable) {
        float f;
        boolean z;
        float f2;
        Paint e;
        Paint e2;
        int width;
        int i;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        Drawable drawable2 = drawable;
        kw1 kw1Var = this.G;
        if (kw1Var.Ba != null) {
            return;
        }
        int i2 = bm.q(drawable2)[0];
        int a = a(nwb.cd, false);
        int i3 = nwb.yd;
        int a2 = a(i3, false);
        if (a != 0 && this.g == null) {
            i2 = a;
        }
        boolean T7 = kw1Var.T7();
        if (T7) {
            i2 = vo2.k(a(nwb.Ea, false), a(nwb.ua, false));
        }
        this.B = i2;
        if (drawable2 instanceof da2) {
            da2 da2Var = (da2) drawable2;
            f = da2Var.f == null ? da2Var.d : 0.0f;
            drawable2 = da2Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !T7 && ((drawable2 instanceof kn7) || (drawable2 instanceof BitmapDrawable)) && bna.o() != 0;
        this.C = z2;
        r14 r14Var = this.f;
        if (r14Var != null) {
            TLRPC.ChatTheme chatTheme = r14Var.d;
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
                                this.m.drawColor(vo2.o(-16777216, (int) (f * 255.0f)));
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
                                Bitmap bitmap3 = ((kn7) drawable2).h;
                                this.k = bitmap3;
                                if (z) {
                                    this.k = Bitmap.createBitmap(bitmap3);
                                    new Canvas(this.k).drawColor(-870178270);
                                }
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                                this.m.drawColor(vo2.o(-16777216, (int) (f * 255.0f)));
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
                                if (drawable2 instanceof kn7) {
                                    if (((kn7) drawable2).s >= f2) {
                                        colorMatrix.setSaturation(1.6f);
                                        bm.o2(colorMatrix, this.q ? 0.97f : 0.92f);
                                        bm.h(colorMatrix, this.q ? 0.12f : -0.06f);
                                    } else {
                                        colorMatrix.setSaturation(1.1f);
                                        bm.o2(colorMatrix, this.q ? 0.4f : 0.8f);
                                        bm.h(colorMatrix, this.q ? 0.08f : -0.06f);
                                    }
                                } else {
                                    colorMatrix.setSaturation(1.6f);
                                    bm.o2(colorMatrix, this.q ? 0.9f : 0.84f);
                                    bm.h(colorMatrix, this.q ? 0.04f : 0.06f);
                                }
                                e.setAlpha(dv7.d4);
                                e.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                e.setShader(this.o);
                                e.setFilterBitmap(true);
                                e3.setAlpha(dv7.d4);
                                ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                                bm.i(colorMatrix2, 0.26f);
                                bm.o2(colorMatrix2, 0.92f);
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
                                a2 = j(i3);
                            }
                            e2.setColor(a2);
                            e2.setColorFilter(null);
                            e2.setShader(null);
                            return;
                        }
                        ColorMatrix colorMatrix3 = new ColorMatrix();
                        bm.i(colorMatrix3, 2.5f);
                        bm.o2(colorMatrix3, 0.75f);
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

    public final boolean q(boolean z) {
        TLRPC.User user;
        kw1 kw1Var = this.G;
        if (kw1Var.h != null) {
            return false;
        }
        if (z) {
            return (kw1Var.e != null || (user = kw1Var.f) == null || user.bot) ? false : true;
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
    
        if (android.text.TextUtils.equals(zg2.h(r15), zg2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(r14 r14Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        jq5 jq5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        jq5 jq5Var2;
        boolean equals;
        kw1 kw1Var = this.G;
        jq5Var = ((e) kw1Var).parentLayout;
        if (jq5Var == null || kw1Var.Ba != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.q;
        qxb qxbVar = r14Var != null ? r14Var.c : null;
        r14 r14Var2 = this.f;
        qxb qxbVar2 = r14Var2 != null ? r14Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (qxb.a(qxbVar2, qxbVar) && this.q == booleanValue) {
                dr3 dr3Var = zg2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(da2.e(wallPaper.settings), da2.e(wallPaper2.settings))) {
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
        mwb C0 = booleanValue ? nwb.J : nwb.C0();
        iq5 iq5Var = new iq5(C0, C0.Z, C0.o(), !z);
        r14 r14Var3 = this.f;
        if (r14Var3 == null && this.g == null) {
            Drawable s0 = nwb.s0();
            this.C = s0 instanceof kn7;
            p(s0);
            this.v = this.C ? -1 : nwb.x0(null, nwb.Zc, false);
            this.w = this.C ? -1 : nwb.x0(null, nwb.ad, false);
            this.x = this.C ? -1 : nwb.x0(null, nwb.ad, false);
            this.y = this.C ? -1 : nwb.x0(null, nwb.bd, false);
        } else {
            if (this.C) {
                Drawable drawable = this.h;
                if (drawable instanceof kn7) {
                    Bitmap bitmap = ((kn7) drawable).h;
                    this.A = bitmap;
                    if (r14Var3 != null) {
                        TLRPC.ChatTheme chatTheme = r14Var3.d;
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
                p(drawable2);
            }
        }
        this.z = this.B;
        this.v = this.C ? -1 : a(nwb.Zc, true);
        this.w = this.C ? -1 : a(nwb.ad, true);
        this.x = this.C ? -1 : a(nwb.ad, true);
        this.y = this.C ? -1 : a(nwb.bd, true);
        if (r14Var != null || wallPaper != null) {
            int i = bm.q(this.h)[0];
            n();
            o();
        }
        iq5Var.f = false;
        if (kw1Var.l6 < 0) {
            iq5Var.g = false;
        }
        iq5Var.h = new fh((Object) this, (Object) r14Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            iq5Var.k = new fw1(this);
            iq5Var.i = new cw1(this, b2);
            iq5Var.j = new cw1(this, b);
        } else {
            if (kw1Var.m1 != null) {
                kw1Var.Mc();
            }
            iq5Var.h.run();
        }
        iq5Var.e = true;
        iq5Var.m = this;
        iq5Var.l = (short) 250;
        jq5Var2 = ((e) kw1Var).parentLayout;
        ((ActionBarLayout) jq5Var2).e(iq5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(r14 r14Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        lwb lwbVar;
        SparseIntArray S0;
        int indexOfKey2;
        mwb mwbVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        mwb P0;
        int i4;
        mwb P02;
        r14 r14Var2 = r14Var;
        kw1 kw1Var = this.G;
        if (kw1Var.Ba != null) {
            return;
        }
        this.f = r14Var2;
        this.g = wallPaper;
        Drawable backgroundImage = kw1Var.fragmentView != null ? kw1Var.m1.getBackgroundImage() : null;
        kn7 kn7Var = backgroundImage instanceof kn7 ? (kn7) backgroundImage : null;
        int i5 = kn7Var != null ? kn7Var.g : 0;
        if ((r14Var2 == null || r14Var2.a) && wallPaper == null && (indexOfKey = nwb.jm.indexOfKey(nwb.cd)) >= 0) {
            nwb.jm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (r14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = nwb.s0();
            if (s0 instanceof kn7) {
                ((kn7) s0).w(i5);
            }
            this.h = null;
            if (nwb.I.o() == this.q) {
                P02 = nwb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (nwb.P0(string) != null && !nwb.P0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (nwb.P0(string2) != null && nwb.P0(string2).o()) {
                    str = string2;
                }
                P02 = this.q ? nwb.P0(str) : nwb.P0(str2);
            }
            nwb.t(P02, false, this.q);
            p(this.h);
            this.s = false;
            t();
            return;
        }
        this.s = false;
        if (a.b != null) {
            nwb.J(a.b, false);
        }
        if (r14Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = r14Var2.f;
            mwb i6 = r14Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((q14) r14Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                q14 q14Var = (q14) ((uq5) r14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = q14Var.b(i7);
                TLRPC.TL_theme tL_theme = ((q14) r14Var2.f.get(z3 ? 1 : 0)).b;
                mwb mwbVar2 = new mwb(nwb.P0(nwb.q0(b)));
                arrayList = arrayList2;
                lwbVar = mwbVar2.c(q14Var.a(), b, tL_theme, i, true);
                mwbVar2.u(lwbVar.a);
                i6 = mwbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                lwbVar = sparseArray != null ? (lwb) sparseArray.get(((q14) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                S0 = nwb.S0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                S0 = str3 != null ? nwb.S0(null, str3, strArr) : new SparseIntArray();
            }
            ((q14) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (lwbVar != null) {
                SparseIntArray clone = S0.clone();
                lwbVar.d(S0, clone);
                qxb qxbVar = r14Var2.c;
                if (qxbVar != null && !TextUtils.isEmpty(qxbVar.b) && (mwbVar = lwbVar.b) != null && mwbVar.b == null && !mwbVar.o()) {
                    lwb.g(clone);
                }
                S0 = clone;
            }
            SparseIntArray sparseIntArray = nwb.gm;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (S0.indexOfKey(keyAt) < 0 && (indexOfKey2 = S0.indexOfKey(valueAt)) >= 0) {
                    S0.put(keyAt, S0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = nwb.fm;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (S0.indexOfKey(i9) < 0) {
                    S0.put(i9, iArr[i9]);
                }
            }
            this.d = S0;
        }
        if (!TextUtils.isEmpty(zg2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.G).currentAccount;
            this.h = pu8.e(drawable2, i4, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = da2.d(this.h, wallPaper, this.q);
        } else {
            if (r14Var2.a) {
                mwb d = r14.d(this.q);
                i3 = ((e) this.G).currentAccount;
                nwb.I(d, r14Var2.g(i3, this.q ? 1 : 0), ((q14) r14Var2.f.get(this.q ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int j = j(nwb.Ee);
                int j2 = j(nwb.Fe);
                int j3 = j(nwb.Ge);
                int j4 = j(nwb.He);
                kn7 kn7Var2 = new kn7();
                kn7Var2.u(r14Var2.j(this.q ? 1 : 0).settings.intensity, kn7Var2.t);
                TLRPC.Document e = r14Var2.e();
                if (kn7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    kn7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    kn7Var2.L.p0(kn7Var2.M);
                    if (kn7Var2.N) {
                        kn7Var2.L.I();
                    }
                }
                kn7Var2.L.d0(ws5.b(e), "80_80", null, null, null, 0);
                kn7Var2.L.N(1);
                kn7Var2.L.M(1);
                kn7Var2.h();
                kn7Var2.p(true, j, j2, j3, j4);
                kn7Var2.w(i5);
                int e2 = kn7Var2.e();
                boolean z4 = this.q;
                q11 q11Var = new q11((Object) this, (Object) kn7Var2, (byte) 19);
                q14 q14Var2 = (q14) r14Var2.f.get(z4 ? 1 : 0);
                if (q14Var2 == null || q14Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = r14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = q14Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList3 = starGift.attributes;
                    if (arrayList3 != null && document == null) {
                        int size = arrayList3.size();
                        z2 = z4 ? 1 : 0;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList3.get(i10);
                            int i11 = i10 + 1;
                            int i12 = size;
                            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                                document = ((TL_stars.starGiftAttributePattern) starGiftAttribute2).document;
                                break;
                            } else {
                                size = i12;
                                i10 = i11;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    TLRPC.Document document2 = document;
                    ws5 b2 = ws5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new q12((Object) q11Var, h, (byte) 4);
                    vs5.z().J(imageReceiver2, null);
                }
                r14Var2 = r14Var;
                r14Var2.n(this.q ? 1 : 0, new ew1(this, r14Var2, z2, kn7Var2, e2));
                drawable = kn7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (kn7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new dw1(kn7Var, (byte) 0));
                ofFloat.addListener(new gw1(kn7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof kn7) {
                kn7 kn7Var3 = (kn7) drawable3;
                kn7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new dw1(kn7Var3, (byte) 1));
                ofFloat2.addListener(new hw1(kn7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (r14Var2 != null || this.G.l6 < 0) {
            c = 0;
        } else {
            if (nwb.I.o() == this.q) {
                P0 = nwb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (nwb.P0(string3) != null && !nwb.P0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (nwb.P0(string4) != null && nwb.P0(string4).o()) {
                    str = string4;
                }
                P0 = this.q ? nwb.P0(str) : nwb.P0(str2);
            }
            c = 0;
            nwb.t(P0, false, this.q);
        }
        int i13 = bm.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        kw1 kw1Var = this.G;
        if (kw1Var.Ba == null && this.f == null && this.g == null) {
            boolean z = kw1Var.T7() && !bna.C0;
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        nwb.J(a.b, false);
                    }
                    n();
                    o();
                }
                p(nwb.s0());
                u(1.0f);
            }
        }
    }

    public final void u(float f) {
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
            a = a(T7 ? nwb.Fa : nwb.Zc, true);
        }
        if (this.C) {
            a2 = -1;
        } else {
            a2 = a(T7 ? nwb.Fa : nwb.ad, true);
        }
        if (this.C) {
            a3 = -1;
        } else {
            a3 = a(T7 ? nwb.Ha : nwb.ad, true);
        }
        if (!this.C) {
            i2 = a(T7 ? nwb.Ga : nwb.bd, true);
        }
        if (f != 1.0f) {
            i = vo2.f(f, this.z, i);
            a = vo2.f(f, this.v, a);
            a2 = vo2.f(f, this.w, a2);
            a3 = vo2.f(f, this.x, a3);
            i2 = vo2.f(f, this.y, i2);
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
        nwb.C1(a, getDrawable("drawableMsgStickerCheck"));
        nwb.C1(a, getDrawable("drawableMsgStickerClock"));
        nwb.C1(a, getDrawable("drawableMsgStickerHalfCheck"));
        nwb.C1(a, getDrawable("drawableMsgStickerPinned"));
        nwb.C1(a, getDrawable("drawableMsgStickerReplies"));
        nwb.C1(a, getDrawable("drawableMsgStickerViews"));
        nwb.C1(i2, getDrawable("drawableBotInline"));
        nwb.C1(i2, getDrawable("drawableBotLink"));
        nwb.C1(i2, getDrawable("drawableBotLock"));
        nwb.C1(i2, getDrawable("drawable_botInvite"));
        nwb.C1(i2, getDrawable("drawableCommentSticker"));
        nwb.C1(i2, getDrawable("drawableGoIcon"));
        nwb.C1(i2, getDrawable("drawableReplyIcon"));
        nwb.C1(i2, getDrawable("drawableShareIcon"));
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

    @Override // iwb
    public final iwb i() {
        return this;
    }
}
