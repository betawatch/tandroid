// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ed7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ ed7(li7 li7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = li7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                zk7 messagesStorage = li7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                li7Var.getMessagesStorage().U1(j2, -j2, arrayList2, messagesStorage.Q0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                li7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ca7 ca7Var = (ca7) li7Var.X.get(((Integer) arrayList.get(i)).intValue());
                        if (ca7Var != null) {
                            ca7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) li7Var.U.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            ca7 ca7Var2 = (ca7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (ca7Var2.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    ca7Var2.Z = true;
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
                    li7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        li7 messagesController = li7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, li7Var.B2(j3) ? fi3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        li7Var.getMessagesStorage().g2(tL_forumTopic.top_message, 0, -j3, li7Var.B2(j3) ? fi3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                li7Var.getMessagesStorage().a.b(new xf7(li7Var, (byte) 3));
                break;
            case 3:
                li7Var.A5(0, -j, arrayList);
                li7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                am.f3(new ed7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                li7Var.A5(0, j, arrayList);
                li7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ ed7(li7 li7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = arrayList;
        this.d = j;
    }
}
