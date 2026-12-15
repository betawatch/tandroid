// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ fe7(mj7 mj7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                am7 messagesStorage = mj7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                mj7Var.getMessagesStorage().W1(j2, -j2, arrayList2, messagesStorage.S0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                mj7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        bb7 bb7Var = (bb7) mj7Var.X.get(((Integer) arrayList.get(i)).intValue());
                        if (bb7Var != null) {
                            bb7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) mj7Var.U.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            bb7 bb7Var2 = (bb7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (bb7Var2.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    bb7Var2.Z = true;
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
                    mj7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        mj7 messagesController = mj7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.r3(j3, i5, 0, i6, false, mj7Var.B2(j3) ? si3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        mj7Var.getMessagesStorage().j2(tL_forumTopic.top_message, 0, -j3, mj7Var.B2(j3) ? si3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                mj7Var.getMessagesStorage().a.b(new yg7(mj7Var, (byte) 3));
                break;
            case 3:
                mj7Var.A5(0, -j, arrayList);
                mj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                bm.f3(new fe7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                mj7Var.A5(0, j, arrayList);
                mj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ fe7(mj7 mj7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = arrayList;
        this.d = j;
    }
}
