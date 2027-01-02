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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iu1 implements ave {
    public final /* synthetic */ ku1 B;
    public SparseIntArray e;
    public oz3 f;
    public mbd g;
    public Drawable h;
    public ValueAnimator i;
    public AnimatorSet k;
    public boolean l;
    public boolean m;
    public boolean n;
    public q47 o;
    public q47 p;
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
    public final b8a c = new b8a();
    public SparseIntArray d = new SparseIntArray();
    public final Rect z = new Rect();
    public final Rect A = new Rect();
    public boolean j = eve.I.o();

    public iu1(ku1 ku1Var) {
        int i;
        int i2;
        kwe kweVar;
        this.B = ku1Var;
        if (q(false)) {
            i = ((e) ku1Var).currentAccount;
            le2 e = le2.e(i);
            long j = ku1Var.q6;
            LongSparseArray longSparseArray = e.h;
            kwe kweVar2 = (kwe) longSparseArray.get(j);
            if (kweVar2 == null) {
                String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatTheme_" + e.currentAccount + "_" + j, null);
                if (string != null) {
                    if (string.startsWith("gift_")) {
                        kweVar = new kwe(null, string.substring(5));
                    } else if (string.startsWith("emoticon_")) {
                        kweVar = new kwe(string.substring(9), null);
                    } else if (!TextUtils.isEmpty(string)) {
                        kweVar = new kwe(string, null);
                    }
                    kweVar2 = kweVar;
                    longSparseArray.put(j, kweVar2);
                }
                kweVar2 = null;
                longSparseArray.put(j, kweVar2);
            }
            this.f = e.g(kweVar2);
            i2 = ((e) ku1Var).currentAccount;
            mbd c = le2.e(i2).c(ku1Var.q6);
            this.g = c;
            oz3 oz3Var = this.f;
            if (oz3Var != null || c != null) {
                t(oz3Var, c, false);
                pm.h3(new ud((byte) 18));
            }
        }
        u();
        if (ThemeEditorView.p == null) {
            eve.s1(true, true);
            return;
        }
        pm.h3(new ud((byte) 18));
    }

    @Override // ave
    public final boolean a() {
        SparseIntArray sparseIntArray = this.d;
        return (sparseIntArray == null || sparseIntArray.size() <= 0) ? eve.I.o() : this.j;
    }

    @Override // ave
    public final ColorFilter b() {
        return eve.p3;
    }

    @Override // ave
    public final Paint c(String str) {
        oz3 oz3Var = this.f;
        HashMap hashMap = this.b;
        if (oz3Var != null || this.h != null || this.l) {
            int N0 = eve.N0(str);
            return N0 != 0 ? this.c.c(N0) : (Paint) hashMap.get(str);
        }
        if (this.n && eve.N0(str) == 0) {
            return (Paint) hashMap.get(str);
        }
        return null;
    }

    @Override // ave
    public final b8a d() {
        return (this.f == null && this.h == null && !this.l) ? eve.X : this.c;
    }

    @Override // ave
    public final boolean e() {
        return yda.B0;
    }

    @Override // ave
    public final int f(int i) {
        return h(i);
    }

    @Override // ave
    public final boolean g() {
        return (this.h != null || this.l) ? this.c.e() : eve.X.e();
    }

    @Override // ave
    public final Drawable getDrawable(String str) {
        HashMap hashMap = this.a;
        if (hashMap.isEmpty()) {
            return null;
        }
        return (Drawable) hashMap.get(str);
    }

    @Override // ave
    public final int h(int i) {
        int indexOfKey;
        Integer x0;
        int indexOfKey2;
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        if (this.l && (x0 = eve.x0(i, this)) != null) {
            return x0.intValue();
        }
        if (this.f == null) {
            return eve.v0(null, i, false);
        }
        int indexOfKey3 = this.d.indexOfKey(i);
        if (indexOfKey3 >= 0) {
            return this.d.valueAt(indexOfKey3);
        }
        int i2 = eve.am.get(i);
        return (i2 < 0 || (indexOfKey = this.d.indexOfKey(i2)) < 0) ? eve.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    @Override // ave
    public final void i(int i, int i2) {
        SparseIntArray sparseIntArray = this.e;
        if (sparseIntArray != null) {
            sparseIntArray.put(i, i2);
        }
    }

    @Override // ave
    public final int j(int i) {
        return k(i, false);
    }

    public final int k(int i, boolean z) {
        int indexOfKey;
        SparseIntArray sparseIntArray;
        int indexOfKey2;
        if (this.f == null && this.h == null) {
            return eve.v0(null, i, false);
        }
        if (!z && (sparseIntArray = this.e) != null && (indexOfKey2 = sparseIntArray.indexOfKey(i)) >= 0) {
            return this.e.valueAt(indexOfKey2);
        }
        SparseIntArray sparseIntArray2 = this.d;
        return (sparseIntArray2 == null || (indexOfKey = sparseIntArray2.indexOfKey(i)) < 0) ? eve.v0(null, i, false) : this.d.valueAt(indexOfKey);
    }

    public final int l(int i, int i2) {
        if (this.x) {
            return -1;
        }
        if (!yda.B0) {
            i = i2;
        }
        return k(i, true);
    }

    public final Drawable m() {
        Drawable drawable = this.h;
        return drawable != null ? drawable : eve.r0();
    }

    public final void n() {
        Drawable q47Var;
        this.m = yda.B0;
        for (Map.Entry entry : eve.Vl.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            switch (str) {
                case "drawableMsgIn":
                    q47Var = new q47(0, false, false, this);
                    break;
                case "drawableMsgInMedia":
                    q47Var = new q47(1, false, false, this);
                    break;
                case "drawableMsgInMediaSelected":
                    q47Var = new q47(1, false, true, this);
                    break;
                case "drawableMsgOutMedia":
                    q47Var = new q47(1, true, false, this);
                    break;
                case "drawableMsgOutSelected":
                    q47Var = new q47(0, true, true, this);
                    break;
                case "drawableMsgOutMediaSelected":
                    q47Var = new q47(1, true, true, this);
                    break;
                case "drawableMsgInSelected":
                    q47Var = new q47(0, false, true, this);
                    break;
                case "drawableMsgOut":
                    q47Var = new q47(0, true, false, this);
                    break;
                default:
                    Drawable.ConstantState constantState = ((Drawable) entry.getValue()).getConstantState();
                    q47Var = constantState != null ? constantState.newDrawable().mutate() : null;
                    if (q47Var != null) {
                        int intValue = ((Integer) eve.Wl.get((String) entry.getKey())).intValue();
                        if (intValue >= 0) {
                            eve.B1(eve.u0(intValue, this), q47Var);
                            break;
                        }
                    }
                    break;
            }
            if (q47Var != null) {
                this.a.put((String) entry.getKey(), q47Var);
            }
        }
    }

    public final void o() {
        Paint paint;
        for (Map.Entry entry : eve.Xl.entrySet()) {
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
            int intValue = ((Integer) eve.Yl.get((String) entry.getKey())).intValue();
            if (intValue >= 0) {
                paint.setColor(eve.u0(intValue, this));
            }
            this.b.put((String) entry.getKey(), paint);
        }
    }

    public final void p(Drawable drawable) {
        float f;
        float f2;
        cla claVar;
        Bitmap bitmap;
        int i;
        int i2;
        Drawable drawable2 = drawable;
        if (this.B.La != null) {
            return;
        }
        byte b = 0;
        int i3 = pm.q(drawable2)[0];
        int k = k(eve.Wc, false);
        int i4 = eve.sd;
        int k2 = k(i4, false);
        if (k != 0 && this.g == null) {
            i3 = k;
        }
        boolean z = yda.B0;
        if (z) {
            i3 = im2.l(k(eve.ya, false), k(eve.oa, false));
        }
        this.w = i3;
        if (drawable2 instanceof y72) {
            y72 y72Var = (y72) drawable2;
            f = y72Var.f == null ? y72Var.d : 0.0f;
            drawable2 = y72Var.c(false);
        } else {
            f = 0.0f;
        }
        this.x = !z && ((drawable2 instanceof gi7) || (drawable2 instanceof BitmapDrawable));
        oz3 oz3Var = this.f;
        boolean z2 = (oz3Var == null || oz3Var.h() == null || !this.j) ? false : true;
        boolean z3 = this.x;
        this.y = z3;
        if (!z3) {
            f2 = 0.0f;
            claVar = null;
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
            canvas.drawColor(im2.p(-16777216, (int) (f * 255.0f)));
            claVar = null;
        } else {
            f2 = 0.0f;
            gi7 gi7Var = (gi7) drawable2;
            bitmap = gi7Var.h;
            int i6 = gla.W;
            claVar = new cla(gi7Var, b);
            if (z2) {
                bitmap = Bitmap.createBitmap(bitmap);
                new Canvas(bitmap).drawColor(-870178270);
            }
        }
        b8a b8aVar = this.c;
        b8aVar.h(bitmap, claVar);
        b8aVar.i(1).c.a(i3);
        b8aVar.i(2).c.a(i3);
        if (this.x) {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (drawable2 instanceof gi7) {
                if (((gi7) drawable2).s >= f2) {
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
            b8aVar.f(1, colorMatrix, jq7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            pm.i(colorMatrix2, 0.26f);
            pm.p2(colorMatrix2, 0.92f);
            b8aVar.f(2, colorMatrix2, jq7.d4);
        } else {
            b8aVar.f(1, null, jq7.d4);
            b8aVar.f(2, null, jq7.d4);
        }
        if (this.y) {
            ColorMatrix colorMatrix3 = new ColorMatrix();
            pm.i(colorMatrix3, 2.5f);
            pm.p2(colorMatrix3, 0.75f);
            i = 3;
            b8aVar.f(3, colorMatrix3, 64);
        } else {
            i = 3;
            b8aVar.f(3, null, jq7.d4);
        }
        if (k2 == 0) {
            k2 = h(i4);
        }
        b8aVar.i(i).c.a(k2);
    }

    public final boolean q(boolean z) {
        w8d w8dVar;
        ku1 ku1Var = this.B;
        if (ku1Var.h != null) {
            return false;
        }
        if (z) {
            return (ku1Var.e != null || (w8dVar = ku1Var.f) == null || w8dVar.bot) ? false : true;
        }
        return true;
    }

    public final void r() {
        for (Map.Entry entry : this.a.entrySet()) {
            int intValue = ((Integer) eve.Wl.get((String) entry.getKey())).intValue();
            if (intValue >= 0 && !(entry.getValue() instanceof q47)) {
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
                        eve.B1(eve.u0(intValue, this), (Drawable) entry.getValue());
                        break;
                }
            }
        }
        for (Map.Entry entry2 : this.b.entrySet()) {
            int intValue2 = ((Integer) eve.Yl.get((String) entry2.getKey())).intValue();
            if (intValue2 >= 0) {
                String str2 = (String) entry2.getKey();
                if (!"paintChatActionText".equals(str2) && !"paintChatBotButton".equals(str2)) {
                    ((Paint) entry2.getValue()).setColor(eve.u0(intValue2, this));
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
    
        if (android.text.TextUtils.equals(le2.h(r15), le2.h(r8)) != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(oz3 oz3Var, mbd mbdVar, boolean z, Boolean bool, boolean z2) {
        hm5 hm5Var;
        hm5 hm5Var2;
        boolean equals;
        ku1 ku1Var = this.B;
        hm5Var = ((e) ku1Var).parentLayout;
        if (hm5Var == null || ku1Var.La != null) {
            return;
        }
        boolean booleanValue = bool != null ? bool.booleanValue() : this.j;
        kwe kweVar = oz3Var != null ? oz3Var.c : null;
        oz3 oz3Var2 = this.f;
        kwe kweVar2 = oz3Var2 != null ? oz3Var2.c : null;
        mbd mbdVar2 = this.g;
        byte b = 1;
        byte b2 = 0;
        if (!z2) {
            if (!q(false)) {
                return;
            }
            if (kwe.a(kweVar2, kweVar) && this.j == booleanValue) {
                kp3 kp3Var = le2.s;
                if (mbdVar != null) {
                    if (mbdVar2 != null) {
                        String str = mbdVar.uploadingImage;
                        if (str != null) {
                            equals = TextUtils.equals(mbdVar2.uploadingImage, str);
                        } else if (mbdVar.id == mbdVar2.id) {
                            if (TextUtils.equals(y72.e(mbdVar.settings), y72.e(mbdVar2.settings))) {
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
        dve B0 = booleanValue ? eve.J : eve.B0();
        gm5 gm5Var = new gm5(B0, B0.c0, B0.o(), !z);
        oz3 oz3Var3 = this.f;
        if (oz3Var3 == null && this.g == null) {
            Drawable r0 = eve.r0();
            this.x = r0 instanceof gi7;
            p(r0);
        } else {
            if (this.x) {
                Drawable drawable = this.h;
                if (drawable instanceof gi7) {
                    this.v = ((gi7) drawable).h;
                    if (oz3Var3 != null && oz3Var3.h() != null && this.j) {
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
        int i = eve.za;
        this.q = l(i, eve.Tc);
        int i2 = eve.Uc;
        this.r = l(i, i2);
        this.s = l(eve.Ba, i2);
        this.t = l(eve.Aa, eve.Vc);
        if (oz3Var != null || mbdVar != null) {
            int i3 = pm.q(this.h)[0];
            this.n = false;
            n();
            o();
        }
        gm5Var.f = false;
        if (ku1Var.q6 < 0) {
            gm5Var.g = false;
        }
        gm5Var.h = new hi((Object) this, (Object) oz3Var, (Object) mbdVar, z, (byte) 7);
        if (z) {
            gm5Var.k = new pk6(this, (byte) 17);
            gm5Var.i = new fu1(this, b2);
            gm5Var.j = new fu1(this, b);
        } else {
            if (ku1Var.q1 != null) {
                ku1Var.dd();
            }
            gm5Var.h.run();
        }
        gm5Var.e = true;
        gm5Var.m = this;
        gm5Var.l = (short) 250;
        hm5Var2 = ((e) ku1Var).parentLayout;
        ((ActionBarLayout) hm5Var2).e(gm5Var, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(oz3 oz3Var, mbd mbdVar, boolean z) {
        int indexOfKey;
        int i;
        int i2;
        int i3;
        int i4;
        cve cveVar;
        SparseIntArray T0;
        int indexOfKey2;
        dve dveVar;
        boolean z2;
        Drawable drawable;
        int i5;
        char c;
        dve Q0;
        int i6;
        dve Q02;
        oz3 oz3Var2 = oz3Var;
        ku1 ku1Var = this.B;
        if (ku1Var.La != null) {
            return;
        }
        this.f = oz3Var2;
        this.g = mbdVar;
        Drawable backgroundImage = ku1Var.fragmentView != null ? ku1Var.q1.getBackgroundImage() : null;
        gi7 gi7Var = backgroundImage instanceof gi7 ? (gi7) backgroundImage : null;
        int i7 = gi7Var != null ? gi7Var.g : 0;
        if ((oz3Var2 == null || oz3Var2.a) && mbdVar == null && (indexOfKey = eve.dm.indexOfKey(eve.Wc)) >= 0) {
            eve.dm.valueAt(indexOfKey);
        }
        String str = "Dark Blue";
        String str2 = "Blue";
        if (oz3Var2 == null && mbdVar == null) {
            this.d = new SparseIntArray();
            this.b.clear();
            this.a.clear();
            Drawable r0 = eve.r0();
            if (r0 instanceof gi7) {
                ((gi7) r0).x(i7);
            }
            this.h = null;
            if (eve.I.o() == this.j) {
                Q02 = eve.I;
            } else {
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
                String string = sharedPreferences.getString("lastDayTheme", "Blue");
                if (eve.Q0(string) != null && !eve.Q0(string).o()) {
                    str2 = string;
                }
                String string2 = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
                if (eve.Q0(string2) != null && eve.Q0(string2).o()) {
                    str = string2;
                }
                Q02 = this.j ? eve.Q0(str) : eve.Q0(str2);
            }
            eve.q(Q02, false, this.j);
            p(this.h);
            this.l = false;
            u();
            return;
        }
        this.l = false;
        if (a.b != null) {
            eve.H(a.b, false);
        }
        if (oz3Var2 == null) {
            this.d = new SparseIntArray();
            i4 = 0;
            i2 = 2;
            i3 = -16777216;
        } else {
            i = ((e) this.B).currentAccount;
            boolean z3 = this.j;
            i2 = 2;
            ArrayList arrayList = oz3Var2.f;
            i3 = -16777216;
            dve j = oz3Var2.j(z3 ? 1 : 0);
            if (j == null) {
                int i8 = ((nz3) oz3Var2.f.get(z3 ? 1 : 0)).d;
                i4 = 0;
                nz3 nz3Var = (nz3) oz3Var2.f.get(z3 ? 1 : 0);
                j1d b = nz3Var.b(i8);
                i1d i1dVar = ((nz3) oz3Var2.f.get(z3 ? 1 : 0)).b;
                dve dveVar2 = new dve(eve.Q0(eve.p0(b)));
                cve c2 = dveVar2.c(nz3Var.a(), b, i1dVar, i, true);
                dveVar2.u(c2.a);
                cveVar = c2;
                j = dveVar2;
            } else {
                i4 = 0;
                SparseArray sparseArray = j.e0;
                cveVar = sparseArray != null ? (cve) sparseArray.get(((nz3) arrayList.get(z3 ? 1 : 0)).e) : null;
            }
            String[] strArr = new String[1];
            if (j.b != null) {
                T0 = eve.T0(new File(j.b), null, strArr);
            } else {
                String str3 = j.d;
                T0 = str3 != null ? eve.T0(null, str3, strArr) : new SparseIntArray();
            }
            ((nz3) arrayList.get(z3 ? 1 : 0)).g = strArr[i4];
            if (cveVar != null) {
                SparseIntArray clone = T0.clone();
                cveVar.d(T0, clone);
                kwe kweVar = oz3Var2.c;
                if (kweVar != null && !TextUtils.isEmpty(kweVar.b) && (dveVar = cveVar.b) != null && dveVar.b == null && !dveVar.o()) {
                    cve.g(clone);
                    int i9 = eve.Fa;
                    int i10 = cveVar.c;
                    kxc h = oz3Var2.h();
                    qwc qwcVar = h == null ? null : (qwc) nva.i(h.attributes, qwc.class);
                    float[] fArr = new float[3];
                    if (qwcVar != null) {
                        i10 = qwcVar.center_color;
                    }
                    im2.j(i10 | (-16777216), fArr);
                    float f = fArr[1];
                    if (f > 0.06f) {
                        fArr[1] = Utilities.i(f * 1.6f, 0.7f, 0.4f);
                    }
                    fArr[2] = 0.945f;
                    clone.put(i9, im2.a(fArr));
                }
                T0 = clone;
            }
            SparseIntArray sparseIntArray = eve.am;
            for (int i11 = i4; i11 < sparseIntArray.size(); i11++) {
                int keyAt = sparseIntArray.keyAt(i11);
                int valueAt = sparseIntArray.valueAt(i11);
                if (T0.indexOfKey(keyAt) < 0 && (indexOfKey2 = T0.indexOfKey(valueAt)) >= 0) {
                    T0.put(keyAt, T0.valueAt(indexOfKey2));
                }
            }
            int[] iArr = eve.Zl;
            for (int i12 = i4; i12 < iArr.length; i12++) {
                if (T0.indexOfKey(i12) < 0) {
                    T0.put(i12, iArr[i12]);
                }
            }
            this.d = T0;
        }
        if (!TextUtils.isEmpty(le2.h(this.g))) {
            Drawable drawable2 = this.h;
            i6 = ((e) this.B).currentAccount;
            this.h = ro8.e(drawable2, i6, this.g, this.j);
        } else if (mbdVar != null) {
            this.h = y72.d(this.h, mbdVar, this.j);
        } else {
            if (oz3Var2.a) {
                dve d = oz3.d(this.j);
                i5 = ((e) this.B).currentAccount;
                eve.G(d, oz3Var2.g(i5, this.j ? 1 : 0), ((nz3) oz3Var2.f.get(this.j ? 1 : 0)).g, i7, i4);
                drawable = new ColorDrawable(i3);
            } else {
                int h2 = h(eve.ye);
                int h3 = h(eve.ze);
                int h4 = h(eve.Ae);
                int h5 = h(eve.Be);
                gi7 gi7Var2 = new gi7();
                gi7Var2.v(oz3Var2.k(this.j ? 1 : 0).settings.intensity, gi7Var2.t);
                dsb e = oz3Var2.e();
                if (gi7Var2.L == null) {
                    ImageReceiver imageReceiver = new ImageReceiver(null);
                    gi7Var2.L = imageReceiver;
                    imageReceiver.setAlpha(0.5f);
                    gi7Var2.L.n0(gi7Var2.M);
                    if (gi7Var2.N) {
                        gi7Var2.L.H();
                    }
                }
                gi7Var2.L.b0(vo5.b(e), "80_80", null, null, null, 0);
                gi7Var2.L.M(1);
                gi7Var2.L.L(1);
                gi7Var2.i();
                gi7Var2.q(true, h2, h3, h4, h5);
                gi7Var2.x(i7);
                int f2 = gi7Var2.f();
                boolean z4 = this.j;
                j11 j11Var = new j11((Object) this, (Object) gi7Var2, (byte) 19);
                nz3 nz3Var2 = (nz3) oz3Var2.f.get(z4 ? 1 : 0);
                if (nz3Var2 == null || nz3Var2.c == null) {
                    z2 = z4 ? 1 : 0;
                } else {
                    long i13 = oz3Var2.i(z4 ? 1 : 0);
                    cwc cwcVar = nz3Var2.c.gift;
                    dsb dsbVar = cwcVar.sticker;
                    ArrayList<ewc> arrayList2 = cwcVar.attributes;
                    if (arrayList2 != null && dsbVar == null) {
                        int size = arrayList2.size();
                        z2 = z4 ? 1 : 0;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= size) {
                                break;
                            }
                            ewc ewcVar = arrayList2.get(i14);
                            int i15 = i14 + 1;
                            int i16 = size;
                            ewc ewcVar2 = ewcVar;
                            if (ewcVar2 instanceof wwc) {
                                dsbVar = ((wwc) ewcVar2).document;
                                break;
                            } else {
                                size = i16;
                                i14 = i15;
                            }
                        }
                    } else {
                        z2 = z4 ? 1 : 0;
                    }
                    dsb dsbVar2 = dsbVar;
                    vo5 b2 = vo5.b(dsbVar2);
                    ImageReceiver imageReceiver2 = new ImageReceiver(null);
                    imageReceiver2.C1 = false;
                    imageReceiver2.b0(b2, "40_40_firstframe", null, ".jpg", dsbVar2, 1);
                    imageReceiver2.k1 = new tz1((Object) j11Var, i13, (byte) 4);
                    uo5.z().J(imageReceiver2, null);
                }
                oz3Var2 = oz3Var;
                oz3Var2.o(this.j ? 1 : 0, new gu1(this, oz3Var2, z2, gi7Var2, f2));
                drawable = gi7Var2;
            }
            this.h = drawable;
        }
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (z) {
            this.k = new AnimatorSet();
            if (gi7Var != null) {
                float[] fArr2 = new float[i2];
                // fill-array-data instruction
                fArr2[0] = 1.0f;
                fArr2[1] = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr2);
                byte b3 = 0;
                ofFloat.addUpdateListener(new eu1(gi7Var, b3));
                ofFloat.addListener(new hu1(gi7Var, b3));
                ofFloat.setDuration(200L);
                this.k.playTogether(ofFloat);
            }
            Drawable drawable3 = this.h;
            if (drawable3 instanceof gi7) {
                gi7 gi7Var3 = (gi7) drawable3;
                gi7Var3.u(0.0f);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                byte b4 = 1;
                ofFloat2.addUpdateListener(new eu1(gi7Var3, b4));
                ofFloat2.addListener(new hu1(gi7Var3, b4));
                ofFloat2.setDuration(250L);
                this.k.playTogether(ofFloat2);
            }
            this.k.start();
        }
        if (oz3Var2 != null || this.B.q6 < 0) {
            c = 0;
        } else {
            if (eve.I.o() == this.j) {
                Q0 = eve.I;
            } else {
                SharedPreferences sharedPreferences2 = a.b.getSharedPreferences("themeconfig", 0);
                String string3 = sharedPreferences2.getString("lastDayTheme", "Blue");
                if (eve.Q0(string3) != null && !eve.Q0(string3).o()) {
                    str2 = string3;
                }
                String string4 = sharedPreferences2.getString("lastDarkTheme", "Dark Blue");
                if (eve.Q0(string4) != null && eve.Q0(string4).o()) {
                    str = string4;
                }
                Q0 = this.j ? eve.Q0(str) : eve.Q0(str2);
            }
            c = 0;
            eve.q(Q0, false, this.j);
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
                if (this.m == yda.B0) {
                    r();
                    return;
                }
                n();
                o();
                p(this.h);
                v(1.0f);
                return;
            }
            boolean z = yda.B0;
            boolean z2 = z && !z;
            boolean z3 = this.l;
            if (z2) {
                if (z3 && !this.a.isEmpty()) {
                    r();
                    if (this.e == null) {
                        p(eve.r0());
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
                    eve.H(a.b, false);
                }
                n();
                o();
            }
            p(eve.r0());
            v(1.0f);
        }
    }

    public final void v(float f) {
        if (this.b.isEmpty()) {
            return;
        }
        int i = this.w;
        int i2 = eve.za;
        int l = l(i2, eve.Tc);
        int i3 = eve.Uc;
        int l2 = l(i2, i3);
        int l3 = l(eve.Ba, i3);
        int l4 = l(eve.Aa, eve.Vc);
        if (f != 1.0f) {
            i = im2.f(f, this.u, i);
            l = im2.f(f, this.q, l);
            l2 = im2.f(f, this.r, l2);
            l3 = im2.f(f, this.s, l3);
            l4 = im2.f(f, this.t, l4);
        }
        boolean z = this.x;
        b8a b8aVar = this.c;
        if (!z) {
            b8aVar.i(1).c.a(i);
            b8aVar.i(2).c.a(i);
        }
        Paint c = c("paintChatActionText");
        if (c != null) {
            ((TextPaint) c).linkColor = l2;
            c("paintChatActionText").setColor(l);
            c("paintChatBotButton").setColor(l3);
        }
        eve.B1(l, getDrawable("drawableMsgStickerCheck"));
        eve.B1(l, getDrawable("drawableMsgStickerClock"));
        eve.B1(l, getDrawable("drawableMsgStickerHalfCheck"));
        eve.B1(l, getDrawable("drawableMsgStickerPinned"));
        eve.B1(l, getDrawable("drawableMsgStickerReplies"));
        eve.B1(l, getDrawable("drawableMsgStickerViews"));
        eve.B1(l4, getDrawable("drawableBotInline"));
        eve.B1(l4, getDrawable("drawableBotLink"));
        eve.B1(l4, getDrawable("drawableBotLock"));
        eve.B1(l4, getDrawable("drawable_botInvite"));
        eve.B1(l4, getDrawable("drawableCommentSticker"));
        eve.B1(l4, getDrawable("drawableGoIcon"));
        eve.B1(l4, getDrawable("drawableReplyIcon"));
        eve.B1(l4, getDrawable("drawableShareIcon"));
        Bitmap bitmap = f != 1.0f ? this.v : null;
        b8aVar.getClass();
        Bitmap bitmap2 = f < 1.0f ? bitmap : null;
        if (b8aVar.h == bitmap2 && (bitmap2 == null || b8aVar.i == f)) {
            return;
        }
        b8aVar.h = bitmap2;
        b8aVar.i = f;
        b8aVar.j++;
    }
}
