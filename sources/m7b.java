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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m7b implements iqb, kfa, pu3, nxb, zf4, dq9, rjf, ha4, OnCompleteListener, ntf, off, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public m7b(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new td8();
                this.c = new d5f();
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
                this.c = new dv6();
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
        y3b y3bVar;
        owf owfVar;
        y3b y3bVar2;
        hg4 hg4Var;
        rz rzVar = (rz) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        zxf zxfVar = (zxf) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        zxfVar.getClass();
        yk6 j = rzVar.j();
        wk6 wk6Var = j.b;
        wk6Var.getClass();
        cxg cxgVar = zxfVar.B;
        hg4[] hg4VarArr = cxgVar == null ? null : cxgVar.b;
        if (hg4VarArr != null) {
            int length = hg4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    hg4Var = null;
                    break;
                }
                hg4Var = hg4VarArr[r11];
                if ("location_updates_with_callback".equals(hg4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (hg4Var != null && hg4Var.b() >= 1) {
                z = true;
                y3bVar = zxfVar.G;
                synchronized (y3bVar) {
                    try {
                        try {
                            owf owfVar2 = (owf) zxfVar.G.get(wk6Var);
                            if (owfVar2 == null || z) {
                                owfVar = new owf(rzVar);
                                zxfVar.G.put(wk6Var, owfVar);
                            } else {
                                owfVar2.U(j);
                                owfVar = owfVar2;
                                owfVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(wk6Var.a);
                            String str = wk6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                edh edhVar = (edh) zxfVar.k();
                                if (owfVar2 == null) {
                                    owfVar2 = null;
                                }
                                luf lufVar = new luf(null, taskCompletionSource);
                                Parcel R = edhVar.R();
                                int i = arf.a;
                                R.writeInt(1);
                                int r = s4h.r(R, 20293);
                                s4h.q(R, 1, 4);
                                R.writeInt(2);
                                s4h.f(R, 2, owfVar2);
                                s4h.f(R, 3, owfVar);
                                s4h.l(R, 6, sb2);
                                s4h.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                arf.c(R, lufVar);
                                edhVar.V(R, 88);
                                y3bVar2 = y3bVar;
                            } else {
                                edh edhVar2 = (edh) zxfVar.k();
                                int i2 = locationRequest.a;
                                y3bVar2 = y3bVar;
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
                                kxf kxfVar = locationRequest.I;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j3 == -1) {
                                    j3 = j2;
                                } else if (i2 != 105) {
                                    j3 = Math.min(j3, j2);
                                }
                                ryf ryfVar = new ryf(new LocationRequest(i2, j2, j3, Math.max(j4, j2), Long.MAX_VALUE, j5, i3, f, z2, j6 == -1 ? j2 : j6, i4, i5, str3, z3, new WorkSource(workSource), kxfVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                gvf gvfVar = new gvf(taskCompletionSource, owfVar);
                                int i6 = owf.c;
                                IInterface queryLocalInterface = owfVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface ohhVar = queryLocalInterface instanceof elh ? (elh) queryLocalInterface : new ohh(owfVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = gvfVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface bsgVar = queryLocalInterface2 instanceof l2h ? (l2h) queryLocalInterface2 : new bsg(gvfVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = edhVar2.R();
                                int i7 = arf.a;
                                R2.writeInt(1);
                                int r2 = s4h.r(R2, 20293);
                                s4h.q(R2, 1, 4);
                                R2.writeInt(1);
                                s4h.k(R2, 2, ryfVar, 0);
                                s4h.f(R2, 5, ohhVar.asBinder());
                                s4h.f(R2, 6, bsgVar.asBinder());
                                s4h.l(R2, 8, sb2);
                                s4h.s(R2, r2);
                                edhVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = y3bVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        y3bVar = zxfVar.G;
        synchronized (y3bVar) {
        }
    }

    public static m7b y(char c) {
        return new m7b(new qr8((Object) new bn1(c, (byte) 0), (byte) 17));
    }

    public final void A(qo9 qo9Var) {
        hme hmeVar = (hme) ((pu) this.b).get(qo9Var);
        if (hmeVar == null) {
            return;
        }
        hmeVar.a &= -2;
    }

    public final void B(qo9 qo9Var) {
        pu puVar = (pu) this.b;
        dv6 dv6Var = (dv6) this.c;
        int m = dv6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (qo9Var == dv6Var.n(m)) {
                Object[] objArr = dv6Var.c;
                Object obj = objArr[m];
                Object obj2 = glf.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    dv6Var.a = true;
                }
            } else {
                m--;
            }
        }
        hme hmeVar = (hme) puVar.get(qo9Var);
        if (hmeVar != null) {
            puVar.remove(qo9Var);
            hmeVar.a = 0;
            hmeVar.b = null;
            hmeVar.c = null;
            hme.d.x0(hmeVar);
        }
    }

    public final void C(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new oxa((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    public final List D(CharSequence charSequence) {
        charSequence.getClass();
        l7b l7bVar = new l7b((qr8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (l7bVar.hasNext()) {
            arrayList.add((String) l7bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final void E(cle cleVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new hfe((Object) this, (Object) cleVar, (byte) 14));
        }
    }

    public final int F(Context context, rb5 rb5Var) {
        t2h.h(context);
        t2h.h(rb5Var);
        int i = 0;
        if (!rb5Var.v()) {
            return 0;
        }
        int i2 = rb5Var.i();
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
                i = ((wb5) this.c).c(context, i2);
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

    public final void I(krg krgVar) {
        try {
            Q(krgVar, (qvg) this.b);
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(krg krgVar, int i, long j) {
        try {
            fvg fvgVar = (fvg) ((qvg) this.b).g();
            fvgVar.b();
            qvg.p((qvg) fvgVar.b, i);
            qvg qvgVar = (qvg) fvgVar.a();
            this.b = qvgVar;
            if (j != 0) {
                fvg fvgVar2 = (fvg) qvgVar.g();
                fvgVar2.b();
                qvg.r((qvg) fvgVar2.b, j);
                qvgVar = (qvg) fvgVar2.a();
            }
            Q(krgVar, qvgVar);
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(krg krgVar, long j, boolean z) {
        try {
            yqg yqgVar = (yqg) krgVar.g();
            kxg kxgVar = (kxg) krgVar.o().g();
            kxgVar.b();
            kyg.n((kyg) kxgVar.b, z);
            yqgVar.b();
            krg.r((krg) yqgVar.b, (kyg) kxgVar.a());
            krg krgVar2 = (krg) yqgVar.a();
            qvg qvgVar = (qvg) this.b;
            if (j != 0) {
                fvg fvgVar = (fvg) qvgVar.g();
                fvgVar.b();
                qvg.r((qvg) fvgVar.b, j);
                qvgVar = (qvg) fvgVar.a();
            }
            Q(krgVar2, qvgVar);
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(krg krgVar, int i, long j, boolean z) {
        try {
            fvg fvgVar = (fvg) ((qvg) this.b).g();
            fvgVar.b();
            qvg.p((qvg) fvgVar.b, i);
            this.b = (qvg) fvgVar.a();
            yqg yqgVar = (yqg) krgVar.g();
            kxg kxgVar = (kxg) krgVar.o().g();
            kxgVar.b();
            kyg.n((kyg) kxgVar.b, z);
            yqgVar.b();
            krg.r((krg) yqgVar.b, (kyg) kxgVar.a());
            krg krgVar2 = (krg) yqgVar.a();
            qvg qvgVar = (qvg) this.b;
            if (j != 0) {
                fvg fvgVar2 = (fvg) qvgVar.g();
                fvgVar2.b();
                qvg.r((qvg) fvgVar2.b, j);
                qvgVar = (qvg) fvgVar2.a();
            }
            Q(krgVar2, qvgVar);
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(aug augVar) {
        try {
            qyg t = zyg.t();
            t.c((qvg) this.b);
            t.b();
            zyg.p((zyg) t.b, augVar);
            ((g61) this.c).p((zyg) t.a());
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void N(e0h e0hVar) {
        try {
            g61 g61Var = (g61) this.c;
            qyg t = zyg.t();
            t.c((qvg) this.b);
            t.b();
            zyg.r((zyg) t.b, e0hVar);
            g61Var.p((zyg) t.a());
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void O(t0h t0hVar) {
        if (t0hVar == null) {
            return;
        }
        try {
            qyg t = zyg.t();
            t.c((qvg) this.b);
            t.b();
            zyg.s((zyg) t.b, t0hVar);
            ((g61) this.c).p((zyg) t.a());
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        p8f p8fVar = (p8f) this.c;
        p8fVar.c.a(f);
        p8fVar.d.a(f);
        p8fVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void Q(krg krgVar, qvg qvgVar) {
        if (krgVar == null) {
            return;
        }
        try {
            qyg t = zyg.t();
            t.c(qvgVar);
            t.b();
            zyg.n((zyg) t.b, krgVar);
            ((g61) this.c).p((zyg) t.a());
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void R(ksg ksgVar, qvg qvgVar) {
        try {
            qyg t = zyg.t();
            t.c(qvgVar);
            t.b();
            zyg.o((zyg) t.b, ksgVar);
            ((g61) this.c).p((zyg) t.a());
        } catch (Throwable th) {
            grf.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // kfa
    public final void a(td8 td8Var) {
        h9e h9eVar = (h9e) this.c;
        SparseArray sparseArray = h9eVar.h;
        wg1 wg1Var = (wg1) this.b;
        if (td8Var.A() != 0 || (td8Var.A() & 128) == 0) {
            return;
        }
        td8Var.O(6);
        int a = td8Var.a() / 4;
        for (int i = 0; i < a; i++) {
            td8Var.k(0, 4, wg1Var.b);
            wg1Var.l(0);
            int f = wg1Var.f(16);
            wg1Var.n(3);
            if (f == 0) {
                wg1Var.n(13);
            } else {
                int f2 = wg1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new lfa(new s4e(h9eVar, f2)));
                    h9eVar.n++;
                }
            }
        }
        if (h9eVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 13:
                kdf kdfVar = new kdf((zi4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                bdf bdfVar = (bdf) ((aef) obj).k();
                eq eqVar = (eq) this.c;
                Parcel c = bdfVar.c();
                pcf.c(c, kdfVar);
                pcf.b(c, eqVar);
                bdfVar.d(c, 1);
                return;
            case 17:
                n(obj, obj2);
                return;
            default:
                jpf jpfVar = (jpf) this.b;
                String str = (String) this.c;
                prh prhVar = (prh) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                t2h.j("Not connected to device", jpfVar.G == 2);
                khf khfVar = (khf) prhVar.k();
                Parcel R = khfVar.R();
                R.writeString(str);
                khfVar.W(R, 5);
                synchronized (jpfVar.t) {
                    if (jpfVar.q != null) {
                        taskCompletionSource.setException(bxf.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        jpfVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // ha4
    public final /* bridge */ /* synthetic */ ha4 c(Class cls, f68 f68Var) {
        ((HashMap) this.b).put(cls, f68Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override // iqb
    public final boolean d() {
        return false;
    }

    @Override // pu3
    public final void e(String str, String str2) {
        xse xseVar = (xse) this.c;
        qu3 qu3Var = (qu3) this.b;
        if (qu3Var != null && qu3Var == xseVar.K) {
            if (!str.isEmpty()) {
                xseVar.y(qu3Var, str);
            }
            lk4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            xseVar.h(false);
            return;
        }
        if (!xseVar.Q) {
            if (qu3Var == xseVar.f) {
                xseVar.e(str, str2);
                return;
            }
            return;
        }
        if (qu3Var == xseVar.b0) {
            xseVar.b0 = null;
            if (!str.isEmpty()) {
                xseVar.y(qu3Var, str);
            }
            xseVar.c();
            lk4.b("VoiceLive: field: final words in (" + xseVar.S.size() + " words)");
            xseVar.r();
            return;
        }
        if (qu3Var != xseVar.f) {
            return;
        }
        lk4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            xseVar.y(qu3Var, str);
        }
        xseVar.f = null;
        if (o9h.a == xseVar) {
            o9h.a = null;
        }
        xseVar.d = null;
        xseVar.e = null;
        xseVar.c();
        xseVar.r();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // zf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e0(float f, int i) {
        boolean z;
        p8f p8fVar = (p8f) this.c;
        boolean z2 = true;
        if ((p8fVar.c() == 0.0f && p8fVar.s == 2) || p8fVar.s == 3) {
            p8fVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = p8fVar.x;
            int i3 = p8fVar.w;
            if (i2 != i3) {
                p8fVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                p8fVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        p8fVar.a();
    }

    @Override // pu3
    public final void f(String[] strArr, float[] fArr, int i) {
        qu3 qu3Var = (qu3) this.b;
        xse xseVar = (xse) this.c;
        if (qu3Var == xseVar.f) {
            String[] d = mt3.d(strArr, fArr, i);
            xseVar.P = d;
            ate ateVar = xseVar.h;
            if (ateVar != null) {
                ateVar.setDetected(d);
            }
            mse mseVar = xseVar.R;
            if (mseVar != null) {
                mseVar.setDetected(xseVar.P);
            }
        }
    }

    @Override // pu3
    public final void g(float f) {
        qu3 qu3Var = (qu3) this.b;
        xse xseVar = (xse) this.c;
        if (qu3Var == xseVar.f) {
            xseVar.g(f);
        }
    }

    @Override // off
    public final void h(Bitmap bitmap) {
        y4b y4bVar = (y4b) this.b;
        y4bVar.c = bitmap;
        hfh hfhVar = (hfh) this.c;
        hfhVar.l = y4bVar;
        hfhVar.b();
    }

    @Override // pu3
    public final void i(String str) {
        ((xse) this.c).q((qu3) this.b, str, -1);
    }

    @Override // pu3
    public final void j(int i, String str) {
        ((xse) this.c).q((qu3) this.b, str, i);
    }

    @Override // iqb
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

    @Override // rjf
    public final void l(String str, long j, long j2, long j3) {
        rjf rjfVar = (rjf) this.b;
        if (rjfVar != null) {
            rjfVar.l(str, j, j2, j3);
        }
    }

    @Override // pu3
    public final void m(String str) {
        qu3 qu3Var = (qu3) this.b;
        xse xseVar = (xse) this.c;
        if (qu3Var == xseVar.f) {
            xseVar.m(str);
        }
    }

    @Override // iqb
    public final Closeable o(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        jg1 jg1Var;
        zmf zmfVar = (zmf) this.b;
        jg1 jg1Var2 = (jg1) this.c;
        z87 z87Var = zmfVar.b;
        jr6 jr6Var = zmf.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            jr6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(jr6Var.a, jr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(jg1Var2.y)));
                boolean z3 = !z && jg1Var2.y;
                if (z87Var != null || (jg1Var = zmfVar.c) == null) {
                }
                boolean z4 = jg1Var.w;
                boolean z5 = jg1Var.s;
                a97 a97Var = new a97();
                if (Build.VERSION.SDK_INT >= 30) {
                    a97Var.b = z3;
                    a97Var.d = z4;
                    a97Var.c = z5;
                }
                z87.i(new b97(a97Var));
                Log.i(jr6Var.a, jr6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(zmfVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    hof hofVar = zmfVar.e;
                    t2h.h(hofVar);
                    gmf gmfVar = new gmf(hofVar);
                    z87.b();
                    z87.c().f = gmfVar;
                    nfh.a(pbh.f0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(jr6Var.a, jr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(jg1Var2.y)));
        if (z) {
        }
        if (z87Var != null) {
        }
    }

    @Override // nxb
    public final /* synthetic */ dxb p(int i, int i2, byte[] bArr) {
        return uwb.d(this, bArr, i2);
    }

    public final void q(qo9 qo9Var, bh9 bh9Var) {
        pu puVar = (pu) this.b;
        hme hmeVar = (hme) puVar.get(qo9Var);
        if (hmeVar == null) {
            hmeVar = hme.a();
            puVar.put(qo9Var, hmeVar);
        }
        hmeVar.c = bh9Var;
        hmeVar.a |= 8;
    }

    public final void r(pe3 pe3Var) {
        synchronized (pe3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new mke(this, pe3Var, (byte) 1));
        }
    }

    public final String s(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((bzb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? dzb.k(str, (Attributes) this.c) : str2;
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
            double[] dArr = dzb.a;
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
        q6a q6aVar = (q6a) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : q6aVar.d(bundle).onSuccessTask(cv3.d, wte.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(d5f.b(r11, r6)) == false) goto L58;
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
    @Override // nxb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(byte[] bArr, int i, int i2, mxb mxbVar, ey2 ey2Var) {
        f5f f5fVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        m7b m7bVar = this;
        td8 td8Var = (td8) m7bVar.b;
        td8Var.L(i + i2, bArr);
        td8Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            m5f.d(td8Var);
            while (!TextUtils.isEmpty(td8Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = td8Var.b;
                        String n = td8Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        td8Var.N(i5);
                        if (c2 == 0) {
                            ryg.b(new sg8(arrayList2), mxbVar, ey2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(td8Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    no6.j("A style block was found after the first cue.");
                                    return;
                                }
                                td8Var.n(StandardCharsets.UTF_8);
                                d5f d5fVar = (d5f) m7bVar.c;
                                td8 td8Var2 = d5fVar.a;
                                StringBuilder sb2 = d5fVar.b;
                                sb2.setLength(0);
                                int i6 = td8Var.b;
                                while (!TextUtils.isEmpty(td8Var.n(StandardCharsets.UTF_8))) {
                                }
                                td8Var2.L(td8Var.b, td8Var.a);
                                td8Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    d5f.c(td8Var2);
                                    if (td8Var2.a() >= 5 && "::cue".equals(td8Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = td8Var2.b;
                                        String b = d5f.b(td8Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                td8Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = td8Var2.b;
                                                int i9 = td8Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) td8Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = td8Var2.y((i8 - 1) - td8Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(d5f.b(td8Var2, sb2))) {
                                                e5f e5fVar = new e5f();
                                                e5fVar.a = "";
                                                e5fVar.b = "";
                                                e5fVar.c = Collections.EMPTY_SET;
                                                e5fVar.d = "";
                                                e5fVar.e = str2;
                                                e5fVar.g = z;
                                                e5fVar.i = z;
                                                e5fVar.j = i4;
                                                e5fVar.k = i4;
                                                e5fVar.l = i4;
                                                e5fVar.m = i4;
                                                e5fVar.n = i4;
                                                e5fVar.p = i4;
                                                e5fVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = d5f.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            e5fVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = ufe.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        e5fVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        e5fVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        e5fVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        v2h.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        e5fVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = td8Var2.b;
                                                    str5 = d5f.b(td8Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        td8Var2.N(i11);
                                                        d5f.c(td8Var2);
                                                        String a = d5f.a(td8Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(d5f.b(td8Var2, sb2))) {
                                                            d5f.c(td8Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = td8Var2.b;
                                                                    String b2 = d5f.b(td8Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        td8Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = td8Var2.b;
                                                                String b3 = d5f.b(td8Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        td8Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    e5fVar.f = lq2.a(sb, true);
                                                                    e5fVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        e5fVar.h = lq2.a(sb, true);
                                                                        e5fVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                e5fVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                e5fVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            e5fVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                e5fVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            e5fVar.e = jyf.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    e5fVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = d5f.d.matcher(jyf.c(sb));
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
                                                                                            e5fVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            e5fVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            e5fVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            ujd.a();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    e5fVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    flf.g("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            e5fVar.l = 1;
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
                                                    arrayList3.add(e5fVar);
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
                                Pattern pattern = k5f.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = td8Var.n(charset);
                                if (n2 == null) {
                                    f5fVar = null;
                                } else {
                                    Pattern pattern2 = k5f.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        f5fVar = k5f.d(null, matcher3, td8Var, arrayList);
                                    } else {
                                        f5fVar = null;
                                        String n3 = td8Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                f5fVar = k5f.d(n2.trim(), matcher4, td8Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (f5fVar != null) {
                                    arrayList2.add(f5fVar);
                                }
                            }
                            m7bVar = this;
                        }
                    }
                }
            }
        } catch (wd8 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean v() {
        bwe bweVar = (bwe) this.c;
        return bweVar.U0 > 0.0f || bweVar.C0();
    }

    @Override // nxb
    public final int w() {
        return 1;
    }

    @Override // rjf
    public final void x(String str, long j, int i, d7f d7fVar, long j2, long j3) {
        ((kjf) this.c).g = null;
        rjf rjfVar = (rjf) this.b;
        if (rjfVar != null) {
            rjfVar.x(str, j, i, d7fVar, j2, j3);
        }
    }

    public final bh9 z(qo9 qo9Var, int i) {
        hme hmeVar;
        bh9 bh9Var;
        pu puVar = (pu) this.b;
        int d = puVar.d(qo9Var);
        if (d >= 0 && (hmeVar = (hme) puVar.i(d)) != null) {
            int i2 = hmeVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                hmeVar.a = i3;
                if (i == 4) {
                    bh9Var = hmeVar.b;
                } else if (i == 8) {
                    bh9Var = hmeVar.c;
                } else {
                    no6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    puVar.g(d);
                    hmeVar.a = 0;
                    hmeVar.b = null;
                    hmeVar.c = null;
                    hme.d.x0(hmeVar);
                }
                return bh9Var;
            }
        }
        return null;
    }

    @Override // nxb
    public final void reset() {
    }

    @Override // kfa
    public final void b(lvd lvdVar, nf4 nf4Var, j9e j9eVar) {
    }

    public /* synthetic */ m7b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ m7b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public m7b(Context context) {
        this.a = (byte) 28;
        this.c = new AtomicLong(-1L);
        this.b = new zi4(context, zi4.o, new nmd("mlkit:vision"), tb5.c);
    }

    public m7b(Context context, qvg qvgVar) {
        this.a = (byte) 20;
        g61 g61Var = new g61((byte) 14);
        try {
            g8e.b(context);
            g61Var.c = g8e.a().c(m81.e).a("PLAY_BILLING_LIBRARY", new ka4("proto"), new kpe());
        } catch (Throwable unused) {
            g61Var.b = true;
        }
        this.c = g61Var;
        this.b = qvgVar;
    }

    public m7b(IBinder iBinder) {
        this.a = (byte) 27;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new qxf(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public m7b(ymf ymfVar) {
        this.a = (byte) 25;
        this.c = new u2h();
        this.b = ymfVar;
        nch.H1();
    }

    public m7b(wb5 wb5Var) {
        this.a = (byte) 12;
        this.b = new SparseIntArray();
        t2h.h(wb5Var);
        this.c = wb5Var;
    }

    public /* synthetic */ m7b(byte b, boolean z) {
        this.a = b;
    }

    public m7b(qr8 qr8Var) {
        this.a = (byte) 0;
        ym1 ym1Var = ym1.f;
        this.c = qr8Var;
        this.b = ym1Var;
    }

    public m7b(Handler handler, oke okeVar) {
        this.a = (byte) 5;
        if (okeVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = okeVar;
    }

    public m7b(xse xseVar) {
        this.a = (byte) 7;
        this.c = xseVar;
    }

    public m7b(h9e h9eVar) {
        this.a = (byte) 4;
        this.c = h9eVar;
        this.b = new wg1(4, new byte[4]);
    }

    public m7b(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 3;
        this.c = attributes;
        String k = dzb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new bzb(k));
            return;
        }
        String k2 = dzb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                bzb bzbVar = (bzb) hashMap.get(str.trim());
                if (bzbVar != null) {
                    ((ArrayList) this.b).add(bzbVar);
                }
            }
        }
    }
}
