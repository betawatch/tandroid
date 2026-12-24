// default package

import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_payments_launchPrepaidGiveaway;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e05(sbc sbcVar, long j, ArrayList arrayList, long j2, w40 w40Var) {
        this.a = (byte) 8;
        this.d = sbcVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = w40Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [org.telegram.tgnet.TLRPC$TL_inputStorePaymentStarsGiveaway] */
    /* JADX WARN: Type inference failed for: r10v4, types: [org.telegram.tgnet.TLRPC$InputStorePaymentPurpose] */
    /* JADX WARN: Type inference failed for: r10v5, types: [org.telegram.tgnet.TLRPC$TL_inputStorePaymentPremiumGiveaway] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? tL_inputStorePaymentStarsGiveaway;
        byte b = 2;
        switch (this.a) {
            case 0:
                l05 l05Var = (l05) this.d;
                uz uzVar = (uz) this.e;
                long j = this.b;
                e00 e00Var = (e00) this.f;
                long j2 = this.c;
                if (a9b.v(l05Var.currentAccount, false).e) {
                    l05Var.k(j, e00Var, j2, uzVar);
                    return;
                } else {
                    uzVar.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                }
            case 1:
                sbc sbcVar = (sbc) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    tL_forumTopic.totalMessagesCount = messages_messages.count;
                    sbcVar.getMessagesStorage().l2(j3, tL_forumTopic, 16);
                    if (messages_messages.count == 0 && sbcVar.getMessagesController().C2(j3)) {
                        en7 messagesStorage = sbcVar.getMessagesStorage();
                        messagesStorage.a.b(new il7(messagesStorage, j3, j4, (byte) 2));
                        sbcVar.t(-j3, j4);
                    }
                    xw7.f(sbcVar.currentAccount).k(xw7.y5, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                hp0 hp0Var = (hp0) this.d;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) this.e;
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = vo0.n(hp0Var.d2);
                int i = hp0Var.a2;
                int i2 = s88.w;
                boolean z = i == 1;
                hp0Var.h2.b(true);
                ArrayList arrayList = hp0Var.T1;
                ArrayList arrayList2 = hp0Var.V1;
                TLRPC.Chat chat = hp0Var.S1;
                boolean z2 = hp0Var.o2;
                boolean z3 = hp0Var.n2;
                int i3 = prepaidGiveaway.quantity;
                String str = hp0Var.m2;
                dp0 dp0Var = new dp0(hp0Var, tL_prepaidStarsGiveaway, j5, j6, prepaidGiveaway);
                ap0 ap0Var = new ap0(hp0Var, (byte) 6);
                pk7 u1 = pk7.u1(znc.t0);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
                if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                    tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentPremiumGiveaway();
                    tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z;
                    tL_inputStorePaymentStarsGiveaway.winners_are_visible = z2;
                    tL_inputStorePaymentStarsGiveaway.prize_description = str;
                    tL_inputStorePaymentStarsGiveaway.until_date = n;
                    int i4 = tL_inputStorePaymentStarsGiveaway.flags;
                    tL_inputStorePaymentStarsGiveaway.flags = i4 | 6;
                    if (z3) {
                        tL_inputStorePaymentStarsGiveaway.flags = i4 | 22;
                    }
                    tL_inputStorePaymentStarsGiveaway.random_id = System.currentTimeMillis();
                    tL_inputStorePaymentStarsGiveaway.additional_peers = new ArrayList<>();
                    tL_inputStorePaymentStarsGiveaway.boost_peer = u1.l1(-chat.id);
                    tL_inputStorePaymentStarsGiveaway.currency = "";
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj)).iso2);
                    }
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList.get(i6);
                        i6++;
                        TLObject tLObject2 = (TLObject) obj2;
                        if (tLObject2 instanceof TLRPC.Chat) {
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(u1.l1(-((TLRPC.Chat) tLObject2).id));
                        }
                    }
                } else {
                    if (!(prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway)) {
                        return;
                    }
                    tL_inputStorePaymentStarsGiveaway = new TLRPC.TL_inputStorePaymentStarsGiveaway();
                    tL_inputStorePaymentStarsGiveaway.only_new_subscribers = z;
                    tL_inputStorePaymentStarsGiveaway.winners_are_visible = z2;
                    tL_inputStorePaymentStarsGiveaway.prize_description = str;
                    tL_inputStorePaymentStarsGiveaway.until_date = n;
                    int i7 = tL_inputStorePaymentStarsGiveaway.flags;
                    tL_inputStorePaymentStarsGiveaway.flags = i7 | 6;
                    if (z3) {
                        tL_inputStorePaymentStarsGiveaway.flags = i7 | 22;
                    }
                    tL_inputStorePaymentStarsGiveaway.random_id = System.currentTimeMillis();
                    tL_inputStorePaymentStarsGiveaway.additional_peers = new ArrayList<>();
                    tL_inputStorePaymentStarsGiveaway.boost_peer = u1.l1(-chat.id);
                    tL_inputStorePaymentStarsGiveaway.currency = "";
                    tL_inputStorePaymentStarsGiveaway.stars = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
                    tL_inputStorePaymentStarsGiveaway.users = prepaidGiveaway.quantity;
                    int size3 = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        Object obj3 = arrayList2.get(i8);
                        i8++;
                        tL_inputStorePaymentStarsGiveaway.countries_iso2.add(((TLRPC.TL_help_country) ((TLObject) obj3)).iso2);
                    }
                    int size4 = arrayList.size();
                    int i9 = 0;
                    while (i9 < size4) {
                        Object obj4 = arrayList.get(i9);
                        i9++;
                        TLObject tLObject3 = (TLObject) obj4;
                        if (tLObject3 instanceof TLRPC.Chat) {
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(u1.l1(-((TLRPC.Chat) tLObject3).id));
                        }
                    }
                }
                TLMethod_payments_launchPrepaidGiveaway tLMethod_payments_launchPrepaidGiveaway = new TLMethod_payments_launchPrepaidGiveaway();
                tLMethod_payments_launchPrepaidGiveaway.giveaway_id = prepaidGiveaway.id;
                tLMethod_payments_launchPrepaidGiveaway.peer = u1.l1(-chat.id);
                tLMethod_payments_launchPrepaidGiveaway.purpose = tL_inputStorePaymentStarsGiveaway;
                connectionsManager.sendRequest(tLMethod_payments_launchPrepaidGiveaway, new mo0((cqc) ap0Var, u1, (cqc) dp0Var, b));
                return;
            case 3:
                g16 g16Var = (g16) this.d;
                long j7 = this.b;
                long j8 = this.c;
                zv1 zv1Var = (zv1) this.e;
                k0c k0cVar = (k0c) this.f;
                g16Var.v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                zv1Var.presentFragment(new b69(bundle, k0cVar));
                return;
            case 4:
                ef4 ef4Var = (ef4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = ef4Var.f(j9, j10, ef4Var.N);
                } catch (Throwable th) {
                    zf4.g(th, true);
                    jArr[0] = 0;
                }
                if (ef4Var.Z == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((uz6) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                en7 en7Var = (en7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                en7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = en7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
                        while (sQLiteCursor.next()) {
                            NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                            if (byteBufferValue != null) {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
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
                    en7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((en7) this.d).X1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                sbc sbcVar2 = (sbc) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                w40 w40Var = (w40) this.f;
                sbcVar2.getClass();
                if (l21.a) {
                    o40.q(arrayList3 != null ? arrayList3.size() : 0, vu8.o(j13, "loaded from cache ", " topics_count="));
                }
                sbcVar2.v(j13, arrayList3, null, true, 0, -1);
                sbcVar2.z(j13, true);
                if (sbcVar2.g(j13, j14) != null) {
                    w40Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j14;
                sbcVar2.w(j13, arrayList4, w40Var);
                return;
        }
    }

    public /* synthetic */ e05(l05 l05Var, uz uzVar, long j, e00 e00Var, long j2) {
        this.a = (byte) 0;
        this.d = l05Var;
        this.e = uzVar;
        this.b = j;
        this.f = e00Var;
        this.c = j2;
    }

    public /* synthetic */ e05(uz6 uz6Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = uz6Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public /* synthetic */ e05(ef4 ef4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = ef4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public /* synthetic */ e05(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ e05(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
