// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ee7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ ee7(lj7 lj7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                zl7 messagesStorage = lj7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                lj7Var.getMessagesStorage().W1(j2, -j2, arrayList2, messagesStorage.S0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                lj7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        ab7 ab7Var = (ab7) lj7Var.X.get(((Integer) arrayList.get(i)).intValue());
                        if (ab7Var != null) {
                            ab7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) lj7Var.U.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            ab7 ab7Var2 = (ab7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (ab7Var2.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    ab7Var2.Z = true;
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
                    lj7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        lj7 messagesController = lj7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, lj7Var.B2(j3) ? si3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        lj7Var.getMessagesStorage().j2(tL_forumTopic.top_message, 0, -j3, lj7Var.B2(j3) ? si3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                lj7Var.getMessagesStorage().a.b(new xg7(lj7Var, (byte) 3));
                break;
            case 3:
                lj7Var.A5(0, -j, arrayList);
                lj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                bm.f3(new ee7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                lj7Var.A5(0, j, arrayList);
                lj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ ee7(lj7 lj7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = arrayList;
        this.d = j;
    }
}
