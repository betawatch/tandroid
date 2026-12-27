// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ka7 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ ma7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka7(ma7 ma7Var, Looper looper) {
        super(looper);
        this.c = ma7Var;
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
        ma7 ma7Var;
        boolean z;
        r06 r06Var;
        pu puVar;
        int i;
        l97 l97Var;
        u4e u4eVar;
        boolean z2;
        int i2;
        ma7 ma7Var2 = this.c;
        gc7 gc7Var = ma7Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            j9f.f(message.what, "Invalid message what=");
            return;
        }
        gw8 gw8Var = ma7Var2.s;
        ma7Var2.t();
        nud T0 = ma7Var2.t.T0();
        ma7Var2.t();
        gw8 c = gw8Var.c(T0, ma7Var2.t.R0(), ma7Var2.s.k);
        ma7Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        gw8 b0 = gc7Var.b0(c);
        fa7 fa7Var = gc7Var.b;
        gw8 a0 = gc7Var.a0(b0);
        u4e u4eVar2 = a0.F;
        nud nudVar = a0.j;
        r06 K = fa7Var.K();
        pu puVar2 = (pu) fa7Var.c;
        int i3 = 0;
        while (i3 < K.size()) {
            l97 l97Var2 = (l97) K.get(i3);
            try {
                if (fa7Var.a0(l97Var2)) {
                    fa7Var.L0();
                    kx2 kx2Var = (kx2) puVar2.get(l97Var2);
                    kx2Var.getClass();
                    nud nudVar2 = kx2Var.h;
                    fa7Var.L0();
                    kx2 kx2Var2 = (kx2) puVar2.get(l97Var2);
                    kx2Var2.getClass();
                    u4e u4eVar3 = kx2Var2.i;
                    boolean z6 = (z4 && nudVar.equals(nudVar2)) ? z3 : false;
                    if (z5 && u4eVar2.equals(u4eVar3)) {
                        u4eVar = u4eVar3;
                        z2 = z3;
                    } else {
                        u4eVar = u4eVar3;
                        z2 = false;
                    }
                    m11 T = fa7Var.T(l97Var2);
                    if (T == null) {
                        if (!ma7Var2.g(l97Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = T.d();
                    }
                    fa7Var.L0();
                    fa7Var.L0();
                    fa7Var.L0();
                    kx2 kx2Var3 = (kx2) puVar2.get(l97Var2);
                    vv8 vv8Var = kx2Var3 != null ? kx2Var3.e : null;
                    ma7Var2.t();
                    vv8 a = xzg.a(vv8Var, ma7Var2.t.q());
                    r06Var = K;
                    try {
                        k97 k97Var = l97Var2.e;
                        k97Var.getClass();
                        z = z4;
                        l97Var = l97Var2;
                        boolean z7 = z6;
                        ma7Var = ma7Var2;
                        puVar = puVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            k97Var.i(i4, a0, a, z7, z2);
                            nud nudVar3 = z7 ? nudVar2 : nudVar;
                            u4e u4eVar4 = z2 ? u4eVar : u4eVar2;
                            fa7Var.L0();
                            kx2 kx2Var4 = (kx2) puVar.get(l97Var);
                            if (kx2Var4 != null) {
                                kx2Var4.h = nudVar3;
                                kx2Var4.i = u4eVar4;
                            }
                        } catch (DeadObjectException unused) {
                            gc7Var.b.k0(l97Var);
                            i3 = i + 1;
                            z4 = z;
                            puVar2 = puVar;
                            K = r06Var;
                            ma7Var2 = ma7Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            flf.h("MediaSessionImpl", "Exception in " + l97Var, e);
                            i3 = i + 1;
                            z4 = z;
                            puVar2 = puVar;
                            K = r06Var;
                            ma7Var2 = ma7Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        ma7Var = ma7Var2;
                        z = z4;
                        puVar = puVar2;
                        i = i3;
                        l97Var = l97Var2;
                        gc7Var.b.k0(l97Var);
                        i3 = i + 1;
                        z4 = z;
                        puVar2 = puVar;
                        K = r06Var;
                        ma7Var2 = ma7Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        ma7Var = ma7Var2;
                        z = z4;
                        puVar = puVar2;
                        i = i3;
                        l97Var = l97Var2;
                        flf.h("MediaSessionImpl", "Exception in " + l97Var, e);
                        i3 = i + 1;
                        z4 = z;
                        puVar2 = puVar;
                        K = r06Var;
                        ma7Var2 = ma7Var;
                        z3 = true;
                    }
                } else {
                    ma7Var = ma7Var2;
                    z = z4;
                    r06Var = K;
                    puVar = puVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                ma7Var = ma7Var2;
                z = z4;
                r06Var = K;
            } catch (RemoteException e3) {
                e = e3;
                ma7Var = ma7Var2;
                z = z4;
                r06Var = K;
            }
            i3 = i + 1;
            z4 = z;
            puVar2 = puVar;
            K = r06Var;
            ma7Var2 = ma7Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
