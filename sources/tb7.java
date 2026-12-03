// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class tb7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ tb7(ah7 ah7Var, long j, long j2, ArrayList arrayList) {
        this.b = ah7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                pj7 messagesStorage = ah7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                ah7Var.getMessagesStorage().U1(j, -j, arrayList, messagesStorage.Q0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                ah7 ah7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                pl.e3(new sb7(ah7Var2, arrayList2, j2, (byte) 1));
                pj7 messagesStorage2 = ah7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                ah7Var2.getMessagesStorage().U1(j3, j2, arrayList2, ah7Var2.getMessagesStorage().Q0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                q4c q4cVar = ah7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                q4cVar.B(0, j4, j5, false);
                ah7Var.getMessagesStorage().k2(0, j4, j5, false);
                ah7Var.getNotificationCenter().k(es7.c5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ tb7(ah7 ah7Var, long j, ArrayList arrayList, long j2) {
        this.b = ah7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ tb7(ah7 ah7Var, ArrayList arrayList, long j, long j2) {
        this.b = ah7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
