// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class k7e extends gzd {
    public final /* synthetic */ r7e c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7e(r7e r7eVar) {
        super((byte) 1);
        this.c = r7eVar;
    }

    @Override // gzd
    public final void T(xt xtVar, String str, String str2, boolean z) {
        r7e r7eVar = this.c;
        r7eVar.u = xtVar;
        r7eVar.v = str;
        v1g v1gVar = new v1g(new Status(0, null, null, null), xtVar, str, str2, z);
        synchronized (r7eVar.s) {
            TaskCompletionSource taskCompletionSource = r7eVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(v1gVar);
            }
            r7eVar.p = null;
        }
    }

    @Override // gzd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // gzd
    public final void W(int i) {
        r7e r7eVar = this.c;
        r7e.g(r7eVar, i);
        if (r7eVar.E != null) {
            r7e.k(r7eVar).post(new u6e(this, i, (byte) 2));
        }
    }

    @Override // gzd
    public final void X(int i) {
        r7e.g(this.c, i);
    }

    @Override // gzd
    public final void Y(yxd yxdVar) {
        r7e.k(this.c).post(new mee(this, yxdVar, (byte) 18));
    }

    @Override // gzd
    public final void Z(int i) {
        r7e.g(this.c, i);
    }

    @Override // gzd
    public final void b0(int i) {
        r7e.k(this.c).post(new u6e(this, i, (byte) 1));
    }

    @Override // gzd
    public final void c0(kyd kydVar) {
        r7e.k(this.c).post(new f25((Object) this, (Object) kydVar, (byte) 20));
    }

    @Override // gzd
    public final void d0(int i) {
        r7e.k(this.c).post(new u6e(this, i, (byte) 0));
    }

    @Override // gzd
    public final void e0(long j) {
        r7e.f(this.c, j, 0);
    }

    @Override // gzd
    public final void f0(int i, long j) {
        r7e.f(this.c, j, i);
    }

    @Override // gzd
    public final void h0(int i) {
        r7e.k(this.c).post(new u6e(this, i, (byte) 3));
    }

    @Override // gzd
    public final void i0(String str, String str2) {
        r7e.H.b("Receive (type=text, ns=%s) %s", str, str2);
        r7e.k(this.c).post(new x12(this, str, str2, false, (byte) 5));
    }
}
