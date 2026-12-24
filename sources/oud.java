// default package

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class oud implements ec5, fc5 {
    public final yb5 b;
    public final iq c;
    public final s8b d;
    public final int i;
    public final cvd j;
    public boolean k;
    public final /* synthetic */ hc5 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public vx2 m = null;
    public int n = 0;

    public oud(hc5 hc5Var, bc5 bc5Var) {
        this.o = hc5Var;
        Looper looper = hc5Var.y.getLooper();
        bb7 a = bc5Var.a();
        tu tuVar = (tu) a.b;
        String str = (String) a.c;
        String str2 = (String) a.d;
        v3b v3bVar = v3b.a;
        am4 am4Var = new am4(tuVar, null, str, str2, v3bVar);
        yb5 a2 = bc5Var.d.a.a(bc5Var.a, looper, am4Var, bc5Var.e, this, this);
        x00 x00Var = bc5Var.c;
        if (x00Var == null || !(a2 instanceof dj0)) {
            String str3 = bc5Var.b;
            if (str3 != null && (a2 instanceof dj0)) {
                a2.x = str3;
            }
        } else {
            a2.y = x00Var;
        }
        this.b = a2;
        this.c = bc5Var.f;
        this.d = new s8b((byte) 11);
        this.i = bc5Var.h;
        if (!a2.w()) {
            this.j = null;
            return;
        }
        Context context = hc5Var.e;
        rq9 rq9Var = hc5Var.y;
        bb7 a3 = bc5Var.a();
        this.j = new cvd(context, rq9Var, new am4((tu) a3.b, null, (String) a3.c, (String) a3.d, v3bVar));
    }

    public final void a() {
        yb5 yb5Var = this.b;
        hc5 hc5Var = this.o;
        zkf.d(hc5Var.y);
        this.m = null;
        i(vx2.f);
        if (this.k) {
            rq9 rq9Var = hc5Var.y;
            iq iqVar = this.c;
            rq9Var.removeMessages(11, iqVar);
            hc5Var.y.removeMessages(9, iqVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            bvd bvdVar = ((avd) it.next()).a;
            if (j(bvdVar.b) != null) {
                it.remove();
            } else {
                try {
                    bvdVar.e.a.accept(yb5Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    yb5Var.d("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e) {
                    e = e;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e2) {
                    e = e2;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        d();
        h();
    }

    public final void b(int i) {
        zkf.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        s8b s8bVar = this.d;
        s8bVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        s8bVar.I(new Status(20, sb.toString(), null, null), true);
        iq iqVar = this.c;
        hc5 hc5Var = this.o;
        rq9 rq9Var = hc5Var.y;
        rq9Var.sendMessageDelayed(Message.obtain(rq9Var, 9, iqVar), 5000L);
        rq9 rq9Var2 = hc5Var.y;
        rq9Var2.sendMessageDelayed(Message.obtain(rq9Var2, 11, iqVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) hc5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((avd) it.next()).getClass();
        }
    }

    public final boolean c(vx2 vx2Var) {
        synchronized (hc5.K) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            rvd rvdVar = (rvd) arrayList.get(i);
            if (!this.b.q()) {
                return;
            }
            if (e(rvdVar)) {
                linkedList.remove(rvdVar);
            }
        }
    }

    public final boolean e(rvd rvdVar) {
        if (!(rvdVar instanceof wud)) {
            s8b s8bVar = this.d;
            yb5 yb5Var = this.b;
            rvdVar.c(s8bVar, yb5Var.w());
            try {
                rvdVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                yb5Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        wud wudVar = (wud) rvdVar;
        pg4 j = j(wudVar.f(this));
        if (j == null) {
            s8b s8bVar2 = this.d;
            yb5 yb5Var2 = this.b;
            rvdVar.c(s8bVar2, yb5Var2.w());
            try {
                rvdVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                yb5Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        yz6.v(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        hc5 hc5Var = this.o;
        if (!hc5Var.H || !wudVar.g(this)) {
            wudVar.b(new ovc(j));
            return true;
        }
        int h = wudVar.h(this);
        pud pudVar = new pud(this.c, j);
        ArrayList arrayList = this.l;
        int indexOf = arrayList.indexOf(pudVar);
        if (indexOf >= 0) {
            pud pudVar2 = (pud) arrayList.get(indexOf);
            hc5Var.y.removeMessages(15, pudVar2);
            hc5Var.y.sendMessageDelayed(Message.obtain(hc5Var.y, 15, pudVar2), 5000L);
            return false;
        }
        arrayList.add(pudVar);
        hc5Var.y.sendMessageDelayed(Message.obtain(hc5Var.y, 15, pudVar), 5000L);
        hc5Var.y.sendMessageDelayed(Message.obtain(hc5Var.y, 16, pudVar), 120000L);
        vx2 vx2Var = new vx2(1, 2, null, null, Integer.valueOf(h));
        if (c(vx2Var)) {
            String str2 = j.a;
            long b2 = j.b();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(b2).length());
            j19.A("A dialog should be displayed for missing feature: ", str2, ", version: ", sb2);
            sb2.append(b2);
            Log.w("GoogleApiManager", sb2.toString());
            return false;
        }
        if (!hc5Var.g(vx2Var, this.i)) {
            return false;
        }
        String str3 = j.a;
        long b3 = j.b();
        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(b3).length());
        j19.A("Notification displayed for missing feature: ", str3, ", version: ", sb3);
        sb3.append(b3);
        Log.w("GoogleApiManager", sb3.toString());
        return false;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        zkf.d(this.o.y);
        if ((status == null) == (runtimeException == null)) {
            wo6.j("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            rvd rvdVar = (rvd) it.next();
            if (!z || rvdVar.a == 2) {
                if (status != null) {
                    rvdVar.a(status);
                } else {
                    rvdVar.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        zkf.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        hc5 hc5Var = this.o;
        rq9 rq9Var = hc5Var.y;
        iq iqVar = this.c;
        rq9Var.removeMessages(12, iqVar);
        rq9 rq9Var2 = hc5Var.y;
        rq9Var2.sendMessageDelayed(rq9Var2.obtainMessage(12, iqVar), hc5Var.a);
    }

    public final void i(vx2 vx2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            w5c.o();
            return;
        }
        if (tjf.a(vx2Var, vx2.f)) {
            yb5 yb5Var = this.b;
            if (!yb5Var.q() || yb5Var.g == null) {
                jr4.h("Failed to connect when checking package");
                return;
            }
        }
        throw null;
    }

    public final pg4 j(pg4[] pg4VarArr) {
        if (pg4VarArr != null && pg4VarArr.length != 0) {
            lff lffVar = this.b.B;
            pg4[] pg4VarArr2 = lffVar == null ? null : lffVar.b;
            if (pg4VarArr2 == null) {
                pg4VarArr2 = new pg4[0];
            }
            ru ruVar = new ru(pg4VarArr2.length);
            for (pg4 pg4Var : pg4VarArr2) {
                ruVar.put(pg4Var.a, Long.valueOf(pg4Var.b()));
            }
            for (pg4 pg4Var2 : pg4VarArr) {
                Long l = (Long) ruVar.get(pg4Var2.a);
                if (l == null || l.longValue() < pg4Var2.b()) {
                    return pg4Var2;
                }
            }
        }
        return null;
    }

    public final void k(vx2 vx2Var) {
        zkf.d(this.o.y);
        yb5 yb5Var = this.b;
        String name = yb5Var.getClass().getName();
        String valueOf = String.valueOf(vx2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        yb5Var.d(sb.toString());
        l(vx2Var, null);
    }

    public final void l(vx2 vx2Var, RuntimeException runtimeException) {
        t3b t3bVar;
        hc5 hc5Var = this.o;
        zkf.d(hc5Var.y);
        cvd cvdVar = this.j;
        if (cvdVar != null && (t3bVar = cvdVar.j) != null) {
            t3bVar.c();
        }
        zkf.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) hc5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(vx2Var);
        if ((this.b instanceof ewd) && vx2Var.b != 24) {
            hc5Var.b = true;
            rq9 rq9Var = hc5Var.y;
            rq9Var.sendMessageDelayed(rq9Var.obtainMessage(19), 300000L);
        }
        int i = vx2Var.b;
        if (i == 4) {
            g(hc5.J);
            return;
        }
        if (i == 25) {
            g(hc5.d(this.c, vx2Var));
            return;
        }
        LinkedList linkedList = this.a;
        if (linkedList.isEmpty()) {
            this.m = vx2Var;
            return;
        }
        if (runtimeException != null) {
            zkf.d(hc5Var.y);
            f(null, runtimeException, false);
            return;
        }
        boolean z = hc5Var.H;
        iq iqVar = this.c;
        if (!z) {
            g(hc5.d(iqVar, vx2Var));
            return;
        }
        f(hc5.d(iqVar, vx2Var), null, true);
        if (linkedList.isEmpty() || c(vx2Var) || hc5Var.g(vx2Var, this.i)) {
            return;
        }
        if (vx2Var.b == 18) {
            this.k = true;
        }
        if (!this.k) {
            g(hc5.d(iqVar, vx2Var));
        } else {
            rq9 rq9Var2 = hc5Var.y;
            rq9Var2.sendMessageDelayed(Message.obtain(rq9Var2, 9, iqVar), 5000L);
        }
    }

    public final void m(rvd rvdVar) {
        zkf.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(rvdVar)) {
                h();
                return;
            } else {
                linkedList.add(rvdVar);
                return;
            }
        }
        linkedList.add(rvdVar);
        vx2 vx2Var = this.m;
        if (vx2Var == null || !vx2Var.b()) {
            o();
        } else {
            l(this.m, null);
        }
    }

    public final void n() {
        hc5 hc5Var = this.o;
        zkf.d(hc5Var.y);
        Status status = hc5.I;
        g(status);
        this.d.I(status, false);
        for (el6 el6Var : (el6[]) this.f.keySet().toArray(new el6[0])) {
            m(new mvd(el6Var, new TaskCompletionSource()));
        }
        i(new vx2(4, null, null));
        if (this.b.q()) {
            hc5Var.y.post(new l3b((Object) new tld((Object) this, (byte) 1), (byte) 23));
        }
    }

    public final void o() {
        hc5 hc5Var = this.o;
        zkf.d(hc5Var.y);
        yb5 yb5Var = this.b;
        if (yb5Var.q() || yb5Var.r()) {
            return;
        }
        try {
            int G = hc5Var.h.G(hc5Var.e, yb5Var);
            if (G != 0) {
                vx2 vx2Var = new vx2(G, null, null);
                String name = yb5Var.getClass().getName();
                String vx2Var2 = vx2Var.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + vx2Var2.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(vx2Var2);
                Log.w("GoogleApiManager", sb.toString());
                l(vx2Var, null);
                return;
            }
            qud qudVar = new qud(hc5Var, yb5Var, this.c);
            if (yb5Var.w()) {
                cvd cvdVar = this.j;
                zkf.h(cvdVar);
                t3b t3bVar = cvdVar.j;
                if (t3bVar != null) {
                    t3bVar.c();
                }
                am4 am4Var = cvdVar.i;
                am4Var.h = Integer.valueOf(System.identityHashCode(cvdVar));
                n46 n46Var = cvdVar.e;
                Context context = cvdVar.c;
                rq9 rq9Var = cvdVar.d;
                cvdVar.j = (t3b) n46Var.a(context, rq9Var.getLooper(), am4Var, (v3b) am4Var.f, cvdVar, cvdVar);
                cvdVar.k = qudVar;
                Set set = cvdVar.f;
                if (set == null || set.isEmpty()) {
                    rq9Var.post(new l3b(cvdVar));
                } else {
                    t3b t3bVar2 = cvdVar.j;
                    t3bVar2.getClass();
                    t3bVar2.a(new cj0(t3bVar2));
                }
            }
            try {
                yb5Var.a(qudVar);
            } catch (SecurityException e) {
                l(new vx2(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            l(new vx2(10, null, null), e2);
        }
    }

    @Override // ec5
    public final void onConnected(Bundle bundle) {
        hc5 hc5Var = this.o;
        if (Looper.myLooper() == hc5Var.y.getLooper()) {
            a();
        } else {
            hc5Var.y.post(new l3b((Object) this, (byte) 22));
        }
    }

    @Override // fc5
    public final void onConnectionFailed(vx2 vx2Var) {
        l(vx2Var, null);
    }

    @Override // ec5
    public final void onConnectionSuspended(int i) {
        hc5 hc5Var = this.o;
        if (Looper.myLooper() == hc5Var.y.getLooper()) {
            b(i);
        } else {
            hc5Var.y.post(new bi0(this, i, (byte) 5));
        }
    }
}
