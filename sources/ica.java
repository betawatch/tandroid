// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ica implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kea b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ ica(kea keaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = keaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        kea keaVar = this.b;
        switch (b) {
            case 0:
                keaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                keaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                keaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
