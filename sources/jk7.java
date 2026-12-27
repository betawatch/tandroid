// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class jk7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ jk7(wp7 wp7Var, long j, long j2, ArrayList arrayList) {
        this.b = wp7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                ms7 messagesStorage = wp7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                wp7Var.getMessagesStorage().X1(j, -j, arrayList, messagesStorage.T0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                wp7 wp7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                an.h3(new ik7(wp7Var2, arrayList2, j2, (byte) 1));
                ms7 messagesStorage2 = wp7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.G(arrayList2, j3);
                wp7Var2.getMessagesStorage().X1(j3, j2, arrayList2, wp7Var2.getMessagesStorage().T0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                h1e h1eVar = wp7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                h1eVar.C(0, j4, j5, false);
                wp7Var.getMessagesStorage().o2(0, j4, j5, false);
                wp7Var.getNotificationCenter().k(q28.i5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ jk7(wp7 wp7Var, long j, ArrayList arrayList, long j2) {
        this.b = wp7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ jk7(wp7 wp7Var, ArrayList arrayList, long j, long j2) {
        this.b = wp7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
