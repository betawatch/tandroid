// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ksd extends bkd {
    public final /* synthetic */ rsd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ksd(rsd rsdVar) {
        super((byte) 1);
        this.c = rsdVar;
    }

    @Override // bkd
    public final void T(us usVar, String str, String str2, boolean z) {
        rsd rsdVar = this.c;
        rsdVar.u = usVar;
        rsdVar.v = str;
        wmf wmfVar = new wmf(new Status(0, null, null, null), usVar, str, str2, z);
        synchronized (rsdVar.s) {
            TaskCompletionSource taskCompletionSource = rsdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(wmfVar);
            }
            rsdVar.p = null;
        }
    }

    @Override // bkd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // bkd
    public final void W(int i) {
        rsd rsdVar = this.c;
        rsd.g(rsdVar, i);
        if (rsdVar.E != null) {
            rsd.k(rsdVar).post(new urd(this, i, (byte) 2));
        }
    }

    @Override // bkd
    public final void X(int i) {
        rsd.g(this.c, i);
    }

    @Override // bkd
    public final void Y(qid qidVar) {
        rsd.k(this.c).post(new gw4((Object) this, (Object) qidVar, (byte) 20));
    }

    @Override // bkd
    public final void Z(int i) {
        rsd.g(this.c, i);
    }

    @Override // bkd
    public final void b0(int i) {
        rsd.k(this.c).post(new urd(this, i, (byte) 1));
    }

    @Override // bkd
    public final void c0(cjd cjdVar) {
        rsd.k(this.c).post(new jzd(this, cjdVar, (byte) 17));
    }

    @Override // bkd
    public final void d0(int i) {
        rsd.k(this.c).post(new urd(this, i, (byte) 0));
    }

    @Override // bkd
    public final void e0(long j) {
        rsd.f(this.c, j, 0);
    }

    @Override // bkd
    public final void f0(int i, long j) {
        rsd.f(this.c, j, i);
    }

    @Override // bkd
    public final void h0(int i) {
        rsd.k(this.c).post(new urd(this, i, (byte) 3));
    }

    @Override // bkd
    public final void i0(String str, String str2) {
        rsd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        rsd.k(this.c).post(new b02(this, str, str2, false, (byte) 5));
    }
}
