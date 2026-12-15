// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ug7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ug7(s06 s06Var, int i, long j, long j2, s06 s06Var2, gw1 gw1Var, yxb yxbVar) {
        this.e = s06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = s06Var2;
        this.h = gw1Var;
        this.n = yxbVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0440  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        long j2;
        lj7 lj7Var;
        boolean z;
        int i;
        int i2;
        boolean z2;
        ab7 ab7Var;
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
                lj7 lj7Var2 = (lj7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                to6 to6Var = (to6) obj;
                ConcurrentHashMap concurrentHashMap = lj7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = lj7Var2.R;
                boolean z5 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j5 = this.c;
                if (z5 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = 0;
                    j2 = j5;
                    if (!updates_channeldifference.new_messages.isEmpty()) {
                        to6 to6Var2 = new to6();
                        rt5.T(updates_channeldifference.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j6 = -j2;
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j6));
                        if (num == null) {
                            i = 0;
                            num = Integer.valueOf(lj7Var2.getMessagesStorage().U(j6, false));
                            concurrentHashMap2.put(Long.valueOf(j6), num);
                        } else {
                            i = 0;
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j6));
                        if (num2 == null) {
                            num2 = Integer.valueOf(lj7Var2.getMessagesStorage().U(j6, true));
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
                                        boolean contains = lj7Var2.n0.contains(Long.valueOf(j6));
                                        ab7Var = new ab7(lj7Var2.currentAccount, message2, to6Var, (to6) null, contains, contains);
                                        message = ab7Var.k;
                                        if ((message.out || message.from_scheduled) && ab7Var.H4()) {
                                            arrayList2.add(ab7Var);
                                        }
                                        arrayList = (ArrayList) to6Var2.f(j6);
                                        if (arrayList == null) {
                                            arrayList = io4.s(to6Var2, j6);
                                        }
                                        arrayList.add(ab7Var);
                                    }
                                } else {
                                    i2 = i5;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = lj7Var2.n0.contains(Long.valueOf(j6));
                                ab7Var = new ab7(lj7Var2.currentAccount, message2, to6Var, (to6) null, contains2, contains2);
                                message = ab7Var.k;
                                if (message.out) {
                                }
                                arrayList2.add(ab7Var);
                                arrayList = (ArrayList) to6Var2.f(j6);
                                if (arrayList == null) {
                                }
                                arrayList.add(ab7Var);
                            }
                            i5 = i2 + 1;
                        }
                        bm.f3(new rf7(lj7Var2, to6Var2, (byte) 2));
                        lj7Var2.getMessagesStorage().a.b(new tn6(lj7Var2, arrayList2, updates_channeldifference, (byte) 27));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        lj7Var = lj7Var2;
                    } else {
                        lj7Var = lj7Var2;
                        lj7Var.Y3(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    lj7Var.Q3(1, j2);
                    zl7 messagesStorage = lj7Var.getMessagesStorage();
                    messagesStorage.a.b(new ck7(messagesStorage, updates_channeldifference.pts, j2, (byte) 5));
                } else {
                    j = 0;
                    if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                        long j7 = -j5;
                        Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num3 == null) {
                            num3 = Integer.valueOf(lj7Var2.getMessagesStorage().U(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num3);
                        }
                        Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(lj7Var2.getMessagesStorage().U(j7, true));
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
                        zl7 messagesStorage2 = lj7Var2.getMessagesStorage();
                        ie7 ie7Var = new ie7(lj7Var2, j5, (byte) 15);
                        sr3 sr3Var = messagesStorage2.a;
                        g00 g00Var = new g00((Object) messagesStorage2, j5, this.b, updates_channeldifference, (Object) ie7Var, (byte) 7);
                        j2 = j5;
                        sr3Var.b(g00Var);
                        lj7Var = lj7Var2;
                        z3 = false;
                        lj7Var.S0.e(j2);
                        lj7Var.R0.put(j2, updates_channeldifference.pts);
                        if ((updates_channeldifference.flags & 2) != 0) {
                            lj7Var.s0.put(j2, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                        }
                        if (!updates_channeldifference.isFinal) {
                            lj7Var.I0(j2);
                        }
                        if (o21.a) {
                            bg4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j2);
                            bg4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                        }
                        if (j4 != j) {
                            lj7Var.getMessagesStorage().u1(j4);
                        }
                        if (!z3) {
                            bm.f3(new ie7(lj7Var, j2, (byte) 4));
                            break;
                        }
                    } else {
                        j2 = j5;
                        lj7Var = lj7Var2;
                        z = true;
                    }
                }
                z3 = z;
                lj7Var.S0.e(j2);
                lj7Var.R0.put(j2, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & 2) != 0) {
                }
                if (!updates_channeldifference.isFinal) {
                }
                if (o21.a) {
                }
                if (j4 != j) {
                }
                if (!z3) {
                }
                break;
            case 1:
                gw1 gw1Var = (gw1) obj3;
                yxb yxbVar = (yxb) obj;
                ((s06) obj4).v();
                SharedPreferences sharedPreferences = lj7.s1(i4).Z3;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + px7.p(j3, j4, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + px7.p(j3, j4, false), z7).apply();
                ((s06) obj2).v();
                if (m41.a(gw1Var)) {
                    m41.S(z6 ? 1 : 0, yxbVar, gw1Var).j();
                    break;
                }
                break;
            case 2:
                qga qgaVar = (qga) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                zl7 messagesStorage3 = qgaVar.getMessagesStorage();
                int i7 = this.b;
                Integer valueOf = Integer.valueOf(i7);
                int i8 = message4.id;
                int i9 = message4.date;
                long j8 = this.c;
                long j9 = this.d;
                messagesStorage3.f2(j8, j9, valueOf, i8, i9, 0, 0);
                qgaVar.getMessagesStorage().n1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                bm.f3(new g00(qgaVar, (ab7) obj, message4, j9, i7));
                break;
            case 3:
                shb shbVar = (shb) obj4;
                khb khbVar = (khb) obj2;
                lhb lhbVar = (lhb) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (khbVar != null) {
                    lhbVar.a(khbVar, false);
                    break;
                } else {
                    khb khbVar2 = new khb();
                    khbVar2.b = Math.max(0L, j3 - 3500);
                    khbVar2.c = j4 + 3500;
                    long[] jArr2 = {j3};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        i3 = 0;
                        try {
                            jArr = jArr2;
                            try {
                                khbVar2.a = shbVar.e(shbVar.c, khbVar2.b, khbVar2.c, jArr, atomicBoolean);
                            } catch (Throwable th) {
                                th = th;
                                bg4.e("Dictation: captions: can't hear the video", th);
                                khbVar2.d = jArr[i3];
                                StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                                sb2.append(i4);
                                if (atomicBoolean.get()) {
                                }
                                sb2.append(sb);
                                bg4.b(sb2.toString());
                                lhbVar.a(khbVar2, atomicBoolean.get());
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
                    khbVar2.d = jArr[i3];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i4);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = khbVar2.a;
                        sb3.append(fArr == null ? i3 : fArr.length / 16);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    bg4.b(sb22.toString());
                    lhbVar.a(khbVar2, atomicBoolean.get());
                }
            case 4:
                k5 k5Var = (k5) obj4;
                int i10 = WearReplyReceiver.a;
                lj7.s1(k5Var.a).j4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i11 = WearReplyReceiver.a;
                lj7.s1(k5Var2.a).b4((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ ug7(lj7 lj7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, to6 to6Var, int i, long j2) {
        this.e = lj7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = to6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ ug7(qga qgaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, ab7 ab7Var) {
        this.e = qgaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = ab7Var;
    }

    public /* synthetic */ ug7(shb shbVar, khb khbVar, lhb lhbVar, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = shbVar;
        this.f = khbVar;
        this.h = lhbVar;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public /* synthetic */ ug7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ ug7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
