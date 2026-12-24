// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jf7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ jf7(pk7 pk7Var, long j, long j2, ArrayList arrayList) {
        this.b = pk7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                en7 messagesStorage = pk7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                pk7Var.getMessagesStorage().W1(j, -j, arrayList, messagesStorage.S0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                pk7 pk7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                bm.g3(new if7(pk7Var2, arrayList2, j2, (byte) 1));
                en7 messagesStorage2 = pk7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.F(arrayList2, j3);
                pk7Var2.getMessagesStorage().W1(j3, j2, arrayList2, pk7Var2.getMessagesStorage().S0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                sbc sbcVar = pk7Var.getMessagesController().j4;
                long j4 = this.d;
                long j5 = this.e;
                sbcVar.C(0, j4, j5, false);
                pk7Var.getMessagesStorage().n2(0, j4, j5, false);
                pk7Var.getNotificationCenter().k(xw7.h5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ jf7(pk7 pk7Var, long j, ArrayList arrayList, long j2) {
        this.b = pk7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ jf7(pk7 pk7Var, ArrayList arrayList, long j, long j2) {
        this.b = pk7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
