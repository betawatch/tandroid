// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ qd7(qh7 qh7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int B = qh7Var.getMessagesController().j4.B(i, j2, j, true);
                    if (B >= 0) {
                        qh7Var.getMessagesStorage().k2(B, j2, j, true);
                        qh7Var.getNotificationCenter().k(yt7.e5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(B), arrayList);
                        break;
                    }
                } else {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) qh7Var.T.f(j2);
                    if (dialog != null) {
                        int i2 = dialog.unread_poll_votes_count + i;
                        dialog.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            dialog.unread_poll_votes_count = 0;
                        }
                        qh7Var.getMessagesStorage().k2(dialog.unread_poll_votes_count, j2, 0L, false);
                        qh7Var.getNotificationCenter().k(yt7.e5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        qh7Var.getMessagesStorage().T1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int C = qh7Var.getMessagesController().j4.C(i3, j4, j3, true);
                    if (C >= 0) {
                        qh7Var.getMessagesStorage().l2(C, j4, j3, true);
                        if (qh7Var.v2(j4) || qh7Var.B2(j4) || j4 > 0) {
                            qh7Var.getNotificationCenter().k(yt7.d5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(C), arrayList);
                            break;
                        }
                    }
                } else {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) qh7Var.T.f(j4);
                    if (dialog2 != null) {
                        int i4 = dialog2.unread_reactions_count + i3;
                        dialog2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            dialog2.unread_reactions_count = 0;
                        }
                        qh7Var.getMessagesStorage().l2(dialog2.unread_reactions_count, j4, 0L, false);
                        if (qh7Var.v2(j4) || qh7Var.B2(j4) || j4 > 0) {
                            qh7Var.getNotificationCenter().k(yt7.d5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        qh7Var.getMessagesStorage().T1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                l6c l6cVar = qh7Var.getMessagesController().j4;
                int i5 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                l6cVar.B(i5, j5, j6, false);
                qh7Var.getMessagesStorage().k2(i5, j5, j6, false);
                qh7Var.getNotificationCenter().k(yt7.e5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                break;
            case 3:
                qm6 qm6Var = qh7Var.T;
                long j7 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) qm6Var.f(j7);
                int i6 = this.e;
                if (dialog3 != null) {
                    dialog3.unread_reactions_count = i6;
                    gk7 messagesStorage = qh7Var.getMessagesStorage();
                    long j8 = this.d;
                    messagesStorage.l2(i6, j7, j8, false);
                    qh7Var.getNotificationCenter().k(yt7.d5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                    break;
                } else {
                    qh7Var.getMessagesStorage().T1(j7, i6, false, true);
                    break;
                }
            case 4:
                qm6 qm6Var2 = qh7Var.T;
                long j9 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) qm6Var2.f(j9);
                int i7 = this.e;
                if (dialog4 != null) {
                    dialog4.unread_poll_votes_count = i7;
                    gk7 messagesStorage2 = qh7Var.getMessagesStorage();
                    long j10 = this.d;
                    messagesStorage2.k2(i7, j9, j10, false);
                    qh7Var.getNotificationCenter().k(yt7.e5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                    break;
                } else {
                    qh7Var.getMessagesStorage().T1(j9, i7, false, false);
                    break;
                }
            case 5:
                l6c l6cVar2 = qh7Var.getMessagesController().j4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                l6cVar2.C(i8, j11, j12, false);
                qh7Var.getMessagesStorage().l2(i8, j11, j12, false);
                qh7Var.getNotificationCenter().k(yt7.d5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                l6c l6cVar3 = qh7Var.getMessagesController().j4;
                int i9 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                l6cVar3.C(i9, j13, j14, false);
                qh7Var.getMessagesStorage().l2(i9, j13, j14, false);
                qh7Var.getNotificationCenter().k(yt7.d5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                break;
        }
    }

    public /* synthetic */ qd7(qh7 qh7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
