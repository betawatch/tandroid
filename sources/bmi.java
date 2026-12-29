// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class bmi extends ocg {
    public final AtomicReference c;
    public final yi9 d;

    public bmi(smi smiVar) {
        super((byte) 1);
        this.c = new AtomicReference(smiVar);
        this.d = new yi9(smiVar.i, (byte) 3);
    }

    @Override // ocg
    public final void T(ht htVar, String str, String str2, boolean z) {
        smi smiVar = (smi) this.c.get();
        if (smiVar == null) {
            return;
        }
        smiVar.F = htVar;
        smiVar.T = htVar.a;
        smiVar.U = str2;
        smiVar.L = str;
        synchronized (smi.Y) {
        }
    }

    @Override // ocg
    public final void V(int i) {
        if (((smi) this.c.get()) == null) {
            return;
        }
        synchronized (smi.Y) {
        }
    }

    @Override // ocg
    public final void W(int i) {
        smi smiVar = (smi) this.c.get();
        if (smiVar != null) {
            smiVar.T = null;
            smiVar.U = null;
            smiVar.D(i);
            if (smiVar.H != null) {
                this.d.post(new fh0(smiVar, i, (byte) 6));
            }
        }
    }

    @Override // ocg
    public final void X(int i) {
        smi smiVar = (smi) this.c.get();
        if (smiVar == null) {
            return;
        }
        smiVar.D(i);
    }

    @Override // ocg
    public final void Y(fbg fbgVar) {
        smi smiVar = (smi) this.c.get();
        if (smiVar == null) {
            return;
        }
        smi.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new ay4((Object) smiVar, (Object) fbgVar, (byte) 25));
    }

    @Override // ocg
    public final void Z(int i) {
        smi smiVar = (smi) this.c.get();
        if (smiVar == null) {
            return;
        }
        smiVar.D(i);
    }

    @Override // ocg
    public final void a0(String str, byte[] bArr) {
        if (((smi) this.c.get()) == null) {
            return;
        }
        smi.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // ocg
    public final void c0(rbg rbgVar) {
        smi smiVar = (smi) this.c.get();
        if (smiVar == null) {
            return;
        }
        smi.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new ay4((Object) smiVar, (Object) rbgVar, (byte) 24));
    }

    @Override // ocg
    public final void d0(int i) {
        smi smiVar = null;
        smi smiVar2 = (smi) this.c.getAndSet(null);
        if (smiVar2 != null) {
            smiVar2.R = -1;
            smiVar2.S = -1;
            smiVar2.F = null;
            smiVar2.L = null;
            smiVar2.P = 0.0d;
            smiVar2.E();
            smiVar2.M = false;
            smiVar2.Q = null;
            smiVar = smiVar2;
        }
        if (smiVar != null) {
            smi.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = smiVar.C.get();
                rhg rhgVar = smiVar.k;
                rhgVar.sendMessage(rhgVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override // ocg
    public final void e0(long j) {
        smi smiVar = (smi) this.c.get();
        if (smiVar == null) {
            return;
        }
        smiVar.C(0, j);
    }

    @Override // ocg
    public final void f0(int i, long j) {
        smi smiVar = (smi) this.c.get();
        if (smiVar == null) {
            return;
        }
        smiVar.C(i, j);
    }

    @Override // ocg
    public final void g0() {
        smi.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // ocg
    public final void i0(String str, String str2) {
        smi smiVar = (smi) this.c.get();
        if (smiVar == null) {
            return;
        }
        smi.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new wz1(smiVar, str, str2, false, (byte) 10));
    }
}
