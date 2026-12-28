// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class og7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ og7(g16 g16Var, int i, long j, long j2, g16 g16Var2, yv1 yv1Var, wie wieVar) {
        this.e = g16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = g16Var2;
        this.h = yv1Var;
        this.n = wieVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0429  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        gj7 gj7Var;
        boolean z;
        Integer num;
        boolean z2;
        xa7 xa7Var;
        TLRPC.Message message;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        long[] jArr;
        String sb;
        byte b2 = this.a;
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        Object obj = this.n;
        Object obj2 = this.f;
        Object obj3 = this.h;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                gj7 gj7Var2 = (gj7) obj4;
                bid bidVar = (bid) obj2;
                tub tubVar = (tub) obj3;
                xo6 xo6Var = (xo6) obj;
                ConcurrentHashMap concurrentHashMap = gj7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = gj7Var2.U;
                boolean z5 = bidVar instanceof cid;
                long j3 = this.c;
                if (z5 || (bidVar instanceof did)) {
                    if (bidVar.new_messages.isEmpty()) {
                        b = 2;
                    } else {
                        xo6 xo6Var2 = new xo6();
                        xt5.T(bidVar.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j4 = -j3;
                        Integer num2 = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(gj7Var2.getMessagesStorage().V(j4, false));
                            concurrentHashMap2.put(Long.valueOf(j4), num2);
                        }
                        Integer num3 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num3 == null) {
                            num3 = Integer.valueOf(gj7Var2.getMessagesStorage().V(j4, true));
                            concurrentHashMap.put(Long.valueOf(j4), num3);
                        }
                        int i2 = 0;
                        while (i2 < bidVar.new_messages.size()) {
                            TLRPC.Message message2 = bidVar.new_messages.get(i2);
                            if (message2 instanceof TLRPC.TL_messageEmpty) {
                                num = num3;
                            } else {
                                if (tubVar == null || !tubVar.left) {
                                    num = num3;
                                    if ((message2.out ? num3 : num2).intValue() < message2.id && !(message2.action instanceof obc)) {
                                        z2 = true;
                                        message2.unread = z2;
                                        boolean contains = gj7Var2.q0.contains(Long.valueOf(j4));
                                        xa7Var = new xa7(gj7Var2.currentAccount, message2, xo6Var, (xo6) null, contains, contains);
                                        message = xa7Var.k;
                                        if ((message.out || message.from_scheduled) && xa7Var.S4()) {
                                            arrayList2.add(xa7Var);
                                        }
                                        arrayList = (ArrayList) xo6Var2.f(j4);
                                        if (arrayList == null) {
                                            arrayList = ss6.s(xo6Var2, j4);
                                        }
                                        arrayList.add(xa7Var);
                                    }
                                } else {
                                    num = num3;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = gj7Var2.q0.contains(Long.valueOf(j4));
                                xa7Var = new xa7(gj7Var2.currentAccount, message2, xo6Var, (xo6) null, contains2, contains2);
                                message = xa7Var.k;
                                if (message.out) {
                                }
                                arrayList2.add(xa7Var);
                                arrayList = (ArrayList) xo6Var2.f(j4);
                                if (arrayList == null) {
                                }
                                arrayList.add(xa7Var);
                            }
                            i2++;
                            num3 = num;
                        }
                        b = 2;
                        nm.h3(new ze7(gj7Var2, xo6Var2, b));
                        gj7Var2.getMessagesStorage().a.b(new jg7(gj7Var2, arrayList2, bidVar, b));
                    }
                    if (bidVar.other_updates.isEmpty()) {
                        gj7Var = gj7Var2;
                    } else {
                        gj7Var = gj7Var2;
                        gj7Var.e4(bidVar.other_updates, bidVar.users, bidVar.chats, true, 0);
                    }
                    z = true;
                    gj7Var.W3(1, j3);
                    xl7 messagesStorage = gj7Var.getMessagesStorage();
                    messagesStorage.a.b(new wj7(messagesStorage, bidVar.pts, j3, (byte) 5));
                } else if (bidVar instanceof eid) {
                    long j5 = -j3;
                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(j5));
                    if (num4 == null) {
                        num4 = Integer.valueOf(gj7Var2.getMessagesStorage().V(j5, false));
                        concurrentHashMap2.put(Long.valueOf(j5), num4);
                    }
                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(j5));
                    if (num5 == null) {
                        num5 = Integer.valueOf(gj7Var2.getMessagesStorage().V(j5, true));
                        concurrentHashMap.put(Long.valueOf(j5), num5);
                    }
                    for (int i3 = 0; i3 < bidVar.messages.size(); i3++) {
                        TLRPC.Message message3 = bidVar.messages.get(i3);
                        message3.dialog_id = j5;
                        if (!(message3.action instanceof obc) && (tubVar == null || !tubVar.left)) {
                            if ((message3.out ? num5 : num4).intValue() < message3.id) {
                                z4 = true;
                                message3.unread = z4;
                            }
                        }
                        z4 = false;
                        message3.unread = z4;
                    }
                    xl7 messagesStorage2 = gj7Var2.getMessagesStorage();
                    messagesStorage2.a.b(new v00((Object) messagesStorage2, j3, this.b, bidVar, (Object) new fh7(gj7Var2, j3, (byte) 17), (byte) 7));
                    gj7Var = gj7Var2;
                    b = 2;
                    z3 = false;
                    gj7Var.V0.e(j3);
                    gj7Var.U0.put(j3, bidVar.pts);
                    if ((bidVar.flags & b) != 0) {
                        gj7Var.v0.put(j3, ((int) (System.currentTimeMillis() / 1000)) + bidVar.timeout);
                    }
                    if (!bidVar.isFinal) {
                        gj7Var.K0(j3);
                    }
                    if (y21.a) {
                        tg4.b("received channel difference with pts = " + bidVar.pts + " channelId = " + j3);
                        tg4.b("new_messages = " + bidVar.new_messages.size() + " messages = " + bidVar.messages.size() + " users = " + bidVar.users.size() + " chats = " + bidVar.chats.size() + " other updates = " + bidVar.other_updates.size());
                    }
                    if (j2 != 0) {
                        gj7Var.getMessagesStorage().v1(j2);
                    }
                    if (!z3) {
                        nm.h3(new fh7(gj7Var, j3, (byte) 0));
                        break;
                    }
                } else {
                    z = true;
                    gj7Var = gj7Var2;
                    b = 2;
                }
                z3 = z;
                gj7Var.V0.e(j3);
                gj7Var.U0.put(j3, bidVar.pts);
                if ((bidVar.flags & b) != 0) {
                }
                if (!bidVar.isFinal) {
                }
                if (y21.a) {
                }
                if (j2 != 0) {
                }
                if (!z3) {
                }
                break;
            case 1:
                yv1 yv1Var = (yv1) obj3;
                wie wieVar = (wie) obj;
                ((g16) obj4).v();
                SharedPreferences sharedPreferences = gj7.w1(i).c4;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + xx7.p(j, j2, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + xx7.p(j, j2, false), z7).apply();
                ((g16) obj2).v();
                if (u41.a(yv1Var)) {
                    u41.S(z6 ? 1 : 0, wieVar, yv1Var).j();
                    break;
                }
                break;
            case 2:
                vfa vfaVar = (vfa) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                xl7 messagesStorage3 = vfaVar.getMessagesStorage();
                int i4 = this.b;
                Integer valueOf = Integer.valueOf(i4);
                int i5 = message4.id;
                int i6 = message4.date;
                long j6 = this.c;
                long j7 = this.d;
                messagesStorage3.g2(j6, j7, valueOf, i5, i6, 0, 0);
                vfaVar.getMessagesStorage().o1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                nm.h3(new v00(vfaVar, (xa7) obj, message4, j7, i4));
                break;
            case 3:
                zfb zfbVar = (zfb) obj4;
                sfb sfbVar = (sfb) obj2;
                ev2 ev2Var = (ev2) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (sfbVar != null) {
                    ev2Var.a(sfbVar, false);
                    break;
                } else {
                    sfb sfbVar2 = new sfb();
                    sfbVar2.b = Math.max(0L, j - 3500);
                    sfbVar2.c = j2 + 3500;
                    long[] jArr2 = {j};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        jArr = jArr2;
                        try {
                            sfbVar2.a = zfbVar.d(zfbVar.c, sfbVar2.b, sfbVar2.c, jArr, atomicBoolean);
                        } catch (Throwable th) {
                            th = th;
                            tg4.e("Dictation: captions: can't hear the video", th);
                            sfbVar2.d = jArr[0];
                            StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                            sb2.append(i);
                            if (atomicBoolean.get()) {
                            }
                            sb2.append(sb);
                            tg4.b(sb2.toString());
                            ev2Var.a(sfbVar2, atomicBoolean.get());
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        jArr = jArr2;
                    }
                    sfbVar2.d = jArr[0];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = sfbVar2.a;
                        sb3.append(fArr != null ? fArr.length / 16 : 0);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    tg4.b(sb22.toString());
                    ev2Var.a(sfbVar2, atomicBoolean.get());
                }
            case 4:
                j5 j5Var = (j5) obj4;
                int i7 = WearReplyReceiver.a;
                gj7.w1(j5Var.a).p4((qzc) obj2, true, false);
                WearReplyReceiver.a(j5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                j5 j5Var2 = (j5) obj4;
                int i8 = WearReplyReceiver.a;
                gj7.w1(j5Var2.a).h4((tub) obj3, true);
                WearReplyReceiver.a(j5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ og7(gj7 gj7Var, bid bidVar, long j, tub tubVar, xo6 xo6Var, int i, long j2) {
        this.e = gj7Var;
        this.f = bidVar;
        this.c = j;
        this.h = tubVar;
        this.n = xo6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ og7(vfa vfaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, xa7 xa7Var) {
        this.e = vfaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = xa7Var;
    }

    public /* synthetic */ og7(zfb zfbVar, sfb sfbVar, ev2 ev2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = zfbVar;
        this.f = sfbVar;
        this.h = ev2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public /* synthetic */ og7(WearReplyReceiver wearReplyReceiver, j5 j5Var, tub tubVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = j5Var;
        this.h = tubVar;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ og7(WearReplyReceiver wearReplyReceiver, j5 j5Var, qzc qzcVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = j5Var;
        this.f = qzcVar;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
