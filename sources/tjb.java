// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class tjb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ na0 e;

    public tjb(na0 na0Var, int i) {
        this.e = na0Var;
        this.a = i;
    }

    public final void a() {
        na0 na0Var = this.e;
        smb smbVar = (smb) na0Var.f;
        t84 t84Var = (t84) na0Var.a;
        int v0 = t84Var.v0();
        if (!t84Var.s() || t84Var.h() == 1 || t84Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                smbVar.g(4);
            }
            this.c = false;
            return;
        }
        ((qmb) na0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((o84) na0Var.c).a.t1(new f84(2, new ujb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        smbVar.g(4);
        smbVar.a.sendEmptyMessageDelayed(4, i);
    }
}
