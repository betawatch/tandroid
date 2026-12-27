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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class px1 implements krd, ti7 {
    public final /* synthetic */ rx1 B;
    public SparseIntArray e;
    public b64 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public vg7 o;
    public vg7 p;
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
    public final era c = new era();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = ord.I.o();

    public px1(rx1 rx1Var) {
        int i;
        int i2;
        vsd vsdVar;
        this.B = rx1Var;
        if (q(false)) {
            i = ((e) rx1Var).currentAccount;
            fj2 e = fj2.e(i);
            long j = rx1Var.q6;
            LongSparseArray longSparseArray = e.h;
            vsd vsdVar2 = (vsd) longSparseArray.get(j);
            if (vsdVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        vsdVar = new vsd(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        vsdVar = new vsd(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        vsdVar = new vsd(string, null);
                    }
                    vsdVar2 = vsdVar;
                    longSparseArray.put(j, vsdVar2);
                }
                vsdVar2 = null;
                longSparseArray.put(j, vsdVar2);
            }
            this.f = e.g(vsdVar2);
            i2 = ((e) rx1Var).currentAccount;
            TLRPC.WallPaper c = fj2.e(i2).c(rx1Var.q6);
            this.g = c;
            b64 b64Var = this.f;
            if (b64Var != null || c != null) {
                t(b64Var, c, false);
                an.h3(new wd((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            ord.s1(true, true);
            return;
        }
        an.h3(new wd((byte) 18));
    }

    @Override // krd
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? ord.I.o() : this.j;
    }

    @Override // krd
    public final ColorFilter b() {
        return ord.p3;
    }

    @Override // krd
    public final Paint c(String str) {
        b64 b64Var = this.f;
        HashMap hashMap = this.b;
        if (b64Var != null || this.h != null || this.l) {
            int N0 = ord.N0(str);
            return N0 != 0 ? this.c.c(N0) : (Paint) hashMap.get(str);
        }
        if (this.n && ord.N0(str) == 0) {
            return (Paint) hashMap.get(str);
        }
        return null;
    }

    @Override // krd
    public final era d() {
        return (this.f == null && this.h == null && !this.l) ? ord.X : this.c;
    }

    @Override // krd
    public final boolean e() {
        return pxa.B0;
    }

    @Override // krd
    public final int f(int i) {
        return h(i);
    }

    @Override // krd
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : ord.X.e();
    }

    @Override // krd
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // krd
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = ord.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return ord.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = ord.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? ord.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // krd
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // krd
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return ord.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? ord.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!pxa.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : ord.r0();
    }

    public final void n() {
        Drawable vg7Var;
        this.m = pxa.B0;
        for (Map.Entry entry : ord.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    vg7Var = new vg7(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    vg7Var = new vg7(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    vg7Var = new vg7(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    vg7Var = new vg7(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    vg7Var = new vg7(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    vg7Var = new vg7(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    vg7Var = new vg7(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    vg7Var = new vg7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    vg7Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (vg7Var != null) {
                        int intValue = ((Integer) ord.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            ord.B1(ord.u0(intValue, this), vg7Var);
                            break;
                        }
                    }
                    break;
            }
            if (vg7Var != null) {
                this.a.put((String) entry.getKey(), vg7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : ord.Xl.entrySet()) {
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
            int intValue = ((Integer) ord.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(ord.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        float f2;
        g9a g9aVar;
        Bitmap bitmap;
        int i;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.La != null) {
            return;
        }
        int i3 = an.q(drawable2)[0];
        int k = k(ord.Wc, false);
        int i4 = ord.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z = pxa.B0;
        if (z) {
            i3 = gr2.l(k(ord.ya, false), k(ord.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof xb2) {
            xb2 xb2Var = (xb2) drawable2;
            f = xb2Var.f == null ? xb2Var.d : 0.0f;
            drawable2 = xb2Var.c(false);
        } else {
            f = 0.0f;
        }
        this.x = !z && ((drawable2 instanceof zu7) || (drawable2 instanceof BitmapDrawable));
        b64 b64Var = this.f;
        boolean z2 = (b64Var == null || b64Var.h() == null || !this.j) ? false : true;
        boolean z3 = this.x;
        this.y = z3;
        if (!z3) {
            f2 = 0.0f;
            g9aVar = null;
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
            canvas.drawColor(gr2.p(-16777216, (int) (f * 255.0f)));
            g9aVar = null;
        } else {
            f2 = 0.0f;
            zu7 zu7Var = (zu7) drawable2;
            bitmap = zu7Var.h;
            int i6 = b6b.W;
            g9aVar = new g9a((Object) zu7Var, (byte) 6);
            if (z2) {
                bitmap = Bitmap.createBitmap(bitmap);
                new Canvas(bitmap).drawColor(-870178270);
            }
        }
        era eraVar = this.c;
        eraVar.h(bitmap, g9aVar);
        eraVar.i(1).c.a(i3);
        eraVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof zu7) {
                if (((zu7) drawable2).s >= f2) {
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
            eraVar.f(1, colorMatrix, e38.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            an.i(colorMatrix2, 0.26f);
            an.p2(colorMatrix2, 0.92f);
            eraVar.f(2, colorMatrix2, e38.d4);
        } else {
            eraVar.f(1, null, e38.d4);
            eraVar.f(2, null, e38.d4);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            an.i(colorMatrix3, 2.5f);
            an.p2(colorMatrix3, 0.75f);
            i = 3;
            eraVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            eraVar.f(3, null, e38.d4);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        eraVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        rx1 rx1Var = this.B;
        if (rx1Var.h != null) {
            return false;
        }
        if (z) {
            return (rx1Var.e != null || (user = rx1Var.f) == null || user.bot) ? false : true;
        }
        return true;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) ord.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof vg7)) {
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
                        ord.B1(ord.u0(intValue, this), (Drawable) entry.getValue());
                        break;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) ord.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(ord.u0(intValue2, this));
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
    
        if (android.text.TextUtils.equals(fj2.h(r15), fj2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(b64 b64Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        yw5 yw5Var;
        yw5 yw5Var2;
        boolean equals;
        rx1 rx1Var = this.B;
        yw5Var = ((e) rx1Var).parentLayout;
        if (yw5Var == null || rx1Var.La != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        vsd vsdVar = b64Var != null ? b64Var.c : null;
        b64 b64Var2 = this.f;
        vsd vsdVar2 = b64Var2 != null ? b64Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (vsd.a(vsdVar2, vsdVar) && this.j == booleanValue) {
                jv3 jv3Var = fj2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(xb2.e(wallPaper.settings), xb2.e(wallPaper2.settings))) {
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
        nrd B0 = booleanValue ? ord.J : ord.B0();
        xw5 xw5Var = new xw5(B0, B0.c0, B0.o(), !z);
        b64 b64Var3 = this.f;
        if (b64Var3 == null && this.g == null) {
            Drawable r0 = ord.r0();
            this.x = r0 instanceof zu7;
            p(r0);
        } else {
            if (this.x) {
                Drawable drawable = this.h;
                if (drawable instanceof zu7) {
                    this.v = ((zu7) drawable).h;
                    if (b64Var3 != null && b64Var3.h() != null && this.j) {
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
        int i = ord.za;
        this.q = l(i, ord.Tc);
        int i2 = ord.Uc;
        this.r = l(i, i2);
        this.s = l(ord.Ba, i2);
        this.t = l(ord.Aa, ord.Vc);
        if (b64Var != null || wallPaper != null) {
            int i3 = an.q(this.h)[0];
            this.n = false;
            n();
            o();
        }
        xw5Var.f = false;
        if (rx1Var.q6 < 0) {
            xw5Var.g = false;
        }
        xw5Var.h = new fi((Object) this, (Object) b64Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            xw5Var.k = new mx1(this);
            xw5Var.i = new jx1(this, b2);
            xw5Var.j = new jx1(this, b);
        } else {
            if (rx1Var.q1 != null) {
                rx1Var.bd();
            }
            xw5Var.h.run();
        }
        xw5Var.e = true;
        xw5Var.m = this;
        xw5Var.l = (short) 250;
        yw5Var2 = ((e) rx1Var).parentLayout;
        ((ActionBarLayout) yw5Var2).e(xw5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(b64 b64Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        int i3;
        int i4;
        mrd mrdVar;
        SparseIntArray T0;
        int indexOfKey2;
        nrd nrdVar;
        boolean z2;
        Drawable drawable;
        int i5;
        char c;
        nrd Q0;
        int i6;
        nrd Q02;
        b64 b64Var2 = b64Var;
        rx1 rx1Var = this.B;
        if (rx1Var.La != null) {
            return;
        }
        this.f = b64Var2;
        this.g = wallPaper;
        Drawable backgroundImage = rx1Var.fragmentView != null ? rx1Var.q1.getBackgroundImage() : null;
        zu7 zu7Var = backgroundImage instanceof zu7 ? (zu7) backgroundImage : null;
        int i7 = zu7Var != null ? zu7Var.g : 0;
        if ((b64Var2 == null || b64Var2.a) && wallPaper == null && (indexOfKey = ord.dm.indexOfKey(ord.Wc)) >= 0) {
            ord.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (b64Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = ord.r0();
            if (r0 instanceof zu7) {
                ((zu7) r0).x(i7);
            }
            this.h = null;
            if (ord.I.o() == this.j) {
                Q02 = ord.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ord.Q0(string) != null && !ord.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ord.Q0(string2) != null && ord.Q0(string2).o()) {
                    str = string2;
                }
                Q02 = this.j ? ord.Q0(str) : ord.Q0(str2);
            }
            ord.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            ord.H(a.b, false);
        }
        if (b64Var2 == null) {
            this.d = new SparseIntArray();
            i4 = 0;
            i2 = 2;
            i3 = -16777216;
        } else {
            i = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i2 = 2;
            ArrayList arrayList = b64Var2.f;
            i3 = -16777216;
            nrd j = b64Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((a64) b64Var2.f.get(z3 ? 1 : 0)).d;
                i4 = 0;
                a64 a64Var = (a64) ((jx5) b64Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = a64Var.b(i8);
                TLRPC.TL_theme tL_theme = ((a64) b64Var2.f.get(z3 ? 1 : 0)).b;
                nrd nrdVar2 = new nrd(ord.Q0(ord.p0(b)));
                mrd c2 = nrdVar2.c(a64Var.a(), b, tL_theme, i, true);
                nrdVar2.u(c2.a);
                mrdVar = c2;
                j = nrdVar2;
            } else {
                i4 = 0;
                SparseArray sparseArray = j.e0;
                mrdVar = sparseArray != null ? (mrd) sparseArray.get(((a64) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                T0 = ord.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                T0 = str3 != null ? ord.T0(null, str3, strArr) : new SparseIntArray();
            }
            ((a64) arrayList.get(z3 ? 1 : 0)).g = strArr[i4];
            if (mrdVar != null) {
                SparseIntArray clone = T0.clone();
                mrdVar.d(T0, clone);
                vsd vsdVar = b64Var2.c;
                if (vsdVar != null && !TextUtils.isEmpty(vsdVar.b) && (nrdVar = mrdVar.b) != null && nrdVar.b == null && !nrdVar.o()) {
                    mrd.g(clone);
                    int i9 = ord.Fa;
                    int i10 = mrdVar.c;
                    TL_stars.TL_starGiftUnique h = b64Var2.h();
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = h == null ? null : (TL_stars.starGiftAttributeBackdrop) sgb.i(h.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    float[] fArr = new float[3];
                    if (stargiftattributebackdrop != null) {
                        i10 = stargiftattributebackdrop.center_color;
                    }
                    gr2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, gr2.a(fArr));
                }
                T0 = clone;
            }
            SparseIntArray sparseIntArray = ord.am;
            for (int i11 = i4; i11 < sparseIntArray.size(); i11++) {
                int keyAt = sparseIntArray.keyAt(i11);
                int valueAt = sparseIntArray.valueAt(i11);
                if (T0.indexOfKey(keyAt) < 0 && (indexOfKey2 = T0.indexOfKey(valueAt)) >= 0) {
                    T0.put(keyAt, T0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = ord.Zl;
            for (int i12 = i4; i12 < iArr.length; i12++) {
                if (T0.indexOfKey(i12) < 0) {
                    T0.put(i12, iArr[i12]);
                }
            }
            this.d = T0;
        }
        if (!TextUtils.isEmpty(fj2.h(this.g))) {
            Drawable drawable2 = this.h;
            i6 = ((e) this.B).currentAccount;
            this.h = n39.e(drawable2, i6, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = xb2.d(this.h, wallPaper, this.j);
        } else {
            if (b64Var2.a) {
                nrd d = b64.d(this.j);
                i5 = ((e) this.B).currentAccount;
                ord.G(d, b64Var2.g(i5, this.j ? 1 : 0), ((a64) b64Var2.f.get(this.j ? 1 : 0)).g, i7, i4);
                drawable = new ColorDrawable(i3);
            } else {
                int h2 = h(ord.ye);
                int h3 = h(ord.ze);
                int h4 = h(ord.Ae);
                int h5 = h(ord.Be);
                zu7 zu7Var2 = new zu7();
                zu7Var2.v(b64Var2.k(this.j ? 1 : 0).settings.intensity, zu7Var2.t);
                TLRPC.Document e = b64Var2.e();
                if (zu7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    zu7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    zu7Var2.L.o0(zu7Var2.M);
                    if (zu7Var2.N) {
                        zu7Var2.L.H();
                    }
                }
                zu7Var2.L.c0(oz5.b(e), "80_80", null, null, null, 0);
                zu7Var2.L.M(1);
                zu7Var2.L.L(1);
                zu7Var2.i();
                zu7Var2.q(true, h2, h3, h4, h5);
                zu7Var2.x(i7);
                int f2 = zu7Var2.f();
                boolean z4 = this.j;
                a31 a31Var = new a31((Object) this, (Object) zu7Var2, (byte) 19);
                a64 a64Var2 = (a64) b64Var2.f.get(z4 ? 1 : 0);
                if (a64Var2 == null || a64Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long i13 = b64Var2.i(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = a64Var2.c.gift;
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
                    oz5 b2 = oz5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.c0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new e32((Object) a31Var, i13, (byte) 4);
                    nz5.z().J(imageReceiver2, null);
                }
                b64Var2 = b64Var;
                b64Var2.o(this.j ? 1 : 0, new lx1(this, b64Var2, z2, zu7Var2, f2));
                drawable = zu7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (zu7Var != null) {
                float[] fArr2 = new float[i2];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                ofFloat.addUpdateListener(new kx1(zu7Var, (byte) 0));
                ofFloat.addListener(new nx1(zu7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof zu7) {
                zu7 zu7Var3 = (zu7) drawable3;
                zu7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new kx1(zu7Var3, (byte) 1));
                ofFloat2.addListener(new ox1(zu7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (b64Var2 != null || this.B.q6 < 0) {
            c = 0;
        } else {
            if (ord.I.o() == this.j) {
                Q0 = ord.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (ord.Q0(string3) != null && !ord.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (ord.Q0(string4) != null && ord.Q0(string4).o()) {
                    str = string4;
                }
                Q0 = this.j ? ord.Q0(str) : ord.Q0(str2);
            }
            c = 0;
            ord.q(Q0, false, this.j);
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
                if (this.m == pxa.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
                return;
            }
            boolean z = pxa.B0;
            boolean z2 = z && !z;
            boolean z3 = this.l;
            if (z2) {
                if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(ord.r0());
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
                    ord.H(a.b, false);
                }
                n();
                o();
            }
            p(ord.r0());
            v(1.0f);
        }
    }

    public final void v(float f) {
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.w;
        int i2 = ord.za;
        int l = l(i2, ord.Tc);
        int i3 = ord.Uc;
        int l2 = l(i2, i3);
        int l3 = l(ord.Ba, i3);
        int l4 = l(ord.Aa, ord.Vc);
        if (f != 1.0f) {
            i = gr2.f(f, this.u, i);
            l = gr2.f(f, this.q, l);
            l2 = gr2.f(f, this.r, l2);
            l3 = gr2.f(f, this.s, l3);
            l4 = gr2.f(f, this.t, l4);
        }
        boolean z = this.x;
        era eraVar = this.c;
        if (!z) {
            eraVar.i(1).c.a(i);
            eraVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        ord.B1(l, getDrawable("drawableMsgStickerCheck"));
        ord.B1(l, getDrawable("drawableMsgStickerClock"));
        ord.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
        ord.B1(l, getDrawable("drawableMsgStickerPinned"));
        ord.B1(l, getDrawable("drawableMsgStickerReplies"));
        ord.B1(l, getDrawable("drawableMsgStickerViews"));
        ord.B1(l4, getDrawable("drawableBotInline"));
        ord.B1(l4, getDrawable("drawableBotLink"));
        ord.B1(l4, getDrawable("drawableBotLock"));
        ord.B1(l4, getDrawable("drawable_botInvite"));
        ord.B1(l4, getDrawable("drawableCommentSticker"));
        ord.B1(l4, getDrawable("drawableGoIcon"));
        ord.B1(l4, getDrawable("drawableReplyIcon"));
        ord.B1(l4, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.v : null;
        eraVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (eraVar.h == bitmap2 && (bitmap2 == null || eraVar.i == f)) {
            return;
        }
        eraVar.h = bitmap2;
        eraVar.i = f;
        eraVar.j++;
    }
}
