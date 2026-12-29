// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class df7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ df7(mk7 mk7Var, long j, long j2, ArrayList arrayList) {
        this.b = mk7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                cn7 messagesStorage = mk7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                mk7Var.getMessagesStorage().Y1(j, -j, arrayList, messagesStorage.U0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                mk7 mk7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                nm.h3(new cf7(mk7Var2, arrayList2, j2, (byte) 1));
                cn7 messagesStorage2 = mk7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.H(arrayList2, j3);
                mk7Var2.getMessagesStorage().Y1(j3, j2, arrayList2, mk7Var2.getMessagesStorage().U0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                wwe wweVar = mk7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                wweVar.C(0, j4, j5, false);
                mk7Var.getMessagesStorage().p2(0, j4, j5, false);
                mk7Var.getNotificationCenter().k(ex7.i5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ df7(mk7 mk7Var, long j, ArrayList arrayList, long j2) {
        this.b = mk7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ df7(mk7 mk7Var, ArrayList arrayList, long j, long j2) {
        this.b = mk7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
