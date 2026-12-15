// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ew1 implements yxb, yb7 {
    public SparseIntArray e;
    public e24 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public z97 m;
    public z97 n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public Bitmap t;
    public int u;
    public boolean v;
    public boolean w;
    public final /* synthetic */ gw1 z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final vha c = new vha();
    public SparseIntArray d = new SparseIntArray();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public boolean j = cyb.I.o();

    public ew1(gw1 gw1Var) {
        int i;
        int i2;
        jzb jzbVar;
        this.z = gw1Var;
        if (q(false)) {
            i = ((e) gw1Var).currentAccount;
            hh2 e = hh2.e(i);
            long j = gw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            jzb jzbVar2 = (jzb) longSparseArray.get(j);
            if (jzbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        jzbVar = new jzb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        jzbVar = new jzb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        jzbVar = new jzb(string, null);
                    }
                    jzbVar2 = jzbVar;
                    longSparseArray.put(j, jzbVar2);
                }
                jzbVar2 = null;
                longSparseArray.put(j, jzbVar2);
            }
            this.f = e.g(jzbVar2);
            i2 = ((e) gw1Var).currentAccount;
            TLRPC.WallPaper c = hh2.e(i2).c(gw1Var.l6);
            this.g = c;
            e24 e24Var = this.f;
            if (e24Var != null || c != null) {
                s(e24Var, c, false);
                bm.f3(new vc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            cyb.r1(true, true);
            return;
        }
        bm.f3(new vc((byte) 18));
    }

    @Override // yxb
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? cyb.I.o() : this.j;
    }

    @Override // yxb
    public final ColorFilter b() {
        return cyb.p3;
    }

    @Override // yxb
    public final Paint c(String str) {
        if (this.f == null && this.h == null && !this.l) {
            return null;
        }
        int i = cyb.a;
        int i2 = 0;
        if (str != null) {
            switch (str) {
                case "paintChatMessageBackgroundSelected":
                    i2 = 3;
                    break;
                case "paintChatActionBackground":
                    i2 = 1;
                    break;
                case "paintChatActionBackgroundSelected":
                    i2 = 2;
                    break;
            }
        }
        return i2 != 0 ? this.c.c(i2) : (Paint) this.b.get(str);
    }

    @Override // yxb
    public final vha d() {
        return (this.f == null && this.h == null && !this.l) ? cyb.X : this.c;
    }

    @Override // yxb
    public final boolean e() {
        return this.z.Q7();
    }

    @Override // yxb
    public final int f(int i) {
        return i(i);
    }

    @Override // yxb
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : cyb.X.e();
    }

    @Override // yxb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // yxb
    public final int i(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = cyb.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return cyb.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = cyb.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? cyb.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // yxb
    public final void j(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // yxb
    public final int k(int i) {
        return l(i, false);
    }

    public final int l(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return cyb.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? cyb.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : cyb.q0();
    }

    public final void n() {
        Drawable z97Var;
        for (Map.Entry entry : cyb.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    z97Var = new z97(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    z97Var = new z97(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    z97Var = new z97(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    z97Var = new z97(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    z97Var = new z97(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    z97Var = new z97(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    z97Var = new z97(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    z97Var = new z97(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    z97Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (z97Var != null) {
                        int intValue = ((Integer) cyb.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            cyb.A1(i(intValue), z97Var);
                            break;
                        }
                    }
                    break;
            }
            if (z97Var != null) {
                this.a.put((String) entry.getKey(), z97Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : cyb.Xl.entrySet()) {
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
            int intValue = ((Integer) cyb.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(i(intValue));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p(Drawable drawable) {
        float f;
        boolean z;
        float f2;
        kx8 kx8Var;
        Bitmap bitmap;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        Drawable drawable2 = drawable;
        gw1 gw1Var = this.z;
        if (gw1Var.Ea != null) {
            return;
        }
        int i3 = bm.q(drawable2)[0];
        int l = l(cyb.Wc, false);
        int i4 = cyb.sd;
        int l2 = l(i4, false);
        if (l != 0 && this.g == null) {
            i3 = l;
        }
        boolean Q7 = gw1Var.Q7();
        if (Q7) {
            i3 = hp2.k(l(cyb.ya, false), l(cyb.oa, false));
        }
        this.u = i3;
        if (drawable2 instanceof ba2) {
            ba2 ba2Var = (ba2) drawable2;
            f = ba2Var.f == null ? ba2Var.d : 0.0f;
            drawable2 = ba2Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !Q7 && ((drawable2 instanceof xn7) || (drawable2 instanceof BitmapDrawable));
        this.v = z2;
        e24 e24Var = this.f;
        if (e24Var != null) {
            TLRPC.ChatTheme chatTheme = e24Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    if (tL_starGiftUnique != null && this.j) {
                        z = true;
                        this.w = z2;
                        if (!z2) {
                            f2 = 0.0f;
                            kx8Var = null;
                            bitmap = null;
                        } else if (drawable2 instanceof BitmapDrawable) {
                            Bitmap bitmap2 = ((BitmapDrawable) drawable2).getBitmap();
                            int i5 = 40;
                            if (bitmap2.getWidth() > bitmap2.getHeight()) {
                                i2 = (int) ((40.0f / bitmap2.getWidth()) * bitmap2.getHeight());
                            } else {
                                i5 = (int) ((40.0f / bitmap2.getHeight()) * bitmap2.getWidth());
                                i2 = 40;
                            }
                            bitmap = Bitmap.createBitmap(i5, i2, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(bitmap);
                            f2 = 0.0f;
                            int width = bitmap2.getWidth();
                            int height = bitmap2.getHeight();
                            Rect rect = this.x;
                            rect.set(0, 0, width, height);
                            Rect rect2 = this.y;
                            rect2.set(0, 0, i5, i2);
                            canvas.drawBitmap(bitmap2, rect, rect2, (Paint) null);
                            Utilities.blurBitmap(bitmap, 3);
                            canvas.drawColor(hp2.o(-16777216, (int) (f * 255.0f)));
                            kx8Var = null;
                        } else {
                            f2 = 0.0f;
                            xn7 xn7Var = (xn7) drawable2;
                            bitmap = xn7Var.h;
                            int i6 = mwa.T;
                            kx8Var = new kx8((Object) xn7Var, (byte) 17);
                            if (z) {
                                bitmap = Bitmap.createBitmap(bitmap);
                                new Canvas(bitmap).drawColor(-870178270);
                            }
                        }
                        vha vhaVar = this.c;
                        vhaVar.h(bitmap, kx8Var);
                        vhaVar.i(1).c.a(i3);
                        vhaVar.i(2).c.a(i3);
                        if (this.v) {
                            ColorMatrix colorMatrix = new ColorMatrix();
                            if (drawable2 instanceof xn7) {
                                if (((xn7) drawable2).s >= f2) {
                                    colorMatrix.setSaturation(1.6f);
                                    bm.o2(colorMatrix, this.j ? 0.97f : 0.92f);
                                    bm.h(colorMatrix, this.j ? 0.12f : -0.06f);
                                } else {
                                    colorMatrix.setSaturation(1.1f);
                                    bm.o2(colorMatrix, this.j ? 0.4f : 0.8f);
                                    bm.h(colorMatrix, this.j ? 0.08f : -0.06f);
                                }
                            } else {
                                colorMatrix.setSaturation(1.6f);
                                bm.o2(colorMatrix, this.j ? 0.9f : 0.84f);
                                bm.h(colorMatrix, this.j ? 0.04f : 0.06f);
                            }
                            vhaVar.f(1, colorMatrix, rv7.d4);
                            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                            bm.i(colorMatrix2, 0.26f);
                            bm.o2(colorMatrix2, 0.92f);
                            vhaVar.f(2, colorMatrix2, rv7.d4);
                        } else {
                            vhaVar.f(1, null, rv7.d4);
                            vhaVar.f(2, null, rv7.d4);
                        }
                        if (this.w) {
                            ColorMatrix colorMatrix3 = new ColorMatrix();
                            bm.i(colorMatrix3, 2.5f);
                            bm.o2(colorMatrix3, 0.75f);
                            i = 3;
                            vhaVar.f(3, colorMatrix3, 64);
                        } else {
                            i = 3;
                            vhaVar.f(3, null, rv7.d4);
                        }
                        if (l2 == 0) {
                            l2 = i(i4);
                        }
                        vhaVar.i(i).c.a(l2);
                    }
                }
            }
            tL_starGiftUnique = null;
            if (tL_starGiftUnique != null) {
                z = true;
                this.w = z2;
                if (!z2) {
                }
                vha vhaVar2 = this.c;
                vhaVar2.h(bitmap, kx8Var);
                vhaVar2.i(1).c.a(i3);
                vhaVar2.i(2).c.a(i3);
                if (this.v) {
                }
                if (this.w) {
                }
                if (l2 == 0) {
                }
                vhaVar2.i(i).c.a(l2);
            }
        }
        z = false;
        this.w = z2;
        if (!z2) {
        }
        vha vhaVar22 = this.c;
        vhaVar22.h(bitmap, kx8Var);
        vhaVar22.i(1).c.a(i3);
        vhaVar22.i(2).c.a(i3);
        if (this.v) {
        }
        if (this.w) {
        }
        if (l2 == 0) {
        }
        vhaVar22.i(i).c.a(l2);
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        gw1 gw1Var = this.z;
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
    
        if (android.text.TextUtils.equals(hh2.h(r15), hh2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(e24 e24Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        fr5 fr5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        fr5 fr5Var2;
        boolean equals;
        gw1 gw1Var = this.z;
        fr5Var = ((e) gw1Var).parentLayout;
        if (fr5Var == null || gw1Var.Ea != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        jzb jzbVar = e24Var != null ? e24Var.c : null;
        e24 e24Var2 = this.f;
        jzb jzbVar2 = e24Var2 != null ? e24Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (jzb.a(jzbVar2, jzbVar) && this.j == booleanValue) {
                sr3 sr3Var = hh2.s;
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
        this.j = booleanValue;
        byb A0 = booleanValue ? cyb.J : cyb.A0();
        er5 er5Var = new er5(A0, A0.Z, A0.o(), !z);
        e24 e24Var3 = this.f;
        if (e24Var3 == null && this.g == null) {
            Drawable q0 = cyb.q0();
            this.v = q0 instanceof xn7;
            p(q0);
            this.o = this.v ? -1 : cyb.v0(null, cyb.Tc, false);
            this.p = this.v ? -1 : cyb.v0(null, cyb.Uc, false);
            this.q = this.v ? -1 : cyb.v0(null, cyb.Uc, false);
            this.r = this.v ? -1 : cyb.v0(null, cyb.Vc, false);
        } else {
            if (this.v) {
                Drawable drawable = this.h;
                if (drawable instanceof xn7) {
                    Bitmap bitmap = ((xn7) drawable).h;
                    this.t = bitmap;
                    if (e24Var3 != null) {
                        TLRPC.ChatTheme chatTheme = e24Var3.d;
                        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                            TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                                tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                                if (tL_starGiftUnique != null && this.j) {
                                    this.t = Bitmap.createBitmap(bitmap);
                                    new Canvas(this.t).drawColor(-870178270);
                                }
                            }
                        }
                        tL_starGiftUnique = null;
                        if (tL_starGiftUnique != null) {
                            this.t = Bitmap.createBitmap(bitmap);
                            new Canvas(this.t).drawColor(-870178270);
                        }
                    }
                }
            }
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                p(drawable2);
            }
        }
        this.s = this.u;
        this.o = this.v ? -1 : l(cyb.Tc, true);
        this.p = this.v ? -1 : l(cyb.Uc, true);
        this.q = this.v ? -1 : l(cyb.Uc, true);
        this.r = this.v ? -1 : l(cyb.Vc, true);
        if (e24Var != null || wallPaper != null) {
            int i = bm.q(this.h)[0];
            n();
            o();
        }
        er5Var.f = false;
        if (gw1Var.l6 < 0) {
            er5Var.g = false;
        }
        er5Var.h = new fh((Object) this, (Object) e24Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            er5Var.k = new bw1(this);
            er5Var.i = new yv1(this, b2);
            er5Var.j = new yv1(this, b);
        } else {
            if (gw1Var.m1 != null) {
                gw1Var.Kc();
            }
            er5Var.h.run();
        }
        er5Var.e = true;
        er5Var.m = this;
        er5Var.l = (short) 250;
        fr5Var2 = ((e) gw1Var).parentLayout;
        ((ActionBarLayout) fr5Var2).e(er5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(e24 e24Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        ayb aybVar;
        SparseIntArray R0;
        int indexOfKey2;
        byb bybVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        byb O0;
        int i4;
        byb O02;
        e24 e24Var2 = e24Var;
        gw1 gw1Var = this.z;
        if (gw1Var.Ea != null) {
            return;
        }
        this.f = e24Var2;
        this.g = wallPaper;
        Drawable backgroundImage = gw1Var.fragmentView != null ? gw1Var.m1.getBackgroundImage() : null;
        xn7 xn7Var = backgroundImage instanceof xn7 ? (xn7) backgroundImage : null;
        int i5 = xn7Var != null ? xn7Var.g : 0;
        if ((e24Var2 == null || e24Var2.a) && wallPaper == null && (indexOfKey = cyb.dm.indexOfKey(cyb.Wc)) >= 0) {
            cyb.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (e24Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable q0 = cyb.q0();
            if (q0 instanceof xn7) {
                ((xn7) q0).x(i5);
            }
            this.h = null;
            if (cyb.I.o() == this.j) {
                O02 = cyb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (cyb.O0(string) != null && !cyb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (cyb.O0(string2) != null && cyb.O0(string2).o()) {
                    str = string2;
                }
                O02 = this.j ? cyb.O0(str) : cyb.O0(str2);
            }
            cyb.q(O02, false, this.j);
            p(this.h);
            this.l = false;
            t();
            return;
        }
        this.l = false;
        if (a.b != null) {
            cyb.G(a.b, false);
        }
        if (e24Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.z).currentAccount;
            boolean z3 = this.j;
            ArrayList arrayList2 = e24Var2.f;
            byb i6 = e24Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((d24) e24Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                d24 d24Var = (d24) ((qr5) e24Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = d24Var.b(i7);
                TLRPC.TL_theme tL_theme = ((d24) e24Var2.f.get(z3 ? 1 : 0)).b;
                byb bybVar2 = new byb(cyb.O0(cyb.o0(b)));
                arrayList = arrayList2;
                aybVar = bybVar2.c(d24Var.a(), b, tL_theme, i, true);
                bybVar2.u(aybVar.a);
                i6 = bybVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                aybVar = sparseArray != null ? (ayb) sparseArray.get(((d24) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                R0 = cyb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                R0 = str3 != null ? cyb.R0(null, str3, strArr) : new SparseIntArray();
            }
            ((d24) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (aybVar != null) {
                SparseIntArray clone = R0.clone();
                aybVar.d(R0, clone);
                jzb jzbVar = e24Var2.c;
                if (jzbVar != null && !TextUtils.isEmpty(jzbVar.b) && (bybVar = aybVar.b) != null && bybVar.b == null && !bybVar.o()) {
                    ayb.g(clone);
                }
                R0 = clone;
            }
            SparseIntArray sparseIntArray = cyb.am;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (R0.indexOfKey(keyAt) < 0 && (indexOfKey2 = R0.indexOfKey(valueAt)) >= 0) {
                    R0.put(keyAt, R0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = cyb.Zl;
            for (int i9 = i2; i9 < iArr.length; i9++) {
                if (R0.indexOfKey(i9) < 0) {
                    R0.put(i9, iArr[i9]);
                }
            }
            this.d = R0;
        }
        if (!TextUtils.isEmpty(hh2.h(this.g))) {
            Drawable drawable2 = this.h;
            i4 = ((e) this.z).currentAccount;
            this.h = jv8.e(drawable2, i4, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = ba2.d(this.h, wallPaper, this.j);
        } else {
            if (e24Var2.a) {
                byb d = e24.d(this.j);
                i3 = ((e) this.z).currentAccount;
                cyb.F(d, e24Var2.g(i3, this.j ? 1 : 0), ((d24) e24Var2.f.get(this.j ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int i10 = i(cyb.ye);
                int i11 = i(cyb.ze);
                int i12 = i(cyb.Ae);
                int i13 = i(cyb.Be);
                xn7 xn7Var2 = new xn7();
                xn7Var2.v(e24Var2.j(this.j ? 1 : 0).settings.intensity, xn7Var2.t);
                TLRPC.Document e = e24Var2.e();
                if (xn7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    xn7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    xn7Var2.L.p0(xn7Var2.M);
                    if (xn7Var2.N) {
                        xn7Var2.L.I();
                    }
                }
                xn7Var2.L.d0(st5.b(e), "80_80", null, null, null, 0);
                xn7Var2.L.N(1);
                xn7Var2.L.M(1);
                xn7Var2.i();
                xn7Var2.q(true, i10, i11, i12, i13);
                xn7Var2.x(i5);
                int f = xn7Var2.f();
                boolean z4 = this.j;
                q11 q11Var = new q11((Object) this, (Object) xn7Var2, (byte) 19);
                d24 d24Var2 = (d24) e24Var2.f.get(z4 ? 1 : 0);
                if (d24Var2 == null || d24Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = e24Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = d24Var2.c.gift;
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
                    st5 b2 = st5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new m12((Object) q11Var, h, (byte) 4);
                    rt5.z().J(imageReceiver2, null);
                }
                e24Var2 = e24Var;
                e24Var2.n(this.j ? 1 : 0, new aw1(this, e24Var2, z2, xn7Var2, f));
                drawable = xn7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (xn7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new zv1(xn7Var, (byte) 0));
                ofFloat.addListener(new cw1(xn7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof xn7) {
                xn7 xn7Var3 = (xn7) drawable3;
                xn7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new zv1(xn7Var3, (byte) 1));
                ofFloat2.addListener(new dw1(xn7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (e24Var2 != null || this.z.l6 < 0) {
            c = 0;
        } else {
            if (cyb.I.o() == this.j) {
                O0 = cyb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (cyb.O0(string3) != null && !cyb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (cyb.O0(string4) != null && cyb.O0(string4).o()) {
                    str = string4;
                }
                O0 = this.j ? cyb.O0(str) : cyb.O0(str2);
            }
            c = 0;
            cyb.q(O0, false, this.j);
        }
        int i17 = bm.q(this.h)[c];
        n();
        o();
        p(this.h);
        u(1.0f);
    }

    public final void t() {
        gw1 gw1Var = this.z;
        if (gw1Var.Ea == null && this.f == null && this.g == null) {
            boolean z = gw1Var.Q7() && !goa.C0;
            if (z || this.l) {
                this.l = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        cyb.G(a.b, false);
                    }
                    n();
                    o();
                }
                p(cyb.q0());
                u(1.0f);
            }
        }
    }

    public final void u(float f) {
        int l;
        int l2;
        int l3;
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.u;
        boolean Q7 = this.z.Q7();
        int i2 = -1;
        if (this.v) {
            l = -1;
        } else {
            l = l(Q7 ? cyb.za : cyb.Tc, true);
        }
        if (this.v) {
            l2 = -1;
        } else {
            l2 = l(Q7 ? cyb.za : cyb.Uc, true);
        }
        if (this.v) {
            l3 = -1;
        } else {
            l3 = l(Q7 ? cyb.Ba : cyb.Uc, true);
        }
        if (!this.v) {
            i2 = l(Q7 ? cyb.Aa : cyb.Vc, true);
        }
        if (f != 1.0f) {
            i = hp2.f(f, this.s, i);
            l = hp2.f(f, this.o, l);
            l2 = hp2.f(f, this.p, l2);
            l3 = hp2.f(f, this.q, l3);
            i2 = hp2.f(f, this.r, i2);
        }
        boolean z = this.v;
        vha vhaVar = this.c;
        if (!z) {
            vhaVar.i(1).c.a(i);
            vhaVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        cyb.A1(l, getDrawable("drawableMsgStickerCheck"));
        cyb.A1(l, getDrawable("drawableMsgStickerClock"));
        cyb.A1(l, getDrawable("drawableMsgStickerHalfCheck"));
        cyb.A1(l, getDrawable("drawableMsgStickerPinned"));
        cyb.A1(l, getDrawable("drawableMsgStickerReplies"));
        cyb.A1(l, getDrawable("drawableMsgStickerViews"));
        cyb.A1(i2, getDrawable("drawableBotInline"));
        cyb.A1(i2, getDrawable("drawableBotLink"));
        cyb.A1(i2, getDrawable("drawableBotLock"));
        cyb.A1(i2, getDrawable("drawable_botInvite"));
        cyb.A1(i2, getDrawable("drawableCommentSticker"));
        cyb.A1(i2, getDrawable("drawableGoIcon"));
        cyb.A1(i2, getDrawable("drawableReplyIcon"));
        cyb.A1(i2, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.t : null;
        vhaVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (vhaVar.h == bitmap2 && (bitmap2 == null || vhaVar.i == f)) {
            return;
        }
        vhaVar.h = bitmap2;
        vhaVar.i = f;
        vhaVar.j++;
    }

    @Override // yxb
    public final yxb h() {
        return this;
    }
}
