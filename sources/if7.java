// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class if7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ if7(pk7 pk7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                en7 messagesStorage = pk7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                pk7Var.getMessagesStorage().W1(j2, -j2, arrayList2, messagesStorage.S0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                pk7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        fc7 fc7Var = (fc7) pk7Var.X.get(((Integer) arrayList.get(i)).intValue());
                        if (fc7Var != null) {
                            fc7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) pk7Var.U.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            fc7 fc7Var2 = (fc7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (fc7Var2.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    fc7Var2.Z = true;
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
                    pk7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        pk7 messagesController = pk7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.t3(j3, i5, 0, i6, false, pk7Var.C2(j3) ? qi3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        pk7Var.getMessagesStorage().j2(tL_forumTopic.top_message, 0, -j3, pk7Var.C2(j3) ? qi3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                pk7Var.getMessagesStorage().a.b(new ai7(pk7Var, (byte) 4));
                break;
            case 3:
                pk7Var.C5(0, -j, arrayList);
                pk7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                bm.g3(new if7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                pk7Var.C5(0, j, arrayList);
                pk7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ if7(pk7 pk7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = arrayList;
        this.d = j;
    }
}
