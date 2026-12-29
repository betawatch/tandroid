// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro0 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ bxb b;

    public /* synthetic */ ro0(v4b v4bVar, bxb bxbVar) {
        this.b = bxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bxb bxbVar = this.b;
        switch (b) {
            case 0:
                if (bxbVar != null) {
                    ai0 ai0Var = new ai0();
                    ai0Var.a = true;
                    LaunchActivity.R().showAsSheet(new hq0(-bxbVar.id), ai0Var);
                    break;
                }
                break;
            default:
                v4b.h2(sbb.m0(bxbVar, true));
                break;
        }
    }

    public /* synthetic */ ro0(bxb bxbVar) {
        this.b = bxbVar;
    }
}
