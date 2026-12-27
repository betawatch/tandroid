// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rqf extends nif {
    public final /* synthetic */ yqf c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rqf(yqf yqfVar) {
        super((byte) 1);
        this.c = yqfVar;
    }

    @Override // nif
    public final void T(vt vtVar, String str, String str2, boolean z) {
        yqf yqfVar = this.c;
        yqfVar.u = vtVar;
        yqfVar.v = str;
        blh blhVar = new blh(new Status(0, null, null, null), vtVar, str, str2, z);
        synchronized (yqfVar.s) {
            TaskCompletionSource taskCompletionSource = yqfVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(blhVar);
            }
            yqfVar.p = null;
        }
    }

    @Override // nif
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // nif
    public final void W(int i) {
        yqf yqfVar = this.c;
        yqf.g(yqfVar, i);
        if (yqfVar.E != null) {
            yqf.k(yqfVar).post(new bqf(this, i, (byte) 2));
        }
    }

    @Override // nif
    public final void X(int i) {
        yqf.g(this.c, i);
    }

    @Override // nif
    public final void Y(fhf fhfVar) {
        yqf.k(this.c).post(new sxf(this, fhfVar, (byte) 18));
    }

    @Override // nif
    public final void Z(int i) {
        yqf.g(this.c, i);
    }

    @Override // nif
    public final void b0(int i) {
        yqf.k(this.c).post(new bqf(this, i, (byte) 1));
    }

    @Override // nif
    public final void c0(rhf rhfVar) {
        yqf.k(this.c).post(new z15((Object) this, (Object) rhfVar, (byte) 20));
    }

    @Override // nif
    public final void d0(int i) {
        yqf.k(this.c).post(new bqf(this, i, (byte) 0));
    }

    @Override // nif
    public final void e0(long j) {
        yqf.f(this.c, j, 0);
    }

    @Override // nif
    public final void f0(int i, long j) {
        yqf.f(this.c, j, i);
    }

    @Override // nif
    public final void h0(int i) {
        yqf.k(this.c).post(new bqf(this, i, (byte) 3));
    }

    @Override // nif
    public final void i0(String str, String str2) {
        yqf.H.b("Receive (type=text, ns=%s) %s", str, str2);
        yqf.k(this.c).post(new q12(this, str, str2, false, (byte) 5));
    }
}
