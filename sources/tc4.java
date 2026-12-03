// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kf b;

    public /* synthetic */ tc4(kf kfVar, byte b) {
        this.a = b;
        this.b = kfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kf kfVar = this.b;
        switch (b) {
            case 0:
                ((bd4) kfVar.c).a(kfVar.b, -4, (ArrayList) kfVar.d);
                break;
            case 1:
                ((bd4) kfVar.c).a(kfVar.b, -3, (ArrayList) kfVar.d);
                break;
            default:
                ((bd4) kfVar.c).a(kfVar.b, -4, (ArrayList) kfVar.d);
                break;
        }
    }
}
