// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cpf extends ygf {
    public final /* synthetic */ jpf c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cpf(jpf jpfVar) {
        super((byte) 1);
        this.c = jpfVar;
    }

    @Override // ygf
    public final void T(vt vtVar, String str, String str2, boolean z) {
        jpf jpfVar = this.c;
        jpfVar.u = vtVar;
        jpfVar.v = str;
        mjh mjhVar = new mjh(new Status(0, null, null, null), vtVar, str, str2, z);
        synchronized (jpfVar.s) {
            TaskCompletionSource taskCompletionSource = jpfVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(mjhVar);
            }
            jpfVar.p = null;
        }
    }

    @Override // ygf
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // ygf
    public final void W(int i) {
        jpf jpfVar = this.c;
        jpf.g(jpfVar, i);
        if (jpfVar.E != null) {
            jpf.k(jpfVar).post(new mof(this, i, (byte) 2));
        }
    }

    @Override // ygf
    public final void X(int i) {
        jpf.g(this.c, i);
    }

    @Override // ygf
    public final void Y(qff qffVar) {
        jpf.k(this.c).post(new dwf(this, qffVar, (byte) 18));
    }

    @Override // ygf
    public final void Z(int i) {
        jpf.g(this.c, i);
    }

    @Override // ygf
    public final void b0(int i) {
        jpf.k(this.c).post(new mof(this, i, (byte) 1));
    }

    @Override // ygf
    public final void c0(cgf cgfVar) {
        jpf.k(this.c).post(new y15((Object) this, (Object) cgfVar, (byte) 20));
    }

    @Override // ygf
    public final void d0(int i) {
        jpf.k(this.c).post(new mof(this, i, (byte) 0));
    }

    @Override // ygf
    public final void e0(long j) {
        jpf.f(this.c, j, 0);
    }

    @Override // ygf
    public final void f0(int i, long j) {
        jpf.f(this.c, j, i);
    }

    @Override // ygf
    public final void h0(int i) {
        jpf.k(this.c).post(new mof(this, i, (byte) 3));
    }

    @Override // ygf
    public final void i0(String str, String str2) {
        jpf.H.b("Receive (type=text, ns=%s) %s", str, str2);
        jpf.k(this.c).post(new p12(this, str, str2, false, (byte) 5));
    }
}
