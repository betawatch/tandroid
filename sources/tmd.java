// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class tmd extends ned {
    public final /* synthetic */ and c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tmd(and andVar) {
        super((byte) 1);
        this.c = andVar;
    }

    @Override // ned
    public final void T(ws wsVar, String str, String str2, boolean z) {
        and andVar = this.c;
        andVar.u = wsVar;
        andVar.v = str;
        ihf ihfVar = new ihf(new Status(0, null, null, null), wsVar, str, str2, z);
        synchronized (andVar.s) {
            TaskCompletionSource taskCompletionSource = andVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(ihfVar);
            }
            andVar.p = null;
        }
    }

    @Override // ned
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // ned
    public final void W(int i) {
        and andVar = this.c;
        and.g(andVar, i);
        if (andVar.E != null) {
            and.k(andVar).post(new dmd(this, i, (byte) 2));
        }
    }

    @Override // ned
    public final void X(int i) {
        and.g(this.c, i);
    }

    @Override // ned
    public final void Y(cdd cddVar) {
        and.k(this.c).post(new zt4((Object) this, (Object) cddVar, (byte) 20));
    }

    @Override // ned
    public final void Z(int i) {
        and.g(this.c, i);
    }

    @Override // ned
    public final void b0(int i) {
        and.k(this.c).post(new dmd(this, i, (byte) 1));
    }

    @Override // ned
    public final void c0(odd oddVar) {
        and.k(this.c).post(new ttd(this, oddVar, (byte) 17));
    }

    @Override // ned
    public final void d0(int i) {
        and.k(this.c).post(new dmd(this, i, (byte) 0));
    }

    @Override // ned
    public final void e0(long j) {
        and.f(this.c, j, 0);
    }

    @Override // ned
    public final void f0(int i, long j) {
        and.f(this.c, j, i);
    }

    @Override // ned
    public final void h0(int i) {
        and.k(this.c).post(new dmd(this, i, (byte) 3));
    }

    @Override // ned
    public final void i0(String str, String str2) {
        and.H.b("Receive (type=text, ns=%s) %s", str, str2);
        and.k(this.c).post(new uz1(this, str, str2, false, (byte) 6));
    }
}
