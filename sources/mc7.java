// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;

    public /* synthetic */ mc7(gg7 gg7Var, long j, int i, long j2, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = j;
        this.e = i;
        this.d = j2;
        this.f = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.f;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                long j = this.c;
                long j2 = this.d;
                int i = this.e;
                if (j != 0) {
                    int C = gg7Var.getMessagesController().m4.C(i, j2, j, true);
                    if (C >= 0) {
                        gg7Var.getMessagesStorage().p2(C, j2, j, true);
                        gg7Var.getNotificationCenter().k(ws7.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(C), arrayList);
                        break;
                    }
                } else {
                    qub qubVar = (qub) gg7Var.W.f(j2);
                    if (qubVar != null) {
                        int i2 = qubVar.unread_poll_votes_count + i;
                        qubVar.unread_poll_votes_count = i2;
                        if (i2 < 0) {
                            qubVar.unread_poll_votes_count = 0;
                        }
                        gg7Var.getMessagesStorage().p2(qubVar.unread_poll_votes_count, j2, 0L, false);
                        gg7Var.getNotificationCenter().k(ws7.i5, Long.valueOf(j2), Long.valueOf(j), Integer.valueOf(qubVar.unread_poll_votes_count), arrayList);
                        break;
                    } else {
                        gg7Var.getMessagesStorage().X1(j2, i, true, false);
                        break;
                    }
                }
                break;
            case 1:
                long j3 = this.c;
                long j4 = this.d;
                int i3 = this.e;
                if (j3 != 0) {
                    int D = gg7Var.getMessagesController().m4.D(i3, j4, j3, true);
                    if (D >= 0) {
                        gg7Var.getMessagesStorage().q2(D, j4, j3, true);
                        if (gg7Var.z2(j4) || gg7Var.F2(j4) || j4 > 0) {
                            gg7Var.getNotificationCenter().k(ws7.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(D), arrayList);
                            break;
                        }
                    }
                } else {
                    qub qubVar2 = (qub) gg7Var.W.f(j4);
                    if (qubVar2 != null) {
                        int i4 = qubVar2.unread_reactions_count + i3;
                        qubVar2.unread_reactions_count = i4;
                        if (i4 < 0) {
                            qubVar2.unread_reactions_count = 0;
                        }
                        gg7Var.getMessagesStorage().q2(qubVar2.unread_reactions_count, j4, 0L, false);
                        if (gg7Var.z2(j4) || gg7Var.F2(j4) || j4 > 0) {
                            gg7Var.getNotificationCenter().k(ws7.h5, Long.valueOf(j4), Long.valueOf(j3), Integer.valueOf(qubVar2.unread_reactions_count), arrayList);
                            break;
                        }
                    } else {
                        gg7Var.getMessagesStorage().X1(j4, i3, true, true);
                        break;
                    }
                }
                break;
            case 2:
                r5f r5fVar = gg7Var.getMessagesController().m4;
                int i5 = this.e;
                long j5 = this.c;
                long j6 = this.d;
                r5fVar.D(i5, j5, j6, false);
                gg7Var.getMessagesStorage().q2(i5, j5, j6, false);
                gg7Var.getNotificationCenter().k(ws7.h5, Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5), arrayList);
                break;
            case 3:
                r5f r5fVar2 = gg7Var.getMessagesController().m4;
                int i6 = this.e;
                long j7 = this.c;
                long j8 = this.d;
                r5fVar2.D(i6, j7, j8, false);
                gg7Var.getMessagesStorage().q2(i6, j7, j8, false);
                gg7Var.getNotificationCenter().k(ws7.h5, Long.valueOf(j7), Long.valueOf(j8), Integer.valueOf(i6), arrayList);
                break;
            case 4:
                r5f r5fVar3 = gg7Var.getMessagesController().m4;
                int i7 = this.e;
                long j9 = this.c;
                long j10 = this.d;
                r5fVar3.C(i7, j9, j10, false);
                gg7Var.getMessagesStorage().p2(i7, j9, j10, false);
                gg7Var.getNotificationCenter().k(ws7.i5, Long.valueOf(j9), Long.valueOf(j10), Integer.valueOf(i7), arrayList);
                break;
            case 5:
                bm6 bm6Var = gg7Var.W;
                long j11 = this.c;
                qub qubVar3 = (qub) bm6Var.f(j11);
                int i8 = this.e;
                if (qubVar3 != null) {
                    qubVar3.unread_reactions_count = i8;
                    wi7 messagesStorage = gg7Var.getMessagesStorage();
                    long j12 = this.d;
                    messagesStorage.q2(i8, j11, j12, false);
                    gg7Var.getNotificationCenter().k(ws7.h5, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i8), arrayList);
                    break;
                } else {
                    gg7Var.getMessagesStorage().X1(j11, i8, false, true);
                    break;
                }
            default:
                bm6 bm6Var2 = gg7Var.W;
                long j13 = this.c;
                qub qubVar4 = (qub) bm6Var2.f(j13);
                int i9 = this.e;
                if (qubVar4 != null) {
                    qubVar4.unread_poll_votes_count = i9;
                    wi7 messagesStorage2 = gg7Var.getMessagesStorage();
                    long j14 = this.d;
                    messagesStorage2.p2(i9, j13, j14, false);
                    gg7Var.getNotificationCenter().k(ws7.i5, Long.valueOf(j13), Long.valueOf(j14), Integer.valueOf(i9), arrayList);
                    break;
                } else {
                    gg7Var.getMessagesStorage().X1(j13, i9, false, false);
                    break;
                }
        }
    }

    public /* synthetic */ mc7(gg7 gg7Var, long j, long j2, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = arrayList;
    }
}
