// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ie7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ ie7(oj7 oj7Var, long j, long j2, ArrayList arrayList) {
        this.b = oj7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                cm7 messagesStorage = oj7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                oj7Var.getMessagesStorage().W1(j, -j, arrayList, messagesStorage.S0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                oj7 oj7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                bm.f3(new he7(oj7Var2, arrayList2, j2, (byte) 1));
                cm7 messagesStorage2 = oj7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                oj7Var2.getMessagesStorage().W1(j3, j2, arrayList2, oj7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                d9c d9cVar = oj7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                d9cVar.B(0, j4, j5, false);
                oj7Var.getMessagesStorage().n2(0, j4, j5, false);
                oj7Var.getNotificationCenter().k(uv7.e5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ ie7(oj7 oj7Var, long j, ArrayList arrayList, long j2) {
        this.b = oj7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ ie7(oj7 oj7Var, ArrayList arrayList, long j, long j2) {
        this.b = oj7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
