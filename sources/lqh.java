// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lqh extends ygf {
    public final AtomicReference c;
    public final mp9 d;

    public lqh(crh crhVar) {
        super((byte) 1);
        this.c = new AtomicReference(crhVar);
        this.d = new mp9(crhVar.i, (byte) 3);
    }

    @Override // ygf
    public final void T(vt vtVar, String str, String str2, boolean z) {
        crh crhVar = (crh) this.c.get();
        if (crhVar == null) {
            return;
        }
        crhVar.F = vtVar;
        crhVar.T = vtVar.a;
        crhVar.U = str2;
        crhVar.L = str;
        synchronized (crh.Y) {
        }
    }

    @Override // ygf
    public final void V(int i) {
        if (((crh) this.c.get()) == null) {
            return;
        }
        synchronized (crh.Y) {
        }
    }

    @Override // ygf
    public final void W(int i) {
        crh crhVar = (crh) this.c.get();
        if (crhVar != null) {
            crhVar.T = null;
            crhVar.U = null;
            crhVar.D(i);
            if (crhVar.H != null) {
                this.d.post(new yh0(crhVar, i, (byte) 6));
            }
        }
    }

    @Override // ygf
    public final void X(int i) {
        crh crhVar = (crh) this.c.get();
        if (crhVar == null) {
            return;
        }
        crhVar.D(i);
    }

    @Override // ygf
    public final void Y(qff qffVar) {
        crh crhVar = (crh) this.c.get();
        if (crhVar == null) {
            return;
        }
        crh.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new y15((Object) crhVar, (Object) qffVar, (byte) 25));
    }

    @Override // ygf
    public final void Z(int i) {
        crh crhVar = (crh) this.c.get();
        if (crhVar == null) {
            return;
        }
        crhVar.D(i);
    }

    @Override // ygf
    public final void a0(String str, byte[] bArr) {
        if (((crh) this.c.get()) == null) {
            return;
        }
        crh.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // ygf
    public final void c0(cgf cgfVar) {
        crh crhVar = (crh) this.c.get();
        if (crhVar == null) {
            return;
        }
        crh.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new y15((Object) crhVar, (Object) cgfVar, (byte) 24));
    }

    @Override // ygf
    public final void d0(int i) {
        crh crhVar = null;
        crh crhVar2 = (crh) this.c.getAndSet(null);
        if (crhVar2 != null) {
            crhVar2.R = -1;
            crhVar2.S = -1;
            crhVar2.F = null;
            crhVar2.L = null;
            crhVar2.P = 0.0d;
            crhVar2.E();
            crhVar2.M = false;
            crhVar2.Q = null;
            crhVar = crhVar2;
        }
        if (crhVar != null) {
            crh.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = crhVar.C.get();
                amf amfVar = crhVar.k;
                amfVar.sendMessage(amfVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override // ygf
    public final void e0(long j) {
        crh crhVar = (crh) this.c.get();
        if (crhVar == null) {
            return;
        }
        crhVar.C(0, j);
    }

    @Override // ygf
    public final void f0(int i, long j) {
        crh crhVar = (crh) this.c.get();
        if (crhVar == null) {
            return;
        }
        crhVar.C(i, j);
    }

    @Override // ygf
    public final void g0() {
        crh.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // ygf
    public final void i0(String str, String str2) {
        crh crhVar = (crh) this.c.get();
        if (crhVar == null) {
            return;
        }
        crh.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new p12(crhVar, str, str2, false, (byte) 10));
    }
}
