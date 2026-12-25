// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class qma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ epa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ qma(epa epaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = epaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        epa epaVar = this.b;
        switch (b) {
            case 0:
                epaVar.getMessagesController().y3(arrayList, j);
                break;
            case 1:
                epaVar.getMessagesController().y3(arrayList, j);
                break;
            default:
                epaVar.getMessagesController().y3(arrayList, j);
                break;
        }
    }
}
