// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class rb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ rb7(yg7 yg7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                oj7 messagesStorage = yg7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                yg7Var.getMessagesStorage().T1(j2, -j2, arrayList2, messagesStorage.P0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                yg7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        s87 s87Var = (s87) yg7Var.V.get(((Integer) arrayList.get(i)).intValue());
                        if (s87Var != null) {
                            s87Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) yg7Var.S.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            s87 s87Var2 = (s87) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (s87Var2.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    s87Var2.Z = true;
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
                    yg7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        yg7 messagesController = yg7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.q3(j3, i5, 0, i6, false, yg7Var.A2(j3) ? uh3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        yg7Var.getMessagesStorage().f2(tL_forumTopic.top_message, 0, -j3, yg7Var.A2(j3) ? uh3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                yg7Var.getMessagesStorage().a.c(new se7(yg7Var, (byte) 2));
                break;
            case 3:
                yg7Var.y5(0, -j, arrayList);
                yg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                ol.d3(new rb7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                yg7Var.y5(0, j, arrayList);
                yg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ rb7(yg7 yg7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = arrayList;
        this.d = j;
    }
}
