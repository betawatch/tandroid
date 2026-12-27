// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class rma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ tbc c;
    public final /* synthetic */ long d;

    public /* synthetic */ rma(xoa xoaVar, tbc tbcVar, long j, byte b) {
        this.a = b;
        this.b = xoaVar;
        this.c = tbcVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        tbc tbcVar = this.c;
        xoa xoaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(tbcVar.message.id));
                xoaVar.getMessagesStorage().j2(-j, arrayList, true, -1, 0, false, null);
                break;
            default:
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(tbcVar.message.id));
                xoaVar.getMessagesStorage().j2(-j, arrayList2, true, -1, 0, false, null);
                break;
        }
    }
}
