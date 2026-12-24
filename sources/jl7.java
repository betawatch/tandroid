// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class jl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ jl7(pq7 pq7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.d = j;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ArrayList arrayList = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                et7 messagesStorage = pq7Var.getMessagesStorage();
                long j2 = this.d;
                ArrayList arrayList2 = this.c;
                pq7Var.getMessagesStorage().W1(j2, -j2, arrayList2, messagesStorage.S0(j2, arrayList2, false, true, 0, 0));
                break;
            case 1:
                pq7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j), Boolean.FALSE);
                if (j == 0) {
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        fi7 fi7Var = (fi7) pq7Var.a0.get(((Integer) arrayList.get(i)).intValue());
                        if (fi7Var != null) {
                            fi7Var.Z = true;
                        }
                    }
                    break;
                } else {
                    ArrayList arrayList3 = (ArrayList) pq7Var.X.f(-j);
                    if (arrayList3 != null) {
                        for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                            fi7 fi7Var2 = (fi7) arrayList3.get(i2);
                            int size2 = arrayList.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 >= size2) {
                                    break;
                                } else if (fi7Var2.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                                    fi7Var2.Z = true;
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
                    pq7Var.getClass();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList.get(i4);
                        pq7 messagesController = pq7Var.getMessagesController();
                        int i5 = tL_forumTopic.top_message;
                        TLRPC.Message message = tL_forumTopic.topMessage;
                        int i6 = message != null ? message.date : 0;
                        long j3 = this.d;
                        messagesController.v3(j3, i5, 0, i6, false, pq7Var.E2(j3) ? km3.n(tL_forumTopic.from_id) : tL_forumTopic.id, 0, true, 0);
                        pq7Var.getMessagesStorage().j2(tL_forumTopic.top_message, 0, -j3, pq7Var.E2(j3) ? km3.n(tL_forumTopic.from_id) : tL_forumTopic.id);
                    }
                }
                pq7Var.getMessagesStorage().a.b(new co7(pq7Var, (byte) 4));
                break;
            case 3:
                pq7Var.E5(0, -j, arrayList);
                pq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                cn.g3(new jl7(this.b, this.d, this.c, (byte) 5));
                break;
            default:
                pq7Var.E5(0, j, arrayList);
                pq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
        }
    }

    public /* synthetic */ jl7(pq7 pq7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = arrayList;
        this.d = j;
    }
}
