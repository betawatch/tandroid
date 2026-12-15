// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pud extends imd {
    public final /* synthetic */ wud c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pud(wud wudVar) {
        super((byte) 1);
        this.c = wudVar;
    }

    @Override // imd
    public final void T(vs vsVar, String str, String str2, boolean z) {
        wud wudVar = this.c;
        wudVar.u = vsVar;
        wudVar.v = str;
        cpf cpfVar = new cpf(new Status(0, null, null, null), vsVar, str, str2, z);
        synchronized (wudVar.s) {
            TaskCompletionSource taskCompletionSource = wudVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(cpfVar);
            }
            wudVar.p = null;
        }
    }

    @Override // imd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // imd
    public final void W(int i) {
        wud wudVar = this.c;
        wud.g(wudVar, i);
        if (wudVar.E != null) {
            wud.k(wudVar).post(new ztd(this, i, (byte) 2));
        }
    }

    @Override // imd
    public final void X(int i) {
        wud.g(this.c, i);
    }

    @Override // imd
    public final void Y(xkd xkdVar) {
        wud.k(this.c).post(new yw4((Object) this, (Object) xkdVar, (byte) 20));
    }

    @Override // imd
    public final void Z(int i) {
        wud.g(this.c, i);
    }

    @Override // imd
    public final void b0(int i) {
        wud.k(this.c).post(new ztd(this, i, (byte) 1));
    }

    @Override // imd
    public final void c0(jld jldVar) {
        wud.k(this.c).post(new p1e(this, jldVar, (byte) 17));
    }

    @Override // imd
    public final void d0(int i) {
        wud.k(this.c).post(new ztd(this, i, (byte) 0));
    }

    @Override // imd
    public final void e0(long j) {
        wud.f(this.c, j, 0);
    }

    @Override // imd
    public final void f0(int i, long j) {
        wud.f(this.c, j, i);
    }

    @Override // imd
    public final void h0(int i) {
        wud.k(this.c).post(new ztd(this, i, (byte) 3));
    }

    @Override // imd
    public final void i0(String str, String str2) {
        wud.H.b("Receive (type=text, ns=%s) %s", str, str2);
        wud.k(this.c).post(new b02(this, str, str2, false, (byte) 5));
    }
}
