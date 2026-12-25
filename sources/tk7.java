// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class tk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ tk7(cq7 cq7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                qs7 messagesStorage = cq7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                cq7Var.getMessagesStorage().W1(j2, -j2, arrayList2, messagesStorage.S0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                cq7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        qh7 qh7Var = (qh7) cq7Var.a0.get(((Integer) arrayList.get(i)).intValue());
                        if (qh7Var != null) {
                            qh7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) cq7Var.X.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            qh7 qh7Var2 = (qh7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (qh7Var2.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    qh7Var2.Z = true;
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
                if (arrayList != null) {
                    cq7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        cq7 messagesController = cq7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.w3(j3, i5, 0, i6, false, cq7Var.F2(j3) ? im3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        cq7Var.getMessagesStorage().j2(tL_forumTopic.top_message, 0, -j3, cq7Var.F2(j3) ? im3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                cq7Var.getMessagesStorage().a.b(new on7(cq7Var, (byte) 4));
                break;
            case 3:
                cq7Var.F5(0, -j, arrayList);
                cq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                cn.g3(new tk7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                cq7Var.F5(0, j, arrayList);
                cq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ tk7(cq7 cq7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = arrayList;
        this.d = j;
    }
}
