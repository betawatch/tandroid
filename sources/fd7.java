// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class fd7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ fd7(li7 li7Var, long j, long j2, ArrayList arrayList) {
        this.b = li7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                zk7 messagesStorage = li7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                li7Var.getMessagesStorage().U1(j, -j, arrayList, messagesStorage.Q0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                li7 li7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                am.f3(new ed7(li7Var2, arrayList2, j2, (byte) 1));
                zk7 messagesStorage2 = li7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                li7Var2.getMessagesStorage().U1(j3, j2, arrayList2, li7Var2.getMessagesStorage().Q0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                z6c z6cVar = li7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                z6cVar.B(0, j4, j5, false);
                li7Var.getMessagesStorage().k2(0, j4, j5, false);
                li7Var.getNotificationCenter().k(ru7.e5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ fd7(li7 li7Var, long j, ArrayList arrayList, long j2) {
        this.b = li7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ fd7(li7 li7Var, ArrayList arrayList, long j, long j2) {
        this.b = li7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
