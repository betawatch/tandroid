// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class hn7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ hn7(y66 y66Var, int i, long j, long j2, y66 y66Var2, rx1 rx1Var, krd krdVar) {
        this.e = y66Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = y66Var2;
        this.h = rx1Var;
        this.n = krdVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        long j2;
        kq7 kq7Var;
        boolean z;
        int i;
        int i2;
        boolean z2;
        vh7 vh7Var;
        TLRPC.Message message;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        long[] jArr;
        int i3;
        String sb;
        byte b = this.a;
        int i4 = this.b;
        long j3 = this.c;
        long j4 = this.d;
        Object obj = this.n;
        Object obj2 = this.f;
        Object obj3 = this.h;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                kq7 kq7Var2 = (kq7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                fv6 fv6Var = (fv6) obj;
                ConcurrentHashMap concurrentHashMap = kq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = kq7Var2.U;
                boolean z5 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j5 = this.c;
                if (z5 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = 0;
                    j2 = j5;
                    if (!updates_channeldifference.new_messages.isEmpty()) {
                        fv6 fv6Var2 = new fv6();
                        nz5.T(updates_channeldifference.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j6 = -j2;
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j6));
                        if (num == null) {
                            i = 0;
                            num = Integer.valueOf(kq7Var2.getMessagesStorage().V(j6, false));
                            concurrentHashMap2.put(Long.valueOf(j6), num);
                        } else {
                            i = 0;
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j6));
                        if (num2 == null) {
                            num2 = Integer.valueOf(kq7Var2.getMessagesStorage().V(j6, true));
                            concurrentHashMap.put(Long.valueOf(j6), num2);
                        }
                        int i5 = i;
                        while (i5 < updates_channeldifference.new_messages.size()) {
                            TLRPC.Message message2 = updates_channeldifference.new_messages.get(i5);
                            if (message2 instanceof TLRPC.TL_messageEmpty) {
                                i2 = i5;
                            } else {
                                if (chat == null || !chat.left) {
                                    i2 = i5;
                                    if ((message2.out ? num2 : num).intValue() < message2.id && !(message2.action instanceof TLRPC.TL_messageActionChannelCreate)) {
                                        z2 = true;
                                        message2.unread = z2;
                                        boolean contains = kq7Var2.q0.contains(Long.valueOf(j6));
                                        vh7Var = new vh7(kq7Var2.currentAccount, message2, fv6Var, (fv6) null, contains, contains);
                                        message = vh7Var.k;
                                        if ((message.out || message.from_scheduled) && vh7Var.R4()) {
                                            arrayList2.add(vh7Var);
                                        }
                                        arrayList = (ArrayList) fv6Var2.f(j6);
                                        if (arrayList == null) {
                                            arrayList = qz6.r(fv6Var2, j6);
                                        }
                                        arrayList.add(vh7Var);
                                    }
                                } else {
                                    i2 = i5;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = kq7Var2.q0.contains(Long.valueOf(j6));
                                vh7Var = new vh7(kq7Var2.currentAccount, message2, fv6Var, (fv6) null, contains2, contains2);
                                message = vh7Var.k;
                                if (message.out) {
                                }
                                arrayList2.add(vh7Var);
                                arrayList = (ArrayList) fv6Var2.f(j6);
                                if (arrayList == null) {
                                }
                                arrayList.add(vh7Var);
                            }
                            i5 = i2 + 1;
                        }
                        byte b2 = 2;
                        an.h3(new am7(kq7Var2, fv6Var2, b2));
                        kq7Var2.getMessagesStorage().a.b(new rn7(kq7Var2, arrayList2, updates_channeldifference, b2));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        kq7Var = kq7Var2;
                    } else {
                        kq7Var = kq7Var2;
                        kq7Var.e4(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    kq7Var.W3(1, j2);
                    at7 messagesStorage = kq7Var.getMessagesStorage();
                    messagesStorage.a.b(new cr7(messagesStorage, updates_channeldifference.pts, j2, (byte) 5));
                } else {
                    j = 0;
                    if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                        long j7 = -j5;
                        Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num3 == null) {
                            num3 = Integer.valueOf(kq7Var2.getMessagesStorage().V(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num3);
                        }
                        Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(kq7Var2.getMessagesStorage().V(j7, true));
                            concurrentHashMap.put(Long.valueOf(j7), num4);
                        }
                        for (int i6 = 0; i6 < updates_channeldifference.messages.size(); i6++) {
                            TLRPC.Message message3 = updates_channeldifference.messages.get(i6);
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
                        at7 messagesStorage2 = kq7Var2.getMessagesStorage();
                        bl7 bl7Var = new bl7(kq7Var2, j5, (byte) 15);
                        jv3 jv3Var = messagesStorage2.a;
                        k10 k10Var = new k10((Object) messagesStorage2, j5, this.b, updates_channeldifference, (Object) bl7Var, (byte) 7);
                        j2 = j5;
                        jv3Var.b(k10Var);
                        kq7Var = kq7Var2;
                        z3 = false;
                        kq7Var.V0.e(j2);
                        kq7Var.U0.put(j2, updates_channeldifference.pts);
                        if ((updates_channeldifference.flags & 2) != 0) {
                            kq7Var.v0.put(j2, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                        }
                        if (!updates_channeldifference.isFinal) {
                            kq7Var.K0(j2);
                        }
                        if (a41.a) {
                            mk4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j2);
                            mk4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                        }
                        if (j4 != j) {
                            kq7Var.getMessagesStorage().v1(j4);
                        }
                        if (!z3) {
                            an.h3(new bl7(kq7Var, j2, (byte) 4));
                            break;
                        }
                    } else {
                        j2 = j5;
                        kq7Var = kq7Var2;
                        z = true;
                    }
                }
                z3 = z;
                kq7Var.V0.e(j2);
                kq7Var.U0.put(j2, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & 2) != 0) {
                }
                if (!updates_channeldifference.isFinal) {
                }
                if (a41.a) {
                }
                if (j4 != j) {
                }
                if (!z3) {
                }
                break;
            case 1:
                rx1 rx1Var = (rx1) obj3;
                krd krdVar = (krd) obj;
                ((y66) obj4).v();
                SharedPreferences sharedPreferences = kq7.w1(i4).c4;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + c58.p(j3, j4, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + c58.p(j3, j4, false), z7).apply();
                ((y66) obj2).v();
                if (x51.a(rx1Var)) {
                    x51.S(z6 ? 1 : 0, krdVar, rx1Var).j();
                    break;
                }
                break;
            case 2:
                wpa wpaVar = (wpa) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                at7 messagesStorage3 = wpaVar.getMessagesStorage();
                int i7 = this.b;
                Integer valueOf = Integer.valueOf(i7);
                int i8 = message4.id;
                int i9 = message4.date;
                long j8 = this.c;
                long j9 = this.d;
                messagesStorage3.g2(j8, j9, valueOf, i8, i9, 0, 0);
                wpaVar.getMessagesStorage().o1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                an.h3(new k10(wpaVar, (vh7) obj, message4, j9, i7));
                break;
            case 3:
                jrb jrbVar = (jrb) obj4;
                crb crbVar = (crb) obj2;
                wx2 wx2Var = (wx2) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (crbVar != null) {
                    wx2Var.a(crbVar, false);
                    break;
                } else {
                    crb crbVar2 = new crb();
                    crbVar2.b = Math.max(0L, j3 - 3500);
                    crbVar2.c = j4 + 3500;
                    long[] jArr2 = {j3};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        i3 = 0;
                        try {
                            jArr = jArr2;
                            try {
                                crbVar2.a = jrbVar.d(jrbVar.c, crbVar2.b, crbVar2.c, jArr, atomicBoolean);
                            } catch (Throwable th) {
                                th = th;
                                mk4.e("Dictation: captions: can't hear the video", th);
                                crbVar2.d = jArr[i3];
                                StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                                sb2.append(i4);
                                if (atomicBoolean.get()) {
                                }
                                sb2.append(sb);
                                mk4.b(sb2.toString());
                                wx2Var.a(crbVar2, atomicBoolean.get());
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            jArr = jArr2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        jArr = jArr2;
                        i3 = 0;
                    }
                    crbVar2.d = jArr[i3];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i4);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = crbVar2.a;
                        sb3.append(fArr == null ? i3 : fArr.length / 16);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    mk4.b(sb22.toString());
                    wx2Var.a(crbVar2, atomicBoolean.get());
                }
            case 4:
                k5 k5Var = (k5) obj4;
                int i10 = WearReplyReceiver.a;
                kq7.w1(k5Var.a).p4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i11 = WearReplyReceiver.a;
                kq7.w1(k5Var2.a).h4((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ hn7(kq7 kq7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, fv6 fv6Var, int i, long j2) {
        this.e = kq7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = fv6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ hn7(wpa wpaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, vh7 vh7Var) {
        this.e = wpaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = vh7Var;
    }

    public /* synthetic */ hn7(jrb jrbVar, crb crbVar, wx2 wx2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = jrbVar;
        this.f = crbVar;
        this.h = wx2Var;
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
