// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class cf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ cf7(mk7 mk7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                cn7 messagesStorage = mk7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                mk7Var.getMessagesStorage().Y1(j2, -j2, arrayList2, messagesStorage.U0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                mk7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        dc7 dc7Var = (dc7) mk7Var.a0.get(((Integer) arrayList.get(i)).intValue());
                        if (dc7Var != null) {
                            dc7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) mk7Var.X.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            dc7 dc7Var2 = (dc7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (dc7Var2.j1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    dc7Var2.Z = true;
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
                nm.h3(new cf7(this.b, this.d, this.c, (byte) 5));
                break;
            case 3:
                if (arrayList != null) {
                    mk7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        mk7 messagesController = mk7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.u3(j3, i5, 0, i6, false, mk7Var.F2(j3) ? gj3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        mk7Var.getMessagesStorage().l2(tL_forumTopic.top_message, 0, -j3, mk7Var.F2(j3) ? gj3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                mk7Var.getMessagesStorage().a.b(new ei7(mk7Var, (byte) 2));
                break;
            case 4:
                mk7Var.E5(0, -j, arrayList);
                mk7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                mk7Var.E5(0, j, arrayList);
                mk7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ cf7(mk7 mk7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = arrayList;
        this.d = j;
    }
}
