// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class aba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dda b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ aba(dda ddaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ddaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        dda ddaVar = this.b;
        switch (b) {
            case 0:
                ddaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                ddaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                ddaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
