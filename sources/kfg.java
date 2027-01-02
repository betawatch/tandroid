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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kfg implements g35, h35 {
    public final a35 b;
    public final vp c;
    public final ubg d;
    public final int i;
    public final yfg j;
    public boolean k;
    public final /* synthetic */ j35 o;
    public final LinkedList a = new LinkedList();
    public final HashSet e = new HashSet();
    public final HashMap f = new HashMap();
    public final ArrayList l = new ArrayList();
    public ks2 m = null;
    public int n = 0;

    public kfg(j35 j35Var, d35 d35Var) {
        this.o = j35Var;
        Looper looper = j35Var.y.getLooper();
        qg2 a = d35Var.a();
        eu euVar = (eu) a.b;
        String str = (String) a.c;
        String str2 = (String) a.d;
        uia uiaVar = uia.a;
        ee4 ee4Var = new ee4(euVar, null, str, str2, uiaVar);
        a35 a2 = d35Var.d.a.a(d35Var.a, looper, ee4Var, d35Var.e, this, this);
        b00 b00Var = d35Var.c;
        if (b00Var == null || !(a2 instanceof ai0)) {
            String str3 = d35Var.b;
            if (str3 != null && (a2 instanceof ai0)) {
                a2.x = str3;
            }
        } else {
            a2.y = b00Var;
        }
        this.b = a2;
        this.c = d35Var.f;
        this.d = new ubg((byte) 1);
        this.i = d35Var.h;
        if (!a2.w()) {
            this.j = null;
            return;
        }
        Context context = j35Var.e;
        v99 v99Var = j35Var.y;
        qg2 a3 = d35Var.a();
        this.j = new yfg(context, v99Var, new ee4((eu) a3.b, null, (String) a3.c, (String) a3.d, uiaVar));
    }

    public final void a() {
        a35 a35Var = this.b;
        j35 j35Var = this.o;
        c7i.d(j35Var.y);
        this.m = null;
        i(ks2.f);
        if (this.k) {
            v99 v99Var = j35Var.y;
            vp vpVar = this.c;
            v99Var.removeMessages(11, vpVar);
            j35Var.y.removeMessages(9, vpVar);
            this.k = false;
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            xfg xfgVar = ((wfg) it.next()).a;
            if (j(xfgVar.b) != null) {
                it.remove();
            } else {
                try {
                    xfgVar.e.a.accept(a35Var, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    a35Var.d("DeadObjectException thrown while calling register listener method.");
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
        c7i.d(this.o.y);
        this.m = null;
        this.k = true;
        String str = this.b.f;
        ubg ubgVar = this.d;
        ubgVar.getClass();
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
        ubgVar.e(new Status(20, sb.toString(), null, null), true);
        vp vpVar = this.c;
        j35 j35Var = this.o;
        v99 v99Var = j35Var.y;
        v99Var.sendMessageDelayed(Message.obtain(v99Var, 9, vpVar), 5000L);
        v99 v99Var2 = j35Var.y;
        v99Var2.sendMessageDelayed(Message.obtain(v99Var2, 11, vpVar), 120000L);
        SparseIntArray sparseIntArray = (SparseIntArray) j35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((wfg) it.next()).getClass();
        }
    }

    public final boolean c(ks2 ks2Var) {
        synchronized (j35.K) {
            this.o.getClass();
        }
        return false;
    }

    public final void d() {
        LinkedList linkedList = this.a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ngg nggVar = (ngg) arrayList.get(i);
            if (!this.b.q()) {
                return;
            }
            if (e(nggVar)) {
                linkedList.remove(nggVar);
            }
        }
    }

    public final boolean e(ngg nggVar) {
        if (!(nggVar instanceof sfg)) {
            ubg ubgVar = this.d;
            a35 a35Var = this.b;
            nggVar.c(ubgVar, a35Var.w());
            try {
                nggVar.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                a35Var.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        sfg sfgVar = (sfg) nggVar;
        a94 j = j(sfgVar.f(this));
        if (j == null) {
            ubg ubgVar2 = this.d;
            a35 a35Var2 = this.b;
            nggVar.c(ubgVar2, a35Var2.w());
            try {
                nggVar.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                a35Var2.d("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.b.getClass().getName();
        String str = j.a;
        long b = j.b();
        int length = name.length();
        StringBuilder sb = new StringBuilder(length + 53 + String.valueOf(str).length() + 2 + String.valueOf(b).length() + 2);
        s98.r(sb, name, " could not execute call because it requires feature (", str, ", ");
        sb.append(b);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        j35 j35Var = this.o;
        if (!j35Var.H || !sfgVar.g(this)) {
            sfgVar.b(new ehf(j));
            return true;
        }
        int h = sfgVar.h(this);
        lfg lfgVar = new lfg(this.c, j);
        ArrayList arrayList = this.l;
        int indexOf = arrayList.indexOf(lfgVar);
        if (indexOf >= 0) {
            lfg lfgVar2 = (lfg) arrayList.get(indexOf);
            j35Var.y.removeMessages(15, lfgVar2);
            j35Var.y.sendMessageDelayed(Message.obtain(j35Var.y, 15, lfgVar2), 5000L);
            return false;
        }
        arrayList.add(lfgVar);
        j35Var.y.sendMessageDelayed(Message.obtain(j35Var.y, 15, lfgVar), 5000L);
        j35Var.y.sendMessageDelayed(Message.obtain(j35Var.y, 16, lfgVar), 120000L);
        ks2 ks2Var = new ks2(1, 2, null, null, Integer.valueOf(h));
        if (c(ks2Var)) {
            String str2 = j.a;
            long b2 = j.b();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 61 + String.valueOf(b2).length());
            qm8.A("A dialog should be displayed for missing feature: ", str2, ", version: ", sb2);
            sb2.append(b2);
            Log.w("GoogleApiManager", sb2.toString());
            return false;
        }
        if (!j35Var.g(ks2Var, this.i)) {
            return false;
        }
        String str3 = j.a;
        long b3 = j.b();
        StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 55 + String.valueOf(b3).length());
        qm8.A("Notification displayed for missing feature: ", str3, ", version: ", sb3);
        sb3.append(b3);
        Log.w("GoogleApiManager", sb3.toString());
        return false;
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z) {
        c7i.d(this.o.y);
        if ((status == null) == (runtimeException == null)) {
            ld6.l("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ngg nggVar = (ngg) it.next();
            if (!z || nggVar.a == 2) {
                if (status != null) {
                    nggVar.a(status);
                } else {
                    nggVar.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        c7i.d(this.o.y);
        f(status, null, false);
    }

    public final void h() {
        j35 j35Var = this.o;
        v99 v99Var = j35Var.y;
        vp vpVar = this.c;
        v99Var.removeMessages(12, vpVar);
        v99 v99Var2 = j35Var.y;
        v99Var2.sendMessageDelayed(v99Var2.obtainMessage(12, vpVar), j35Var.a);
    }

    public final void i(ks2 ks2Var) {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        if (it.next() != null) {
            o7f.e();
            return;
        }
        if (y5i.a(ks2Var, ks2.f)) {
            a35 a35Var = this.b;
            if (!a35Var.q() || a35Var.g == null) {
                zi4.h("Failed to connect when checking package");
                return;
            }
        }
        throw null;
    }

    public final a94 j(a94[] a94VarArr) {
        if (a94VarArr != null && a94VarArr.length != 0) {
            zzh zzhVar = this.b.B;
            a94[] a94VarArr2 = zzhVar == null ? null : zzhVar.b;
            if (a94VarArr2 == null) {
                a94VarArr2 = new a94[0];
            }
            cu cuVar = new cu(a94VarArr2.length);
            for (a94 a94Var : a94VarArr2) {
                cuVar.put(a94Var.a, Long.valueOf(a94Var.b()));
            }
            for (a94 a94Var2 : a94VarArr) {
                Long l = (Long) cuVar.get(a94Var2.a);
                if (l == null || l.longValue() < a94Var2.b()) {
                    return a94Var2;
                }
            }
        }
        return null;
    }

    public final void k(ks2 ks2Var) {
        c7i.d(this.o.y);
        a35 a35Var = this.b;
        String name = a35Var.getClass().getName();
        String valueOf = String.valueOf(ks2Var);
        StringBuilder sb = new StringBuilder(name.length() + 25 + valueOf.length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(valueOf);
        a35Var.d(sb.toString());
        l(ks2Var, null);
    }

    public final void l(ks2 ks2Var, RuntimeException runtimeException) {
        sia siaVar;
        j35 j35Var = this.o;
        c7i.d(j35Var.y);
        yfg yfgVar = this.j;
        if (yfgVar != null && (siaVar = yfgVar.j) != null) {
            siaVar.c();
        }
        c7i.d(this.o.y);
        this.m = null;
        SparseIntArray sparseIntArray = (SparseIntArray) j35Var.h.b;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        i(ks2Var);
        if ((this.b instanceof ygg) && ks2Var.b != 24) {
            j35Var.b = true;
            v99 v99Var = j35Var.y;
            v99Var.sendMessageDelayed(v99Var.obtainMessage(19), 300000L);
        }
        int i = ks2Var.b;
        if (i == 4) {
            g(j35.J);
            return;
        }
        if (i == 25) {
            g(j35.d(this.c, ks2Var));
            return;
        }
        LinkedList linkedList = this.a;
        if (linkedList.isEmpty()) {
            this.m = ks2Var;
            return;
        }
        if (runtimeException != null) {
            c7i.d(j35Var.y);
            f(null, runtimeException, false);
            return;
        }
        boolean z = j35Var.H;
        vp vpVar = this.c;
        if (!z) {
            g(j35.d(vpVar, ks2Var));
            return;
        }
        f(j35.d(vpVar, ks2Var), null, true);
        if (linkedList.isEmpty() || c(ks2Var) || j35Var.g(ks2Var, this.i)) {
            return;
        }
        if (ks2Var.b == 18) {
            this.k = true;
        }
        if (!this.k) {
            g(j35.d(vpVar, ks2Var));
        } else {
            v99 v99Var2 = j35Var.y;
            v99Var2.sendMessageDelayed(Message.obtain(v99Var2, 9, vpVar), 5000L);
        }
    }

    public final void m(ngg nggVar) {
        c7i.d(this.o.y);
        boolean q = this.b.q();
        LinkedList linkedList = this.a;
        if (q) {
            if (e(nggVar)) {
                h();
                return;
            } else {
                linkedList.add(nggVar);
                return;
            }
        }
        linkedList.add(nggVar);
        ks2 ks2Var = this.m;
        if (ks2Var == null || !ks2Var.b()) {
            o();
        } else {
            l(this.m, null);
        }
    }

    public final void n() {
        j35 j35Var = this.o;
        c7i.d(j35Var.y);
        Status status = j35.I;
        g(status);
        this.d.e(status, false);
        for (g96 g96Var : (g96[]) this.f.keySet().toArray(new g96[0])) {
            m(new igg(g96Var, new TaskCompletionSource()));
        }
        i(new ks2(4, null, null));
        if (this.b.q()) {
            j35Var.y.post(new g9g(new pcb(this, (byte) 8), (byte) 3));
        }
    }

    public final void o() {
        j35 j35Var = this.o;
        c7i.d(j35Var.y);
        a35 a35Var = this.b;
        if (a35Var.q() || a35Var.r()) {
            return;
        }
        try {
            int c = j35Var.h.c(j35Var.e, a35Var);
            if (c != 0) {
                ks2 ks2Var = new ks2(c, null, null);
                String name = a35Var.getClass().getName();
                String ks2Var2 = ks2Var.toString();
                StringBuilder sb = new StringBuilder(name.length() + 35 + ks2Var2.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(ks2Var2);
                Log.w("GoogleApiManager", sb.toString());
                l(ks2Var, null);
                return;
            }
            mfg mfgVar = new mfg(j35Var, a35Var, this.c);
            if (a35Var.w()) {
                yfg yfgVar = this.j;
                c7i.h(yfgVar);
                sia siaVar = yfgVar.j;
                if (siaVar != null) {
                    siaVar.c();
                }
                ee4 ee4Var = yfgVar.i;
                ee4Var.h = Integer.valueOf(System.identityHashCode(yfgVar));
                jt5 jt5Var = yfgVar.e;
                Context context = yfgVar.c;
                v99 v99Var = yfgVar.d;
                yfgVar.j = (sia) jt5Var.a(context, v99Var.getLooper(), ee4Var, (uia) ee4Var.f, yfgVar, yfgVar);
                yfgVar.k = mfgVar;
                Set set = yfgVar.f;
                if (set == null || set.isEmpty()) {
                    v99Var.post(new g9g(yfgVar));
                } else {
                    sia siaVar2 = yfgVar.j;
                    siaVar2.getClass();
                    siaVar2.a(new zh0(siaVar2));
                }
            }
            try {
                a35Var.a(mfgVar);
            } catch (SecurityException e) {
                l(new ks2(10, null, null), e);
            }
        } catch (IllegalStateException e2) {
            l(new ks2(10, null, null), e2);
        }
    }

    @Override // g35
    public final void onConnected(Bundle bundle) {
        j35 j35Var = this.o;
        if (Looper.myLooper() == j35Var.y.getLooper()) {
            a();
        } else {
            j35Var.y.post(new g9g(this, (byte) 2));
        }
    }

    @Override // h35
    public final void onConnectionFailed(ks2 ks2Var) {
        l(ks2Var, null);
    }

    @Override // g35
    public final void onConnectionSuspended(int i) {
        j35 j35Var = this.o;
        if (Looper.myLooper() == j35Var.y.getLooper()) {
            b(i);
        } else {
            j35Var.y.post(new yg0(this, i, (byte) 5));
        }
    }
}
