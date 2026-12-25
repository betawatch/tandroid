// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg b;

    public /* synthetic */ pi4(xg xgVar, byte b) {
        this.a = b;
        this.b = xgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg xgVar = this.b;
        switch (b) {
            case 0:
                ((xi4) xgVar.c).a(xgVar.b, -4, (ArrayList) xgVar.d);
                break;
            case 1:
                ((xi4) xgVar.c).a(xgVar.b, -3, (ArrayList) xgVar.d);
                break;
            default:
                ((xi4) xgVar.c).a(xgVar.b, -4, (ArrayList) xgVar.d);
                break;
        }
    }
}
