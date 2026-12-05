// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class trd extends kjd {
    public final /* synthetic */ asd c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public trd(asd asdVar) {
        super((byte) 1);
        this.c = asdVar;
    }

    @Override // kjd
    public final void T(js jsVar, String str, String str2, boolean z) {
        asd asdVar = this.c;
        asdVar.u = jsVar;
        asdVar.v = str;
        fmf fmfVar = new fmf(new Status(0, null, null, null), jsVar, str, str2, z);
        synchronized (asdVar.s) {
            TaskCompletionSource taskCompletionSource = asdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(fmfVar);
            }
            asdVar.p = null;
        }
    }

    @Override // kjd
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // kjd
    public final void W(int i) {
        asd asdVar = this.c;
        asd.g(asdVar, i);
        if (asdVar.E != null) {
            asd.k(asdVar).post(new drd(this, i, (byte) 2));
        }
    }

    @Override // kjd
    public final void X(int i) {
        asd.g(this.c, i);
    }

    @Override // kjd
    public final void Y(zhd zhdVar) {
        asd.k(this.c).post(new yv4((Object) this, (Object) zhdVar, (byte) 20));
    }

    @Override // kjd
    public final void Z(int i) {
        asd.g(this.c, i);
    }

    @Override // kjd
    public final void b0(int i) {
        asd.k(this.c).post(new drd(this, i, (byte) 1));
    }

    @Override // kjd
    public final void c0(lid lidVar) {
        asd.k(this.c).post(new syd(this, lidVar, (byte) 17));
    }

    @Override // kjd
    public final void d0(int i) {
        asd.k(this.c).post(new drd(this, i, (byte) 0));
    }

    @Override // kjd
    public final void e0(long j) {
        asd.f(this.c, j, 0);
    }

    @Override // kjd
    public final void f0(int i, long j) {
        asd.f(this.c, j, i);
    }

    @Override // kjd
    public final void h0(int i) {
        asd.k(this.c).post(new drd(this, i, (byte) 3));
    }

    @Override // kjd
    public final void i0(String str, String str2) {
        asd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        asd.k(this.c).post(new wz1(this, str, str2, false, (byte) 5));
    }
}
