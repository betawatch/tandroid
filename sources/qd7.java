// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class qd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ qd7(xi7 xi7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                ml7 messagesStorage = xi7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                xi7Var.getMessagesStorage().U1(j2, -j2, arrayList2, messagesStorage.Q0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                xi7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        pa7 pa7Var = (pa7) xi7Var.X.get(((Integer) arrayList.get(i)).intValue());
                        if (pa7Var != null) {
                            pa7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) xi7Var.U.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            pa7 pa7Var2 = (pa7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (pa7Var2.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    pa7Var2.Z = true;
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
                    xi7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        xi7 messagesController = xi7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, xi7Var.B2(j3) ? gi3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        xi7Var.getMessagesStorage().g2(tL_forumTopic.top_message, 0, -j3, xi7Var.B2(j3) ? gi3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                xi7Var.getMessagesStorage().a.b(new kg7(xi7Var, (byte) 3));
                break;
            case 3:
                xi7Var.A5(0, -j, arrayList);
                xi7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                bm.f3(new qd7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                xi7Var.A5(0, j, arrayList);
                xi7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ qd7(xi7 xi7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = arrayList;
        this.d = j;
    }
}
