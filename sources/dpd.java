// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dpd extends wgd {
    public final /* synthetic */ kpd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpd(kpd kpdVar) {
        super((byte) 1);
        this.c = kpdVar;
    }

    @Override // wgd
    public final void T(vr vrVar, String str, String str2, boolean z) {
        kpd kpdVar = this.c;
        kpdVar.u = vrVar;
        kpdVar.v = str;
        qjf qjfVar = new qjf(new Status(0, null, null, null), vrVar, str, str2, z);
        synchronized (kpdVar.s) {
            TaskCompletionSource taskCompletionSource = kpdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(qjfVar);
            }
            kpdVar.p = null;
        }
    }

    @Override // wgd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // wgd
    public final void W(int i) {
        kpd kpdVar = this.c;
        kpd.g(kpdVar, i);
        if (kpdVar.E != null) {
            kpd.k(kpdVar).post(new nod(this, i, (byte) 2));
        }
    }

    @Override // wgd
    public final void X(int i) {
        kpd.g(this.c, i);
    }

    @Override // wgd
    public final void Y(lfd lfdVar) {
        kpd.k(this.c).post(new wu4((Object) this, (Object) lfdVar, (byte) 20));
    }

    @Override // wgd
    public final void Z(int i) {
        kpd.g(this.c, i);
    }

    @Override // wgd
    public final void b0(int i) {
        kpd.k(this.c).post(new nod(this, i, (byte) 1));
    }

    @Override // wgd
    public final void c0(xfd xfdVar) {
        kpd.k(this.c).post(new dwd(this, xfdVar, (byte) 17));
    }

    @Override // wgd
    public final void d0(int i) {
        kpd.k(this.c).post(new nod(this, i, (byte) 0));
    }

    @Override // wgd
    public final void e0(long j) {
        kpd.f(this.c, j, 0);
    }

    @Override // wgd
    public final void f0(int i, long j) {
        kpd.f(this.c, j, i);
    }

    @Override // wgd
    public final void h0(int i) {
        kpd.k(this.c).post(new nod(this, i, (byte) 3));
    }

    @Override // wgd
    public final void i0(String str, String str2) {
        kpd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        kpd.k(this.c).post(new jz1(this, str, str2, false, (byte) 5));
    }
}
