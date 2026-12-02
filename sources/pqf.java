// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class pqf extends xgd {
    public final AtomicReference c;
    public final vd9 d;

    public pqf(grf grfVar) {
        super((byte) 1);
        this.c = new AtomicReference(grfVar);
        this.d = new vd9(grfVar.i, (byte) 3);
    }

    @Override // xgd
    public final void T(vr vrVar, String str, String str2, boolean z) {
        grf grfVar = (grf) this.c.get();
        if (grfVar == null) {
            return;
        }
        grfVar.F = vrVar;
        grfVar.T = vrVar.a;
        grfVar.U = str2;
        grfVar.L = str;
        synchronized (grf.Y) {
        }
    }

    @Override // xgd
    public final void V(int i) {
        if (((grf) this.c.get()) == null) {
            return;
        }
        synchronized (grf.Y) {
        }
    }

    @Override // xgd
    public final void W(int i) {
        grf grfVar = (grf) this.c.get();
        if (grfVar != null) {
            grfVar.T = null;
            grfVar.U = null;
            grfVar.D(i);
            if (grfVar.H != null) {
                this.d.post(new qf0(grfVar, i, (byte) 6));
            }
        }
    }

    @Override // xgd
    public final void X(int i) {
        grf grfVar = (grf) this.c.get();
        if (grfVar == null) {
            return;
        }
        grfVar.D(i);
    }

    @Override // xgd
    public final void Y(mfd mfdVar) {
        grf grfVar = (grf) this.c.get();
        if (grfVar == null) {
            return;
        }
        grf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new ewd(grfVar, mfdVar, (byte) 22));
    }

    @Override // xgd
    public final void Z(int i) {
        grf grfVar = (grf) this.c.get();
        if (grfVar == null) {
            return;
        }
        grfVar.D(i);
    }

    @Override // xgd
    public final void a0(String str, byte[] bArr) {
        if (((grf) this.c.get()) == null) {
            return;
        }
        grf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // xgd
    public final void c0(yfd yfdVar) {
        grf grfVar = (grf) this.c.get();
        if (grfVar == null) {
            return;
        }
        grf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new ewd(grfVar, yfdVar, (byte) 21));
    }

    @Override // xgd
    public final void d0(int i) {
        grf grfVar = null;
        grf grfVar2 = (grf) this.c.getAndSet(null);
        if (grfVar2 != null) {
            grfVar2.R = -1;
            grfVar2.S = -1;
            grfVar2.F = null;
            grfVar2.L = null;
            grfVar2.P = 0.0d;
            grfVar2.E();
            grfVar2.M = false;
            grfVar2.Q = null;
            grfVar = grfVar2;
        }
        if (grfVar != null) {
            grf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = grfVar.C.get();
                bmd bmdVar = grfVar.k;
                bmdVar.sendMessage(bmdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override // xgd
    public final void e0(long j) {
        grf grfVar = (grf) this.c.get();
        if (grfVar == null) {
            return;
        }
        grfVar.C(0, j);
    }

    @Override // xgd
    public final void f0(int i, long j) {
        grf grfVar = (grf) this.c.get();
        if (grfVar == null) {
            return;
        }
        grfVar.C(i, j);
    }

    @Override // xgd
    public final void g0() {
        grf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // xgd
    public final void i0(String str, String str2) {
        grf grfVar = (grf) this.c.get();
        if (grfVar == null) {
            return;
        }
        grf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new jz1(grfVar, str, str2, false, (byte) 10));
    }
}
