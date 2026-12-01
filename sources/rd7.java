// default package

import android.content.SharedPreferences;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class rd7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ rd7(ix5 ix5Var, int i, long j, long j2, ix5 ix5Var2, ov1 ov1Var, ysb ysbVar) {
        this.e = ix5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = ix5Var2;
        this.h = ov1Var;
        this.n = ysbVar;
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
        fg7 fg7Var;
        boolean z;
        Integer num;
        boolean z2;
        ArrayList arrayList;
        a87 a87Var;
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
                fg7 fg7Var2 = (fg7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                gl6 gl6Var = (gl6) obj;
                ConcurrentHashMap concurrentHashMap = fg7Var2.Q;
                ConcurrentHashMap concurrentHashMap2 = fg7Var2.P;
                boolean z4 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j6 = this.c;
                if (z4 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = j6;
                    if (updates_channeldifference.new_messages.isEmpty()) {
                        j2 = j5;
                        b = 2;
                    } else {
                        gl6 gl6Var2 = new gl6();
                        iq5.S(updates_channeldifference.new_messages);
                        ArrayList arrayList3 = new ArrayList();
                        long j7 = -j;
                        Integer num2 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num2 == null) {
                            num2 = Integer.valueOf(fg7Var2.getMessagesStorage().U(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num2);
                        }
                        Integer num3 = num2;
                        Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(fg7Var2.getMessagesStorage().U(j7, true));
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
                                        boolean contains = fg7Var2.l0.contains(Long.valueOf(j7));
                                        arrayList = arrayList3;
                                        j3 = j5;
                                        i = i2;
                                        j4 = j7;
                                        a87Var = new a87(fg7Var2.currentAccount, message2, gl6Var, (gl6) null, contains, contains);
                                        message = a87Var.k;
                                        if ((message.out || message.from_scheduled) && a87Var.E4()) {
                                            arrayList.add(a87Var);
                                        }
                                        arrayList2 = (ArrayList) gl6Var2.f(j4);
                                        if (arrayList2 == null) {
                                            arrayList2 = of4.t(gl6Var2, j4);
                                        }
                                        arrayList2.add(a87Var);
                                    }
                                } else {
                                    num = num3;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = fg7Var2.l0.contains(Long.valueOf(j7));
                                arrayList = arrayList3;
                                j3 = j5;
                                i = i2;
                                j4 = j7;
                                a87Var = new a87(fg7Var2.currentAccount, message2, gl6Var, (gl6) null, contains2, contains2);
                                message = a87Var.k;
                                if (message.out) {
                                }
                                arrayList.add(a87Var);
                                arrayList2 = (ArrayList) gl6Var2.f(j4);
                                if (arrayList2 == null) {
                                }
                                arrayList2.add(a87Var);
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
                        gl.d3(new ac7(fg7Var2, gl6Var2, b));
                        fg7Var2.getMessagesStorage().a.c(new pk6(fg7Var2, arrayList3, updates_channeldifference, (byte) 25));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        b2 = b;
                        fg7Var = fg7Var2;
                    } else {
                        b2 = b;
                        fg7Var = fg7Var2;
                        fg7Var.X3(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    fg7Var.P3(1, j);
                    vi7 messagesStorage = fg7Var.getMessagesStorage();
                    messagesStorage.a.c(new tg7(messagesStorage, updates_channeldifference.pts, j, (byte) 5));
                } else if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                    long j8 = -j6;
                    Integer num7 = (Integer) concurrentHashMap2.get(Long.valueOf(j8));
                    if (num7 == null) {
                        num7 = Integer.valueOf(fg7Var2.getMessagesStorage().U(j8, false));
                        concurrentHashMap2.put(Long.valueOf(j8), num7);
                    }
                    Integer num8 = (Integer) concurrentHashMap.get(Long.valueOf(j8));
                    if (num8 == null) {
                        num8 = Integer.valueOf(fg7Var2.getMessagesStorage().U(j8, true));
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
                    vi7 messagesStorage2 = fg7Var2.getMessagesStorage();
                    db7 db7Var = new db7(fg7Var2, j6, (byte) 15);
                    aq3 aq3Var = messagesStorage2.a;
                    hz hzVar = new hz((Object) messagesStorage2, j6, this.b, updates_channeldifference, (Object) db7Var, (byte) 7);
                    j = j6;
                    aq3Var.c(hzVar);
                    j2 = j5;
                    fg7Var = fg7Var2;
                    b2 = 2;
                    z = false;
                } else {
                    j2 = j5;
                    z = true;
                    fg7Var = fg7Var2;
                    j = j6;
                    b2 = 2;
                }
                fg7Var.Q0.e(j);
                fg7Var.P0.put(j, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & b2) != 0) {
                    fg7Var.q0.put(j, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                }
                if (!updates_channeldifference.isFinal) {
                    fg7Var.I0(j);
                }
                if (r11.a) {
                    ae4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j);
                    ae4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                }
                if (j2 != 0) {
                    fg7Var.getMessagesStorage().r1(j2);
                }
                if (z) {
                    gl.d3(new db7(fg7Var, j, (byte) 4));
                    break;
                }
                break;
            case 1:
                ov1 ov1Var = (ov1) obj3;
                ysb ysbVar = (ysb) obj;
                ((ix5) obj4).v();
                SharedPreferences sharedPreferences = fg7.s1(this.b).X3;
                StringBuilder sb = new StringBuilder("sound_enabled_");
                long j9 = this.c;
                sb.append(ot7.p(j9, j5, false));
                boolean z5 = sharedPreferences.getBoolean(sb.toString(), true);
                boolean z6 = !z5;
                sharedPreferences.edit().putBoolean("sound_enabled_" + ot7.p(j9, j5, false), z6).apply();
                ((ix5) obj2).v();
                if (p31.a(ov1Var)) {
                    p31.S(z5 ? 1 : 0, ysbVar, ov1Var).j();
                    break;
                }
                break;
            case 2:
                nca ncaVar = (nca) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                a87 a87Var2 = (a87) obj;
                vi7 messagesStorage3 = ncaVar.getMessagesStorage();
                int i4 = this.b;
                Integer valueOf = Integer.valueOf(i4);
                int i5 = message4.id;
                int i6 = message4.date;
                long j10 = this.c;
                long j11 = this.d;
                messagesStorage3.c2(j10, j11, valueOf, i5, i6, 0, 0);
                ncaVar.getMessagesStorage().k1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                gl.d3(new hz(ncaVar, a87Var2, message4, j11, i4));
                break;
            case 3:
                k5 k5Var = (k5) obj4;
                int i7 = WearReplyReceiver.a;
                fg7.s1(k5Var.a).i4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i8 = WearReplyReceiver.a;
                fg7.s1(k5Var2.a).a4((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ rd7(fg7 fg7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, gl6 gl6Var, int i, long j2) {
        this.e = fg7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = gl6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ rd7(nca ncaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, a87 a87Var) {
        this.e = ncaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = a87Var;
    }

    public /* synthetic */ rd7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ rd7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
