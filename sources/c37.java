// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class c37 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e37 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c37(e37 e37Var, Looper looper) {
        super(looper);
        this.c = e37Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3 = false;
        this.a = this.a && z;
        if (this.b && z2) {
            z3 = true;
        }
        this.b = z3;
        if (hasMessages(1)) {
            return;
        }
        sendEmptyMessage(1);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        e37 e37Var;
        boolean z;
        bu5 bu5Var;
        ot otVar;
        int i;
        d27 d27Var;
        lac lacVar;
        boolean z2;
        int i2;
        e37 e37Var2 = this.c;
        y47 y47Var = e37Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            t8d.g(message.what, "Invalid message what=");
            return;
        }
        bo8 bo8Var = e37Var2.s;
        e37Var2.t();
        j0c T0 = e37Var2.t.T0();
        e37Var2.t();
        bo8 c = bo8Var.c(T0, e37Var2.t.R0(), e37Var2.s.k);
        e37Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        bo8 b0 = y47Var.b0(c);
        x27 x27Var = y47Var.b;
        bo8 a0 = y47Var.a0(b0);
        lac lacVar2 = a0.F;
        j0c j0cVar = a0.j;
        bu5 M = x27Var.M();
        ot otVar2 = (ot) x27Var.c;
        int i3 = 0;
        while (i3 < M.size()) {
            d27 d27Var2 = (d27) M.get(i3);
            try {
                if (x27Var.X(d27Var2)) {
                    x27Var.F0();
                    yu2 yu2Var = (yu2) otVar2.get(d27Var2);
                    yu2Var.getClass();
                    j0c j0cVar2 = yu2Var.h;
                    x27Var.F0();
                    yu2 yu2Var2 = (yu2) otVar2.get(d27Var2);
                    yu2Var2.getClass();
                    lac lacVar3 = yu2Var2.i;
                    boolean z6 = (z4 && j0cVar.equals(j0cVar2)) ? z3 : false;
                    if (z5 && lacVar2.equals(lacVar3)) {
                        lacVar = lacVar3;
                        z2 = z3;
                    } else {
                        lacVar = lacVar3;
                        z2 = false;
                    }
                    e01 R = x27Var.R(d27Var2);
                    if (R == null) {
                        if (!e37Var2.g(d27Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = R.d();
                    }
                    x27Var.F0();
                    x27Var.F0();
                    x27Var.F0();
                    yu2 yu2Var3 = (yu2) otVar2.get(d27Var2);
                    qn8 qn8Var = yu2Var3 != null ? yu2Var3.e : null;
                    e37Var2.t();
                    qn8 a = q2f.a(qn8Var, e37Var2.t.q());
                    bu5Var = M;
                    try {
                        c27 c27Var = d27Var2.e;
                        c27Var.getClass();
                        z = z4;
                        d27Var = d27Var2;
                        boolean z7 = z6;
                        e37Var = e37Var2;
                        otVar = otVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            c27Var.h(i4, a0, a, z7, z2);
                            j0c j0cVar3 = z7 ? j0cVar2 : j0cVar;
                            lac lacVar4 = z2 ? lacVar : lacVar2;
                            x27Var.F0();
                            yu2 yu2Var4 = (yu2) otVar.get(d27Var);
                            if (yu2Var4 != null) {
                                yu2Var4.h = j0cVar3;
                                yu2Var4.i = lacVar4;
                            }
                        } catch (DeadObjectException unused) {
                            y47Var.b.i0(d27Var);
                            i3 = i + 1;
                            z4 = z;
                            otVar2 = otVar;
                            M = bu5Var;
                            e37Var2 = e37Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            hod.g("MediaSessionImpl", "Exception in " + d27Var, e);
                            i3 = i + 1;
                            z4 = z;
                            otVar2 = otVar;
                            M = bu5Var;
                            e37Var2 = e37Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        e37Var = e37Var2;
                        z = z4;
                        otVar = otVar2;
                        i = i3;
                        d27Var = d27Var2;
                        y47Var.b.i0(d27Var);
                        i3 = i + 1;
                        z4 = z;
                        otVar2 = otVar;
                        M = bu5Var;
                        e37Var2 = e37Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        e37Var = e37Var2;
                        z = z4;
                        otVar = otVar2;
                        i = i3;
                        d27Var = d27Var2;
                        hod.g("MediaSessionImpl", "Exception in " + d27Var, e);
                        i3 = i + 1;
                        z4 = z;
                        otVar2 = otVar;
                        M = bu5Var;
                        e37Var2 = e37Var;
                        z3 = true;
                    }
                } else {
                    e37Var = e37Var2;
                    z = z4;
                    bu5Var = M;
                    otVar = otVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                e37Var = e37Var2;
                z = z4;
                bu5Var = M;
            } catch (RemoteException e3) {
                e = e3;
                e37Var = e37Var2;
                z = z4;
                bu5Var = M;
            }
            i3 = i + 1;
            z4 = z;
            otVar2 = otVar;
            M = bu5Var;
            e37Var2 = e37Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
