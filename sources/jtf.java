// default package

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jtf extends qjd {
    public final AtomicReference c;
    public final ag9 d;

    public jtf(auf aufVar) {
        super((byte) 1);
        this.c = new AtomicReference(aufVar);
        this.d = new ag9(aufVar.i, (byte) 3);
    }

    @Override // qjd
    public final void T(os osVar, String str, String str2, boolean z) {
        auf aufVar = (auf) this.c.get();
        if (aufVar == null) {
            return;
        }
        aufVar.F = osVar;
        aufVar.T = osVar.a;
        aufVar.U = str2;
        aufVar.L = str;
        synchronized (auf.Y) {
        }
    }

    @Override // qjd
    public final void V(int i) {
        if (((auf) this.c.get()) == null) {
            return;
        }
        synchronized (auf.Y) {
        }
    }

    @Override // qjd
    public final void W(int i) {
        auf aufVar = (auf) this.c.get();
        if (aufVar != null) {
            aufVar.T = null;
            aufVar.U = null;
            aufVar.D(i);
            if (aufVar.H != null) {
                this.d.post(new jg0(aufVar, i, (byte) 6));
            }
        }
    }

    @Override // qjd
    public final void X(int i) {
        auf aufVar = (auf) this.c.get();
        if (aufVar == null) {
            return;
        }
        aufVar.D(i);
    }

    @Override // qjd
    public final void Y(fid fidVar) {
        auf aufVar = (auf) this.c.get();
        if (aufVar == null) {
            return;
        }
        auf.X.b("onApplicationStatusChanged", new Object[0]);
        this.d.post(new xyd(aufVar, fidVar, (byte) 22));
    }

    @Override // qjd
    public final void Z(int i) {
        auf aufVar = (auf) this.c.get();
        if (aufVar == null) {
            return;
        }
        aufVar.D(i);
    }

    @Override // qjd
    public final void a0(String str, byte[] bArr) {
        if (((auf) this.c.get()) == null) {
            return;
        }
        auf.X.b("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // qjd
    public final void c0(rid ridVar) {
        auf aufVar = (auf) this.c.get();
        if (aufVar == null) {
            return;
        }
        auf.X.b("onDeviceStatusChanged", new Object[0]);
        this.d.post(new xyd(aufVar, ridVar, (byte) 21));
    }

    @Override // qjd
    public final void d0(int i) {
        auf aufVar = null;
        auf aufVar2 = (auf) this.c.getAndSet(null);
        if (aufVar2 != null) {
            aufVar2.R = -1;
            aufVar2.S = -1;
            aufVar2.F = null;
            aufVar2.L = null;
            aufVar2.P = 0.0d;
            aufVar2.E();
            aufVar2.M = false;
            aufVar2.Q = null;
            aufVar = aufVar2;
        }
        if (aufVar != null) {
            auf.X.b("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i));
            if (i != 0) {
                int i2 = aufVar.C.get();
                vod vodVar = aufVar.k;
                vodVar.sendMessage(vodVar.obtainMessage(6, i2, 2));
            }
        }
    }

    @Override // qjd
    public final void e0(long j) {
        auf aufVar = (auf) this.c.get();
        if (aufVar == null) {
            return;
        }
        aufVar.C(0, j);
    }

    @Override // qjd
    public final void f0(int i, long j) {
        auf aufVar = (auf) this.c.get();
        if (aufVar == null) {
            return;
        }
        aufVar.C(i, j);
    }

    @Override // qjd
    public final void g0() {
        auf.X.b("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // qjd
    public final void i0(String str, String str2) {
        auf aufVar = (auf) this.c.get();
        if (aufVar == null) {
            return;
        }
        auf.X.b("Receive (type=text, ns=%s) %s", str, str2);
        this.d.post(new b02(aufVar, str, str2, false, (byte) 10));
    }
}
