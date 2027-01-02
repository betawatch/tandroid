// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class io0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ jlb b;

    public /* synthetic */ io0(bta btaVar, jlb jlbVar) {
        this.b = jlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jlb jlbVar = this.b;
        switch (b) {
            case 0:
                if (jlbVar != null) {
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    LaunchActivity.R().showAsSheet(new wp0(-jlbVar.id), th0Var);
                    break;
                }
                break;
            default:
                bta.i2(tza.k0(true, jlbVar));
                break;
        }
    }

    public /* synthetic */ io0(jlb jlbVar) {
        this.b = jlbVar;
    }
}
