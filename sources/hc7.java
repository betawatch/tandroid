// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class hc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ hc7(fg7 fg7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int B = fg7Var.getMessagesController().h4.B(i, j2, j, true);
                    if (B >= 0) {
                        fg7Var.getMessagesStorage().j2(B, j2, j, true);
                        fg7Var.getNotificationCenter().k(or7.c5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(B), arrayList);
                        break;
                    }
                } else {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) fg7Var.R.f(j2);
                    if (dialog != null) {
                        int i2 = dialog.unread_poll_votes_count + i;
                        dialog.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            dialog.unread_poll_votes_count = 0;
                        }
                        fg7Var.getMessagesStorage().j2(dialog.unread_poll_votes_count, j2, 0L, false);
                        fg7Var.getNotificationCenter().k(or7.c5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        fg7Var.getMessagesStorage().S1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int C = fg7Var.getMessagesController().h4.C(i3, j4, j3, true);
                    if (C >= 0) {
                        fg7Var.getMessagesStorage().k2(C, j4, j3, true);
                        if (fg7Var.v2(j4) || fg7Var.B2(j4) || j4 > 0) {
                            fg7Var.getNotificationCenter().k(or7.b5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(C), arrayList);
                            break;
                        }
                    }
                } else {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) fg7Var.R.f(j4);
                    if (dialog2 != null) {
                        int i4 = dialog2.unread_reactions_count + i3;
                        dialog2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            dialog2.unread_reactions_count = 0;
                        }
                        fg7Var.getMessagesStorage().k2(dialog2.unread_reactions_count, j4, 0L, false);
                        if (fg7Var.v2(j4) || fg7Var.B2(j4) || j4 > 0) {
                            fg7Var.getNotificationCenter().k(or7.b5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        fg7Var.getMessagesStorage().S1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                x3c x3cVar = fg7Var.getMessagesController().h4;
                int i5 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                x3cVar.C(i5, j5, j6, false);
                fg7Var.getMessagesStorage().k2(i5, j5, j6, false);
                fg7Var.getNotificationCenter().k(or7.b5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                break;
            case 3:
                x3c x3cVar2 = fg7Var.getMessagesController().h4;
                int i6 = this.e;
                long j7 = this.c;
                long j8 = this.d;
                x3cVar2.B(i6, j7, j8, false);
                fg7Var.getMessagesStorage().j2(i6, j7, j8, false);
                fg7Var.getNotificationCenter().k(or7.c5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                break;
            case 4:
                fl6 fl6Var = fg7Var.R;
                long j9 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) fl6Var.f(j9);
                int i7 = this.e;
                if (dialog3 != null) {
                    dialog3.unread_poll_votes_count = i7;
                    vi7 messagesStorage = fg7Var.getMessagesStorage();
                    long j10 = this.d;
                    messagesStorage.j2(i7, j9, j10, false);
                    fg7Var.getNotificationCenter().k(or7.c5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                    break;
                } else {
                    fg7Var.getMessagesStorage().S1(j9, i7, false, false);
                    break;
                }
            case 5:
                x3c x3cVar3 = fg7Var.getMessagesController().h4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                x3cVar3.C(i8, j11, j12, false);
                fg7Var.getMessagesStorage().k2(i8, j11, j12, false);
                fg7Var.getNotificationCenter().k(or7.b5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                fl6 fl6Var2 = fg7Var.R;
                long j13 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) fl6Var2.f(j13);
                int i9 = this.e;
                if (dialog4 != null) {
                    dialog4.unread_reactions_count = i9;
                    vi7 messagesStorage2 = fg7Var.getMessagesStorage();
                    long j14 = this.d;
                    messagesStorage2.k2(i9, j13, j14, false);
                    fg7Var.getNotificationCenter().k(or7.b5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                    break;
                } else {
                    fg7Var.getMessagesStorage().S1(j13, i9, false, true);
                    break;
                }
        }
    }

    public /* synthetic */ hc7(fg7 fg7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
