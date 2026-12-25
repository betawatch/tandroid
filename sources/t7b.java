// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.Closeable;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class t7b implements pqb, rfa, uu3, uxb, fg4, iq9, q0e, ma4, OnCompleteListener, mae, nwd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public t7b(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new yd8();
                this.c = new emd();
                break;
            case 11:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
            case 16:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new ru(0);
                this.c = new jv6();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void q(Object obj, Object obj2) {
        boolean z;
        f4b f4bVar;
        nde ndeVar;
        f4b f4bVar2;
        ng4 ng4Var;
        tz tzVar = (tz) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        zee zeeVar = (zee) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        zeeVar.getClass();
        el6 k = tzVar.k();
        cl6 cl6Var = k.b;
        cl6Var.getClass();
        cef cefVar = zeeVar.B;
        ng4[] ng4VarArr = cefVar == null ? null : cefVar.b;
        if (ng4VarArr != null) {
            int length = ng4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    ng4Var = null;
                    break;
                }
                ng4Var = ng4VarArr[r11];
                if ("location_updates_with_callback".equals(ng4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (ng4Var != null && ng4Var.b() >= 1) {
                z = true;
                f4bVar = zeeVar.G;
                synchronized (f4bVar) {
                    try {
                        try {
                            nde ndeVar2 = (nde) zeeVar.G.get(cl6Var);
                            if (ndeVar2 == null || z) {
                                ndeVar = new nde(tzVar);
                                zeeVar.G.put(cl6Var, ndeVar);
                            } else {
                                ndeVar2.U(k);
                                ndeVar = ndeVar2;
                                ndeVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(cl6Var.a);
                            String str = cl6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                duf dufVar = (duf) zeeVar.k();
                                if (ndeVar2 == null) {
                                    ndeVar2 = null;
                                }
                                kbe kbeVar = new kbe(null, taskCompletionSource);
                                Parcel R = dufVar.R();
                                int i = z7e.a;
                                R.writeInt(1);
                                int r = nlf.r(R, 20293);
                                nlf.q(R, 1, 4);
                                R.writeInt(2);
                                nlf.f(R, 2, ndeVar2);
                                nlf.f(R, 3, ndeVar);
                                nlf.l(R, 6, sb2);
                                nlf.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                z7e.c(R, kbeVar);
                                dufVar.V(R, 88);
                                f4bVar2 = f4bVar;
                            } else {
                                duf dufVar2 = (duf) zeeVar.k();
                                int i2 = locationRequest.a;
                                f4bVar2 = f4bVar;
                                long j = locationRequest.b;
                                long j2 = locationRequest.c;
                                long j3 = locationRequest.d;
                                long j4 = locationRequest.e;
                                int i3 = locationRequest.f;
                                float f = locationRequest.h;
                                boolean z2 = locationRequest.n;
                                long j5 = locationRequest.r;
                                int i4 = locationRequest.s;
                                int i5 = locationRequest.w;
                                String str2 = locationRequest.x;
                                boolean z3 = locationRequest.y;
                                WorkSource workSource = locationRequest.H;
                                kee keeVar = locationRequest.I;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j2 == -1) {
                                    j2 = j;
                                } else if (i2 != 105) {
                                    j2 = Math.min(j2, j);
                                }
                                rfe rfeVar = new rfe(new LocationRequest(i2, j, j2, Math.max(j3, j), Long.MAX_VALUE, j4, i3, f, z2, j5 == -1 ? j : j5, i4, i5, str3, z3, new WorkSource(workSource), keeVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                fce fceVar = new fce(taskCompletionSource, ndeVar);
                                int i6 = nde.c;
                                IInterface queryLocalInterface = ndeVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface oyfVar = queryLocalInterface instanceof e2g ? (e2g) queryLocalInterface : new oyf(ndeVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = fceVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface b9fVar = queryLocalInterface2 instanceof ljf ? (ljf) queryLocalInterface2 : new b9f(fceVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = dufVar2.R();
                                int i7 = z7e.a;
                                R2.writeInt(1);
                                int r2 = nlf.r(R2, 20293);
                                nlf.q(R2, 1, 4);
                                R2.writeInt(1);
                                nlf.k(R2, 2, rfeVar, 0);
                                nlf.f(R2, 5, oyfVar.asBinder());
                                nlf.f(R2, 6, b9fVar.asBinder());
                                nlf.l(R2, 8, sb2);
                                nlf.s(R2, r2);
                                dufVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = f4bVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        f4bVar = zeeVar.G;
        synchronized (f4bVar) {
        }
    }

    public static t7b z(char c) {
        return new t7b(new ap8(new gn1(c, (byte) 0), (byte) 22));
    }

    public final gh9 A(vo9 vo9Var, int i) {
        f3d f3dVar;
        gh9 gh9Var;
        ru ruVar = (ru) this.b;
        int d = ruVar.d(vo9Var);
        if (d >= 0 && (f3dVar = (f3d) ruVar.i(d)) != null) {
            int i2 = f3dVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                f3dVar.a = i3;
                if (i == 4) {
                    gh9Var = f3dVar.b;
                } else if (i == 8) {
                    gh9Var = f3dVar.c;
                } else {
                    to6.k("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ruVar.g(d);
                    f3dVar.a = 0;
                    f3dVar.b = null;
                    f3dVar.c = null;
                    f3d.d.x0(f3dVar);
                }
                return gh9Var;
            }
        }
        return null;
    }

    public final void B(vo9 vo9Var) {
        f3d f3dVar = (f3d) ((ru) this.b).get(vo9Var);
        if (f3dVar == null) {
            return;
        }
        f3dVar.a &= -2;
    }

    public final void C(vo9 vo9Var) {
        ru ruVar = (ru) this.b;
        jv6 jv6Var = (jv6) this.c;
        int m = jv6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (vo9Var == jv6Var.n(m)) {
                Object[] objArr = jv6Var.c;
                Object obj = objArr[m];
                Object obj2 = e2e.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    jv6Var.a = true;
                }
            } else {
                m--;
            }
        }
        f3d f3dVar = (f3d) ruVar.get(vo9Var);
        if (f3dVar != null) {
            ruVar.remove(vo9Var);
            f3dVar.a = 0;
            f3dVar.b = null;
            f3dVar.c = null;
            f3d.d.x0(f3dVar);
        }
    }

    public final void D(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new wxa((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    public final List E(CharSequence charSequence) {
        charSequence.getClass();
        s7b s7bVar = new s7b((ap8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (s7bVar.hasNext()) {
            arrayList.add((String) s7bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final void F(a2d a2dVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new yvc(this, a2dVar, (byte) 15));
        }
    }

    public final int G(Context context, vb5 vb5Var) {
        rjf.h(context);
        rjf.h(vb5Var);
        int i = 0;
        if (!vb5Var.v()) {
            return 0;
        }
        int i2 = vb5Var.i();
        int H = H(i2);
        if (H != -1) {
            return H;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 >= sparseIntArray.size()) {
                    i = -1;
                    break;
                }
                int keyAt = sparseIntArray.keyAt(i3);
                if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                    break;
                }
                i3++;
            }
            if (i == -1) {
                i = ((ac5) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int H(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void I(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new cq(status));
            }
        }
    }

    public final void J(k8f k8fVar) {
        try {
            Q(k8fVar, (qcf) this.b);
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(k8f k8fVar, int i, long j) {
        try {
            fcf fcfVar = (fcf) ((qcf) this.b).g();
            fcfVar.b();
            qcf.p((qcf) fcfVar.b, i);
            qcf qcfVar = (qcf) fcfVar.a();
            this.b = qcfVar;
            if (j != 0) {
                fcf fcfVar2 = (fcf) qcfVar.g();
                fcfVar2.b();
                qcf.r((qcf) fcfVar2.b, j);
                qcfVar = (qcf) fcfVar2.a();
            }
            Q(k8fVar, qcfVar);
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(k8f k8fVar, long j, boolean z) {
        try {
            y7f y7fVar = (y7f) k8fVar.g();
            kef kefVar = (kef) k8fVar.o().g();
            kefVar.b();
            kff.n((kff) kefVar.b, z);
            y7fVar.b();
            k8f.r((k8f) y7fVar.b, (kff) kefVar.a());
            k8f k8fVar2 = (k8f) y7fVar.a();
            qcf qcfVar = (qcf) this.b;
            if (j != 0) {
                fcf fcfVar = (fcf) qcfVar.g();
                fcfVar.b();
                qcf.r((qcf) fcfVar.b, j);
                qcfVar = (qcf) fcfVar.a();
            }
            Q(k8fVar2, qcfVar);
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(k8f k8fVar, int i, long j, boolean z) {
        try {
            fcf fcfVar = (fcf) ((qcf) this.b).g();
            fcfVar.b();
            qcf.p((qcf) fcfVar.b, i);
            this.b = (qcf) fcfVar.a();
            y7f y7fVar = (y7f) k8fVar.g();
            kef kefVar = (kef) k8fVar.o().g();
            kefVar.b();
            kff.n((kff) kefVar.b, z);
            y7fVar.b();
            k8f.r((k8f) y7fVar.b, (kff) kefVar.a());
            k8f k8fVar2 = (k8f) y7fVar.a();
            qcf qcfVar = (qcf) this.b;
            if (j != 0) {
                fcf fcfVar2 = (fcf) qcfVar.g();
                fcfVar2.b();
                qcf.r((qcf) fcfVar2.b, j);
                qcfVar = (qcf) fcfVar2.a();
            }
            Q(k8fVar2, qcfVar);
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void N(abf abfVar) {
        try {
            qff t = zff.t();
            t.c((qcf) this.b);
            t.b();
            zff.p((zff) t.b, abfVar);
            ((l61) this.c).p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void O(ehf ehfVar) {
        try {
            l61 l61Var = (l61) this.c;
            qff t = zff.t();
            t.c((qcf) this.b);
            t.b();
            zff.r((zff) t.b, ehfVar);
            l61Var.p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void P(thf thfVar) {
        if (thfVar == null) {
            return;
        }
        try {
            qff t = zff.t();
            t.c((qcf) this.b);
            t.b();
            zff.s((zff) t.b, thfVar);
            ((l61) this.c).p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void Q(k8f k8fVar, qcf qcfVar) {
        if (k8fVar == null) {
            return;
        }
        try {
            qff t = zff.t();
            t.c(qcfVar);
            t.b();
            zff.n((zff) t.b, k8fVar);
            ((l61) this.c).p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void R(k9f k9fVar, qcf qcfVar) {
        try {
            qff t = zff.t();
            t.c(qcfVar);
            t.b();
            zff.o((zff) t.b, k9fVar);
            ((l61) this.c).p((zff) t.a());
        } catch (Throwable th) {
            f8e.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // rfa
    public final void a(yd8 yd8Var) {
        gqc gqcVar = (gqc) this.c;
        SparseArray sparseArray = gqcVar.h;
        bh1 bh1Var = (bh1) this.b;
        if (yd8Var.A() != 0 || (yd8Var.A() & 128) == 0) {
            return;
        }
        yd8Var.O(6);
        int a = yd8Var.a() / 4;
        for (int i = 0; i < a; i++) {
            yd8Var.k(0, 4, bh1Var.b);
            bh1Var.l(0);
            int f = bh1Var.f(16);
            bh1Var.n(3);
            if (f == 0) {
                bh1Var.n(13);
            } else {
                int f2 = bh1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new sfa(new rlc(gqcVar, f2)));
                    gqcVar.n++;
                }
            }
        }
        if (gqcVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // iq9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 13:
                kud kudVar = new kud((fj4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                bud budVar = (bud) ((avd) obj).k();
                gq gqVar = (gq) this.c;
                Parcel c = budVar.c();
                ptd.c(c, kudVar);
                ptd.b(c, gqVar);
                budVar.d(c, 1);
                return;
            case 17:
                q(obj, obj2);
                return;
            default:
                i6e i6eVar = (i6e) this.b;
                String str = (String) this.c;
                o8g o8gVar = (o8g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                rjf.j("Not connected to device", i6eVar.G == 2);
                jyd jydVar = (jyd) o8gVar.k();
                Parcel R = jydVar.R();
                R.writeString(str);
                jydVar.W(R, 5);
                synchronized (i6eVar.t) {
                    if (i6eVar.q != null) {
                        taskCompletionSource.setException(aee.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        i6eVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // ma4
    public final /* bridge */ /* synthetic */ ma4 c(Class cls, k68 k68Var) {
        ((HashMap) this.b).put(cls, k68Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override // pqb
    public final boolean d() {
        return false;
    }

    @Override // uu3
    public final void e(String str, String str2) {
        u9d u9dVar = (u9d) this.c;
        vu3 vu3Var = (vu3) this.b;
        if (vu3Var != null && vu3Var == u9dVar.K) {
            if (!str.isEmpty()) {
                u9dVar.y(vu3Var, str);
            }
            rk4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            u9dVar.h(false);
            return;
        }
        if (!u9dVar.Q) {
            if (vu3Var == u9dVar.f) {
                u9dVar.e(str, str2);
                return;
            }
            return;
        }
        if (vu3Var == u9dVar.b0) {
            u9dVar.b0 = null;
            if (!str.isEmpty()) {
                u9dVar.y(vu3Var, str);
            }
            u9dVar.c();
            rk4.b("VoiceLive: field: final words in (" + u9dVar.S.size() + " words)");
            u9dVar.r();
            return;
        }
        if (vu3Var != u9dVar.f) {
            return;
        }
        rk4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            u9dVar.y(vu3Var, str);
        }
        u9dVar.f = null;
        if (gqf.a == u9dVar) {
            gqf.a = null;
        }
        u9dVar.d = null;
        u9dVar.e = null;
        u9dVar.c();
        u9dVar.r();
    }

    @Override // uu3
    public final void f(String[] strArr, float[] fArr, int i) {
        vu3 vu3Var = (vu3) this.b;
        u9d u9dVar = (u9d) this.c;
        if (vu3Var == u9dVar.f) {
            String[] d = st3.d(strArr, fArr, i);
            u9dVar.P = d;
            x9d x9dVar = u9dVar.h;
            if (x9dVar != null) {
                x9dVar.setDetected(d);
            }
            j9d j9dVar = u9dVar.R;
            if (j9dVar != null) {
                j9dVar.setDetected(u9dVar.P);
            }
        }
    }

    @Override // uu3
    public final void g(float f) {
        vu3 vu3Var = (vu3) this.b;
        u9d u9dVar = (u9d) this.c;
        if (vu3Var == u9dVar.f) {
            u9dVar.g(f);
        }
    }

    @Override // nwd
    public final void h(Bitmap bitmap) {
        f5b f5bVar = (f5b) this.b;
        f5bVar.c = bitmap;
        hwf hwfVar = (hwf) this.c;
        hwfVar.l = f5bVar;
        hwfVar.b();
    }

    @Override // uu3
    public final void i(String str) {
        ((u9d) this.c).q((vu3) this.b, str, -1);
    }

    @Override // uxb
    public final /* synthetic */ kxb j(int i, int i2, byte[] bArr) {
        return bxb.d(this, bArr, i2);
    }

    @Override // uu3
    public final void k(int i, String str) {
        ((u9d) this.c).q((vu3) this.b, str, i);
    }

    @Override // q0e
    public final void l(String str, long j, long j2, long j3) {
        q0e q0eVar = (q0e) this.b;
        if (q0eVar != null) {
            q0eVar.l(str, j, j2, j3);
        }
    }

    @Override // q0e
    public final void m(String str, long j, int i, dod dodVar, long j2, long j3) {
        ((j0e) this.c).g = null;
        q0e q0eVar = (q0e) this.b;
        if (q0eVar != null) {
            q0eVar.m(str, j, i, dodVar, j2, j3);
        }
    }

    @Override // pqb
    public final String n() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override // uu3
    public final void o(String str) {
        vu3 vu3Var = (vu3) this.b;
        u9d u9dVar = (u9d) this.c;
        if (vu3Var == u9dVar.f) {
            u9dVar.o(str);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        og1 og1Var;
        y3e y3eVar = (y3e) this.b;
        og1 og1Var2 = (og1) this.c;
        g97 g97Var = y3eVar.b;
        pr6 pr6Var = y3e.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            pr6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(pr6Var.a, pr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(og1Var2.y)));
                boolean z3 = !z && og1Var2.y;
                if (g97Var != null || (og1Var = y3eVar.c) == null) {
                }
                boolean z4 = og1Var.w;
                boolean z5 = og1Var.s;
                h97 h97Var = new h97();
                if (Build.VERSION.SDK_INT >= 30) {
                    h97Var.b = z3;
                    h97Var.d = z4;
                    h97Var.c = z5;
                }
                g97.i(new i97(h97Var));
                Log.i(pr6Var.a, pr6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(y3eVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    g5e g5eVar = y3eVar.e;
                    rjf.h(g5eVar);
                    f3e f3eVar = new f3e(g5eVar);
                    g97.b();
                    g97.c().f = f3eVar;
                    nwf.a(osf.f0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(pr6Var.a, pr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(og1Var2.y)));
        if (z) {
        }
        if (g97Var != null) {
        }
    }

    @Override // pqb
    public final Closeable p(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void r(vo9 vo9Var, gh9 gh9Var) {
        ru ruVar = (ru) this.b;
        f3d f3dVar = (f3d) ruVar.get(vo9Var);
        if (f3dVar == null) {
            f3dVar = f3d.a();
            ruVar.put(vo9Var, f3dVar);
        }
        f3dVar.c = gh9Var;
        f3dVar.a |= 8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(emd.b(r11, r6)) == false) goto L58;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [int] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r4v32, types: [java.util.regex.Matcher] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3 */
    @Override // uxb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(byte[] bArr, int i, int i2, txb txbVar, ly2 ly2Var) {
        gmd gmdVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        t7b t7bVar = this;
        yd8 yd8Var = (yd8) t7bVar.b;
        yd8Var.L(i + i2, bArr);
        yd8Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            nmd.d(yd8Var);
            while (!TextUtils.isEmpty(yd8Var.n(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                boolean z = false;
                int i4 = -1;
                int i5 = 0;
                char c2 = 65535;
                while (true) {
                    ?? r9 = 1;
                    if (c2 == 65535) {
                        i5 = yd8Var.b;
                        String n = yd8Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        yd8Var.N(i5);
                        if (c2 == 0) {
                            off.b(new xg8(arrayList2), txbVar, ly2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(yd8Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    to6.k("A style block was found after the first cue.");
                                    return;
                                }
                                yd8Var.n(StandardCharsets.UTF_8);
                                emd emdVar = (emd) t7bVar.c;
                                yd8 yd8Var2 = emdVar.a;
                                StringBuilder sb2 = emdVar.b;
                                sb2.setLength(0);
                                int i6 = yd8Var.b;
                                while (!TextUtils.isEmpty(yd8Var.n(StandardCharsets.UTF_8))) {
                                }
                                yd8Var2.L(yd8Var.b, yd8Var.a);
                                yd8Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    emd.c(yd8Var2);
                                    if (yd8Var2.a() >= 5 && "::cue".equals(yd8Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = yd8Var2.b;
                                        String b = emd.b(yd8Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                yd8Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = yd8Var2.b;
                                                int i9 = yd8Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) yd8Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = yd8Var2.y((i8 - 1) - yd8Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(emd.b(yd8Var2, sb2))) {
                                                fmd fmdVar = new fmd();
                                                fmdVar.a = "";
                                                fmdVar.b = "";
                                                fmdVar.c = Collections.EMPTY_SET;
                                                fmdVar.d = "";
                                                fmdVar.e = str2;
                                                fmdVar.g = z;
                                                fmdVar.i = z;
                                                fmdVar.j = i4;
                                                fmdVar.k = i4;
                                                fmdVar.l = i4;
                                                fmdVar.m = i4;
                                                fmdVar.n = i4;
                                                fmdVar.p = i4;
                                                fmdVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = emd.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            fmdVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = swc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        fmdVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        fmdVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        fmdVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        tjf.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        fmdVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = yd8Var2.b;
                                                    str5 = emd.b(yd8Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        yd8Var2.N(i11);
                                                        emd.c(yd8Var2);
                                                        String a = emd.a(yd8Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(emd.b(yd8Var2, sb2))) {
                                                            emd.c(yd8Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = yd8Var2.b;
                                                                    String b2 = emd.b(yd8Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        yd8Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = yd8Var2.b;
                                                                String b3 = emd.b(yd8Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        yd8Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    fmdVar.f = sq2.a(sb, true);
                                                                    fmdVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        fmdVar.h = sq2.a(sb, true);
                                                                        fmdVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                fmdVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                fmdVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            fmdVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                fmdVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            fmdVar.e = ife.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    fmdVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = emd.d.matcher(ife.c(sb));
                                                                                if (matcher2.matches()) {
                                                                                    String group2 = matcher2.group(2);
                                                                                    group2.getClass();
                                                                                    switch (group2.hashCode()) {
                                                                                        case 37:
                                                                                            if (group2.equals("%")) {
                                                                                                c = 0;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3240:
                                                                                            if (group2.equals("em")) {
                                                                                                c = 1;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        case 3592:
                                                                                            if (group2.equals("px")) {
                                                                                                c = 2;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                    }
                                                                                    c = 65535;
                                                                                    switch (c) {
                                                                                        case 0:
                                                                                            r0 = 1;
                                                                                            fmdVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            fmdVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            fmdVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            qac.e();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    fmdVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    b2e.g("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            fmdVar.l = 1;
                                                                        }
                                                                        z4 = r0;
                                                                        z3 = z5;
                                                                        z = false;
                                                                    }
                                                                }
                                                                r0 = i3;
                                                                z4 = r0;
                                                                z3 = z5;
                                                                z = false;
                                                            }
                                                            r0 = 1;
                                                            z4 = r0;
                                                            z3 = z5;
                                                            z = false;
                                                        }
                                                    }
                                                    r0 = z4;
                                                    z4 = r0;
                                                    z3 = z5;
                                                    z = false;
                                                }
                                                boolean z7 = z4;
                                                if ("}".equals(str5)) {
                                                    arrayList3.add(fmdVar);
                                                }
                                                r9 = z7;
                                                z = false;
                                                i4 = -1;
                                                str2 = null;
                                            }
                                        }
                                    }
                                    str = str2;
                                    if (str == null) {
                                    }
                                }
                            } else if (c2 == 3) {
                                Pattern pattern = lmd.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = yd8Var.n(charset);
                                if (n2 == null) {
                                    gmdVar = null;
                                } else {
                                    Pattern pattern2 = lmd.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        gmdVar = lmd.d(null, matcher3, yd8Var, arrayList);
                                    } else {
                                        gmdVar = null;
                                        String n3 = yd8Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                gmdVar = lmd.d(n2.trim(), matcher4, yd8Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (gmdVar != null) {
                                    arrayList2.add(gmdVar);
                                }
                            }
                            t7bVar = this;
                        }
                    }
                }
            }
        } catch (be8 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // uxb
    public final int t() {
        return 1;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        w6a w6aVar = (w6a) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : w6aVar.d(bundle).onSuccessTask(hv3.d, tad.a);
    }

    public final void u(we3 we3Var) {
        synchronized (we3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new k1d(this, we3Var, (byte) 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // fg4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u0(float f, int i) {
        boolean z;
        qpd qpdVar = (qpd) this.c;
        boolean z2 = true;
        if ((qpdVar.c() == 0.0f && qpdVar.s == 2) || qpdVar.s == 3) {
            qpdVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = qpdVar.x;
            int i3 = qpdVar.w;
            if (i2 != i3) {
                qpdVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                qpdVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        qpdVar.a();
    }

    public final String v(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((izb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? kzb.k(str, (Attributes) this.c) : str2;
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        qpd qpdVar = (qpd) this.c;
        qpdVar.c.a(f);
        qpdVar.d.a(f);
        qpdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer x(String str) {
        String v = v(str);
        if (v == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(v.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = kzb.a;
            String lowerCase = v.toLowerCase();
            lowerCase.getClass();
            switch (lowerCase.hashCode()) {
                case -734239628:
                    if (lowerCase.equals("yellow")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 112785:
                    break;
                case 3027034:
                    if (lowerCase.equals("blue")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 3068707:
                    if (lowerCase.equals("cyan")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3181155:
                    if (lowerCase.equals("gray")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 93818879:
                    if (lowerCase.equals("black")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 98619139:
                    if (lowerCase.equals("green")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 113101865:
                    if (lowerCase.equals("white")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 828922025:
                    if (lowerCase.equals("magenta")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return -256;
                case 1:
                    return -65536;
                case 2:
                    return -16776961;
                case 3:
                    return -16711681;
                case 4:
                    return -7829368;
                case 5:
                    return -16777216;
                case 6:
                    return -16711936;
                case 7:
                    return -1;
                case '\b':
                    return -65281;
                default:
                    return null;
            }
        }
    }

    public final boolean y() {
        ycd ycdVar = (ycd) this.c;
        return ycdVar.U0 > 0.0f || ycdVar.C0();
    }

    @Override // uxb
    public final void reset() {
    }

    @Override // rfa
    public final void b(kcc kccVar, tf4 tf4Var, iqc iqcVar) {
    }

    public /* synthetic */ t7b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ t7b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public t7b(Context context) {
        this.a = (byte) 28;
        this.c = new AtomicLong(-1L);
        this.b = new fj4(context, fj4.o, new l3c("mlkit:vision"), xb5.c);
    }

    public t7b(Context context, qcf qcfVar) {
        this.a = (byte) 20;
        l61 l61Var = new l61((byte) 14);
        try {
            fpc.b(context);
            l61Var.c = fpc.a().c(r81.e).a("PLAY_BILLING_LIBRARY", new pa4("proto"), new i6d());
        } catch (Throwable unused) {
            l61Var.b = true;
        }
        this.c = l61Var;
        this.b = qcfVar;
    }

    public t7b(IBinder iBinder) {
        this.a = (byte) 27;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new qee(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public t7b(x3e x3eVar) {
        this.a = (byte) 25;
        this.c = new ujf();
        this.b = x3eVar;
        ntf.N1();
    }

    public t7b(ac5 ac5Var) {
        this.a = (byte) 12;
        this.b = new SparseIntArray();
        rjf.h(ac5Var);
        this.c = ac5Var;
    }

    public /* synthetic */ t7b(byte b, boolean z) {
        this.a = b;
    }

    public t7b(ap8 ap8Var) {
        this.a = (byte) 0;
        dn1 dn1Var = dn1.f;
        this.c = ap8Var;
        this.b = dn1Var;
    }

    public t7b(Handler handler, m1d m1dVar) {
        this.a = (byte) 5;
        if (m1dVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = m1dVar;
    }

    public t7b(u9d u9dVar) {
        this.a = (byte) 7;
        this.c = u9dVar;
    }

    public t7b(gqc gqcVar) {
        this.a = (byte) 4;
        this.c = gqcVar;
        this.b = new bh1(4, new byte[4]);
    }

    public t7b(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 3;
        this.c = attributes;
        String k = kzb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new izb(k));
            return;
        }
        String k2 = kzb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                izb izbVar = (izb) hashMap.get(str.trim());
                if (izbVar != null) {
                    ((ArrayList) this.b).add(izbVar);
                }
            }
        }
    }
}
