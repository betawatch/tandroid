// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class bjb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ aa0 e;

    public bjb(aa0 aa0Var, int i) {
        this.e = aa0Var;
        this.a = i;
    }

    public final void a() {
        aa0 aa0Var = this.e;
        amb ambVar = (amb) aa0Var.f;
        y74 y74Var = (y74) aa0Var.a;
        int v0 = y74Var.v0();
        if (!y74Var.s() || y74Var.h() == 1 || y74Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                ambVar.g(4);
            }
            this.c = false;
            return;
        }
        ((ylb) aa0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((t74) aa0Var.c).a.t1(new k74(2, new cjb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        ambVar.g(4);
        ambVar.a.sendEmptyMessageDelayed(4, i);
    }
}
