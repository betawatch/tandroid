// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class uk7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ uk7(cq7 cq7Var, long j, long j2, ArrayList arrayList) {
        this.b = cq7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                qs7 messagesStorage = cq7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                cq7Var.getMessagesStorage().W1(j, -j, arrayList, messagesStorage.S0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                cq7 cq7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                cn.g3(new tk7(cq7Var2, arrayList2, j2, (byte) 1));
                qs7 messagesStorage2 = cq7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                cq7Var2.getMessagesStorage().W1(j3, j2, arrayList2, cq7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                gic gicVar = cq7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                gicVar.C(0, j4, j5, false);
                cq7Var.getMessagesStorage().n2(0, j4, j5, false);
                cq7Var.getNotificationCenter().k(v28.i5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ uk7(cq7 cq7Var, long j, ArrayList arrayList, long j2) {
        this.b = cq7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ uk7(cq7 cq7Var, ArrayList arrayList, long j, long j2) {
        this.b = cq7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
