// default package

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tz6 extends Handler {
    public boolean a;
    public boolean b;
    public final /* synthetic */ vz6 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz6(vz6 vz6Var, Looper looper) {
        super(looper);
        this.c = vz6Var;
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
        vz6 vz6Var;
        boolean z;
        kq5 kq5Var;
        qt qtVar;
        int i;
        uy6 uy6Var;
        g5c g5cVar;
        boolean z2;
        int i2;
        vz6 vz6Var2 = this.c;
        p17 p17Var = vz6Var2.g;
        boolean z3 = true;
        if (message.what != 1) {
            w3d.g(message.what, "Invalid message what=");
            return;
        }
        vi8 vi8Var = vz6Var2.s;
        vz6Var2.t();
        cvb T0 = vz6Var2.t.T0();
        vz6Var2.t();
        vi8 c = vi8Var.c(T0, vz6Var2.t.R0(), vz6Var2.s.k);
        vz6Var2.s = c;
        boolean z4 = this.a;
        boolean z5 = this.b;
        vi8 b0 = p17Var.b0(c);
        oz6 oz6Var = p17Var.b;
        vi8 a0 = p17Var.a0(b0);
        g5c g5cVar2 = a0.F;
        cvb cvbVar = a0.j;
        kq5 L = oz6Var.L();
        qt qtVar2 = (qt) oz6Var.c;
        int i3 = 0;
        while (i3 < L.size()) {
            uy6 uy6Var2 = (uy6) L.get(i3);
            try {
                if (oz6Var.W(uy6Var2)) {
                    oz6Var.B0();
                    au2 au2Var = (au2) qtVar2.get(uy6Var2);
                    au2Var.getClass();
                    cvb cvbVar2 = au2Var.h;
                    oz6Var.B0();
                    au2 au2Var2 = (au2) qtVar2.get(uy6Var2);
                    au2Var2.getClass();
                    g5c g5cVar3 = au2Var2.i;
                    boolean z6 = (z4 && cvbVar.equals(cvbVar2)) ? z3 : false;
                    if (z5 && g5cVar2.equals(g5cVar3)) {
                        g5cVar = g5cVar3;
                        z2 = z3;
                    } else {
                        g5cVar = g5cVar3;
                        z2 = false;
                    }
                    vz0 Q = oz6Var.Q(uy6Var2);
                    if (Q == null) {
                        if (!vz6Var2.g(uy6Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = Q.d();
                    }
                    oz6Var.B0();
                    oz6Var.B0();
                    oz6Var.B0();
                    au2 au2Var3 = (au2) qtVar2.get(uy6Var2);
                    ki8 ki8Var = au2Var3 != null ? au2Var3.e : null;
                    vz6Var2.t();
                    ki8 a = axe.a(ki8Var, vz6Var2.t.q());
                    kq5Var = L;
                    try {
                        ty6 ty6Var = uy6Var2.e;
                        ty6Var.getClass();
                        z = z4;
                        uy6Var = uy6Var2;
                        boolean z7 = z6;
                        vz6Var = vz6Var2;
                        qtVar = qtVar2;
                        int i4 = i2;
                        i = i3;
                        try {
                            ty6Var.h(i4, a0, a, z7, z2);
                            cvb cvbVar3 = z7 ? cvbVar2 : cvbVar;
                            g5c g5cVar4 = z2 ? g5cVar : g5cVar2;
                            oz6Var.B0();
                            au2 au2Var4 = (au2) qtVar.get(uy6Var);
                            if (au2Var4 != null) {
                                au2Var4.h = cvbVar3;
                                au2Var4.i = g5cVar4;
                            }
                        } catch (DeadObjectException unused) {
                            p17Var.b.g0(uy6Var);
                            i3 = i + 1;
                            z4 = z;
                            qtVar2 = qtVar;
                            L = kq5Var;
                            vz6Var2 = vz6Var;
                            z3 = true;
                        } catch (RemoteException e) {
                            e = e;
                            rid.g("MediaSessionImpl", "Exception in " + uy6Var, e);
                            i3 = i + 1;
                            z4 = z;
                            qtVar2 = qtVar;
                            L = kq5Var;
                            vz6Var2 = vz6Var;
                            z3 = true;
                        }
                    } catch (DeadObjectException unused2) {
                        vz6Var = vz6Var2;
                        z = z4;
                        qtVar = qtVar2;
                        i = i3;
                        uy6Var = uy6Var2;
                        p17Var.b.g0(uy6Var);
                        i3 = i + 1;
                        z4 = z;
                        qtVar2 = qtVar;
                        L = kq5Var;
                        vz6Var2 = vz6Var;
                        z3 = true;
                    } catch (RemoteException e2) {
                        e = e2;
                        vz6Var = vz6Var2;
                        z = z4;
                        qtVar = qtVar2;
                        i = i3;
                        uy6Var = uy6Var2;
                        rid.g("MediaSessionImpl", "Exception in " + uy6Var, e);
                        i3 = i + 1;
                        z4 = z;
                        qtVar2 = qtVar;
                        L = kq5Var;
                        vz6Var2 = vz6Var;
                        z3 = true;
                    }
                } else {
                    vz6Var = vz6Var2;
                    z = z4;
                    kq5Var = L;
                    qtVar = qtVar2;
                    i = i3;
                }
            } catch (DeadObjectException unused3) {
                vz6Var = vz6Var2;
                z = z4;
                kq5Var = L;
            } catch (RemoteException e3) {
                e = e3;
                vz6Var = vz6Var2;
                z = z4;
                kq5Var = L;
            }
            i3 = i + 1;
            z4 = z;
            qtVar2 = qtVar;
            L = kq5Var;
            vz6Var2 = vz6Var;
            z3 = true;
        }
        boolean z8 = z3;
        this.a = z8;
        this.b = z8;
    }
}
