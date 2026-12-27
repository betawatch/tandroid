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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l8b implements hrb, jga, qu3, uyb, ag4, cr9, glf, ia4, OnCompleteListener, cvf, dhf, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public l8b(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new te8();
                this.c = new s6f();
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
                this.b = new pu(0);
                this.c = new fv6();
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
        x4b x4bVar;
        cyf cyfVar;
        x4b x4bVar2;
        ig4 ig4Var;
        rz rzVar = (rz) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        ozf ozfVar = (ozf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        ozfVar.getClass();
        al6 j = rzVar.j();
        yk6 yk6Var = j.b;
        yk6Var.getClass();
        ryg rygVar = ozfVar.B;
        ig4[] ig4VarArr = rygVar == null ? null : rygVar.b;
        if (ig4VarArr != null) {
            int length = ig4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    ig4Var = null;
                    break;
                }
                ig4Var = ig4VarArr[r11];
                if ("location_updates_with_callback".equals(ig4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (ig4Var != null && ig4Var.b() >= 1) {
                z = true;
                x4bVar = ozfVar.G;
                synchronized (x4bVar) {
                    try {
                        try {
                            cyf cyfVar2 = (cyf) ozfVar.G.get(yk6Var);
                            if (cyfVar2 == null || z) {
                                cyfVar = new cyf(rzVar);
                                ozfVar.G.put(yk6Var, cyfVar);
                            } else {
                                cyfVar2.U(j);
                                cyfVar = cyfVar2;
                                cyfVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(yk6Var.a);
                            String str = yk6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                teh tehVar = (teh) ozfVar.k();
                                if (cyfVar2 == null) {
                                    cyfVar2 = null;
                                }
                                awf awfVar = new awf(null, taskCompletionSource);
                                Parcel R = tehVar.R();
                                int i = psf.a;
                                R.writeInt(1);
                                int r = g6h.r(R, 20293);
                                g6h.q(R, 1, 4);
                                R.writeInt(2);
                                g6h.f(R, 2, cyfVar2);
                                g6h.f(R, 3, cyfVar);
                                g6h.l(R, 6, sb2);
                                g6h.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                psf.c(R, awfVar);
                                tehVar.V(R, 88);
                                x4bVar2 = x4bVar;
                            } else {
                                teh tehVar2 = (teh) ozfVar.k();
                                int i2 = locationRequest.a;
                                x4bVar2 = x4bVar;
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
                                WorkSource workSource = locationRequest.H;
                                zyf zyfVar = locationRequest.I;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                g0g g0gVar = new g0g(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), zyfVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                vwf vwfVar = new vwf(taskCompletionSource, cyfVar);
                                int i6 = cyf.c;
                                IInterface queryLocalInterface = cyfVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface djhVar = queryLocalInterface instanceof tmh ? (tmh) queryLocalInterface : new djh(cyfVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = vwfVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface qtgVar = queryLocalInterface2 instanceof a4h ? (a4h) queryLocalInterface2 : new qtg(vwfVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = tehVar2.R();
                                int i7 = psf.a;
                                R2.writeInt(1);
                                int r2 = g6h.r(R2, 20293);
                                g6h.q(R2, 1, 4);
                                R2.writeInt(1);
                                g6h.k(R2, 2, g0gVar, 0);
                                g6h.f(R2, 5, djhVar.asBinder());
                                g6h.f(R2, 6, qtgVar.asBinder());
                                g6h.l(R2, 8, sb2);
                                g6h.s(R2, r2);
                                tehVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = x4bVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        x4bVar = ozfVar.G;
        synchronized (x4bVar) {
        }
    }

    public static l8b y(char c) {
        return new l8b(new qs8((Object) new cn1(c, (byte) 0), (byte) 17));
    }

    public final void A(pp9 pp9Var) {
        wne wneVar = (wne) ((pu) this.b).get(pp9Var);
        if (wneVar == null) {
            return;
        }
        wneVar.a &= -2;
    }

    public final void B(pp9 pp9Var) {
        pu puVar = (pu) this.b;
        fv6 fv6Var = (fv6) this.c;
        int m = fv6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (pp9Var == fv6Var.n(m)) {
                Object[] objArr = fv6Var.c;
                Object obj = objArr[m];
                Object obj2 = umf.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    fv6Var.a = true;
                }
            } else {
                m--;
            }
        }
        wne wneVar = (wne) puVar.get(pp9Var);
        if (wneVar != null) {
            puVar.remove(pp9Var);
            wneVar.a = 0;
            wneVar.b = null;
            wneVar.c = null;
            wne.d.x0(wneVar);
        }
    }

    public final void C(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new nya((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    public final List D(CharSequence charSequence) {
        charSequence.getClass();
        k8b k8bVar = new k8b((qs8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (k8bVar.hasNext()) {
            arrayList.add((String) k8bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final void E(rme rmeVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new mge(this, rmeVar, (byte) 17));
        }
    }

    public final int F(Context context, sb5 sb5Var) {
        g4h.h(context);
        g4h.h(sb5Var);
        int i = 0;
        if (!sb5Var.v()) {
            return 0;
        }
        int i2 = sb5Var.i();
        int G = G(i2);
        if (G != -1) {
            return G;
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
                i = ((xb5) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int G(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void H(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new aq(status));
            }
        }
    }

    public final void I(zsg zsgVar) {
        try {
            Q(zsgVar, (fxg) this.b);
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(zsg zsgVar, int i, long j) {
        try {
            uwg uwgVar = (uwg) ((fxg) this.b).g();
            uwgVar.b();
            fxg.p((fxg) uwgVar.b, i);
            fxg fxgVar = (fxg) uwgVar.a();
            this.b = fxgVar;
            if (j != 0) {
                uwg uwgVar2 = (uwg) fxgVar.g();
                uwgVar2.b();
                fxg.r((fxg) uwgVar2.b, j);
                fxgVar = (fxg) uwgVar2.a();
            }
            Q(zsgVar, fxgVar);
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(zsg zsgVar, long j, boolean z) {
        try {
            nsg nsgVar = (nsg) zsgVar.g();
            zyg zygVar = (zyg) zsgVar.o().g();
            zygVar.b();
            zzg.n((zzg) zygVar.b, z);
            nsgVar.b();
            zsg.r((zsg) nsgVar.b, (zzg) zygVar.a());
            zsg zsgVar2 = (zsg) nsgVar.a();
            fxg fxgVar = (fxg) this.b;
            if (j != 0) {
                uwg uwgVar = (uwg) fxgVar.g();
                uwgVar.b();
                fxg.r((fxg) uwgVar.b, j);
                fxgVar = (fxg) uwgVar.a();
            }
            Q(zsgVar2, fxgVar);
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(zsg zsgVar, int i, long j, boolean z) {
        try {
            uwg uwgVar = (uwg) ((fxg) this.b).g();
            uwgVar.b();
            fxg.p((fxg) uwgVar.b, i);
            this.b = (fxg) uwgVar.a();
            nsg nsgVar = (nsg) zsgVar.g();
            zyg zygVar = (zyg) zsgVar.o().g();
            zygVar.b();
            zzg.n((zzg) zygVar.b, z);
            nsgVar.b();
            zsg.r((zsg) nsgVar.b, (zzg) zygVar.a());
            zsg zsgVar2 = (zsg) nsgVar.a();
            fxg fxgVar = (fxg) this.b;
            if (j != 0) {
                uwg uwgVar2 = (uwg) fxgVar.g();
                uwgVar2.b();
                fxg.r((fxg) uwgVar2.b, j);
                fxgVar = (fxg) uwgVar2.a();
            }
            Q(zsgVar2, fxgVar);
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(pvg pvgVar) {
        try {
            f0h t = o0h.t();
            t.c((fxg) this.b);
            t.b();
            o0h.p((o0h) t.b, pvgVar);
            ((h61) this.c).p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void N(t1h t1hVar) {
        try {
            h61 h61Var = (h61) this.c;
            f0h t = o0h.t();
            t.c((fxg) this.b);
            t.b();
            o0h.r((o0h) t.b, t1hVar);
            h61Var.p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void O(i2h i2hVar) {
        if (i2hVar == null) {
            return;
        }
        try {
            f0h t = o0h.t();
            t.c((fxg) this.b);
            t.b();
            o0h.s((o0h) t.b, i2hVar);
            ((h61) this.c).p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        eaf eafVar = (eaf) this.c;
        eafVar.c.a(f);
        eafVar.d.a(f);
        eafVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void Q(zsg zsgVar, fxg fxgVar) {
        if (zsgVar == null) {
            return;
        }
        try {
            f0h t = o0h.t();
            t.c(fxgVar);
            t.b();
            o0h.n((o0h) t.b, zsgVar);
            ((h61) this.c).p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void R(ztg ztgVar, fxg fxgVar) {
        try {
            f0h t = o0h.t();
            t.c(fxgVar);
            t.b();
            o0h.o((o0h) t.b, ztgVar);
            ((h61) this.c).p((o0h) t.a());
        } catch (Throwable th) {
            vsf.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // jga
    public final void a(te8 te8Var) {
        tae taeVar = (tae) this.c;
        SparseArray sparseArray = taeVar.h;
        xg1 xg1Var = (xg1) this.b;
        if (te8Var.A() != 0 || (te8Var.A() & 128) == 0) {
            return;
        }
        te8Var.O(6);
        int a = te8Var.a() / 4;
        for (int i = 0; i < a; i++) {
            te8Var.k(0, 4, xg1Var.b);
            xg1Var.l(0);
            int f = xg1Var.f(16);
            xg1Var.n(3);
            if (f == 0) {
                xg1Var.n(13);
            } else {
                int f2 = xg1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new kga(new wx6(taeVar, f2)));
                    taeVar.n++;
                }
            }
        }
        if (taeVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 13:
                zef zefVar = new zef((aj4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                qef qefVar = (qef) ((pff) obj).k();
                eq eqVar = (eq) this.c;
                Parcel c = qefVar.c();
                eef.c(c, zefVar);
                eef.b(c, eqVar);
                qefVar.d(c, 1);
                return;
            case 17:
                n(obj, obj2);
                return;
            default:
                yqf yqfVar = (yqf) this.b;
                String str = (String) this.c;
                eth ethVar = (eth) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                g4h.j("Not connected to device", yqfVar.G == 2);
                zif zifVar = (zif) ethVar.k();
                Parcel R = zifVar.R();
                R.writeString(str);
                zifVar.W(R, 5);
                synchronized (yqfVar.t) {
                    if (yqfVar.q != null) {
                        taskCompletionSource.setException(pyf.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        yqfVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // ia4
    public final /* bridge */ /* synthetic */ ia4 c(Class cls, t68 t68Var) {
        ((HashMap) this.b).put(cls, t68Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override // hrb
    public final boolean d() {
        return false;
    }

    @Override // qu3
    public final void e(String str, String str2) {
        lue lueVar = (lue) this.c;
        ru3 ru3Var = (ru3) this.b;
        if (ru3Var != null && ru3Var == lueVar.K) {
            if (!str.isEmpty()) {
                lueVar.y(ru3Var, str);
            }
            mk4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            lueVar.h(false);
            return;
        }
        if (!lueVar.Q) {
            if (ru3Var == lueVar.f) {
                lueVar.e(str, str2);
                return;
            }
            return;
        }
        if (ru3Var == lueVar.b0) {
            lueVar.b0 = null;
            if (!str.isEmpty()) {
                lueVar.y(ru3Var, str);
            }
            lueVar.c();
            mk4.b("VoiceLive: field: final words in (" + lueVar.S.size() + " words)");
            lueVar.r();
            return;
        }
        if (ru3Var != lueVar.f) {
            return;
        }
        mk4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            lueVar.y(ru3Var, str);
        }
        lueVar.f = null;
        if (zah.a == lueVar) {
            zah.a = null;
        }
        lueVar.d = null;
        lueVar.e = null;
        lueVar.c();
        lueVar.r();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // ag4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(float f, int i) {
        boolean z;
        eaf eafVar = (eaf) this.c;
        boolean z2 = true;
        if ((eafVar.c() == 0.0f && eafVar.s == 2) || eafVar.s == 3) {
            eafVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = eafVar.x;
            int i3 = eafVar.w;
            if (i2 != i3) {
                eafVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                eafVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        eafVar.a();
    }

    @Override // qu3
    public final void f(String[] strArr, float[] fArr, int i) {
        ru3 ru3Var = (ru3) this.b;
        lue lueVar = (lue) this.c;
        if (ru3Var == lueVar.f) {
            String[] d = nt3.d(strArr, fArr, i);
            lueVar.P = d;
            oue oueVar = lueVar.h;
            if (oueVar != null) {
                oueVar.setDetected(d);
            }
            bue bueVar = lueVar.R;
            if (bueVar != null) {
                bueVar.setDetected(lueVar.P);
            }
        }
    }

    @Override // qu3
    public final void g(float f) {
        ru3 ru3Var = (ru3) this.b;
        lue lueVar = (lue) this.c;
        if (ru3Var == lueVar.f) {
            lueVar.g(f);
        }
    }

    @Override // dhf
    public final void h(Bitmap bitmap) {
        x5b x5bVar = (x5b) this.b;
        x5bVar.c = bitmap;
        wgh wghVar = (wgh) this.c;
        wghVar.l = x5bVar;
        wghVar.b();
    }

    @Override // qu3
    public final void i(String str) {
        ((lue) this.c).q((ru3) this.b, str, -1);
    }

    @Override // qu3
    public final void j(int i, String str) {
        ((lue) this.c).q((ru3) this.b, str, i);
    }

    @Override // hrb
    public final String k() {
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b);
        sb.append("|");
        File file = (File) this.c;
        sb.append(file.length());
        sb.append("|");
        sb.append(file.lastModified());
        return sb.toString();
    }

    @Override // glf
    public final void l(String str, long j, long j2, long j3) {
        glf glfVar = (glf) this.b;
        if (glfVar != null) {
            glfVar.l(str, j, j2, j3);
        }
    }

    @Override // qu3
    public final void m(String str) {
        ru3 ru3Var = (ru3) this.b;
        lue lueVar = (lue) this.c;
        if (ru3Var == lueVar.f) {
            lueVar.m(str);
        }
    }

    @Override // hrb
    public final Closeable o(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        kg1 kg1Var;
        oof oofVar = (oof) this.b;
        kg1 kg1Var2 = (kg1) this.c;
        n97 n97Var = oofVar.b;
        lr6 lr6Var = oof.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            lr6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(lr6Var.a, lr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(kg1Var2.y)));
                boolean z3 = !z && kg1Var2.y;
                if (n97Var != null || (kg1Var = oofVar.c) == null) {
                }
                boolean z4 = kg1Var.w;
                boolean z5 = kg1Var.s;
                o97 o97Var = new o97();
                if (Build.VERSION.SDK_INT >= 30) {
                    o97Var.b = z3;
                    o97Var.d = z4;
                    o97Var.c = z5;
                }
                n97.i(new p97(o97Var));
                Log.i(lr6Var.a, lr6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(oofVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    wpf wpfVar = oofVar.e;
                    g4h.h(wpfVar);
                    vnf vnfVar = new vnf(wpfVar);
                    n97.b();
                    n97.c().f = vnfVar;
                    chh.a(edh.f0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(lr6Var.a, lr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(kg1Var2.y)));
        if (z) {
        }
        if (n97Var != null) {
        }
    }

    @Override // uyb
    public final /* synthetic */ jyb p(int i, int i2, byte[] bArr) {
        return ayb.d(this, bArr, i2);
    }

    public final void q(pp9 pp9Var, ai9 ai9Var) {
        pu puVar = (pu) this.b;
        wne wneVar = (wne) puVar.get(pp9Var);
        if (wneVar == null) {
            wneVar = wne.a();
            puVar.put(pp9Var, wneVar);
        }
        wneVar.c = ai9Var;
        wneVar.a |= 8;
    }

    public final void r(qe3 qe3Var) {
        synchronized (qe3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new cme(this, qe3Var, (byte) 1));
        }
    }

    public final String s(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((i0c) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? k0c.k(str, (Attributes) this.c) : str2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0077, code lost:
    
        if (r3.equals("red") == false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer t(String str) {
        String s = s(str);
        if (s == null) {
            return null;
        }
        char c = 1;
        try {
            return Integer.valueOf(Integer.parseInt(s.substring(1), 16));
        } catch (NumberFormatException unused) {
            double[] dArr = k0c.a;
            String lowerCase = s.toLowerCase();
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

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        p7a p7aVar = (p7a) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : p7aVar.d(bundle).onSuccessTask(dv3.d, kve.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(s6f.b(r11, r6)) == false) goto L58;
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
    @Override // uyb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(byte[] bArr, int i, int i2, tyb tybVar, fy2 fy2Var) {
        u6f u6fVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        l8b l8bVar = this;
        te8 te8Var = (te8) l8bVar.b;
        te8Var.L(i + i2, bArr);
        te8Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            b7f.d(te8Var);
            while (!TextUtils.isEmpty(te8Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = te8Var.b;
                        String n = te8Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        te8Var.N(i5);
                        if (c2 == 0) {
                            d0h.b(new sh8(arrayList2), tybVar, fy2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(te8Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    po6.j("A style block was found after the first cue.");
                                    return;
                                }
                                te8Var.n(StandardCharsets.UTF_8);
                                s6f s6fVar = (s6f) l8bVar.c;
                                te8 te8Var2 = s6fVar.a;
                                StringBuilder sb2 = s6fVar.b;
                                sb2.setLength(0);
                                int i6 = te8Var.b;
                                while (!TextUtils.isEmpty(te8Var.n(StandardCharsets.UTF_8))) {
                                }
                                te8Var2.L(te8Var.b, te8Var.a);
                                te8Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    s6f.c(te8Var2);
                                    if (te8Var2.a() >= 5 && "::cue".equals(te8Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = te8Var2.b;
                                        String b = s6f.b(te8Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                te8Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = te8Var2.b;
                                                int i9 = te8Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) te8Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = te8Var2.y((i8 - 1) - te8Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(s6f.b(te8Var2, sb2))) {
                                                t6f t6fVar = new t6f();
                                                t6fVar.a = "";
                                                t6fVar.b = "";
                                                t6fVar.c = Collections.EMPTY_SET;
                                                t6fVar.d = "";
                                                t6fVar.e = str2;
                                                t6fVar.g = z;
                                                t6fVar.i = z;
                                                t6fVar.j = i4;
                                                t6fVar.k = i4;
                                                t6fVar.l = i4;
                                                t6fVar.m = i4;
                                                t6fVar.n = i4;
                                                t6fVar.p = i4;
                                                t6fVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = s6f.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            t6fVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = ghe.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        t6fVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        t6fVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        t6fVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        i4h.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        t6fVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = te8Var2.b;
                                                    str5 = s6f.b(te8Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        te8Var2.N(i11);
                                                        s6f.c(te8Var2);
                                                        String a = s6f.a(te8Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(s6f.b(te8Var2, sb2))) {
                                                            s6f.c(te8Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = te8Var2.b;
                                                                    String b2 = s6f.b(te8Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        te8Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = te8Var2.b;
                                                                String b3 = s6f.b(te8Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        te8Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    t6fVar.f = mq2.a(sb, true);
                                                                    t6fVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        t6fVar.h = mq2.a(sb, true);
                                                                        t6fVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                t6fVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                t6fVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            t6fVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                t6fVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            t6fVar.e = xzf.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    t6fVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = s6f.d.matcher(xzf.c(sb));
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
                                                                                            t6fVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            t6fVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            t6fVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            dld.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    t6fVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    rmf.g("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            t6fVar.l = 1;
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
                                                    arrayList3.add(t6fVar);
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
                                Pattern pattern = z6f.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = te8Var.n(charset);
                                if (n2 == null) {
                                    u6fVar = null;
                                } else {
                                    Pattern pattern2 = z6f.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        u6fVar = z6f.d(null, matcher3, te8Var, arrayList);
                                    } else {
                                        u6fVar = null;
                                        String n3 = te8Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                u6fVar = z6f.d(n2.trim(), matcher4, te8Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (u6fVar != null) {
                                    arrayList2.add(u6fVar);
                                }
                            }
                            l8bVar = this;
                        }
                    }
                }
            }
        } catch (we8 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean v() {
        pxe pxeVar = (pxe) this.c;
        return pxeVar.U0 > 0.0f || pxeVar.C0();
    }

    @Override // uyb
    public final int w() {
        return 1;
    }

    @Override // glf
    public final void x(String str, long j, int i, s8f s8fVar, long j2, long j3) {
        ((zkf) this.c).g = null;
        glf glfVar = (glf) this.b;
        if (glfVar != null) {
            glfVar.x(str, j, i, s8fVar, j2, j3);
        }
    }

    public final ai9 z(pp9 pp9Var, int i) {
        wne wneVar;
        ai9 ai9Var;
        pu puVar = (pu) this.b;
        int d = puVar.d(pp9Var);
        if (d >= 0 && (wneVar = (wne) puVar.i(d)) != null) {
            int i2 = wneVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                wneVar.a = i3;
                if (i == 4) {
                    ai9Var = wneVar.b;
                } else if (i == 8) {
                    ai9Var = wneVar.c;
                } else {
                    po6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    puVar.g(d);
                    wneVar.a = 0;
                    wneVar.b = null;
                    wneVar.c = null;
                    wne.d.x0(wneVar);
                }
                return ai9Var;
            }
        }
        return null;
    }

    @Override // uyb
    public final void reset() {
    }

    @Override // jga
    public final void b(ywd ywdVar, of4 of4Var, vae vaeVar) {
    }

    public /* synthetic */ l8b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ l8b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public l8b(Context context) {
        this.a = (byte) 28;
        this.c = new AtomicLong(-1L);
        this.b = new aj4(context, aj4.o, new wnd("mlkit:vision"), ub5.c);
    }

    public l8b(Context context, fxg fxgVar) {
        this.a = (byte) 20;
        h61 h61Var = new h61((byte) 14);
        try {
            s9e.b(context);
            h61Var.c = s9e.a().c(n81.e).a("PLAY_BILLING_LIBRARY", new la4("proto"), new zqe());
        } catch (Throwable unused) {
            h61Var.b = true;
        }
        this.c = h61Var;
        this.b = fxgVar;
    }

    public l8b(IBinder iBinder) {
        this.a = (byte) 27;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new fzf(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public l8b(nof nofVar) {
        this.a = (byte) 25;
        this.c = new j4h();
        this.b = nofVar;
        ceh.I1();
    }

    public l8b(xb5 xb5Var) {
        this.a = (byte) 12;
        this.b = new SparseIntArray();
        g4h.h(xb5Var);
        this.c = xb5Var;
    }

    public /* synthetic */ l8b(byte b, boolean z) {
        this.a = b;
    }

    public l8b(qs8 qs8Var) {
        this.a = (byte) 0;
        zm1 zm1Var = zm1.f;
        this.c = qs8Var;
        this.b = zm1Var;
    }

    public l8b(Handler handler, dme dmeVar) {
        this.a = (byte) 5;
        if (dmeVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = dmeVar;
    }

    public l8b(lue lueVar) {
        this.a = (byte) 7;
        this.c = lueVar;
    }

    public l8b(tae taeVar) {
        this.a = (byte) 4;
        this.c = taeVar;
        this.b = new xg1(4, new byte[4]);
    }

    public l8b(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 3;
        this.c = attributes;
        String k = k0c.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new i0c(k));
            return;
        }
        String k2 = k0c.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                i0c i0cVar = (i0c) hashMap.get(str.trim());
                if (i0cVar != null) {
                    ((ArrayList) this.b).add(i0cVar);
                }
            }
        }
    }
}
