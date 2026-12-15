// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class gf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ gf7(ij7 ij7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int B = ij7Var.getMessagesController().j4.B(i, j2, j, true);
                    if (B >= 0) {
                        ij7Var.getMessagesStorage().m2(B, j2, j, true);
                        ij7Var.getNotificationCenter().k(ov7.e5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(B), arrayList);
                        break;
                    }
                } else {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) ij7Var.T.f(j2);
                    if (dialog != null) {
                        int i2 = dialog.unread_poll_votes_count + i;
                        dialog.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            dialog.unread_poll_votes_count = 0;
                        }
                        ij7Var.getMessagesStorage().m2(dialog.unread_poll_votes_count, j2, 0L, false);
                        ij7Var.getNotificationCenter().k(ov7.e5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        ij7Var.getMessagesStorage().U1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int C = ij7Var.getMessagesController().j4.C(i3, j4, j3, true);
                    if (C >= 0) {
                        ij7Var.getMessagesStorage().n2(C, j4, j3, true);
                        if (ij7Var.v2(j4) || ij7Var.B2(j4) || j4 > 0) {
                            ij7Var.getNotificationCenter().k(ov7.d5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(C), arrayList);
                            break;
                        }
                    }
                } else {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) ij7Var.T.f(j4);
                    if (dialog2 != null) {
                        int i4 = dialog2.unread_reactions_count + i3;
                        dialog2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            dialog2.unread_reactions_count = 0;
                        }
                        ij7Var.getMessagesStorage().n2(dialog2.unread_reactions_count, j4, 0L, false);
                        if (ij7Var.v2(j4) || ij7Var.B2(j4) || j4 > 0) {
                            ij7Var.getNotificationCenter().k(ov7.d5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        ij7Var.getMessagesStorage().U1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                s8c s8cVar = ij7Var.getMessagesController().j4;
                int i5 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                s8cVar.B(i5, j5, j6, false);
                ij7Var.getMessagesStorage().m2(i5, j5, j6, false);
                ij7Var.getNotificationCenter().k(ov7.e5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                break;
            case 3:
                ro6 ro6Var = ij7Var.T;
                long j7 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) ro6Var.f(j7);
                int i6 = this.e;
                if (dialog3 != null) {
                    dialog3.unread_reactions_count = i6;
                    wl7 messagesStorage = ij7Var.getMessagesStorage();
                    long j8 = this.d;
                    messagesStorage.n2(i6, j7, j8, false);
                    ij7Var.getNotificationCenter().k(ov7.d5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                    break;
                } else {
                    ij7Var.getMessagesStorage().U1(j7, i6, false, true);
                    break;
                }
            case 4:
                ro6 ro6Var2 = ij7Var.T;
                long j9 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) ro6Var2.f(j9);
                int i7 = this.e;
                if (dialog4 != null) {
                    dialog4.unread_poll_votes_count = i7;
                    wl7 messagesStorage2 = ij7Var.getMessagesStorage();
                    long j10 = this.d;
                    messagesStorage2.m2(i7, j9, j10, false);
                    ij7Var.getNotificationCenter().k(ov7.e5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                    break;
                } else {
                    ij7Var.getMessagesStorage().U1(j9, i7, false, false);
                    break;
                }
            case 5:
                s8c s8cVar2 = ij7Var.getMessagesController().j4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                s8cVar2.C(i8, j11, j12, false);
                ij7Var.getMessagesStorage().n2(i8, j11, j12, false);
                ij7Var.getNotificationCenter().k(ov7.d5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                s8c s8cVar3 = ij7Var.getMessagesController().j4;
                int i9 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                s8cVar3.C(i9, j13, j14, false);
                ij7Var.getMessagesStorage().n2(i9, j13, j14, false);
                ij7Var.getNotificationCenter().k(ov7.d5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                break;
        }
    }

    public /* synthetic */ gf7(ij7 ij7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
