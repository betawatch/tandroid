// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class sb7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ sb7(yg7 yg7Var, long j, long j2, ArrayList arrayList) {
        this.b = yg7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                oj7 messagesStorage = yg7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                yg7Var.getMessagesStorage().T1(j, -j, arrayList, messagesStorage.P0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                yg7 yg7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                ol.d3(new rb7(yg7Var2, arrayList2, j2, (byte) 1));
                oj7 messagesStorage2 = yg7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                yg7Var2.getMessagesStorage().T1(j3, j2, arrayList2, yg7Var2.getMessagesStorage().P0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                p4c p4cVar = yg7Var.getMessagesController().h4;
                long j4 = this.d;
                long j5 = this.e;
                p4cVar.B(0, j4, j5, false);
                yg7Var.getMessagesStorage().j2(0, j4, j5, false);
                yg7Var.getNotificationCenter().k(ds7.c5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ sb7(yg7 yg7Var, long j, ArrayList arrayList, long j2) {
        this.b = yg7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ sb7(yg7 yg7Var, ArrayList arrayList, long j, long j2) {
        this.b = yg7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
