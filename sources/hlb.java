// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class hlb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ oa0 e;

    public hlb(oa0 oa0Var, int i) {
        this.e = oa0Var;
        this.a = i;
    }

    public final void a() {
        oa0 oa0Var = this.e;
        gob gobVar = (gob) oa0Var.f;
        t84 t84Var = (t84) oa0Var.a;
        int v0 = t84Var.v0();
        if (!t84Var.s() || t84Var.h() == 1 || t84Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                gobVar.g(4);
            }
            this.c = false;
            return;
        }
        ((eob) oa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((o84) oa0Var.c).a.t1(new f84(2, new ilb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        gobVar.g(4);
        gobVar.a.sendEmptyMessageDelayed(4, i);
    }
}
