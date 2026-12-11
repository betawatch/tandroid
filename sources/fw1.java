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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class fw1 implements ewb, ab7 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final /* synthetic */ hw1 G;
    public SparseIntArray e;
    public p14 f;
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
    public b97 t;
    public b97 u;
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
    public boolean q = jwb.I.o();

    public fw1(hw1 hw1Var) {
        int i;
        int i2;
        mxb mxbVar;
        this.G = hw1Var;
        if (q(false)) {
            i = ((e) hw1Var).currentAccount;
            yg2 e = yg2.e(i);
            long j = hw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            mxb mxbVar2 = (mxb) longSparseArray.get(j);
            if (mxbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        mxbVar = new mxb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        mxbVar = new mxb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        mxbVar = new mxb(string, null);
                    }
                    mxbVar2 = mxbVar;
                    longSparseArray.put(j, mxbVar2);
                }
                mxbVar2 = null;
                longSparseArray.put(j, mxbVar2);
            }
            this.f = e.g(mxbVar2);
            i2 = ((e) hw1Var).currentAccount;
            TLRPC.WallPaper c = yg2.e(i2).c(hw1Var.l6);
            this.g = c;
            p14 p14Var = this.f;
            if (p14Var != null || c != null) {
                s(p14Var, c, false);
                am.f3(new uc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            jwb.t1(true, true);
            return;
        }
        am.f3(new uc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return jwb.x0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? jwb.x0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // ewb
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? jwb.I.o() : this.q;
    }

    @Override // ewb
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h == null || (bitmap = this.j) == null || (bitmapShader = this.n) == null) {
            jwb.q(f, f2, i, i2);
            return;
        }
        boolean z = this.p;
        Matrix matrix = this.c;
        if (z) {
            jwb.r(this.k, this.o, matrix, i, i2, f, f2);
        } else {
            jwb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
        }
    }

    @Override // ewb
    public final ColorFilter d() {
        return jwb.v3;
    }

    @Override // ewb
    public final Paint e(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override // ewb
    public final boolean f() {
        return this.G.U7();
    }

    @Override // ewb
    public final int g(int i) {
        return j(i);
    }

    @Override // ewb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // ewb
    public final boolean h() {
        return (this.h != null || this.s) ? this.n != null : jwb.d1();
    }

    @Override // ewb
    public final int j(int i) {
        int indexOfKey;
        Integer z0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (z0 = jwb.z0(i, this)) != null) {
            return z0.intValue();
        }
        if (this.f == null) {
            return jwb.x0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = jwb.gm.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? jwb.x0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // ewb
    public final void k(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // ewb
    public final int l(int i) {
        return a(i, false);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : jwb.s0();
    }

    public final void n() {
        Drawable b97Var;
        for (Map.Entry entry : jwb.bm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    b97Var = new b97(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    b97Var = new b97(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    b97Var = new b97(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    b97Var = new b97(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    b97Var = new b97(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    b97Var = new b97(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    b97Var = new b97(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    b97Var = new b97(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    b97Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (b97Var != null) {
                        int intValue = ((Integer) jwb.cm.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            jwb.C1(j(intValue), b97Var);
                            break;
                        }
                    }
                    break;
            }
            if (b97Var != null) {
                this.a.put((String) entry.getKey(), b97Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : jwb.dm.entrySet()) {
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
            int intValue = ((Integer) jwb.em.get((String) entry.getKey())).intValue();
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
        hw1 hw1Var = this.G;
        if (hw1Var.Fa != null) {
            return;
        }
        int i2 = am.q(drawable2)[0];
        int a = a(jwb.cd, false);
        int i3 = jwb.yd;
        int a2 = a(i3, false);
        if (a != 0 && this.g == null) {
            i2 = a;
        }
        boolean U7 = hw1Var.U7();
        if (U7) {
            i2 = vo2.k(a(jwb.Ea, false), a(jwb.ua, false));
        }
        this.B = i2;
        if (drawable2 instanceof ba2) {
            ba2 ba2Var = (ba2) drawable2;
            f = ba2Var.f == null ? ba2Var.d : 0.0f;
            drawable2 = ba2Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !U7 && ((drawable2 instanceof xm7) || (drawable2 instanceof BitmapDrawable)) && uma.o() != 0;
        this.C = z2;
        p14 p14Var = this.f;
        if (p14Var != null) {
            TLRPC.ChatTheme chatTheme = p14Var.d;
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
                                Bitmap bitmap3 = ((xm7) drawable2).h;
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
                                if (drawable2 instanceof xm7) {
                                    if (((xm7) drawable2).s >= f2) {
                                        colorMatrix.setSaturation(1.6f);
                                        am.o2(colorMatrix, this.q ? 0.97f : 0.92f);
                                        am.h(colorMatrix, this.q ? 0.12f : -0.06f);
                                    } else {
                                        colorMatrix.setSaturation(1.1f);
                                        am.o2(colorMatrix, this.q ? 0.4f : 0.8f);
                                        am.h(colorMatrix, this.q ? 0.08f : -0.06f);
                                    }
                                } else {
                                    colorMatrix.setSaturation(1.6f);
                                    am.o2(colorMatrix, this.q ? 0.9f : 0.84f);
                                    am.h(colorMatrix, this.q ? 0.04f : 0.06f);
                                }
                                e.setAlpha(ru7.d4);
                                e.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                e.setShader(this.o);
                                e.setFilterBitmap(true);
                                e3.setAlpha(ru7.d4);
                                ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                                am.i(colorMatrix2, 0.26f);
                                am.o2(colorMatrix2, 0.92f);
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
                        am.i(colorMatrix3, 2.5f);
                        am.o2(colorMatrix3, 0.75f);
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
        hw1 hw1Var = this.G;
        if (hw1Var.h != null) {
            return false;
        }
        if (z) {
            return (hw1Var.e != null || (user = hw1Var.f) == null || user.bot) ? false : true;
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
    
        if (android.text.TextUtils.equals(yg2.h(r15), yg2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(p14 p14Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        iq5 iq5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        iq5 iq5Var2;
        boolean equals;
        hw1 hw1Var = this.G;
        iq5Var = ((e) hw1Var).parentLayout;
        if (iq5Var == null || hw1Var.Fa != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.q;
        mxb mxbVar = p14Var != null ? p14Var.c : null;
        p14 p14Var2 = this.f;
        mxb mxbVar2 = p14Var2 != null ? p14Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (mxb.a(mxbVar2, mxbVar) && this.q == booleanValue) {
                cr3 cr3Var = yg2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(ba2.e(wallPaper.settings), ba2.e(wallPaper2.settings))) {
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
        iwb C0 = booleanValue ? jwb.J : jwb.C0();
        hq5 hq5Var = new hq5(C0, C0.Z, C0.o(), !z);
        p14 p14Var3 = this.f;
        if (p14Var3 == null && this.g == null) {
            Drawable s0 = jwb.s0();
            this.C = s0 instanceof xm7;
            p(s0);
            this.v = this.C ? -1 : jwb.x0(null, jwb.Zc, false);
            this.w = this.C ? -1 : jwb.x0(null, jwb.ad, false);
            this.x = this.C ? -1 : jwb.x0(null, jwb.ad, false);
            this.y = this.C ? -1 : jwb.x0(null, jwb.bd, false);
        } else {
            if (this.C) {
                Drawable drawable = this.h;
                if (drawable instanceof xm7) {
                    Bitmap bitmap = ((xm7) drawable).h;
                    this.A = bitmap;
                    if (p14Var3 != null) {
                        TLRPC.ChatTheme chatTheme = p14Var3.d;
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
        this.v = this.C ? -1 : a(jwb.Zc, true);
        this.w = this.C ? -1 : a(jwb.ad, true);
        this.x = this.C ? -1 : a(jwb.ad, true);
        this.y = this.C ? -1 : a(jwb.bd, true);
        if (p14Var != null || wallPaper != null) {
            int i = am.q(this.h)[0];
            n();
            o();
        }
        hq5Var.f = false;
        if (hw1Var.l6 < 0) {
            hq5Var.g = false;
        }
        hq5Var.h = new eh((Object) this, (Object) p14Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            hq5Var.k = new cw1(this);
            hq5Var.i = new zv1(this, b2);
            hq5Var.j = new zv1(this, b);
        } else {
            if (hw1Var.m1 != null) {
                hw1Var.Nc();
            }
            hq5Var.h.run();
        }
        hq5Var.e = true;
        hq5Var.m = this;
        hq5Var.l = (short) 250;
        iq5Var2 = ((e) hw1Var).parentLayout;
        ((ActionBarLayout) iq5Var2).e(hq5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(p14 p14Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        hwb hwbVar;
        SparseIntArray S0;
        int indexOfKey2;
        iwb iwbVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        iwb P0;
        int i4;
        iwb P02;
        p14 p14Var2 = p14Var;
        hw1 hw1Var = this.G;
        if (hw1Var.Fa != null) {
            return;
        }
        this.f = p14Var2;
        this.g = wallPaper;
        Drawable backgroundImage = hw1Var.fragmentView != null ? hw1Var.m1.getBackgroundImage() : null;
        xm7 xm7Var = backgroundImage instanceof xm7 ? (xm7) backgroundImage : null;
        int i5 = xm7Var != null ? xm7Var.g : 0;
        if ((p14Var2 == null || p14Var2.a) && wallPaper == null && (indexOfKey = jwb.jm.indexOfKey(jwb.cd)) >= 0) {
            jwb.jm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (p14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = jwb.s0();
            if (s0 instanceof xm7) {
                ((xm7) s0).w(i5);
            }
            this.h = null;
            if (jwb.I.o() == this.q) {
                P02 = jwb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (jwb.P0(string) != null && !jwb.P0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (jwb.P0(string2) != null && jwb.P0(string2).o()) {
                    str = string2;
                }
                P02 = this.q ? jwb.P0(str) : jwb.P0(str2);
            }
            jwb.t(P02, false, this.q);
            p(this.h);
            this.s = false;
            t();
            return;
        }
        this.s = false;
        if (a.b != null) {
            jwb.J(a.b, false);
        }
        if (p14Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = p14Var2.f;
            iwb i6 = p14Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((o14) p14Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                o14 o14Var = (o14) ((tq5) p14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = o14Var.b(i7);
                TLRPC.TL_theme tL_theme = ((o14) p14Var2.f.get(z3 ? 1 : 0)).b;
                iwb iwbVar2 = new iwb(jwb.P0(jwb.q0(b)));
                arrayList = arrayList2;
                hwbVar = iwbVar2.c(o14Var.a(), b, tL_theme, i, true);
                iwbVar2.u(hwbVar.a);
                i6 = iwbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                hwbVar = sparseArray != null ? (hwb) sparseArray.get(((o14) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                S0 = jwb.S0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                S0 = str3 != null ? jwb.S0(null, str3, strArr) : new SparseIntArray();
            }
            ((o14) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (hwbVar != null) {
                SparseIntArray clone = S0.clone();
                hwbVar.d(S0, clone);
                mxb mxbVar = p14Var2.c;
                if (mxbVar != null && !TextUtils.isEmpty(mxbVar.b) && (iwbVar = hwbVar.b) != null && iwbVar.b == null && !iwbVar.o()) {
                    hwb.g(clone);
                }
                S0 = clone;
            }
            SparseIntArray sparseIntArray = jwb.gm;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (S0.indexOfKey(keyAt) < 0 && (indexOfKey2 = S0.indexOfKey(valueAt)) >= 0) {
                    S0.put(keyAt, S0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = jwb.fm;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (S0.indexOfKey(i9) < 0) {
                    S0.put(i9, iArr[i9]);
                }
            }
            this.d = S0;
        }
        if (!TextUtils.isEmpty(yg2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.G).currentAccount;
            this.h = gu8.e(drawable2, i4, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = ba2.d(this.h, wallPaper, this.q);
        } else {
            if (p14Var2.a) {
                iwb d = p14.d(this.q);
                i3 = ((e) this.G).currentAccount;
                jwb.I(d, p14Var2.g(i3, this.q ? 1 : 0), ((o14) p14Var2.f.get(this.q ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int j = j(jwb.Ee);
                int j2 = j(jwb.Fe);
                int j3 = j(jwb.Ge);
                int j4 = j(jwb.He);
                xm7 xm7Var2 = new xm7();
                xm7Var2.u(p14Var2.j(this.q ? 1 : 0).settings.intensity, xm7Var2.t);
                TLRPC.Document e = p14Var2.e();
                if (xm7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    xm7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    xm7Var2.L.p0(xm7Var2.M);
                    if (xm7Var2.N) {
                        xm7Var2.L.I();
                    }
                }
                xm7Var2.L.d0(vs5.b(e), "80_80", null, null, null, 0);
                xm7Var2.L.N(1);
                xm7Var2.L.M(1);
                xm7Var2.h();
                xm7Var2.p(true, j, j2, j3, j4);
                xm7Var2.w(i5);
                int e2 = xm7Var2.e();
                boolean z4 = this.q;
                q11 q11Var = new q11((Object) this, (Object) xm7Var2, (byte) 19);
                o14 o14Var2 = (o14) p14Var2.f.get(z4 ? 1 : 0);
                if (o14Var2 == null || o14Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = p14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = o14Var2.c.gift;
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
                    vs5 b2 = vs5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new m12((Object) q11Var, h, (byte) 4);
                    us5.z().J(imageReceiver2, null);
                }
                p14Var2 = p14Var;
                p14Var2.n(this.q ? 1 : 0, new bw1(this, p14Var2, z2, xm7Var2, e2));
                drawable = xm7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (xm7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new aw1(xm7Var, (byte) 0));
                ofFloat.addListener(new dw1(xm7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof xm7) {
                xm7 xm7Var3 = (xm7) drawable3;
                xm7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new aw1(xm7Var3, (byte) 1));
                ofFloat2.addListener(new ew1(xm7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (p14Var2 != null || this.G.l6 < 0) {
            c = 0;
        } else {
            if (jwb.I.o() == this.q) {
                P0 = jwb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (jwb.P0(string3) != null && !jwb.P0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (jwb.P0(string4) != null && jwb.P0(string4).o()) {
                    str = string4;
                }
                P0 = this.q ? jwb.P0(str) : jwb.P0(str2);
            }
            c = 0;
            jwb.t(P0, false, this.q);
        }
        int i13 = am.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        hw1 hw1Var = this.G;
        if (hw1Var.Fa == null && this.f == null && this.g == null) {
            boolean z = hw1Var.U7() && !uma.C0;
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        jwb.J(a.b, false);
                    }
                    n();
                    o();
                }
                p(jwb.s0());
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
        boolean U7 = this.G.U7();
        int i2 = -1;
        if (this.C) {
            a = -1;
        } else {
            a = a(U7 ? jwb.Fa : jwb.Zc, true);
        }
        if (this.C) {
            a2 = -1;
        } else {
            a2 = a(U7 ? jwb.Fa : jwb.ad, true);
        }
        if (this.C) {
            a3 = -1;
        } else {
            a3 = a(U7 ? jwb.Ha : jwb.ad, true);
        }
        if (!this.C) {
            i2 = a(U7 ? jwb.Ga : jwb.bd, true);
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
        jwb.C1(a, getDrawable("drawableMsgStickerCheck"));
        jwb.C1(a, getDrawable("drawableMsgStickerClock"));
        jwb.C1(a, getDrawable("drawableMsgStickerHalfCheck"));
        jwb.C1(a, getDrawable("drawableMsgStickerPinned"));
        jwb.C1(a, getDrawable("drawableMsgStickerReplies"));
        jwb.C1(a, getDrawable("drawableMsgStickerViews"));
        jwb.C1(i2, getDrawable("drawableBotInline"));
        jwb.C1(i2, getDrawable("drawableBotLink"));
        jwb.C1(i2, getDrawable("drawableBotLock"));
        jwb.C1(i2, getDrawable("drawable_botInvite"));
        jwb.C1(i2, getDrawable("drawableCommentSticker"));
        jwb.C1(i2, getDrawable("drawableGoIcon"));
        jwb.C1(i2, getDrawable("drawableReplyIcon"));
        jwb.C1(i2, getDrawable("drawableShareIcon"));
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

    @Override // ewb
    public final ewb i() {
        return this;
    }
}
