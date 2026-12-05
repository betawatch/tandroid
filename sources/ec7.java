// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ec7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ ec7(kh7 kh7Var, long j, long j2, ArrayList arrayList) {
        this.b = kh7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                ak7 messagesStorage = kh7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                kh7Var.getMessagesStorage().U1(j, -j, arrayList, messagesStorage.Q0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                kh7 kh7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                pl.e3(new dc7(kh7Var2, arrayList2, j2, (byte) 1));
                ak7 messagesStorage2 = kh7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                kh7Var2.getMessagesStorage().U1(j3, j2, arrayList2, kh7Var2.getMessagesStorage().Q0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                e6c e6cVar = kh7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                e6cVar.B(0, j4, j5, false);
                kh7Var.getMessagesStorage().k2(0, j4, j5, false);
                kh7Var.getNotificationCenter().k(rt7.e5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ ec7(kh7 kh7Var, long j, ArrayList arrayList, long j2) {
        this.b = kh7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ ec7(kh7 kh7Var, ArrayList arrayList, long j, long j2) {
        this.b = kh7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
