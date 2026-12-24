// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class qg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ qg7(pk7 pk7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int C = pk7Var.getMessagesController().j4.C(i, j2, j, true);
                    if (C >= 0) {
                        pk7Var.getMessagesStorage().n2(C, j2, j, true);
                        pk7Var.getNotificationCenter().k(xw7.h5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                        break;
                    }
                } else {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) pk7Var.T.f(j2);
                    if (dialog != null) {
                        int i2 = dialog.unread_poll_votes_count + i;
                        dialog.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            dialog.unread_poll_votes_count = 0;
                        }
                        pk7Var.getMessagesStorage().n2(dialog.unread_poll_votes_count, j2, 0L, false);
                        pk7Var.getNotificationCenter().k(xw7.h5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        pk7Var.getMessagesStorage().V1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int D = pk7Var.getMessagesController().j4.D(i3, j4, j3, true);
                    if (D >= 0) {
                        pk7Var.getMessagesStorage().o2(D, j4, j3, true);
                        if (pk7Var.w2(j4) || pk7Var.C2(j4) || j4 > 0) {
                            pk7Var.getNotificationCenter().k(xw7.g5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                            break;
                        }
                    }
                } else {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) pk7Var.T.f(j4);
                    if (dialog2 != null) {
                        int i4 = dialog2.unread_reactions_count + i3;
                        dialog2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            dialog2.unread_reactions_count = 0;
                        }
                        pk7Var.getMessagesStorage().o2(dialog2.unread_reactions_count, j4, 0L, false);
                        if (pk7Var.w2(j4) || pk7Var.C2(j4) || j4 > 0) {
                            pk7Var.getNotificationCenter().k(xw7.g5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        pk7Var.getMessagesStorage().V1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                kp6 kp6Var = pk7Var.T;
                long j5 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) kp6Var.f(j5);
                int i5 = this.e;
                if (dialog3 != null) {
                    dialog3.unread_reactions_count = i5;
                    en7 messagesStorage = pk7Var.getMessagesStorage();
                    long j6 = this.d;
                    messagesStorage.o2(i5, j5, j6, false);
                    pk7Var.getNotificationCenter().k(xw7.g5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                    break;
                } else {
                    pk7Var.getMessagesStorage().V1(j5, i5, false, true);
                    break;
                }
            case 3:
                sbc sbcVar = pk7Var.getMessagesController().j4;
                int i6 = this.e;
                long j7 = this.c;
                long j8 = this.d;
                sbcVar.D(i6, j7, j8, false);
                pk7Var.getMessagesStorage().o2(i6, j7, j8, false);
                pk7Var.getNotificationCenter().k(xw7.g5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                break;
            case 4:
                kp6 kp6Var2 = pk7Var.T;
                long j9 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) kp6Var2.f(j9);
                int i7 = this.e;
                if (dialog4 != null) {
                    dialog4.unread_poll_votes_count = i7;
                    en7 messagesStorage2 = pk7Var.getMessagesStorage();
                    long j10 = this.d;
                    messagesStorage2.n2(i7, j9, j10, false);
                    pk7Var.getNotificationCenter().k(xw7.h5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                    break;
                } else {
                    pk7Var.getMessagesStorage().V1(j9, i7, false, false);
                    break;
                }
            case 5:
                sbc sbcVar2 = pk7Var.getMessagesController().j4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                sbcVar2.C(i8, j11, j12, false);
                pk7Var.getMessagesStorage().n2(i8, j11, j12, false);
                pk7Var.getNotificationCenter().k(xw7.h5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                sbc sbcVar3 = pk7Var.getMessagesController().j4;
                int i9 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                sbcVar3.D(i9, j13, j14, false);
                pk7Var.getMessagesStorage().o2(i9, j13, j14, false);
                pk7Var.getNotificationCenter().k(xw7.g5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                break;
        }
    }

    public /* synthetic */ qg7(pk7 pk7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
