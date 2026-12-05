// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class dc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ dc7(kh7 kh7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                ak7 messagesStorage = kh7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                kh7Var.getMessagesStorage().U1(j2, -j2, arrayList2, messagesStorage.Q0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                kh7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        e97 e97Var = (e97) kh7Var.X.get(((Integer) arrayList.get(i)).intValue());
                        if (e97Var != null) {
                            e97Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) kh7Var.U.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            e97 e97Var2 = (e97) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (e97Var2.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    e97Var2.Z = true;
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
                    kh7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        kh7 messagesController = kh7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, kh7Var.B2(j3) ? uh3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        kh7Var.getMessagesStorage().g2(tL_forumTopic.top_message, 0, -j3, kh7Var.B2(j3) ? uh3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                kh7Var.getMessagesStorage().a.b(new ye7(kh7Var, (byte) 4));
                break;
            case 3:
                pl.e3(new dc7(this.b, this.d, this.c, (byte) 5));
                break;
            case 4:
                kh7Var.A5(0, -j, arrayList);
                kh7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                kh7Var.A5(0, j, arrayList);
                kh7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ dc7(kh7 kh7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = arrayList;
        this.d = j;
    }
}
