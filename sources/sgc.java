// default package

import android.content.Context;
import android.graphics.Bitmap;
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
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class sgc implements i7a, br3, wob, qb4, si9, bpd, OnCompleteListener, xyd, skd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public sgc(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                this.b = new t68();
                this.c = new oad();
                break;
            case 6:
            default:
                this.b = new pt(0);
                this.c = new uo6();
                break;
            case 7:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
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
    private final void n(Object obj, Object obj2) {
        boolean z;
        mva mvaVar;
        y1e y1eVar;
        mva mvaVar2;
        yb4 yb4Var;
        oy oyVar = (oy) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        k3e k3eVar = (k3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        k3eVar.getClass();
        re6 j = oyVar.j();
        pe6 pe6Var = j.b;
        pe6Var.getClass();
        p2f p2fVar = k3eVar.B;
        yb4[] yb4VarArr = p2fVar == null ? null : p2fVar.b;
        if (yb4VarArr != null) {
            int length = yb4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    yb4Var = null;
                    break;
                }
                yb4Var = yb4VarArr[r11];
                if ("location_updates_with_callback".equals(yb4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (yb4Var != null && yb4Var.b() >= 1) {
                z = true;
                mvaVar = k3eVar.G;
                synchronized (mvaVar) {
                    try {
                        try {
                            y1e y1eVar2 = (y1e) k3eVar.G.get(pe6Var);
                            if (y1eVar2 == null || z) {
                                y1eVar = new y1e(oyVar);
                                k3eVar.G.put(pe6Var, y1eVar);
                            } else {
                                y1eVar2.U(j);
                                y1eVar = y1eVar2;
                                y1eVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(pe6Var.a);
                            String str = pe6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                rif rifVar = (rif) k3eVar.k();
                                if (y1eVar2 == null) {
                                    y1eVar2 = null;
                                }
                                vzd vzdVar = new vzd(null, taskCompletionSource);
                                Parcel R = rifVar.R();
                                int i = kwd.a;
                                R.writeInt(1);
                                int r = o9f.r(R, 20293);
                                o9f.q(R, 1, 4);
                                R.writeInt(2);
                                o9f.f(R, 2, y1eVar2);
                                o9f.f(R, 3, y1eVar);
                                o9f.l(R, 6, sb2);
                                o9f.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                kwd.c(R, vzdVar);
                                rifVar.V(R, 88);
                                mvaVar2 = mvaVar;
                            } else {
                                rif rifVar2 = (rif) k3eVar.k();
                                int i2 = locationRequest.a;
                                mvaVar2 = mvaVar;
                                long j2 = locationRequest.b;
                                long j3 = locationRequest.c;
                                long j4 = locationRequest.d;
                                long j5 = locationRequest.e;
                                int i3 = locationRequest.f;
                                float f = locationRequest.h;
                                boolean z2 = locationRequest.n;
                                long j6 = locationRequest.r;
                                int i4 = locationRequest.s;
                                int i5 = locationRequest.w;
                                String str2 = locationRequest.x;
                                boolean z3 = locationRequest.y;
                                WorkSource workSource = locationRequest.E;
                                v2e v2eVar = locationRequest.F;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                d4e d4eVar = new d4e(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), v2eVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                q0e q0eVar = new q0e(taskCompletionSource, y1eVar);
                                int i6 = y1e.c;
                                IInterface queryLocalInterface = y1eVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface cnfVar = queryLocalInterface instanceof tqf ? (tqf) queryLocalInterface : new cnf(y1eVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = q0eVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface oxeVar = queryLocalInterface2 instanceof y7f ? (y7f) queryLocalInterface2 : new oxe(q0eVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = rifVar2.R();
                                int i7 = kwd.a;
                                R2.writeInt(1);
                                int r2 = o9f.r(R2, 20293);
                                o9f.q(R2, 1, 4);
                                R2.writeInt(1);
                                o9f.k(R2, 2, d4eVar, 0);
                                o9f.f(R2, 5, cnfVar.asBinder());
                                o9f.f(R2, 6, oxeVar.asBinder());
                                o9f.l(R2, 8, sb2);
                                o9f.s(R2, r2);
                                rifVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = mvaVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        mvaVar = k3eVar.G;
        synchronized (mvaVar) {
        }
    }

    public final void A(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new bp(status));
            }
        }
    }

    public final void B(xwe xweVar) {
        try {
            J(xweVar, (d1f) this.b);
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void C(xwe xweVar, int i, long j) {
        try {
            s0f s0fVar = (s0f) ((d1f) this.b).g();
            s0fVar.b();
            d1f.p((d1f) s0fVar.b, i);
            d1f d1fVar = (d1f) s0fVar.a();
            this.b = d1fVar;
            if (j != 0) {
                s0f s0fVar2 = (s0f) d1fVar.g();
                s0fVar2.b();
                d1f.r((d1f) s0fVar2.b, j);
                d1fVar = (d1f) s0fVar2.a();
            }
            J(xweVar, d1fVar);
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(xwe xweVar, long j, boolean z) {
        try {
            lwe lweVar = (lwe) xweVar.g();
            x2f x2fVar = (x2f) xweVar.o().g();
            x2fVar.b();
            x3f.n((x3f) x2fVar.b, z);
            lweVar.b();
            xwe.r((xwe) lweVar.b, (x3f) x2fVar.a());
            xwe xweVar2 = (xwe) lweVar.a();
            d1f d1fVar = (d1f) this.b;
            if (j != 0) {
                s0f s0fVar = (s0f) d1fVar.g();
                s0fVar.b();
                d1f.r((d1f) s0fVar.b, j);
                d1fVar = (d1f) s0fVar.a();
            }
            J(xweVar2, d1fVar);
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // qb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(float f, int i) {
        boolean z;
        xdd xddVar = (xdd) this.c;
        boolean z2 = true;
        if ((xddVar.c() == 0.0f && xddVar.s == 2) || xddVar.s == 3) {
            xddVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = xddVar.x;
            int i3 = xddVar.w;
            if (i2 != i3) {
                xddVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                xddVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        xddVar.a();
    }

    public final void F(xwe xweVar, int i, long j, boolean z) {
        try {
            s0f s0fVar = (s0f) ((d1f) this.b).g();
            s0fVar.b();
            d1f.p((d1f) s0fVar.b, i);
            this.b = (d1f) s0fVar.a();
            lwe lweVar = (lwe) xweVar.g();
            x2f x2fVar = (x2f) xweVar.o().g();
            x2fVar.b();
            x3f.n((x3f) x2fVar.b, z);
            lweVar.b();
            xwe.r((xwe) lweVar.b, (x3f) x2fVar.a());
            xwe xweVar2 = (xwe) lweVar.a();
            d1f d1fVar = (d1f) this.b;
            if (j != 0) {
                s0f s0fVar2 = (s0f) d1fVar.g();
                s0fVar2.b();
                d1f.r((d1f) s0fVar2.b, j);
                d1fVar = (d1f) s0fVar2.a();
            }
            J(xweVar2, d1fVar);
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(nze nzeVar) {
        try {
            d4f t = l4f.t();
            t.c((d1f) this.b);
            t.b();
            l4f.p((l4f) t.b, nzeVar);
            ((w41) this.c).r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(r5f r5fVar) {
        try {
            w41 w41Var = (w41) this.c;
            d4f t = l4f.t();
            t.c((d1f) this.b);
            t.b();
            l4f.r((l4f) t.b, r5fVar);
            w41Var.r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(g6f g6fVar) {
        if (g6fVar == null) {
            return;
        }
        try {
            d4f t = l4f.t();
            t.c((d1f) this.b);
            t.b();
            l4f.s((l4f) t.b, g6fVar);
            ((w41) this.c).r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(xwe xweVar, d1f d1fVar) {
        if (xweVar == null) {
            return;
        }
        try {
            d4f t = l4f.t();
            t.c(d1fVar);
            t.b();
            l4f.n((l4f) t.b, xweVar);
            ((w41) this.c).r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(xxe xxeVar, d1f d1fVar) {
        try {
            d4f t = l4f.t();
            t.c(d1fVar);
            t.b();
            l4f.o((l4f) t.b, xxeVar);
            ((w41) this.c).r((l4f) t.a());
        } catch (Throwable th) {
            qwd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // br3
    public final void a(String str, String str2) {
        hyc hycVar = (hyc) this.c;
        cr3 cr3Var = (cr3) this.b;
        if (cr3Var != null && cr3Var == hycVar.H) {
            if (!str.isEmpty()) {
                hycVar.y(cr3Var, str);
            }
            cg4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            hycVar.i(false);
            return;
        }
        if (!hycVar.N) {
            if (cr3Var == hycVar.f) {
                hycVar.a(str, str2);
                return;
            }
            return;
        }
        if (cr3Var == hycVar.Y) {
            hycVar.Y = null;
            if (!str.isEmpty()) {
                hycVar.y(cr3Var, str);
            }
            hycVar.f();
            cg4.b("VoiceLive: field: final words in (" + hycVar.P.size() + " words)");
            hycVar.r();
            return;
        }
        if (cr3Var != hycVar.f) {
            return;
        }
        cg4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            hycVar.y(cr3Var, str);
        }
        hycVar.f = null;
        if (def.a == hycVar) {
            def.a = null;
        }
        hycVar.d = null;
        hycVar.e = null;
        hycVar.f();
        hycVar.r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // si9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 9:
                rid ridVar = new rid((qe4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                iid iidVar = (iid) ((hjd) obj).k();
                fp fpVar = (fp) this.c;
                Parcel c = iidVar.c();
                whd.c(c, ridVar);
                whd.b(c, fpVar);
                iidVar.d(c, 1);
                return;
            case 12:
                n(obj, obj2);
                return;
            default:
                uud uudVar = (uud) this.b;
                String str = (String) this.c;
                dxf dxfVar = (dxf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                l7f.j("Not connected to device", uudVar.G == 2);
                smd smdVar = (smd) dxfVar.k();
                Parcel R = smdVar.R();
                R.writeString(str);
                smdVar.W(R, 5);
                synchronized (uudVar.t) {
                    if (uudVar.q != null) {
                        taskCompletionSource.setException(b2e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        uudVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // i7a
    public final void b(t68 t68Var) {
        tgc tgcVar = (tgc) this.c;
        SparseArray sparseArray = tgcVar.h;
        nf1 nf1Var = (nf1) this.b;
        if (t68Var.A() != 0 || (t68Var.A() & 128) == 0) {
            return;
        }
        t68Var.O(6);
        int a = t68Var.a() / 4;
        for (int i = 0; i < a; i++) {
            t68Var.k(0, 4, nf1Var.b);
            nf1Var.l(0);
            int f = nf1Var.f(16);
            nf1Var.n(3);
            if (f == 0) {
                nf1Var.n(13);
            } else {
                int f2 = nf1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new j7a(new lcc(tgcVar, f2)));
                    tgcVar.n++;
                }
            }
        }
        if (tgcVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    @Override // br3
    public final void d(String[] strArr, float[] fArr, int i) {
        cr3 cr3Var = (cr3) this.b;
        hyc hycVar = (hyc) this.c;
        if (cr3Var == hycVar.f) {
            String[] g = zp3.g(strArr, fArr, i);
            hycVar.M = g;
            kyc kycVar = hycVar.h;
            if (kycVar != null) {
                kycVar.setDetected(g);
            }
            yxc yxcVar = hycVar.O;
            if (yxcVar != null) {
                yxcVar.setDetected(hycVar.M);
            }
        }
    }

    @Override // br3
    public final void e(float f) {
        cr3 cr3Var = (cr3) this.b;
        hyc hycVar = (hyc) this.c;
        if (cr3Var == hycVar.f) {
            hycVar.e(f);
        }
    }

    @Override // skd
    public final void f(Bitmap bitmap) {
        fza fzaVar = (fza) this.b;
        fzaVar.b = bitmap;
        ukf ukfVar = (ukf) this.c;
        ukfVar.l = fzaVar;
        ukfVar.b();
    }

    @Override // bpd
    public final void g(String str, long j, int i, mod modVar, long j2, long j3) {
        ((uod) this.c).g = null;
        bpd bpdVar = (bpd) this.b;
        if (bpdVar != null) {
            bpdVar.g(str, j, i, modVar, j2, j3);
        }
    }

    @Override // br3
    public final void h(String str) {
        ((hyc) this.c).q((cr3) this.b, str, -1);
    }

    @Override // bpd
    public final void i(String str, long j, long j2, long j3) {
        bpd bpdVar = (bpd) this.b;
        if (bpdVar != null) {
            bpdVar.i(str, j, j2, j3);
        }
    }

    @Override // wob
    public final /* synthetic */ mob j(int i, int i2, byte[] bArr) {
        return qs9.c(this, bArr, i2);
    }

    @Override // br3
    public final void k(int i, String str) {
        ((hyc) this.c).q((cr3) this.b, str, i);
    }

    @Override // br3
    public final void l(String str) {
        cr3 cr3Var = (cr3) this.b;
        hyc hycVar = (hyc) this.c;
        if (cr3Var == hycVar.f) {
            hycVar.l(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(oad.b(r11, r6)) == false) goto L58;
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
    @Override // wob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(byte[] bArr, int i, int i2, vob vobVar, ew2 ew2Var) {
        qad qadVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        sgc sgcVar = this;
        t68 t68Var = (t68) sgcVar.b;
        t68Var.L(i + i2, bArr);
        t68Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            xad.d(t68Var);
            while (!TextUtils.isEmpty(t68Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = t68Var.b;
                        String n = t68Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        t68Var.N(i5);
                        if (c2 == 0) {
                            q3f.b(new cn9(arrayList2), vobVar, ew2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(t68Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    hi6.j("A style block was found after the first cue.");
                                    return;
                                }
                                t68Var.n(StandardCharsets.UTF_8);
                                oad oadVar = (oad) sgcVar.c;
                                t68 t68Var2 = oadVar.a;
                                StringBuilder sb2 = oadVar.b;
                                sb2.setLength(0);
                                int i6 = t68Var.b;
                                while (!TextUtils.isEmpty(t68Var.n(StandardCharsets.UTF_8))) {
                                }
                                t68Var2.L(t68Var.b, t68Var.a);
                                t68Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    oad.c(t68Var2);
                                    if (t68Var2.a() >= 5 && "::cue".equals(t68Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = t68Var2.b;
                                        String b = oad.b(t68Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                t68Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = t68Var2.b;
                                                int i9 = t68Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) t68Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = t68Var2.y((i8 - 1) - t68Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(oad.b(t68Var2, sb2))) {
                                                pad padVar = new pad();
                                                padVar.a = "";
                                                padVar.b = "";
                                                padVar.c = Collections.EMPTY_SET;
                                                padVar.d = "";
                                                padVar.e = str2;
                                                padVar.g = z;
                                                padVar.i = z;
                                                padVar.j = i4;
                                                padVar.k = i4;
                                                padVar.l = i4;
                                                padVar.m = i4;
                                                padVar.n = i4;
                                                padVar.p = i4;
                                                padVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = oad.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            padVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = pmc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        padVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        padVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        padVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        m7f.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        padVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = t68Var2.b;
                                                    str5 = oad.b(t68Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        t68Var2.N(i11);
                                                        oad.c(t68Var2);
                                                        String a = oad.a(t68Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(oad.b(t68Var2, sb2))) {
                                                            oad.c(t68Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = t68Var2.b;
                                                                    String b2 = oad.b(t68Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        t68Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = t68Var2.b;
                                                                String b3 = oad.b(t68Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        t68Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    padVar.f = oo2.a(sb, true);
                                                                    padVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        padVar.h = oo2.a(sb, true);
                                                                        padVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                padVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                padVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            padVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                padVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            padVar.e = r2e.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    padVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = oad.d.matcher(r2e.c(sb));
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
                                                                                            padVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            padVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            padVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            trb.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    padVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    lqd.f("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            padVar.l = 1;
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
                                                    arrayList3.add(padVar);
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
                                Pattern pattern = vad.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = t68Var.n(charset);
                                if (n2 == null) {
                                    qadVar = null;
                                } else {
                                    Pattern pattern2 = vad.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        qadVar = vad.d(null, matcher3, t68Var, arrayList);
                                    } else {
                                        qadVar = null;
                                        String n3 = t68Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                qadVar = vad.d(n2.trim(), matcher4, t68Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (qadVar != null) {
                                    arrayList2.add(qadVar);
                                }
                            }
                            sgcVar = this;
                        }
                    }
                }
            }
        } catch (w68 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final void o(fh9 fh9Var, p99 p99Var) {
        pt ptVar = (pt) this.b;
        xrc xrcVar = (xrc) ptVar.get(fh9Var);
        if (xrcVar == null) {
            xrcVar = xrc.a();
            ptVar.put(fh9Var, xrcVar);
        }
        xrcVar.c = p99Var;
        xrcVar.a |= 8;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        ze1 ze1Var;
        ksd ksdVar = (ksd) this.b;
        ze1 ze1Var2 = (ze1) this.c;
        p27 p27Var = ksdVar.b;
        cl6 cl6Var = ksd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            cl6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(cl6Var.a, cl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
                boolean z3 = !z && ze1Var2.y;
                if (p27Var != null || (ze1Var = ksdVar.c) == null) {
                }
                boolean z4 = ze1Var.w;
                boolean z5 = ze1Var.s;
                q27 q27Var = new q27();
                if (Build.VERSION.SDK_INT >= 30) {
                    q27Var.b = z3;
                    q27Var.d = z4;
                    q27Var.c = z5;
                }
                p27.i(new r27(q27Var));
                Log.i(cl6Var.a, cl6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(ksdVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    std stdVar = ksdVar.e;
                    l7f.h(stdVar);
                    rrd rrdVar = new rrd(stdVar);
                    p27.b();
                    p27.c().f = rrdVar;
                    alf.a(chf.c0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(cl6Var.a, cl6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
        if (z) {
        }
        if (p27Var != null) {
        }
    }

    @Override // wob
    public final int p() {
        return 1;
    }

    public final void q(kc3 kc3Var) {
        synchronized (kc3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new gqc(this, kc3Var, (byte) 1));
        }
    }

    public final boolean r() {
        k1d k1dVar = (k1d) this.c;
        return k1dVar.R0 > 0.0f || k1dVar.v0();
    }

    public final p99 s(fh9 fh9Var, int i) {
        xrc xrcVar;
        p99 p99Var;
        pt ptVar = (pt) this.b;
        int d = ptVar.d(fh9Var);
        if (d >= 0 && (xrcVar = (xrc) ptVar.i(d)) != null) {
            int i2 = xrcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                xrcVar.a = i3;
                if (i == 4) {
                    p99Var = xrcVar.b;
                } else if (i == 8) {
                    p99Var = xrcVar.c;
                } else {
                    hi6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ptVar.g(d);
                    xrcVar.a = 0;
                    xrcVar.b = null;
                    xrcVar.c = null;
                    xrc.d.q0(xrcVar);
                }
                return p99Var;
            }
        }
        return null;
    }

    public final void t(fh9 fh9Var) {
        xrc xrcVar = (xrc) ((pt) this.b).get(fh9Var);
        if (xrcVar == null) {
            return;
        }
        xrcVar.a &= -2;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ty9 ty9Var = (ty9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : ty9Var.d(bundle).onSuccessTask(nr3.d, zld.a);
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        xdd xddVar = (xdd) this.c;
        xddVar.c.a(f);
        xddVar.d.a(f);
        xddVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void v(fh9 fh9Var) {
        pt ptVar = (pt) this.b;
        uo6 uo6Var = (uo6) this.c;
        int m = uo6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (fh9Var == uo6Var.n(m)) {
                Object[] objArr = uo6Var.c;
                Object obj = objArr[m];
                Object obj2 = mqd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    uo6Var.a = true;
                }
            } else {
                m--;
            }
        }
        xrc xrcVar = (xrc) ptVar.get(fh9Var);
        if (xrcVar != null) {
            ptVar.remove(fh9Var);
            xrcVar.a = 0;
            xrcVar.b = null;
            xrcVar.c = null;
            xrc.d.q0(xrcVar);
        }
    }

    public final void w(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new jfb((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    public final void x(sqc sqcVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new flc(this, sqcVar, (byte) 16));
        }
    }

    public final int y(Context context, z55 z55Var) {
        l7f.h(context);
        l7f.h(z55Var);
        int i = 0;
        if (!z55Var.v()) {
            return 0;
        }
        int i2 = z55Var.i();
        int z = z(i2);
        if (z != -1) {
            return z;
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
                i = ((f65) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int z(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override // wob
    public final void reset() {
    }

    public /* synthetic */ sgc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ sgc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // i7a
    public final void c(e3c e3cVar, eb4 eb4Var, vgc vgcVar) {
    }

    public sgc(Context context) {
        this.a = (byte) 23;
        this.c = new AtomicLong(-1L);
        this.b = new qe4(context, qe4.o, new pub("mlkit:vision"), c65.c);
    }

    public sgc(Context context, d1f d1fVar) {
        this.a = (byte) 15;
        w41 w41Var = new w41((byte) 12);
        try {
            rfc.b(context);
            w41Var.c = rfc.a().c(c71.e).a("PLAY_BILLING_LIBRARY", new o64("proto"), new tld());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = d1fVar;
    }

    public sgc(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new b3e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public sgc(byd bydVar) {
        this.a = (byte) 20;
        this.c = new h8f();
        this.b = bydVar;
        aif.M3();
    }

    public sgc(f65 f65Var) {
        this.a = (byte) 8;
        this.b = new SparseIntArray();
        l7f.h(f65Var);
        this.c = f65Var;
    }

    public /* synthetic */ sgc(byte b, boolean z) {
        this.a = b;
    }

    public sgc(Handler handler, hqc hqcVar) {
        this.a = (byte) 1;
        if (hqcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = hqcVar;
    }

    public sgc(hyc hycVar) {
        this.a = (byte) 3;
        this.c = hycVar;
    }

    public sgc(tgc tgcVar) {
        this.a = (byte) 0;
        this.c = tgcVar;
        this.b = new nf1(4, new byte[4]);
    }
}
