// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class b6e extends xxd {
    public final /* synthetic */ i6e c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6e(i6e i6eVar) {
        super((byte) 1);
        this.c = i6eVar;
    }

    @Override // xxd
    public final void T(xt xtVar, String str, String str2, boolean z) {
        i6e i6eVar = this.c;
        i6eVar.u = xtVar;
        i6eVar.v = str;
        m0g m0gVar = new m0g(new Status(0, null, null, null), xtVar, str, str2, z);
        synchronized (i6eVar.s) {
            TaskCompletionSource taskCompletionSource = i6eVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(m0gVar);
            }
            i6eVar.p = null;
        }
    }

    @Override // xxd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // xxd
    public final void W(int i) {
        i6e i6eVar = this.c;
        i6e.g(i6eVar, i);
        if (i6eVar.E != null) {
            i6e.k(i6eVar).post(new l5e(this, i, (byte) 2));
        }
    }

    @Override // xxd
    public final void X(int i) {
        i6e.g(this.c, i);
    }

    @Override // xxd
    public final void Y(pwd pwdVar) {
        i6e.k(this.c).post(new dde(this, pwdVar, (byte) 18));
    }

    @Override // xxd
    public final void Z(int i) {
        i6e.g(this.c, i);
    }

    @Override // xxd
    public final void b0(int i) {
        i6e.k(this.c).post(new l5e(this, i, (byte) 1));
    }

    @Override // xxd
    public final void c0(bxd bxdVar) {
        i6e.k(this.c).post(new d25((Object) this, (Object) bxdVar, (byte) 20));
    }

    @Override // xxd
    public final void d0(int i) {
        i6e.k(this.c).post(new l5e(this, i, (byte) 0));
    }

    @Override // xxd
    public final void e0(long j) {
        i6e.f(this.c, j, 0);
    }

    @Override // xxd
    public final void f0(int i, long j) {
        i6e.f(this.c, j, i);
    }

    @Override // xxd
    public final void h0(int i) {
        i6e.k(this.c).post(new l5e(this, i, (byte) 3));
    }

    @Override // xxd
    public final void i0(String str, String str2) {
        i6e.H.b("Receive (type=text, ns=%s) %s", str, str2);
        i6e.k(this.c).post(new v12(this, str, str2, false, (byte) 5));
    }
}
