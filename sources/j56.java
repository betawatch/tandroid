// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class j56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re2 b;
    public final /* synthetic */ l5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ j56(re2 re2Var, l5 l5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = re2Var;
        this.c = l5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new j56(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                l5 l5Var = this.c;
                int i = l5Var.a;
                gg7 w1 = gg7.w1(i);
                long j = this.d;
                long j2 = -j;
                ed2 i1 = w1.i1(j2, false, null);
                iqb O0 = gg7.w1(i).O0(Long.valueOf(j2));
                gg7.w1(i).n1(j);
                pei.l(O0, null, false, Boolean.valueOf(i1 == null || !i1.b.rtmp_stream), (LaunchActivity) this.b.h, this.e, l5Var);
                break;
        }
    }
}
