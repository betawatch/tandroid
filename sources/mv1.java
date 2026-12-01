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
import android.view.View;
import java.io.File;
import java.lang.ref.WeakReference;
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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mv1 implements atb, x87 {
    public Bitmap A;
    public int B;
    public boolean C;
    public boolean D;
    public final /* synthetic */ ov1 G;
    public SparseIntArray e;
    public m04 f;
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
    public y67 t;
    public y67 u;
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
    public boolean q = etb.I.o();

    public mv1(ov1 ov1Var) {
        int i;
        int i2;
        hub hubVar;
        this.G = ov1Var;
        if (p(false)) {
            i = ((e) ov1Var).currentAccount;
            dg2 e = dg2.e(i);
            long j = ov1Var.l6;
            LongSparseArray longSparseArray = e.h;
            hub hubVar2 = (hub) longSparseArray.get(j);
            if (hubVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        hubVar = new hub(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        hubVar = new hub(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        hubVar = new hub(string, null);
                    }
                    hubVar2 = hubVar;
                    longSparseArray.put(j, hubVar2);
                }
                hubVar2 = null;
                longSparseArray.put(j, hubVar2);
            }
            this.f = e.g(hubVar2);
            i2 = ((e) ov1Var).currentAccount;
            TLRPC.WallPaper c = dg2.e(i2).c(ov1Var.l6);
            this.g = c;
            m04 m04Var = this.f;
            if (m04Var != null || c != null) {
                r(m04Var, c, false);
                gl.d3(new jc((byte) 18));
            }
        }
        s();
        if (ThemeEditorView.p == null) {
            etb.r1(true, true);
            return;
        }
        gl.d3(new jc((byte) 18));
    }

    public final int a(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return etb.w0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? etb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // atb
    public final boolean b() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? etb.I.o() : this.q;
    }

    @Override // atb
    public final void c(float f, float f2, int i, int i2) {
        Bitmap bitmap;
        BitmapShader bitmapShader;
        if (this.h == null || (bitmap = this.j) == null || (bitmapShader = this.n) == null) {
            etb.q(f, f2, i, i2);
            return;
        }
        boolean z = this.p;
        Matrix matrix = this.c;
        if (z) {
            etb.r(this.k, this.o, matrix, i, i2, f, f2);
        } else {
            etb.r(bitmap, bitmapShader, matrix, i, i2, f, f2);
        }
    }

    @Override // atb
    public final ColorFilter d() {
        return etb.v3;
    }

    @Override // atb
    public final Paint e(String str) {
        if (this.f == null && this.h == null && !this.s) {
            return null;
        }
        return (Paint) this.b.get(str);
    }

    @Override // atb
    public final boolean f() {
        return this.G.T7();
    }

    @Override // atb
    public final int g(int i) {
        return i(i);
    }

    @Override // atb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // atb
    public final boolean h() {
        return (this.h != null || this.s) ? this.n != null : etb.b1();
    }

    @Override // atb
    public final int i(int i) {
        int indexOfKey;
        Integer y0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.s && (y0 = etb.y0(i, this)) != null) {
            return y0.intValue();
        }
        if (this.f == null) {
            return etb.w0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = etb.im.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? etb.w0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // atb
    public final void j(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // atb
    public final int k(int i) {
        return a(i, false);
    }

    public final Drawable l() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : etb.s0();
    }

    public final void m() {
        Drawable y67Var;
        for (Map.Entry entry : etb.dm.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    y67Var = new y67(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    y67Var = new y67(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    y67Var = new y67(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    y67Var = new y67(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    y67Var = new y67(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    y67Var = new y67(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    y67Var = new y67(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    y67Var = new y67(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    y67Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (y67Var != null) {
                        int intValue = ((Integer) etb.em.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            etb.A1(i(intValue), y67Var);
                            break;
                        }
                    }
                    break;
            }
            if (y67Var != null) {
                this.a.put((String) entry.getKey(), y67Var);
            }
        }
    }

    public final void n() {
        Paint paint;
        for (Map.Entry entry : etb.fm.entrySet()) {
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
            int intValue = ((Integer) etb.gm.get((String) entry.getKey())).intValue();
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
        ov1 ov1Var = this.G;
        if (ov1Var.Ba != null) {
            return;
        }
        int i2 = gl.q(drawable2)[0];
        int a = a(etb.cd, false);
        int i3 = etb.yd;
        int a2 = a(i3, false);
        if (a != 0 && this.g == null) {
            i2 = a;
        }
        boolean T7 = ov1Var.T7();
        if (T7) {
            i2 = yn2.k(a(etb.Ea, false), a(etb.ua, false));
        }
        this.B = i2;
        if (drawable2 instanceof h92) {
            h92 h92Var = (h92) drawable2;
            f = h92Var.f == null ? h92Var.d : 0.0f;
            drawable2 = h92Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !T7 && ((drawable2 instanceof tk7) || (drawable2 instanceof BitmapDrawable)) && wja.o() != 0;
        this.C = z2;
        m04 m04Var = this.f;
        if (m04Var != null) {
            TLRPC.ChatTheme chatTheme = m04Var.d;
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
                                this.m.drawColor(yn2.o(-16777216, (int) (f * 255.0f)));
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
                                Bitmap bitmap3 = ((tk7) drawable2).k;
                                this.k = bitmap3;
                                if (z) {
                                    this.k = Bitmap.createBitmap(bitmap3);
                                    new Canvas(this.k).drawColor(-870178270);
                                }
                                this.m = new Canvas(this.j);
                                rect2.set(0, 0, this.k.getWidth(), this.k.getHeight());
                                rect.set(0, 0, this.j.getWidth(), this.j.getHeight());
                                this.m.drawBitmap(this.k, rect2, rect, (Paint) null);
                                this.m.drawColor(yn2.o(-16777216, (int) (f * 255.0f)));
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
                                if (drawable2 instanceof tk7) {
                                    if (((tk7) drawable2).q >= f2) {
                                        colorMatrix.setSaturation(1.6f);
                                        gl.m2(colorMatrix, this.q ? 0.97f : 0.92f);
                                        gl.h(colorMatrix, this.q ? 0.12f : -0.06f);
                                    } else {
                                        colorMatrix.setSaturation(1.1f);
                                        gl.m2(colorMatrix, this.q ? 0.4f : 0.8f);
                                        gl.h(colorMatrix, this.q ? 0.08f : -0.06f);
                                    }
                                } else {
                                    colorMatrix.setSaturation(1.6f);
                                    gl.m2(colorMatrix, this.q ? 0.9f : 0.84f);
                                    gl.h(colorMatrix, this.q ? 0.04f : 0.06f);
                                }
                                e.setAlpha(or7.d4);
                                e.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                                e.setShader(this.o);
                                e.setFilterBitmap(true);
                                e3.setAlpha(or7.d4);
                                ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                                gl.i(colorMatrix2, 0.26f);
                                gl.m2(colorMatrix2, 0.92f);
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
                        gl.i(colorMatrix3, 2.5f);
                        gl.m2(colorMatrix3, 0.75f);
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
        ov1 ov1Var = this.G;
        if (ov1Var.h != null) {
            return false;
        }
        if (z) {
            return (ov1Var.e != null || (user = ov1Var.f) == null || user.bot) ? false : true;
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
    
        if (android.text.TextUtils.equals(dg2.h(r15), dg2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(m04 m04Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        wn5 wn5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        wn5 wn5Var2;
        boolean equals;
        ov1 ov1Var = this.G;
        wn5Var = ((e) ov1Var).parentLayout;
        if (wn5Var == null || ov1Var.Ba != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.q;
        hub hubVar = m04Var != null ? m04Var.c : null;
        m04 m04Var2 = this.f;
        hub hubVar2 = m04Var2 != null ? m04Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!p(false)) {
                return;
            }
            if (hub.a(hubVar2, hubVar) && this.q == booleanValue) {
                zp3 zp3Var = dg2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(h92.e(wallPaper.settings), h92.e(wallPaper2.settings))) {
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
        dtb B0 = booleanValue ? etb.J : etb.B0();
        vn5 vn5Var = new vn5(B0, B0.Z, B0.o(), !z);
        m04 m04Var3 = this.f;
        if (m04Var3 == null && this.g == null) {
            Drawable s0 = etb.s0();
            this.C = s0 instanceof tk7;
            o(s0);
            this.v = this.C ? -1 : etb.w0(null, etb.Zc, false);
            this.w = this.C ? -1 : etb.w0(null, etb.ad, false);
            this.x = this.C ? -1 : etb.w0(null, etb.ad, false);
            this.y = this.C ? -1 : etb.w0(null, etb.bd, false);
        } else {
            if (this.C) {
                Drawable drawable = this.h;
                if (drawable instanceof tk7) {
                    Bitmap bitmap = ((tk7) drawable).k;
                    this.A = bitmap;
                    if (m04Var3 != null) {
                        TLRPC.ChatTheme chatTheme = m04Var3.d;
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
        this.v = this.C ? -1 : a(etb.Zc, true);
        this.w = this.C ? -1 : a(etb.ad, true);
        this.x = this.C ? -1 : a(etb.ad, true);
        this.y = this.C ? -1 : a(etb.bd, true);
        if (m04Var != null || wallPaper != null) {
            int i = gl.q(this.h)[0];
            m();
            n();
        }
        vn5Var.f = false;
        if (ov1Var.l6 < 0) {
            vn5Var.g = false;
        }
        vn5Var.h = new kg((Object) this, (Object) m04Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            vn5Var.k = new jv1(this);
            vn5Var.i = new gv1(this, b2);
            vn5Var.j = new gv1(this, b);
        } else {
            if (ov1Var.m1 != null) {
                ov1Var.Kc();
            }
            vn5Var.h.run();
        }
        vn5Var.e = true;
        vn5Var.m = this;
        vn5Var.l = (short) 250;
        wn5Var2 = ((e) ov1Var).parentLayout;
        ((ActionBarLayout) wn5Var2).e(vn5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(m04 m04Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        ctb ctbVar;
        SparseIntArray R0;
        int indexOfKey2;
        dtb dtbVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        dtb O0;
        int i4;
        dtb O02;
        m04 m04Var2 = m04Var;
        ov1 ov1Var = this.G;
        if (ov1Var.Ba != null) {
            return;
        }
        this.f = m04Var2;
        this.g = wallPaper;
        Drawable backgroundImage = ov1Var.fragmentView != null ? ov1Var.m1.getBackgroundImage() : null;
        tk7 tk7Var = backgroundImage instanceof tk7 ? (tk7) backgroundImage : null;
        int i5 = tk7Var != null ? tk7Var.i : 0;
        if ((m04Var2 == null || m04Var2.a) && wallPaper == null && (indexOfKey = etb.lm.indexOfKey(etb.cd)) >= 0) {
            etb.lm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (m04Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable s0 = etb.s0();
            if (s0 instanceof tk7) {
                ((tk7) s0).t(i5);
            }
            this.h = null;
            if (etb.I.o() == this.q) {
                O02 = etb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (etb.O0(string) != null && !etb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (etb.O0(string2) != null && etb.O0(string2).o()) {
                    str = string2;
                }
                O02 = this.q ? etb.O0(str) : etb.O0(str2);
            }
            etb.t(O02, false, this.q);
            o(this.h);
            this.s = false;
            s();
            return;
        }
        this.s = false;
        if (a.b != null) {
            etb.J(a.b, false);
        }
        if (m04Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.G).currentAccount;
            boolean z3 = this.q;
            ArrayList arrayList2 = m04Var2.f;
            dtb i6 = m04Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((l04) m04Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                l04 l04Var = (l04) ((ho5) m04Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = l04Var.b(i7);
                TLRPC.TL_theme tL_theme = ((l04) m04Var2.f.get(z3 ? 1 : 0)).b;
                dtb dtbVar2 = new dtb(etb.O0(etb.q0(b)));
                arrayList = arrayList2;
                ctbVar = dtbVar2.c(l04Var.a(), b, tL_theme, i, true);
                dtbVar2.u(ctbVar.a);
                i6 = dtbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                ctbVar = sparseArray != null ? (ctb) sparseArray.get(((l04) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                R0 = etb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                R0 = str3 != null ? etb.R0(null, str3, strArr) : new SparseIntArray();
            }
            ((l04) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (ctbVar != null) {
                SparseIntArray clone = R0.clone();
                ctbVar.d(R0, clone);
                hub hubVar = m04Var2.c;
                if (hubVar != null && !TextUtils.isEmpty(hubVar.b) && (dtbVar = ctbVar.b) != null && dtbVar.b == null && !dtbVar.o()) {
                    ctb.g(clone);
                }
                R0 = clone;
            }
            SparseIntArray sparseIntArray = etb.im;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (R0.indexOfKey(keyAt) < 0 && (indexOfKey2 = R0.indexOfKey(valueAt)) >= 0) {
                    R0.put(keyAt, R0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = etb.hm;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (R0.indexOfKey(i9) < 0) {
                    R0.put(i9, iArr[i9]);
                }
            }
            this.d = R0;
        }
        if (!TextUtils.isEmpty(dg2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.G).currentAccount;
            this.h = er8.e(drawable2, i4, this.g, this.q);
        } else if (wallPaper != null) {
            this.h = h92.d(this.h, wallPaper, this.q);
        } else {
            if (m04Var2.a) {
                dtb d = m04.d(this.q);
                i3 = ((e) this.G).currentAccount;
                etb.I(d, m04Var2.g(i3, this.q ? 1 : 0), ((l04) m04Var2.f.get(this.q ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int i10 = i(etb.Ee);
                int i11 = i(etb.Fe);
                int i12 = i(etb.Ge);
                int i13 = i(etb.He);
                tk7 tk7Var2 = new tk7();
                tk7Var2.r(m04Var2.j(this.q ? 1 : 0).settings.intensity, tk7Var2.u);
                TLRPC.Document e = m04Var2.e();
                if (tk7Var2.y == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    tk7Var2.y = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    WeakReference weakReference = tk7Var2.c;
                    if (weakReference != null) {
                        tk7Var2.y.p0((View) weakReference.get());
                    }
                    if (tk7Var2.T) {
                        tk7Var2.y.I();
                    }
                }
                tk7Var2.y.d0(iq5.b(e), "80_80", null, null, null, 0);
                tk7Var2.y.N(1);
                tk7Var2.y.M(1);
                tk7Var2.n(true, i10, i11, i12, i13);
                tk7Var2.t(i5);
                int f = tk7Var2.f();
                boolean z4 = this.q;
                t01 t01Var = new t01((Object) this, (Object) tk7Var2, (byte) 19);
                l04 l04Var2 = (l04) m04Var2.f.get(z4 ? 1 : 0);
                if (l04Var2 == null || l04Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = m04Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = l04Var2.c.gift;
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
                    iq5 b2 = iq5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new u02((Object) t01Var, h, (byte) 4);
                    hq5.z().I(imageReceiver2, null);
                }
                m04Var2 = m04Var;
                m04Var2.n(this.q ? 1 : 0, new iv1(this, m04Var2, z2, tk7Var2, f));
                drawable = tk7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.r = new AnimatorSet();
            if (tk7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new hv1(tk7Var, (byte) 0));
                ofFloat.addListener(new kv1(tk7Var));
                ofFloat.setDuration(200L);
                this.r.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof tk7) {
                tk7 tk7Var3 = (tk7) drawable3;
                tk7Var3.q(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new hv1(tk7Var3, (byte) 1));
                ofFloat2.addListener(new lv1(tk7Var3));
                ofFloat2.setDuration(250L);
                this.r.playTogether(ofFloat2);
            }
            this.r.start();
        }
        if (m04Var2 != null || this.G.l6 < 0) {
            c = 0;
        } else {
            if (etb.I.o() == this.q) {
                O0 = etb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (etb.O0(string3) != null && !etb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (etb.O0(string4) != null && etb.O0(string4).o()) {
                    str = string4;
                }
                O0 = this.q ? etb.O0(str) : etb.O0(str2);
            }
            c = 0;
            etb.t(O0, false, this.q);
        }
        int i17 = gl.q(this.h)[c];
        m();
        n();
        o(this.h);
        t(1.0f);
    }

    public final void s() {
        ov1 ov1Var = this.G;
        if (ov1Var.Ba == null && this.f == null && this.g == null) {
            boolean z = ov1Var.T7() && !wja.D0;
            if (z || this.s) {
                this.s = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        etb.J(a.b, false);
                    }
                    m();
                    n();
                }
                o(etb.s0());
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
            a = a(T7 ? etb.Fa : etb.Zc, true);
        }
        if (this.C) {
            a2 = -1;
        } else {
            a2 = a(T7 ? etb.Fa : etb.ad, true);
        }
        if (this.C) {
            a3 = -1;
        } else {
            a3 = a(T7 ? etb.Ha : etb.ad, true);
        }
        if (!this.C) {
            i2 = a(T7 ? etb.Ga : etb.bd, true);
        }
        if (f != 1.0f) {
            i = yn2.f(f, this.z, i);
            a = yn2.f(f, this.v, a);
            a2 = yn2.f(f, this.w, a2);
            a3 = yn2.f(f, this.x, a3);
            i2 = yn2.f(f, this.y, i2);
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
        etb.A1(a, getDrawable("drawableMsgStickerCheck"));
        etb.A1(a, getDrawable("drawableMsgStickerClock"));
        etb.A1(a, getDrawable("drawableMsgStickerHalfCheck"));
        etb.A1(a, getDrawable("drawableMsgStickerPinned"));
        etb.A1(a, getDrawable("drawableMsgStickerReplies"));
        etb.A1(a, getDrawable("drawableMsgStickerViews"));
        etb.A1(i2, getDrawable("drawableBotInline"));
        etb.A1(i2, getDrawable("drawableBotLink"));
        etb.A1(i2, getDrawable("drawableBotLock"));
        etb.A1(i2, getDrawable("drawable_botInvite"));
        etb.A1(i2, getDrawable("drawableCommentSticker"));
        etb.A1(i2, getDrawable("drawableGoIcon"));
        etb.A1(i2, getDrawable("drawableReplyIcon"));
        etb.A1(i2, getDrawable("drawableShareIcon"));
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
