// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class s97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ s97(ye7 ye7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                nh7 messagesStorage = ye7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                ye7Var.getMessagesStorage().T1(j2, -j2, arrayList2, messagesStorage.P0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                ye7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        s67 s67Var = (s67) ye7Var.V.get(((Integer) arrayList.get(i)).intValue());
                        if (s67Var != null) {
                            s67Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) ye7Var.S.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            s67 s67Var2 = (s67) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (s67Var2.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    s67Var2.Z = true;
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
                    ye7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        ye7 messagesController = ye7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.s3(j3, i5, 0, i6, false, ye7Var.C2(j3) ? fh3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        ye7Var.getMessagesStorage().f2(tL_forumTopic.top_message, 0, -j3, ye7Var.C2(j3) ? fh3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                ye7Var.getMessagesStorage().a.c(new tc7(ye7Var, (byte) 2));
                break;
            case 3:
                ye7Var.A5(0, -j, arrayList);
                ye7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                hm.c3(new s97(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                ye7Var.A5(0, j, arrayList);
                ye7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ s97(ye7 ye7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = arrayList;
        this.d = j;
    }
}
