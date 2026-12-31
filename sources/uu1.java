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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uu1 implements wue, u87 {
    public final /* synthetic */ wu1 B;
    public SparseIntArray e;
    public e14 f;
    public ibd g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public c77 o;
    public c77 p;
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
    public final oca c = new oca();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = ave.I.o();

    public uu1(wu1 wu1Var) {
        int i;
        int i2;
        gwe gweVar;
        this.B = wu1Var;
        if (q(false)) {
            i = ((e) wu1Var).currentAccount;
            gf2 e = gf2.e(i);
            long j = wu1Var.q6;
            LongSparseArray longSparseArray = e.h;
            gwe gweVar2 = (gwe) longSparseArray.get(j);
            if (gweVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        gweVar = new gwe(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        gweVar = new gwe(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        gweVar = new gwe(string, null);
                    }
                    gweVar2 = gweVar;
                    longSparseArray.put(j, gweVar2);
                }
                gweVar2 = null;
                longSparseArray.put(j, gweVar2);
            }
            this.f = e.g(gweVar2);
            i2 = ((e) wu1Var).currentAccount;
            ibd c = gf2.e(i2).c(wu1Var.q6);
            this.g = c;
            e14 e14Var = this.f;
            if (e14Var != null || c != null) {
                t(e14Var, c, false);
                pm.h3(new ud((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            ave.s1(true, true);
            return;
        }
        pm.h3(new ud((byte) 18));
    }

    @Override // wue
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? ave.I.o() : this.j;
    }

    @Override // wue
    public final ColorFilter b() {
        return ave.p3;
    }

    @Override // wue
    public final Paint c(String str) {
        e14 e14Var = this.f;
        HashMap hashMap = this.b;
        if (e14Var != null || this.h != null || this.l) {
            int N0 = ave.N0(str);
            return N0 != 0 ? this.c.c(N0) : (Paint) hashMap.get(str);
        }
        if (this.n && ave.N0(str) == 0) {
            return (Paint) hashMap.get(str);
        }
        return null;
    }

    @Override // wue
    public final oca d() {
        return (this.f == null && this.h == null && !this.l) ? ave.X : this.c;
    }

    @Override // wue
    public final boolean e() {
        return oia.B0;
    }

    @Override // wue
    public final int f(int i) {
        return h(i);
    }

    @Override // wue
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : ave.X.e();
    }

    @Override // wue
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // wue
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = ave.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return ave.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = ave.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? ave.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // wue
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // wue
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return ave.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? ave.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!oia.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : ave.r0();
    }

    public final void n() {
        Drawable c77Var;
        this.m = oia.B0;
        for (Map.Entry entry : ave.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    c77Var = new c77(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    c77Var = new c77(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    c77Var = new c77(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    c77Var = new c77(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    c77Var = new c77(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    c77Var = new c77(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    c77Var = new c77(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    c77Var = new c77(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    c77Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (c77Var != null) {
                        int intValue = ((Integer) ave.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            ave.B1(ave.u0(intValue, this), c77Var);
                            break;
                        }
                    }
                    break;
            }
            if (c77Var != null) {
                this.a.put((String) entry.getKey(), c77Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : ave.Xl.entrySet()) {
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
            int intValue = ((Integer) ave.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(ave.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        float f2;
        ina inaVar;
        Bitmap bitmap;
        int i;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.La != null) {
            return;
        }
        int i3 = pm.q(drawable2)[0];
        int k = k(ave.Wc, false);
        int i4 = ave.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z = oia.B0;
        if (z) {
            i3 = en2.l(k(ave.ya, false), k(ave.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof p82) {
            p82 p82Var = (p82) drawable2;
            f = p82Var.f == null ? p82Var.d : 0.0f;
            drawable2 = p82Var.c(false);
        } else {
            f = 0.0f;
        }
        this.x = !z && ((drawable2 instanceof vk7) || (drawable2 instanceof BitmapDrawable));
        e14 e14Var = this.f;
        boolean z2 = (e14Var == null || e14Var.h() == null || !this.j) ? false : true;
        boolean z3 = this.x;
        this.y = z3;
        if (!z3) {
            f2 = 0.0f;
            inaVar = null;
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
            canvas.drawColor(en2.p(-16777216, (int) (f * 255.0f)));
            inaVar = null;
        } else {
            f2 = 0.0f;
            vk7 vk7Var = (vk7) drawable2;
            bitmap = vk7Var.h;
            int i6 = cqa.W;
            inaVar = new ina((Object) vk7Var, (byte) 1);
            if (z2) {
                bitmap = Bitmap.createBitmap(bitmap);
                new Canvas(bitmap).drawColor(-870178270);
            }
        }
        oca ocaVar = this.c;
        ocaVar.h(bitmap, inaVar);
        ocaVar.i(1).c.a(i3);
        ocaVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof vk7) {
                if (((vk7) drawable2).s >= f2) {
                    colorMatrix.setSaturation(1.6f);
                    pm.p2(colorMatrix, this.j ? 0.97f : 0.92f);
                    pm.h(colorMatrix, this.j ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    pm.p2(colorMatrix, this.j ? 0.4f : 0.8f);
                    pm.h(colorMatrix, this.j ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                pm.p2(colorMatrix, this.j ? 0.9f : 0.84f);
                pm.h(colorMatrix, this.j ? 0.04f : 0.06f);
            }
            ocaVar.f(1, colorMatrix, ws7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            pm.i(colorMatrix2, 0.26f);
            pm.p2(colorMatrix2, 0.92f);
            ocaVar.f(2, colorMatrix2, ws7.d4);
        } else {
            ocaVar.f(1, null, ws7.d4);
            ocaVar.f(2, null, ws7.d4);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            pm.i(colorMatrix3, 2.5f);
            pm.p2(colorMatrix3, 0.75f);
            i = 3;
            ocaVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            ocaVar.f(3, null, ws7.d4);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        ocaVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        s8d s8dVar;
        wu1 wu1Var = this.B;
        if (wu1Var.h != null) {
            return false;
        }
        if (z) {
            return (wu1Var.e != null || (s8dVar = wu1Var.f) == null || s8dVar.bot) ? false : true;
        }
        return true;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) ave.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof c77)) {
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
                        ave.B1(ave.u0(intValue, this), (Drawable) entry.getValue());
                        break;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) ave.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(ave.u0(intValue2, this));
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
    
        if (android.text.TextUtils.equals(gf2.h(r15), gf2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(e14 e14Var, ibd ibdVar, boolean z, Boolean bool, boolean z2) {
        fo5 fo5Var;
        fo5 fo5Var2;
        boolean equals;
        wu1 wu1Var = this.B;
        fo5Var = ((e) wu1Var).parentLayout;
        if (fo5Var == null || wu1Var.La != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        gwe gweVar = e14Var != null ? e14Var.c : null;
        e14 e14Var2 = this.f;
        gwe gweVar2 = e14Var2 != null ? e14Var2.c : null;
        ibd ibdVar2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (gwe.a(gweVar2, gweVar) && this.j == booleanValue) {
                tq3 tq3Var = gf2.s;
                if (ibdVar != null) {
                    if (ibdVar2 != null) {
                        String str = ibdVar.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(ibdVar2.uploadingImage, str);
                        } else if (ibdVar.id == ibdVar2.id) {
                            if (TextUtils.equals(p82.e(ibdVar.settings), p82.e(ibdVar2.settings))) {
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
        zue B0 = booleanValue ? ave.J : ave.B0();
        eo5 eo5Var = new eo5(B0, B0.c0, B0.o(), !z);
        e14 e14Var3 = this.f;
        if (e14Var3 == null && this.g == null) {
            Drawable r0 = ave.r0();
            this.x = r0 instanceof vk7;
            p(r0);
        } else {
            if (this.x) {
                Drawable drawable = this.h;
                if (drawable instanceof vk7) {
                    this.v = ((vk7) drawable).h;
                    if (e14Var3 != null && e14Var3.h() != null && this.j) {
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
        int i = ave.za;
        this.q = l(i, ave.Tc);
        int i2 = ave.Uc;
        this.r = l(i, i2);
        this.s = l(ave.Ba, i2);
        this.t = l(ave.Aa, ave.Vc);
        if (e14Var != null || ibdVar != null) {
            int i3 = pm.q(this.h)[0];
            this.n = false;
            n();
            o();
        }
        eo5Var.f = false;
        if (wu1Var.q6 < 0) {
            eo5Var.g = false;
        }
        eo5Var.h = new gi((Object) this, (Object) e14Var, (Object) ibdVar, z, (byte) 7);
        if (z) {
            eo5Var.k = new dig(this);
            eo5Var.i = new ru1(this, b2);
            eo5Var.j = new ru1(this, b);
        } else {
            if (wu1Var.q1 != null) {
                wu1Var.dd();
            }
            eo5Var.h.run();
        }
        eo5Var.e = true;
        eo5Var.m = this;
        eo5Var.l = (short) 250;
        fo5Var2 = ((e) wu1Var).parentLayout;
        ((ActionBarLayout) fo5Var2).e(eo5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(e14 e14Var, ibd ibdVar, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        int i3;
        int i4;
        yue yueVar;
        SparseIntArray T0;
        int indexOfKey2;
        zue zueVar;
        boolean z2;
        Drawable drawable;
        int i5;
        char c;
        zue Q0;
        int i6;
        zue Q02;
        e14 e14Var2 = e14Var;
        wu1 wu1Var = this.B;
        if (wu1Var.La != null) {
            return;
        }
        this.f = e14Var2;
        this.g = ibdVar;
        Drawable backgroundImage = wu1Var.fragmentView != null ? wu1Var.q1.getBackgroundImage() : null;
        vk7 vk7Var = backgroundImage instanceof vk7 ? (vk7) backgroundImage : null;
        int i7 = vk7Var != null ? vk7Var.g : 0;
        if ((e14Var2 == null || e14Var2.a) && ibdVar == null && (indexOfKey = ave.dm.indexOfKey(ave.Wc)) >= 0) {
            ave.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (e14Var2 == null && ibdVar == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = ave.r0();
            if (r0 instanceof vk7) {
                ((vk7) r0).x(i7);
            }
            this.h = null;
            if (ave.I.o() == this.j) {
                Q02 = ave.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (ave.Q0(string) != null && !ave.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (ave.Q0(string2) != null && ave.Q0(string2).o()) {
                    str = string2;
                }
                Q02 = this.j ? ave.Q0(str) : ave.Q0(str2);
            }
            ave.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            ave.H(a.b, false);
        }
        if (e14Var2 == null) {
            this.d = new SparseIntArray();
            i4 = 0;
            i2 = 2;
            i3 = -16777216;
        } else {
            i = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i2 = 2;
            ArrayList arrayList = e14Var2.f;
            i3 = -16777216;
            zue j = e14Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((d14) e14Var2.f.get(z3 ? 1 : 0)).d;
                i4 = 0;
                d14 d14Var = (d14) e14Var2.f.get(z3 ? 1 : 0);
                d1d b = d14Var.b(i8);
                c1d c1dVar = ((d14) e14Var2.f.get(z3 ? 1 : 0)).b;
                zue zueVar2 = new zue(ave.Q0(ave.p0(b)));
                yue c2 = zueVar2.c(d14Var.a(), b, c1dVar, i, true);
                zueVar2.u(c2.a);
                yueVar = c2;
                j = zueVar2;
            } else {
                i4 = 0;
                SparseArray sparseArray = j.e0;
                yueVar = sparseArray != null ? (yue) sparseArray.get(((d14) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                T0 = ave.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                T0 = str3 != null ? ave.T0(null, str3, strArr) : new SparseIntArray();
            }
            ((d14) arrayList.get(z3 ? 1 : 0)).g = strArr[i4];
            if (yueVar != null) {
                SparseIntArray clone = T0.clone();
                yueVar.d(T0, clone);
                gwe gweVar = e14Var2.c;
                if (gweVar != null && !TextUtils.isEmpty(gweVar.b) && (zueVar = yueVar.b) != null && zueVar.b == null && !zueVar.o()) {
                    yue.g(clone);
                    int i9 = ave.Fa;
                    int i10 = yueVar.c;
                    nxc h = e14Var2.h();
                    twc twcVar = h == null ? null : (twc) l0b.i(h.attributes, twc.class);
                    float[] fArr = new float[3];
                    if (twcVar != null) {
                        i10 = twcVar.center_color;
                    }
                    en2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, en2.a(fArr));
                }
                T0 = clone;
            }
            SparseIntArray sparseIntArray = ave.am;
            for (int i11 = i4; i11 < sparseIntArray.size(); i11++) {
                int keyAt = sparseIntArray.keyAt(i11);
                int valueAt = sparseIntArray.valueAt(i11);
                if (T0.indexOfKey(keyAt) < 0 && (indexOfKey2 = T0.indexOfKey(valueAt)) >= 0) {
                    T0.put(keyAt, T0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = ave.Zl;
            for (int i12 = i4; i12 < iArr.length; i12++) {
                if (T0.indexOfKey(i12) < 0) {
                    T0.put(i12, iArr[i12]);
                }
            }
            this.d = T0;
        }
        if (!TextUtils.isEmpty(gf2.h(this.g))) {
            Drawable drawable2 = this.h;
            i6 = ((e) this.B).currentAccount;
            this.h = ur8.e(drawable2, i6, this.g, this.j);
        } else if (ibdVar != null) {
            this.h = p82.d(this.h, ibdVar, this.j);
        } else {
            if (e14Var2.a) {
                zue d = e14.d(this.j);
                i5 = ((e) this.B).currentAccount;
                ave.G(d, e14Var2.g(i5, this.j ? 1 : 0), ((d14) e14Var2.f.get(this.j ? 1 : 0)).g, i7, i4);
                drawable = new ColorDrawable(i3);
            } else {
                int h2 = h(ave.ye);
                int h3 = h(ave.ze);
                int h4 = h(ave.Ae);
                int h5 = h(ave.Be);
                vk7 vk7Var2 = new vk7();
                vk7Var2.v(e14Var2.k(this.j ? 1 : 0).settings.intensity, vk7Var2.t);
                TLRPC.Document e = e14Var2.e();
                if (vk7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    vk7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    vk7Var2.L.n0(vk7Var2.M);
                    if (vk7Var2.N) {
                        vk7Var2.L.H();
                    }
                }
                vk7Var2.L.b0(tq5.c(e), "80_80", null, null, null, 0);
                vk7Var2.L.M(1);
                vk7Var2.L.L(1);
                vk7Var2.i();
                vk7Var2.q(true, h2, h3, h4, h5);
                vk7Var2.x(i7);
                int f2 = vk7Var2.f();
                boolean z4 = this.j;
                o11 o11Var = new o11((Object) this, (Object) vk7Var2, (byte) 19);
                d14 d14Var2 = (d14) e14Var2.f.get(z4 ? 1 : 0);
                if (d14Var2 == null || d14Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long i13 = e14Var2.i(z4 ? 1 : 0);
                    fwc fwcVar = d14Var2.c.gift;
                    TLRPC.Document document = fwcVar.sticker;
                    ArrayList<hwc> arrayList2 = fwcVar.attributes;
                    if (arrayList2 != null && document == null) {
                        int size = arrayList2.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            hwc hwcVar = arrayList2.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            hwc hwcVar2 = hwcVar;
                            if (hwcVar2 instanceof zwc) {
                                document = ((zwc) hwcVar2).document;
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
                    tq5 c3 = tq5.c(document2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.b0(c3, "40_40_firstframe", null, ".jpg", document2, 1);
                    imageReceiver2.k1 = new g02((Object) o11Var, i13, (byte) 4);
                    sq5.z().J(imageReceiver2, null);
                }
                e14Var2 = e14Var;
                e14Var2.o(this.j ? 1 : 0, new su1(this, e14Var2, z2, vk7Var2, f2));
                drawable = vk7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (vk7Var != null) {
                float[] fArr2 = new float[i2];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                byte b2 = 0;
                ofFloat.addUpdateListener(new qu1(vk7Var, b2));
                ofFloat.addListener(new tu1(vk7Var, b2));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof vk7) {
                vk7 vk7Var3 = (vk7) drawable3;
                vk7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                byte b3 = 1;
                ofFloat2.addUpdateListener(new qu1(vk7Var3, b3));
                ofFloat2.addListener(new tu1(vk7Var3, b3));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (e14Var2 != null || this.B.q6 < 0) {
            c = 0;
        } else {
            if (ave.I.o() == this.j) {
                Q0 = ave.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (ave.Q0(string3) != null && !ave.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (ave.Q0(string4) != null && ave.Q0(string4).o()) {
                    str = string4;
                }
                Q0 = this.j ? ave.Q0(str) : ave.Q0(str2);
            }
            c = 0;
            ave.q(Q0, false, this.j);
        }
        int i17 = pm.q(this.h)[c];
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
                if (this.m == oia.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
                return;
            }
            boolean z = oia.B0;
            boolean z2 = z && !z;
            boolean z3 = this.l;
            if (z2) {
                if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(ave.r0());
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
                    ave.H(a.b, false);
                }
                n();
                o();
            }
            p(ave.r0());
            v(1.0f);
        }
    }

    public final void v(float f) {
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.w;
        int i2 = ave.za;
        int l = l(i2, ave.Tc);
        int i3 = ave.Uc;
        int l2 = l(i2, i3);
        int l3 = l(ave.Ba, i3);
        int l4 = l(ave.Aa, ave.Vc);
        if (f != 1.0f) {
            i = en2.f(f, this.u, i);
            l = en2.f(f, this.q, l);
            l2 = en2.f(f, this.r, l2);
            l3 = en2.f(f, this.s, l3);
            l4 = en2.f(f, this.t, l4);
        }
        boolean z = this.x;
        oca ocaVar = this.c;
        if (!z) {
            ocaVar.i(1).c.a(i);
            ocaVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        ave.B1(l, getDrawable("drawableMsgStickerCheck"));
        ave.B1(l, getDrawable("drawableMsgStickerClock"));
        ave.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
        ave.B1(l, getDrawable("drawableMsgStickerPinned"));
        ave.B1(l, getDrawable("drawableMsgStickerReplies"));
        ave.B1(l, getDrawable("drawableMsgStickerViews"));
        ave.B1(l4, getDrawable("drawableBotInline"));
        ave.B1(l4, getDrawable("drawableBotLink"));
        ave.B1(l4, getDrawable("drawableBotLock"));
        ave.B1(l4, getDrawable("drawable_botInvite"));
        ave.B1(l4, getDrawable("drawableCommentSticker"));
        ave.B1(l4, getDrawable("drawableGoIcon"));
        ave.B1(l4, getDrawable("drawableReplyIcon"));
        ave.B1(l4, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.v : null;
        ocaVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (ocaVar.h == bitmap2 && (bitmap2 == null || ocaVar.i == f)) {
            return;
        }
        ocaVar.h = bitmap2;
        ocaVar.i = f;
        ocaVar.j++;
    }
}
