// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class t97 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ t97(ye7 ye7Var, long j, long j2, ArrayList arrayList) {
        this.b = ye7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                nh7 messagesStorage = ye7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                ye7Var.getMessagesStorage().T1(j, -j, arrayList, messagesStorage.P0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                ye7 ye7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                hm.c3(new s97(ye7Var2, arrayList2, j2, (byte) 1));
                nh7 messagesStorage2 = ye7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                ye7Var2.getMessagesStorage().T1(j3, j2, arrayList2, ye7Var2.getMessagesStorage().P0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                s1c s1cVar = ye7Var.getMessagesController().h4;
                long j4 = this.d;
                long j5 = this.e;
                s1cVar.B(0, j4, j5, false);
                ye7Var.getMessagesStorage().j2(0, j4, j5, false);
                ye7Var.getNotificationCenter().k(op7.c5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ t97(ye7 ye7Var, long j, ArrayList arrayList, long j2) {
        this.b = ye7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ t97(ye7 ye7Var, ArrayList arrayList, long j, long j2) {
        this.b = ye7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
