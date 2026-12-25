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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class d55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d55(gic gicVar, long j, ArrayList arrayList, long j2, g60 g60Var) {
        this.a = (byte) 8;
        this.d = gicVar;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = g60Var;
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
                k55 k55Var = (k55) this.d;
                a10 a10Var = (a10) this.e;
                long j = this.b;
                j10 j10Var = (j10) this.f;
                long j2 = this.c;
                if (zfb.v(k55Var.currentAccount, false).e) {
                    k55Var.k(j, j10Var, j2, a10Var);
                    return;
                } else {
                    a10Var.a(Boolean.FALSE, "NO_BALANCE");
                    return;
                }
            case 1:
                gic gicVar = (gic) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) this.f;
                long j3 = this.b;
                long j4 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    tL_forumTopic.totalMessagesCount = messages_messages.count;
                    gicVar.getMessagesStorage().l2(j3, tL_forumTopic, 16);
                    if (messages_messages.count == 0 && gicVar.getMessagesController().F2(j3)) {
                        qs7 messagesStorage = gicVar.getMessagesStorage();
                        messagesStorage.a.b(new vq7(messagesStorage, j3, j4, (byte) 2));
                        gicVar.t(-j3, j4);
                    }
                    v28.f(gicVar.currentAccount).k(v28.z5, Long.valueOf(-j3), Boolean.TRUE);
                    return;
                }
                return;
            case 2:
                yq0 yq0Var = (yq0) this.d;
                TL_stories.PrepaidGiveaway prepaidGiveaway = (TL_stories.PrepaidGiveaway) this.e;
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) this.f;
                long j5 = this.b;
                long j6 = this.c;
                int n = mq0.n(yq0Var.g2);
                int i = yq0Var.d2;
                int i2 = ee8.w;
                boolean z = i == 1;
                yq0Var.k2.b(true);
                ArrayList arrayList = yq0Var.W1;
                ArrayList arrayList2 = yq0Var.Y1;
                TLRPC.Chat chat = yq0Var.V1;
                boolean z2 = yq0Var.r2;
                boolean z3 = yq0Var.q2;
                int i3 = prepaidGiveaway.quantity;
                String str = yq0Var.p2;
                uq0 uq0Var = new uq0(yq0Var, tL_prepaidStarsGiveaway, j5, j6, prepaidGiveaway);
                rq0 rq0Var = new rq0(yq0Var, (byte) 6);
                cq7 w1 = cq7.w1(yuc.w0);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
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
                    tL_inputStorePaymentStarsGiveaway.boost_peer = w1.n1(-chat.id);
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
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(w1.n1(-((TLRPC.Chat) tLObject2).id));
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
                    tL_inputStorePaymentStarsGiveaway.boost_peer = w1.n1(-chat.id);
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
                            tL_inputStorePaymentStarsGiveaway.additional_peers.add(w1.n1(-((TLRPC.Chat) tLObject3).id));
                        }
                    }
                }
                TLMethod_payments_launchPrepaidGiveaway tLMethod_payments_launchPrepaidGiveaway = new TLMethod_payments_launchPrepaidGiveaway();
                tLMethod_payments_launchPrepaidGiveaway.giveaway_id = prepaidGiveaway.id;
                tLMethod_payments_launchPrepaidGiveaway.peer = w1.n1(-chat.id);
                tLMethod_payments_launchPrepaidGiveaway.purpose = tL_inputStorePaymentStarsGiveaway;
                connectionsManager.sendRequest(tLMethod_payments_launchPrepaidGiveaway, new dq0((cxc) rq0Var, w1, (cxc) uq0Var, b));
                return;
            case 3:
                d76 d76Var = (d76) this.d;
                long j7 = this.b;
                long j8 = this.c;
                wx1 wx1Var = (wx1) this.e;
                z6c z6cVar = (z6c) this.f;
                d76Var.v();
                Bundle bundle = new Bundle();
                bundle.putLong("dialog_id", j7);
                bundle.putLong("topic_id", j8);
                wx1Var.presentFragment(new sb9(bundle, z6cVar));
                return;
            case 4:
                wj4 wj4Var = (wj4) this.d;
                long[] jArr = (long[]) this.e;
                long j9 = this.b;
                long j10 = this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.f;
                try {
                    jArr[0] = wj4Var.f(j9, j10, wj4Var.N);
                } catch (Throwable th) {
                    rk4.g(th, true);
                    jArr[0] = 0;
                }
                if (wj4Var.Z == 3) {
                    jArr[1] = 1;
                }
                countDownLatch.countDown();
                return;
            case 5:
                ((i57) this.d).getNotificationCenter().k(76, Long.valueOf(this.b), (ArrayList) this.e, (ArrayList) this.f, Long.valueOf(this.c));
                return;
            case 6:
                qs7 qs7Var = (qs7) this.d;
                long j11 = this.b;
                long j12 = this.c;
                AtomicReference atomicReference = (AtomicReference) this.e;
                CountDownLatch countDownLatch2 = (CountDownLatch) this.f;
                qs7Var.getClass();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        sQLiteCursor = qs7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j11 + " AND mid = " + j12 + " LIMIT 1", new Object[0]);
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
                    qs7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                }
                countDownLatch2.countDown();
                return;
            case 7:
                ((qs7) this.d).X1(this.b, this.c, (ArrayList) this.e, (ArrayList) this.f);
                return;
            default:
                gic gicVar2 = (gic) this.d;
                long j13 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                long j14 = this.c;
                g60 g60Var = (g60) this.f;
                gicVar2.getClass();
                if (e41.a) {
                    y50.q(arrayList3 != null ? arrayList3.size() : 0, k09.o(j13, "loaded from cache ", " topics_count="));
                }
                gicVar2.v(j13, arrayList3, null, true, 0, -1);
                gicVar2.z(j13, true);
                if (gicVar2.g(j13, j14) != null) {
                    g60Var.run();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                new TLRPC.TL_forumTopic().id = (int) j14;
                gicVar2.w(j13, arrayList4, g60Var);
                return;
        }
    }

    public /* synthetic */ d55(k55 k55Var, a10 a10Var, long j, j10 j10Var, long j2) {
        this.a = (byte) 0;
        this.d = k55Var;
        this.e = a10Var;
        this.b = j;
        this.f = j10Var;
        this.c = j2;
    }

    public /* synthetic */ d55(i57 i57Var, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = i57Var;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }

    public /* synthetic */ d55(wj4 wj4Var, long[] jArr, long j, long j2, CountDownLatch countDownLatch) {
        this.a = (byte) 4;
        this.d = wj4Var;
        this.e = jArr;
        this.b = j;
        this.c = j2;
        this.f = countDownLatch;
    }

    public /* synthetic */ d55(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ d55(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }
}
