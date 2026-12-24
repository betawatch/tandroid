// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gb7 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ ib7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb7(ib7 ib7Var, Looper looper) {
        super(looper);
        this.c = ib7Var;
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
        ib7 ib7Var;
        boolean z;
        b16 b16Var;
        ru ruVar;
        int i;
        ha7 ha7Var;
        cnc cncVar;
        boolean z2;
        int i2;
        ib7 ib7Var2 = this.c;
        cd7 cd7Var = ib7Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            uod.g(message.what, "Invalid message what=");
            return;
        }
        lx8 lx8Var = ib7Var2.s;
        ib7Var2.t();
        wcc T0 = ib7Var2.t.T0();
        ib7Var2.t();
        lx8 c = lx8Var.c(T0, ib7Var2.t.R0(), ib7Var2.s.k);
        ib7Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        lx8 b0 = cd7Var.b0(c);
        bb7 bb7Var = cd7Var.b;
        lx8 a0 = cd7Var.a0(b0);
        cnc cncVar2 = a0.F;
        wcc wccVar = a0.j;
        b16 P = bb7Var.P();
        ru ruVar2 = (ru) bb7Var.c;
        int i3 = 0;
        while (i3 < P.size()) {
            ha7 ha7Var2 = (ha7) P.get(i3);
            try {
                if (bb7Var.c0(ha7Var2)) {
                    bb7Var.I0();
                    tx2 tx2Var = (tx2) ruVar2.get(ha7Var2);
                    tx2Var.getClass();
                    wcc wccVar2 = tx2Var.h;
                    bb7Var.I0();
                    tx2 tx2Var2 = (tx2) ruVar2.get(ha7Var2);
                    tx2Var2.getClass();
                    cnc cncVar3 = tx2Var2.i;
                    boolean z6 = (z4 && wccVar.equals(wccVar2)) ? z3 : false;
                    if (z5 && cncVar2.equals(cncVar3)) {
                        cncVar = cncVar3;
                        z2 = z3;
                    } else {
                        cncVar = cncVar3;
                        z2 = false;
                    }
                    s11 V = bb7Var.V(ha7Var2);
                    if (V == null) {
                        if (!ib7Var2.g(ha7Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = V.d();
                    }
                    bb7Var.I0();
                    bb7Var.I0();
                    bb7Var.I0();
                    tx2 tx2Var3 = (tx2) ruVar2.get(ha7Var2);
                    ax8 ax8Var = tx2Var3 != null ? tx2Var3.e : null;
                    ib7Var2.t();
                    ax8 a = eif.a(ax8Var, ib7Var2.t.q());
                    b16Var = P;
                    try {
                        ga7 ga7Var = ha7Var2.e;
                        ga7Var.getClass();
                        z = z4;
                        ha7Var = ha7Var2;
                        boolean z7 = z6;
                        ib7Var = ib7Var2;
                        ruVar = ruVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            ga7Var.i(i4, a0, a, z7, z2);
                            wcc wccVar3 = z7 ? wccVar2 : wccVar;
                            cnc cncVar4 = z2 ? cncVar : cncVar2;
                            bb7Var.I0();
                            tx2 tx2Var4 = (tx2) ruVar.get(ha7Var);
                            if (tx2Var4 != null) {
                                tx2Var4.h = wccVar3;
                                tx2Var4.i = cncVar4;
                            }
                        } catch (DeadObjectException unused) {
                            cd7Var.b.n0(ha7Var);
                            i3 = i + 1;
                            z4 = z;
                            ruVar2 = ruVar;
                            P = b16Var;
                            ib7Var2 = ib7Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            j3e.h("MediaSessionImpl", "Exception in " + ha7Var, e);
                            i3 = i + 1;
                            z4 = z;
                            ruVar2 = ruVar;
                            P = b16Var;
                            ib7Var2 = ib7Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        ib7Var = ib7Var2;
                        z = z4;
                        ruVar = ruVar2;
                        i = i3;
                        ha7Var = ha7Var2;
                        cd7Var.b.n0(ha7Var);
                        i3 = i + 1;
                        z4 = z;
                        ruVar2 = ruVar;
                        P = b16Var;
                        ib7Var2 = ib7Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        ib7Var = ib7Var2;
                        z = z4;
                        ruVar = ruVar2;
                        i = i3;
                        ha7Var = ha7Var2;
                        j3e.h("MediaSessionImpl", "Exception in " + ha7Var, e);
                        i3 = i + 1;
                        z4 = z;
                        ruVar2 = ruVar;
                        P = b16Var;
                        ib7Var2 = ib7Var;
                        z3 = true;
                    }
                } else {
                    ib7Var = ib7Var2;
                    z = z4;
                    b16Var = P;
                    ruVar = ruVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                ib7Var = ib7Var2;
                z = z4;
                b16Var = P;
            } catch (RemoteException e3) {
                e = e3;
                ib7Var = ib7Var2;
                z = z4;
                b16Var = P;
            }
            i3 = i + 1;
            z4 = z;
            ruVar2 = ruVar;
            P = b16Var;
            ib7Var2 = ib7Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
