// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j57 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ l57 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j57(l57 l57Var, Looper looper) {
        super(looper);
        this.c = l57Var;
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
        l57 l57Var;
        boolean z;
        fv5 fv5Var;
        bu buVar;
        int i;
        j47 j47Var;
        l0f l0fVar;
        boolean z2;
        int i2;
        l57 l57Var2 = this.c;
        f77 f77Var = l57Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            i3g.g(message.what, "Invalid message what=");
            return;
        }
        oq8 oq8Var = l57Var2.s;
        l57Var2.t();
        dqe T0 = l57Var2.t.T0();
        l57Var2.t();
        oq8 c = oq8Var.c(T0, l57Var2.t.R0(), l57Var2.s.k);
        l57Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        oq8 b0 = f77Var.b0(c);
        cl2 cl2Var = f77Var.b;
        oq8 a0 = f77Var.a0(b0);
        l0f l0fVar2 = a0.F;
        dqe dqeVar = a0.j;
        fv5 t = cl2Var.t();
        bu buVar2 = (bu) cl2Var.c;
        int i3 = 0;
        while (i3 < t.size()) {
            j47 j47Var2 = (j47) t.get(i3);
            try {
                if (cl2Var.B(j47Var2)) {
                    cl2Var.K();
                    uu2 uu2Var = (uu2) buVar2.get(j47Var2);
                    uu2Var.getClass();
                    dqe dqeVar2 = uu2Var.h;
                    cl2Var.K();
                    uu2 uu2Var2 = (uu2) buVar2.get(j47Var2);
                    uu2Var2.getClass();
                    l0f l0fVar3 = uu2Var2.i;
                    boolean z6 = (z4 && dqeVar.equals(dqeVar2)) ? z3 : false;
                    if (z5 && l0fVar2.equals(l0fVar3)) {
                        l0fVar = l0fVar3;
                        z2 = z3;
                    } else {
                        l0fVar = l0fVar3;
                        z2 = false;
                    }
                    l01 x = cl2Var.x(j47Var2);
                    if (x == null) {
                        if (!l57Var2.g(j47Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = x.l();
                    }
                    cl2Var.K();
                    cl2Var.K();
                    cl2Var.K();
                    uu2 uu2Var3 = (uu2) buVar2.get(j47Var2);
                    dq8 dq8Var = uu2Var3 != null ? uu2Var3.e : null;
                    l57Var2.t();
                    dq8 a = wvh.a(dq8Var, l57Var2.t.q());
                    fv5Var = t;
                    try {
                        i47 i47Var = j47Var2.e;
                        i47Var.getClass();
                        z = z4;
                        j47Var = j47Var2;
                        boolean z7 = z6;
                        l57Var = l57Var2;
                        buVar = buVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            i47Var.n(i4, a0, a, z7, z2);
                            dqe dqeVar3 = z7 ? dqeVar2 : dqeVar;
                            l0f l0fVar4 = z2 ? l0fVar : l0fVar2;
                            cl2Var.K();
                            uu2 uu2Var4 = (uu2) buVar.get(j47Var);
                            if (uu2Var4 != null) {
                                uu2Var4.h = dqeVar3;
                                uu2Var4.i = l0fVar4;
                            }
                        } catch (DeadObjectException unused) {
                            f77Var.b.H(j47Var);
                            i3 = i + 1;
                            z4 = z;
                            buVar2 = buVar;
                            t = fv5Var;
                            l57Var2 = l57Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            tgg.h("MediaSessionImpl", "Exception in " + j47Var, e);
                            i3 = i + 1;
                            z4 = z;
                            buVar2 = buVar;
                            t = fv5Var;
                            l57Var2 = l57Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        l57Var = l57Var2;
                        z = z4;
                        buVar = buVar2;
                        i = i3;
                        j47Var = j47Var2;
                        f77Var.b.H(j47Var);
                        i3 = i + 1;
                        z4 = z;
                        buVar2 = buVar;
                        t = fv5Var;
                        l57Var2 = l57Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        l57Var = l57Var2;
                        z = z4;
                        buVar = buVar2;
                        i = i3;
                        j47Var = j47Var2;
                        tgg.h("MediaSessionImpl", "Exception in " + j47Var, e);
                        i3 = i + 1;
                        z4 = z;
                        buVar2 = buVar;
                        t = fv5Var;
                        l57Var2 = l57Var;
                        z3 = true;
                    }
                } else {
                    l57Var = l57Var2;
                    z = z4;
                    fv5Var = t;
                    buVar = buVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                l57Var = l57Var2;
                z = z4;
                fv5Var = t;
            } catch (RemoteException e3) {
                e = e3;
                l57Var = l57Var2;
                z = z4;
                fv5Var = t;
            }
            i3 = i + 1;
            z4 = z;
            buVar2 = buVar;
            t = fv5Var;
            l57Var2 = l57Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
