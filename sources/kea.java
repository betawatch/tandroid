// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class kea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nga b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ kea(nga ngaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ngaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        nga ngaVar = this.b;
        switch (b) {
            case 0:
                ngaVar.getMessagesController().t3(arrayList, j);
                break;
            case 1:
                ngaVar.getMessagesController().t3(arrayList, j);
                break;
            default:
                ngaVar.getMessagesController().t3(arrayList, j);
                break;
        }
    }
}
