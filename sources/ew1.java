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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ew1 implements nvb, ia7 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final /* synthetic */ gw1 G;
    public SparseIntArray e;
    public m14 f;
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
    public j87 t;
    public j87 u;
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
    public boolean q = svb.I.o();

    public ew1(gw1 gw1Var) {
        int i;
        int i2;
        vwb vwbVar;
        this.G = gw1Var;
        if (q(false)) {
            i = ((e) gw1Var).currentAccount;
            vg2 e = vg2.e(i);
            long j = gw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            vwb vwbVar2 = (vwb) longSparseArray.get(j);
            if (vwbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        vwbVar = new vwb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        vwbVar = new vwb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        vwbVar = new vwb(string, null);
                    }
                    vwbVar2 = vwbVar;
                    longSparseArray.put(j, vwbVar2);
                }
                vwbVar2 = null;
                longSparseArray.put(j, vwbVar2);
            }
            this.f = e.g(vwbVar2);
            i2 = ((e) gw1Var).currentAccount;
            TLRPC.WallPaper c = vg2.e(i2).c(gw1Var.l6);
            this.g = c;
            m14 m14Var = this.f;
            if (m14Var != null || c != null) {
                s(m14Var, c, false);
                ul.e3(new uc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            svb.t1(true, true);
            return;
        }
        ul.e3(new uc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return svb.x0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? svb.x0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // nvb
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? svb.I.o() : this.q;
    }

    @Override // nvb
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h == null || (bitmap = this.j) == null || (bitmapShader = this.n) == null) {
            svb.q(f, f2, i, i2);
            return;
        }
        boolean z = this.p;
        Matrix matrix = this.c;
        if (z) {
            svb.r(this.k, this.o, matrix, i, i2, f, f2);
        } else {
            svb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
        }
    }

    @Override // nvb
    public final ColorFilter d() {
        return svb.v3;
    }

    @Override // nvb
    public final Paint e(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override // nvb
    public final boolean f() {
        return this.G.T7();
    }

    @Override // nvb
    public final int g(int i) {
        return j(i);
    }

    @Override // nvb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // nvb
    public final boolean h() {
        return (this.h != null || this.s) ? this.n != null : svb.d1();
    }

    @Override // nvb
    public final int j(int i) {
        int indexOfKey;
        Integer z0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (z0 = svb.z0(i, this)) != null) {
            return z0.intValue();
        }
        if (this.f == null) {
            return svb.x0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = svb.gm.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? svb.x0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // nvb
    public final void k(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // nvb
    public final int l(int i) {
        return a(i, false);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : svb.s0();
    }

    public final void n() {
        Drawable j87Var;
        for (Map.Entry entry : svb.bm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    j87Var = new j87(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    j87Var = new j87(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    j87Var = new j87(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    j87Var = new j87(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    j87Var = new j87(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    j87Var = new j87(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    j87Var = new j87(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    j87Var = new j87(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    j87Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (j87Var != null) {
                        int intValue = ((Integer) svb.cm.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            svb.C1(j(intValue), j87Var);
                            break;
                        }
                    }
                    break;
            }
            if (j87Var != null) {
                this.a.put((String) entry.getKey(), j87Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : svb.dm.entrySet()) {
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
            int intValue = ((Integer) svb.em.get((String) entry.getKey())).intValue();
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
        gw1 gw1Var = this.G;
        if (gw1Var.Ba != null) {
            return;
        }
        int i2 = ul.q(drawable2)[0];
        int a = a(svb.cd, false);
        int i3 = svb.yd;
        int a2 = a(i3, false);
        if (a != 0 && this.g == null) {
            i2 = a;
        }
        boolean T7 = gw1Var.T7();
        if (T7) {
            i2 = qo2.k(a(svb.Ea, false), a(svb.ua, false));
        }
        this.B = i2;
        if (drawable2 instanceof z92) {
            z92 z92Var = (z92) drawable2;
            f = z92Var.f == null ? z92Var.d : 0.0f;
            drawable2 = z92Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !T7 && ((drawable2 instanceof em7) || (drawable2 instanceof BitmapDrawable)) && fma.o() != 0;
        this.C = z2;
        m14 m14Var = this.f;
        if (m14Var != null) {
            TLRPC.ChatTheme chatTheme = m14Var.d;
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
                                this.m.drawColor(qo2.o(-16777216, (int) (f * 255.0f)));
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
                                Bitmap bitmap3 = ((em7) drawable2).h;
                                this.k = bitmap3;
                                if (z) {
                                    this.k = Bitmap.createBitmap(bitmap3);
                                    new Canvas(this.k).drawColor(-870178270);
                                }
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                                this.m.drawColor(qo2.o(-16777216, (int) (f * 255.0f)));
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
                                if (drawable2 instanceof em7) {
                                    if (((em7) drawable2).s >= f2) {
                                        colorMatrix.setSaturation(1.6f);
                                        ul.n2(colorMatrix, this.q ? 0.97f : 0.92f);
                                        ul.h(colorMatrix, this.q ? 0.12f : -0.06f);
                                    } else {
                                        colorMatrix.setSaturation(1.1f);
                                        ul.n2(colorMatrix, this.q ? 0.4f : 0.8f);
                                        ul.h(colorMatrix, this.q ? 0.08f : -0.06f);
                                    }
                                } else {
                                    colorMatrix.setSaturation(1.6f);
                                    ul.n2(colorMatrix, this.q ? 0.9f : 0.84f);
                                    ul.h(colorMatrix, this.q ? 0.04f : 0.06f);
                                }
                                e.setAlpha(yt7.d4);
                                e.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                e.setShader(this.o);
                                e.setFilterBitmap(true);
                                e3.setAlpha(yt7.d4);
                                ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                                ul.i(colorMatrix2, 0.26f);
                                ul.n2(colorMatrix2, 0.92f);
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
                        ul.i(colorMatrix3, 2.5f);
                        ul.n2(colorMatrix3, 0.75f);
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
        gw1 gw1Var = this.G;
        if (gw1Var.h != null) {
            return false;
        }
        if (z) {
            return (gw1Var.e != null || (user = gw1Var.f) == null || user.bot) ? false : true;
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
    
        if (android.text.TextUtils.equals(vg2.h(r15), vg2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(m14 m14Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        fp5 fp5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        fp5 fp5Var2;
        boolean equals;
        gw1 gw1Var = this.G;
        fp5Var = ((e) gw1Var).parentLayout;
        if (fp5Var == null || gw1Var.Ba != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.q;
        vwb vwbVar = m14Var != null ? m14Var.c : null;
        m14 m14Var2 = this.f;
        vwb vwbVar2 = m14Var2 != null ? m14Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (vwb.a(vwbVar2, vwbVar) && this.q == booleanValue) {
                ar3 ar3Var = vg2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(z92.e(wallPaper.settings), z92.e(wallPaper2.settings))) {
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
        rvb C0 = booleanValue ? svb.J : svb.C0();
        ep5 ep5Var = new ep5(C0, C0.Z, C0.o(), !z);
        m14 m14Var3 = this.f;
        if (m14Var3 == null && this.g == null) {
            Drawable s0 = svb.s0();
            this.C = s0 instanceof em7;
            p(s0);
            this.v = this.C ? -1 : svb.x0(null, svb.Zc, false);
            this.w = this.C ? -1 : svb.x0(null, svb.ad, false);
            this.x = this.C ? -1 : svb.x0(null, svb.ad, false);
            this.y = this.C ? -1 : svb.x0(null, svb.bd, false);
        } else {
            if (this.C) {
                Drawable drawable = this.h;
                if (drawable instanceof em7) {
                    Bitmap bitmap = ((em7) drawable).h;
                    this.A = bitmap;
                    if (m14Var3 != null) {
                        TLRPC.ChatTheme chatTheme = m14Var3.d;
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
        this.v = this.C ? -1 : a(svb.Zc, true);
        this.w = this.C ? -1 : a(svb.ad, true);
        this.x = this.C ? -1 : a(svb.ad, true);
        this.y = this.C ? -1 : a(svb.bd, true);
        if (m14Var != null || wallPaper != null) {
            int i = ul.q(this.h)[0];
            n();
            o();
        }
        ep5Var.f = false;
        if (gw1Var.l6 < 0) {
            ep5Var.g = false;
        }
        ep5Var.h = new zg((Object) this, (Object) m14Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            ep5Var.k = new bw1(this);
            ep5Var.i = new yv1(this, b2);
            ep5Var.j = new yv1(this, b);
        } else {
            if (gw1Var.m1 != null) {
                gw1Var.Mc();
            }
            ep5Var.h.run();
        }
        ep5Var.e = true;
        ep5Var.m = this;
        ep5Var.l = (short) 250;
        fp5Var2 = ((e) gw1Var).parentLayout;
        ((ActionBarLayout) fp5Var2).e(ep5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(m14 m14Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        qvb qvbVar;
        SparseIntArray S0;
        int indexOfKey2;
        rvb rvbVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        rvb P0;
        int i4;
        rvb P02;
        m14 m14Var2 = m14Var;
        gw1 gw1Var = this.G;
        if (gw1Var.Ba != null) {
            return;
        }
        this.f = m14Var2;
        this.g = wallPaper;
        Drawable backgroundImage = gw1Var.fragmentView != null ? gw1Var.m1.getBackgroundImage() : null;
        em7 em7Var = backgroundImage instanceof em7 ? (em7) backgroundImage : null;
        int i5 = em7Var != null ? em7Var.g : 0;
        if ((m14Var2 == null || m14Var2.a) && wallPaper == null && (indexOfKey = svb.jm.indexOfKey(svb.cd)) >= 0) {
            svb.jm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (m14Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = svb.s0();
            if (s0 instanceof em7) {
                ((em7) s0).w(i5);
            }
            this.h = null;
            if (svb.I.o() == this.q) {
                P02 = svb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (svb.P0(string) != null && !svb.P0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (svb.P0(string2) != null && svb.P0(string2).o()) {
                    str = string2;
                }
                P02 = this.q ? svb.P0(str) : svb.P0(str2);
            }
            svb.t(P02, false, this.q);
            p(this.h);
            this.s = false;
            t();
            return;
        }
        this.s = false;
        if (a.b != null) {
            svb.J(a.b, false);
        }
        if (m14Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = m14Var2.f;
            rvb i6 = m14Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((l14) m14Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                l14 l14Var = (l14) ((qp5) m14Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = l14Var.b(i7);
                TLRPC.TL_theme tL_theme = ((l14) m14Var2.f.get(z3 ? 1 : 0)).b;
                rvb rvbVar2 = new rvb(svb.P0(svb.q0(b)));
                arrayList = arrayList2;
                qvbVar = rvbVar2.c(l14Var.a(), b, tL_theme, i, true);
                rvbVar2.u(qvbVar.a);
                i6 = rvbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                qvbVar = sparseArray != null ? (qvb) sparseArray.get(((l14) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                S0 = svb.S0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                S0 = str3 != null ? svb.S0(null, str3, strArr) : new SparseIntArray();
            }
            ((l14) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (qvbVar != null) {
                SparseIntArray clone = S0.clone();
                qvbVar.d(S0, clone);
                vwb vwbVar = m14Var2.c;
                if (vwbVar != null && !TextUtils.isEmpty(vwbVar.b) && (rvbVar = qvbVar.b) != null && rvbVar.b == null && !rvbVar.o()) {
                    qvb.g(clone);
                }
                S0 = clone;
            }
            SparseIntArray sparseIntArray = svb.gm;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (S0.indexOfKey(keyAt) < 0 && (indexOfKey2 = S0.indexOfKey(valueAt)) >= 0) {
                    S0.put(keyAt, S0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = svb.fm;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (S0.indexOfKey(i9) < 0) {
                    S0.put(i9, iArr[i9]);
                }
            }
            this.d = S0;
        }
        if (!TextUtils.isEmpty(vg2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.G).currentAccount;
            this.h = jt8.e(drawable2, i4, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = z92.d(this.h, wallPaper, this.q);
        } else {
            if (m14Var2.a) {
                rvb d = m14.d(this.q);
                i3 = ((e) this.G).currentAccount;
                svb.I(d, m14Var2.g(i3, this.q ? 1 : 0), ((l14) m14Var2.f.get(this.q ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int j = j(svb.Ee);
                int j2 = j(svb.Fe);
                int j3 = j(svb.Ge);
                int j4 = j(svb.He);
                em7 em7Var2 = new em7();
                em7Var2.u(m14Var2.j(this.q ? 1 : 0).settings.intensity, em7Var2.t);
                TLRPC.Document e = m14Var2.e();
                if (em7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    em7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    em7Var2.L.p0(em7Var2.M);
                    if (em7Var2.N) {
                        em7Var2.L.I();
                    }
                }
                em7Var2.L.d0(sr5.b(e), "80_80", null, null, null, 0);
                em7Var2.L.N(1);
                em7Var2.L.M(1);
                em7Var2.h();
                em7Var2.p(true, j, j2, j3, j4);
                em7Var2.w(i5);
                int e2 = em7Var2.e();
                boolean z4 = this.q;
                l11 l11Var = new l11((Object) this, (Object) em7Var2, (byte) 19);
                l14 l14Var2 = (l14) m14Var2.f.get(z4 ? 1 : 0);
                if (l14Var2 == null || l14Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = m14Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = l14Var2.c.gift;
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
                    sr5 b2 = sr5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new m12((Object) l11Var, h, (byte) 4);
                    rr5.z().J(imageReceiver2, null);
                }
                m14Var2 = m14Var;
                m14Var2.n(this.q ? 1 : 0, new aw1(this, m14Var2, z2, em7Var2, e2));
                drawable = em7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (em7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new zv1(em7Var, (byte) 0));
                ofFloat.addListener(new cw1(em7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof em7) {
                em7 em7Var3 = (em7) drawable3;
                em7Var3.t(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new zv1(em7Var3, (byte) 1));
                ofFloat2.addListener(new dw1(em7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (m14Var2 != null || this.G.l6 < 0) {
            c = 0;
        } else {
            if (svb.I.o() == this.q) {
                P0 = svb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (svb.P0(string3) != null && !svb.P0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (svb.P0(string4) != null && svb.P0(string4).o()) {
                    str = string4;
                }
                P0 = this.q ? svb.P0(str) : svb.P0(str2);
            }
            c = 0;
            svb.t(P0, false, this.q);
        }
        int i13 = ul.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        gw1 gw1Var = this.G;
        if (gw1Var.Ba == null && this.f == null && this.g == null) {
            boolean z = gw1Var.T7() && !fma.C0;
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        svb.J(a.b, false);
                    }
                    n();
                    o();
                }
                p(svb.s0());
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
            a = a(T7 ? svb.Fa : svb.Zc, true);
        }
        if (this.C) {
            a2 = -1;
        } else {
            a2 = a(T7 ? svb.Fa : svb.ad, true);
        }
        if (this.C) {
            a3 = -1;
        } else {
            a3 = a(T7 ? svb.Ha : svb.ad, true);
        }
        if (!this.C) {
            i2 = a(T7 ? svb.Ga : svb.bd, true);
        }
        if (f != 1.0f) {
            i = qo2.f(f, this.z, i);
            a = qo2.f(f, this.v, a);
            a2 = qo2.f(f, this.w, a2);
            a3 = qo2.f(f, this.x, a3);
            i2 = qo2.f(f, this.y, i2);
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
        svb.C1(a, getDrawable("drawableMsgStickerCheck"));
        svb.C1(a, getDrawable("drawableMsgStickerClock"));
        svb.C1(a, getDrawable("drawableMsgStickerHalfCheck"));
        svb.C1(a, getDrawable("drawableMsgStickerPinned"));
        svb.C1(a, getDrawable("drawableMsgStickerReplies"));
        svb.C1(a, getDrawable("drawableMsgStickerViews"));
        svb.C1(i2, getDrawable("drawableBotInline"));
        svb.C1(i2, getDrawable("drawableBotLink"));
        svb.C1(i2, getDrawable("drawableBotLock"));
        svb.C1(i2, getDrawable("drawable_botInvite"));
        svb.C1(i2, getDrawable("drawableCommentSticker"));
        svb.C1(i2, getDrawable("drawableGoIcon"));
        svb.C1(i2, getDrawable("drawableReplyIcon"));
        svb.C1(i2, getDrawable("drawableShareIcon"));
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

    @Override // nvb
    public final nvb i() {
        return this;
    }
}
