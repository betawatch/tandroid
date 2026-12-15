// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class mf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ mf7(oj7 oj7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int B = oj7Var.getMessagesController().j4.B(i, j2, j, true);
                    if (B >= 0) {
                        oj7Var.getMessagesStorage().n2(B, j2, j, true);
                        oj7Var.getNotificationCenter().k(uv7.e5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(B), arrayList);
                        break;
                    }
                } else {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) oj7Var.T.f(j2);
                    if (dialog != null) {
                        int i2 = dialog.unread_poll_votes_count + i;
                        dialog.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            dialog.unread_poll_votes_count = 0;
                        }
                        oj7Var.getMessagesStorage().n2(dialog.unread_poll_votes_count, j2, 0L, false);
                        oj7Var.getNotificationCenter().k(uv7.e5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        oj7Var.getMessagesStorage().V1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int C = oj7Var.getMessagesController().j4.C(i3, j4, j3, true);
                    if (C >= 0) {
                        oj7Var.getMessagesStorage().o2(C, j4, j3, true);
                        if (oj7Var.v2(j4) || oj7Var.B2(j4) || j4 > 0) {
                            oj7Var.getNotificationCenter().k(uv7.d5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(C), arrayList);
                            break;
                        }
                    }
                } else {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) oj7Var.T.f(j4);
                    if (dialog2 != null) {
                        int i4 = dialog2.unread_reactions_count + i3;
                        dialog2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            dialog2.unread_reactions_count = 0;
                        }
                        oj7Var.getMessagesStorage().o2(dialog2.unread_reactions_count, j4, 0L, false);
                        if (oj7Var.v2(j4) || oj7Var.B2(j4) || j4 > 0) {
                            oj7Var.getNotificationCenter().k(uv7.d5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        oj7Var.getMessagesStorage().V1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                d9c d9cVar = oj7Var.getMessagesController().j4;
                int i5 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                d9cVar.B(i5, j5, j6, false);
                oj7Var.getMessagesStorage().n2(i5, j5, j6, false);
                oj7Var.getNotificationCenter().k(uv7.e5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                break;
            case 3:
                wo6 wo6Var = oj7Var.T;
                long j7 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) wo6Var.f(j7);
                int i6 = this.e;
                if (dialog3 != null) {
                    dialog3.unread_reactions_count = i6;
                    cm7 messagesStorage = oj7Var.getMessagesStorage();
                    long j8 = this.d;
                    messagesStorage.o2(i6, j7, j8, false);
                    oj7Var.getNotificationCenter().k(uv7.d5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                    break;
                } else {
                    oj7Var.getMessagesStorage().V1(j7, i6, false, true);
                    break;
                }
            case 4:
                wo6 wo6Var2 = oj7Var.T;
                long j9 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) wo6Var2.f(j9);
                int i7 = this.e;
                if (dialog4 != null) {
                    dialog4.unread_poll_votes_count = i7;
                    cm7 messagesStorage2 = oj7Var.getMessagesStorage();
                    long j10 = this.d;
                    messagesStorage2.n2(i7, j9, j10, false);
                    oj7Var.getNotificationCenter().k(uv7.e5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                    break;
                } else {
                    oj7Var.getMessagesStorage().V1(j9, i7, false, false);
                    break;
                }
            case 5:
                d9c d9cVar2 = oj7Var.getMessagesController().j4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                d9cVar2.C(i8, j11, j12, false);
                oj7Var.getMessagesStorage().o2(i8, j11, j12, false);
                oj7Var.getNotificationCenter().k(uv7.d5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                d9c d9cVar3 = oj7Var.getMessagesController().j4;
                int i9 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                d9cVar3.C(i9, j13, j14, false);
                oj7Var.getMessagesStorage().o2(i9, j13, j14, false);
                oj7Var.getNotificationCenter().k(uv7.d5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                break;
        }
    }

    public /* synthetic */ mf7(oj7 oj7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
