// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.google.firebase.messaging.FirebaseMessaging;
import j$.util.Objects;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gk4 implements ne8, r73, y94 {
    public static final fk4 f = new fk4();
    public static gk4 h;
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public gk4(View view) {
        this.a = (byte) 7;
        am[] amVarArr = {new am(), new am(), new am()};
        this.c = amVarArr;
        this.d = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.e = animatorSet;
        animatorSet.playTogether(m(amVarArr[0], 0, ws7.d4, 0, ws7.W4), m(amVarArr[1], 0, ws7.d4, ws7.f2, ws7.W4), m(amVarArr[2], 0, ws7.d4, ws7.W4, ws7.W4), m(amVarArr[0], ws7.d4, 0, 1000, 400), m(amVarArr[1], ws7.d4, 0, 1000, 400), m(amVarArr[2], ws7.d4, 0, 1000, 400));
        animatorSet.addListener(new k8(this, view));
    }

    public static boolean B(int i, int i2, int i3) {
        int i4 = i * 14;
        return i4 > i2 && i4 < i3;
    }

    public static double Y(ek4 ek4Var, ek4 ek4Var2) {
        double d = ek4Var.a - ek4Var2.a;
        double d2 = ek4Var.b - ek4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(tj7[][][] tj7VarArr, int i, tj7 tj7Var) {
        tj7[] tj7VarArr2 = tj7VarArr[i + tj7Var.d][tj7Var.c];
        dk7 dk7Var = tj7Var.a;
        int ordinal = dk7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal == 2) {
                c = 1;
            } else if (ordinal == 4) {
                c = 3;
            } else {
                if (ordinal != 6) {
                    tk4.g(dk7Var, "Illegal mode ");
                    return;
                }
                c = 0;
            }
        }
        tj7 tj7Var2 = tj7VarArr2[c];
        if (tj7Var2 == null || tj7Var2.f > tj7Var.f) {
            tj7VarArr2[c] = tj7Var;
        }
    }

    public static boolean i(dk7 dk7Var, char c) {
        int ordinal = dk7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                if ((c < '`' ? t44.a[c] : -1) == -1) {
                    return false;
                }
            } else if (ordinal != 4) {
                if (ordinal == 6) {
                    return t44.c(String.valueOf(c));
                }
                return false;
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static boolean j(ud0 ud0Var) {
        return (ud0Var.a == null && ud0Var.b == null) ? false : true;
    }

    public static float k(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static void p(wjc wjcVar) {
        if (wjcVar != null) {
            ylc ylcVar = wjcVar.caption;
            if (ylcVar == null) {
                ylcVar = new ylc();
                wjcVar.caption = ylcVar;
            }
            if (ylcVar.text == null) {
                ylcVar.text = new isc();
            }
            ylc ylcVar2 = wjcVar.caption;
            if (ylcVar2.credit == null) {
                ylcVar2.credit = new isc();
            }
        }
    }

    public static boolean t(int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = i + i2 + i3 + i4 + i5;
        if (i6 >= 7) {
            int i7 = i6 * 3;
            if (B(i3, i7, i6 * 9) && B(i, i6, i7) && B(i2, i6, i7) && B(i4, i6, i7) && B(i5, i6, i7)) {
                return true;
            }
        }
        return false;
    }

    public static gk4 u() {
        gk4 gk4Var = h;
        if (gk4Var != null) {
            return gk4Var;
        }
        gk4 gk4Var2 = new gk4((byte) 2, false);
        h = gk4Var2;
        return gk4Var2;
    }

    public static ilf x(int i) {
        int F = qp8.F(i);
        return F != 0 ? F != 1 ? ilf.c(40) : ilf.c(26) : ilf.c(9);
    }

    public final boolean A() {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        ek4[] ek4VarArr = new ek4[3];
        int size2 = arrayList.size();
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            ek4 ek4Var = (ek4) obj;
            if (ek4Var.d >= 2) {
                if (i < 3) {
                    ek4VarArr[i] = ek4Var;
                }
                i++;
                f3 += ek4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((ek4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                if (i <= 3) {
                    ek4 ek4Var2 = ek4VarArr[0];
                    ek4 ek4Var3 = ek4VarArr[1];
                    ek4 ek4Var4 = ek4VarArr[2];
                    double[] dArr = {Y(ek4Var2, ek4Var3), Y(ek4Var3, ek4Var4), Y(ek4Var2, ek4Var4)};
                    Arrays.sort(dArr);
                    if (Math.abs(dArr[2] - (dArr[0] * 2.0d)) + Math.abs(dArr[2] - (dArr[1] * 2.0d)) > dArr[2] / 2.0d) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final synchronized void C() {
        if (this.b) {
            return;
        }
        Boolean M = M();
        this.d = M;
        if (M == null) {
            ((c64) ((ihb) this.c)).a(new tk4((byte) 6));
        }
        this.b = true;
    }

    public final synchronized boolean D() {
        Boolean bool;
        C();
        bool = (Boolean) this.d;
        return bool != null ? bool.booleanValue() : ((FirebaseMessaging) this.e).a.h();
    }

    @Override // y94
    public final m8f D1(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.e;
        y94 y94Var = (y94) this.c;
        if (i2 != 3 && i2 != 5) {
            this.b = true;
        }
        if (i2 != 3) {
            return y94Var.D1(i, i2);
        }
        vhb vhbVar = (vhb) sparseArray.get(i);
        if (vhbVar != null) {
            return vhbVar;
        }
        vhb vhbVar2 = new vhb(y94Var.D1(i, i2), (shb) this.d);
        sparseArray.put(i, vhbVar2);
        return vhbVar2;
    }

    public final boolean E(int i, int i2) {
        int lineForVertical;
        gk9 gk9Var = (gk9) this.c;
        Layout layout = gk9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (gk9Var.getPaddingLeft() + gk9Var.getLeft());
        int paddingTop = i2 - (gk9Var.getPaddingTop() + gk9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f2 = paddingLeft;
            if (f2 >= layout.getLineLeft(lineForVertical) && f2 <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void F(int i, int i2, int i3, int i4) {
        int M = pm.M(16.0f) + i;
        int M2 = (i3 - i2) - pm.M(16.0f);
        gk9 gk9Var = (gk9) this.c;
        gk9Var.layout(M, i4, Math.max(M, M2), gk9Var.getMeasuredHeight() + i4);
    }

    public final int G(int i, int i2, int i3) {
        int max = Math.max(0, ((i3 - i) - i2) - (pm.M(16.0f) << 1));
        gk9 gk9Var = (gk9) this.c;
        gk9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        return gk9Var.getMeasuredHeight();
    }

    public final void L() {
        wjc wjcVar;
        hm0 W = ((pj9) this.e).W();
        if (W == null || (wjcVar = W.b) == null) {
            return;
        }
        p(wjcVar);
        W.b.caption.text = eq9.f(((gk9) this.c).getText());
    }

    public final Boolean M() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        rk4 rk4Var = ((FirebaseMessaging) this.e).a;
        rk4Var.a();
        Context context = rk4Var.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final sq4 N() {
        sq4 sq4Var = (sq4) this.e;
        if (sq4Var != null) {
            return sq4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = l(i3, 8, i2);
        }
        int l = l(8, 7, l(8, 8, l(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            l = l(8, i4, l);
        }
        int i5 = ((il0) this.c).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = l(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = l(i8, 8, i);
        }
        sq4 a = sq4.a(l, i);
        if (a == null) {
            a = sq4.a(l ^ 21522, i ^ 21522);
        }
        this.e = a;
        if (a != null) {
            return a;
        }
        throw rq4.a();
    }

    public final ilf O() {
        ilf ilfVar = (ilf) this.d;
        if (ilfVar != null) {
            return ilfVar;
        }
        int i = ((il0) this.c).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            ilf c = ilf.c(i2);
            this.d = c;
            return c;
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = l(i7, i6, i5);
            }
        }
        ilf b = ilf.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.d = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = l(i8, i9, i4);
            }
        }
        ilf b2 = ilf.b(i4);
        if (b2 == null || (b2.a << 2) + 17 != i) {
            throw rq4.a();
        }
        this.d = b2;
        return b2;
    }

    @Override // y94
    public final void O0() {
        SparseArray sparseArray = (SparseArray) this.e;
        ((y94) this.c).O0();
        if (this.b) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((vhb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    public final void P() {
        if (((sq4) this.e) != null) {
            int i = qp8.G(8)[((sq4) this.e).b];
            il0 il0Var = (il0) this.c;
            int i2 = il0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (os2.a(i, i3, i4)) {
                        il0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void Q(View view) {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.e).cancel();
        }
    }

    @Override // ne8
    public final void S() {
        byte b = this.a;
    }

    @Override // y94
    public final void S1(a3a a3aVar) {
        ((y94) this.c).S1(a3aVar);
    }

    public final void U() {
        if (this.b) {
            ((zjb) this.e).f(new mz(this, (byte) 4));
            this.b = false;
        }
    }

    public final boolean V(String str, String str2) {
        synchronized (this) {
            if (!((h16) ((AtomicMarkableReference) this.c).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.c;
            atomicMarkableReference.set((h16) atomicMarkableReference.getReference(), true);
            u8f u8fVar = new u8f(this, (byte) 16);
            AtomicReference atomicReference = (AtomicReference) this.d;
            while (!atomicReference.compareAndSet(null, u8fVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((p03) ((f17) ((xf4) this.e).c).c).a(u8fVar);
            return true;
        }
    }

    public final void W(boolean z) {
        if (((boolean[]) this.d)[0]) {
            return;
        }
        lwf lwfVar = (lwf) ((yy) this.e).d;
        lwfVar.N3 = z;
        lwfVar.invalidate();
    }

    public final void X(ViewGroup viewGroup, wue wueVar, ud0 ud0Var, sd0 sd0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.c) != viewGroup) {
            if (this.b) {
                pd0 pd0Var = (pd0) this.e;
                int i = yd0.J;
                pd0Var.b(false);
            }
            this.c = viewGroup;
            this.d = (WindowManager) context.getSystemService(WindowManager.class);
            pd0 pd0Var2 = new pd0(this, context, wueVar, sd0Var);
            this.e = pd0Var2;
            l0 l0Var = new l0(this, (byte) 29);
            WeakHashMap weakHashMap = fqf.a;
            xpf.i(pd0Var2, l0Var);
        }
        ((pd0) this.e).a(ud0Var);
        if (this.b) {
            return;
        }
        if (((pd0) this.e).getParent() != null) {
            ((WindowManager) this.d).removeView((pd0) this.e);
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
        layoutParams.softInputMode = 16;
        layoutParams.flags |= -1945959040;
        pm.m(layoutParams);
        pm.x3((WindowManager) this.d, (pd0) this.e, layoutParams);
        ((WindowManager) this.d).addView((pd0) this.e, layoutParams);
        viewGroup.requestDisallowInterceptTouchEvent(true);
        this.b = true;
    }

    public final void Z(Runnable runnable, Executor executor) {
        synchronized (this.c) {
            if (this.b) {
                ((ArrayDeque) this.d).add(new lti(runnable, executor));
            } else {
                this.b = true;
                c0(runnable, executor);
            }
        }
    }

    public final void a0(SpannableString spannableString, int i) {
        am[] amVarArr = (am[]) this.c;
        int i2 = i + 1;
        spannableString.setSpan(amVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(amVarArr[1], i2, i3, 0);
        spannableString.setSpan(amVarArr[2], i3, i + 3, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ilf ilfVar, tj7[][][] tj7VarArr, int i, tj7 tj7Var) {
        int i2;
        int i3;
        char charAt;
        dk7 dk7Var;
        char charAt2;
        dk7 dk7Var2;
        char charAt3;
        dk7 dk7Var3;
        int i4;
        xu3 xu3Var = (xu3) this.d;
        int i5 = xu3Var.b;
        CharsetEncoder[] charsetEncoderArr = xu3Var.a;
        String str = (String) this.c;
        int length = str.length();
        int i6 = i + 1;
        dk7 dk7Var4 = dk7.h;
        if (i6 < length && Character.isHighSurrogate(str.charAt(i)) && Character.isLowSurrogate(str.charAt(i6))) {
            String substring = str.substring(i, i + 2);
            int length2 = charsetEncoderArr.length;
            if (i5 < 0 || !xu3Var.a(i5, substring)) {
                i5 = 0;
            } else {
                length2 = i5 + 1;
            }
            int i7 = length2;
            for (int i8 = i5; i8 < i7; i8++) {
                if (xu3Var.a(i8, substring)) {
                    a(tj7VarArr, i, new tj7(this, dk7Var4, i, i8, 2, tj7Var, ilfVar));
                }
            }
            return;
        }
        int length3 = charsetEncoderArr.length;
        if (i5 >= 0) {
            if (xu3.b(charsetEncoderArr[i5], str.charAt(i))) {
                length3 = i5 + 1;
                i2 = length3;
                for (i3 = i5; i3 < i2; i3++) {
                    if (xu3.b(charsetEncoderArr[i3], str.charAt(i))) {
                        a(tj7VarArr, i, new tj7(this, dk7Var4, i, i3, 1, tj7Var, ilfVar));
                    }
                }
                charAt = str.charAt(i);
                dk7Var = dk7.r;
                if (i(dk7Var, charAt)) {
                    a(tj7VarArr, i, new tj7(this, dk7Var, i, 0, 1, tj7Var, ilfVar));
                }
                charAt2 = str.charAt(i);
                dk7Var2 = dk7.e;
                int i9 = 2;
                if (i(dk7Var2, charAt2)) {
                    a(tj7VarArr, i, new tj7(this, dk7Var2, i, 0, (i6 >= length || !i(dk7Var2, str.charAt(i6))) ? 1 : 2, tj7Var, ilfVar));
                }
                charAt3 = str.charAt(i);
                dk7Var3 = dk7.d;
                if (i(dk7Var3, charAt3)) {
                    return;
                }
                if (i6 >= length || !i(dk7Var3, str.charAt(i6))) {
                    i4 = 1;
                } else {
                    int i10 = i + 2;
                    if (i10 < length && i(dk7Var3, str.charAt(i10))) {
                        i9 = 3;
                    }
                    i4 = i9;
                }
                a(tj7VarArr, i, new tj7(this, dk7Var3, i, 0, i4, tj7Var, ilfVar));
                return;
            }
        }
        i5 = 0;
        i2 = length3;
        while (i3 < i2) {
        }
        charAt = str.charAt(i);
        dk7Var = dk7.r;
        if (i(dk7Var, charAt)) {
        }
        charAt2 = str.charAt(i);
        dk7Var2 = dk7.e;
        int i92 = 2;
        if (i(dk7Var2, charAt2)) {
        }
        charAt3 = str.charAt(i);
        dk7Var3 = dk7.d;
        if (i(dk7Var3, charAt3)) {
        }
    }

    public final void b0() {
        synchronized (this.c) {
            if (((ArrayDeque) this.d).isEmpty()) {
                this.b = false;
                return;
            }
            lti ltiVar = (lti) ((ArrayDeque) this.d).remove();
            c0(ltiVar.b, ltiVar.a);
        }
    }

    public final void c(View view) {
        ArrayList arrayList = (ArrayList) this.d;
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.e).start();
        }
        if (arrayList.contains(view)) {
            return;
        }
        arrayList.add(view);
    }

    public final void c0(Runnable runnable, Executor executor) {
        try {
            executor.execute(new hzg((Object) this, (Object) runnable, (byte) 22));
        } catch (RejectedExecutionException unused) {
            b0();
        }
    }

    @Override // r73
    public final t73 createDataSource() {
        qc3 qc3Var = new qc3((String) this.e, 8000, 8000, this.b, (nw3) this.c);
        l9f l9fVar = (l9f) this.d;
        if (l9fVar != null) {
            qc3Var.addTransferListener(l9fVar);
        }
        return qc3Var;
    }

    public final void d() {
        gk9 gk9Var = (gk9) this.c;
        gk9Var.updateColors();
        int i = ave.A6;
        wue wueVar = (wue) this.d;
        ave.u0(i, wueVar);
        bwe.Y(gk9Var, bwe.K(0.5f, i), wueVar);
        xve K = bwe.K(0.35f, i);
        bwe.n(gk9Var, 1, K.a, -1, 2, K.d, wueVar);
    }

    @Override // ne8
    public final void d0(int i, boolean z, boolean z2) {
        switch (this.a) {
            case 5:
                ArrayList arrayList = (ArrayList) this.d;
                HashMap hashMap = (HashMap) this.c;
                if (!z && !hashMap.isEmpty() && !this.b) {
                    this.b = true;
                    ArrayList arrayList2 = new ArrayList();
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        Object obj = hashMap.get(arrayList.get(i2));
                        gba gbaVar = new gba();
                        arrayList2.add(gbaVar);
                        hs6 hs6Var = (hs6) obj;
                        String str = hs6Var.h;
                        if (str != null) {
                            gbaVar.c = str;
                        } else {
                            gbaVar.l = hs6Var;
                        }
                        gbaVar.e = hs6Var.c;
                        gbaVar.k = hs6Var.s;
                        CharSequence charSequence = hs6Var.I;
                        gbaVar.d = charSequence != null ? charSequence.toString() : null;
                        gbaVar.i = hs6Var.n;
                        gbaVar.j = hs6Var.r;
                        gbaVar.h = hs6Var.x;
                        pmb pmbVar = hs6Var.N;
                        if (pmbVar != null && hs6Var.H) {
                            gbaVar.m = pmbVar;
                            gbaVar.n = hs6Var.O;
                        }
                        System.currentTimeMillis();
                    }
                    ((wu1) ((s12) this.e).n1).C6(i, arrayList2, z2);
                    break;
                }
                break;
            default:
                ArrayList arrayList3 = (ArrayList) this.d;
                hr5 hr5Var = (hr5) this.e;
                HashMap hashMap2 = (HashMap) this.c;
                if (!hashMap2.isEmpty() && hr5Var.b != null && !this.b && !z) {
                    this.b = true;
                    ArrayList arrayList4 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        Object obj2 = hashMap2.get(arrayList3.get(i3));
                        gba gbaVar2 = new gba();
                        arrayList4.add(gbaVar2);
                        if (obj2 instanceof hs6) {
                            hs6 hs6Var2 = (hs6) obj2;
                            String str2 = hs6Var2.h;
                            if (str2 != null) {
                                gbaVar2.c = str2;
                            } else {
                                gbaVar2.l = hs6Var2;
                            }
                            gbaVar2.k = hs6Var2.s;
                            gbaVar2.e = hs6Var2.c;
                            CharSequence charSequence2 = hs6Var2.I;
                            gbaVar2.d = charSequence2 != null ? charSequence2.toString() : null;
                            gbaVar2.i = hs6Var2.n;
                            gbaVar2.j = hs6Var2.r;
                            gbaVar2.h = hs6Var2.x;
                        }
                    }
                    hr5Var.e(arrayList4, false);
                    break;
                }
                break;
        }
    }

    @Override // ne8
    public final boolean e() {
        switch (this.a) {
            case 5:
                return true;
            default:
                return ((hr5) this.e).b.e();
        }
    }

    public final void f() {
        wjc wjcVar;
        gk9 gk9Var = (gk9) this.c;
        hm0 W = ((pj9) this.e).W();
        if (W == null || (wjcVar = W.b) == null) {
            return;
        }
        p(wjcVar);
        urc urcVar = W.b.caption.text;
        if (String.valueOf(gk9Var.getText()).equals(eq9.l(urcVar))) {
            return;
        }
        gk9Var.setTextSilently(eq9.r(urcVar, null, true));
        gk9Var.f();
    }

    public final void g(y7g y7gVar) {
        ArrayList arrayList = (ArrayList) v();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u85 u85Var = (u85) obj;
            try {
                try {
                    pm.h3(new jt6((Object) u85Var.c, this.c, u85Var.a, (Object) "websocket error: ".concat(v85.b(y7gVar)), (byte) 25));
                } catch (Throwable unused) {
                    u85Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void h() {
        ArrayList arrayList = (ArrayList) v();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u85 u85Var = (u85) obj;
            try {
                try {
                    u85Var.getClass();
                } catch (Throwable unused) {
                    u85Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final int l(int i, int i2, int i3) {
        boolean z = this.b;
        il0 il0Var = (il0) this.c;
        int i4 = i3 << 1;
        return z ? il0Var.b(i2, i) : il0Var.b(i, i2) ? i4 | 1 : i4;
    }

    public final ValueAnimator m(am amVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new tl(this, amVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(t43.f);
        return ofInt;
    }

    public final void n(Canvas canvas) {
        gk9 gk9Var = (gk9) this.c;
        pj9 pj9Var = (pj9) this.e;
        ate L = pj9Var.L();
        if (L == null || gk9Var.getLayout() == null) {
            return;
        }
        canvas.save();
        canvas.translate(gk9Var.getPaddingLeft() + gk9Var.getLeft(), gk9Var.getPaddingTop() + gk9Var.getTop());
        L.Y(canvas, pj9Var.S(), 0);
        canvas.restore();
    }

    public final c27 o(ilf ilfVar, boolean z) {
        int i;
        CharsetEncoder[] charsetEncoderArr = ((xu3) this.d).a;
        String str = (String) this.c;
        int length = str.length();
        if (length == 0) {
            return new c27(this, ilfVar, new tj7(this, dk7.h, 0, 0, 0, null, ilfVar), z);
        }
        tj7[][][] tj7VarArr = (tj7[][][]) Array.newInstance((Class<?>) tj7.class, length + 1, charsetEncoderArr.length, 4);
        b(ilfVar, tj7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    tj7 tj7Var = tj7VarArr[i2][i3][i4];
                    if (tj7Var != null && i2 < length) {
                        b(ilfVar, tj7VarArr, i2, tj7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                tj7 tj7Var2 = tj7VarArr[length][i8][i9];
                if (tj7Var2 != null && (i = tj7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new c27(this, ilfVar, tj7VarArr[length][i5][i7], z);
        }
        throw new t50(zo6.o("Internal error: failed to encode \"", str, "\""));
    }

    public final gw6 q(UUID uuid, k74 k74Var) {
        String str = k74Var.b;
        if (this.b || TextUtils.isEmpty(str)) {
            str = (String) this.d;
        }
        if (TextUtils.isEmpty(str)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            a7i.l(uri, "The uri must be set.");
            throw new hw6(new z73(uri, 1, null, map, 0L, -1L, null, 0), uri, be9.h, 0L, new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        UUID uuid2 = w61.f;
        hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : w61.d.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.e)) {
            hashMap.putAll((HashMap) this.e);
        }
        return ivh.a(((gk4) this.c).createDataSource(), str, k74Var.a, hashMap);
    }

    public final gw6 r(l74 l74Var) {
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), l74Var.a, "\"}".getBytes(charset)};
        long j = 0;
        for (int i = 0; i < 3; i++) {
            j += bArr[i].length;
        }
        int i2 = (int) j;
        a7i.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i2));
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        t73 createDataSource = ((gk4) this.c).createDataSource();
        String str = l74Var.b;
        String e47Var = e47.i.toString();
        String valueOf = String.valueOf(i2);
        knh.a("Content-Length", valueOf);
        return ivh.a(createDataSource, str, bArr2, be9.j(2, new Object[]{"Content-Type", e47Var, "Content-Length", valueOf}, null));
    }

    public final void s(ArrayList arrayList) {
        gk9 gk9Var = (gk9) this.c;
        Layout layout = gk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new oj9(this, layout, gk9Var.getPaddingLeft() + gk9Var.getLeft(), gk9Var.getPaddingTop() + gk9Var.getTop(), (byte) 0));
    }

    public final List v() {
        synchronized (((ArrayList) this.d)) {
            if (!this.b) {
                return (ArrayList) this.e;
            }
            ArrayList arrayList = new ArrayList(((ArrayList) this.d).size());
            ArrayList arrayList2 = (ArrayList) this.d;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add((u85) obj);
            }
            this.e = arrayList;
            this.b = false;
            return arrayList;
        }
    }

    @Override // ne8
    public final void w() {
        byte b = this.a;
    }

    @Override // ne8
    public final void y(Editable editable) {
        byte b = this.a;
    }

    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final boolean z(int i, int i2, int[] iArr) {
        float f2;
        char c;
        float f3;
        ?? r16;
        char c2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = (ArrayList) this.d;
        boolean z = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int k = (int) k(iArr, i2);
        int i7 = iArr[2];
        il0 il0Var = (il0) this.c;
        int i8 = il0Var.b;
        int i9 = il0Var.a;
        int[] iArr2 = (int[]) this.e;
        Arrays.fill(iArr2, 0);
        int i10 = i;
        while (true) {
            f2 = Float.NaN;
            if (i10 < 0) {
                c = 2;
                break;
            }
            if (il0Var.b(k, i10)) {
                iArr2[2] = iArr2[2] + 1;
                i10--;
            } else {
                while (i10 >= 0 && !il0Var.b(k, i10)) {
                    c = c3;
                    int i11 = iArr2[1];
                    if (i11 > i7) {
                        break;
                    }
                    iArr2[1] = i11 + 1;
                    i10--;
                    c3 = c;
                }
                c = c3;
                if (i10 >= 0 && iArr2[1] <= i7) {
                    while (i10 >= 0 && il0Var.b(k, i10)) {
                        int i12 = iArr2[0];
                        if (i12 > i7) {
                            break;
                        }
                        iArr2[0] = i12 + 1;
                        i10--;
                    }
                    if (iArr2[0] <= i7) {
                        int i13 = i + 1;
                        while (i13 < i8 && il0Var.b(k, i13)) {
                            iArr2[c] = iArr2[c] + 1;
                            i13++;
                        }
                        if (i13 != i8) {
                            while (i13 < i8 && !il0Var.b(k, i13)) {
                                int i14 = iArr2[3];
                                if (i14 >= i7) {
                                    break;
                                }
                                iArr2[3] = i14 + 1;
                                i13++;
                            }
                            if (i13 != i8 && iArr2[3] < i7) {
                                while (i13 < i8 && il0Var.b(k, i13)) {
                                    int i15 = iArr2[4];
                                    if (i15 >= i7) {
                                        break;
                                    }
                                    iArr2[4] = i15 + 1;
                                    i13++;
                                }
                                int i16 = iArr2[4];
                                if (i16 < i7 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i16) - i6) * 5 < (i6 << 1) && t(iArr2)) {
                                    f3 = k(iArr2, i13);
                                }
                            }
                        }
                    }
                }
            }
        }
        f3 = Float.NaN;
        if (!Float.isNaN(f3)) {
            int i17 = (int) f3;
            int i18 = iArr[c];
            Arrays.fill(iArr2, 0);
            int i19 = k;
            while (true) {
                if (i19 < 0) {
                    break;
                }
                if (il0Var.b(i19, i17)) {
                    iArr2[c] = iArr2[c] + 1;
                    i19--;
                } else {
                    while (i19 >= 0 && !il0Var.b(i19, i17)) {
                        int i20 = iArr2[1];
                        if (i20 > i18) {
                            break;
                        }
                        iArr2[1] = i20 + 1;
                        i19--;
                    }
                    if (i19 >= 0 && iArr2[1] <= i18) {
                        while (i19 >= 0 && il0Var.b(i19, i17)) {
                            int i21 = iArr2[0];
                            if (i21 > i18) {
                                break;
                            }
                            iArr2[0] = i21 + 1;
                            i19--;
                        }
                        if (iArr2[0] <= i18) {
                            int i22 = k + 1;
                            while (i22 < i9 && il0Var.b(i22, i17)) {
                                iArr2[c] = iArr2[c] + 1;
                                i22++;
                            }
                            if (i22 != i9) {
                                while (i22 < i9 && !il0Var.b(i22, i17)) {
                                    int i23 = iArr2[3];
                                    if (i23 >= i18) {
                                        break;
                                    }
                                    iArr2[3] = i23 + 1;
                                    i22++;
                                }
                                if (i22 != i9 && iArr2[3] < i18) {
                                    while (i22 < i9 && il0Var.b(i22, i17)) {
                                        int i24 = iArr2[4];
                                        if (i24 >= i18) {
                                            break;
                                        }
                                        iArr2[4] = i24 + 1;
                                        i22++;
                                    }
                                    int i25 = iArr2[4];
                                    if (i25 < i18 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i25) - i6) * 5 < i6 && t(iArr2)) {
                                        f2 = k(iArr2, i22);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f4 = f2;
            if (!Float.isNaN(f4)) {
                int i26 = (int) f4;
                Arrays.fill(iArr2, 0);
                int i27 = 0;
                while (i17 >= i27 && i26 >= i27) {
                    r16 = z;
                    if (!il0Var.b(i26 - i27, i17 - i27)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i27++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] == 0) {
                    return r16;
                }
                while (i17 >= i27 && i26 >= i27 && !il0Var.b(i26 - i27, i17 - i27)) {
                    iArr2[1] = iArr2[1] + 1;
                    i27++;
                }
                if (iArr2[1] == 0) {
                    return r16;
                }
                while (i17 >= i27 && i26 >= i27 && il0Var.b(i26 - i27, i17 - i27)) {
                    iArr2[r16] = iArr2[r16] + 1;
                    i27++;
                }
                if (iArr2[r16] == 0) {
                    return r16;
                }
                int i28 = il0Var.b;
                int i29 = 1;
                while (true) {
                    int i30 = i17 + i29;
                    c2 = c4;
                    if (i30 >= i28 || (i5 = i26 + i29) >= i9 || !il0Var.b(i5, i30)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i29++;
                    c4 = c2;
                }
                while (true) {
                    int i31 = i17 + i29;
                    if (i31 >= i28 || (i4 = i26 + i29) >= i9 || il0Var.b(i4, i31)) {
                        break;
                    }
                    iArr2[c2] = iArr2[c2] + 1;
                    i29++;
                }
                if (iArr2[c2] == 0) {
                    return r16;
                }
                while (true) {
                    int i32 = i17 + i29;
                    if (i32 >= i28 || (i3 = i26 + i29) >= i9 || !il0Var.b(i3, i32)) {
                        break;
                    }
                    iArr2[4] = iArr2[4] + 1;
                    i29++;
                }
                if (iArr2[4] == 0) {
                    return r16;
                }
                int i33 = r16;
                int i34 = i33;
                while (i33 < 5) {
                    int i35 = iArr2[i33];
                    if (i35 == 0) {
                        return r16;
                    }
                    i34 += i35;
                    i33++;
                }
                if (i34 < 7) {
                    return r16;
                }
                float f5 = i34 / 7.0f;
                float f6 = f5 / 1.333f;
                if (Math.abs(f5 - iArr2[r16]) >= f6 || Math.abs(f5 - iArr2[1]) >= f6 || Math.abs((f5 * 3.0f) - iArr2[c]) >= 3.0f * f6 || Math.abs(f5 - iArr2[c2]) >= f6 || Math.abs(f5 - iArr2[4]) >= f6) {
                    return r16;
                }
                float f7 = i6 / 7.0f;
                for (int i36 = r16; i36 < arrayList.size(); i36++) {
                    ek4 ek4Var = (ek4) arrayList.get(i36);
                    float f8 = ek4Var.c;
                    float f9 = ek4Var.a;
                    float f10 = ek4Var.b;
                    if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                        float abs = Math.abs(f7 - f8);
                        if (abs <= 1.0f || abs <= f8) {
                            int i37 = ek4Var.d;
                            int i38 = i37 + 1;
                            float f11 = i37;
                            float f12 = (f9 * f11) + f4;
                            float f13 = i38;
                            arrayList.set(i36, new ek4(f12 / f13, c50.A(f11, f10, f3, f13), c50.A(f11, ek4Var.c, f7, f13), i38));
                            return true;
                        }
                    }
                }
                arrayList.add(new ek4(f4, f3, f7, 1));
                return true;
            }
        }
        return false;
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void R() {
    }

    private final void T() {
    }

    private final void H(Editable editable) {
    }

    private final void I(Editable editable) {
    }

    public /* synthetic */ gk4(ss7 ss7Var, HashMap hashMap, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = ss7Var;
        this.c = hashMap;
        this.d = arrayList;
    }

    public /* synthetic */ gk4(byte b, boolean z) {
        this.a = b;
    }

    public gk4(x7g x7gVar) {
        this.a = (byte) 11;
        this.d = new ArrayList();
        this.b = true;
        this.c = x7gVar;
    }

    public gk4(Context context, wue wueVar, pj9 pj9Var) {
        this.a = (byte) 14;
        this.d = wueVar;
        this.e = pj9Var;
        gk9 gk9Var = new gk9(context, wueVar);
        this.c = gk9Var;
        gk9Var.setPadding(pm.M(2.0f), pm.M(4.0f), pm.M(2.0f), pm.M(2.0f));
        gk9Var.setAllowNewlines(false);
        gk9Var.setInputType(147457);
        gk9Var.setGravity(8388659);
        gk9Var.setTextSize(1, Math.max(8, oia.S0 - 2));
        gk9Var.setHint(rf6.M0(2131754447, null));
        gk9Var.setListener(new xc9(this, pj9Var, false, (byte) 3));
        gk9Var.setDelegate(new ga8((Object) this, (Object) pj9Var, (byte) 26));
        d();
    }

    public gk4(y94 y94Var, shb shbVar) {
        this.a = (byte) 15;
        this.c = y94Var;
        this.d = shbVar;
        this.e = new SparseArray();
    }

    public gk4(il0 il0Var, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                int i = il0Var.b;
                if (i >= 21 && i <= 177 && (i & 3) == 1 && il0Var.a == i) {
                    this.c = il0Var;
                    return;
                }
                throw rq4.a();
            default:
                this.c = il0Var;
                this.d = new ArrayList();
                this.e = new int[5];
                return;
        }
    }

    public gk4(Context context, Looper looper, Looper looper2, y74 y74Var, xjb xjbVar) {
        this.a = (byte) 1;
        this.c = context.getApplicationContext();
        this.e = xjbVar.a(looper, null);
        this.d = new j10(this, xjbVar.a(looper2, null), y74Var);
    }

    public gk4(String str, boolean z, gk4 gk4Var) {
        this.a = (byte) 9;
        a7i.f((z && TextUtils.isEmpty(str)) ? false : true);
        this.c = gk4Var;
        this.d = str;
        this.b = z;
        this.e = new HashMap();
    }

    public gk4(byte b) {
        this.a = b;
        switch (b) {
            case 16:
                this.c = new Object();
                this.d = new ArrayDeque();
                this.e = new AtomicReference();
                break;
            default:
                this.c = new nw3((byte) 11);
                break;
        }
    }

    public gk4(String str, Charset charset, boolean z, x54 x54Var) {
        this.a = (byte) 13;
        this.c = str;
        this.b = z;
        this.d = new xu3(str, charset);
        this.e = x54Var;
    }

    public gk4(xf4 xf4Var, boolean z) {
        this.a = (byte) 17;
        this.e = xf4Var;
        this.d = new AtomicReference(null);
        this.b = z;
        this.c = new AtomicMarkableReference(new h16(z ? TLObject.FLAG_13 : 1024), false);
    }

    public gk4(FirebaseMessaging firebaseMessaging, ihb ihbVar) {
        this.a = (byte) 8;
        this.e = firebaseMessaging;
        this.c = ihbVar;
    }

    public gk4(boolean[] zArr, yy yyVar) {
        this.a = (byte) 4;
        this.d = zArr;
        this.e = yyVar;
        this.c = new float[4];
    }
}
