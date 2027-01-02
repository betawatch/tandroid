// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bsg extends xjg {
    public final /* synthetic */ isg c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bsg(isg isgVar) {
        super((byte) 1);
        this.c = isgVar;
    }

    @Override // xjg
    public final void T(kt ktVar, String str, String str2, boolean z) {
        isg isgVar = this.c;
        isgVar.u = ktVar;
        isgVar.v = str;
        imi imiVar = new imi(new Status(0, null, null, null), ktVar, str, str2, z);
        synchronized (isgVar.s) {
            TaskCompletionSource taskCompletionSource = isgVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(imiVar);
            }
            isgVar.p = null;
        }
    }

    @Override // xjg
    public final void V(int i) {
        this.c.i(i);
    }

    @Override // xjg
    public final void W(int i) {
        isg isgVar = this.c;
        isg.g(isgVar, i);
        if (isgVar.E != null) {
            isg.k(isgVar).post(new lrg(this, i, (byte) 2));
        }
    }

    @Override // xjg
    public final void X(int i) {
        isg.g(this.c, i);
    }

    @Override // xjg
    public final void Y(pig pigVar) {
        isg.k(this.c).post(new azg(this, pigVar, (byte) 18));
    }

    @Override // xjg
    public final void Z(int i) {
        isg.g(this.c, i);
    }

    @Override // xjg
    public final void b0(int i) {
        isg.k(this.c).post(new lrg(this, i, (byte) 1));
    }

    @Override // xjg
    public final void c0(bjg bjgVar) {
        isg.k(this.c).post(new qt4((Object) this, (Object) bjgVar, (byte) 20));
    }

    @Override // xjg
    public final void d0(int i) {
        isg.k(this.c).post(new lrg(this, i, (byte) 0));
    }

    @Override // xjg
    public final void e0(long j) {
        isg.f(this.c, j, 0);
    }

    @Override // xjg
    public final void f0(int i, long j) {
        isg.f(this.c, j, i);
    }

    @Override // xjg
    public final void h0(int i) {
        isg.k(this.c).post(new lrg(this, i, (byte) 3));
    }

    @Override // xjg
    public final void i0(String str, String str2) {
        isg.H.b("Receive (type=text, ns=%s) %s", str, str2);
        isg.k(this.c).post(new gy1(this, str, str2, false, (byte) 5));
    }
}
