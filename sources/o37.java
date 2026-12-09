// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class o37 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ q37 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o37(q37 q37Var, Looper looper) {
        super(looper);
        this.c = q37Var;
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
        q37 q37Var;
        boolean z;
        cu5 cu5Var;
        ot otVar;
        int i;
        p27 p27Var;
        rac racVar;
        boolean z2;
        int i2;
        q37 q37Var2 = this.c;
        k57 k57Var = q37Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            c9d.g(message.what, "Invalid message what=");
            return;
        }
        lo8 lo8Var = q37Var2.s;
        q37Var2.t();
        o0c T0 = q37Var2.t.T0();
        q37Var2.t();
        lo8 c = lo8Var.c(T0, q37Var2.t.R0(), q37Var2.s.k);
        q37Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        lo8 b0 = k57Var.b0(c);
        j37 j37Var = k57Var.b;
        lo8 a0 = k57Var.a0(b0);
        rac racVar2 = a0.F;
        o0c o0cVar = a0.j;
        cu5 P = j37Var.P();
        ot otVar2 = (ot) j37Var.c;
        int i3 = 0;
        while (i3 < P.size()) {
            p27 p27Var2 = (p27) P.get(i3);
            try {
                if (j37Var.b0(p27Var2)) {
                    j37Var.F0();
                    zu2 zu2Var = (zu2) otVar2.get(p27Var2);
                    zu2Var.getClass();
                    o0c o0cVar2 = zu2Var.h;
                    j37Var.F0();
                    zu2 zu2Var2 = (zu2) otVar2.get(p27Var2);
                    zu2Var2.getClass();
                    rac racVar3 = zu2Var2.i;
                    boolean z6 = (z4 && o0cVar.equals(o0cVar2)) ? z3 : false;
                    if (z5 && racVar2.equals(racVar3)) {
                        racVar = racVar3;
                        z2 = z3;
                    } else {
                        racVar = racVar3;
                        z2 = false;
                    }
                    e01 U = j37Var.U(p27Var2);
                    if (U == null) {
                        if (!q37Var2.g(p27Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = U.d();
                    }
                    j37Var.F0();
                    j37Var.F0();
                    j37Var.F0();
                    zu2 zu2Var3 = (zu2) otVar2.get(p27Var2);
                    ao8 ao8Var = zu2Var3 != null ? zu2Var3.e : null;
                    q37Var2.t();
                    ao8 a = z2f.a(ao8Var, q37Var2.t.q());
                    cu5Var = P;
                    try {
                        o27 o27Var = p27Var2.e;
                        o27Var.getClass();
                        z = z4;
                        p27Var = p27Var2;
                        boolean z7 = z6;
                        q37Var = q37Var2;
                        otVar = otVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            o27Var.h(i4, a0, a, z7, z2);
                            o0c o0cVar3 = z7 ? o0cVar2 : o0cVar;
                            rac racVar4 = z2 ? racVar : racVar2;
                            j37Var.F0();
                            zu2 zu2Var4 = (zu2) otVar.get(p27Var);
                            if (zu2Var4 != null) {
                                zu2Var4.h = o0cVar3;
                                zu2Var4.i = racVar4;
                            }
                        } catch (DeadObjectException unused) {
                            k57Var.b.l0(p27Var);
                            i3 = i + 1;
                            z4 = z;
                            otVar2 = otVar;
                            P = cu5Var;
                            q37Var2 = q37Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            ood.g("MediaSessionImpl", "Exception in " + p27Var, e);
                            i3 = i + 1;
                            z4 = z;
                            otVar2 = otVar;
                            P = cu5Var;
                            q37Var2 = q37Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        q37Var = q37Var2;
                        z = z4;
                        otVar = otVar2;
                        i = i3;
                        p27Var = p27Var2;
                        k57Var.b.l0(p27Var);
                        i3 = i + 1;
                        z4 = z;
                        otVar2 = otVar;
                        P = cu5Var;
                        q37Var2 = q37Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        q37Var = q37Var2;
                        z = z4;
                        otVar = otVar2;
                        i = i3;
                        p27Var = p27Var2;
                        ood.g("MediaSessionImpl", "Exception in " + p27Var, e);
                        i3 = i + 1;
                        z4 = z;
                        otVar2 = otVar;
                        P = cu5Var;
                        q37Var2 = q37Var;
                        z3 = true;
                    }
                } else {
                    q37Var = q37Var2;
                    z = z4;
                    cu5Var = P;
                    otVar = otVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                q37Var = q37Var2;
                z = z4;
                cu5Var = P;
            } catch (RemoteException e3) {
                e = e3;
                q37Var = q37Var2;
                z = z4;
                cu5Var = P;
            }
            i3 = i + 1;
            z4 = z;
            otVar2 = otVar;
            P = cu5Var;
            q37Var2 = q37Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
