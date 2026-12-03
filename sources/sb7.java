// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class sb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ sb7(zg7 zg7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                pj7 messagesStorage = zg7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                zg7Var.getMessagesStorage().T1(j2, -j2, arrayList2, messagesStorage.P0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                zg7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        t87 t87Var = (t87) zg7Var.V.get(((Integer) arrayList.get(i)).intValue());
                        if (t87Var != null) {
                            t87Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) zg7Var.S.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            t87 t87Var2 = (t87) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (t87Var2.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    t87Var2.Z = true;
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
                    zg7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        zg7 messagesController = zg7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.q3(j3, i5, 0, i6, false, zg7Var.A2(j3) ? uh3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        zg7Var.getMessagesStorage().f2(tL_forumTopic.top_message, 0, -j3, zg7Var.A2(j3) ? uh3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                zg7Var.getMessagesStorage().a.c(new te7(zg7Var, (byte) 2));
                break;
            case 3:
                zg7Var.y5(0, -j, arrayList);
                zg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                ol.d3(new sb7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                zg7Var.y5(0, j, arrayList);
                zg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ sb7(zg7 zg7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = arrayList;
        this.d = j;
    }
}
