// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ iqb b;

    public /* synthetic */ lo0(zxa zxaVar, iqb iqbVar) {
        this.b = iqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.b;
        switch (b) {
            case 0:
                if (iqbVar != null) {
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    LaunchActivity.R().showAsSheet(new zp0(-iqbVar.id), uh0Var);
                    break;
                }
                break;
            default:
                zxa.i2(t4b.l0(true, iqbVar));
                break;
        }
    }

    public /* synthetic */ lo0(iqb iqbVar) {
        this.b = iqbVar;
    }
}
