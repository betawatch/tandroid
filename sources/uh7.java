// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class uh7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ uh7(g16 g16Var, int i, long j, long j2, g16 g16Var2, zv1 zv1Var, k0c k0cVar) {
        this.e = g16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = g16Var2;
        this.h = zv1Var;
        this.n = k0cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x042f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        long j2;
        pk7 pk7Var;
        boolean z;
        Integer num;
        boolean z2;
        fc7 fc7Var;
        TLRPC.Message message;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        long[] jArr;
        String sb;
        byte b = this.a;
        int i = this.b;
        long j3 = this.c;
        long j4 = this.d;
        Object obj = this.n;
        Object obj2 = this.f;
        Object obj3 = this.h;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                byte b2 = 16;
                pk7 pk7Var2 = (pk7) obj4;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) obj2;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                kp6 kp6Var = (kp6) obj;
                ConcurrentHashMap concurrentHashMap = pk7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = pk7Var2.R;
                boolean z5 = updates_channeldifference instanceof TLRPC.TL_updates_channelDifference;
                long j5 = this.c;
                if (z5 || (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceEmpty)) {
                    j = 0;
                    j2 = j5;
                    if (!updates_channeldifference.new_messages.isEmpty()) {
                        kp6 kp6Var2 = new kp6();
                        fu5.T(updates_channeldifference.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j6 = -j2;
                        Integer num2 = (Integer) concurrentHashMap2.get(Long.valueOf(j6));
                        if (num2 == null) {
                            num2 = Integer.valueOf(pk7Var2.getMessagesStorage().U(j6, false));
                            concurrentHashMap2.put(Long.valueOf(j6), num2);
                        }
                        Integer num3 = (Integer) concurrentHashMap.get(Long.valueOf(j6));
                        if (num3 == null) {
                            num3 = Integer.valueOf(pk7Var2.getMessagesStorage().U(j6, true));
                            concurrentHashMap.put(Long.valueOf(j6), num3);
                        }
                        int i2 = 0;
                        while (i2 < updates_channeldifference.new_messages.size()) {
                            TLRPC.Message message2 = updates_channeldifference.new_messages.get(i2);
                            if (message2 instanceof TLRPC.TL_messageEmpty) {
                                num = num2;
                            } else {
                                if (chat == null || !chat.left) {
                                    num = num2;
                                    if ((message2.out ? num3 : num2).intValue() < message2.id && !(message2.action instanceof TLRPC.TL_messageActionChannelCreate)) {
                                        z2 = true;
                                        message2.unread = z2;
                                        boolean contains = pk7Var2.n0.contains(Long.valueOf(j6));
                                        fc7Var = new fc7(pk7Var2.currentAccount, message2, kp6Var, (kp6) null, contains, contains);
                                        message = fc7Var.k;
                                        if ((message.out || message.from_scheduled) && fc7Var.P4()) {
                                            arrayList2.add(fc7Var);
                                        }
                                        arrayList = (ArrayList) kp6Var2.f(j6);
                                        if (arrayList == null) {
                                            arrayList = ho4.s(kp6Var2, j6);
                                        }
                                        arrayList.add(fc7Var);
                                    }
                                } else {
                                    num = num2;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = pk7Var2.n0.contains(Long.valueOf(j6));
                                fc7Var = new fc7(pk7Var2.currentAccount, message2, kp6Var, (kp6) null, contains2, contains2);
                                message = fc7Var.k;
                                if (message.out) {
                                }
                                arrayList2.add(fc7Var);
                                arrayList = (ArrayList) kp6Var2.f(j6);
                                if (arrayList == null) {
                                }
                                arrayList.add(fc7Var);
                            }
                            i2++;
                            num2 = num;
                        }
                        bm.g3(new mg7(pk7Var2, kp6Var2, (byte) 2));
                        pk7Var2.getMessagesStorage().a.b(new ki7((Object) pk7Var2, (Object) arrayList2, (Object) updates_channeldifference, (byte) 0));
                    }
                    if (updates_channeldifference.other_updates.isEmpty()) {
                        pk7Var = pk7Var2;
                    } else {
                        pk7Var = pk7Var2;
                        pk7Var.a4(updates_channeldifference.other_updates, updates_channeldifference.users, updates_channeldifference.chats, true, 0);
                    }
                    z = true;
                    pk7Var.S3(1, j2);
                    en7 messagesStorage = pk7Var.getMessagesStorage();
                    messagesStorage.a.b(new gl7(messagesStorage, updates_channeldifference.pts, j2, (byte) 5));
                } else {
                    j = 0;
                    if (updates_channeldifference instanceof TLRPC.TL_updates_channelDifferenceTooLong) {
                        long j7 = -j5;
                        Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(j7));
                        if (num4 == null) {
                            num4 = Integer.valueOf(pk7Var2.getMessagesStorage().U(j7, false));
                            concurrentHashMap2.put(Long.valueOf(j7), num4);
                        }
                        Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(j7));
                        if (num5 == null) {
                            num5 = Integer.valueOf(pk7Var2.getMessagesStorage().U(j7, true));
                            concurrentHashMap.put(Long.valueOf(j7), num5);
                        }
                        for (int i3 = 0; i3 < updates_channeldifference.messages.size(); i3++) {
                            TLRPC.Message message3 = updates_channeldifference.messages.get(i3);
                            message3.dialog_id = j7;
                            if (!(message3.action instanceof TLRPC.TL_messageActionChannelCreate) && (chat == null || !chat.left)) {
                                if ((message3.out ? num5 : num4).intValue() < message3.id) {
                                    z4 = true;
                                    message3.unread = z4;
                                }
                            }
                            z4 = false;
                            message3.unread = z4;
                        }
                        en7 messagesStorage2 = pk7Var2.getMessagesStorage();
                        j2 = j5;
                        messagesStorage2.a.b(new h00((Object) messagesStorage2, j5, this.b, updates_channeldifference, (Object) new mf7(pk7Var2, j5, b2), (byte) 7));
                        pk7Var = pk7Var2;
                        z3 = false;
                        pk7Var.S0.e(j2);
                        pk7Var.R0.put(j2, updates_channeldifference.pts);
                        if ((updates_channeldifference.flags & 2) != 0) {
                            pk7Var.s0.put(j2, ((int) (System.currentTimeMillis() / 1000)) + updates_channeldifference.timeout);
                        }
                        if (!updates_channeldifference.isFinal) {
                            pk7Var.I0(j2);
                        }
                        if (l21.a) {
                            zf4.b("received channel difference with pts = " + updates_channeldifference.pts + " channelId = " + j2);
                            zf4.b("new_messages = " + updates_channeldifference.new_messages.size() + " messages = " + updates_channeldifference.messages.size() + " users = " + updates_channeldifference.users.size() + " chats = " + updates_channeldifference.chats.size() + " other updates = " + updates_channeldifference.other_updates.size());
                        }
                        if (j4 != j) {
                            pk7Var.getMessagesStorage().u1(j4);
                        }
                        if (!z3) {
                            bm.g3(new mf7(pk7Var, j2, (byte) 4));
                            break;
                        }
                    } else {
                        j2 = j5;
                        pk7Var = pk7Var2;
                        z = true;
                    }
                }
                z3 = z;
                pk7Var.S0.e(j2);
                pk7Var.R0.put(j2, updates_channeldifference.pts);
                if ((updates_channeldifference.flags & 2) != 0) {
                }
                if (!updates_channeldifference.isFinal) {
                }
                if (l21.a) {
                }
                if (j4 != j) {
                }
                if (!z3) {
                }
                break;
            case 1:
                zv1 zv1Var = (zv1) obj3;
                k0c k0cVar = (k0c) obj;
                ((g16) obj4).v();
                SharedPreferences sharedPreferences = pk7.u1(i).Z3;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + vy7.p(j3, j4, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + vy7.p(j3, j4, false), z7).apply();
                ((g16) obj2).v();
                if (j41.a(zv1Var)) {
                    j41.S(z6 ? 1 : 0, k0cVar, zv1Var).j();
                    break;
                }
                break;
            case 2:
                pia piaVar = (pia) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                fc7 fc7Var2 = (fc7) obj;
                en7 messagesStorage3 = piaVar.getMessagesStorage();
                int i4 = this.b;
                Integer valueOf = Integer.valueOf(i4);
                int i5 = message4.id;
                int i6 = message4.date;
                long j8 = this.c;
                long j9 = this.d;
                messagesStorage3.f2(j8, j9, valueOf, i5, i6, 0, 0);
                piaVar.getMessagesStorage().n1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                bm.g3(new h00(piaVar, fc7Var2, message4, j9, i4));
                break;
            case 3:
                wjb wjbVar = (wjb) obj4;
                pjb pjbVar = (pjb) obj2;
                sv2 sv2Var = (sv2) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (pjbVar != null) {
                    sv2Var.a(pjbVar, false);
                    break;
                } else {
                    pjb pjbVar2 = new pjb();
                    pjbVar2.b = Math.max(0L, j3 - 3500);
                    pjbVar2.c = j4 + 3500;
                    long[] jArr2 = {j3};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        jArr = jArr2;
                        try {
                            pjbVar2.a = wjbVar.d(wjbVar.c, pjbVar2.b, pjbVar2.c, jArr, atomicBoolean);
                        } catch (Throwable th) {
                            th = th;
                            zf4.e("Dictation: captions: can't hear the video", th);
                            pjbVar2.d = jArr[0];
                            StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                            sb2.append(i);
                            if (atomicBoolean.get()) {
                            }
                            sb2.append(sb);
                            zf4.b(sb2.toString());
                            sv2Var.a(pjbVar2, atomicBoolean.get());
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        jArr = jArr2;
                    }
                    pjbVar2.d = jArr[0];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = pjbVar2.a;
                        sb3.append(fArr != null ? fArr.length / 16 : 0);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    zf4.b(sb22.toString());
                    sv2Var.a(pjbVar2, atomicBoolean.get());
                }
            case 4:
                k5 k5Var = (k5) obj4;
                int i7 = WearReplyReceiver.a;
                pk7.u1(k5Var.a).l4((TLRPC.User) obj2, true, false);
                WearReplyReceiver.a(k5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                k5 k5Var2 = (k5) obj4;
                int i8 = WearReplyReceiver.a;
                pk7.u1(k5Var2.a).d4((TLRPC.Chat) obj3, true);
                WearReplyReceiver.a(k5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ uh7(pk7 pk7Var, TLRPC.updates_ChannelDifference updates_channeldifference, long j, TLRPC.Chat chat, kp6 kp6Var, int i, long j2) {
        this.e = pk7Var;
        this.f = updates_channeldifference;
        this.c = j;
        this.h = chat;
        this.n = kp6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ uh7(pia piaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, fc7 fc7Var) {
        this.e = piaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = fc7Var;
    }

    public /* synthetic */ uh7(wjb wjbVar, pjb pjbVar, sv2 sv2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = wjbVar;
        this.f = pjbVar;
        this.h = sv2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public /* synthetic */ uh7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.Chat chat, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.h = chat;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ uh7(WearReplyReceiver wearReplyReceiver, k5 k5Var, TLRPC.User user, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = k5Var;
        this.f = user;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
