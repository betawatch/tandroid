// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class dd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf b;

    public /* synthetic */ dd4(kf kfVar, byte b) {
        this.a = b;
        this.b = kfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kf kfVar = this.b;
        switch (b) {
            case 0:
                ((ld4) kfVar.c).a(kfVar.b, -4, (ArrayList) kfVar.d);
                break;
            case 1:
                ((ld4) kfVar.c).a(kfVar.b, -3, (ArrayList) kfVar.d);
                break;
            default:
                ((ld4) kfVar.c).a(kfVar.b, -4, (ArrayList) kfVar.d);
                break;
        }
    }
}
