// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class hg7 implements Runnable {
    public final /* synthetic */ byte a = 4;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ hg7(wz5 wz5Var, int i, long j, long j2, wz5 wz5Var2, kw1 kw1Var, iwb iwbVar) {
        this.e = wz5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = wz5Var2;
        this.h = kw1Var;
        this.n = iwbVar;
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
        xi7 xi7Var;
        boolean z;
        Integer num;
        boolean z2;
        ArrayList arrayList;
        pa7 pa7Var;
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
                xi7 xi7Var2 = (xi7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                wn6 wn6Var = (wn6) obj;
                ConcurrentHashMap concurrentHashMap = xi7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = xi7Var2.R;
                boolean z4 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j6 = this.c;
                if (z4 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = j6;
                    if (updates_channeldifference.new_messages.isEmpty()) {
                        j2 = j5;
                        b = 2;
                    } else {
                        wn6 wn6Var2 = new wn6();
                        vs5.T(updates_channeldifference.new_messages);
                        ArrayList arrayList3 = new ArrayList();
                        long j7 = -j;
                        Integer num2 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num2 == null) {
                            num2 = Integer.valueOf(xi7Var2.getMessagesStorage().U(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num2);
                        }
                        Integer num3 = num2;
                        Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(xi7Var2.getMessagesStorage().U(j7, true));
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
                                        boolean contains = xi7Var2.n0.contains(Long.valueOf(j7));
                                        arrayList = arrayList3;
                                        j3 = j5;
                                        i = i2;
                                        j4 = j7;
                                        pa7Var = new pa7(xi7Var2.currentAccount, message2, wn6Var, (wn6) null, contains, contains);
                                        message = pa7Var.k;
                                        if ((message.out || message.from_scheduled) && pa7Var.F4()) {
                                            arrayList.add(pa7Var);
                                        }
                                        arrayList2 = (ArrayList) wn6Var2.f(j4);
                                        if (arrayList2 == null) {
                                            arrayList2 = bh4.s(wn6Var2, j4);
                                        }
                                        arrayList2.add(pa7Var);
                                    }
                                } else {
                                    num = num3;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = xi7Var2.n0.contains(Long.valueOf(j7));
                                arrayList = arrayList3;
                                j3 = j5;
                                i = i2;
                                j4 = j7;
                                pa7Var = new pa7(xi7Var2.currentAccount, message2, wn6Var, (wn6) null, contains2, contains2);
                                message = pa7Var.k;
                                if (message.out) {
                                }
                                arrayList.add(pa7Var);
                                arrayList2 = (ArrayList) wn6Var2.f(j4);
                                if (arrayList2 == null) {
                                }
                                arrayList2.add(pa7Var);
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
                        bm.f3(new df7(xi7Var2, wn6Var2, b));
                        xi7Var2.getMessagesStorage().a.b(new fn6(xi7Var2, arrayList3, updates_channeldifference, (byte) 25));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        b2 = b;
                        xi7Var = xi7Var2;
                    } else {
                        b2 = b;
                        xi7Var = xi7Var2;
                        xi7Var.Y3(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    xi7Var.Q3(1, j);
                    ml7 messagesStorage = xi7Var.getMessagesStorage();
                    messagesStorage.a.b(new nj7(messagesStorage, updates_channeldifference.pts, j, (byte) 5));
                } else if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                    long j8 = -j6;
                    Integer num7 = (Integer) concurrentHashMap2.get(Long.valueOf(j8));
                    if (num7 == null) {
                        num7 = Integer.valueOf(xi7Var2.getMessagesStorage().U(j8, false));
                        concurrentHashMap2.put(Long.valueOf(j8), num7);
                    }
                    Integer num8 = (Integer) concurrentHashMap.get(Long.valueOf(j8));
                    if (num8 == null) {
                        num8 = Integer.valueOf(xi7Var2.getMessagesStorage().U(j8, true));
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
                    ml7 messagesStorage2 = xi7Var2.getMessagesStorage();
                    ud7 ud7Var = new ud7(xi7Var2, j6, (byte) 15);
                    dr3 dr3Var = messagesStorage2.a;
                    g00 g00Var = new g00((Object) messagesStorage2, j6, this.b, updates_channeldifference, (Object) ud7Var, (byte) 7);
                    j = j6;
                    dr3Var.b(g00Var);
                    j2 = j5;
                    xi7Var = xi7Var2;
                    b2 = 2;
                    z = false;
                } else {
                    j2 = j5;
                    z = true;
                    xi7Var = xi7Var2;
                    j = j6;
                    b2 = 2;
                }
                xi7Var.S0.e(j);
                xi7Var.R0.put(j, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & b2) != 0) {
                    xi7Var.s0.put(j, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                }
                if (!updates_channeldifference.isFinal) {
                    xi7Var.I0(j);
                }
                if (o21.a) {
                    mf4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j);
                    mf4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                }
                if (j2 != 0) {
                    xi7Var.getMessagesStorage().s1(j2);
                }
                if (z) {
                    bm.f3(new ud7(xi7Var, j, (byte) 4));
                    break;
                }
                break;
            case 1:
                kw1 kw1Var = (kw1) obj3;
                iwb iwbVar = (iwb) obj;
                ((wz5) obj4).v();
                SharedPreferences sharedPreferences = xi7.s1(this.b).Z3;
                StringBuilder sb = new StringBuilder("sound_enabled_");
                long j9 = this.c;
                sb.append(cx7.p(j9, j5, false));
                boolean z5 = sharedPreferences.getBoolean(sb.toString(), true);
                boolean z6 = !z5;
                sharedPreferences.edit().putBoolean("sound_enabled_" + cx7.p(j9, j5, false), z6).apply();
                ((wz5) obj2).v();
                if (m41.a(kw1Var)) {
                    m41.S(z5 ? 1 : 0, iwbVar, kw1Var).j();
                    break;
                }
                break;
            case 2:
                qfa qfaVar = (qfa) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                pa7 pa7Var2 = (pa7) obj;
                ml7 messagesStorage3 = qfaVar.getMessagesStorage();
                int i4 = this.b;
                Integer valueOf = Integer.valueOf(i4);
                int i5 = message4.id;
                int i6 = message4.date;
                long j10 = this.c;
                long j11 = this.d;
                messagesStorage3.d2(j10, j11, valueOf, i5, i6, 0, 0);
                qfaVar.getMessagesStorage().l1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                bm.f3(new g00(qfaVar, pa7Var2, message4, j11, i4));
                break;
            case 3:
                k5 k5Var = (k5) obj4;
                int i7 = WearReplyReceiver.a;
                xi7.s1(k5Var.a).j4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i8 = WearReplyReceiver.a;
                xi7.s1(k5Var2.a).b4((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ hg7(xi7 xi7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, wn6 wn6Var, int i, long j2) {
        this.e = xi7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = wn6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ hg7(qfa qfaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, pa7 pa7Var) {
        this.e = qfaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = pa7Var;
    }

    public /* synthetic */ hg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ hg7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
