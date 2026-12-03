// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
