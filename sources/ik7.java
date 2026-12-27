// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ik7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ ik7(wp7 wp7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                ms7 messagesStorage = wp7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                wp7Var.getMessagesStorage().X1(j2, -j2, arrayList2, messagesStorage.T0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                wp7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        hh7 hh7Var = (hh7) wp7Var.a0.get(((Integer) arrayList.get(i)).intValue());
                        if (hh7Var != null) {
                            hh7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) wp7Var.X.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            hh7 hh7Var2 = (hh7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (hh7Var2.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    hh7Var2.Z = true;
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
                an.h3(new ik7(this.b, this.d, this.c, (byte) 5));
                break;
            case 3:
                if (arrayList != null) {
                    wp7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        wp7 messagesController = wp7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.w3(j3, i5, 0, i6, false, wp7Var.F2(j3) ? cm3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        wp7Var.getMessagesStorage().k2(tL_forumTopic.top_message, 0, -j3, wp7Var.F2(j3) ? cm3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                wp7Var.getMessagesStorage().a.b(new in7(wp7Var, (byte) 4));
                break;
            case 4:
                wp7Var.G5(0, -j, arrayList);
                wp7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            default:
                wp7Var.G5(0, j, arrayList);
                wp7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ ik7(wp7 wp7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = arrayList;
        this.d = j;
    }
}
