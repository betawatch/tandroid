// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class nda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ nda(qfa qfaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qfaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                qfaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                qfaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                qfaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
