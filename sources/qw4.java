// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qw4(t5f t5fVar, long j, ArrayList arrayList, long j2, j50 j50Var) {
        this.a = (byte) 8;
        this.d = t5fVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = j50Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [y5c] */
    /* JADX WARN: Type inference failed for: r11v4, types: [r5c] */
    /* JADX WARN: Type inference failed for: r11v5, types: [v5c] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? y5cVar;
        int i;
        switch (this.a) {
            case 0:
                xw4 xw4Var = (xw4) this.d;
                e00 e00Var = (e00) this.e;
                long j = this.b;
                n00 n00Var = (n00) this.f;
                long j2 = this.c;
                if (nva.v(xw4Var.currentAccount, false).e) {
                    xw4Var.k(j, n00Var, j2, e00Var);
                    return;
                } else {
                    e00Var.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                }
            case 1:
                t5f t5fVar = (t5f) this.d;
                TLObject tLObject = (TLObject) this.e;
                xvb xvbVar = (xvb) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    und undVar = (und) tLObject;
                    xvbVar.totalMessagesCount = undVar.count;
                    t5fVar.getMessagesStorage().n2(j3, xvbVar, 16);
                    if (undVar.count == 0 && t5fVar.getMessagesController().F2(j3)) {
                        hg7 messagesStorage = t5fVar.getMessagesStorage();
                        messagesStorage.a.b(new ke7(messagesStorage, j3, j4, (byte) 2));
                        t5fVar.t(-j3, j4);
                    }
                    jq7.f(t5fVar.currentAccount).k(jq7.z5, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                op0 op0Var = (op0) this.d;
                dpc dpcVar = (dpc) this.e;
                fpc fpcVar = (fpc) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = cp0.n(op0Var.g2);
                int i2 = op0Var.d2;
                int i3 = x18.w;
                boolean z = i2 == 1;
                op0Var.k2.b(true);
                ArrayList arrayList = op0Var.W1;
                ArrayList arrayList2 = op0Var.Y1;
                jlb jlbVar = op0Var.V1;
                boolean z2 = op0Var.r2;
                boolean z3 = op0Var.q2;
                int i4 = dpcVar.quantity;
                String str = op0Var.p2;
                kp0 kp0Var = new kp0(op0Var, fpcVar, j5, j6, dpcVar);
                hp0 hp0Var = new hp0(op0Var, (byte) 6);
                rd7 w1 = rd7.w1(yhf.w0);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yhf.w0);
                if (dpcVar instanceof epc) {
                    y5cVar = new v5c();
                    y5cVar.only_new_subscribers = z;
                    y5cVar.winners_are_visible = z2;
                    y5cVar.until_date = n;
                    y5cVar.flags |= 6;
                    if (z3) {
                        y5cVar.prize_description = str;
                    }
                    y5cVar.random_id = System.currentTimeMillis();
                    y5cVar.additional_peers = new ArrayList<>();
                    y5cVar.boost_peer = w1.n1(-jlbVar.id);
                    y5cVar.currency = "";
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        y5cVar.countries_iso2.add(((ujd) ((TLObject) obj)).iso2);
                    }
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList.get(i6);
                        i6++;
                        TLObject tLObject2 = (TLObject) obj2;
                        if (tLObject2 instanceof jlb) {
                            y5cVar.additional_peers.add(w1.n1(-((jlb) tLObject2).id));
                        }
                    }
                } else {
                    if (!(dpcVar instanceof fpc)) {
                        return;
                    }
                    y5cVar = new y5c();
                    y5cVar.only_new_subscribers = z;
                    y5cVar.winners_are_visible = z2;
                    y5cVar.until_date = n;
                    y5cVar.flags |= 6;
                    if (z3) {
                        y5cVar.prize_description = str;
                    }
                    y5cVar.random_id = System.currentTimeMillis();
                    y5cVar.additional_peers = new ArrayList<>();
                    y5cVar.boost_peer = w1.n1(-jlbVar.id);
                    y5cVar.currency = "";
                    y5cVar.stars = ((fpc) dpcVar).stars;
                    y5cVar.users = dpcVar.quantity;
                    int size3 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj3 = arrayList2.get(i7);
                        i7++;
                        y5cVar.countries_iso2.add(((ujd) ((TLObject) obj3)).iso2);
                    }
                    int size4 = arrayList.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj4 = arrayList.get(i8);
                        i8++;
                        TLObject tLObject3 = (TLObject) obj4;
                        if (tLObject3 instanceof jlb) {
                            i = size4;
                            y5cVar.additional_peers.add(w1.n1(-((jlb) tLObject3).id));
                        } else {
                            i = size4;
                        }
                        size4 = i;
                    }
                }
                yie yieVar = new yie();
                yieVar.giveaway_id = dpcVar.id;
                yieVar.peer = w1.n1(-jlbVar.id);
                yieVar.purpose = y5cVar;
                connectionsManager.sendRequest(yieVar, new to0((xjf) hp0Var, w1, (xjf) kp0Var, (byte) 2));
                return;
            case 3:
                uv5 uv5Var = (uv5) this.d;
                long j7 = this.b;
                long j8 = this.c;
                ku1 ku1Var = (ku1) this.e;
                ave aveVar = (ave) this.f;
                uv5Var.v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                ku1Var.presentFragment(new uw8(bundle, aveVar));
                return;
            case 4:
                dc4 dc4Var = (dc4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = dc4Var.h(j9, j10, dc4Var.M);
                } catch (Throwable th) {
                    xc4.g(th, true);
                    jArr[0] = 0;
                }
                if (dc4Var.X == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((ut6) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                hg7 hg7Var = (hg7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                hg7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = hg7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                                atomicReference.set(TLdeserialize);
                            }
                        }
                        sQLiteCursor.dispose();
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        countDownLatch2.countDown();
                        throw th2;
                    }
                } catch (Exception e) {
                    hg7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((hg7) this.d).Z1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                t5f t5fVar2 = (t5f) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                j50 j50Var = (j50) this.f;
                t5fVar2.getClass();
                if (i21.a) {
                    b50.q(arrayList3 != null ? arrayList3.size() : 0, qm8.o(j13, "loaded from cache ", " topics_count="));
                }
                t5fVar2.v(j13, arrayList3, null, true, 0, -1);
                t5fVar2.z(j13, true);
                if (t5fVar2.g(j13, j14) != null) {
                    j50Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new yvb().id = (int) j14;
                t5fVar2.w(j13, arrayList4, j50Var);
                return;
        }
    }

    public /* synthetic */ qw4(xw4 xw4Var, e00 e00Var, long j, n00 n00Var, long j2) {
        this.a = (byte) 0;
        this.d = xw4Var;
        this.e = e00Var;
        this.b = j;
        this.f = n00Var;
        this.c = j2;
    }

    public /* synthetic */ qw4(ut6 ut6Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = ut6Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public /* synthetic */ qw4(dc4 dc4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = dc4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public /* synthetic */ qw4(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ qw4(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
