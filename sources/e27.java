// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class e27 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ g27 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e27(g27 g27Var, Looper looper) {
        super(looper);
        this.c = g27Var;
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
        g27 g27Var;
        boolean z;
        rs5 rs5Var;
        ct ctVar;
        int i;
        f17 f17Var;
        r9c r9cVar;
        boolean z2;
        int i2;
        g27 g27Var2 = this.c;
        a47 a47Var = g27Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            b8d.g(message.what, "Invalid message what=");
            return;
        }
        xm8 xm8Var = g27Var2.s;
        g27Var2.t();
        nzb T0 = g27Var2.t.T0();
        g27Var2.t();
        xm8 c = xm8Var.c(T0, g27Var2.t.R0(), g27Var2.s.k);
        g27Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        xm8 b0 = a47Var.b0(c);
        z17 z17Var = a47Var.b;
        xm8 a0 = a47Var.a0(b0);
        r9c r9cVar2 = a0.F;
        nzb nzbVar = a0.j;
        rs5 N = z17Var.N();
        ct ctVar2 = (ct) z17Var.c;
        int i3 = 0;
        while (i3 < N.size()) {
            f17 f17Var2 = (f17) N.get(i3);
            try {
                if (z17Var.Y(f17Var2)) {
                    z17Var.F0();
                    qu2 qu2Var = (qu2) ctVar2.get(f17Var2);
                    qu2Var.getClass();
                    nzb nzbVar2 = qu2Var.h;
                    z17Var.F0();
                    qu2 qu2Var2 = (qu2) ctVar2.get(f17Var2);
                    qu2Var2.getClass();
                    r9c r9cVar3 = qu2Var2.i;
                    boolean z6 = (z4 && nzbVar.equals(nzbVar2)) ? z3 : false;
                    if (z5 && r9cVar2.equals(r9cVar3)) {
                        r9cVar = r9cVar3;
                        z2 = z3;
                    } else {
                        r9cVar = r9cVar3;
                        z2 = false;
                    }
                    uz0 S = z17Var.S(f17Var2);
                    if (S == null) {
                        if (!g27Var2.g(f17Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = S.d();
                    }
                    z17Var.F0();
                    z17Var.F0();
                    z17Var.F0();
                    qu2 qu2Var3 = (qu2) ctVar2.get(f17Var2);
                    mm8 mm8Var = qu2Var3 != null ? qu2Var3.e : null;
                    g27Var2.t();
                    mm8 a = a2f.a(mm8Var, g27Var2.t.q());
                    rs5Var = N;
                    try {
                        e17 e17Var = f17Var2.e;
                        e17Var.getClass();
                        z = z4;
                        f17Var = f17Var2;
                        boolean z7 = z6;
                        g27Var = g27Var2;
                        ctVar = ctVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            e17Var.h(i4, a0, a, z7, z2);
                            nzb nzbVar3 = z7 ? nzbVar2 : nzbVar;
                            r9c r9cVar4 = z2 ? r9cVar : r9cVar2;
                            z17Var.F0();
                            qu2 qu2Var4 = (qu2) ctVar.get(f17Var);
                            if (qu2Var4 != null) {
                                qu2Var4.h = nzbVar3;
                                qu2Var4.i = r9cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            a47Var.b.k0(f17Var);
                            i3 = i + 1;
                            z4 = z;
                            ctVar2 = ctVar;
                            N = rs5Var;
                            g27Var2 = g27Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            qnd.g("MediaSessionImpl", "Exception in " + f17Var, e);
                            i3 = i + 1;
                            z4 = z;
                            ctVar2 = ctVar;
                            N = rs5Var;
                            g27Var2 = g27Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        g27Var = g27Var2;
                        z = z4;
                        ctVar = ctVar2;
                        i = i3;
                        f17Var = f17Var2;
                        a47Var.b.k0(f17Var);
                        i3 = i + 1;
                        z4 = z;
                        ctVar2 = ctVar;
                        N = rs5Var;
                        g27Var2 = g27Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        g27Var = g27Var2;
                        z = z4;
                        ctVar = ctVar2;
                        i = i3;
                        f17Var = f17Var2;
                        qnd.g("MediaSessionImpl", "Exception in " + f17Var, e);
                        i3 = i + 1;
                        z4 = z;
                        ctVar2 = ctVar;
                        N = rs5Var;
                        g27Var2 = g27Var;
                        z3 = true;
                    }
                } else {
                    g27Var = g27Var2;
                    z = z4;
                    rs5Var = N;
                    ctVar = ctVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                g27Var = g27Var2;
                z = z4;
                rs5Var = N;
            } catch (RemoteException e3) {
                e = e3;
                g27Var = g27Var2;
                z = z4;
                rs5Var = N;
            }
            i3 = i + 1;
            z4 = z;
            ctVar2 = ctVar;
            N = rs5Var;
            g27Var2 = g27Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
