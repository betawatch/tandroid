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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fcf implements xb5, yb5 {
    public final rb5 b;
    public final gq c;
    public final m7b d;
    public final int i;
    public final tcf j;
    public boolean k;
    public final /* synthetic */ ac5 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public mx2 m = null;
    public int n = 0;

    public fcf(ac5 ac5Var, ub5 ub5Var) {
        this.o = ac5Var;
        Looper looper = ac5Var.y.getLooper();
        fa7 a = ub5Var.a();
        ru ruVar = (ru) a.b;
        String str = (String) a.c;
        String str2 = (String) a.d;
        o2b o2bVar = o2b.a;
        sl4 sl4Var = new sl4(ruVar, null, str, str2, o2bVar);
        rb5 a2 = ub5Var.d.a.a(ub5Var.a, looper, sl4Var, ub5Var.e, this, this);
        v00 v00Var = ub5Var.c;
        if (v00Var == null || !(a2 instanceof aj0)) {
            String str3 = ub5Var.b;
            if (str3 != null && (a2 instanceof aj0)) {
                a2.x = str3;
            }
        } else {
            a2.y = v00Var;
        }
        this.b = a2;
        this.c = ub5Var.f;
        this.d = new m7b((byte) 11);
        this.i = ub5Var.h;
        if (!a2.w()) {
            this.j = null;
            return;
        }
        Context context = ac5Var.e;
        mp9 mp9Var = ac5Var.y;
        fa7 a3 = ub5Var.a();
        this.j = new tcf(context, mp9Var, new sl4((ru) a3.b, null, (String) a3.c, (String) a3.d, o2bVar));
    }

    public final void a() {
        rb5 rb5Var = this.b;
        ac5 ac5Var = this.o;
        t2h.d(ac5Var.y);
        this.m = null;
        i(mx2.f);
        if (this.k) {
            mp9 mp9Var = ac5Var.y;
            gq gqVar = this.c;
            mp9Var.removeMessages(11, gqVar);
            ac5Var.y.removeMessages(9, gqVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            scf scfVar = ((rcf) it.next()).a;
            if (j(scfVar.b) != null) {
                it.remove();
            } else {
                try {
                    scfVar.e.a.accept(rb5Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    rb5Var.d("DeadObjectException thrown while calling register listener method.");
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
        t2h.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        m7b m7bVar = this.d;
        m7bVar.getClass();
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
        m7bVar.H(new Status(20, sb.toString(), null, null), true);
        gq gqVar = this.c;
        ac5 ac5Var = this.o;
        mp9 mp9Var = ac5Var.y;
        mp9Var.sendMessageDelayed(Message.obtain(mp9Var, 9, gqVar), 5000L);
        mp9 mp9Var2 = ac5Var.y;
        mp9Var2.sendMessageDelayed(Message.obtain(mp9Var2, 11, gqVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) ac5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((rcf) it.next()).getClass();
        }
    }

    public final boolean c(mx2 mx2Var) {
        synchronized (ac5.K) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            idf idfVar = (idf) arrayList.get(i);
            if (!this.b.q()) {
                return;
            }
            if (e(idfVar)) {
                linkedList.remove(idfVar);
            }
        }
    }

    public final boolean e(idf idfVar) {
        if (!(idfVar instanceof ncf)) {
            m7b m7bVar = this.d;
            rb5 rb5Var = this.b;
            idfVar.c(m7bVar, rb5Var.w());
            try {
                idfVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                rb5Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        ncf ncfVar = (ncf) idfVar;
        hg4 j = j(ncfVar.f(this));
        if (j == null) {
            m7b m7bVar2 = this.d;
            rb5 rb5Var2 = this.b;
            idfVar.c(m7bVar2, rb5Var2.w());
            try {
                idfVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                rb5Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        cz6.w(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        ac5 ac5Var = this.o;
        if (!ac5Var.H || !ncfVar.g(this)) {
            ncfVar.b(new gde(j));
            return true;
        }
        int h = ncfVar.h(this);
        gcf gcfVar = new gcf(this.c, j);
        ArrayList arrayList = this.l;
        int indexOf = arrayList.indexOf(gcfVar);
        if (indexOf >= 0) {
            gcf gcfVar2 = (gcf) arrayList.get(indexOf);
            ac5Var.y.removeMessages(15, gcfVar2);
            ac5Var.y.sendMessageDelayed(Message.obtain(ac5Var.y, 15, gcfVar2), 5000L);
            return false;
        }
        arrayList.add(gcfVar);
        ac5Var.y.sendMessageDelayed(Message.obtain(ac5Var.y, 15, gcfVar), 5000L);
        ac5Var.y.sendMessageDelayed(Message.obtain(ac5Var.y, 16, gcfVar), 120000L);
        mx2 mx2Var = new mx2(1, 2, null, null, Integer.valueOf(h));
        if (c(mx2Var)) {
            String str2 = j.a;
            long b2 = j.b();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(b2).length());
            g09.A("A dialog should be displayed for missing feature: ", str2, ", version: ", sb2);
            sb2.append(b2);
            Log.w("GoogleApiManager", sb2.toString());
            return false;
        }
        if (!ac5Var.g(mx2Var, this.i)) {
            return false;
        }
        String str3 = j.a;
        long b3 = j.b();
        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(b3).length());
        g09.A("Notification displayed for missing feature: ", str3, ", version: ", sb3);
        sb3.append(b3);
        Log.w("GoogleApiManager", sb3.toString());
        return false;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        t2h.d(this.o.y);
        if ((status == null) == (runtimeException == null)) {
            no6.j("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            idf idfVar = (idf) it.next();
            if (!z || idfVar.a == 2) {
                if (status != null) {
                    idfVar.a(status);
                } else {
                    idfVar.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        t2h.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        ac5 ac5Var = this.o;
        mp9 mp9Var = ac5Var.y;
        gq gqVar = this.c;
        mp9Var.removeMessages(12, gqVar);
        mp9 mp9Var2 = ac5Var.y;
        mp9Var2.sendMessageDelayed(mp9Var2.obtainMessage(12, gqVar), ac5Var.a);
    }

    public final void i(mx2 mx2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            mvd.f();
            return;
        }
        if (m1h.a(mx2Var, mx2.f)) {
            rb5 rb5Var = this.b;
            if (!rb5Var.q() || rb5Var.g == null) {
                zq4.h("Failed to connect when checking package");
                return;
            }
        }
        throw null;
    }

    public final hg4 j(hg4[] hg4VarArr) {
        if (hg4VarArr != null && hg4VarArr.length != 0) {
            cxg cxgVar = this.b.B;
            hg4[] hg4VarArr2 = cxgVar == null ? null : cxgVar.b;
            if (hg4VarArr2 == null) {
                hg4VarArr2 = new hg4[0];
            }
            pu puVar = new pu(hg4VarArr2.length);
            for (hg4 hg4Var : hg4VarArr2) {
                puVar.put(hg4Var.a, Long.valueOf(hg4Var.b()));
            }
            for (hg4 hg4Var2 : hg4VarArr) {
                Long l = (Long) puVar.get(hg4Var2.a);
                if (l == null || l.longValue() < hg4Var2.b()) {
                    return hg4Var2;
                }
            }
        }
        return null;
    }

    public final void k(mx2 mx2Var) {
        t2h.d(this.o.y);
        rb5 rb5Var = this.b;
        String name = rb5Var.getClass().getName();
        String valueOf = String.valueOf(mx2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        rb5Var.d(sb.toString());
        l(mx2Var, null);
    }

    public final void l(mx2 mx2Var, RuntimeException runtimeException) {
        m2b m2bVar;
        ac5 ac5Var = this.o;
        t2h.d(ac5Var.y);
        tcf tcfVar = this.j;
        if (tcfVar != null && (m2bVar = tcfVar.j) != null) {
            m2bVar.c();
        }
        t2h.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) ac5Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(mx2Var);
        if ((this.b instanceof vdf) && mx2Var.b != 24) {
            ac5Var.b = true;
            mp9 mp9Var = ac5Var.y;
            mp9Var.sendMessageDelayed(mp9Var.obtainMessage(19), 300000L);
        }
        int i = mx2Var.b;
        if (i == 4) {
            g(ac5.J);
            return;
        }
        if (i == 25) {
            g(ac5.d(this.c, mx2Var));
            return;
        }
        LinkedList linkedList = this.a;
        if (linkedList.isEmpty()) {
            this.m = mx2Var;
            return;
        }
        if (runtimeException != null) {
            t2h.d(ac5Var.y);
            f(null, runtimeException, false);
            return;
        }
        boolean z = ac5Var.H;
        gq gqVar = this.c;
        if (!z) {
            g(ac5.d(gqVar, mx2Var));
            return;
        }
        f(ac5.d(gqVar, mx2Var), null, true);
        if (linkedList.isEmpty() || c(mx2Var) || ac5Var.g(mx2Var, this.i)) {
            return;
        }
        if (mx2Var.b == 18) {
            this.k = true;
        }
        if (!this.k) {
            g(ac5.d(gqVar, mx2Var));
        } else {
            mp9 mp9Var2 = ac5Var.y;
            mp9Var2.sendMessageDelayed(Message.obtain(mp9Var2, 9, gqVar), 5000L);
        }
    }

    public final void m(idf idfVar) {
        t2h.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(idfVar)) {
                h();
                return;
            } else {
                linkedList.add(idfVar);
                return;
            }
        }
        linkedList.add(idfVar);
        mx2 mx2Var = this.m;
        if (mx2Var == null || !mx2Var.b()) {
            o();
        } else {
            l(this.m, null);
        }
    }

    public final void n() {
        ac5 ac5Var = this.o;
        t2h.d(ac5Var.y);
        Status status = ac5.I;
        g(status);
        this.d.H(status, false);
        for (wk6 wk6Var : (wk6[]) this.f.keySet().toArray(new wk6[0])) {
            m(new ddf(wk6Var, new TaskCompletionSource()));
        }
        i(new mx2(4, null, null));
        if (this.b.q()) {
            ac5Var.y.post(new e2b((Object) new d79(this, (byte) 28), (byte) 23));
        }
    }

    public final void o() {
        ac5 ac5Var = this.o;
        t2h.d(ac5Var.y);
        rb5 rb5Var = this.b;
        if (rb5Var.q() || rb5Var.r()) {
            return;
        }
        try {
            int F = ac5Var.h.F(ac5Var.e, rb5Var);
            if (F != 0) {
                mx2 mx2Var = new mx2(F, null, null);
                String name = rb5Var.getClass().getName();
                String mx2Var2 = mx2Var.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + mx2Var2.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(mx2Var2);
                Log.w("GoogleApiManager", sb.toString());
                l(mx2Var, null);
                return;
            }
            hcf hcfVar = new hcf(ac5Var, rb5Var, this.c);
            if (rb5Var.w()) {
                tcf tcfVar = this.j;
                t2h.h(tcfVar);
                m2b m2bVar = tcfVar.j;
                if (m2bVar != null) {
                    m2bVar.c();
                }
                sl4 sl4Var = tcfVar.i;
                sl4Var.h = Integer.valueOf(System.identityHashCode(tcfVar));
                d46 d46Var = tcfVar.e;
                Context context = tcfVar.c;
                mp9 mp9Var = tcfVar.d;
                tcfVar.j = (m2b) d46Var.a(context, mp9Var.getLooper(), sl4Var, (o2b) sl4Var.f, tcfVar, tcfVar);
                tcfVar.k = hcfVar;
                Set set = tcfVar.f;
                if (set == null || set.isEmpty()) {
                    mp9Var.post(new e2b(tcfVar));
                } else {
                    m2b m2bVar2 = tcfVar.j;
                    m2bVar2.getClass();
                    m2bVar2.a(new zi0(m2bVar2));
                }
            }
            try {
                rb5Var.a(hcfVar);
            } catch (SecurityException e) {
                l(new mx2(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            l(new mx2(10, null, null), e2);
        }
    }

    @Override // xb5
    public final void onConnected(Bundle bundle) {
        ac5 ac5Var = this.o;
        if (Looper.myLooper() == ac5Var.y.getLooper()) {
            a();
        } else {
            ac5Var.y.post(new e2b((Object) this, (byte) 22));
        }
    }

    @Override // yb5
    public final void onConnectionFailed(mx2 mx2Var) {
        l(mx2Var, null);
    }

    @Override // xb5
    public final void onConnectionSuspended(int i) {
        ac5 ac5Var = this.o;
        if (Looper.myLooper() == ac5Var.y.getLooper()) {
            b(i);
        } else {
            ac5Var.y.post(new yh0(this, i, (byte) 5));
        }
    }
}
