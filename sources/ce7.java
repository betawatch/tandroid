// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ ce7(ij7 ij7Var, long j, long j2, ArrayList arrayList) {
        this.b = ij7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                wl7 messagesStorage = ij7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                ij7Var.getMessagesStorage().V1(j, -j, arrayList, messagesStorage.R0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                ij7 ij7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                bm.f3(new be7(ij7Var2, arrayList2, j2, (byte) 1));
                wl7 messagesStorage2 = ij7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                ij7Var2.getMessagesStorage().V1(j3, j2, arrayList2, ij7Var2.getMessagesStorage().R0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                s8c s8cVar = ij7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                s8cVar.B(0, j4, j5, false);
                ij7Var.getMessagesStorage().m2(0, j4, j5, false);
                ij7Var.getNotificationCenter().k(ov7.e5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ ce7(ij7 ij7Var, long j, ArrayList arrayList, long j2) {
        this.b = ij7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ ce7(ij7 ij7Var, ArrayList arrayList, long j, long j2) {
        this.b = ij7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
