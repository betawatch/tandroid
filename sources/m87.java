// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class m87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ m87(rd7 rd7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        rd7 rd7Var = this.b;
        switch (b) {
            case 0:
                hg7 messagesStorage = rd7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                rd7Var.getMessagesStorage().Y1(j2, -j2, arrayList2, messagesStorage.U0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                rd7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        n57 n57Var = (n57) rd7Var.a0.get(((Integer) arrayList.get(i)).intValue());
                        if (n57Var != null) {
                            n57Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) rd7Var.X.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            n57 n57Var2 = (n57) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (n57Var2.j1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    n57Var2.Z = true;
                                } else {
                                    i3++;
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 2:
                pm.h3(new m87(this.b, this.d, this.c, (byte) 5));
                break;
            case 3:
                if (arrayList != null) {
                    rd7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        xvb xvbVar = (xvb) arrayList.get(i4);
                        rd7 messagesController = rd7Var.getMessagesController();
                        int i5 = xvbVar.top_message;
                        a9c a9cVar = xvbVar.topMessage;
                        int i6 = a9cVar != null ? a9cVar.date : 0;
                        long j3 = this.d;
                        messagesController.u3(j3, i5, 0, i6, false, rd7Var.F2(j3) ? pth.n(xvbVar.from_id) : xvbVar.id, 0, true, 0);
                        rd7Var.getMessagesStorage().l2(xvbVar.top_message, 0, -j3, rd7Var.F2(j3) ? pth.n(xvbVar.from_id) : xvbVar.id);
                    }
                }
                rd7Var.getMessagesStorage().a.b(new i87(rd7Var, (byte) 28));
                break;
            case 4:
                rd7Var.E5(0, -j, arrayList);
                rd7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                rd7Var.E5(0, j, arrayList);
                rd7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ m87(rd7 rd7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = arrayList;
        this.d = j;
    }
}
