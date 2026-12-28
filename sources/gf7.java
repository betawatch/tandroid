// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class gf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ gf7(gj7 gj7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int C = gj7Var.getMessagesController().m4.C(i, j2, j, true);
                    if (C >= 0) {
                        gj7Var.getMessagesStorage().o2(C, j2, j, true);
                        gj7Var.getNotificationCenter().k(yv7.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                        break;
                    }
                } else {
                    yxb yxbVar = (yxb) gj7Var.W.f(j2);
                    if (yxbVar != null) {
                        int i2 = yxbVar.unread_poll_votes_count + i;
                        yxbVar.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            yxbVar.unread_poll_votes_count = 0;
                        }
                        gj7Var.getMessagesStorage().o2(yxbVar.unread_poll_votes_count, j2, 0L, false);
                        gj7Var.getNotificationCenter().k(yv7.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(yxbVar.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        gj7Var.getMessagesStorage().W1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int D = gj7Var.getMessagesController().m4.D(i3, j4, j3, true);
                    if (D >= 0) {
                        gj7Var.getMessagesStorage().p2(D, j4, j3, true);
                        if (gj7Var.z2(j4) || gj7Var.F2(j4) || j4 > 0) {
                            gj7Var.getNotificationCenter().k(yv7.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                            break;
                        }
                    }
                } else {
                    yxb yxbVar2 = (yxb) gj7Var.W.f(j4);
                    if (yxbVar2 != null) {
                        int i4 = yxbVar2.unread_reactions_count + i3;
                        yxbVar2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            yxbVar2.unread_reactions_count = 0;
                        }
                        gj7Var.getMessagesStorage().p2(yxbVar2.unread_reactions_count, j4, 0L, false);
                        if (gj7Var.z2(j4) || gj7Var.F2(j4) || j4 > 0) {
                            gj7Var.getNotificationCenter().k(yv7.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(yxbVar2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        gj7Var.getMessagesStorage().W1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                xo6 xo6Var = gj7Var.W;
                long j5 = this.c;
                yxb yxbVar3 = (yxb) xo6Var.f(j5);
                int i5 = this.e;
                if (yxbVar3 != null) {
                    yxbVar3.unread_reactions_count = i5;
                    xl7 messagesStorage = gj7Var.getMessagesStorage();
                    long j6 = this.d;
                    messagesStorage.p2(i5, j5, j6, false);
                    gj7Var.getNotificationCenter().k(yv7.h5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                    break;
                } else {
                    gj7Var.getMessagesStorage().W1(j5, i5, false, true);
                    break;
                }
            case 3:
                xo6 xo6Var2 = gj7Var.W;
                long j7 = this.c;
                yxb yxbVar4 = (yxb) xo6Var2.f(j7);
                int i6 = this.e;
                if (yxbVar4 != null) {
                    yxbVar4.unread_poll_votes_count = i6;
                    xl7 messagesStorage2 = gj7Var.getMessagesStorage();
                    long j8 = this.d;
                    messagesStorage2.o2(i6, j7, j8, false);
                    gj7Var.getNotificationCenter().k(yv7.i5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                    break;
                } else {
                    gj7Var.getMessagesStorage().W1(j7, i6, false, false);
                    break;
                }
            case 4:
                tte tteVar = gj7Var.getMessagesController().m4;
                int i7 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                tteVar.C(i7, j9, j10, false);
                gj7Var.getMessagesStorage().o2(i7, j9, j10, false);
                gj7Var.getNotificationCenter().k(yv7.i5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                break;
            case 5:
                tte tteVar2 = gj7Var.getMessagesController().m4;
                int i8 = this.e;
                long j11 = this.c;
                long j12 = this.d;
                tteVar2.D(i8, j11, j12, false);
                gj7Var.getMessagesStorage().p2(i8, j11, j12, false);
                gj7Var.getNotificationCenter().k(yv7.h5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                break;
            default:
                tte tteVar3 = gj7Var.getMessagesController().m4;
                int i9 = this.e;
                long j13 = this.c;
                long j14 = this.d;
                tteVar3.D(i9, j13, j14, false);
                gj7Var.getMessagesStorage().p2(i9, j13, j14, false);
                gj7Var.getNotificationCenter().k(yv7.h5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                break;
        }
    }

    public /* synthetic */ gf7(gj7 gj7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
