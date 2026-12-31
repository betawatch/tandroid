// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ab7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ ab7(gg7 gg7Var, long j, long j2, ArrayList arrayList) {
        this.b = gg7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                wi7 messagesStorage = gg7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                gg7Var.getMessagesStorage().Y1(j, -j, arrayList, messagesStorage.U0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                gg7 gg7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                pm.h3(new za7(gg7Var2, arrayList2, j2, (byte) 1));
                wi7 messagesStorage2 = gg7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.H(arrayList2, j3);
                gg7Var2.getMessagesStorage().Y1(j3, j2, arrayList2, gg7Var2.getMessagesStorage().U0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                r5f r5fVar = gg7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                r5fVar.C(0, j4, j5, false);
                gg7Var.getMessagesStorage().p2(0, j4, j5, false);
                gg7Var.getNotificationCenter().k(ws7.i5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ ab7(gg7 gg7Var, long j, ArrayList arrayList, long j2) {
        this.b = gg7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ ab7(gg7 gg7Var, ArrayList arrayList, long j, long j2) {
        this.b = gg7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
