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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ux1 implements z6c, oi7 {
    public final /* synthetic */ wx1 B;
    public SparseIntArray e;
    public f64 f;
    public TLRPC.WallPaper g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public qg7 o;
    public qg7 p;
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
    public final mqa c = new mqa();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = d7c.I.o();

    public ux1(wx1 wx1Var) {
        int i;
        int i2;
        k8c k8cVar;
        this.B = wx1Var;
        if (q(false)) {
            i = ((e) wx1Var).currentAccount;
            mj2 e = mj2.e(i);
            long j = wx1Var.p6;
            LongSparseArray longSparseArray = e.h;
            k8c k8cVar2 = (k8c) longSparseArray.get(j);
            if (k8cVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        k8cVar = new k8c(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        k8cVar = new k8c(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        k8cVar = new k8c(string, null);
                    }
                    k8cVar2 = k8cVar;
                    longSparseArray.put(j, k8cVar2);
                }
                k8cVar2 = null;
                longSparseArray.put(j, k8cVar2);
            }
            this.f = e.g(k8cVar2);
            i2 = ((e) wx1Var).currentAccount;
            TLRPC.WallPaper c = mj2.e(i2).c(wx1Var.p6);
            this.g = c;
            f64 f64Var = this.f;
            if (f64Var != null || c != null) {
                t(f64Var, c, false);
                cn.g3(new wd((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            d7c.s1(true, true);
            return;
        }
        cn.g3(new wd((byte) 18));
    }

    @Override // z6c
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? d7c.I.o() : this.j;
    }

    @Override // z6c
    public final ColorFilter b() {
        return d7c.p3;
    }

    @Override // z6c
    public final Paint c(String str) {
        f64 f64Var = this.f;
        HashMap hashMap = this.b;
        if (f64Var != null || this.h != null || this.l) {
            int N0 = d7c.N0(str);
            return N0 != 0 ? this.c.c(N0) : (Paint) hashMap.get(str);
        }
        if (this.n && d7c.N0(str) == 0) {
            return (Paint) hashMap.get(str);
        }
        return null;
    }

    @Override // z6c
    public final mqa d() {
        return (this.f == null && this.h == null && !this.l) ? d7c.X : this.c;
    }

    @Override // z6c
    public final boolean e() {
        return xwa.B0;
    }

    @Override // z6c
    public final int f(int i) {
        return h(i);
    }

    @Override // z6c
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : d7c.X.e();
    }

    @Override // z6c
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // z6c
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = d7c.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return d7c.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = d7c.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? d7c.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // z6c
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // z6c
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return d7c.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? d7c.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!xwa.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : d7c.r0();
    }

    public final void n() {
        Drawable qg7Var;
        this.m = xwa.B0;
        for (Map.Entry entry : d7c.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    qg7Var = new qg7(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    qg7Var = new qg7(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    qg7Var = new qg7(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    qg7Var = new qg7(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    qg7Var = new qg7(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    qg7Var = new qg7(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    qg7Var = new qg7(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    qg7Var = new qg7(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    qg7Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (qg7Var != null) {
                        int intValue = ((Integer) d7c.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            d7c.B1(d7c.u0(intValue, this), qg7Var);
                            break;
                        }
                    }
                    break;
            }
            if (qg7Var != null) {
                this.a.put((String) entry.getKey(), qg7Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : d7c.Xl.entrySet()) {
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
            int intValue = ((Integer) d7c.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(d7c.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        float f2;
        ef9 ef9Var;
        Bitmap bitmap;
        int i;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.Ka != null) {
            return;
        }
        int i3 = cn.q(drawable2)[0];
        int k = k(d7c.Wc, false);
        int i4 = d7c.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z = xwa.B0;
        if (z) {
            i3 = mr2.l(k(d7c.ya, false), k(d7c.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof dc2) {
            dc2 dc2Var = (dc2) drawable2;
            f = dc2Var.f == null ? dc2Var.d : 0.0f;
            drawable2 = dc2Var.c(false);
        } else {
            f = 0.0f;
        }
        this.x = !z && ((drawable2 instanceof pu7) || (drawable2 instanceof BitmapDrawable));
        f64 f64Var = this.f;
        boolean z2 = (f64Var == null || f64Var.h() == null || !this.j) ? false : true;
        boolean z3 = this.x;
        this.y = z3;
        if (!z3) {
            f2 = 0.0f;
            ef9Var = null;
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
            canvas.drawColor(mr2.p(-16777216, (int) (f * 255.0f)));
            ef9Var = null;
        } else {
            f2 = 0.0f;
            pu7 pu7Var = (pu7) drawable2;
            bitmap = pu7Var.h;
            int i6 = j5b.W;
            ef9Var = new ef9(pu7Var, (byte) 15);
            if (z2) {
                bitmap = Bitmap.createBitmap(bitmap);
                new Canvas(bitmap).drawColor(-870178270);
            }
        }
        mqa mqaVar = this.c;
        mqaVar.h(bitmap, ef9Var);
        mqaVar.i(1).c.a(i3);
        mqaVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof pu7) {
                if (((pu7) drawable2).s >= f2) {
                    colorMatrix.setSaturation(1.6f);
                    cn.p2(colorMatrix, this.j ? 0.97f : 0.92f);
                    cn.h(colorMatrix, this.j ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    cn.p2(colorMatrix, this.j ? 0.4f : 0.8f);
                    cn.h(colorMatrix, this.j ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cn.p2(colorMatrix, this.j ? 0.9f : 0.84f);
                cn.h(colorMatrix, this.j ? 0.04f : 0.06f);
            }
            mqaVar.f(1, colorMatrix, v28.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            cn.i(colorMatrix2, 0.26f);
            cn.p2(colorMatrix2, 0.92f);
            mqaVar.f(2, colorMatrix2, v28.d4);
        } else {
            mqaVar.f(1, null, v28.d4);
            mqaVar.f(2, null, v28.d4);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            cn.i(colorMatrix3, 2.5f);
            cn.p2(colorMatrix3, 0.75f);
            i = 3;
            mqaVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            mqaVar.f(3, null, v28.d4);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        mqaVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        TLRPC.User user;
        wx1 wx1Var = this.B;
        if (wx1Var.h != null) {
            return false;
        }
        if (z) {
            return (wx1Var.e != null || (user = wx1Var.f) == null || user.bot) ? false : true;
        }
        return true;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) d7c.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof qg7)) {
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
                        d7c.B1(d7c.u0(intValue, this), (Drawable) entry.getValue());
                        break;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) d7c.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(d7c.u0(intValue2, this));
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
    
        if (android.text.TextUtils.equals(mj2.h(r15), mj2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(f64 f64Var, TLRPC.WallPaper wallPaper, boolean z, Boolean bool, boolean z2) {
        dx5 dx5Var;
        dx5 dx5Var2;
        boolean equals;
        wx1 wx1Var = this.B;
        dx5Var = ((e) wx1Var).parentLayout;
        if (dx5Var == null || wx1Var.Ka != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        k8c k8cVar = f64Var != null ? f64Var.c : null;
        f64 f64Var2 = this.f;
        k8c k8cVar2 = f64Var2 != null ? f64Var2.c : null;
        TLRPC.WallPaper wallPaper2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (k8c.a(k8cVar2, k8cVar) && this.j == booleanValue) {
                nv3 nv3Var = mj2.s;
                if (wallPaper != null) {
                    if (wallPaper2 != null) {
                        String str = wallPaper.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(wallPaper2.uploadingImage, str);
                        } else if (wallPaper.id == wallPaper2.id) {
                            if (TextUtils.equals(dc2.e(wallPaper.settings), dc2.e(wallPaper2.settings))) {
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
        c7c B0 = booleanValue ? d7c.J : d7c.B0();
        cx5 cx5Var = new cx5(B0, B0.c0, B0.o(), !z);
        f64 f64Var3 = this.f;
        if (f64Var3 == null && this.g == null) {
            Drawable r0 = d7c.r0();
            this.x = r0 instanceof pu7;
            p(r0);
        } else {
            if (this.x) {
                Drawable drawable = this.h;
                if (drawable instanceof pu7) {
                    this.v = ((pu7) drawable).h;
                    if (f64Var3 != null && f64Var3.h() != null && this.j) {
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
        int i = d7c.za;
        this.q = l(i, d7c.Tc);
        int i2 = d7c.Uc;
        this.r = l(i, i2);
        this.s = l(d7c.Ba, i2);
        this.t = l(d7c.Aa, d7c.Vc);
        if (f64Var != null || wallPaper != null) {
            int i3 = cn.q(this.h)[0];
            this.n = false;
            n();
            o();
        }
        cx5Var.f = false;
        if (wx1Var.p6 < 0) {
            cx5Var.g = false;
        }
        cx5Var.h = new gi((Object) this, (Object) f64Var, (Object) wallPaper, z, (byte) 7);
        if (z) {
            cx5Var.k = new rx1(this);
            cx5Var.i = new ox1(this, b2);
            cx5Var.j = new ox1(this, b);
        } else {
            if (wx1Var.q1 != null) {
                wx1Var.Yc();
            }
            cx5Var.h.run();
        }
        cx5Var.e = true;
        cx5Var.m = this;
        cx5Var.l = (short) 250;
        dx5Var2 = ((e) wx1Var).parentLayout;
        ((ActionBarLayout) dx5Var2).e(cx5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(f64 f64Var, TLRPC.WallPaper wallPaper, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        int i3;
        int i4;
        b7c b7cVar;
        SparseIntArray T0;
        int indexOfKey2;
        c7c c7cVar;
        boolean z2;
        Drawable drawable;
        int i5;
        char c;
        c7c Q0;
        int i6;
        c7c Q02;
        f64 f64Var2 = f64Var;
        wx1 wx1Var = this.B;
        if (wx1Var.Ka != null) {
            return;
        }
        this.f = f64Var2;
        this.g = wallPaper;
        Drawable backgroundImage = wx1Var.fragmentView != null ? wx1Var.q1.getBackgroundImage() : null;
        pu7 pu7Var = backgroundImage instanceof pu7 ? (pu7) backgroundImage : null;
        int i7 = pu7Var != null ? pu7Var.g : 0;
        if ((f64Var2 == null || f64Var2.a) && wallPaper == null && (indexOfKey = d7c.dm.indexOfKey(d7c.Wc)) >= 0) {
            d7c.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (f64Var2 == null && wallPaper == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = d7c.r0();
            if (r0 instanceof pu7) {
                ((pu7) r0).x(i7);
            }
            this.h = null;
            if (d7c.I.o() == this.j) {
                Q02 = d7c.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (d7c.Q0(string) != null && !d7c.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (d7c.Q0(string2) != null && d7c.Q0(string2).o()) {
                    str = string2;
                }
                Q02 = this.j ? d7c.Q0(str) : d7c.Q0(str2);
            }
            d7c.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            d7c.H(a.b, false);
        }
        if (f64Var2 == null) {
            this.d = new SparseIntArray();
            i4 = 0;
            i2 = 2;
            i3 = -16777216;
        } else {
            i = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i2 = 2;
            ArrayList arrayList = f64Var2.f;
            i3 = -16777216;
            c7c j = f64Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((e64) f64Var2.f.get(z3 ? 1 : 0)).d;
                i4 = 0;
                e64 e64Var = (e64) ((ox5) f64Var2.f.get(z3 ? 1 : 0));
                TLRPC.ThemeSettings b = e64Var.b(i8);
                TLRPC.TL_theme tL_theme = ((e64) f64Var2.f.get(z3 ? 1 : 0)).b;
                c7c c7cVar2 = new c7c(d7c.Q0(d7c.p0(b)));
                b7c c2 = c7cVar2.c(e64Var.a(), b, tL_theme, i, true);
                c7cVar2.u(c2.a);
                b7cVar = c2;
                j = c7cVar2;
            } else {
                i4 = 0;
                SparseArray sparseArray = j.e0;
                b7cVar = sparseArray != null ? (b7c) sparseArray.get(((e64) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                T0 = d7c.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                T0 = str3 != null ? d7c.T0(null, str3, strArr) : new SparseIntArray();
            }
            ((e64) arrayList.get(z3 ? 1 : 0)).g = strArr[i4];
            if (b7cVar != null) {
                SparseIntArray clone = T0.clone();
                b7cVar.d(T0, clone);
                k8c k8cVar = f64Var2.c;
                if (k8cVar != null && !TextUtils.isEmpty(k8cVar.b) && (c7cVar = b7cVar.b) != null && c7cVar.b == null && !c7cVar.o()) {
                    b7c.g(clone);
                    int i9 = d7c.Fa;
                    int i10 = b7cVar.c;
                    TL_stars.TL_starGiftUnique h = f64Var2.h();
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = h == null ? null : (TL_stars.starGiftAttributeBackdrop) zfb.i(h.attributes, TL_stars.starGiftAttributeBackdrop.class);
                    float[] fArr = new float[3];
                    if (stargiftattributebackdrop != null) {
                        i10 = stargiftattributebackdrop.center_color;
                    }
                    mr2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, mr2.a(fArr));
                }
                T0 = clone;
            }
            SparseIntArray sparseIntArray = d7c.am;
            for (int i11 = i4; i11 < sparseIntArray.size(); i11++) {
                int keyAt = sparseIntArray.keyAt(i11);
                int valueAt = sparseIntArray.valueAt(i11);
                if (T0.indexOfKey(keyAt) < 0 && (indexOfKey2 = T0.indexOfKey(valueAt)) >= 0) {
                    T0.put(keyAt, T0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = d7c.Zl;
            for (int i12 = i4; i12 < iArr.length; i12++) {
                if (T0.indexOfKey(i12) < 0) {
                    T0.put(i12, iArr[i12]);
                }
            }
            this.d = T0;
        }
        if (!TextUtils.isEmpty(mj2.h(this.g))) {
            Drawable drawable2 = this.h;
            i6 = ((e) this.B).currentAccount;
            this.h = s29.e(drawable2, i6, this.g, this.j);
        } else if (wallPaper != null) {
            this.h = dc2.d(this.h, wallPaper, this.j);
        } else {
            if (f64Var2.a) {
                c7c d = f64.d(this.j);
                i5 = ((e) this.B).currentAccount;
                d7c.G(d, f64Var2.g(i5, this.j ? 1 : 0), ((e64) f64Var2.f.get(this.j ? 1 : 0)).g, i7, i4);
                drawable = new ColorDrawable(i3);
            } else {
                int h2 = h(d7c.ye);
                int h3 = h(d7c.ze);
                int h4 = h(d7c.Ae);
                int h5 = h(d7c.Be);
                pu7 pu7Var2 = new pu7();
                pu7Var2.v(f64Var2.k(this.j ? 1 : 0).settings.intensity, pu7Var2.t);
                TLRPC.Document e = f64Var2.e();
                if (pu7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    pu7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    pu7Var2.L.o0(pu7Var2.M);
                    if (pu7Var2.N) {
                        pu7Var2.L.H();
                    }
                }
                pu7Var2.L.c0(tz5.b(e), "80_80", null, null, null, 0);
                pu7Var2.L.M(1);
                pu7Var2.L.L(1);
                pu7Var2.i();
                pu7Var2.q(true, h2, h3, h4, h5);
                pu7Var2.x(i7);
                int f2 = pu7Var2.f();
                boolean z4 = this.j;
                e31 e31Var = new e31((Object) this, (Object) pu7Var2, (byte) 19);
                e64 e64Var2 = (e64) f64Var2.f.get(z4 ? 1 : 0);
                if (e64Var2 == null || e64Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long i13 = f64Var2.i(z4 ? 1 : 0);
                    TL_stars.StarGift starGift = e64Var2.c.gift;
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
                    tz5 b2 = tz5.b(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.c0(b2, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new j32((Object) e31Var, i13, (byte) 4);
                    sz5.z().J(imageReceiver2, null);
                }
                f64Var2 = f64Var;
                f64Var2.o(this.j ? 1 : 0, new qx1(this, f64Var2, z2, pu7Var2, f2));
                drawable = pu7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (pu7Var != null) {
                float[] fArr2 = new float[i2];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                ofFloat.addUpdateListener(new px1(pu7Var, (byte) 0));
                ofFloat.addListener(new sx1(pu7Var));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof pu7) {
                pu7 pu7Var3 = (pu7) drawable3;
                pu7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat2.addUpdateListener(new px1(pu7Var3, (byte) 1));
                ofFloat2.addListener(new tx1(pu7Var3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (f64Var2 != null || this.B.p6 < 0) {
            c = 0;
        } else {
            if (d7c.I.o() == this.j) {
                Q0 = d7c.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (d7c.Q0(string3) != null && !d7c.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (d7c.Q0(string4) != null && d7c.Q0(string4).o()) {
                    str = string4;
                }
                Q0 = this.j ? d7c.Q0(str) : d7c.Q0(str2);
            }
            c = 0;
            d7c.q(Q0, false, this.j);
        }
        int i17 = cn.q(this.h)[c];
        n();
        o();
        p(this.h);
        v(1.0f);
    }

    public final void u() {
        if (this.B.Ka == null) {
            if (this.f != null || this.g != null) {
                if (this.a.isEmpty()) {
                    return;
                }
                if (this.m == xwa.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
                return;
            }
            boolean z = xwa.B0;
            boolean z2 = z && !z;
            boolean z3 = this.l;
            if (z2) {
                if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(d7c.r0());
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
                    d7c.H(a.b, false);
                }
                n();
                o();
            }
            p(d7c.r0());
            v(1.0f);
        }
    }

    public final void v(float f) {
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.w;
        int i2 = d7c.za;
        int l = l(i2, d7c.Tc);
        int i3 = d7c.Uc;
        int l2 = l(i2, i3);
        int l3 = l(d7c.Ba, i3);
        int l4 = l(d7c.Aa, d7c.Vc);
        if (f != 1.0f) {
            i = mr2.f(f, this.u, i);
            l = mr2.f(f, this.q, l);
            l2 = mr2.f(f, this.r, l2);
            l3 = mr2.f(f, this.s, l3);
            l4 = mr2.f(f, this.t, l4);
        }
        boolean z = this.x;
        mqa mqaVar = this.c;
        if (!z) {
            mqaVar.i(1).c.a(i);
            mqaVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        d7c.B1(l, getDrawable("drawableMsgStickerCheck"));
        d7c.B1(l, getDrawable("drawableMsgStickerClock"));
        d7c.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
        d7c.B1(l, getDrawable("drawableMsgStickerPinned"));
        d7c.B1(l, getDrawable("drawableMsgStickerReplies"));
        d7c.B1(l, getDrawable("drawableMsgStickerViews"));
        d7c.B1(l4, getDrawable("drawableBotInline"));
        d7c.B1(l4, getDrawable("drawableBotLink"));
        d7c.B1(l4, getDrawable("drawableBotLock"));
        d7c.B1(l4, getDrawable("drawable_botInvite"));
        d7c.B1(l4, getDrawable("drawableCommentSticker"));
        d7c.B1(l4, getDrawable("drawableGoIcon"));
        d7c.B1(l4, getDrawable("drawableReplyIcon"));
        d7c.B1(l4, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.v : null;
        mqaVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (mqaVar.h == bitmap2 && (bitmap2 == null || mqaVar.i == f)) {
            return;
        }
        mqaVar.h = bitmap2;
        mqaVar.i = f;
        mqaVar.j++;
    }
}
