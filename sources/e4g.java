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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e4g implements w75, x75 {
    public final p75 b;
    public final tp c;
    public final cj9 d;
    public final int i;
    public final s4g j;
    public boolean k;
    public final /* synthetic */ z75 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public vu2 m = null;
    public int n = 0;

    public e4g(z75 z75Var, t75 t75Var) {
        this.o = z75Var;
        Looper looper = z75Var.y.getLooper();
        bl2 a = t75Var.a();
        du duVar = (du) a.b;
        String str = (String) a.c;
        String str2 = (String) a.d;
        psa psaVar = psa.a;
        ai4 ai4Var = new ai4(duVar, null, str, str2, psaVar);
        p75 a2 = t75Var.d.a.a(t75Var.a, looper, ai4Var, t75Var.e, this, this);
        g00 g00Var = t75Var.c;
        if (g00Var == null || !(a2 instanceof hi0)) {
            String str3 = t75Var.b;
            if (str3 != null && (a2 instanceof hi0)) {
                a2.x = str3;
            }
        } else {
            a2.y = g00Var;
        }
        this.b = a2;
        this.c = t75Var.f;
        this.d = new cj9((byte) 18);
        this.i = t75Var.h;
        if (!a2.w()) {
            this.j = null;
            return;
        }
        Context context = z75Var.e;
        gh9 gh9Var = z75Var.y;
        bl2 a3 = t75Var.a();
        this.j = new s4g(context, gh9Var, new ai4((du) a3.b, null, (String) a3.c, (String) a3.d, psaVar));
    }

    public final void a() {
        p75 p75Var = this.b;
        z75 z75Var = this.o;
        dvh.d(z75Var.y);
        this.m = null;
        i(vu2.f);
        if (this.k) {
            gh9 gh9Var = z75Var.y;
            tp tpVar = this.c;
            gh9Var.removeMessages(11, tpVar);
            z75Var.y.removeMessages(9, tpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            r4g r4gVar = ((q4g) it.next()).a;
            if (j(r4gVar.b) != null) {
                it.remove();
            } else {
                try {
                    r4gVar.e.a.accept(p75Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    p75Var.d("DeadObjectException thrown while calling register listener method.");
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
        dvh.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        cj9 cj9Var = this.d;
        cj9Var.getClass();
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
        cj9Var.R0(new Status(20, sb.toString(), null, null), true);
        tp tpVar = this.c;
        z75 z75Var = this.o;
        gh9 gh9Var = z75Var.y;
        gh9Var.sendMessageDelayed(Message.obtain(gh9Var, 9, tpVar), 5000L);
        gh9 gh9Var2 = z75Var.y;
        gh9Var2.sendMessageDelayed(Message.obtain(gh9Var2, 11, tpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) z75Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((q4g) it.next()).getClass();
        }
    }

    public final boolean c(vu2 vu2Var) {
        synchronized (z75.K) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            h5g h5gVar = (h5g) arrayList.get(i);
            if (!this.b.q()) {
                return;
            }
            if (e(h5gVar)) {
                linkedList.remove(h5gVar);
            }
        }
    }

    public final boolean e(h5g h5gVar) {
        if (!(h5gVar instanceof m4g)) {
            cj9 cj9Var = this.d;
            p75 p75Var = this.b;
            h5gVar.c(cj9Var, p75Var.w());
            try {
                h5gVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                p75Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        m4g m4gVar = (m4g) h5gVar;
        sc4 j = j(m4gVar.f(this));
        if (j == null) {
            cj9 cj9Var2 = this.d;
            p75 p75Var2 = this.b;
            h5gVar.c(cj9Var2, p75Var2.w());
            try {
                h5gVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                p75Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        ss6.x(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        z75 z75Var = this.o;
        if (!z75Var.H || !m4gVar.g(this)) {
            m4gVar.b(new k5f(j));
            return true;
        }
        int h = m4gVar.h(this);
        f4g f4gVar = new f4g(this.c, j);
        ArrayList arrayList = this.l;
        int indexOf = arrayList.indexOf(f4gVar);
        if (indexOf >= 0) {
            f4g f4gVar2 = (f4g) arrayList.get(indexOf);
            z75Var.y.removeMessages(15, f4gVar2);
            z75Var.y.sendMessageDelayed(Message.obtain(z75Var.y, 15, f4gVar2), 5000L);
            return false;
        }
        arrayList.add(f4gVar);
        z75Var.y.sendMessageDelayed(Message.obtain(z75Var.y, 15, f4gVar), 5000L);
        z75Var.y.sendMessageDelayed(Message.obtain(z75Var.y, 16, f4gVar), 120000L);
        vu2 vu2Var = new vu2(1, 2, null, null, Integer.valueOf(h));
        if (c(vu2Var)) {
            String str2 = j.a;
            long b2 = j.b();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(b2).length());
            vs8.A("A dialog should be displayed for missing feature: ", str2, ", version: ", sb2);
            sb2.append(b2);
            Log.w("GoogleApiManager", sb2.toString());
            return false;
        }
        if (!z75Var.g(vu2Var, this.i)) {
            return false;
        }
        String str3 = j.a;
        long b3 = j.b();
        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(b3).length());
        vs8.A("Notification displayed for missing feature: ", str3, ", version: ", sb3);
        sb3.append(b3);
        Log.w("GoogleApiManager", sb3.toString());
        return false;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        dvh.d(this.o.y);
        if ((status == null) == (runtimeException == null)) {
            ji6.l("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            h5g h5gVar = (h5g) it.next();
            if (!z || h5gVar.a == 2) {
                if (status != null) {
                    h5gVar.a(status);
                } else {
                    h5gVar.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        dvh.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        z75 z75Var = this.o;
        gh9 gh9Var = z75Var.y;
        tp tpVar = this.c;
        gh9Var.removeMessages(12, tpVar);
        gh9 gh9Var2 = z75Var.y;
        gh9Var2.sendMessageDelayed(gh9Var2.obtainMessage(12, tpVar), z75Var.a);
    }

    public final void i(vu2 vu2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            wte.g();
            return;
        }
        if (tth.a(vu2Var, vu2.f)) {
            p75 p75Var = this.b;
            if (!p75Var.q() || p75Var.g == null) {
                fn4.g("Failed to connect when checking package");
                return;
            }
        }
        throw null;
    }

    public final sc4 j(sc4[] sc4VarArr) {
        if (sc4VarArr != null && sc4VarArr.length != 0) {
            yoh yohVar = this.b.B;
            sc4[] sc4VarArr2 = yohVar == null ? null : yohVar.b;
            if (sc4VarArr2 == null) {
                sc4VarArr2 = new sc4[0];
            }
            bu buVar = new bu(sc4VarArr2.length);
            for (sc4 sc4Var : sc4VarArr2) {
                buVar.put(sc4Var.a, Long.valueOf(sc4Var.b()));
            }
            for (sc4 sc4Var2 : sc4VarArr) {
                Long l = (Long) buVar.get(sc4Var2.a);
                if (l == null || l.longValue() < sc4Var2.b()) {
                    return sc4Var2;
                }
            }
        }
        return null;
    }

    public final void k(vu2 vu2Var) {
        dvh.d(this.o.y);
        p75 p75Var = this.b;
        String name = p75Var.getClass().getName();
        String valueOf = String.valueOf(vu2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        p75Var.d(sb.toString());
        l(vu2Var, null);
    }

    public final void l(vu2 vu2Var, RuntimeException runtimeException) {
        nsa nsaVar;
        z75 z75Var = this.o;
        dvh.d(z75Var.y);
        s4g s4gVar = this.j;
        if (s4gVar != null && (nsaVar = s4gVar.j) != null) {
            nsaVar.c();
        }
        dvh.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) z75Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(vu2Var);
        if ((this.b instanceof t5g) && vu2Var.b != 24) {
            z75Var.b = true;
            gh9 gh9Var = z75Var.y;
            gh9Var.sendMessageDelayed(gh9Var.obtainMessage(19), 300000L);
        }
        int i = vu2Var.b;
        if (i == 4) {
            g(z75.J);
            return;
        }
        if (i == 25) {
            g(z75.d(this.c, vu2Var));
            return;
        }
        LinkedList linkedList = this.a;
        if (linkedList.isEmpty()) {
            this.m = vu2Var;
            return;
        }
        if (runtimeException != null) {
            dvh.d(z75Var.y);
            f(null, runtimeException, false);
            return;
        }
        boolean z = z75Var.H;
        tp tpVar = this.c;
        if (!z) {
            g(z75.d(tpVar, vu2Var));
            return;
        }
        f(z75.d(tpVar, vu2Var), null, true);
        if (linkedList.isEmpty() || c(vu2Var) || z75Var.g(vu2Var, this.i)) {
            return;
        }
        if (vu2Var.b == 18) {
            this.k = true;
        }
        if (!this.k) {
            g(z75.d(tpVar, vu2Var));
        } else {
            gh9 gh9Var2 = z75Var.y;
            gh9Var2.sendMessageDelayed(Message.obtain(gh9Var2, 9, tpVar), 5000L);
        }
    }

    public final void m(h5g h5gVar) {
        dvh.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(h5gVar)) {
                h();
                return;
            } else {
                linkedList.add(h5gVar);
                return;
            }
        }
        linkedList.add(h5gVar);
        vu2 vu2Var = this.m;
        if (vu2Var == null || !vu2Var.b()) {
            o();
        } else {
            l(this.m, null);
        }
    }

    public final void n() {
        z75 z75Var = this.o;
        dvh.d(z75Var.y);
        Status status = z75.I;
        g(status);
        this.d.R0(status, false);
        for (te6 te6Var : (te6[]) this.f.keySet().toArray(new te6[0])) {
            m(new c5g(te6Var, new TaskCompletionSource()));
        }
        i(new vu2(4, null, null));
        if (this.b.q()) {
            z75Var.y.post(new uaa((Object) new q19(this, (byte) 25), (byte) 27));
        }
    }

    public final void o() {
        z75 z75Var = this.o;
        dvh.d(z75Var.y);
        p75 p75Var = this.b;
        if (p75Var.q() || p75Var.r()) {
            return;
        }
        try {
            int O0 = z75Var.h.O0(z75Var.e, p75Var);
            if (O0 != 0) {
                vu2 vu2Var = new vu2(O0, null, null);
                String name = p75Var.getClass().getName();
                String vu2Var2 = vu2Var.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + vu2Var2.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(vu2Var2);
                Log.w("GoogleApiManager", sb.toString());
                l(vu2Var, null);
                return;
            }
            g4g g4gVar = new g4g(z75Var, p75Var, this.c);
            if (p75Var.w()) {
                s4g s4gVar = this.j;
                dvh.h(s4gVar);
                nsa nsaVar = s4gVar.j;
                if (nsaVar != null) {
                    nsaVar.c();
                }
                ai4 ai4Var = s4gVar.i;
                ai4Var.h = Integer.valueOf(System.identityHashCode(s4gVar));
                ry5 ry5Var = s4gVar.e;
                Context context = s4gVar.c;
                gh9 gh9Var = s4gVar.d;
                s4gVar.j = (nsa) ry5Var.a(context, gh9Var.getLooper(), ai4Var, (psa) ai4Var.f, s4gVar, s4gVar);
                s4gVar.k = g4gVar;
                Set set = s4gVar.f;
                if (set == null || set.isEmpty()) {
                    gh9Var.post(new uaa(s4gVar));
                } else {
                    nsa nsaVar2 = s4gVar.j;
                    nsaVar2.getClass();
                    nsaVar2.a(new gi0(nsaVar2));
                }
            }
            try {
                p75Var.a(g4gVar);
            } catch (SecurityException e) {
                l(new vu2(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            l(new vu2(10, null, null), e2);
        }
    }

    @Override // w75
    public final void onConnected(Bundle bundle) {
        z75 z75Var = this.o;
        if (Looper.myLooper() == z75Var.y.getLooper()) {
            a();
        } else {
            z75Var.y.post(new uaa((Object) this, (byte) 26));
        }
    }

    @Override // x75
    public final void onConnectionFailed(vu2 vu2Var) {
        l(vu2Var, null);
    }

    @Override // w75
    public final void onConnectionSuspended(int i) {
        z75 z75Var = this.o;
        if (Looper.myLooper() == z75Var.y.getLooper()) {
            b(i);
        } else {
            z75Var.y.post(new fh0(this, i, (byte) 5));
        }
    }
}
