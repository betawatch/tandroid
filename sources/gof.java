// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class gof extends ned {
    public final AtomicReference c;
    public final tb9 d;

    public gof(xof xofVar) {
        super((byte) 1);
        this.c = new AtomicReference(xofVar);
        this.d = new tb9(xofVar.i, (byte) 3);
    }

    @Override // ned
    public final void T(ws wsVar, String str, String str2, boolean z) {
        xof xofVar = (xof) this.c.get();
        if (xofVar == null) {
            return;
        }
        xofVar.F = wsVar;
        xofVar.T = wsVar.a;
        xofVar.U = str2;
        xofVar.L = str;
        synchronized (xof.Y) {
        }
    }

    @Override // ned
    public final void V(int i) {
        if (((xof) this.c.get()) == null) {
            return;
        }
        synchronized (xof.Y) {
        }
    }

    @Override // ned
    public final void W(int i) {
        xof xofVar = (xof) this.c.get();
        if (xofVar != null) {
            xofVar.T = null;
            xofVar.U = null;
            xofVar.D(i);
            if (xofVar.H != null) {
                this.d.post(new gg0(xofVar, i, (byte) 6));
            }
        }
    }

    @Override // ned
    public final void X(int i) {
        xof xofVar = (xof) this.c.get();
        if (xofVar == null) {
            return;
        }
        xofVar.D(i);
    }

    @Override // ned
    public final void Y(cdd cddVar) {
        xof xofVar = (xof) this.c.get();
        if (xofVar == null) {
            return;
        }
        xof.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new ttd(xofVar, cddVar, (byte) 22));
    }

    @Override // ned
    public final void Z(int i) {
        xof xofVar = (xof) this.c.get();
        if (xofVar == null) {
            return;
        }
        xofVar.D(i);
    }

    @Override // ned
    public final void a0(String str, byte[] bArr) {
        if (((xof) this.c.get()) == null) {
            return;
        }
        xof.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // ned
    public final void c0(odd oddVar) {
        xof xofVar = (xof) this.c.get();
        if (xofVar == null) {
            return;
        }
        xof.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new ttd(xofVar, oddVar, (byte) 21));
    }

    @Override // ned
    public final void d0(int i) {
        xof xofVar = null;
        xof xofVar2 = (xof) this.c.getAndSet(null);
        if (xofVar2 != null) {
            xofVar2.R = -1;
            xofVar2.S = -1;
            xofVar2.F = null;
            xofVar2.L = null;
            xofVar2.P = 0.0d;
            xofVar2.E();
            xofVar2.M = false;
            xofVar2.Q = null;
            xofVar = xofVar2;
        }
        if (xofVar != null) {
            xof.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = xofVar.C.get();
                rjd rjdVar = xofVar.k;
                rjdVar.sendMessage(rjdVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override // ned
    public final void e0(long j) {
        xof xofVar = (xof) this.c.get();
        if (xofVar == null) {
            return;
        }
        xofVar.C(0, j);
    }

    @Override // ned
    public final void f0(int i, long j) {
        xof xofVar = (xof) this.c.get();
        if (xofVar == null) {
            return;
        }
        xofVar.C(i, j);
    }

    @Override // ned
    public final void g0() {
        xof.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // ned
    public final void i0(String str, String str2) {
        xof xofVar = (xof) this.c.get();
        if (xofVar == null) {
            return;
        }
        xof.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new uz1(xofVar, str, str2, false, (byte) 11));
    }
}
