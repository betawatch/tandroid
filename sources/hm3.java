// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im3 b;

    public /* synthetic */ hm3(im3 im3Var, byte b) {
        this.a = b;
        this.b = im3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im3 im3Var = this.b;
        switch (b) {
            case 0:
                im3Var.c = false;
                im3Var.b.run();
                ArrayList arrayList = im3Var.h;
                if (arrayList.isEmpty() || System.currentTimeMillis() - im3Var.f > 3600000) {
                    arrayList.clear();
                    im3Var.e = false;
                    im3Var.g = null;
                    im3Var.a();
                    break;
                }
                break;
            default:
                im3Var.i = false;
                break;
        }
    }
}
