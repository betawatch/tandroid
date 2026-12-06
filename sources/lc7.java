// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class lc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ lc7(qh7 qh7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                gk7 messagesStorage = qh7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                qh7Var.getMessagesStorage().U1(j2, -j2, arrayList2, messagesStorage.Q0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                qh7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        k97 k97Var = (k97) qh7Var.X.get(((Integer) arrayList.get(i)).intValue());
                        if (k97Var != null) {
                            k97Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) qh7Var.U.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            k97 k97Var2 = (k97) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (k97Var2.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    k97Var2.Z = true;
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
                    qh7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        qh7 messagesController = qh7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, qh7Var.B2(j3) ? ai3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        qh7Var.getMessagesStorage().g2(tL_forumTopic.top_message, 0, -j3, qh7Var.B2(j3) ? ai3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                qh7Var.getMessagesStorage().a.b(new ef7(qh7Var, (byte) 3));
                break;
            case 3:
                qh7Var.A5(0, -j, arrayList);
                qh7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                ul.e3(new lc7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                qh7Var.A5(0, j, arrayList);
                qh7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ lc7(qh7 qh7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = arrayList;
        this.d = j;
    }
}
