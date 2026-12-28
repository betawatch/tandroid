// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ tub b;

    public /* synthetic */ ro0(c3b c3bVar, tub tubVar) {
        this.b = tubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tub tubVar = this.b;
        switch (b) {
            case 0:
                if (tubVar != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    LaunchActivity.R().showAsSheet(new hq0(-tubVar.id), ai0Var);
                    break;
                }
                break;
            default:
                c3b.h2(z9b.m0(tubVar, true));
                break;
        }
    }

    public /* synthetic */ ro0(tub tubVar) {
        this.b = tubVar;
    }
}
