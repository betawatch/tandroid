// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ge7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ ge7(mj7 mj7Var, long j, long j2, ArrayList arrayList) {
        this.b = mj7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                am7 messagesStorage = mj7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                mj7Var.getMessagesStorage().W1(j, -j, arrayList, messagesStorage.S0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                mj7 mj7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                bm.f3(new fe7(mj7Var2, arrayList2, j2, (byte) 1));
                am7 messagesStorage2 = mj7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                mj7Var2.getMessagesStorage().W1(j3, j2, arrayList2, mj7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                b9c b9cVar = mj7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                b9cVar.B(0, j4, j5, false);
                mj7Var.getMessagesStorage().n2(0, j4, j5, false);
                mj7Var.getNotificationCenter().k(sv7.e5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ ge7(mj7 mj7Var, long j, ArrayList arrayList, long j2) {
        this.b = mj7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ ge7(mj7 mj7Var, ArrayList arrayList, long j, long j2) {
        this.b = mj7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
