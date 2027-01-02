// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kbb {
    public final int a;
    public int b;
    public boolean c;
    public long d;
    public final /* synthetic */ mb0 e;

    public kbb(mb0 mb0Var, int i) {
        this.e = mb0Var;
        this.a = i;
    }

    public final void a() {
        mb0 mb0Var = this.e;
        reb rebVar = (reb) mb0Var.f;
        m64 m64Var = (m64) mb0Var.a;
        int v0 = m64Var.v0();
        if (!m64Var.s() || m64Var.h() == 1 || m64Var.h() == 4 || v0 == 0 || v0 == 1) {
            if (this.c) {
                rebVar.i(4);
            }
            this.c = false;
            return;
        }
        ((peb) mb0Var.d).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = this.c;
        int i = this.a;
        if (z && this.b == v0) {
            if (elapsedRealtime - this.d >= i) {
                ((g64) mb0Var.c).a.w1(new v54(2, new lbb(4, i), 1003));
                return;
            }
            return;
        }
        this.c = true;
        this.d = elapsedRealtime;
        this.b = v0;
        rebVar.i(4);
        rebVar.k(4, i);
    }
}
