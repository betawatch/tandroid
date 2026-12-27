// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ima implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ ima(xoa xoaVar, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = j;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        long j = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                xoaVar.getMessagesController().y3(arrayList, j);
                break;
            case 1:
                xoaVar.getMessagesController().y3(arrayList, j);
                break;
            default:
                xoaVar.getMessagesController().y3(arrayList, j);
                break;
        }
    }
}
