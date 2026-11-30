// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qc7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ qc7(jw5 jw5Var, int i, long j, long j2, jw5 jw5Var2, cv1 cv1Var, trb trbVar) {
        this.e = jw5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = jw5Var2;
        this.h = cv1Var;
        this.n = trbVar;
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
        ef7 ef7Var;
        boolean z;
        Integer num;
        boolean z2;
        ArrayList arrayList;
        a77 a77Var;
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
                ef7 ef7Var2 = (ef7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                ik6 ik6Var = (ik6) obj;
                ConcurrentHashMap concurrentHashMap = ef7Var2.Q;
                ConcurrentHashMap concurrentHashMap2 = ef7Var2.P;
                boolean z4 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j6 = this.c;
                if (z4 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = j6;
                    if (updates_channeldifference.new_messages.isEmpty()) {
                        j2 = j5;
                        b = 2;
                    } else {
                        ik6 ik6Var2 = new ik6();
                        lp5.S(updates_channeldifference.new_messages);
                        ArrayList arrayList3 = new ArrayList();
                        long j7 = -j;
                        Integer num2 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num2 == null) {
                            num2 = Integer.valueOf(ef7Var2.getMessagesStorage().U(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num2);
                        }
                        Integer num3 = num2;
                        Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(ef7Var2.getMessagesStorage().U(j7, true));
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
                                        boolean contains = ef7Var2.l0.contains(Long.valueOf(j7));
                                        arrayList = arrayList3;
                                        j3 = j5;
                                        i = i2;
                                        j4 = j7;
                                        a77Var = new a77(ef7Var2.currentAccount, message2, ik6Var, (ik6) null, contains, contains);
                                        message = a77Var.k;
                                        if ((message.out || message.from_scheduled) && a77Var.E4()) {
                                            arrayList.add(a77Var);
                                        }
                                        arrayList2 = (ArrayList) ik6Var2.f(j4);
                                        if (arrayList2 == null) {
                                            arrayList2 = se4.t(ik6Var2, j4);
                                        }
                                        arrayList2.add(a77Var);
                                    }
                                } else {
                                    num = num3;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = ef7Var2.l0.contains(Long.valueOf(j7));
                                arrayList = arrayList3;
                                j3 = j5;
                                i = i2;
                                j4 = j7;
                                a77Var = new a77(ef7Var2.currentAccount, message2, ik6Var, (ik6) null, contains2, contains2);
                                message = a77Var.k;
                                if (message.out) {
                                }
                                arrayList.add(a77Var);
                                arrayList2 = (ArrayList) ik6Var2.f(j4);
                                if (arrayList2 == null) {
                                }
                                arrayList2.add(a77Var);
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
                        hl.d3(new ab7(ef7Var2, ik6Var2, b));
                        ef7Var2.getMessagesStorage().a.c(new ij6(ef7Var2, arrayList3, updates_channeldifference, (byte) 26));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        b2 = b;
                        ef7Var = ef7Var2;
                    } else {
                        b2 = b;
                        ef7Var = ef7Var2;
                        ef7Var.X3(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    ef7Var.P3(1, j);
                    uh7 messagesStorage = ef7Var.getMessagesStorage();
                    messagesStorage.a.c(new sf7(messagesStorage, updates_channeldifference.pts, j, (byte) 5));
                } else if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                    long j8 = -j6;
                    Integer num7 = (Integer) concurrentHashMap2.get(Long.valueOf(j8));
                    if (num7 == null) {
                        num7 = Integer.valueOf(ef7Var2.getMessagesStorage().U(j8, false));
                        concurrentHashMap2.put(Long.valueOf(j8), num7);
                    }
                    Integer num8 = (Integer) concurrentHashMap.get(Long.valueOf(j8));
                    if (num8 == null) {
                        num8 = Integer.valueOf(ef7Var2.getMessagesStorage().U(j8, true));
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
                    uh7 messagesStorage2 = ef7Var2.getMessagesStorage();
                    ca7 ca7Var = new ca7(ef7Var2, j6, (byte) 15);
                    gp3 gp3Var = messagesStorage2.a;
                    vy vyVar = new vy((Object) messagesStorage2, j6, this.b, updates_channeldifference, (Object) ca7Var, (byte) 7);
                    j = j6;
                    gp3Var.c(vyVar);
                    j2 = j5;
                    ef7Var = ef7Var2;
                    b2 = 2;
                    z = false;
                } else {
                    j2 = j5;
                    z = true;
                    ef7Var = ef7Var2;
                    j = j6;
                    b2 = 2;
                }
                ef7Var.Q0.e(j);
                ef7Var.P0.put(j, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & b2) != 0) {
                    ef7Var.q0.put(j, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                }
                if (!updates_channeldifference.isFinal) {
                    ef7Var.I0(j);
                }
                if (g11.a) {
                    ed4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j);
                    ed4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                }
                if (j2 != 0) {
                    ef7Var.getMessagesStorage().r1(j2);
                }
                if (z) {
                    hl.d3(new ca7(ef7Var, j, (byte) 4));
                    break;
                }
                break;
            case 1:
                cv1 cv1Var = (cv1) obj3;
                trb trbVar = (trb) obj;
                ((jw5) obj4).v();
                SharedPreferences sharedPreferences = ef7.s1(this.b).X3;
                StringBuilder sb = new StringBuilder("sound_enabled_");
                long j9 = this.c;
                sb.append(ls7.p(j9, j5, false));
                boolean z5 = sharedPreferences.getBoolean(sb.toString(), true);
                boolean z6 = !z5;
                sharedPreferences.edit().putBoolean("sound_enabled_" + ls7.p(j9, j5, false), z6).apply();
                ((jw5) obj2).v();
                if (e31.a(cv1Var)) {
                    e31.S(z5 ? 1 : 0, trbVar, cv1Var).j();
                    break;
                }
                break;
            case 2:
                kba kbaVar = (kba) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                a77 a77Var2 = (a77) obj;
                uh7 messagesStorage3 = kbaVar.getMessagesStorage();
                int i4 = this.b;
                Integer valueOf = Integer.valueOf(i4);
                int i5 = message4.id;
                int i6 = message4.date;
                long j10 = this.c;
                long j11 = this.d;
                messagesStorage3.c2(j10, j11, valueOf, i5, i6, 0, 0);
                kbaVar.getMessagesStorage().k1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                hl.d3(new vy(kbaVar, a77Var2, message4, j11, i4));
                break;
            case 3:
                k5 k5Var = (k5) obj4;
                int i7 = WearReplyReceiver.a;
                ef7.s1(k5Var.a).i4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i8 = WearReplyReceiver.a;
                ef7.s1(k5Var2.a).a4((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ qc7(ef7 ef7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, ik6 ik6Var, int i, long j2) {
        this.e = ef7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = ik6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ qc7(kba kbaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, a77 a77Var) {
        this.e = kbaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = a77Var;
    }

    public /* synthetic */ qc7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ qc7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
