// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class tl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ tl7(wp7 wp7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        wp7 wp7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int C = wp7Var.getMessagesController().m4.C(i, j2, j, true);
                    if (C >= 0) {
                        wp7Var.getMessagesStorage().o2(C, j2, j, true);
                        wp7Var.getNotificationCenter().k(q28.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                        break;
                    }
                } else {
                    TLRPC.Dialog dialog = (TLRPC.Dialog) wp7Var.W.f(j2);
                    if (dialog != null) {
                        int i2 = dialog.unread_poll_votes_count + i;
                        dialog.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            dialog.unread_poll_votes_count = 0;
                        }
                        wp7Var.getMessagesStorage().o2(dialog.unread_poll_votes_count, j2, 0L, false);
                        wp7Var.getNotificationCenter().k(q28.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(dialog.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        wp7Var.getMessagesStorage().W1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int D = wp7Var.getMessagesController().m4.D(i3, j4, j3, true);
                    if (D >= 0) {
                        wp7Var.getMessagesStorage().p2(D, j4, j3, true);
                        if (wp7Var.z2(j4) || wp7Var.F2(j4) || j4 > 0) {
                            wp7Var.getNotificationCenter().k(q28.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                            break;
                        }
                    }
                } else {
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) wp7Var.W.f(j4);
                    if (dialog2 != null) {
                        int i4 = dialog2.unread_reactions_count + i3;
                        dialog2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            dialog2.unread_reactions_count = 0;
                        }
                        wp7Var.getMessagesStorage().p2(dialog2.unread_reactions_count, j4, 0L, false);
                        if (wp7Var.z2(j4) || wp7Var.F2(j4) || j4 > 0) {
                            wp7Var.getNotificationCenter().k(q28.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(dialog2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        wp7Var.getMessagesStorage().W1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                dv6 dv6Var = wp7Var.W;
                long j5 = this.c;
                TLRPC.Dialog dialog3 = (TLRPC.Dialog) dv6Var.f(j5);
                int i5 = this.e;
                if (dialog3 != null) {
                    dialog3.unread_reactions_count = i5;
                    ms7 messagesStorage = wp7Var.getMessagesStorage();
                    long j6 = this.d;
                    messagesStorage.p2(i5, j5, j6, false);
                    wp7Var.getNotificationCenter().k(q28.h5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                    break;
                } else {
                    wp7Var.getMessagesStorage().W1(j5, i5, false, true);
                    break;
                }
            case 3:
                dv6 dv6Var2 = wp7Var.W;
                long j7 = this.c;
                TLRPC.Dialog dialog4 = (TLRPC.Dialog) dv6Var2.f(j7);
                int i6 = this.e;
                if (dialog4 != null) {
                    dialog4.unread_poll_votes_count = i6;
                    ms7 messagesStorage2 = wp7Var.getMessagesStorage();
                    long j8 = this.d;
                    messagesStorage2.o2(i6, j7, j8, false);
                    wp7Var.getNotificationCenter().k(q28.i5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                    break;
                } else {
                    wp7Var.getMessagesStorage().W1(j7, i6, false, false);
                    break;
                }
            case 4:
                h1e h1eVar = wp7Var.getMessagesController().m4;
                int i7 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                h1eVar.C(i7, j9, j10, false);
                wp7Var.getMessagesStorage().o2(i7, j9, j10, false);
                wp7Var.getNotificationCenter().k(q28.i5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                break;
            case 5:
                h1e h1eVar2 = wp7Var.getMessagesController().m4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                h1eVar2.D(i8, j11, j12, false);
                wp7Var.getMessagesStorage().p2(i8, j11, j12, false);
                wp7Var.getNotificationCenter().k(q28.h5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                h1e h1eVar3 = wp7Var.getMessagesController().m4;
                int i9 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                h1eVar3.D(i9, j13, j14, false);
                wp7Var.getMessagesStorage().p2(i9, j13, j14, false);
                wp7Var.getNotificationCenter().k(q28.h5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                break;
        }
    }

    public /* synthetic */ tl7(wp7 wp7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
