// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class jf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ jf7(lj7 lj7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int B = lj7Var.getMessagesController().j4.B(i, j2, j, true);
                    if (B >= 0) {
                        lj7Var.getMessagesStorage().n2(B, j2, j, true);
                        lj7Var.getNotificationCenter().k(rv7.e5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(B), arrayList);
                        break;
                    }
                } else {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) lj7Var.T.f(j2);
                    if (dialog != null) {
                        int i2 = dialog.unread_poll_votes_count + i;
                        dialog.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            dialog.unread_poll_votes_count = 0;
                        }
                        lj7Var.getMessagesStorage().n2(dialog.unread_poll_votes_count, j2, 0L, false);
                        lj7Var.getNotificationCenter().k(rv7.e5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        lj7Var.getMessagesStorage().V1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int C = lj7Var.getMessagesController().j4.C(i3, j4, j3, true);
                    if (C >= 0) {
                        lj7Var.getMessagesStorage().o2(C, j4, j3, true);
                        if (lj7Var.v2(j4) || lj7Var.B2(j4) || j4 > 0) {
                            lj7Var.getNotificationCenter().k(rv7.d5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(C), arrayList);
                            break;
                        }
                    }
                } else {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) lj7Var.T.f(j4);
                    if (dialog2 != null) {
                        int i4 = dialog2.unread_reactions_count + i3;
                        dialog2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            dialog2.unread_reactions_count = 0;
                        }
                        lj7Var.getMessagesStorage().o2(dialog2.unread_reactions_count, j4, 0L, false);
                        if (lj7Var.v2(j4) || lj7Var.B2(j4) || j4 > 0) {
                            lj7Var.getNotificationCenter().k(rv7.d5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        lj7Var.getMessagesStorage().V1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                z8c z8cVar = lj7Var.getMessagesController().j4;
                int i5 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                z8cVar.B(i5, j5, j6, false);
                lj7Var.getMessagesStorage().n2(i5, j5, j6, false);
                lj7Var.getNotificationCenter().k(rv7.e5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                break;
            case 3:
                to6 to6Var = lj7Var.T;
                long j7 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) to6Var.f(j7);
                int i6 = this.e;
                if (dialog3 != null) {
                    dialog3.unread_reactions_count = i6;
                    zl7 messagesStorage = lj7Var.getMessagesStorage();
                    long j8 = this.d;
                    messagesStorage.o2(i6, j7, j8, false);
                    lj7Var.getNotificationCenter().k(rv7.d5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                    break;
                } else {
                    lj7Var.getMessagesStorage().V1(j7, i6, false, true);
                    break;
                }
            case 4:
                to6 to6Var2 = lj7Var.T;
                long j9 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) to6Var2.f(j9);
                int i7 = this.e;
                if (dialog4 != null) {
                    dialog4.unread_poll_votes_count = i7;
                    zl7 messagesStorage2 = lj7Var.getMessagesStorage();
                    long j10 = this.d;
                    messagesStorage2.n2(i7, j9, j10, false);
                    lj7Var.getNotificationCenter().k(rv7.e5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                    break;
                } else {
                    lj7Var.getMessagesStorage().V1(j9, i7, false, false);
                    break;
                }
            case 5:
                z8c z8cVar2 = lj7Var.getMessagesController().j4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                z8cVar2.C(i8, j11, j12, false);
                lj7Var.getMessagesStorage().o2(i8, j11, j12, false);
                lj7Var.getNotificationCenter().k(rv7.d5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                z8c z8cVar3 = lj7Var.getMessagesController().j4;
                int i9 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                z8cVar3.C(i9, j13, j14, false);
                lj7Var.getMessagesStorage().o2(i9, j13, j14, false);
                lj7Var.getNotificationCenter().k(rv7.d5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                break;
        }
    }

    public /* synthetic */ jf7(lj7 lj7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
