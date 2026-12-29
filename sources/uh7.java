// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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

    public /* synthetic */ uh7(h16 h16Var, int i, long j, long j2, h16 h16Var2, yv1 yv1Var, ule uleVar) {
        this.e = h16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = h16Var2;
        this.h = yv1Var;
        this.n = uleVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x042a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        mk7 mk7Var;
        boolean z;
        Integer num;
        boolean z2;
        dc7 dc7Var;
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
                mk7 mk7Var2 = (mk7) obj4;
                vkd vkdVar = (vkd) obj2;
                bxb bxbVar = (bxb) obj3;
                sp6 sp6Var = (sp6) obj;
                ConcurrentHashMap concurrentHashMap = mk7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = mk7Var2.U;
                boolean z5 = vkdVar instanceof wkd;
                long j3 = this.c;
                if (z5 || (vkdVar instanceof xkd)) {
                    if (vkdVar.new_messages.isEmpty()) {
                        b = 2;
                    } else {
                        sp6 sp6Var2 = new sp6();
                        zt5.T(vkdVar.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j4 = -j3;
                        Integer num2 = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(mk7Var2.getMessagesStorage().W(j4, false));
                            concurrentHashMap2.put(Long.valueOf(j4), num2);
                        }
                        Integer num3 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num3 == null) {
                            num3 = Integer.valueOf(mk7Var2.getMessagesStorage().W(j4, true));
                            concurrentHashMap.put(Long.valueOf(j4), num3);
                        }
                        int i2 = 0;
                        while (i2 < vkdVar.new_messages.size()) {
                            TLRPC.Message message2 = vkdVar.new_messages.get(i2);
                            if (message2 instanceof TLRPC.TL_messageEmpty) {
                                num = num3;
                            } else {
                                if (bxbVar == null || !bxbVar.left) {
                                    num = num3;
                                    if ((message2.out ? num3 : num2).intValue() < message2.id && !(message2.action instanceof gec)) {
                                        z2 = true;
                                        message2.unread = z2;
                                        boolean contains = mk7Var2.q0.contains(Long.valueOf(j4));
                                        dc7Var = new dc7(mk7Var2.currentAccount, message2, sp6Var, (sp6) null, contains, contains);
                                        message = dc7Var.k;
                                        if ((message.out || message.from_scheduled) && dc7Var.T4()) {
                                            arrayList2.add(dc7Var);
                                        }
                                        arrayList = (ArrayList) sp6Var2.f(j4);
                                        if (arrayList == null) {
                                            arrayList = zt6.s(sp6Var2, j4);
                                        }
                                        arrayList.add(dc7Var);
                                    }
                                } else {
                                    num = num3;
                                }
                                z2 = false;
                                message2.unread = z2;
                                boolean contains2 = mk7Var2.q0.contains(Long.valueOf(j4));
                                dc7Var = new dc7(mk7Var2.currentAccount, message2, sp6Var, (sp6) null, contains2, contains2);
                                message = dc7Var.k;
                                if (message.out) {
                                }
                                arrayList2.add(dc7Var);
                                arrayList = (ArrayList) sp6Var2.f(j4);
                                if (arrayList == null) {
                                }
                                arrayList.add(dc7Var);
                            }
                            i2++;
                            num3 = num;
                        }
                        b = 2;
                        nm.h3(new gg7(mk7Var2, sp6Var2, b));
                        mk7Var2.getMessagesStorage().a.b(new kh7(mk7Var2, arrayList2, vkdVar, (byte) 3));
                    }
                    if (vkdVar.other_updates.isEmpty()) {
                        mk7Var = mk7Var2;
                    } else {
                        mk7Var = mk7Var2;
                        mk7Var.c4(vkdVar.other_updates, vkdVar.users, vkdVar.chats, true, 0);
                    }
                    z = true;
                    mk7Var.U3(1, j3);
                    cn7 messagesStorage = mk7Var.getMessagesStorage();
                    messagesStorage.a.b(new cl7(messagesStorage, vkdVar.pts, j3, (byte) 5));
                } else if (vkdVar instanceof ykd) {
                    long j5 = -j3;
                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(j5));
                    if (num4 == null) {
                        num4 = Integer.valueOf(mk7Var2.getMessagesStorage().W(j5, false));
                        concurrentHashMap2.put(Long.valueOf(j5), num4);
                    }
                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(j5));
                    if (num5 == null) {
                        num5 = Integer.valueOf(mk7Var2.getMessagesStorage().W(j5, true));
                        concurrentHashMap.put(Long.valueOf(j5), num5);
                    }
                    for (int i3 = 0; i3 < vkdVar.messages.size(); i3++) {
                        TLRPC.Message message3 = vkdVar.messages.get(i3);
                        message3.dialog_id = j5;
                        if (!(message3.action instanceof gec) && (bxbVar == null || !bxbVar.left)) {
                            if ((message3.out ? num5 : num4).intValue() < message3.id) {
                                z4 = true;
                                message3.unread = z4;
                            }
                        }
                        z4 = false;
                        message3.unread = z4;
                    }
                    cn7 messagesStorage2 = mk7Var2.getMessagesStorage();
                    messagesStorage2.a.b(new v00((Object) messagesStorage2, j3, this.b, vkdVar, (Object) new ki7(mk7Var2, j3, (byte) 17), (byte) 7));
                    mk7Var = mk7Var2;
                    b = 2;
                    z3 = false;
                    mk7Var.V0.e(j3);
                    mk7Var.U0.put(j3, vkdVar.pts);
                    if ((vkdVar.flags & b) != 0) {
                        mk7Var.v0.put(j3, ((int) (System.currentTimeMillis() / 1000)) + vkdVar.timeout);
                    }
                    if (!vkdVar.isFinal) {
                        mk7Var.K0(j3);
                    }
                    if (z21.a) {
                        ug4.b("received channel difference with pts = " + vkdVar.pts + " channelId = " + j3);
                        ug4.b("new_messages = " + vkdVar.new_messages.size() + " messages = " + vkdVar.messages.size() + " users = " + vkdVar.users.size() + " chats = " + vkdVar.chats.size() + " other updates = " + vkdVar.other_updates.size());
                    }
                    if (j2 != 0) {
                        mk7Var.getMessagesStorage().w1(j2);
                    }
                    if (!z3) {
                        nm.h3(new ki7(mk7Var, j3, (byte) 0));
                        break;
                    }
                } else {
                    z = true;
                    mk7Var = mk7Var2;
                    b = 2;
                }
                z3 = z;
                mk7Var.V0.e(j3);
                mk7Var.U0.put(j3, vkdVar.pts);
                if ((vkdVar.flags & b) != 0) {
                }
                if (!vkdVar.isFinal) {
                }
                if (z21.a) {
                }
                if (j2 != 0) {
                }
                if (!z3) {
                }
                break;
            case 1:
                yv1 yv1Var = (yv1) obj3;
                ule uleVar = (ule) obj;
                ((h16) obj4).v();
                SharedPreferences sharedPreferences = mk7.w1(i).c4;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + dz7.p(j, j2, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + dz7.p(j, j2, false), z7).apply();
                ((h16) obj2).v();
                if (v41.a(yv1Var)) {
                    v41.S(z6 ? 1 : 0, uleVar, yv1Var).j();
                    break;
                }
                break;
            case 2:
                oha ohaVar = (oha) obj4;
                TLRPC.Message message4 = (TLRPC.Message) obj2;
                cn7 messagesStorage3 = ohaVar.getMessagesStorage();
                int i4 = this.b;
                Integer valueOf = Integer.valueOf(i4);
                int i5 = message4.id;
                int i6 = message4.date;
                long j6 = this.c;
                long j7 = this.d;
                messagesStorage3.h2(j6, j7, valueOf, i5, i6, 0, 0);
                ohaVar.getMessagesStorage().p1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                nm.h3(new v00(ohaVar, (dc7) obj, message4, j7, i4));
                break;
            case 3:
                uhb uhbVar = (uhb) obj4;
                mhb mhbVar = (mhb) obj2;
                fv2 fv2Var = (fv2) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (mhbVar != null) {
                    fv2Var.a(mhbVar, false);
                    break;
                } else {
                    mhb mhbVar2 = new mhb();
                    mhbVar2.b = Math.max(0L, j - 3500);
                    mhbVar2.c = j2 + 3500;
                    long[] jArr2 = {j};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        jArr = jArr2;
                        try {
                            mhbVar2.a = uhbVar.e(uhbVar.c, mhbVar2.b, mhbVar2.c, jArr, atomicBoolean);
                        } catch (Throwable th) {
                            th = th;
                            ug4.e("Dictation: captions: can't hear the video", th);
                            mhbVar2.d = jArr[0];
                            StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                            sb2.append(i);
                            if (atomicBoolean.get()) {
                            }
                            sb2.append(sb);
                            ug4.b(sb2.toString());
                            fv2Var.a(mhbVar2, atomicBoolean.get());
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        jArr = jArr2;
                    }
                    mhbVar2.d = jArr[0];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = mhbVar2.a;
                        sb3.append(fArr != null ? fArr.length / 16 : 0);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    ug4.b(sb22.toString());
                    fv2Var.a(mhbVar2, atomicBoolean.get());
                }
            case 4:
                j5 j5Var = (j5) obj4;
                int i7 = WearReplyReceiver.a;
                mk7.w1(j5Var.a).n4((k2d) obj2, true, false);
                WearReplyReceiver.a(j5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                j5 j5Var2 = (j5) obj4;
                int i8 = WearReplyReceiver.a;
                mk7.w1(j5Var2.a).f4((bxb) obj3, true);
                WearReplyReceiver.a(j5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ uh7(mk7 mk7Var, vkd vkdVar, long j, bxb bxbVar, sp6 sp6Var, int i, long j2) {
        this.e = mk7Var;
        this.f = vkdVar;
        this.c = j;
        this.h = bxbVar;
        this.n = sp6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ uh7(oha ohaVar, long j, long j2, int i, TLRPC.Message message, ArrayList arrayList, dc7 dc7Var) {
        this.e = ohaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = message;
        this.h = arrayList;
        this.n = dc7Var;
    }

    public /* synthetic */ uh7(uhb uhbVar, mhb mhbVar, fv2 fv2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = uhbVar;
        this.f = mhbVar;
        this.h = fv2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public /* synthetic */ uh7(WearReplyReceiver wearReplyReceiver, j5 j5Var, bxb bxbVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = j5Var;
        this.h = bxbVar;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ uh7(WearReplyReceiver wearReplyReceiver, j5 j5Var, k2d k2dVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = j5Var;
        this.f = k2dVar;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
