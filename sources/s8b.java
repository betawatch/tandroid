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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s8b implements orb, qga, wu3, azb, hg4, ir9, z1e, oa4, OnCompleteListener, ube, wxd, Continuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public s8b(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new ye8();
                this.c = new mnd();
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
                this.c = new mv6();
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
        f5b f5bVar;
        wee weeVar;
        f5b f5bVar2;
        pg4 pg4Var;
        tz tzVar = (tz) this.b;
        LocationRequest locationRequest = (LocationRequest) this.c;
        ige igeVar = (ige) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        igeVar.getClass();
        gl6 k = tzVar.k();
        el6 el6Var = k.b;
        el6Var.getClass();
        lff lffVar = igeVar.B;
        pg4[] pg4VarArr = lffVar == null ? null : lffVar.b;
        if (pg4VarArr != null) {
            int length = pg4VarArr.length;
            ?? r11 = 0;
            while (true) {
                if (r11 >= length) {
                    pg4Var = null;
                    break;
                }
                pg4Var = pg4VarArr[r11];
                if ("location_updates_with_callback".equals(pg4Var.a)) {
                    break;
                } else {
                    r11++;
                }
            }
            if (pg4Var != null && pg4Var.b() >= 1) {
                z = true;
                f5bVar = igeVar.G;
                synchronized (f5bVar) {
                    try {
                        try {
                            wee weeVar2 = (wee) igeVar.G.get(el6Var);
                            if (weeVar2 == null || z) {
                                weeVar = new wee(tzVar);
                                igeVar.G.put(el6Var, weeVar);
                            } else {
                                weeVar2.U(k);
                                weeVar = weeVar2;
                                weeVar2 = null;
                            }
                            int identityHashCode = System.identityHashCode(el6Var.a);
                            String str = el6Var.b;
                            StringBuilder sb = new StringBuilder(str.length() + 1 + String.valueOf(identityHashCode).length());
                            sb.append(str);
                            sb.append("@");
                            sb.append(identityHashCode);
                            String sb2 = sb.toString();
                            if (z) {
                                mvf mvfVar = (mvf) igeVar.k();
                                if (weeVar2 == null) {
                                    weeVar2 = null;
                                }
                                sce sceVar = new sce(null, taskCompletionSource);
                                Parcel R = mvfVar.R();
                                int i = i9e.a;
                                R.writeInt(1);
                                int r = umf.r(R, 20293);
                                umf.q(R, 1, 4);
                                R.writeInt(2);
                                umf.f(R, 2, weeVar2);
                                umf.f(R, 3, weeVar);
                                umf.l(R, 6, sb2);
                                umf.s(R, r);
                                R.writeInt(1);
                                locationRequest.writeToParcel(R, 0);
                                i9e.c(R, sceVar);
                                mvfVar.V(R, 88);
                                f5bVar2 = f5bVar;
                            } else {
                                mvf mvfVar2 = (mvf) igeVar.k();
                                int i2 = locationRequest.a;
                                f5bVar2 = f5bVar;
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
                                tfe tfeVar = locationRequest.I;
                                String str3 = Build.VERSION.SDK_INT < 30 ? null : str2;
                                if (j2 == -1) {
                                    j2 = j;
                                } else if (i2 != 105) {
                                    j2 = Math.min(j2, j);
                                }
                                ahe aheVar = new ahe(new LocationRequest(i2, j, j2, Math.max(j3, j), Long.MAX_VALUE, j4, i3, f, z2, j5 == -1 ? j : j5, i4, i5, str3, z3, new WorkSource(workSource), tfeVar), null, false, false, null, false, false, null, Long.MAX_VALUE);
                                ode odeVar = new ode(taskCompletionSource, weeVar);
                                int i6 = wee.c;
                                IInterface queryLocalInterface = weeVar.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
                                IInterface xzfVar = queryLocalInterface instanceof n3g ? (n3g) queryLocalInterface : new xzf(weeVar, "com.google.android.gms.location.ILocationCallback", (byte) 5);
                                IInterface queryLocalInterface2 = odeVar.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
                                IInterface kafVar = queryLocalInterface2 instanceof ukf ? (ukf) queryLocalInterface2 : new kaf(odeVar, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 5);
                                Parcel R2 = mvfVar2.R();
                                int i7 = i9e.a;
                                R2.writeInt(1);
                                int r2 = umf.r(R2, 20293);
                                umf.q(R2, 1, 4);
                                R2.writeInt(1);
                                umf.k(R2, 2, aheVar, 0);
                                umf.f(R2, 5, xzfVar.asBinder());
                                umf.f(R2, 6, kafVar.asBinder());
                                umf.l(R2, 8, sb2);
                                umf.s(R2, r2);
                                mvfVar2.V(R2, 59);
                            }
                            return;
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = f5bVar;
                        throw th;
                    }
                }
            }
        }
        z = false;
        f5bVar = igeVar.G;
        synchronized (f5bVar) {
        }
    }

    public static s8b z(char c) {
        return new s8b(new zp8(new in1(c, (byte) 0), (byte) 22));
    }

    public final gi9 A(vp9 vp9Var, int i) {
        q4d q4dVar;
        gi9 gi9Var;
        ru ruVar = (ru) this.b;
        int d = ruVar.d(vp9Var);
        if (d >= 0 && (q4dVar = (q4d) ruVar.i(d)) != null) {
            int i2 = q4dVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                q4dVar.a = i3;
                if (i == 4) {
                    gi9Var = q4dVar.b;
                } else if (i == 8) {
                    gi9Var = q4dVar.c;
                } else {
                    wo6.j("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ruVar.g(d);
                    q4dVar.a = 0;
                    q4dVar.b = null;
                    q4dVar.c = null;
                    q4d.d.x0(q4dVar);
                }
                return gi9Var;
            }
        }
        return null;
    }

    public final void B(vp9 vp9Var) {
        q4d q4dVar = (q4d) ((ru) this.b).get(vp9Var);
        if (q4dVar == null) {
            return;
        }
        q4dVar.a &= -2;
    }

    public final void C(vp9 vp9Var) {
        ru ruVar = (ru) this.b;
        mv6 mv6Var = (mv6) this.c;
        int m = mv6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            }
            if (vp9Var == mv6Var.n(m)) {
                Object[] objArr = mv6Var.c;
                Object obj = objArr[m];
                Object obj2 = k3e.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    mv6Var.a = true;
                }
            } else {
                m--;
            }
        }
        q4d q4dVar = (q4d) ruVar.get(vp9Var);
        if (q4dVar != null) {
            ruVar.remove(vp9Var);
            q4dVar.a = 0;
            q4dVar.b = null;
            q4dVar.c = null;
            q4d.d.x0(q4dVar);
        }
    }

    public final void D(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new wya((Object) this, obj, SystemClock.elapsedRealtime(), (byte) 19));
        }
    }

    public final List E(CharSequence charSequence) {
        charSequence.getClass();
        r8b r8bVar = new r8b((zp8) this.c, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (r8bVar.hasNext()) {
            arrayList.add((String) r8bVar.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    public final void F(l3d l3dVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new fxc(this, l3dVar, (byte) 18));
        }
    }

    public final int G(Context context, yb5 yb5Var) {
        zkf.h(context);
        zkf.h(yb5Var);
        int i = 0;
        if (!yb5Var.v()) {
            return 0;
        }
        int i2 = yb5Var.i();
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
                i = ((dc5) this.c).c(context, i2);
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

    public final void J(t9f t9fVar) {
        try {
            Q(t9fVar, (zdf) this.b);
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(t9f t9fVar, int i, long j) {
        try {
            odf odfVar = (odf) ((zdf) this.b).g();
            odfVar.b();
            zdf.p((zdf) odfVar.b, i);
            zdf zdfVar = (zdf) odfVar.a();
            this.b = zdfVar;
            if (j != 0) {
                odf odfVar2 = (odf) zdfVar.g();
                odfVar2.b();
                zdf.r((zdf) odfVar2.b, j);
                zdfVar = (zdf) odfVar2.a();
            }
            Q(t9fVar, zdfVar);
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(t9f t9fVar, long j, boolean z) {
        try {
            h9f h9fVar = (h9f) t9fVar.g();
            tff tffVar = (tff) t9fVar.o().g();
            tffVar.b();
            tgf.n((tgf) tffVar.b, z);
            h9fVar.b();
            t9f.r((t9f) h9fVar.b, (tgf) tffVar.a());
            t9f t9fVar2 = (t9f) h9fVar.a();
            zdf zdfVar = (zdf) this.b;
            if (j != 0) {
                odf odfVar = (odf) zdfVar.g();
                odfVar.b();
                zdf.r((zdf) odfVar.b, j);
                zdfVar = (zdf) odfVar.a();
            }
            Q(t9fVar2, zdfVar);
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(t9f t9fVar, int i, long j, boolean z) {
        try {
            odf odfVar = (odf) ((zdf) this.b).g();
            odfVar.b();
            zdf.p((zdf) odfVar.b, i);
            this.b = (zdf) odfVar.a();
            h9f h9fVar = (h9f) t9fVar.g();
            tff tffVar = (tff) t9fVar.o().g();
            tffVar.b();
            tgf.n((tgf) tffVar.b, z);
            h9fVar.b();
            t9f.r((t9f) h9fVar.b, (tgf) tffVar.a());
            t9f t9fVar2 = (t9f) h9fVar.a();
            zdf zdfVar = (zdf) this.b;
            if (j != 0) {
                odf odfVar2 = (odf) zdfVar.g();
                odfVar2.b();
                zdf.r((zdf) odfVar2.b, j);
                zdfVar = (zdf) odfVar2.a();
            }
            Q(t9fVar2, zdfVar);
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void N(jcf jcfVar) {
        try {
            zgf t = ihf.t();
            t.c((zdf) this.b);
            t.b();
            ihf.p((ihf) t.b, jcfVar);
            ((n61) this.c).p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void O(nif nifVar) {
        try {
            n61 n61Var = (n61) this.c;
            zgf t = ihf.t();
            t.c((zdf) this.b);
            t.b();
            ihf.r((ihf) t.b, nifVar);
            n61Var.p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void P(cjf cjfVar) {
        if (cjfVar == null) {
            return;
        }
        try {
            zgf t = ihf.t();
            t.c((zdf) this.b);
            t.b();
            ihf.s((ihf) t.b, cjfVar);
            ((n61) this.c).p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void Q(t9f t9fVar, zdf zdfVar) {
        if (t9fVar == null) {
            return;
        }
        try {
            zgf t = ihf.t();
            t.c(zdfVar);
            t.b();
            ihf.n((ihf) t.b, t9fVar);
            ((n61) this.c).p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void R(taf tafVar, zdf zdfVar) {
        try {
            zgf t = ihf.t();
            t.c(zdfVar);
            t.b();
            ihf.o((ihf) t.b, tafVar);
            ((n61) this.c).p((ihf) t.a());
        } catch (Throwable th) {
            o9e.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // qga
    public final void a(ye8 ye8Var) {
        prc prcVar = (prc) this.c;
        SparseArray sparseArray = prcVar.h;
        dh1 dh1Var = (dh1) this.b;
        if (ye8Var.A() != 0 || (ye8Var.A() & 128) == 0) {
            return;
        }
        ye8Var.O(6);
        int a = ye8Var.a() / 4;
        for (int i = 0; i < a; i++) {
            ye8Var.k(0, 4, dh1Var.b);
            dh1Var.l(0);
            int f = dh1Var.f(16);
            dh1Var.n(3);
            if (f == 0) {
                dh1Var.n(13);
            } else {
                int f2 = dh1Var.f(13);
                if (sparseArray.get(f2) == null) {
                    sparseArray.put(f2, new rga(new dy6(prcVar, f2)));
                    prcVar.n++;
                }
            }
        }
        if (prcVar.a != 2) {
            sparseArray.remove(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ir9
    public final void accept(Object obj, Object obj2) {
        Object[] objArr = 0;
        switch (this.a) {
            case 13:
                tvd tvdVar = new tvd((hj4) this.b, (TaskCompletionSource) obj2, objArr == true ? 1 : 0);
                kvd kvdVar = (kvd) ((jwd) obj).k();
                gq gqVar = (gq) this.c;
                Parcel c = kvdVar.c();
                yud.c(c, tvdVar);
                yud.b(c, gqVar);
                kvdVar.d(c, 1);
                return;
            case 17:
                q(obj, obj2);
                return;
            default:
                r7e r7eVar = (r7e) this.b;
                String str = (String) this.c;
                x9g x9gVar = (x9g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                zkf.j("Not connected to device", r7eVar.G == 2);
                szd szdVar = (szd) x9gVar.k();
                Parcel R = szdVar.R();
                R.writeString(str);
                szdVar.W(R, 5);
                synchronized (r7eVar.t) {
                    if (r7eVar.q != null) {
                        taskCompletionSource.setException(efe.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        r7eVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override // oa4
    public final /* bridge */ /* synthetic */ oa4 c(Class cls, y68 y68Var) {
        ((HashMap) this.b).put(cls, y68Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override // orb
    public final boolean d() {
        return false;
    }

    @Override // wu3
    public final void e(String str, String str2) {
        ebd ebdVar = (ebd) this.c;
        xu3 xu3Var = (xu3) this.b;
        if (xu3Var != null && xu3Var == ebdVar.K) {
            if (!str.isEmpty()) {
                ebdVar.y(xu3Var, str);
            }
            tk4.b("VoiceLive: field: sent voice's last words in".concat(str2 != null ? " error=".concat(str2) : ""));
            ebdVar.h(false);
            return;
        }
        if (!ebdVar.Q) {
            if (xu3Var == ebdVar.f) {
                ebdVar.e(str, str2);
                return;
            }
            return;
        }
        if (xu3Var == ebdVar.b0) {
            ebdVar.b0 = null;
            if (!str.isEmpty()) {
                ebdVar.y(xu3Var, str);
            }
            ebdVar.c();
            tk4.b("VoiceLive: field: final words in (" + ebdVar.S.size() + " words)");
            ebdVar.r();
            return;
        }
        if (xu3Var != ebdVar.f) {
            return;
        }
        tk4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
        if (!str.isEmpty()) {
            ebdVar.y(xu3Var, str);
        }
        ebdVar.f = null;
        if (orf.a == ebdVar) {
            orf.a = null;
        }
        ebdVar.d = null;
        ebdVar.e = null;
        ebdVar.c();
        ebdVar.r();
    }

    @Override // wu3
    public final void f(String[] strArr, float[] fArr, int i) {
        xu3 xu3Var = (xu3) this.b;
        ebd ebdVar = (ebd) this.c;
        if (xu3Var == ebdVar.f) {
            String[] d = ut3.d(strArr, fArr, i);
            ebdVar.P = d;
            hbd hbdVar = ebdVar.h;
            if (hbdVar != null) {
                hbdVar.setDetected(d);
            }
            vad vadVar = ebdVar.R;
            if (vadVar != null) {
                vadVar.setDetected(ebdVar.P);
            }
        }
    }

    @Override // wu3
    public final void g(float f) {
        xu3 xu3Var = (xu3) this.b;
        ebd ebdVar = (ebd) this.c;
        if (xu3Var == ebdVar.f) {
            ebdVar.g(f);
        }
    }

    @Override // wxd
    public final void h(Bitmap bitmap) {
        e6b e6bVar = (e6b) this.b;
        e6bVar.c = bitmap;
        qxf qxfVar = (qxf) this.c;
        qxfVar.l = e6bVar;
        qxfVar.b();
    }

    @Override // wu3
    public final void i(String str) {
        ((ebd) this.c).q((xu3) this.b, str, -1);
    }

    @Override // azb
    public final /* synthetic */ pyb j(int i, int i2, byte[] bArr) {
        return xyb.d(this, bArr, i2);
    }

    @Override // wu3
    public final void k(int i, String str) {
        ((ebd) this.c).q((xu3) this.b, str, i);
    }

    @Override // z1e
    public final void l(String str, long j, long j2, long j3) {
        z1e z1eVar = (z1e) this.b;
        if (z1eVar != null) {
            z1eVar.l(str, j, j2, j3);
        }
    }

    @Override // z1e
    public final void m(String str, long j, int i, npd npdVar, long j2, long j3) {
        ((s1e) this.c).g = null;
        z1e z1eVar = (z1e) this.b;
        if (z1eVar != null) {
            z1eVar.m(str, j, i, npdVar, j2, j3);
        }
    }

    @Override // orb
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

    @Override // wu3
    public final void o(String str) {
        xu3 xu3Var = (xu3) this.b;
        ebd ebdVar = (ebd) this.c;
        if (xu3Var == ebdVar.f) {
            ebdVar.o(str);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        boolean z;
        qg1 qg1Var;
        h5e h5eVar = (h5e) this.b;
        qg1 qg1Var2 = (qg1) this.c;
        v97 v97Var = h5eVar.b;
        sr6 sr6Var = h5e.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            boolean z2 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            sr6Var.b("The module-to-client output switcher flag %s", true != z2 ? "not existed" : "existed");
            if (z2) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(sr6Var.a, sr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(qg1Var2.y)));
                boolean z3 = !z && qg1Var2.y;
                if (v97Var != null || (qg1Var = h5eVar.c) == null) {
                }
                boolean z4 = qg1Var.w;
                boolean z5 = qg1Var.s;
                w97 w97Var = new w97();
                if (Build.VERSION.SDK_INT >= 30) {
                    w97Var.b = z3;
                    w97Var.d = z4;
                    w97Var.c = z5;
                }
                v97.i(new x97(w97Var));
                Log.i(sr6Var.a, sr6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(h5eVar.f), Boolean.valueOf(z3), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                if (z4) {
                    p6e p6eVar = h5eVar.e;
                    zkf.h(p6eVar);
                    o4e o4eVar = new o4e(p6eVar);
                    v97.b();
                    v97.c().f = o4eVar;
                    wxf.a(xtf.f0);
                    return;
                }
                return;
            }
        }
        z = true;
        Log.i(sr6Var.a, sr6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(qg1Var2.y)));
        if (z) {
        }
        if (v97Var != null) {
        }
    }

    @Override // orb
    public final Closeable p(MediaExtractor mediaExtractor) {
        mediaExtractor.setDataSource((String) this.b);
        return null;
    }

    public final void r(vp9 vp9Var, gi9 gi9Var) {
        ru ruVar = (ru) this.b;
        q4d q4dVar = (q4d) ruVar.get(vp9Var);
        if (q4dVar == null) {
            q4dVar = q4d.a();
            ruVar.put(vp9Var, q4dVar);
        }
        q4dVar.c = gi9Var;
        q4dVar.a |= 8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x037e, code lost:
    
        r1.addAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0110, code lost:
    
        if (")".equals(mnd.b(r11, r6)) == false) goto L58;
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
    @Override // azb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(byte[] bArr, int i, int i2, zyb zybVar, ny2 ny2Var) {
        ond ondVar;
        String str;
        ?? r0;
        String sb;
        int i3;
        char c;
        s8b s8bVar = this;
        ye8 ye8Var = (ye8) s8bVar.b;
        ye8Var.L(i + i2, bArr);
        ye8Var.N(i);
        ArrayList arrayList = new ArrayList();
        try {
            vnd.d(ye8Var);
            while (!TextUtils.isEmpty(ye8Var.n(StandardCharsets.UTF_8))) {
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
                        i5 = ye8Var.b;
                        String n = ye8Var.n(StandardCharsets.UTF_8);
                        c2 = n == null ? (char) 0 : "STYLE".equals(n) ? (char) 2 : n.startsWith("NOTE") ? (char) 1 : (char) 3;
                    } else {
                        ye8Var.N(i5);
                        if (c2 == 0) {
                            wgf.b(new xh8(arrayList2), zybVar, ny2Var);
                            return;
                        }
                        if (c2 == 1) {
                            while (!TextUtils.isEmpty(ye8Var.n(StandardCharsets.UTF_8))) {
                            }
                        } else {
                            String str2 = null;
                            if (c2 == 2) {
                                if (!arrayList2.isEmpty()) {
                                    wo6.j("A style block was found after the first cue.");
                                    return;
                                }
                                ye8Var.n(StandardCharsets.UTF_8);
                                mnd mndVar = (mnd) s8bVar.c;
                                ye8 ye8Var2 = mndVar.a;
                                StringBuilder sb2 = mndVar.b;
                                sb2.setLength(0);
                                int i6 = ye8Var.b;
                                while (!TextUtils.isEmpty(ye8Var.n(StandardCharsets.UTF_8))) {
                                }
                                ye8Var2.L(ye8Var.b, ye8Var.a);
                                ye8Var2.N(i6);
                                ArrayList arrayList3 = new ArrayList();
                                while (true) {
                                    mnd.c(ye8Var2);
                                    if (ye8Var2.a() >= 5 && "::cue".equals(ye8Var2.y(5, StandardCharsets.UTF_8))) {
                                        int i7 = ye8Var2.b;
                                        String b = mnd.b(ye8Var2, sb2);
                                        if (b != null) {
                                            if ("{".equals(b)) {
                                                ye8Var2.N(i7);
                                                str = "";
                                            } else if ("(".equals(b)) {
                                                int i8 = ye8Var2.b;
                                                int i9 = ye8Var2.c;
                                                boolean z2 = z ? 1 : 0;
                                                while (i8 < i9 && z2 == 0) {
                                                    int i10 = i8 + 1;
                                                    z2 = ((char) ye8Var2.a[i8]) == ')' ? r9 : z ? 1 : 0;
                                                    i8 = i10;
                                                }
                                                str = ye8Var2.y((i8 - 1) - ye8Var2.b, StandardCharsets.UTF_8).trim();
                                            } else {
                                                str = str2;
                                            }
                                            if (str == null && "{".equals(mnd.b(ye8Var2, sb2))) {
                                                nnd nndVar = new nnd();
                                                nndVar.a = "";
                                                nndVar.b = "";
                                                nndVar.c = Collections.EMPTY_SET;
                                                nndVar.d = "";
                                                nndVar.e = str2;
                                                nndVar.g = z;
                                                nndVar.i = z;
                                                nndVar.j = i4;
                                                nndVar.k = i4;
                                                nndVar.l = i4;
                                                nndVar.m = i4;
                                                nndVar.n = i4;
                                                nndVar.p = i4;
                                                nndVar.q = z;
                                                if (!str.isEmpty()) {
                                                    int indexOf = str.indexOf(91);
                                                    if (indexOf != i4) {
                                                        ?? matcher = mnd.c.matcher(str.substring(indexOf));
                                                        if (matcher.matches()) {
                                                            String group = matcher.group(r9);
                                                            group.getClass();
                                                            nndVar.d = group;
                                                        }
                                                        str = str.substring(z ? 1 : 0, indexOf);
                                                    }
                                                    String str3 = ayc.a;
                                                    String[] split = str.split("\\.", i4);
                                                    String str4 = split[z ? 1 : 0];
                                                    int indexOf2 = str4.indexOf(35);
                                                    if (indexOf2 != i4) {
                                                        nndVar.b = str4.substring(z ? 1 : 0, indexOf2);
                                                        nndVar.a = str4.substring(indexOf2 + 1);
                                                    } else {
                                                        nndVar.b = str4;
                                                    }
                                                    if (split.length > r9) {
                                                        int length = split.length;
                                                        alf.f(length <= split.length ? r9 : z ? 1 : 0);
                                                        nndVar.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(split, (int) r9, length)));
                                                    }
                                                }
                                                boolean z3 = z ? 1 : 0;
                                                String str5 = str2;
                                                boolean z4 = r9;
                                                while (z3 == 0) {
                                                    int i11 = ye8Var2.b;
                                                    str5 = mnd.b(ye8Var2, sb2);
                                                    boolean z5 = (str5 == null || "}".equals(str5)) ? z4 : z;
                                                    if (z5 == 0) {
                                                        ye8Var2.N(i11);
                                                        mnd.c(ye8Var2);
                                                        String a = mnd.a(ye8Var2, sb2);
                                                        if (!a.isEmpty() && ":".equals(mnd.b(ye8Var2, sb2))) {
                                                            mnd.c(ye8Var2);
                                                            StringBuilder sb3 = new StringBuilder();
                                                            boolean z6 = false;
                                                            while (true) {
                                                                if (z6) {
                                                                    sb = sb3.toString();
                                                                } else {
                                                                    int i12 = ye8Var2.b;
                                                                    String b2 = mnd.b(ye8Var2, sb2);
                                                                    if (b2 == null) {
                                                                        sb = null;
                                                                    } else if ("}".equals(b2) || ";".equals(b2)) {
                                                                        ye8Var2.N(i12);
                                                                        z6 = true;
                                                                    } else {
                                                                        sb3.append(b2);
                                                                    }
                                                                }
                                                            }
                                                            if (sb != null && !sb.isEmpty()) {
                                                                int i13 = ye8Var2.b;
                                                                String b3 = mnd.b(ye8Var2, sb2);
                                                                if (!";".equals(b3)) {
                                                                    if ("}".equals(b3)) {
                                                                        ye8Var2.N(i13);
                                                                    }
                                                                }
                                                                if ("color".equals(a)) {
                                                                    i3 = 1;
                                                                    nndVar.f = uq2.a(sb, true);
                                                                    nndVar.g = true;
                                                                } else {
                                                                    i3 = 1;
                                                                    if ("background-color".equals(a)) {
                                                                        nndVar.h = uq2.a(sb, true);
                                                                        nndVar.i = true;
                                                                    } else {
                                                                        if ("ruby-position".equals(a)) {
                                                                            if ("over".equals(sb)) {
                                                                                nndVar.p = 1;
                                                                            } else if ("under".equals(sb)) {
                                                                                nndVar.p = 2;
                                                                            }
                                                                        } else if ("text-combine-upright".equals(a)) {
                                                                            nndVar.q = "all".equals(sb) || sb.startsWith("digits");
                                                                        } else if ("text-decoration".equals(a)) {
                                                                            if ("underline".equals(sb)) {
                                                                                i3 = 1;
                                                                                nndVar.k = 1;
                                                                            }
                                                                        } else if ("font-family".equals(a)) {
                                                                            nndVar.e = mge.c(sb);
                                                                        } else if (!"font-weight".equals(a)) {
                                                                            i3 = 1;
                                                                            if ("font-style".equals(a)) {
                                                                                if ("italic".equals(sb)) {
                                                                                    nndVar.m = 1;
                                                                                }
                                                                            } else if ("font-size".equals(a)) {
                                                                                ?? matcher2 = mnd.d.matcher(mge.c(sb));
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
                                                                                            nndVar.n = 3;
                                                                                            break;
                                                                                        case 1:
                                                                                            r0 = 1;
                                                                                            nndVar.n = 2;
                                                                                            break;
                                                                                        case 2:
                                                                                            r0 = 1;
                                                                                            nndVar.n = 1;
                                                                                            break;
                                                                                        default:
                                                                                            w5c.e();
                                                                                            return;
                                                                                    }
                                                                                    String group3 = matcher2.group(r0);
                                                                                    group3.getClass();
                                                                                    nndVar.o = Float.parseFloat(group3);
                                                                                } else {
                                                                                    j3e.g("WebvttCssParser", "Invalid font-size: '" + sb + "'.");
                                                                                }
                                                                            }
                                                                        } else if ("bold".equals(sb)) {
                                                                            i3 = 1;
                                                                            nndVar.l = 1;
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
                                                    arrayList3.add(nndVar);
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
                                Pattern pattern = tnd.a;
                                Charset charset = StandardCharsets.UTF_8;
                                String n2 = ye8Var.n(charset);
                                if (n2 == null) {
                                    ondVar = null;
                                } else {
                                    Pattern pattern2 = tnd.a;
                                    Matcher matcher3 = pattern2.matcher(n2);
                                    if (matcher3.matches()) {
                                        ondVar = tnd.d(null, matcher3, ye8Var, arrayList);
                                    } else {
                                        ondVar = null;
                                        String n3 = ye8Var.n(charset);
                                        if (n3 != null) {
                                            Matcher matcher4 = pattern2.matcher(n3);
                                            if (matcher4.matches()) {
                                                ondVar = tnd.d(n2.trim(), matcher4, ye8Var, arrayList);
                                            }
                                        }
                                    }
                                }
                                if (ondVar != null) {
                                    arrayList2.add(ondVar);
                                }
                            }
                            s8bVar = this;
                        }
                    }
                }
            }
        } catch (bf8 e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // azb
    public final int t() {
        return 1;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        w7a w7aVar = (w7a) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : w7aVar.d(bundle).onSuccessTask(jv3.d, dcd.a);
    }

    public final void u(ye3 ye3Var) {
        synchronized (ye3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new w2d(this, ye3Var, (byte) 1));
        }
    }

    public final String v(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((p0c) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        return str2 == null ? r0c.k(str, (Attributes) this.c) : str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    @Override // hg4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(float f, int i) {
        boolean z;
        zqd zqdVar = (zqd) this.c;
        boolean z2 = true;
        if ((zqdVar.c() == 0.0f && zqdVar.s == 2) || zqdVar.s == 3) {
            zqdVar.s = (byte) 1;
            z = true;
        } else {
            z = false;
        }
        if (f == 1.0f) {
            int i2 = zqdVar.x;
            int i3 = zqdVar.w;
            if (i2 != i3) {
                zqdVar.x = i3;
                if (z2) {
                    ((Runnable) this.b).run();
                }
                zqdVar.a();
            }
        }
        z2 = z;
        if (z2) {
        }
        zqdVar.a();
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        zqd zqdVar = (zqd) this.c;
        zqdVar.c.a(f);
        zqdVar.d.a(f);
        zqdVar.b.a(f);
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
            double[] dArr = r0c.a;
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
        ied iedVar = (ied) this.c;
        return iedVar.U0 > 0.0f || iedVar.C0();
    }

    @Override // azb
    public final void reset() {
    }

    @Override // qga
    public final void b(udc udcVar, vf4 vf4Var, rrc rrcVar) {
    }

    public /* synthetic */ s8b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ s8b(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public s8b(Context context) {
        this.a = (byte) 28;
        this.c = new AtomicLong(-1L);
        this.b = new hj4(context, hj4.o, new r4c("mlkit:vision"), ac5.c);
    }

    public s8b(Context context, zdf zdfVar) {
        this.a = (byte) 20;
        n61 n61Var = new n61((byte) 14);
        try {
            oqc.b(context);
            n61Var.c = oqc.a().c(t81.e).a("PLAY_BILLING_LIBRARY", new ra4("proto"), new s7d());
        } catch (Throwable unused) {
            n61Var.b = true;
        }
        this.c = n61Var;
        this.b = zdfVar;
    }

    public s8b(IBinder iBinder) {
        this.a = (byte) 27;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new zfe(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public s8b(g5e g5eVar) {
        this.a = (byte) 25;
        this.c = new dlf();
        this.b = g5eVar;
        wuf.N1();
    }

    public s8b(dc5 dc5Var) {
        this.a = (byte) 12;
        this.b = new SparseIntArray();
        zkf.h(dc5Var);
        this.c = dc5Var;
    }

    public /* synthetic */ s8b(byte b, boolean z) {
        this.a = b;
    }

    public s8b(zp8 zp8Var) {
        this.a = (byte) 0;
        fn1 fn1Var = fn1.f;
        this.c = zp8Var;
        this.b = fn1Var;
    }

    public s8b(Handler handler, x2d x2dVar) {
        this.a = (byte) 5;
        if (x2dVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = x2dVar;
    }

    public s8b(ebd ebdVar) {
        this.a = (byte) 7;
        this.c = ebdVar;
    }

    public s8b(prc prcVar) {
        this.a = (byte) 4;
        this.c = prcVar;
        this.b = new dh1(4, new byte[4]);
    }

    public s8b(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 3;
        this.c = attributes;
        String k = r0c.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new p0c(k));
            return;
        }
        String k2 = r0c.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                p0c p0cVar = (p0c) hashMap.get(str.trim());
                if (p0cVar != null) {
                    ((ArrayList) this.b).add(p0cVar);
                }
            }
        }
    }
}
