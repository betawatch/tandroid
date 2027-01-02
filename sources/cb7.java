// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cb7 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ cb7(uv5 uv5Var, int i, long j, long j2, uv5 uv5Var2, ku1 ku1Var, ave aveVar) {
        this.e = uv5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = uv5Var2;
        this.h = ku1Var;
        this.n = aveVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x043a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        rd7 rd7Var;
        boolean z;
        int i;
        int i2;
        boolean z2;
        n57 n57Var;
        a9c a9cVar;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        long[] jArr;
        int i3;
        String sb;
        byte b2 = this.a;
        int i4 = this.b;
        long j = this.c;
        long j2 = this.d;
        Object obj = this.n;
        Object obj2 = this.f;
        Object obj3 = this.h;
        Object obj4 = this.e;
        switch (b2) {
            case 0:
                rd7 rd7Var2 = (rd7) obj4;
                vtd vtdVar = (vtd) obj2;
                jlb jlbVar = (jlb) obj3;
                xj6 xj6Var = (xj6) obj;
                ConcurrentHashMap concurrentHashMap = rd7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = rd7Var2.U;
                boolean z5 = vtdVar instanceof wtd;
                long j3 = this.c;
                if (z5 || (vtdVar instanceof xtd)) {
                    if (vtdVar.new_messages.isEmpty()) {
                        b = 2;
                    } else {
                        xj6 xj6Var2 = new xj6();
                        uo5.T(vtdVar.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j4 = -j3;
                        Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num == null) {
                            i = 0;
                            num = Integer.valueOf(rd7Var2.getMessagesStorage().W(j4, false));
                            concurrentHashMap2.put(Long.valueOf(j4), num);
                        } else {
                            i = 0;
                        }
                        Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(rd7Var2.getMessagesStorage().W(j4, true));
                            concurrentHashMap.put(Long.valueOf(j4), num2);
                        }
                        int i5 = i;
                        while (i5 < vtdVar.new_messages.size()) {
                            a9c a9cVar2 = vtdVar.new_messages.get(i5);
                            if (a9cVar2 instanceof mgc) {
                                i2 = i5;
                            } else {
                                if (jlbVar == null || !jlbVar.left) {
                                    i2 = i5;
                                    if ((a9cVar2.out ? num2 : num).intValue() < a9cVar2.id && !(a9cVar2.action instanceof j9c)) {
                                        z2 = true;
                                        a9cVar2.unread = z2;
                                        boolean contains = rd7Var2.q0.contains(Long.valueOf(j4));
                                        n57Var = new n57(rd7Var2.currentAccount, a9cVar2, xj6Var, (xj6) null, contains, contains);
                                        a9cVar = n57Var.k;
                                        if ((a9cVar.out || a9cVar.from_scheduled) && n57Var.T4()) {
                                            arrayList2.add(n57Var);
                                        }
                                        arrayList = (ArrayList) xj6Var2.f(j4);
                                        if (arrayList == null) {
                                            arrayList = tm6.t(xj6Var2, j4);
                                        }
                                        arrayList.add(n57Var);
                                    }
                                } else {
                                    i2 = i5;
                                }
                                z2 = false;
                                a9cVar2.unread = z2;
                                boolean contains2 = rd7Var2.q0.contains(Long.valueOf(j4));
                                n57Var = new n57(rd7Var2.currentAccount, a9cVar2, xj6Var, (xj6) null, contains2, contains2);
                                a9cVar = n57Var.k;
                                if (a9cVar.out) {
                                }
                                arrayList2.add(n57Var);
                                arrayList = (ArrayList) xj6Var2.f(j4);
                                if (arrayList == null) {
                                }
                                arrayList.add(n57Var);
                            }
                            i5 = i2 + 1;
                        }
                        b = 2;
                        pm.h3(new s97(rd7Var2, xj6Var2, b));
                        rd7Var2.getMessagesStorage().a.b(new ka7(rd7Var2, arrayList2, vtdVar, (byte) 3));
                    }
                    if (vtdVar.other_updates.isEmpty()) {
                        rd7Var = rd7Var2;
                    } else {
                        rd7Var = rd7Var2;
                        rd7Var.c4(vtdVar.other_updates, vtdVar.users, vtdVar.chats, true, 0);
                    }
                    z = true;
                    rd7Var.U3(1, j3);
                    hg7 messagesStorage = rd7Var.getMessagesStorage();
                    messagesStorage.a.b(new ie7(messagesStorage, vtdVar.pts, j3, (byte) 5));
                } else if (vtdVar instanceof ytd) {
                    long j5 = -j3;
                    Integer num3 = (Integer) concurrentHashMap2.get(Long.valueOf(j5));
                    if (num3 == null) {
                        num3 = Integer.valueOf(rd7Var2.getMessagesStorage().W(j5, false));
                        concurrentHashMap2.put(Long.valueOf(j5), num3);
                    }
                    Integer num4 = (Integer) concurrentHashMap.get(Long.valueOf(j5));
                    if (num4 == null) {
                        num4 = Integer.valueOf(rd7Var2.getMessagesStorage().W(j5, true));
                        concurrentHashMap.put(Long.valueOf(j5), num4);
                    }
                    for (int i6 = 0; i6 < vtdVar.messages.size(); i6++) {
                        a9c a9cVar3 = vtdVar.messages.get(i6);
                        a9cVar3.dialog_id = j5;
                        if (!(a9cVar3.action instanceof j9c) && (jlbVar == null || !jlbVar.left)) {
                            if ((a9cVar3.out ? num4 : num3).intValue() < a9cVar3.id) {
                                z4 = true;
                                a9cVar3.unread = z4;
                            }
                        }
                        z4 = false;
                        a9cVar3.unread = z4;
                    }
                    hg7 messagesStorage2 = rd7Var2.getMessagesStorage();
                    messagesStorage2.a.b(new s00((Object) messagesStorage2, j3, this.b, vtdVar, (Object) new u77(rd7Var2, j3, (byte) 18), (byte) 6));
                    rd7Var = rd7Var2;
                    b = 2;
                    z3 = false;
                    rd7Var.V0.e(j3);
                    rd7Var.U0.put(j3, vtdVar.pts);
                    if ((vtdVar.flags & b) != 0) {
                        rd7Var.v0.put(j3, ((int) (System.currentTimeMillis() / 1000)) + vtdVar.timeout);
                    }
                    if (!vtdVar.isFinal) {
                        rd7Var.K0(j3);
                    }
                    if (i21.a) {
                        xc4.b("received channel difference with pts = " + vtdVar.pts + " channelId = " + j3);
                        xc4.b("new_messages = " + vtdVar.new_messages.size() + " messages = " + vtdVar.messages.size() + " users = " + vtdVar.users.size() + " chats = " + vtdVar.chats.size() + " other updates = " + vtdVar.other_updates.size());
                    }
                    if (j2 != 0) {
                        rd7Var.getMessagesStorage().w1(j2);
                    }
                    if (!z3) {
                        pm.h3(new u77(rd7Var, j3, (byte) 3));
                        break;
                    }
                } else {
                    z = true;
                    rd7Var = rd7Var2;
                    b = 2;
                }
                z3 = z;
                rd7Var.V0.e(j3);
                rd7Var.U0.put(j3, vtdVar.pts);
                if ((vtdVar.flags & b) != 0) {
                }
                if (!vtdVar.isFinal) {
                }
                if (i21.a) {
                }
                if (j2 != 0) {
                }
                if (!z3) {
                }
                break;
            case 1:
                ku1 ku1Var = (ku1) obj3;
                ave aveVar = (ave) obj;
                ((uv5) obj4).v();
                SharedPreferences sharedPreferences = rd7.w1(i4).c4;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + is7.r(j, j2, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + is7.r(j, j2, false), z7).apply();
                ((uv5) obj2).v();
                if (d41.a(ku1Var)) {
                    d41.S(z6 ? 1 : 0, aveVar, ku1Var).j();
                    break;
                }
                break;
            case 2:
                u6a u6aVar = (u6a) obj4;
                a9c a9cVar4 = (a9c) obj2;
                hg7 messagesStorage3 = u6aVar.getMessagesStorage();
                int i7 = this.b;
                Integer valueOf = Integer.valueOf(i7);
                int i8 = a9cVar4.id;
                int i9 = a9cVar4.date;
                long j6 = this.c;
                long j7 = this.d;
                messagesStorage3.h2(j6, j7, valueOf, i8, i9, 0, 0);
                u6aVar.getMessagesStorage().p1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                pm.h3(new s00(u6aVar, (n57) obj, a9cVar4, j7, i7));
                break;
            case 3:
                j5b j5bVar = (j5b) obj4;
                b5b b5bVar = (b5b) obj2;
                ts2 ts2Var = (ts2) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (b5bVar != null) {
                    ts2Var.a(b5bVar, false);
                    break;
                } else {
                    b5b b5bVar2 = new b5b();
                    b5bVar2.b = Math.max(0L, j - 3500);
                    b5bVar2.c = j2 + 3500;
                    long[] jArr2 = {j};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        i3 = 0;
                        try {
                            jArr = jArr2;
                            try {
                                b5bVar2.a = j5bVar.e(j5bVar.c, b5bVar2.b, b5bVar2.c, jArr, atomicBoolean);
                            } catch (Throwable th) {
                                th = th;
                                xc4.e("Dictation: captions: can't hear the video", th);
                                b5bVar2.d = jArr[i3];
                                StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                                sb2.append(i4);
                                if (atomicBoolean.get()) {
                                }
                                sb2.append(sb);
                                xc4.b(sb2.toString());
                                ts2Var.a(b5bVar2, atomicBoolean.get());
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
                    b5bVar2.d = jArr[i3];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i4);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = b5bVar2.a;
                        sb3.append(fArr == null ? i3 : fArr.length / 16);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    xc4.b(sb22.toString());
                    ts2Var.a(b5bVar2, atomicBoolean.get());
                }
            case 4:
                l5 l5Var = (l5) obj4;
                int i10 = WearReplyReceiver.a;
                rd7.w1(l5Var.a).n4((w8d) obj2, true, false);
                WearReplyReceiver.a(l5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                l5 l5Var2 = (l5) obj4;
                int i11 = WearReplyReceiver.a;
                rd7.w1(l5Var2.a).f4(true, (jlb) obj3);
                WearReplyReceiver.a(l5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ cb7(rd7 rd7Var, vtd vtdVar, long j, jlb jlbVar, xj6 xj6Var, int i, long j2) {
        this.e = rd7Var;
        this.f = vtdVar;
        this.c = j;
        this.h = jlbVar;
        this.n = xj6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ cb7(u6a u6aVar, long j, long j2, int i, a9c a9cVar, ArrayList arrayList, n57 n57Var) {
        this.e = u6aVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = a9cVar;
        this.h = arrayList;
        this.n = n57Var;
    }

    public /* synthetic */ cb7(j5b j5bVar, b5b b5bVar, ts2 ts2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = j5bVar;
        this.f = b5bVar;
        this.h = ts2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public /* synthetic */ cb7(WearReplyReceiver wearReplyReceiver, l5 l5Var, jlb jlbVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = l5Var;
        this.h = jlbVar;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ cb7(WearReplyReceiver wearReplyReceiver, l5 l5Var, w8d w8dVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = l5Var;
        this.f = w8dVar;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
