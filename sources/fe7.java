// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ fe7(lj7 lj7Var, long j, long j2, ArrayList arrayList) {
        this.b = lj7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                zl7 messagesStorage = lj7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                lj7Var.getMessagesStorage().W1(j, -j, arrayList, messagesStorage.S0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                lj7 lj7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                bm.f3(new ee7(lj7Var2, arrayList2, j2, (byte) 1));
                zl7 messagesStorage2 = lj7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                lj7Var2.getMessagesStorage().W1(j3, j2, arrayList2, lj7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                z8c z8cVar = lj7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                z8cVar.B(0, j4, j5, false);
                lj7Var.getMessagesStorage().n2(0, j4, j5, false);
                lj7Var.getNotificationCenter().k(rv7.e5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ fe7(lj7 lj7Var, long j, ArrayList arrayList, long j2) {
        this.b = lj7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ fe7(lj7 lj7Var, ArrayList arrayList, long j, long j2) {
        this.b = lj7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
