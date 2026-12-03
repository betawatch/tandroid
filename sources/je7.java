// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class je7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ je7(by5 by5Var, int i, long j, long j2, by5 by5Var2, bw1 bw1Var, rtb rtbVar) {
        this.e = by5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = by5Var2;
        this.h = bw1Var;
        this.n = rtbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0299  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        long j2;
        byte b;
        byte b2;
        yg7 yg7Var;
        boolean z;
        Integer num;
        boolean z2;
        ArrayList arrayList;
        s87 s87Var;
        long j3;
        int i;
        long j4;
        TLRPC.Message message;
        ArrayList arrayList2;
        boolean z3;
        byte b3 = this.a;
        long j5 = this.d;
        Object obj = this.n;
        Object obj2 = this.f;
        Object obj3 = this.h;
        Object obj4 = this.e;
        switch (b3) {
            case 0:
                yg7 yg7Var2 = (yg7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                zl6 zl6Var = (zl6) obj;
                ConcurrentHashMap concurrentHashMap = yg7Var2.Q;
                ConcurrentHashMap concurrentHashMap2 = yg7Var2.P;
                boolean z4 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j6 = this.c;
                if (z4 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = j6;
                    if (updates_channeldifference.new_messages.isEmpty()) {
                        j2 = j5;
                        b = 2;
                    } else {
                        zl6 zl6Var2 = new zl6();
                        br5.T(updates_channeldifference.new_messages);
                        ArrayList arrayList3 = new ArrayList();
                        long j7 = -j;
                        Integer num2 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num2 == null) {
                            num2 = Integer.valueOf(yg7Var2.getMessagesStorage().U(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num2);
                        }
                        Integer num3 = num2;
                        Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(yg7Var2.getMessagesStorage().U(j7, true));
                            concurrentHashMap.put(Long.valueOf(j7), num4);
                        }
                        Integer num5 = num4;
                        int i2 = 0;
                        while (i2 < updates_channeldifference.new_messages.size()) {
                            TLRPC.Message message2 = updates_channeldifference.new_messages.get(i2);
                            Integer num6 = num5;
                            if (message2 instanceof TLRPC.TL_messageEmpty) {
                                j3 = j5;
                                num = num3;
                                arrayList = arrayList3;
                                j4 = j7;
                                i = i2;
                            } else {
                                if (chat == null || !chat.left) {
                                    num = num3;
                                    if ((message2.out ? num6 : num3).intValue() < message2.id && !(message2.action instanceof TLRPC.TL_messageActionChannelCreate)) {
                                        z2 = true;
                                        message2.unread = z2;
                                        boolean contains = yg7Var2.l0.contains(Long.valueOf(j7));
                                        arrayList = arrayList3;
                                        j3 = j5;
                                        i = i2;
                                        j4 = j7;
                                        s87Var = new s87(yg7Var2.currentAccount, message2, zl6Var, (zl6) null, contains, contains);
                                        message = s87Var.k;
                                        if ((message.out || message.from_scheduled) && s87Var.E4()) {
                                            arrayList.add(s87Var);
                                        }
                                        arrayList2 = (ArrayList) zl6Var2.f(j4);
                                        if (arrayList2 == null) {
                                            arrayList2 = ig4.s(zl6Var2, j4);
                                        }
                                        arrayList2.add(s87Var);
                                    }
                                } else {
                                    num = num3;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = yg7Var2.l0.contains(Long.valueOf(j7));
                                arrayList = arrayList3;
                                j3 = j5;
                                i = i2;
                                j4 = j7;
                                s87Var = new s87(yg7Var2.currentAccount, message2, zl6Var, (zl6) null, contains2, contains2);
                                message = s87Var.k;
                                if (message.out) {
                                }
                                arrayList.add(s87Var);
                                arrayList2 = (ArrayList) zl6Var2.f(j4);
                                if (arrayList2 == null) {
                                }
                                arrayList2.add(s87Var);
                            }
                            i2 = i + 1;
                            num5 = num6;
                            j7 = j4;
                            arrayList3 = arrayList;
                            num3 = num;
                            j5 = j3;
                        }
                        j2 = j5;
                        b = 2;
                        ol.d3(new sc7(yg7Var2, zl6Var2, b));
                        yg7Var2.getMessagesStorage().a.c(new il6(yg7Var2, arrayList3, updates_channeldifference, (byte) 25));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        b2 = b;
                        yg7Var = yg7Var2;
                    } else {
                        b2 = b;
                        yg7Var = yg7Var2;
                        yg7Var.W3(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    yg7Var.O3(1, j);
                    oj7 messagesStorage = yg7Var.getMessagesStorage();
                    messagesStorage.a.c(new lh7(messagesStorage, updates_channeldifference.pts, j, (byte) 5));
                } else if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                    long j8 = -j6;
                    Integer num7 = (Integer) concurrentHashMap2.get(Long.valueOf(j8));
                    if (num7 == null) {
                        num7 = Integer.valueOf(yg7Var2.getMessagesStorage().U(j8, false));
                        concurrentHashMap2.put(Long.valueOf(j8), num7);
                    }
                    Integer num8 = (Integer) concurrentHashMap.get(Long.valueOf(j8));
                    if (num8 == null) {
                        num8 = Integer.valueOf(yg7Var2.getMessagesStorage().U(j8, true));
                        concurrentHashMap.put(Long.valueOf(j8), num8);
                    }
                    for (int i3 = 0; i3 < updates_channeldifference.messages.size(); i3++) {
                        TLRPC.Message message3 = updates_channeldifference.messages.get(i3);
                        message3.dialog_id = j8;
                        if (!(message3.action instanceof TLRPC.TL_messageActionChannelCreate) && (chat == null || !chat.left)) {
                            if ((message3.out ? num8 : num7).intValue() < message3.id) {
                                z3 = true;
                                message3.unread = z3;
                            }
                        }
                        z3 = false;
                        message3.unread = z3;
                    }
                    oj7 messagesStorage2 = yg7Var2.getMessagesStorage();
                    vb7 vb7Var = new vb7(yg7Var2, j6, (byte) 15);
                    uq3 uq3Var = messagesStorage2.a;
                    uz uzVar = new uz((Object) messagesStorage2, j6, this.b, updates_channeldifference, (Object) vb7Var, (byte) 7);
                    j = j6;
                    uq3Var.c(uzVar);
                    j2 = j5;
                    yg7Var = yg7Var2;
                    b2 = 2;
                    z = false;
                } else {
                    j2 = j5;
                    z = true;
                    yg7Var = yg7Var2;
                    j = j6;
                    b2 = 2;
                }
                yg7Var.Q0.e(j);
                yg7Var.P0.put(j, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & b2) != 0) {
                    yg7Var.q0.put(j, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                }
                if (!updates_channeldifference.isFinal) {
                    yg7Var.I0(j);
                }
                if (d21.a) {
                    ue4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j);
                    ue4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                }
                if (j2 != 0) {
                    yg7Var.getMessagesStorage().r1(j2);
                }
                if (z) {
                    ol.d3(new vb7(yg7Var, j, (byte) 4));
                    break;
                }
                break;
            case 1:
                bw1 bw1Var = (bw1) obj3;
                rtb rtbVar = (rtb) obj;
                ((by5) obj4).v();
                SharedPreferences sharedPreferences = yg7.s1(this.b).X3;
                StringBuilder sb = new StringBuilder("sound_enabled_");
                long j9 = this.c;
                sb.append(eu7.p(j9, j5, false));
                boolean z5 = sharedPreferences.getBoolean(sb.toString(), true);
                boolean z6 = !z5;
                sharedPreferences.edit().putBoolean("sound_enabled_" + eu7.p(j9, j5, false), z6).apply();
                ((by5) obj2).v();
                if (b41.a(bw1Var)) {
                    b41.S(z5 ? 1 : 0, rtbVar, bw1Var).j();
                    break;
                }
                break;
            case 2:
                cda cdaVar = (cda) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                s87 s87Var2 = (s87) obj;
                oj7 messagesStorage3 = cdaVar.getMessagesStorage();
                int i4 = this.b;
                Integer valueOf = Integer.valueOf(i4);
                int i5 = message4.id;
                int i6 = message4.date;
                long j10 = this.c;
                long j11 = this.d;
                messagesStorage3.c2(j10, j11, valueOf, i5, i6, 0, 0);
                cdaVar.getMessagesStorage().k1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                ol.d3(new uz(cdaVar, s87Var2, message4, j11, i4));
                break;
            case 3:
                k5 k5Var = (k5) obj4;
                int i7 = WearReplyReceiver.a;
                yg7.s1(k5Var.a).h4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i8 = WearReplyReceiver.a;
                yg7.s1(k5Var2.a).Z3((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ je7(yg7 yg7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, zl6 zl6Var, int i, long j2) {
        this.e = yg7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = zl6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ je7(cda cdaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, s87 s87Var) {
        this.e = cdaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = s87Var;
    }

    public /* synthetic */ je7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ je7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
