// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class hn7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ hn7(d76 d76Var, int i, long j, long j2, d76 d76Var2, wx1 wx1Var, z6c z6cVar) {
        this.e = d76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = d76Var2;
        this.h = wx1Var;
        this.n = z6cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0430  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        long j2;
        cq7 cq7Var;
        boolean z;
        int i;
        int i2;
        boolean z2;
        qh7 qh7Var;
        TLRPC.Message message;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        long[] jArr;
        String sb;
        byte b = this.a;
        int i3 = this.b;
        long j3 = this.c;
        long j4 = this.d;
        Object obj = this.n;
        Object obj2 = this.f;
        Object obj3 = this.h;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                byte b2 = 16;
                cq7 cq7Var2 = (cq7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                jv6 jv6Var = (jv6) obj;
                ConcurrentHashMap concurrentHashMap = cq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = cq7Var2.U;
                boolean z5 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j5 = this.c;
                if (z5 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = 0;
                    j2 = j5;
                    if (!updates_channeldifference.new_messages.isEmpty()) {
                        jv6 jv6Var2 = new jv6();
                        sz5.T(updates_channeldifference.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j6 = -j2;
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j6));
                        if (num == null) {
                            i = 0;
                            num = Integer.valueOf(cq7Var2.getMessagesStorage().U(j6, false));
                            concurrentHashMap2.put(Long.valueOf(j6), num);
                        } else {
                            i = 0;
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j6));
                        if (num2 == null) {
                            num2 = Integer.valueOf(cq7Var2.getMessagesStorage().U(j6, true));
                            concurrentHashMap.put(Long.valueOf(j6), num2);
                        }
                        int i4 = i;
                        while (i4 < updates_channeldifference.new_messages.size()) {
                            TLRPC.Message message2 = updates_channeldifference.new_messages.get(i4);
                            if (message2 instanceof TLRPC.TL_messageEmpty) {
                                i2 = i4;
                            } else {
                                if (chat == null || !chat.left) {
                                    i2 = i4;
                                    if ((message2.out ? num2 : num).intValue() < message2.id && !(message2.action instanceof TLRPC.TL_messageActionChannelCreate)) {
                                        z2 = true;
                                        message2.unread = z2;
                                        boolean contains = cq7Var2.q0.contains(Long.valueOf(j6));
                                        qh7Var = new qh7(cq7Var2.currentAccount, message2, jv6Var, (jv6) null, contains, contains);
                                        message = qh7Var.k;
                                        if ((message.out || message.from_scheduled) && qh7Var.R4()) {
                                            arrayList2.add(qh7Var);
                                        }
                                        arrayList = (ArrayList) jv6Var2.f(j6);
                                        if (arrayList == null) {
                                            arrayList = jz6.r(jv6Var2, j6);
                                        }
                                        arrayList.add(qh7Var);
                                    }
                                } else {
                                    i2 = i4;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = cq7Var2.q0.contains(Long.valueOf(j6));
                                qh7Var = new qh7(cq7Var2.currentAccount, message2, jv6Var, (jv6) null, contains2, contains2);
                                message = qh7Var.k;
                                if (message.out) {
                                }
                                arrayList2.add(qh7Var);
                                arrayList = (ArrayList) jv6Var2.f(j6);
                                if (arrayList == null) {
                                }
                                arrayList.add(qh7Var);
                            }
                            i4 = i2 + 1;
                        }
                        cn.g3(new vl7(cq7Var2, jv6Var2, (byte) 2));
                        cq7Var2.getMessagesStorage().a.b(new gn7(cq7Var2, arrayList2, updates_channeldifference, (byte) 1));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        cq7Var = cq7Var2;
                    } else {
                        cq7Var = cq7Var2;
                        cq7Var.d4(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    cq7Var.V3(1, j2);
                    qs7 messagesStorage = cq7Var.getMessagesStorage();
                    messagesStorage.a.b(new tq7(messagesStorage, updates_channeldifference.pts, j2, (byte) 5));
                } else {
                    j = 0;
                    if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                        long j7 = -j5;
                        Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num3 == null) {
                            num3 = Integer.valueOf(cq7Var2.getMessagesStorage().U(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num3);
                        }
                        Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(cq7Var2.getMessagesStorage().U(j7, true));
                            concurrentHashMap.put(Long.valueOf(j7), num4);
                        }
                        for (int i5 = 0; i5 < updates_channeldifference.messages.size(); i5++) {
                            TLRPC.Message message3 = updates_channeldifference.messages.get(i5);
                            message3.dialog_id = j7;
                            if (!(message3.action instanceof TLRPC.TL_messageActionChannelCreate) && (chat == null || !chat.left)) {
                                if ((message3.out ? num4 : num3).intValue() < message3.id) {
                                    z4 = true;
                                    message3.unread = z4;
                                }
                            }
                            z4 = false;
                            message3.unread = z4;
                        }
                        qs7 messagesStorage2 = cq7Var2.getMessagesStorage();
                        j2 = j5;
                        messagesStorage2.a.b(new m10((Object) messagesStorage2, j5, this.b, updates_channeldifference, (Object) new xk7(cq7Var2, j5, b2), (byte) 7));
                        cq7Var = cq7Var2;
                        z3 = false;
                        cq7Var.V0.e(j2);
                        cq7Var.U0.put(j2, updates_channeldifference.pts);
                        if ((updates_channeldifference.flags & 2) != 0) {
                            cq7Var.v0.put(j2, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                        }
                        if (!updates_channeldifference.isFinal) {
                            cq7Var.K0(j2);
                        }
                        if (e41.a) {
                            rk4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j2);
                            rk4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                        }
                        if (j4 != j) {
                            cq7Var.getMessagesStorage().u1(j4);
                        }
                        if (!z3) {
                            cn.g3(new xk7(cq7Var, j2, (byte) 4));
                            break;
                        }
                    } else {
                        j2 = j5;
                        cq7Var = cq7Var2;
                        z = true;
                    }
                }
                z3 = z;
                cq7Var.V0.e(j2);
                cq7Var.U0.put(j2, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & 2) != 0) {
                }
                if (!updates_channeldifference.isFinal) {
                }
                if (e41.a) {
                }
                if (j4 != j) {
                }
                if (!z3) {
                }
                break;
            case 1:
                wx1 wx1Var = (wx1) obj3;
                z6c z6cVar = (z6c) obj;
                ((d76) obj4).v();
                SharedPreferences sharedPreferences = cq7.w1(i3).c4;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + t48.p(j3, j4, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + t48.p(j3, j4, false), z7).apply();
                ((d76) obj2).v();
                if (b61.a(wx1Var)) {
                    b61.S(z6 ? 1 : 0, z6cVar, wx1Var).j();
                    break;
                }
                break;
            case 2:
                epa epaVar = (epa) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                qh7 qh7Var2 = (qh7) obj;
                qs7 messagesStorage3 = epaVar.getMessagesStorage();
                int i6 = this.b;
                Integer valueOf = Integer.valueOf(i6);
                int i7 = message4.id;
                int i8 = message4.date;
                long j8 = this.c;
                long j9 = this.d;
                messagesStorage3.f2(j8, j9, valueOf, i7, i8, 0, 0);
                epaVar.getMessagesStorage().n1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                cn.g3(new m10(epaVar, qh7Var2, message4, j9, i6));
                break;
            case 3:
                rqb rqbVar = (rqb) obj4;
                kqb kqbVar = (kqb) obj2;
                by2 by2Var = (by2) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (kqbVar != null) {
                    by2Var.a(kqbVar, false);
                    break;
                } else {
                    kqb kqbVar2 = new kqb();
                    kqbVar2.b = Math.max(0L, j3 - 3500);
                    kqbVar2.c = j4 + 3500;
                    long[] jArr2 = {j3};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        jArr = jArr2;
                        try {
                            kqbVar2.a = rqbVar.d(rqbVar.c, kqbVar2.b, kqbVar2.c, jArr, atomicBoolean);
                        } catch (Throwable th) {
                            th = th;
                            rk4.e("Dictation: captions: can't hear the video", th);
                            kqbVar2.d = jArr[0];
                            StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                            sb2.append(i3);
                            if (atomicBoolean.get()) {
                            }
                            sb2.append(sb);
                            rk4.b(sb2.toString());
                            by2Var.a(kqbVar2, atomicBoolean.get());
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        jArr = jArr2;
                    }
                    kqbVar2.d = jArr[0];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i3);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = kqbVar2.a;
                        sb3.append(fArr != null ? fArr.length / 16 : 0);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    rk4.b(sb22.toString());
                    by2Var.a(kqbVar2, atomicBoolean.get());
                }
            case 4:
                k5 k5Var = (k5) obj4;
                int i9 = WearReplyReceiver.a;
                cq7.w1(k5Var.a).o4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i10 = WearReplyReceiver.a;
                cq7.w1(k5Var2.a).g4((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ hn7(cq7 cq7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, jv6 jv6Var, int i, long j2) {
        this.e = cq7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = jv6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ hn7(epa epaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, qh7 qh7Var) {
        this.e = epaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = qh7Var;
    }

    public /* synthetic */ hn7(rqb rqbVar, kqb kqbVar, by2 by2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = rqbVar;
        this.f = kqbVar;
        this.h = by2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public /* synthetic */ hn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ hn7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
