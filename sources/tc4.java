// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
