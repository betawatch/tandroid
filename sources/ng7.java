// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ng7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ ng7(mk7 mk7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int C = mk7Var.getMessagesController().m4.C(i, j2, j, true);
                    if (C >= 0) {
                        mk7Var.getMessagesStorage().p2(C, j2, j, true);
                        mk7Var.getNotificationCenter().k(ex7.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                        break;
                    }
                } else {
                    g0c g0cVar = (g0c) mk7Var.W.f(j2);
                    if (g0cVar != null) {
                        int i2 = g0cVar.unread_poll_votes_count + i;
                        g0cVar.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            g0cVar.unread_poll_votes_count = 0;
                        }
                        mk7Var.getMessagesStorage().p2(g0cVar.unread_poll_votes_count, j2, 0L, false);
                        mk7Var.getNotificationCenter().k(ex7.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(g0cVar.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        mk7Var.getMessagesStorage().X1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int D = mk7Var.getMessagesController().m4.D(i3, j4, j3, true);
                    if (D >= 0) {
                        mk7Var.getMessagesStorage().q2(D, j4, j3, true);
                        if (mk7Var.z2(j4) || mk7Var.F2(j4) || j4 > 0) {
                            mk7Var.getNotificationCenter().k(ex7.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                            break;
                        }
                    }
                } else {
                    g0c g0cVar2 = (g0c) mk7Var.W.f(j4);
                    if (g0cVar2 != null) {
                        int i4 = g0cVar2.unread_reactions_count + i3;
                        g0cVar2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            g0cVar2.unread_reactions_count = 0;
                        }
                        mk7Var.getMessagesStorage().q2(g0cVar2.unread_reactions_count, j4, 0L, false);
                        if (mk7Var.z2(j4) || mk7Var.F2(j4) || j4 > 0) {
                            mk7Var.getNotificationCenter().k(ex7.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(g0cVar2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        mk7Var.getMessagesStorage().X1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                sp6 sp6Var = mk7Var.W;
                long j5 = this.c;
                g0c g0cVar3 = (g0c) sp6Var.f(j5);
                int i5 = this.e;
                if (g0cVar3 != null) {
                    g0cVar3.unread_reactions_count = i5;
                    cn7 messagesStorage = mk7Var.getMessagesStorage();
                    long j6 = this.d;
                    messagesStorage.q2(i5, j5, j6, false);
                    mk7Var.getNotificationCenter().k(ex7.h5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                    break;
                } else {
                    mk7Var.getMessagesStorage().X1(j5, i5, false, true);
                    break;
                }
            case 3:
                sp6 sp6Var2 = mk7Var.W;
                long j7 = this.c;
                g0c g0cVar4 = (g0c) sp6Var2.f(j7);
                int i6 = this.e;
                if (g0cVar4 != null) {
                    g0cVar4.unread_poll_votes_count = i6;
                    cn7 messagesStorage2 = mk7Var.getMessagesStorage();
                    long j8 = this.d;
                    messagesStorage2.p2(i6, j7, j8, false);
                    mk7Var.getNotificationCenter().k(ex7.i5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                    break;
                } else {
                    mk7Var.getMessagesStorage().X1(j7, i6, false, false);
                    break;
                }
            case 4:
                wwe wweVar = mk7Var.getMessagesController().m4;
                int i7 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                wweVar.C(i7, j9, j10, false);
                mk7Var.getMessagesStorage().p2(i7, j9, j10, false);
                mk7Var.getNotificationCenter().k(ex7.i5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                break;
            case 5:
                wwe wweVar2 = mk7Var.getMessagesController().m4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                wweVar2.D(i8, j11, j12, false);
                mk7Var.getMessagesStorage().q2(i8, j11, j12, false);
                mk7Var.getNotificationCenter().k(ex7.h5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                wwe wweVar3 = mk7Var.getMessagesController().m4;
                int i9 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                wweVar3.D(i9, j13, j14, false);
                mk7Var.getMessagesStorage().q2(i9, j13, j14, false);
                mk7Var.getNotificationCenter().k(ex7.h5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                break;
        }
    }

    public /* synthetic */ ng7(mk7 mk7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
