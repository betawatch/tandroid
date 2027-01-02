// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class e36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd2 b;
    public final /* synthetic */ l5 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ e e;

    public /* synthetic */ e36(wd2 wd2Var, l5 l5Var, long j, e eVar, byte b) {
        this.a = b;
        this.b = wd2Var;
        this.c = l5Var;
        this.d = j;
        this.e = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new e36(this.b, this.c, this.d, this.e, (byte) 1));
                break;
            default:
                l5 l5Var = this.c;
                int i = l5Var.a;
                rd7 w1 = rd7.w1(i);
                long j = this.d;
                long j2 = -j;
                jc2 i1 = w1.i1(j2, false, null);
                jlb O0 = rd7.w1(i).O0(Long.valueOf(j2));
                rd7.w1(i).n1(j);
                efi.l(O0, null, false, Boolean.valueOf(i1 == null || !i1.b.rtmp_stream), (LaunchActivity) this.b.h, this.e, l5Var);
                break;
        }
    }
}
