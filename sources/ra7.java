// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ra7 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ ta7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra7(ta7 ta7Var, Looper looper) {
        super(looper);
        this.c = ta7Var;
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
        ta7 ta7Var;
        boolean z;
        x06 x06Var;
        ru ruVar;
        int i;
        s97 s97Var;
        tlc tlcVar;
        boolean z2;
        int i2;
        ta7 ta7Var2 = this.c;
        nc7 nc7Var = ta7Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            pod.g(message.what, "Invalid message what=");
            return;
        }
        lw8 lw8Var = ta7Var2.s;
        ta7Var2.t();
        lbc T0 = ta7Var2.t.T0();
        ta7Var2.t();
        lw8 c = lw8Var.c(T0, ta7Var2.t.R0(), ta7Var2.s.k);
        ta7Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        lw8 b0 = nc7Var.b0(c);
        ma7 ma7Var = nc7Var.b;
        lw8 a0 = nc7Var.a0(b0);
        tlc tlcVar2 = a0.F;
        lbc lbcVar = a0.j;
        x06 P = ma7Var.P();
        ru ruVar2 = (ru) ma7Var.c;
        int i3 = 0;
        while (i3 < P.size()) {
            s97 s97Var2 = (s97) P.get(i3);
            try {
                if (ma7Var.c0(s97Var2)) {
                    ma7Var.J0();
                    rx2 rx2Var = (rx2) ruVar2.get(s97Var2);
                    rx2Var.getClass();
                    lbc lbcVar2 = rx2Var.h;
                    ma7Var.J0();
                    rx2 rx2Var2 = (rx2) ruVar2.get(s97Var2);
                    rx2Var2.getClass();
                    tlc tlcVar3 = rx2Var2.i;
                    boolean z6 = (z4 && lbcVar.equals(lbcVar2)) ? z3 : false;
                    if (z5 && tlcVar2.equals(tlcVar3)) {
                        tlcVar = tlcVar3;
                        z2 = z3;
                    } else {
                        tlcVar = tlcVar3;
                        z2 = false;
                    }
                    r11 V = ma7Var.V(s97Var2);
                    if (V == null) {
                        if (!ta7Var2.g(s97Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = V.d();
                    }
                    ma7Var.J0();
                    ma7Var.J0();
                    ma7Var.J0();
                    rx2 rx2Var3 = (rx2) ruVar2.get(s97Var2);
                    aw8 aw8Var = rx2Var3 != null ? rx2Var3.e : null;
                    ta7Var2.t();
                    aw8 a = wgf.a(aw8Var, ta7Var2.t.q());
                    x06Var = P;
                    try {
                        r97 r97Var = s97Var2.e;
                        r97Var.getClass();
                        z = z4;
                        s97Var = s97Var2;
                        boolean z7 = z6;
                        ta7Var = ta7Var2;
                        ruVar = ruVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            r97Var.i(i4, a0, a, z7, z2);
                            lbc lbcVar3 = z7 ? lbcVar2 : lbcVar;
                            tlc tlcVar4 = z2 ? tlcVar : tlcVar2;
                            ma7Var.J0();
                            rx2 rx2Var4 = (rx2) ruVar.get(s97Var);
                            if (rx2Var4 != null) {
                                rx2Var4.h = lbcVar3;
                                rx2Var4.i = tlcVar4;
                            }
                        } catch (DeadObjectException unused) {
                            nc7Var.b.n0(s97Var);
                            i3 = i + 1;
                            z4 = z;
                            ruVar2 = ruVar;
                            P = x06Var;
                            ta7Var2 = ta7Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            b2e.h("MediaSessionImpl", "Exception in " + s97Var, e);
                            i3 = i + 1;
                            z4 = z;
                            ruVar2 = ruVar;
                            P = x06Var;
                            ta7Var2 = ta7Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        ta7Var = ta7Var2;
                        z = z4;
                        ruVar = ruVar2;
                        i = i3;
                        s97Var = s97Var2;
                        nc7Var.b.n0(s97Var);
                        i3 = i + 1;
                        z4 = z;
                        ruVar2 = ruVar;
                        P = x06Var;
                        ta7Var2 = ta7Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        ta7Var = ta7Var2;
                        z = z4;
                        ruVar = ruVar2;
                        i = i3;
                        s97Var = s97Var2;
                        b2e.h("MediaSessionImpl", "Exception in " + s97Var, e);
                        i3 = i + 1;
                        z4 = z;
                        ruVar2 = ruVar;
                        P = x06Var;
                        ta7Var2 = ta7Var;
                        z3 = true;
                    }
                } else {
                    ta7Var = ta7Var2;
                    z = z4;
                    x06Var = P;
                    ruVar = ruVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                ta7Var = ta7Var2;
                z = z4;
                x06Var = P;
            } catch (RemoteException e3) {
                e = e3;
                ta7Var = ta7Var2;
                z = z4;
                x06Var = P;
            }
            i3 = i + 1;
            z4 = z;
            ruVar2 = ruVar;
            P = x06Var;
            ta7Var2 = ta7Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
