// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class n87 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;

    public /* synthetic */ n87(rd7 rd7Var, long j, long j2, ArrayList arrayList) {
        this.b = rd7Var;
        this.d = j;
        this.e = j2;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                hg7 messagesStorage = rd7Var.getMessagesStorage();
                int i = (int) this.e;
                long j = this.d;
                ArrayList arrayList = this.c;
                rd7Var.getMessagesStorage().Y1(j, -j, arrayList, messagesStorage.U0(j, arrayList, false, true, 5, i));
                break;
            case 1:
                rd7 rd7Var2 = this.b;
                ArrayList arrayList2 = this.c;
                long j2 = this.d;
                pm.h3(new m87(rd7Var2, arrayList2, j2, (byte) 1));
                hg7 messagesStorage2 = rd7Var2.getMessagesStorage();
                long j3 = this.e;
                messagesStorage2.H(arrayList2, j3);
                rd7Var2.getMessagesStorage().Y1(j3, j2, arrayList2, rd7Var2.getMessagesStorage().U0(j3, arrayList2, false, true, 0, 0));
                break;
            default:
                t5f t5fVar = rd7Var.getMessagesController().m4;
                long j4 = this.d;
                long j5 = this.e;
                t5fVar.C(0, j4, j5, false);
                rd7Var.getMessagesStorage().p2(0, j4, j5, false);
                rd7Var.getNotificationCenter().k(jq7.i5, Long.valueOf(j4), Long.valueOf(j5), 0, this.c);
                break;
        }
    }

    public /* synthetic */ n87(rd7 rd7Var, long j, ArrayList arrayList, long j2) {
        this.b = rd7Var;
        this.d = j;
        this.c = arrayList;
        this.e = j2;
    }

    public /* synthetic */ n87(rd7 rd7Var, ArrayList arrayList, long j, long j2) {
        this.b = rd7Var;
        this.c = arrayList;
        this.d = j;
        this.e = j2;
    }
}
