// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class sb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ sb7(ah7 ah7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                pj7 messagesStorage = ah7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                ah7Var.getMessagesStorage().U1(j2, -j2, arrayList2, messagesStorage.Q0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                ah7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        u87 u87Var = (u87) ah7Var.X.get(((Integer) arrayList.get(i)).intValue());
                        if (u87Var != null) {
                            u87Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) ah7Var.U.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            u87 u87Var2 = (u87) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (u87Var2.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    u87Var2.Z = true;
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
                    ah7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        ah7 messagesController = ah7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, ah7Var.B2(j3) ? vh3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        ah7Var.getMessagesStorage().g2(tL_forumTopic.top_message, 0, -j3, ah7Var.B2(j3) ? vh3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                ah7Var.getMessagesStorage().a.b(new oe7(ah7Var, (byte) 3));
                break;
            case 3:
                ah7Var.A5(0, -j, arrayList);
                ah7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                pl.e3(new sb7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                ah7Var.A5(0, j, arrayList);
                ah7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ sb7(ah7 ah7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = arrayList;
        this.d = j;
    }
}
