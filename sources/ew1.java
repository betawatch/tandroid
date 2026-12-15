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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ew1 implements rxb, ub7 {
    public SparseIntArray e;
    public c24 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public w97 m;
    public w97 n;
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
    public final sha c = new sha();
    public SparseIntArray d = new SparseIntArray();
    public final Rect x = new Rect();
    public final Rect y = new Rect();
    public boolean j = vxb.I.o();

    public ew1(gw1 gw1Var) {
        int i;
        int i2;
        czb czbVar;
        this.z = gw1Var;
        if (q(false)) {
            i = ((e) gw1Var).currentAccount;
            hh2 e = hh2.e(i);
            long j = gw1Var.l6;
            LongSparseArray longSparseArray = e.h;
            czb czbVar2 = (czb) longSparseArray.get(j);
            if (czbVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        czbVar = new czb(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        czbVar = new czb(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        czbVar = new czb(string, null);
                    }
                    czbVar2 = czbVar;
                    longSparseArray.put(j, czbVar2);
                }
                czbVar2 = null;
                longSparseArray.put(j, czbVar2);
            }
            this.f = e.g(czbVar2);
            i2 = ((e) gw1Var).currentAccount;
            TLRPC.WallPaper c = hh2.e(i2).c(gw1Var.l6);
            this.g = c;
            c24 c24Var = this.f;
            if (c24Var != null || c != null) {
                s(c24Var, c, false);
                bm.f3(new vc((byte) 18));
            }
        }
        t();
        if (ThemeEditorView.p == null) {
            vxb.r1(true, true);
            return;
        }
        bm.f3(new vc((byte) 18));
    }

    @Override // rxb
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? vxb.I.o() : this.j;
    }

    @Override // rxb
    public final ColorFilter b() {
        return vxb.p3;
    }

    @Override // rxb
    public final Paint c(String str) {
        if (this.f == null && this.h == null && !this.l) {
            return null;
        }
        int i = vxb.a;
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

    @Override // rxb
    public final sha d() {
        return (this.f == null && this.h == null && !this.l) ? vxb.X : this.c;
    }

    @Override // rxb
    public final boolean e() {
        return this.z.Q7();
    }

    @Override // rxb
    public final int f(int i) {
        return i(i);
    }

    @Override // rxb
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : vxb.X.e();
    }

    @Override // rxb
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // rxb
    public final int i(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = vxb.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return vxb.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = vxb.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? vxb.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // rxb
    public final void j(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // rxb
    public final int k(int i) {
        return l(i, false);
    }

    public final int l(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return vxb.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? vxb.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : vxb.q0();
    }

    public final void n() {
        Drawable w97Var;
        for (Map.Entry entry : vxb.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    w97Var = new w97(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    w97Var = new w97(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    w97Var = new w97(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    w97Var = new w97(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    w97Var = new w97(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    w97Var = new w97(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    w97Var = new w97(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    w97Var = new w97(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    w97Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (w97Var != null) {
                        int intValue = ((Integer) vxb.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            vxb.A1(i(intValue), w97Var);
                            break;
                        }
                    }
                    break;
            }
            if (w97Var != null) {
                this.a.put((String) entry.getKey(), w97Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : vxb.Xl.entrySet()) {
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
            int intValue = ((Integer) vxb.Yl.get((String) entry.getKey())).intValue();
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
        hx8 hx8Var;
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
        int l = l(vxb.Wc, false);
        int i4 = vxb.sd;
        int l2 = l(i4, false);
        if (l != 0 && this.g == null) {
            i3 = l;
        }
        boolean Q7 = gw1Var.Q7();
        if (Q7) {
            i3 = hp2.k(l(vxb.ya, false), l(vxb.oa, false));
        }
        this.u = i3;
        if (drawable2 instanceof ba2) {
            ba2 ba2Var = (ba2) drawable2;
            f = ba2Var.f == null ? ba2Var.d : 0.0f;
            drawable2 = ba2Var.c(false);
        } else {
            f = 0.0f;
        }
        boolean z2 = !Q7 && ((drawable2 instanceof un7) || (drawable2 instanceof BitmapDrawable));
        this.v = z2;
        c24 c24Var = this.f;
        if (c24Var != null) {
            TLRPC.ChatTheme chatTheme = c24Var.d;
            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
                if (starGift instanceof TL_stars.TL_starGiftUnique) {
                    tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    if (tL_starGiftUnique != null && this.j) {
                        z = true;
                        this.w = z2;
                        if (!z2) {
                            f2 = 0.0f;
                            hx8Var = null;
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
                            hx8Var = null;
                        } else {
                            f2 = 0.0f;
                            un7 un7Var = (un7) drawable2;
                            bitmap = un7Var.h;
                            int i6 = jwa.T;
                            hx8Var = new hx8((Object) un7Var, (byte) 17);
                            if (z) {
                                bitmap = Bitmap.createBitmap(bitmap);
                                new Canvas(bitmap).drawColor(-870178270);
                            }
                        }
                        sha shaVar = this.c;
                        shaVar.h(bitmap, hx8Var);
                        shaVar.i(1).c.a(i3);
                        shaVar.i(2).c.a(i3);
                        if (this.v) {
                            ColorMatrix colorMatrix = new ColorMatrix();
                            if (drawable2 instanceof un7) {
                                if (((un7) drawable2).s >= f2) {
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
                            shaVar.f(1, colorMatrix, ov7.d4);
                            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
                            bm.i(colorMatrix2, 0.26f);
                            bm.o2(colorMatrix2, 0.92f);
                            shaVar.f(2, colorMatrix2, ov7.d4);
                        } else {
                            shaVar.f(1, null, ov7.d4);
                            shaVar.f(2, null, ov7.d4);
                        }
                        if (this.w) {
                            ColorMatrix colorMatrix3 = new ColorMatrix();
                            bm.i(colorMatrix3, 2.5f);
                            bm.o2(colorMatrix3, 0.75f);
                            i = 3;
                            shaVar.f(3, colorMatrix3, 64);
                        } else {
                            i = 3;
                            shaVar.f(3, null, ov7.d4);
                        }
                        if (l2 == 0) {
                            l2 = i(i4);
                        }
                        shaVar.i(i).c.a(l2);
                    }
                }
            }
            tL_starGiftUnique = null;
            if (tL_starGiftUnique != null) {
                z = true;
                this.w = z2;
                if (!z2) {
                }
                sha shaVar2 = this.c;
                shaVar2.h(bitmap, hx8Var);
                shaVar2.i(1).c.a(i3);
                shaVar2.i(2).c.a(i3);
                if (this.v) {
                }
                if (this.w) {
                }
                if (l2 == 0) {
                }
                shaVar2.i(i).c.a(l2);
            }
        }
        z = false;
        this.w = z2;
        if (!z2) {
        }
        sha shaVar22 = this.c;
        shaVar22.h(bitmap, hx8Var);
        shaVar22.i(1).c.a(i3);
        shaVar22.i(2).c.a(i3);
        if (this.v) {
        }
        if (this.w) {
        }
        if (l2 == 0) {
        }
        shaVar22.i(i).c.a(l2);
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
    public final void r(c24 c24Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        dr5 dr5Var;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        dr5 dr5Var2;
        boolean equals;
        gw1 gw1Var = this.z;
        dr5Var = ((e) gw1Var).parentLayout;
        if (dr5Var == null || gw1Var.Ea != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        czb czbVar = c24Var != null ? c24Var.c : null;
        c24 c24Var2 = this.f;
        czb czbVar2 = c24Var2 != null ? c24Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (czb.a(czbVar2, czbVar) && this.j == booleanValue) {
                qr3 qr3Var = hh2.s;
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
        uxb A0 = booleanValue ? vxb.J : vxb.A0();
        cr5 cr5Var = new cr5(A0, A0.Z, A0.o(), !z);
        c24 c24Var3 = this.f;
        if (c24Var3 == null && this.g == null) {
            Drawable q0 = vxb.q0();
            this.v = q0 instanceof un7;
            p(q0);
            this.o = this.v ? -1 : vxb.v0(null, vxb.Tc, false);
            this.p = this.v ? -1 : vxb.v0(null, vxb.Uc, false);
            this.q = this.v ? -1 : vxb.v0(null, vxb.Uc, false);
            this.r = this.v ? -1 : vxb.v0(null, vxb.Vc, false);
        } else {
            if (this.v) {
                Drawable drawable = this.h;
                if (drawable instanceof un7) {
                    Bitmap bitmap = ((un7) drawable).h;
                    this.t = bitmap;
                    if (c24Var3 != null) {
                        TLRPC.ChatTheme chatTheme = c24Var3.d;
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
        this.o = this.v ? -1 : l(vxb.Tc, true);
        this.p = this.v ? -1 : l(vxb.Uc, true);
        this.q = this.v ? -1 : l(vxb.Uc, true);
        this.r = this.v ? -1 : l(vxb.Vc, true);
        if (c24Var != null || wallPaper != null) {
            int i = bm.q(this.h)[0];
            n();
            o();
        }
        cr5Var.f = false;
        if (gw1Var.l6 < 0) {
            cr5Var.g = false;
        }
        cr5Var.h = new fh((Object) this, (Object) c24Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            cr5Var.k = new bw1(this);
            cr5Var.i = new yv1(this, b2);
            cr5Var.j = new yv1(this, b);
        } else {
            if (gw1Var.m1 != null) {
                gw1Var.Kc();
            }
            cr5Var.h.run();
        }
        cr5Var.e = true;
        cr5Var.m = this;
        cr5Var.l = (short) 250;
        dr5Var2 = ((e) gw1Var).parentLayout;
        ((ActionBarLayout) dr5Var2).e(cr5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(c24 c24Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        ArrayList arrayList;
        txb txbVar;
        SparseIntArray R0;
        int indexOfKey2;
        uxb uxbVar;
        boolean z2;
        Drawable drawable;
        int i3;
        char c;
        uxb O0;
        int i4;
        uxb O02;
        c24 c24Var2 = c24Var;
        gw1 gw1Var = this.z;
        if (gw1Var.Ea != null) {
            return;
        }
        this.f = c24Var2;
        this.g = wallPaper;
        Drawable backgroundImage = gw1Var.fragmentView != null ? gw1Var.m1.getBackgroundImage() : null;
        un7 un7Var = backgroundImage instanceof un7 ? (un7) backgroundImage : null;
        int i5 = un7Var != null ? un7Var.g : 0;
        if ((c24Var2 == null || c24Var2.a) && wallPaper == null && (indexOfKey = vxb.dm.indexOfKey(vxb.Wc)) >= 0) {
            vxb.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (c24Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable q0 = vxb.q0();
            if (q0 instanceof un7) {
                ((un7) q0).x(i5);
            }
            this.h = null;
            if (vxb.I.o() == this.j) {
                O02 = vxb.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (vxb.O0(string) != null && !vxb.O0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (vxb.O0(string2) != null && vxb.O0(string2).o()) {
                    str = string2;
                }
                O02 = this.j ? vxb.O0(str) : vxb.O0(str2);
            }
            vxb.q(O02, false, this.j);
            p(this.h);
            this.l = false;
            t();
            return;
        }
        this.l = false;
        if (a.b != null) {
            vxb.G(a.b, false);
        }
        if (c24Var2 == null) {
            this.d = new SparseIntArray();
            i2 = 0;
        } else {
            i = ((e) this.z).currentAccount;
            boolean z3 = this.j;
            ArrayList arrayList2 = c24Var2.f;
            uxb i6 = c24Var2.i(z3 ? 1 : 0);
            if (i6 == null) {
                int i7 = ((b24) c24Var2.f.get(z3 ? 1 : 0)).d;
                i2 = 0;
                b24 b24Var = (b24) ((or5) c24Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = b24Var.b(i7);
                TLRPC.TL_theme tL_theme = ((b24) c24Var2.f.get(z3 ? 1 : 0)).b;
                uxb uxbVar2 = new uxb(vxb.O0(vxb.o0(b)));
                arrayList = arrayList2;
                txbVar = uxbVar2.c(b24Var.a(), b, tL_theme, i, true);
                uxbVar2.u(txbVar.a);
                i6 = uxbVar2;
            } else {
                i2 = 0;
                arrayList = arrayList2;
                SparseArray sparseArray = i6.b0;
                txbVar = sparseArray != null ? (txb) sparseArray.get(((b24) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (i6.b != null) {
                R0 = vxb.R0(new File(i6.b), null, strArr);
            } else {
                String str3 = i6.d;
                R0 = str3 != null ? vxb.R0(null, str3, strArr) : new SparseIntArray();
            }
            ((b24) arrayList.get(z3 ? 1 : 0)).g = strArr[i2];
            if (txbVar != null) {
                SparseIntArray clone = R0.clone();
                txbVar.d(R0, clone);
                czb czbVar = c24Var2.c;
                if (czbVar != null && !TextUtils.isEmpty(czbVar.b) && (uxbVar = txbVar.b) != null && uxbVar.b == null && !uxbVar.o()) {
                    txb.g(clone);
                }
                R0 = clone;
            }
            SparseIntArray sparseIntArray = vxb.am;
            for (int i8 = i2; i8 < sparseIntArray.size(); i8++) {
                int keyAt = sparseIntArray.keyAt(i8);
                int valueAt = sparseIntArray.valueAt(i8);
                if (R0.indexOfKey(keyAt) < 0 && (indexOfKey2 = R0.indexOfKey(valueAt)) >= 0) {
                    R0.put(keyAt, R0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = vxb.Zl;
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
            this.h = gv8.e(drawable2, i4, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = ba2.d(this.h, wallPaper, this.j);
        } else {
            if (c24Var2.a) {
                uxb d = c24.d(this.j);
                i3 = ((e) this.z).currentAccount;
                vxb.F(d, c24Var2.g(i3, this.j ? 1 : 0), ((b24) c24Var2.f.get(this.j ? 1 : 0)).g, i5, i2);
                drawable = new ColorDrawable(-16777216);
            } else {
                int i10 = i(vxb.ye);
                int i11 = i(vxb.ze);
                int i12 = i(vxb.Ae);
                int i13 = i(vxb.Be);
                un7 un7Var2 = new un7();
                un7Var2.v(c24Var2.j(this.j ? 1 : 0).settings.intensity, un7Var2.t);
                TLRPC.Document e = c24Var2.e();
                if (un7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    un7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    un7Var2.L.p0(un7Var2.M);
                    if (un7Var2.N) {
                        un7Var2.L.I();
                    }
                }
                un7Var2.L.d0(qt5.b(e), "80_80", null, null, null, 0);
                un7Var2.L.N(1);
                un7Var2.L.M(1);
                un7Var2.i();
                un7Var2.q(true, i10, i11, i12, i13);
                un7Var2.x(i5);
                int f = un7Var2.f();
                boolean z4 = this.j;
                q11 q11Var = new q11((Object) this, (Object) un7Var2, (byte) 19);
                b24 b24Var2 = (b24) c24Var2.f.get(z4 ? 1 : 0);
                if (b24Var2 == null || b24Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long h = c24Var2.h(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = b24Var2.c.gift;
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
                    qt5 b2 = qt5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.A1 = false;
                    imageReceiver2.d0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.h1 = new m12((Object) q11Var, h, (byte) 4);
                    pt5.z().J(imageReceiver2, null);
                }
                c24Var2 = c24Var;
                c24Var2.n(this.j ? 1 : 0, new aw1(this, c24Var2, z2, un7Var2, f));
                drawable = un7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (un7Var != null) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                ofFloat.addUpdateListener(new zv1(un7Var, (byte) 0));
                ofFloat.addListener(new cw1(un7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof un7) {
                un7 un7Var3 = (un7) drawable3;
                un7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new zv1(un7Var3, (byte) 1));
                ofFloat2.addListener(new dw1(un7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (c24Var2 != null || this.z.l6 < 0) {
            c = 0;
        } else {
            if (vxb.I.o() == this.j) {
                O0 = vxb.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (vxb.O0(string3) != null && !vxb.O0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (vxb.O0(string4) != null && vxb.O0(string4).o()) {
                    str = string4;
                }
                O0 = this.j ? vxb.O0(str) : vxb.O0(str2);
            }
            c = 0;
            vxb.q(O0, false, this.j);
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
            boolean z = gw1Var.Q7() && !doa.C0;
            if (z || this.l) {
                this.l = z;
                this.b.clear();
                this.a.clear();
                if (z) {
                    if (a.b != null) {
                        vxb.G(a.b, false);
                    }
                    n();
                    o();
                }
                p(vxb.q0());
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
            l = l(Q7 ? vxb.za : vxb.Tc, true);
        }
        if (this.v) {
            l2 = -1;
        } else {
            l2 = l(Q7 ? vxb.za : vxb.Uc, true);
        }
        if (this.v) {
            l3 = -1;
        } else {
            l3 = l(Q7 ? vxb.Ba : vxb.Uc, true);
        }
        if (!this.v) {
            i2 = l(Q7 ? vxb.Aa : vxb.Vc, true);
        }
        if (f != 1.0f) {
            i = hp2.f(f, this.s, i);
            l = hp2.f(f, this.o, l);
            l2 = hp2.f(f, this.p, l2);
            l3 = hp2.f(f, this.q, l3);
            i2 = hp2.f(f, this.r, i2);
        }
        boolean z = this.v;
        sha shaVar = this.c;
        if (!z) {
            shaVar.i(1).c.a(i);
            shaVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        vxb.A1(l, getDrawable("drawableMsgStickerCheck"));
        vxb.A1(l, getDrawable("drawableMsgStickerClock"));
        vxb.A1(l, getDrawable("drawableMsgStickerHalfCheck"));
        vxb.A1(l, getDrawable("drawableMsgStickerPinned"));
        vxb.A1(l, getDrawable("drawableMsgStickerReplies"));
        vxb.A1(l, getDrawable("drawableMsgStickerViews"));
        vxb.A1(i2, getDrawable("drawableBotInline"));
        vxb.A1(i2, getDrawable("drawableBotLink"));
        vxb.A1(i2, getDrawable("drawableBotLock"));
        vxb.A1(i2, getDrawable("drawable_botInvite"));
        vxb.A1(i2, getDrawable("drawableCommentSticker"));
        vxb.A1(i2, getDrawable("drawableGoIcon"));
        vxb.A1(i2, getDrawable("drawableReplyIcon"));
        vxb.A1(i2, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.t : null;
        shaVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (shaVar.h == bitmap2 && (bitmap2 == null || shaVar.i == f)) {
            return;
        }
        shaVar.h = bitmap2;
        shaVar.i = f;
        shaVar.j++;
    }

    @Override // rxb
    public final rxb h() {
        return this;
    }
}
