// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fti extends xjg {
    public final AtomicReference c;
    public final v99 d;

    public fti(wti wtiVar) {
        super((byte) 1);
        this.c = new AtomicReference(wtiVar);
        this.d = new v99(wtiVar.i, (byte) 3);
    }

    @Override // xjg
    public final void T(kt ktVar, String str, String str2, boolean z) {
        wti wtiVar = (wti) this.c.get();
        if (wtiVar == null) {
            return;
        }
        wtiVar.F = ktVar;
        wtiVar.T = ktVar.a;
        wtiVar.U = str2;
        wtiVar.L = str;
        synchronized (wti.Y) {
        }
    }

    @Override // xjg
    public final void V(int i) {
        if (((wti) this.c.get()) == null) {
            return;
        }
        synchronized (wti.Y) {
        }
    }

    @Override // xjg
    public final void W(int i) {
        wti wtiVar = (wti) this.c.get();
        if (wtiVar != null) {
            wtiVar.T = null;
            wtiVar.U = null;
            wtiVar.D(i);
            if (wtiVar.H != null) {
                this.d.post(new yg0(wtiVar, i, (byte) 6));
            }
        }
    }

    @Override // xjg
    public final void X(int i) {
        wti wtiVar = (wti) this.c.get();
        if (wtiVar == null) {
            return;
        }
        wtiVar.D(i);
    }

    @Override // xjg
    public final void Y(pig pigVar) {
        wti wtiVar = (wti) this.c.get();
        if (wtiVar == null) {
            return;
        }
        wti.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new qt4((Object) wtiVar, (Object) pigVar, (byte) 25));
    }

    @Override // xjg
    public final void Z(int i) {
        wti wtiVar = (wti) this.c.get();
        if (wtiVar == null) {
            return;
        }
        wtiVar.D(i);
    }

    @Override // xjg
    public final void a0(String str, byte[] bArr) {
        if (((wti) this.c.get()) == null) {
            return;
        }
        wti.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // xjg
    public final void c0(bjg bjgVar) {
        wti wtiVar = (wti) this.c.get();
        if (wtiVar == null) {
            return;
        }
        wti.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new qt4((Object) wtiVar, (Object) bjgVar, (byte) 24));
    }

    @Override // xjg
    public final void d0(int i) {
        wti wtiVar = null;
        wti wtiVar2 = (wti) this.c.getAndSet(null);
        if (wtiVar2 != null) {
            wtiVar2.R = -1;
            wtiVar2.S = -1;
            wtiVar2.F = null;
            wtiVar2.L = null;
            wtiVar2.P = 0.0d;
            wtiVar2.E();
            wtiVar2.M = false;
            wtiVar2.Q = null;
            wtiVar = wtiVar2;
        }
        if (wtiVar != null) {
            wti.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = wtiVar.C.get();
                bpg bpgVar = wtiVar.k;
                bpgVar.sendMessage(bpgVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override // xjg
    public final void e0(long j) {
        wti wtiVar = (wti) this.c.get();
        if (wtiVar == null) {
            return;
        }
        wtiVar.C(0, j);
    }

    @Override // xjg
    public final void f0(int i, long j) {
        wti wtiVar = (wti) this.c.get();
        if (wtiVar == null) {
            return;
        }
        wtiVar.C(i, j);
    }

    @Override // xjg
    public final void g0() {
        wti.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // xjg
    public final void i0(String str, String str2) {
        wti wtiVar = (wti) this.c.get();
        if (wtiVar == null) {
            return;
        }
        wti.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new gy1(wtiVar, str, str2, false, (byte) 10));
    }
}
