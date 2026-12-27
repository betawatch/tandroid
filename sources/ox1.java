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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ox1 implements bqd, fi7 {
    public final /* synthetic */ qx1 B;
    public SparseIntArray e;
    public a64 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public hg7 o;
    public hg7 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public Bitmap v;
    public int w;
    public boolean x;
    public boolean y;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final fqa c = new fqa();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = fqd.I.o();

    public ox1(qx1 qx1Var) {
        int i;
        int i2;
        mrd mrdVar;
        this.B = qx1Var;
        if (q(false)) {
            i = ((e) qx1Var).currentAccount;
            ej2 e = ej2.e(i);
            long j = qx1Var.q6;
            LongSparseArray longSparseArray = e.h;
            mrd mrdVar2 = (mrd) longSparseArray.get(j);
            if (mrdVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        mrdVar = new mrd(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        mrdVar = new mrd(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        mrdVar = new mrd(string, null);
                    }
                    mrdVar2 = mrdVar;
                    longSparseArray.put(j, mrdVar2);
                }
                mrdVar2 = null;
                longSparseArray.put(j, mrdVar2);
            }
            this.f = e.g(mrdVar2);
            i2 = ((e) qx1Var).currentAccount;
            TLRPC.WallPaper c = ej2.e(i2).c(qx1Var.q6);
            this.g = c;
            a64 a64Var = this.f;
            if (a64Var != null || c != null) {
                t(a64Var, c, false);
                an.h3(new wd((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            fqd.s1(true, true);
            return;
        }
        an.h3(new wd((byte) 18));
    }

    @Override // bqd
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? fqd.I.o() : this.j;
    }

    @Override // bqd
    public final ColorFilter b() {
        return fqd.p3;
    }

    @Override // bqd
    public final Paint c(String str) {
        a64 a64Var = this.f;
        HashMap hashMap = this.b;
        if (a64Var != null || this.h != null || this.l) {
            int N0 = fqd.N0(str);
            return N0 != 0 ? this.c.c(N0) : (Paint) hashMap.get(str);
        }
        if (this.n && fqd.N0(str) == 0) {
            return (Paint) hashMap.get(str);
        }
        return null;
    }

    @Override // bqd
    public final fqa d() {
        return (this.f == null && this.h == null && !this.l) ? fqd.X : this.c;
    }

    @Override // bqd
    public final boolean e() {
        return pwa.B0;
    }

    @Override // bqd
    public final int f(int i) {
        return h(i);
    }

    @Override // bqd
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : fqd.X.e();
    }

    @Override // bqd
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // bqd
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = fqd.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return fqd.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = fqd.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? fqd.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // bqd
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // bqd
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return fqd.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? fqd.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!pwa.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : fqd.r0();
    }

    public final void n() {
        Drawable hg7Var;
        this.m = pwa.B0;
        for (Map.Entry entry : fqd.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    hg7Var = new hg7(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    hg7Var = new hg7(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    hg7Var = new hg7(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    hg7Var = new hg7(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    hg7Var = new hg7(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    hg7Var = new hg7(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    hg7Var = new hg7(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    hg7Var = new hg7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    hg7Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (hg7Var != null) {
                        int intValue = ((Integer) fqd.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            fqd.B1(fqd.u0(intValue, this), hg7Var);
                            break;
                        }
                    }
                    break;
            }
            if (hg7Var != null) {
                this.a.put((String) entry.getKey(), hg7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : fqd.Xl.entrySet()) {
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
            int intValue = ((Integer) fqd.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(fqd.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        float f2;
        h8a h8aVar;
        Bitmap bitmap;
        int i;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.La != null) {
            return;
        }
        int i3 = an.q(drawable2)[0];
        int k = k(fqd.Wc, false);
        int i4 = fqd.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z = pwa.B0;
        if (z) {
            i3 = fr2.l(k(fqd.ya, false), k(fqd.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof wb2) {
            wb2 wb2Var = (wb2) drawable2;
            f = wb2Var.f == null ? wb2Var.d : 0.0f;
            drawable2 = wb2Var.c(false);
        } else {
            f = 0.0f;
        }
        this.x = !z && ((drawable2 instanceof lu7) || (drawable2 instanceof BitmapDrawable));
        a64 a64Var = this.f;
        boolean z2 = (a64Var == null || a64Var.h() == null || !this.j) ? false : true;
        boolean z3 = this.x;
        this.y = z3;
        if (!z3) {
            f2 = 0.0f;
            h8aVar = null;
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
            Rect rect = this.z;
            rect.set(0, 0, width, height);
            Rect rect2 = this.A;
            rect2.set(0, 0, i5, i2);
            canvas.drawBitmap(bitmap2, rect, rect2, (Paint) null);
            Utilities.blurBitmap(bitmap, 3);
            canvas.drawColor(fr2.p(-16777216, (int) (f * 255.0f)));
            h8aVar = null;
        } else {
            f2 = 0.0f;
            lu7 lu7Var = (lu7) drawable2;
            bitmap = lu7Var.h;
            int i6 = c5b.W;
            h8aVar = new h8a((Object) lu7Var, (byte) 6);
            if (z2) {
                bitmap = Bitmap.createBitmap(bitmap);
                new Canvas(bitmap).drawColor(-870178270);
            }
        }
        fqa fqaVar = this.c;
        fqaVar.h(bitmap, h8aVar);
        fqaVar.i(1).c.a(i3);
        fqaVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof lu7) {
                if (((lu7) drawable2).s >= f2) {
                    colorMatrix.setSaturation(1.6f);
                    an.p2(colorMatrix, this.j ? 0.97f : 0.92f);
                    an.h(colorMatrix, this.j ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    an.p2(colorMatrix, this.j ? 0.4f : 0.8f);
                    an.h(colorMatrix, this.j ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                an.p2(colorMatrix, this.j ? 0.9f : 0.84f);
                an.h(colorMatrix, this.j ? 0.04f : 0.06f);
            }
            fqaVar.f(1, colorMatrix, q28.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            an.i(colorMatrix2, 0.26f);
            an.p2(colorMatrix2, 0.92f);
            fqaVar.f(2, colorMatrix2, q28.d4);
        } else {
            fqaVar.f(1, null, q28.d4);
            fqaVar.f(2, null, q28.d4);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            an.i(colorMatrix3, 2.5f);
            an.p2(colorMatrix3, 0.75f);
            i = 3;
            fqaVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            fqaVar.f(3, null, q28.d4);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        fqaVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        qx1 qx1Var = this.B;
        if (qx1Var.h != null) {
            return false;
        }
        if (z) {
            return (qx1Var.e != null || (user = qx1Var.f) == null || user.bot) ? false : true;
        }
        return true;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) fqd.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof hg7)) {
                String str = (String) entry.getKey();
                str.getClass();
                switch (str) {
                    case "drawableBotLink":
                    case "drawableBotLock":
                    case "drawableMsgStickerCheck":
                    case "drawableMsgStickerClock":
                    case "drawableMsgStickerViews":
                    case "drawableMsgStickerReplies":
                    case "drawableShareIcon":
                    case "drawable_botInvite":
                    case "drawableCommentSticker":
                    case "drawableReplyIcon":
                    case "drawableMsgStickerHalfCheck":
                    case "drawableMsgStickerPinned":
                    case "drawableGoIcon":
                    case "drawableBotInline":
                        break;
                    default:
                        fqd.B1(fqd.u0(intValue, this), (Drawable) entry.getValue());
                        break;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) fqd.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(fqd.u0(intValue2, this));
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x003e, code lost:
    
        if (r8 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0074, code lost:
    
        if (android.text.TextUtils.equals(ej2.h(r15), ej2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(a64 a64Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        ww5 ww5Var;
        ww5 ww5Var2;
        boolean equals;
        qx1 qx1Var = this.B;
        ww5Var = ((e) qx1Var).parentLayout;
        if (ww5Var == null || qx1Var.La != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        mrd mrdVar = a64Var != null ? a64Var.c : null;
        a64 a64Var2 = this.f;
        mrd mrdVar2 = a64Var2 != null ? a64Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (mrd.a(mrdVar2, mrdVar) && this.j == booleanValue) {
                iv3 iv3Var = ej2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(wb2.e(wallPaper.settings), wb2.e(wallPaper2.settings))) {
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
        eqd B0 = booleanValue ? fqd.J : fqd.B0();
        vw5 vw5Var = new vw5(B0, B0.c0, B0.o(), !z);
        a64 a64Var3 = this.f;
        if (a64Var3 == null && this.g == null) {
            Drawable r0 = fqd.r0();
            this.x = r0 instanceof lu7;
            p(r0);
        } else {
            if (this.x) {
                Drawable drawable = this.h;
                if (drawable instanceof lu7) {
                    this.v = ((lu7) drawable).h;
                    if (a64Var3 != null && a64Var3.h() != null && this.j) {
                        this.v = Bitmap.createBitmap(this.v);
                        new Canvas(this.v).drawColor(-870178270);
                    }
                }
            }
            Drawable drawable2 = this.h;
            if (drawable2 != null) {
                p(drawable2);
            }
        }
        this.u = this.w;
        int i = fqd.za;
        this.q = l(i, fqd.Tc);
        int i2 = fqd.Uc;
        this.r = l(i, i2);
        this.s = l(fqd.Ba, i2);
        this.t = l(fqd.Aa, fqd.Vc);
        if (a64Var != null || wallPaper != null) {
            int i3 = an.q(this.h)[0];
            this.n = false;
            n();
            o();
        }
        vw5Var.f = false;
        if (qx1Var.q6 < 0) {
            vw5Var.g = false;
        }
        vw5Var.h = new fi((Object) this, (Object) a64Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            vw5Var.k = new lx1(this);
            vw5Var.i = new ix1(this, b2);
            vw5Var.j = new ix1(this, b);
        } else {
            if (qx1Var.q1 != null) {
                qx1Var.bd();
            }
            vw5Var.h.run();
        }
        vw5Var.e = true;
        vw5Var.m = this;
        vw5Var.l = (short) 250;
        ww5Var2 = ((e) qx1Var).parentLayout;
        ((ActionBarLayout) ww5Var2).e(vw5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(a64 a64Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        int i3;
        int i4;
        dqd dqdVar;
        SparseIntArray T0;
        int indexOfKey2;
        eqd eqdVar;
        boolean z2;
        Drawable drawable;
        int i5;
        char c;
        eqd Q0;
        int i6;
        eqd Q02;
        a64 a64Var2 = a64Var;
        qx1 qx1Var = this.B;
        if (qx1Var.La != null) {
            return;
        }
        this.f = a64Var2;
        this.g = wallPaper;
        Drawable backgroundImage = qx1Var.fragmentView != null ? qx1Var.q1.getBackgroundImage() : null;
        lu7 lu7Var = backgroundImage instanceof lu7 ? (lu7) backgroundImage : null;
        int i7 = lu7Var != null ? lu7Var.g : 0;
        if ((a64Var2 == null || a64Var2.a) && wallPaper == null && (indexOfKey = fqd.dm.indexOfKey(fqd.Wc)) >= 0) {
            fqd.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (a64Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = fqd.r0();
            if (r0 instanceof lu7) {
                ((lu7) r0).x(i7);
            }
            this.h = null;
            if (fqd.I.o() == this.j) {
                Q02 = fqd.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (fqd.Q0(string) != null && !fqd.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (fqd.Q0(string2) != null && fqd.Q0(string2).o()) {
                    str = string2;
                }
                Q02 = this.j ? fqd.Q0(str) : fqd.Q0(str2);
            }
            fqd.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            fqd.H(a.b, false);
        }
        if (a64Var2 == null) {
            this.d = new SparseIntArray();
            i4 = 0;
            i2 = 2;
            i3 = -16777216;
        } else {
            i = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i2 = 2;
            ArrayList arrayList = a64Var2.f;
            i3 = -16777216;
            eqd j = a64Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((z54) a64Var2.f.get(z3 ? 1 : 0)).d;
                i4 = 0;
                z54 z54Var = (z54) ((hx5) a64Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = z54Var.b(i8);
                TLRPC.TL_theme tL_theme = ((z54) a64Var2.f.get(z3 ? 1 : 0)).b;
                eqd eqdVar2 = new eqd(fqd.Q0(fqd.p0(b)));
                dqd c2 = eqdVar2.c(z54Var.a(), b, tL_theme, i, true);
                eqdVar2.u(c2.a);
                dqdVar = c2;
                j = eqdVar2;
            } else {
                i4 = 0;
                SparseArray sparseArray = j.e0;
                dqdVar = sparseArray != null ? (dqd) sparseArray.get(((z54) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                T0 = fqd.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                T0 = str3 != null ? fqd.T0(null, str3, strArr) : new SparseIntArray();
            }
            ((z54) arrayList.get(z3 ? 1 : 0)).g = strArr[i4];
            if (dqdVar != null) {
                SparseIntArray clone = T0.clone();
                dqdVar.d(T0, clone);
                mrd mrdVar = a64Var2.c;
                if (mrdVar != null && !TextUtils.isEmpty(mrdVar.b) && (eqdVar = dqdVar.b) != null && eqdVar.b == null && !eqdVar.o()) {
                    dqd.g(clone);
                    int i9 = fqd.Fa;
                    int i10 = dqdVar.c;
                    TL_stars.TL_starGiftUnique h = a64Var2.h();
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = h == null ? null : (TL_stars.starGiftAttributeBackdrop) tfb.i(h.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    float[] fArr = new float[3];
                    if (stargiftattributebackdrop != null) {
                        i10 = stargiftattributebackdrop.center_color;
                    }
                    fr2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, fr2.a(fArr));
                }
                T0 = clone;
            }
            SparseIntArray sparseIntArray = fqd.am;
            for (int i11 = i4; i11 < sparseIntArray.size(); i11++) {
                int keyAt = sparseIntArray.keyAt(i11);
                int valueAt = sparseIntArray.valueAt(i11);
                if (T0.indexOfKey(keyAt) < 0 && (indexOfKey2 = T0.indexOfKey(valueAt)) >= 0) {
                    T0.put(keyAt, T0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = fqd.Zl;
            for (int i12 = i4; i12 < iArr.length; i12++) {
                if (T0.indexOfKey(i12) < 0) {
                    T0.put(i12, iArr[i12]);
                }
            }
            this.d = T0;
        }
        if (!TextUtils.isEmpty(ej2.h(this.g))) {
            Drawable drawable2 = this.h;
            i6 = ((e) this.B).currentAccount;
            this.h = n29.e(drawable2, i6, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = wb2.d(this.h, wallPaper, this.j);
        } else {
            if (a64Var2.a) {
                eqd d = a64.d(this.j);
                i5 = ((e) this.B).currentAccount;
                fqd.G(d, a64Var2.g(i5, this.j ? 1 : 0), ((z54) a64Var2.f.get(this.j ? 1 : 0)).g, i7, i4);
                drawable = new ColorDrawable(i3);
            } else {
                int h2 = h(fqd.ye);
                int h3 = h(fqd.ze);
                int h4 = h(fqd.Ae);
                int h5 = h(fqd.Be);
                lu7 lu7Var2 = new lu7();
                lu7Var2.v(a64Var2.k(this.j ? 1 : 0).settings.intensity, lu7Var2.t);
                TLRPC.Document e = a64Var2.e();
                if (lu7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    lu7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    lu7Var2.L.o0(lu7Var2.M);
                    if (lu7Var2.N) {
                        lu7Var2.L.H();
                    }
                }
                lu7Var2.L.c0(mz5.b(e), "80_80", null, null, null, 0);
                lu7Var2.L.M(1);
                lu7Var2.L.L(1);
                lu7Var2.i();
                lu7Var2.q(true, h2, h3, h4, h5);
                lu7Var2.x(i7);
                int f2 = lu7Var2.f();
                boolean z4 = this.j;
                z21 z21Var = new z21((Object) this, (Object) lu7Var2, (byte) 19);
                z54 z54Var2 = (z54) a64Var2.f.get(z4 ? 1 : 0);
                if (z54Var2 == null || z54Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long i13 = a64Var2.i(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = z54Var2.c.gift;
                    TLRPC.Document document = starGift.sticker;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList2 = starGift.attributes;
                    if (arrayList2 != null && document == null) {
                        int size = arrayList2.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            TL_stars.StarGiftAttribute starGiftAttribute = arrayList2.get(i14);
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
                    mz5 b2 = mz5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.c0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new d32((Object) z21Var, i13, (byte) 4);
                    lz5.z().J(imageReceiver2, null);
                }
                a64Var2 = a64Var;
                a64Var2.o(this.j ? 1 : 0, new kx1(this, a64Var2, z2, lu7Var2, f2));
                drawable = lu7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (lu7Var != null) {
                float[] fArr2 = new float[i2];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                ofFloat.addUpdateListener(new jx1(lu7Var, (byte) 0));
                ofFloat.addListener(new mx1(lu7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof lu7) {
                lu7 lu7Var3 = (lu7) drawable3;
                lu7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new jx1(lu7Var3, (byte) 1));
                ofFloat2.addListener(new nx1(lu7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (a64Var2 != null || this.B.q6 < 0) {
            c = 0;
        } else {
            if (fqd.I.o() == this.j) {
                Q0 = fqd.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (fqd.Q0(string3) != null && !fqd.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (fqd.Q0(string4) != null && fqd.Q0(string4).o()) {
                    str = string4;
                }
                Q0 = this.j ? fqd.Q0(str) : fqd.Q0(str2);
            }
            c = 0;
            fqd.q(Q0, false, this.j);
        }
        int i17 = an.q(this.h)[c];
        n();
        o();
        p(this.h);
        v(1.0f);
    }

    public final void u() {
        if (this.B.La == null) {
            if (this.f != null || this.g != null) {
                if (this.a.isEmpty()) {
                    return;
                }
                if (this.m == pwa.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
                return;
            }
            boolean z = pwa.B0;
            boolean z2 = z && !z;
            boolean z3 = this.l;
            if (z2) {
                if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(fqd.r0());
                        v(1.0f);
                        return;
                    }
                    return;
                }
            } else if (!z3) {
                if (this.n) {
                    r();
                    return;
                }
                return;
            }
            this.l = z2;
            this.b.clear();
            this.a.clear();
            if (z2) {
                if (a.b != null) {
                    fqd.H(a.b, false);
                }
                n();
                o();
            }
            p(fqd.r0());
            v(1.0f);
        }
    }

    public final void v(float f) {
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.w;
        int i2 = fqd.za;
        int l = l(i2, fqd.Tc);
        int i3 = fqd.Uc;
        int l2 = l(i2, i3);
        int l3 = l(fqd.Ba, i3);
        int l4 = l(fqd.Aa, fqd.Vc);
        if (f != 1.0f) {
            i = fr2.f(f, this.u, i);
            l = fr2.f(f, this.q, l);
            l2 = fr2.f(f, this.r, l2);
            l3 = fr2.f(f, this.s, l3);
            l4 = fr2.f(f, this.t, l4);
        }
        boolean z = this.x;
        fqa fqaVar = this.c;
        if (!z) {
            fqaVar.i(1).c.a(i);
            fqaVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        fqd.B1(l, getDrawable("drawableMsgStickerCheck"));
        fqd.B1(l, getDrawable("drawableMsgStickerClock"));
        fqd.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
        fqd.B1(l, getDrawable("drawableMsgStickerPinned"));
        fqd.B1(l, getDrawable("drawableMsgStickerReplies"));
        fqd.B1(l, getDrawable("drawableMsgStickerViews"));
        fqd.B1(l4, getDrawable("drawableBotInline"));
        fqd.B1(l4, getDrawable("drawableBotLink"));
        fqd.B1(l4, getDrawable("drawableBotLock"));
        fqd.B1(l4, getDrawable("drawable_botInvite"));
        fqd.B1(l4, getDrawable("drawableCommentSticker"));
        fqd.B1(l4, getDrawable("drawableGoIcon"));
        fqd.B1(l4, getDrawable("drawableReplyIcon"));
        fqd.B1(l4, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.v : null;
        fqaVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (fqaVar.h == bitmap2 && (bitmap2 == null || fqaVar.i == f)) {
            return;
        }
        fqaVar.h = bitmap2;
        fqaVar.i = f;
        fqaVar.j++;
    }
}
