// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lq4 implements bc3, zo8, nf4 {
    public static final kq4 e = new kq4();
    public static lq4 f;
    public boolean a;
    public Object b;
    public Object c;
    public Object d;

    public lq4(View view) {
        lm[] lmVarArr = {new lm(), new lm(), new lm()};
        this.b = lmVarArr;
        this.c = new ArrayList();
        AnimatorSet animatorSet = new AnimatorSet();
        this.d = animatorSet;
        animatorSet.playTogether(k(lmVarArr[0], 0, q28.d4, 0, q28.W4), k(lmVarArr[1], 0, q28.d4, q28.f2, q28.W4), k(lmVarArr[2], 0, q28.d4, q28.W4, q28.W4), k(lmVarArr[0], q28.d4, 0, 1000, 400), k(lmVarArr[1], q28.d4, 0, 1000, 400), k(lmVarArr[2], q28.d4, 0, 1000, 400));
        animatorSet.addListener(new k8(this, view));
    }

    public static double I(jq4 jq4Var, jq4 jq4Var2) {
        double d = jq4Var.a - jq4Var2.a;
        double d2 = jq4Var.b - jq4Var2.b;
        return (d2 * d2) + (d * d);
    }

    public static void a(jt7[][][] jt7VarArr, int i, jt7 jt7Var) {
        jt7[] jt7VarArr2 = jt7VarArr[i + jt7Var.d][jt7Var.c];
        tt7 tt7Var = jt7Var.a;
        int ordinal = tt7Var.ordinal();
        char c = 2;
        if (ordinal != 1) {
            if (ordinal == 2) {
                c = 1;
            } else if (ordinal == 4) {
                c = 3;
            } else {
                if (ordinal != 6) {
                    zq4.f(tt7Var, "Illegal mode ");
                    return;
                }
                c = 0;
            }
        }
        jt7 jt7Var2 = jt7VarArr2[c];
        if (jt7Var2 == null || jt7Var2.f > jt7Var.f) {
            jt7VarArr2[c] = jt7Var;
        }
    }

    public static boolean f(tt7 tt7Var, char c) {
        int ordinal = tt7Var.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                if ((c < '`' ? fa4.a[c] : -1) == -1) {
                    return false;
                }
            } else if (ordinal != 4) {
                if (ordinal == 6) {
                    return fa4.c(String.valueOf(c));
                }
                return false;
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static boolean h(qe0 qe0Var) {
        return (qe0Var.a == null && qe0Var.b == null) ? false : true;
    }

    public static float i(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean o(int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = i + i2 + i3 + i4 + i5;
        if (i6 >= 7) {
            int i7 = i6 * 3;
            if (v(i3, i7, i6 * 9) && v(i, i6, i7) && v(i2, i6, i7) && v(i4, i6, i7) && v(i5, i6, i7)) {
                return true;
            }
        }
        return false;
    }

    public static lq4 p() {
        lq4 lq4Var = f;
        if (lq4Var != null) {
            return lq4Var;
        }
        lq4 lq4Var2 = new lq4();
        f = lq4Var2;
        return lq4Var2;
    }

    public static mhe r(int i) {
        int F = g09.F(i);
        return F != 0 ? F != 1 ? mhe.c(40) : mhe.c(26) : mhe.c(9);
    }

    public static boolean v(int i, int i2, int i3) {
        int i4 = i * 14;
        return i4 > i2 && i4 < i3;
    }

    public final dx4 A() {
        dx4 dx4Var = (dx4) this.d;
        if (dx4Var != null) {
            return dx4Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = j(i3, 8, i2);
        }
        int j = j(8, 7, j(8, 8, j(7, 8, i2)));
        for (int i4 = 5; i4 >= 0; i4--) {
            j = j(8, i4, j);
        }
        int i5 = ((jm0) this.b).b;
        int i6 = i5 - 7;
        for (int i7 = i5 - 1; i7 >= i6; i7--) {
            i = j(8, i7, i);
        }
        for (int i8 = i5 - 8; i8 < i5; i8++) {
            i = j(i8, 8, i);
        }
        dx4 a = dx4.a(j, i);
        if (a == null) {
            a = dx4.a(j ^ 21522, i ^ 21522);
        }
        this.d = a;
        if (a != null) {
            return a;
        }
        throw cx4.a();
    }

    public final mhe B() {
        mhe mheVar = (mhe) this.c;
        if (mheVar != null) {
            return mheVar;
        }
        int i = ((jm0) this.b).b;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            mhe c = mhe.c(i2);
            this.c = c;
            return c;
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = j(i7, i6, i5);
            }
        }
        mhe b = mhe.b(i5);
        if (b != null && (b.a << 2) + 17 == i) {
            this.c = b;
            return b;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = j(i8, i9, i4);
            }
        }
        mhe b2 = mhe.b(i4);
        if (b2 == null || (b2.a << 2) + 17 != i) {
            throw cx4.a();
        }
        this.c = b2;
        return b2;
    }

    public final void C() {
        if (((dx4) this.d) != null) {
            int i = g09.G(8)[((dx4) this.d).b];
            jm0 jm0Var = (jm0) this.b;
            int i2 = jm0Var.b;
            for (int i3 = 0; i3 < i2; i3++) {
                for (int i4 = 0; i4 < i2; i4++) {
                    if (rw2.a(i, i3, i4)) {
                        jm0Var.a(i4, i3);
                    }
                }
            }
        }
    }

    public final void D(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        arrayList.remove(view);
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).cancel();
        }
    }

    @Override // nf4
    public final m4e D0(int i, int i2) {
        SparseArray sparseArray = (SparseArray) this.d;
        nf4 nf4Var = (nf4) this.b;
        if (i2 != 3 && i2 != 5) {
            this.a = true;
        }
        if (i2 != 3) {
            return nf4Var.D0(i, i2);
        }
        oxb oxbVar = (oxb) sparseArray.get(i);
        if (oxbVar != null) {
            return oxbVar;
        }
        oxb oxbVar2 = new oxb(nf4Var.D0(i, i2), (lxb) this.c);
        sparseArray.put(i, oxbVar2);
        return oxbVar2;
    }

    public final void E() {
        if (this.a) {
            ((tzb) this.d).f(new f00(this, (byte) 4));
            this.a = false;
        }
    }

    @Override // nf4
    public final void E0(bga bgaVar) {
        ((nf4) this.b).E0(bgaVar);
    }

    public final boolean F(String str, String str2) {
        synchronized (this) {
            if (!((ma6) ((AtomicMarkableReference) this.b).getReference()).c(str, str2)) {
                return false;
            }
            AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) this.b;
            atomicMarkableReference.set((ma6) atomicMarkableReference.getReference(), true);
            u6e u6eVar = new u6e(this, (byte) 10);
            AtomicReference atomicReference = (AtomicReference) this.c;
            while (!atomicReference.compareAndSet(null, u6eVar)) {
                if (atomicReference.get() != null) {
                    return true;
                }
            }
            ((x43) ((fa7) ((sl4) this.d).c).c).a(u6eVar);
            return true;
        }
    }

    public final void G(boolean z) {
        if (((boolean[]) this.c)[0]) {
            return;
        }
        mse mseVar = (mse) ((rz) this.d).d;
        mseVar.N3 = z;
        mseVar.invalidate();
    }

    public final void H(ViewGroup viewGroup, bqd bqdVar, qe0 qe0Var, oe0 oe0Var) {
        Objects.requireNonNull(viewGroup);
        Context context = viewGroup.getContext();
        if (((ViewGroup) this.b) != viewGroup) {
            if (this.a) {
                le0 le0Var = (le0) this.d;
                int i = ve0.J;
                le0Var.b(false);
            }
            this.b = viewGroup;
            this.c = (WindowManager) context.getSystemService(WindowManager.class);
            le0 le0Var2 = new le0(this, context, bqdVar, oe0Var);
            this.d = le0Var2;
            l0 l0Var = new l0(this, (byte) 29);
            WeakHashMap weakHashMap = dme.a;
            vle.i(le0Var2, l0Var);
        }
        ((le0) this.d).a(qe0Var);
        if (this.a) {
            return;
        }
        if (((le0) this.d).getParent() != null) {
            ((WindowManager) this.c).removeView((le0) this.d);
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 0, -3);
        layoutParams.softInputMode = 16;
        layoutParams.flags |= -1945959040;
        an.m(layoutParams);
        an.x3((WindowManager) this.c, (le0) this.d, layoutParams);
        ((WindowManager) this.c).addView((le0) this.d, layoutParams);
        viewGroup.requestDisallowInterceptTouchEvent(true);
        this.a = true;
    }

    public final void J(Runnable runnable, Executor executor) {
        synchronized (this.b) {
            if (this.a) {
                ((ArrayDeque) this.c).add(new kqh(runnable, executor));
            } else {
                this.a = true;
                M(runnable, executor);
            }
        }
    }

    public final void K(SpannableString spannableString, int i) {
        lm[] lmVarArr = (lm[]) this.b;
        int i2 = i + 1;
        spannableString.setSpan(lmVarArr[0], i, i2, 0);
        int i3 = i + 2;
        spannableString.setSpan(lmVarArr[1], i2, i3, 0);
        spannableString.setSpan(lmVarArr[2], i3, i + 3, 0);
    }

    public final void L() {
        synchronized (this.b) {
            if (((ArrayDeque) this.c).isEmpty()) {
                this.a = false;
                return;
            }
            kqh kqhVar = (kqh) ((ArrayDeque) this.c).remove();
            M(kqhVar.b, kqhVar.a);
        }
    }

    public final void M(Runnable runnable, Executor executor) {
        try {
            executor.execute(new dwf((Object) this, (Object) runnable, (byte) 22));
        } catch (RejectedExecutionException unused) {
            L();
        }
    }

    @Override // nf4
    public final void S() {
        SparseArray sparseArray = (SparseArray) this.d;
        ((nf4) this.b).S();
        if (this.a) {
            for (int i = 0; i < sparseArray.size(); i++) {
                ((oxb) sparseArray.valueAt(i)).i = true;
            }
        }
    }

    @Override // zo8
    public final void U(int i, boolean z, boolean z2) {
        ArrayList arrayList = (ArrayList) this.c;
        c06 c06Var = (c06) this.d;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.isEmpty() || c06Var.b == null || this.a || z) {
            return;
        }
        this.a = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            woa woaVar = new woa();
            arrayList2.add(woaVar);
            if (obj instanceof j17) {
                j17 j17Var = (j17) obj;
                String str = j17Var.h;
                if (str != null) {
                    woaVar.c = str;
                } else {
                    woaVar.l = j17Var;
                }
                woaVar.k = j17Var.s;
                woaVar.e = j17Var.c;
                CharSequence charSequence = j17Var.I;
                woaVar.d = charSequence != null ? charSequence.toString() : null;
                woaVar.i = j17Var.n;
                woaVar.j = j17Var.r;
                woaVar.h = j17Var.x;
            }
        }
        c06Var.e(arrayList2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(mhe mheVar, jt7[][][] jt7VarArr, int i, jt7 jt7Var) {
        int i2;
        int i3;
        char charAt;
        tt7 tt7Var;
        char charAt2;
        tt7 tt7Var2;
        char charAt3;
        tt7 tt7Var3;
        int i4;
        mz3 mz3Var = (mz3) this.c;
        int i5 = mz3Var.b;
        CharsetEncoder[] charsetEncoderArr = mz3Var.a;
        String str = (String) this.b;
        int length = str.length();
        int i6 = i + 1;
        tt7 tt7Var4 = tt7.h;
        if (i6 < length && Character.isHighSurrogate(str.charAt(i)) && Character.isLowSurrogate(str.charAt(i6))) {
            String substring = str.substring(i, i + 2);
            int length2 = charsetEncoderArr.length;
            if (i5 < 0 || !mz3Var.a(i5, substring)) {
                i5 = 0;
            } else {
                length2 = i5 + 1;
            }
            int i7 = length2;
            for (int i8 = i5; i8 < i7; i8++) {
                if (mz3Var.a(i8, substring)) {
                    a(jt7VarArr, i, new jt7(this, tt7Var4, i, i8, 2, jt7Var, mheVar));
                }
            }
            return;
        }
        int length3 = charsetEncoderArr.length;
        if (i5 >= 0) {
            if (mz3.b(charsetEncoderArr[i5], str.charAt(i))) {
                length3 = i5 + 1;
                i2 = length3;
                for (i3 = i5; i3 < i2; i3++) {
                    if (mz3.b(charsetEncoderArr[i3], str.charAt(i))) {
                        a(jt7VarArr, i, new jt7(this, tt7Var4, i, i3, 1, jt7Var, mheVar));
                    }
                }
                charAt = str.charAt(i);
                tt7Var = tt7.r;
                if (f(tt7Var, charAt)) {
                    a(jt7VarArr, i, new jt7(this, tt7Var, i, 0, 1, jt7Var, mheVar));
                }
                charAt2 = str.charAt(i);
                tt7Var2 = tt7.e;
                int i9 = 2;
                if (f(tt7Var2, charAt2)) {
                    a(jt7VarArr, i, new jt7(this, tt7Var2, i, 0, (i6 >= length || !f(tt7Var2, str.charAt(i6))) ? 1 : 2, jt7Var, mheVar));
                }
                charAt3 = str.charAt(i);
                tt7Var3 = tt7.d;
                if (f(tt7Var3, charAt3)) {
                    return;
                }
                if (i6 >= length || !f(tt7Var3, str.charAt(i6))) {
                    i4 = 1;
                } else {
                    int i10 = i + 2;
                    if (i10 < length && f(tt7Var3, str.charAt(i10))) {
                        i9 = 3;
                    }
                    i4 = i9;
                }
                a(jt7VarArr, i, new jt7(this, tt7Var3, i, 0, i4, jt7Var, mheVar));
                return;
            }
        }
        i5 = 0;
        i2 = length3;
        while (i3 < i2) {
        }
        charAt = str.charAt(i);
        tt7Var = tt7.r;
        if (f(tt7Var, charAt)) {
        }
        charAt2 = str.charAt(i);
        tt7Var2 = tt7.e;
        int i92 = 2;
        if (f(tt7Var2, charAt2)) {
        }
        charAt3 = str.charAt(i);
        tt7Var3 = tt7.d;
        if (f(tt7Var3, charAt3)) {
        }
    }

    public final void c(View view) {
        ArrayList arrayList = (ArrayList) this.c;
        if (arrayList.isEmpty()) {
            ((AnimatorSet) this.d).start();
        }
        if (arrayList.contains(view)) {
            return;
        }
        arrayList.add(view);
    }

    @Override // bc3
    public final dc3 createDataSource() {
        ah3 ah3Var = new ah3((String) this.d, 8000, 8000, this.a, (ts4) this.b);
        k5e k5eVar = (k5e) this.c;
        if (k5eVar != null) {
            ah3Var.addTransferListener(k5eVar);
        }
        return ah3Var;
    }

    public final void d(l4f l4fVar) {
        ArrayList arrayList = (ArrayList) q();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            of5 of5Var = (of5) obj;
            try {
                try {
                    an.h3(new z17((Object) of5Var.c, this.b, of5Var.a, (Object) "websocket error: ".concat(pf5.b(l4fVar)), (byte) 25));
                } catch (Throwable unused) {
                    of5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void e() {
        ArrayList arrayList = (ArrayList) q();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            of5 of5Var = (of5) obj;
            try {
                try {
                    of5Var.getClass();
                } catch (Throwable unused) {
                    of5Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // zo8
    public final boolean g() {
        return ((c06) this.d).b.g();
    }

    public final int j(int i, int i2, int i3) {
        boolean z = this.a;
        jm0 jm0Var = (jm0) this.b;
        int i4 = i3 << 1;
        return z ? jm0Var.b(i2, i) : jm0Var.b(i, i2) ? i4 | 1 : i4;
    }

    public final ValueAnimator k(lm lmVar, int i, int i2, int i3, int i4) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new em(this, lmVar, (byte) 15));
        ofInt.setDuration(i4);
        ofInt.setStartDelay(i3);
        ofInt.setInterpolator(c93.f);
        return ofInt;
    }

    public final s63 l(mhe mheVar, boolean z) {
        int i;
        CharsetEncoder[] charsetEncoderArr = ((mz3) this.c).a;
        String str = (String) this.b;
        int length = str.length();
        if (length == 0) {
            return new s63(this, mheVar, new jt7(this, tt7.h, 0, 0, 0, null, mheVar), z);
        }
        jt7[][][] jt7VarArr = (jt7[][][]) Array.newInstance((Class<?>) jt7.class, length + 1, charsetEncoderArr.length, 4);
        b(mheVar, jt7VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    jt7 jt7Var = jt7VarArr[i2][i3][i4];
                    if (jt7Var != null && i2 < length) {
                        b(mheVar, jt7VarArr, i2, jt7Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                jt7 jt7Var2 = jt7VarArr[length][i8][i9];
                if (jt7Var2 != null && (i = jt7Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new s63(this, mheVar, jt7VarArr[length][i5][i7], z);
        }
        throw new n60(cz6.n("Internal error: failed to encode \"", str, "\""));
    }

    public final g57 m(UUID uuid, yc4 yc4Var) {
        String str = yc4Var.b;
        if (this.a || TextUtils.isEmpty(str)) {
            str = (String) this.c;
        }
        if (TextUtils.isEmpty(str)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            v2h.l(uri, "The uri must be set.");
            throw new h57(new jc3(uri, 1, null, map, 0L, -1L, null, 0), uri, zp9.h, 0L, new IllegalStateException("No license URL"));
        }
        HashMap hashMap = new HashMap();
        UUID uuid2 = k81.f;
        hashMap.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : k81.d.equals(uuid) ? "application/json" : "application/octet-stream");
        if (uuid2.equals(uuid)) {
            hashMap.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.d)) {
            hashMap.putAll((HashMap) this.d);
        }
        return dqg.a(((lq4) this.b).createDataSource(), str, yc4Var.a, hashMap);
    }

    public final g57 n(zc4 zc4Var) {
        Charset charset = StandardCharsets.UTF_8;
        byte[][] bArr = {"{\"signedRequest\":\"".getBytes(charset), zc4Var.a, "\"}".getBytes(charset)};
        long j = 0;
        for (int i = 0; i < 3; i++) {
            j += bArr[i].length;
        }
        int i2 = (int) j;
        v2h.d(j, "the total number of elements (%s) in the arrays must fit in an int", j == ((long) i2));
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < 3; i4++) {
            byte[] bArr3 = bArr[i4];
            System.arraycopy(bArr3, 0, bArr2, i3, bArr3.length);
            i3 += bArr3.length;
        }
        dc3 createDataSource = ((lq4) this.b).createDataSource();
        String str = zc4Var.b;
        String dd7Var = dd7.i.toString();
        String valueOf = String.valueOf(i2);
        l4g.a("Content-Length", valueOf);
        return dqg.a(createDataSource, str, bArr2, zp9.j(2, new Object[]{"Content-Type", dd7Var, "Content-Length", valueOf}, null));
    }

    public final List q() {
        synchronized (((ArrayList) this.c)) {
            if (!this.a) {
                return (ArrayList) this.d;
            }
            ArrayList arrayList = new ArrayList(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add((of5) obj);
            }
            this.d = arrayList;
            this.a = false;
            return arrayList;
        }
    }

    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v5 */
    public final boolean s(int i, int i2, int[] iArr) {
        float f2;
        char c;
        float f3;
        ?? r16;
        char c2;
        int i3;
        int i4;
        int i5;
        ArrayList arrayList = (ArrayList) this.c;
        boolean z = false;
        char c3 = 2;
        char c4 = 3;
        int i6 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int i7 = (int) i(iArr, i2);
        int i8 = iArr[2];
        jm0 jm0Var = (jm0) this.b;
        int i9 = jm0Var.b;
        int i10 = jm0Var.a;
        int[] iArr2 = (int[]) this.d;
        Arrays.fill(iArr2, 0);
        int i11 = i;
        while (true) {
            f2 = Float.NaN;
            if (i11 < 0) {
                c = 2;
                break;
            }
            if (jm0Var.b(i7, i11)) {
                iArr2[2] = iArr2[2] + 1;
                i11--;
            } else {
                while (i11 >= 0 && !jm0Var.b(i7, i11)) {
                    c = c3;
                    int i12 = iArr2[1];
                    if (i12 > i8) {
                        break;
                    }
                    iArr2[1] = i12 + 1;
                    i11--;
                    c3 = c;
                }
                c = c3;
                if (i11 >= 0 && iArr2[1] <= i8) {
                    while (i11 >= 0 && jm0Var.b(i7, i11)) {
                        int i13 = iArr2[0];
                        if (i13 > i8) {
                            break;
                        }
                        iArr2[0] = i13 + 1;
                        i11--;
                    }
                    if (iArr2[0] <= i8) {
                        int i14 = i + 1;
                        while (i14 < i9 && jm0Var.b(i7, i14)) {
                            iArr2[c] = iArr2[c] + 1;
                            i14++;
                        }
                        if (i14 != i9) {
                            while (i14 < i9 && !jm0Var.b(i7, i14)) {
                                int i15 = iArr2[3];
                                if (i15 >= i8) {
                                    break;
                                }
                                iArr2[3] = i15 + 1;
                                i14++;
                            }
                            if (i14 != i9 && iArr2[3] < i8) {
                                while (i14 < i9 && jm0Var.b(i7, i14)) {
                                    int i16 = iArr2[4];
                                    if (i16 >= i8) {
                                        break;
                                    }
                                    iArr2[4] = i16 + 1;
                                    i14++;
                                }
                                int i17 = iArr2[4];
                                if (i17 < i8 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i17) - i6) * 5 < (i6 << 1) && o(iArr2)) {
                                    f3 = i(iArr2, i14);
                                }
                            }
                        }
                    }
                }
            }
        }
        f3 = Float.NaN;
        if (!Float.isNaN(f3)) {
            int i18 = (int) f3;
            int i19 = iArr[c];
            Arrays.fill(iArr2, 0);
            int i20 = i7;
            while (true) {
                if (i20 < 0) {
                    break;
                }
                if (jm0Var.b(i20, i18)) {
                    iArr2[c] = iArr2[c] + 1;
                    i20--;
                } else {
                    while (i20 >= 0 && !jm0Var.b(i20, i18)) {
                        int i21 = iArr2[1];
                        if (i21 > i19) {
                            break;
                        }
                        iArr2[1] = i21 + 1;
                        i20--;
                    }
                    if (i20 >= 0 && iArr2[1] <= i19) {
                        while (i20 >= 0 && jm0Var.b(i20, i18)) {
                            int i22 = iArr2[0];
                            if (i22 > i19) {
                                break;
                            }
                            iArr2[0] = i22 + 1;
                            i20--;
                        }
                        if (iArr2[0] <= i19) {
                            int i23 = i7 + 1;
                            while (i23 < i10 && jm0Var.b(i23, i18)) {
                                iArr2[c] = iArr2[c] + 1;
                                i23++;
                            }
                            if (i23 != i10) {
                                while (i23 < i10 && !jm0Var.b(i23, i18)) {
                                    int i24 = iArr2[3];
                                    if (i24 >= i19) {
                                        break;
                                    }
                                    iArr2[3] = i24 + 1;
                                    i23++;
                                }
                                if (i23 != i10 && iArr2[3] < i19) {
                                    while (i23 < i10 && jm0Var.b(i23, i18)) {
                                        int i25 = iArr2[4];
                                        if (i25 >= i19) {
                                            break;
                                        }
                                        iArr2[4] = i25 + 1;
                                        i23++;
                                    }
                                    int i26 = iArr2[4];
                                    if (i26 < i19 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[c]) + iArr2[3]) + i26) - i6) * 5 < i6 && o(iArr2)) {
                                        f2 = i(iArr2, i23);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            float f4 = f2;
            if (!Float.isNaN(f4)) {
                int i27 = (int) f4;
                Arrays.fill(iArr2, 0);
                int i28 = 0;
                while (i18 >= i28 && i27 >= i28) {
                    r16 = z;
                    if (!jm0Var.b(i27 - i28, i18 - i28)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i28++;
                    z = r16 == true ? 1 : 0;
                }
                r16 = z;
                if (iArr2[c] == 0) {
                    return r16;
                }
                while (i18 >= i28 && i27 >= i28 && !jm0Var.b(i27 - i28, i18 - i28)) {
                    iArr2[1] = iArr2[1] + 1;
                    i28++;
                }
                if (iArr2[1] == 0) {
                    return r16;
                }
                while (i18 >= i28 && i27 >= i28 && jm0Var.b(i27 - i28, i18 - i28)) {
                    iArr2[r16] = iArr2[r16] + 1;
                    i28++;
                }
                if (iArr2[r16] == 0) {
                    return r16;
                }
                int i29 = jm0Var.b;
                int i30 = 1;
                while (true) {
                    int i31 = i18 + i30;
                    c2 = c4;
                    if (i31 >= i29 || (i5 = i27 + i30) >= i10 || !jm0Var.b(i5, i31)) {
                        break;
                    }
                    iArr2[c] = iArr2[c] + 1;
                    i30++;
                    c4 = c2;
                }
                while (true) {
                    int i32 = i18 + i30;
                    if (i32 >= i29 || (i4 = i27 + i30) >= i10 || jm0Var.b(i4, i32)) {
                        break;
                    }
                    iArr2[c2] = iArr2[c2] + 1;
                    i30++;
                }
                if (iArr2[c2] == 0) {
                    return r16;
                }
                while (true) {
                    int i33 = i18 + i30;
                    if (i33 >= i29 || (i3 = i27 + i30) >= i10 || !jm0Var.b(i3, i33)) {
                        break;
                    }
                    iArr2[4] = iArr2[4] + 1;
                    i30++;
                }
                if (iArr2[4] == 0) {
                    return r16;
                }
                int i34 = r16;
                int i35 = i34;
                while (i34 < 5) {
                    int i36 = iArr2[i34];
                    if (i36 == 0) {
                        return r16;
                    }
                    i35 += i36;
                    i34++;
                }
                if (i35 < 7) {
                    return r16;
                }
                float f5 = i35 / 7.0f;
                float f6 = f5 / 1.333f;
                if (Math.abs(f5 - iArr2[r16]) >= f6 || Math.abs(f5 - iArr2[1]) >= f6 || Math.abs((f5 * 3.0f) - iArr2[c]) >= 3.0f * f6 || Math.abs(f5 - iArr2[c2]) >= f6 || Math.abs(f5 - iArr2[4]) >= f6) {
                    return r16;
                }
                float f7 = i6 / 7.0f;
                for (int i37 = r16; i37 < arrayList.size(); i37++) {
                    jq4 jq4Var = (jq4) arrayList.get(i37);
                    float f8 = jq4Var.c;
                    float f9 = jq4Var.a;
                    float f10 = jq4Var.b;
                    if (Math.abs(f3 - f10) <= f7 && Math.abs(f4 - f9) <= f7) {
                        float abs = Math.abs(f7 - f8);
                        if (abs <= 1.0f || abs <= f8) {
                            int i38 = jq4Var.d;
                            int i39 = i38 + 1;
                            float f11 = i38;
                            float f12 = (f9 * f11) + f4;
                            float f13 = i39;
                            arrayList.set(i37, new jq4(f12 / f13, w50.A(f11, f10, f3, f13), w50.A(f11, jq4Var.c, f7, f13), i39));
                            return true;
                        }
                    }
                }
                arrayList.add(new jq4(f4, f3, f7, 1));
                return true;
            }
        }
        return false;
    }

    public final boolean t() {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        jq4[] jq4VarArr = new jq4[3];
        int size2 = arrayList.size();
        float f2 = 0.0f;
        int i = 0;
        int i2 = 0;
        float f3 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            jq4 jq4Var = (jq4) obj;
            if (jq4Var.d >= 2) {
                if (i < 3) {
                    jq4VarArr[i] = jq4Var;
                }
                i++;
                f3 += jq4Var.c;
            }
        }
        if (i >= 3) {
            float f4 = f3 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                f2 += Math.abs(((jq4) obj2).c - f4);
            }
            if (f2 <= f3 * 0.05f) {
                if (i <= 3) {
                    jq4 jq4Var2 = jq4VarArr[0];
                    jq4 jq4Var3 = jq4VarArr[1];
                    jq4 jq4Var4 = jq4VarArr[2];
                    double[] dArr = {I(jq4Var2, jq4Var3), I(jq4Var3, jq4Var4), I(jq4Var2, jq4Var4)};
                    Arrays.sort(dArr);
                    if (Math.abs(dArr[2] - (dArr[0] * 2.0d)) + Math.abs(dArr[2] - (dArr[1] * 2.0d)) > dArr[2] / 2.0d) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final synchronized void w() {
        if (this.a) {
            return;
        }
        Boolean z = z();
        this.c = z;
        if (z == null) {
            ((rb4) ((bxb) this.b)).a(new zq4((byte) 7));
        }
        this.a = true;
    }

    public final synchronized boolean y() {
        Boolean bool;
        w();
        bool = (Boolean) this.c;
        return bool != null ? bool.booleanValue() : ((FirebaseMessaging) this.d).a.h();
    }

    public final Boolean z() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        xq4 xq4Var = ((FirebaseMessaging) this.d).a;
        xq4Var.a();
        Context context = xq4Var.a;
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

    @Override // zo8
    public final void Q() {
    }

    @Override // zo8
    public final void u() {
    }

    @Override // zo8
    public final void x(Editable editable) {
    }

    public lq4(nf4 nf4Var, lxb lxbVar) {
        this.b = nf4Var;
        this.c = lxbVar;
        this.d = new SparseArray();
    }

    public lq4(jm0 jm0Var, byte b) {
        switch (b) {
            case 3:
                int i = jm0Var.b;
                if (i >= 21 && i <= 177 && (i & 3) == 1 && jm0Var.a == i) {
                    this.b = jm0Var;
                    return;
                }
                throw cx4.a();
            default:
                this.b = jm0Var;
                this.c = new ArrayList();
                this.d = new int[5];
                return;
        }
    }

    public lq4(byte b) {
        switch (b) {
            case 13:
                this.b = new Object();
                this.c = new ArrayDeque();
                this.d = new AtomicReference();
                break;
            default:
                this.b = new ts4((byte) 5);
                break;
        }
    }

    public lq4(sl4 sl4Var, boolean z) {
        this.d = sl4Var;
        this.c = new AtomicReference(null);
        this.a = z;
        this.b = new AtomicMarkableReference(new ma6(z ? TLObject.FLAG_13 : 1024), false);
    }
}
