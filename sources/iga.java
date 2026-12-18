// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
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
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.xml.sax.Attributes;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class iga implements tc9, SuccessContinuation, npb, afa, pt3, ywb, df4, qp9, lzd, h94, OnCompleteListener, f9e, ivd {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public iga(byte b) {
        this.a = b;
        switch (b) {
            case 12:
                this.b = new jd8();
                this.c = new xkd();
                break;
            case 14:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                break;
            case 19:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new rt(0);
                this.c = new cu6();
                break;
        }
    }

    public static iga A(char c) {
        return new iga(new pf9((Object) new km1(c, (byte) 0), (byte) 13));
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
    private final void p(Object obj, Object obj2) {
        boolean z;
        j3b j3bVar;
        fce fceVar;
        j3b j3bVar2;
        lf4 lf4Var;
        ty tyVar = (ty) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        rde rdeVar = (rde) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        rdeVar.getClass();
        xj6 k = tyVar.k();
        vj6 vj6Var = k.b;
        vj6Var.getClass();
        ycf ycfVar = rdeVar.B;
        lf4[] lf4VarArr = ycfVar == null ? null : ycfVar.b;
        if (lf4VarArr != null) {
            int length = lf4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    lf4Var = null;
                    break;
                }
                lf4Var = lf4VarArr[r11];
                if ("location_updates_with_callback".equals(lf4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (lf4Var != null && lf4Var.b() >= 1) {
                z = true;
                j3bVar = rdeVar.G;
                synchronized (j3bVar) {
                    try {
                        try {
                            fce fceVar2 = (fce) rdeVar.G.get(vj6Var);
                            if (fceVar2 == null || z) {
                                fceVar = new fce(tyVar);
                                rdeVar.G.put(vj6Var, fceVar);
                            } else {
                                fceVar2.U(k);
                                fceVar = fceVar2;
                                fceVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(vj6Var.a);
                            String str = vj6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                zsf zsfVar = (zsf) rdeVar.k();
                                if (fceVar2 == null) {
                                    fceVar2 = null;
                                }
                                dae daeVar = new dae(null, taskCompletionSource);
                                Parcel R = zsfVar.R();
                                int i = t6e.a;
                                R.writeInt(1);
                                int r = hkf.r(R, 20293);
                                hkf.q(R, 1, 4);
                                R.writeInt(2);
                                hkf.f(R, 2, fceVar2);
                                hkf.f(R, 3, fceVar);
                                hkf.l(R, 6, sb2);
                                hkf.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                t6e.c(R, daeVar);
                                zsfVar.V(R, 88);
                                j3bVar2 = j3bVar;
                            } else {
                                zsf zsfVar2 = (zsf) rdeVar.k();
                                int i2 = locationRequest.a;
                                j3bVar2 = j3bVar;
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
                                cde cdeVar = locationRequest.I;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j2 == -1) {
                                    j2 = j;
                                } else if (i2 != 105) {
                                    j2 = Math.min(j2, j);
                                }
                                kee keeVar = new kee(new LocationRequest(i2, j, j2, Math.max(j3, j), Long.MAX_VALUE, j4, i3, f, z2, j5 == -1 ? j : j5, i4, i5, str3, z3, new WorkSource(workSource), cdeVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                yae yaeVar = new yae(taskCompletionSource, fceVar);
                                int i6 = fce.c;
                                IInterface queryLocalInterface = fceVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface kxfVar = queryLocalInterface instanceof b1g ? (b1g) queryLocalInterface : new kxf(fceVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = yaeVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface x7fVar = queryLocalInterface2 instanceof hif ? (hif) queryLocalInterface2 : new x7f(yaeVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = zsfVar2.R();
                                int i7 = t6e.a;
                                R2.writeInt(1);
                                int r2 = hkf.r(R2, 20293);
                                hkf.q(R2, 1, 4);
                                R2.writeInt(1);
                                hkf.k(R2, 2, keeVar, 0);
                                hkf.f(R2, 5, kxfVar.asBinder());
                                hkf.f(R2, 6, x7fVar.asBinder());
                                hkf.l(R2, 8, sb2);
                                hkf.s(R2, r2);
                                zsfVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = j3bVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        j3bVar = rdeVar.G;
        synchronized (j3bVar) {
        }
    }

    public final mg9 B(co9 co9Var, int i) {
        g2d g2dVar;
        mg9 mg9Var;
        rt rtVar = (rt) this.b;
        int d = rtVar.d(co9Var);
        if (d >= 0 && (g2dVar = (g2d) rtVar.i(d)) != null) {
            int i2 = g2dVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                g2dVar.a = i3;
                if (i == 4) {
                    mg9Var = g2dVar.b;
                } else if (i == 8) {
                    mg9Var = g2dVar.c;
                } else {
                    nn6.k("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    rtVar.g(d);
                    g2dVar.a = 0;
                    g2dVar.b = null;
                    g2dVar.c = null;
                    g2d.d.w0(g2dVar);
                }
                return mg9Var;
            }
        }
        return null;
    }

    public final void C(int i) {
        q11[] q11VarArr = (q11[]) this.b;
        q11 q11Var = q11VarArr[i];
        Integer num = (Integer) q11Var.e;
        if (num != null) {
            int i2 = i << 1;
            u(q11VarArr[i2], num.intValue());
            u(q11VarArr[i2 + 1], ((Integer) q11Var.e).intValue());
            q11Var.e = null;
        }
    }

    public final long D(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return E(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MIN_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final long E(int i, int i2, int i3) {
        q11 q11Var = ((q11[]) this.b)[i];
        if (((Integer) q11Var.e) != null) {
            int i4 = q11Var.c;
            int i5 = q11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = q11Var.c;
        int i7 = q11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q11Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        C(i);
        int i8 = i << 1;
        return Math.max(E(i8, i2, i3), E(i8 + 1, i2, i3));
    }

    public final long F(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return G(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MAX_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final long G(int i, int i2, int i3) {
        q11 q11Var = ((q11[]) this.b)[i];
        if (((Integer) q11Var.e) != null) {
            int i4 = q11Var.c;
            int i5 = q11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = q11Var.c;
        int i7 = q11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q11Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        C(i);
        int i8 = i << 1;
        return Math.min(G(i8, i2, i3), G(i8 + 1, i2, i3));
    }

    public final void H(co9 co9Var) {
        g2d g2dVar = (g2d) ((rt) this.b).get(co9Var);
        if (g2dVar == null) {
            return;
        }
        g2dVar.a &= -2;
    }

    public final void I(co9 co9Var) {
        rt rtVar = (rt) this.b;
        cu6 cu6Var = (cu6) this.c;
        int m = cu6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (co9Var == cu6Var.n(m)) {
                Object[] objArr = cu6Var.c;
                Object obj = objArr[m];
                Object obj2 = w0e.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    cu6Var.a = true;
                }
            } else {
                m--;
            }
        }
        g2d g2dVar = (g2d) rtVar.get(co9Var);
        if (g2dVar != null) {
            rtVar.remove(co9Var);
            g2dVar.a = 0;
            g2dVar.b = null;
            g2dVar.c = null;
            g2d.d.w0(g2dVar);
        }
    }

    public final void J(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new exa((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    public final List K(CharSequence charSequence) {
        charSequence.getClass();
        v6b v6bVar = new v6b((pf9) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (v6bVar.hasNext()) {
            arrayList.add((String) v6bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        kod kodVar = (kod) this.c;
        kodVar.c.a(f);
        kodVar.d.a(f);
        kodVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void M(b1d b1dVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new gyc(this, b1dVar, (byte) 7));
        }
    }

    public final int N(Context context, oa5 oa5Var) {
        mif.h(context);
        mif.h(oa5Var);
        int i = 0;
        if (!oa5Var.v()) {
            return 0;
        }
        int i2 = oa5Var.i();
        int O = O(i2);
        if (O != -1) {
            return O;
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
                i = ((va5) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int O(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void P(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new cp(status));
            }
        }
    }

    public final void Q(g7f g7fVar) {
        try {
            X(g7fVar, (mbf) this.b);
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void R(g7f g7fVar, int i, long j) {
        try {
            bbf bbfVar = (bbf) ((mbf) this.b).g();
            bbfVar.b();
            mbf.p((mbf) bbfVar.b, i);
            mbf mbfVar = (mbf) bbfVar.a();
            this.b = mbfVar;
            if (j != 0) {
                bbf bbfVar2 = (bbf) mbfVar.g();
                bbfVar2.b();
                mbf.r((mbf) bbfVar2.b, j);
                mbfVar = (mbf) bbfVar2.a();
            }
            X(g7fVar, mbfVar);
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void S(g7f g7fVar, long j, boolean z) {
        try {
            u6f u6fVar = (u6f) g7fVar.g();
            gdf gdfVar = (gdf) g7fVar.o().g();
            gdfVar.b();
            gef.n((gef) gdfVar.b, z);
            u6fVar.b();
            g7f.r((g7f) u6fVar.b, (gef) gdfVar.a());
            g7f g7fVar2 = (g7f) u6fVar.a();
            mbf mbfVar = (mbf) this.b;
            if (j != 0) {
                bbf bbfVar = (bbf) mbfVar.g();
                bbfVar.b();
                mbf.r((mbf) bbfVar.b, j);
                mbfVar = (mbf) bbfVar.a();
            }
            X(g7fVar2, mbfVar);
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void T(g7f g7fVar, int i, long j, boolean z) {
        try {
            bbf bbfVar = (bbf) ((mbf) this.b).g();
            bbfVar.b();
            mbf.p((mbf) bbfVar.b, i);
            this.b = (mbf) bbfVar.a();
            u6f u6fVar = (u6f) g7fVar.g();
            gdf gdfVar = (gdf) g7fVar.o().g();
            gdfVar.b();
            gef.n((gef) gdfVar.b, z);
            u6fVar.b();
            g7f.r((g7f) u6fVar.b, (gef) gdfVar.a());
            g7f g7fVar2 = (g7f) u6fVar.a();
            mbf mbfVar = (mbf) this.b;
            if (j != 0) {
                bbf bbfVar2 = (bbf) mbfVar.g();
                bbfVar2.b();
                mbf.r((mbf) bbfVar2.b, j);
                mbfVar = (mbf) bbfVar2.a();
            }
            X(g7fVar2, mbfVar);
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void U(w9f w9fVar) {
        try {
            mef t = vef.t();
            t.c((mbf) this.b);
            t.b();
            vef.p((vef) t.b, w9fVar);
            ((n51) this.c).p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void V(agf agfVar) {
        try {
            n51 n51Var = (n51) this.c;
            mef t = vef.t();
            t.c((mbf) this.b);
            t.b();
            vef.r((vef) t.b, agfVar);
            n51Var.p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void W(pgf pgfVar) {
        if (pgfVar == null) {
            return;
        }
        try {
            mef t = vef.t();
            t.c((mbf) this.b);
            t.b();
            vef.s((vef) t.b, pgfVar);
            ((n51) this.c).p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void X(g7f g7fVar, mbf mbfVar) {
        if (g7fVar == null) {
            return;
        }
        try {
            mef t = vef.t();
            t.c(mbfVar);
            t.b();
            vef.n((vef) t.b, g7fVar);
            ((n51) this.c).p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void Y(g8f g8fVar, mbf mbfVar) {
        try {
            mef t = vef.t();
            t.c(mbfVar);
            t.b();
            vef.o((vef) t.b, g8fVar);
            ((n51) this.c).p((vef) t.a());
        } catch (Throwable th) {
            z6e.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // h94
    public final /* bridge */ /* synthetic */ h94 a(Class cls, j58 j58Var) {
        ((HashMap) this.b).put(cls, j58Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qp9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 16:
                gtd gtdVar = new gtd((di4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                xsd xsdVar = (xsd) ((wtd) obj).k();
                gp gpVar = (gp) this.c;
                Parcel c = xsdVar.c();
                lsd.c(c, gtdVar);
                lsd.b(c, gpVar);
                xsdVar.d(c, 1);
                return;
            case 20:
                p(obj, obj2);
                return;
            default:
                c5e c5eVar = (c5e) this.b;
                String str = (String) this.c;
                l7g l7gVar = (l7g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                mif.j("Not connected to device", c5eVar.G == 2);
                exd exdVar = (exd) l7gVar.k();
                Parcel R = exdVar.R();
                R.writeString(str);
                exdVar.W(R, 5);
                synchronized (c5eVar.t) {
                    if (c5eVar.q != null) {
                        taskCompletionSource.setException(nce.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        c5eVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // afa
    public final void b(jd8 jd8Var) {
        kpc kpcVar = (kpc) this.c;
        SparseArray sparseArray = kpcVar.h;
        eg1 eg1Var = (eg1) this.b;
        if (jd8Var.A() != 0 || (jd8Var.A() & 128) == 0) {
            return;
        }
        jd8Var.O(6);
        int a = jd8Var.a() / 4;
        for (int i = 0; i < a; i++) {
            jd8Var.k(0, 4, eg1Var.b);
            eg1Var.l(0);
            int f = eg1Var.f(16);
            eg1Var.n(3);
            if (f == 0) {
                eg1Var.n(13);
            } else {
                int f2 = eg1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new bfa(new sw6(kpcVar, f2)));
                    kpcVar.n++;
                }
            }
        }
        if (kpcVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // npb
    public final boolean d() {
        return false;
    }

    @Override // pt3
    public final void e(String str, String str2) {
        s8d s8dVar = (s8d) this.c;
        qt3 qt3Var = (qt3) this.b;
        if (qt3Var != null && qt3Var == s8dVar.K) {
            if (!str.isEmpty()) {
                s8dVar.y(qt3Var, str);
            }
            pj4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            s8dVar.h(false);
            return;
        }
        if (!s8dVar.Q) {
            if (qt3Var == s8dVar.f) {
                s8dVar.e(str, str2);
                return;
            }
            return;
        }
        if (qt3Var == s8dVar.b0) {
            s8dVar.b0 = null;
            if (!str.isEmpty()) {
                s8dVar.y(qt3Var, str);
            }
            s8dVar.c();
            pj4.b("VoiceLive: field: final words in (" + s8dVar.S.size() + " words)");
            s8dVar.r();
            return;
        }
        if (qt3Var != s8dVar.f) {
            return;
        }
        pj4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            s8dVar.y(qt3Var, str);
        }
        s8dVar.f = null;
        if (bpf.a == s8dVar) {
            bpf.a = null;
        }
        s8dVar.d = null;
        s8dVar.e = null;
        s8dVar.c();
        s8dVar.r();
    }

    @Override // pt3
    public final void f(String[] strArr, float[] fArr, int i) {
        qt3 qt3Var = (qt3) this.b;
        s8d s8dVar = (s8d) this.c;
        if (qt3Var == s8dVar.f) {
            String[] d = ns3.d(strArr, fArr, i);
            s8dVar.P = d;
            v8d v8dVar = s8dVar.h;
            if (v8dVar != null) {
                v8dVar.setDetected(d);
            }
            j8d j8dVar = s8dVar.R;
            if (j8dVar != null) {
                j8dVar.setDetected(s8dVar.P);
            }
        }
    }

    @Override // pt3
    public final void g(float f) {
        qt3 qt3Var = (qt3) this.b;
        s8d s8dVar = (s8d) this.c;
        if (qt3Var == s8dVar.f) {
            s8dVar.g(f);
        }
    }

    @Override // uc9
    public final Object get() {
        return new era((lac) ((tc9) this.b).get(), (ewc) ((tc9) this.c).get());
    }

    @Override // ivd
    public final void h(Bitmap bitmap) {
        hsa hsaVar = (hsa) this.b;
        hsaVar.c = bitmap;
        dvf dvfVar = (dvf) this.c;
        dvfVar.l = hsaVar;
        dvfVar.b();
    }

    @Override // pt3
    public final void i(String str) {
        ((s8d) this.c).q((qt3) this.b, str, -1);
    }

    @Override // lzd
    public final void j(String str, long j, long j2, long j3) {
        lzd lzdVar = (lzd) this.b;
        if (lzdVar != null) {
            lzdVar.j(str, j, j2, j3);
        }
    }

    @Override // ywb
    public final /* synthetic */ owb k(int i, int i2, byte[] bArr) {
        return le9.a(this, bArr, i2);
    }

    @Override // npb
    public final String l() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override // pt3
    public final void m(int i, String str) {
        ((s8d) this.c).q((qt3) this.b, str, i);
    }

    @Override // pt3
    public final void n(String str) {
        qt3 qt3Var = (qt3) this.b;
        s8d s8dVar = (s8d) this.c;
        if (qt3Var == s8dVar.f) {
            s8dVar.n(str);
        }
    }

    @Override // npb
    public final Closeable o(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        qf1 qf1Var;
        s2e s2eVar = (s2e) this.b;
        qf1 qf1Var2 = (qf1) this.c;
        j87 j87Var = s2eVar.b;
        jq6 jq6Var = s2e.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            jq6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(jq6Var.a, jq6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(qf1Var2.y)));
                boolean z3 = !z && qf1Var2.y;
                if (j87Var != null || (qf1Var = s2eVar.c) == null) {
                }
                boolean z4 = qf1Var.w;
                boolean z5 = qf1Var.s;
                k87 k87Var = new k87();
                if (Build.VERSION.SDK_INT >= 30) {
                    k87Var.b = z3;
                    k87Var.d = z4;
                    k87Var.c = z5;
                }
                j87.i(new l87(k87Var));
                Log.i(jq6Var.a, jq6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(s2eVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    a4e a4eVar = s2eVar.e;
                    mif.h(a4eVar);
                    a2e a2eVar = new a2e(a4eVar);
                    j87.b();
                    j87.c().f = a2eVar;
                    jvf.a(krf.f0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(jq6Var.a, jq6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(qf1Var2.y)));
        if (z) {
        }
        if (j87Var != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(xkd.b(r11, r6)) == false) goto L58;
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
    @Override // ywb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(byte[] bArr, int i, int i2, xwb xwbVar, kx2 kx2Var) {
        zkd zkdVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        iga igaVar = this;
        jd8 jd8Var = (jd8) igaVar.b;
        jd8Var.L(i + i2, bArr);
        jd8Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            gld.d(jd8Var);
            while (!TextUtils.isEmpty(jd8Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = jd8Var.b;
                        String n = jd8Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        jd8Var.N(i5);
                        if (c2 == 0) {
                            jef.b(new e29(arrayList2), xwbVar, kx2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(jd8Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    nn6.k("A style block was found after the first cue.");
                                    return;
                                }
                                jd8Var.n(StandardCharsets.UTF_8);
                                xkd xkdVar = (xkd) igaVar.c;
                                jd8 jd8Var2 = xkdVar.a;
                                StringBuilder sb2 = xkdVar.b;
                                sb2.setLength(0);
                                int i6 = jd8Var.b;
                                while (!TextUtils.isEmpty(jd8Var.n(StandardCharsets.UTF_8))) {
                                }
                                jd8Var2.L(jd8Var.b, jd8Var.a);
                                jd8Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    xkd.c(jd8Var2);
                                    if (jd8Var2.a() >= 5 && "::cue".equals(jd8Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = jd8Var2.b;
                                        String b = xkd.b(jd8Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                jd8Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = jd8Var2.b;
                                                int i9 = jd8Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) jd8Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = jd8Var2.y((i8 - 1) - jd8Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(xkd.b(jd8Var2, sb2))) {
                                                ykd ykdVar = new ykd();
                                                ykdVar.a = "";
                                                ykdVar.b = "";
                                                ykdVar.c = Collections.EMPTY_SET;
                                                ykdVar.d = "";
                                                ykdVar.e = str2;
                                                ykdVar.g = z;
                                                ykdVar.i = z;
                                                ykdVar.j = i4;
                                                ykdVar.k = i4;
                                                ykdVar.l = i4;
                                                ykdVar.m = i4;
                                                ykdVar.n = i4;
                                                ykdVar.p = i4;
                                                ykdVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = xkd.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            ykdVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = ovc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        ykdVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        ykdVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        ykdVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        nif.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        ykdVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = jd8Var2.b;
                                                    str5 = xkd.b(jd8Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        jd8Var2.N(i11);
                                                        xkd.c(jd8Var2);
                                                        String a = xkd.a(jd8Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(xkd.b(jd8Var2, sb2))) {
                                                            xkd.c(jd8Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = jd8Var2.b;
                                                                    String b2 = xkd.b(jd8Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        jd8Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = jd8Var2.b;
                                                                String b3 = xkd.b(jd8Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        jd8Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    ykdVar.f = sp2.a(sb, true);
                                                                    ykdVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        ykdVar.h = sp2.a(sb, true);
                                                                        ykdVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                ykdVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                ykdVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            ykdVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                ykdVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            ykdVar.e = vde.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    ykdVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = xkd.d.matcher(vde.c(sb));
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
                                                                                            ykdVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            ykdVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            ykdVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            wzb.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    ykdVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    v0e.g("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            ykdVar.l = 1;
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
                                                    arrayList3.add(ykdVar);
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
                                Pattern pattern = eld.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = jd8Var.n(charset);
                                if (n2 == null) {
                                    zkdVar = null;
                                } else {
                                    Pattern pattern2 = eld.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        zkdVar = eld.d(null, matcher3, jd8Var, arrayList);
                                    } else {
                                        zkdVar = null;
                                        String n3 = jd8Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                zkdVar = eld.d(n2.trim(), matcher4, jd8Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (zkdVar != null) {
                                    arrayList2.add(zkdVar);
                                }
                            }
                            igaVar = this;
                        }
                    }
                }
            }
        } catch (md8 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // ywb
    public final int r() {
        return 1;
    }

    public final void s(co9 co9Var, mg9 mg9Var) {
        rt rtVar = (rt) this.b;
        g2d g2dVar = (g2d) rtVar.get(co9Var);
        if (g2dVar == null) {
            g2dVar = g2d.a();
            rtVar.put(co9Var, g2dVar);
        }
        g2dVar.c = mg9Var;
        g2dVar.a |= 8;
    }

    public final void t(int i, int i2, int i3) {
        q11[] q11VarArr = (q11[]) this.b;
        q11 q11Var = new q11();
        q11Var.e = null;
        q11VarArr[i] = q11Var;
        q11Var.c = i2;
        q11Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            q11Var.a = j;
            q11Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        t(i4, i2, i5);
        int i6 = i4 + 1;
        t(i6, i2 + i5, i3 - i5);
        q11 q11Var2 = q11VarArr[i];
        q11 q11Var3 = q11VarArr[i4];
        q11Var3.getClass();
        q11 q11Var4 = q11VarArr[i6];
        q11Var4.getClass();
        q11Var2.getClass();
        q11Var2.a = Math.max(q11Var3.a, q11Var4.a);
        q11VarArr[i].b = Math.min(q11VarArr[i4].b, q11VarArr[i6].b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.FileWriter, java.io.Writer] */
    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        le1 le1Var = (le1) this.c;
        JSONObject jSONObject = (JSONObject) ((d43) ((p97) this.b).d).a.submit(new hl(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            nsa r2 = ((it8) le1Var.c).r2(jSONObject);
            uu6 uu6Var = (uu6) le1Var.d;
            long j = r2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) uu6Var.a);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        yq2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    yq2.b(closeable, "Failed to close settings writer.");
                    le1.f("Loaded settings: ", jSONObject);
                    String str = ((ita) le1Var.b).f;
                    SharedPreferences.Editor edit = ((Context) le1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) le1Var.g).set(r2);
                    ((TaskCompletionSource) ((AtomicReference) le1Var.h).get()).trySetResult(r2);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                yq2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            yq2.b(closeable, "Failed to close settings writer.");
            le1.f("Loaded settings: ", jSONObject);
            String str2 = ((ita) le1Var.b).f;
            SharedPreferences.Editor edit2 = ((Context) le1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) le1Var.g).set(r2);
            ((TaskCompletionSource) ((AtomicReference) le1Var.h).get()).trySetResult(r2);
        }
        return Tasks.forResult(null);
    }

    public final void u(q11 q11Var, int i) {
        q11Var.e = Integer.valueOf(i);
        int i2 = q11Var.c;
        long j = i;
        q11Var.a = j;
        q11Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final void v(ud3 ud3Var) {
        synchronized (ud3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new m0d(this, ud3Var, (byte) 1));
        }
    }

    public final String w(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((nyb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? pyb.k(str, (Attributes) this.c) : str2;
    }

    @Override // lzd
    public final void x(String str, long j, int i, ymd ymdVar, long j2, long j3) {
        ((ezd) this.c).g = null;
        lzd lzdVar = (lzd) this.b;
        if (lzdVar != null) {
            lzdVar.x(str, j, i, ymdVar, j2, j3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer y(String str) {
        String w = w(str);
        if (w == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(w.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = pyb.a;
            String lowerCase = w.toLowerCase();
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

    public final boolean z() {
        vbd vbdVar = (vbd) this.c;
        return vbdVar.U0 > 0.0f || vbdVar.C0();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // df4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(float f, int i) {
        boolean z;
        kod kodVar = (kod) this.c;
        boolean z2 = true;
        if ((kodVar.c() == 0.0f && kodVar.s == 2) || kodVar.s == 3) {
            kodVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = kodVar.x;
            int i3 = kodVar.w;
            if (i2 != i3) {
                kodVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                kodVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        kodVar.a();
    }

    @Override // ywb
    public final void reset() {
    }

    @Override // afa
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
    }

    public /* synthetic */ iga(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ iga(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public iga(Context context, mbf mbfVar) {
        this.a = (byte) 23;
        n51 n51Var = new n51((byte) 14);
        try {
            ioc.b(context);
            n51Var.c = ioc.a().c(t71.e).a("PLAY_BILLING_LIBRARY", new k94("proto"), new j5d());
        } catch (Throwable unused) {
            n51Var.b = true;
        }
        this.c = n51Var;
        this.b = mbfVar;
    }

    public iga(r2e r2eVar) {
        this.a = (byte) 28;
        this.c = new qif();
        this.b = r2eVar;
        jsf.g2();
    }

    public iga(va5 va5Var) {
        this.a = (byte) 15;
        this.b = new SparseIntArray();
        mif.h(va5Var);
        this.c = va5Var;
    }

    public iga(long[] jArr) {
        this.a = (byte) 0;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new q11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            t(1, 0, jArr.length);
        }
    }

    public /* synthetic */ iga(byte b, boolean z) {
        this.a = b;
    }

    public iga(pf9 pf9Var) {
        this.a = (byte) 3;
        hm1 hm1Var = hm1.f;
        this.c = pf9Var;
        this.b = hm1Var;
    }

    public iga(Handler handler, n0d n0dVar) {
        this.a = (byte) 8;
        if (n0dVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = n0dVar;
    }

    public iga(s8d s8dVar) {
        this.a = (byte) 10;
        this.c = s8dVar;
    }

    public iga(kpc kpcVar) {
        this.a = (byte) 7;
        this.c = kpcVar;
        this.b = new eg1(4, new byte[4]);
    }

    public iga(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 6;
        this.c = attributes;
        String k = pyb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new nyb(k));
            return;
        }
        String k2 = pyb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                nyb nybVar = (nyb) hashMap.get(str.trim());
                if (nybVar != null) {
                    ((ArrayList) this.b).add(nybVar);
                }
            }
        }
    }
}
