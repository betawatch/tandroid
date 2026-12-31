// default package

import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.WearReplyReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class pd7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ pd7(wx5 wx5Var, int i, long j, long j2, wx5 wx5Var2, wu1 wu1Var, wue wueVar) {
        this.e = wx5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.f = wx5Var2;
        this.h = wu1Var;
        this.n = wueVar;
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
        gg7 gg7Var;
        boolean z;
        Integer num;
        boolean z2;
        z77 z77Var;
        fac facVar;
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
                gg7 gg7Var2 = (gg7) obj4;
                qtd qtdVar = (qtd) obj2;
                iqb iqbVar = (iqb) obj3;
                bm6 bm6Var = (bm6) obj;
                ConcurrentHashMap concurrentHashMap = gg7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = gg7Var2.U;
                boolean z5 = qtdVar instanceof rtd;
                long j3 = this.c;
                if (z5 || (qtdVar instanceof std)) {
                    if (qtdVar.new_messages.isEmpty()) {
                        b = 2;
                    } else {
                        bm6 bm6Var2 = new bm6();
                        sq5.T(qtdVar.new_messages);
                        ArrayList arrayList2 = new ArrayList();
                        long j4 = -j3;
                        Integer num2 = (Integer) concurrentHashMap2.get(Long.valueOf(j4));
                        if (num2 == null) {
                            num2 = Integer.valueOf(gg7Var2.getMessagesStorage().W(j4, false));
                            concurrentHashMap2.put(Long.valueOf(j4), num2);
                        }
                        Integer num3 = (Integer) concurrentHashMap.get(Long.valueOf(j4));
                        if (num3 == null) {
                            num3 = Integer.valueOf(gg7Var2.getMessagesStorage().W(j4, true));
                            concurrentHashMap.put(Long.valueOf(j4), num3);
                        }
                        int i2 = 0;
                        while (i2 < qtdVar.new_messages.size()) {
                            fac facVar2 = qtdVar.new_messages.get(i2);
                            if (facVar2 instanceof uhc) {
                                num = num3;
                            } else {
                                if (iqbVar == null || !iqbVar.left) {
                                    num = num3;
                                    if ((facVar2.out ? num3 : num2).intValue() < facVar2.id && !(facVar2.action instanceof oac)) {
                                        z2 = true;
                                        facVar2.unread = z2;
                                        boolean contains = gg7Var2.q0.contains(Long.valueOf(j4));
                                        z77Var = new z77(gg7Var2.currentAccount, facVar2, bm6Var, (bm6) null, contains, contains);
                                        facVar = z77Var.k;
                                        if ((facVar.out || facVar.from_scheduled) && z77Var.T4()) {
                                            arrayList2.add(z77Var);
                                        }
                                        arrayList = (ArrayList) bm6Var2.f(j4);
                                        if (arrayList == null) {
                                            arrayList = zo6.s(bm6Var2, j4);
                                        }
                                        arrayList.add(z77Var);
                                    }
                                } else {
                                    num = num3;
                                }
                                z2 = false;
                                facVar2.unread = z2;
                                boolean contains2 = gg7Var2.q0.contains(Long.valueOf(j4));
                                z77Var = new z77(gg7Var2.currentAccount, facVar2, bm6Var, (bm6) null, contains2, contains2);
                                facVar = z77Var.k;
                                if (facVar.out) {
                                }
                                arrayList2.add(z77Var);
                                arrayList = (ArrayList) bm6Var2.f(j4);
                                if (arrayList == null) {
                                }
                                arrayList.add(z77Var);
                            }
                            i2++;
                            num3 = num;
                        }
                        b = 2;
                        pm.h3(new fc7(gg7Var2, bm6Var2, b));
                        gg7Var2.getMessagesStorage().a.b(new xc7(gg7Var2, arrayList2, qtdVar, (byte) 3));
                    }
                    if (qtdVar.other_updates.isEmpty()) {
                        gg7Var = gg7Var2;
                    } else {
                        gg7Var = gg7Var2;
                        gg7Var.c4(qtdVar.other_updates, qtdVar.users, qtdVar.chats, true, 0);
                    }
                    z = true;
                    gg7Var.U3(1, j3);
                    wi7 messagesStorage = gg7Var.getMessagesStorage();
                    messagesStorage.a.b(new xg7(messagesStorage, qtdVar.pts, j3, (byte) 5));
                } else if (qtdVar instanceof ttd) {
                    long j5 = -j3;
                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(j5));
                    if (num4 == null) {
                        num4 = Integer.valueOf(gg7Var2.getMessagesStorage().W(j5, false));
                        concurrentHashMap2.put(Long.valueOf(j5), num4);
                    }
                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(j5));
                    if (num5 == null) {
                        num5 = Integer.valueOf(gg7Var2.getMessagesStorage().W(j5, true));
                        concurrentHashMap.put(Long.valueOf(j5), num5);
                    }
                    for (int i3 = 0; i3 < qtdVar.messages.size(); i3++) {
                        fac facVar3 = qtdVar.messages.get(i3);
                        facVar3.dialog_id = j5;
                        if (!(facVar3.action instanceof oac) && (iqbVar == null || !iqbVar.left)) {
                            if ((facVar3.out ? num5 : num4).intValue() < facVar3.id) {
                                z4 = true;
                                facVar3.unread = z4;
                            }
                        }
                        z4 = false;
                        facVar3.unread = z4;
                    }
                    wi7 messagesStorage2 = gg7Var2.getMessagesStorage();
                    messagesStorage2.a.b(new t00((Object) messagesStorage2, j3, this.b, qtdVar, (Object) new ce7(gg7Var2, j3, (byte) 18), (byte) 6));
                    gg7Var = gg7Var2;
                    b = 2;
                    z3 = false;
                    gg7Var.V0.e(j3);
                    gg7Var.U0.put(j3, qtdVar.pts);
                    if ((qtdVar.flags & b) != 0) {
                        gg7Var.v0.put(j3, ((int) (System.currentTimeMillis() / 1000)) + qtdVar.timeout);
                    }
                    if (!qtdVar.isFinal) {
                        gg7Var.K0(j3);
                    }
                    if (n21.a) {
                        qe4.b("received channel difference with pts = " + qtdVar.pts + " channelId = " + j3);
                        qe4.b("new_messages = " + qtdVar.new_messages.size() + " messages = " + qtdVar.messages.size() + " users = " + qtdVar.users.size() + " chats = " + qtdVar.chats.size() + " other updates = " + qtdVar.other_updates.size());
                    }
                    if (j2 != 0) {
                        gg7Var.getMessagesStorage().w1(j2);
                    }
                    if (!z3) {
                        pm.h3(new ce7(gg7Var, j3, (byte) 0));
                        break;
                    }
                } else {
                    z = true;
                    gg7Var = gg7Var2;
                    b = 2;
                }
                z3 = z;
                gg7Var.V0.e(j3);
                gg7Var.U0.put(j3, qtdVar.pts);
                if ((qtdVar.flags & b) != 0) {
                }
                if (!qtdVar.isFinal) {
                }
                if (n21.a) {
                }
                if (j2 != 0) {
                }
                if (!z3) {
                }
                break;
            case 1:
                wu1 wu1Var = (wu1) obj3;
                wue wueVar = (wue) obj;
                ((wx5) obj4).v();
                SharedPreferences sharedPreferences = gg7.w1(i).c4;
                boolean z6 = sharedPreferences.getBoolean("sound_enabled_" + vu7.r(j, j2, false), true);
                boolean z7 = !z6;
                sharedPreferences.edit().putBoolean("sound_enabled_" + vu7.r(j, j2, false), z7).apply();
                ((wx5) obj2).v();
                if (j41.a(wu1Var)) {
                    j41.S(z6 ? 1 : 0, wueVar, wu1Var).j();
                    break;
                }
                break;
            case 2:
                hba hbaVar = (hba) obj4;
                fac facVar4 = (fac) obj2;
                wi7 messagesStorage3 = hbaVar.getMessagesStorage();
                int i4 = this.b;
                Integer valueOf = Integer.valueOf(i4);
                int i5 = facVar4.id;
                int i6 = facVar4.date;
                long j6 = this.c;
                long j7 = this.d;
                messagesStorage3.h2(j6, j7, valueOf, i5, i6, 0, 0);
                hbaVar.getMessagesStorage().p1((ArrayList) obj3, true, false, false, 0, false, 0, 0L);
                pm.h3(new t00(hbaVar, (z77) obj, facVar4, j7, i4));
                break;
            case 3:
                qab qabVar = (qab) obj4;
                iab iabVar = (iab) obj2;
                qt2 qt2Var = (qt2) obj3;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                if (iabVar != null) {
                    qt2Var.a(iabVar, false);
                    break;
                } else {
                    iab iabVar2 = new iab();
                    iabVar2.b = Math.max(0L, j - 3500);
                    iabVar2.c = j2 + 3500;
                    long[] jArr2 = {j};
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    try {
                        jArr = jArr2;
                        try {
                            iabVar2.a = qabVar.e(qabVar.c, iabVar2.b, iabVar2.c, jArr, atomicBoolean);
                        } catch (Throwable th) {
                            th = th;
                            qe4.e("Dictation: captions: can't hear the video", th);
                            iabVar2.d = jArr[0];
                            StringBuilder sb2 = new StringBuilder("Dictation: captions: chunk ");
                            sb2.append(i);
                            if (atomicBoolean.get()) {
                            }
                            sb2.append(sb);
                            qe4.b(sb2.toString());
                            qt2Var.a(iabVar2, atomicBoolean.get());
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        jArr = jArr2;
                    }
                    iabVar2.d = jArr[0];
                    StringBuilder sb22 = new StringBuilder("Dictation: captions: chunk ");
                    sb22.append(i);
                    if (atomicBoolean.get()) {
                        StringBuilder sb3 = new StringBuilder(", ");
                        float[] fArr = iabVar2.a;
                        sb3.append(fArr != null ? fArr.length / 16 : 0);
                        sb3.append(" ms of audio decoded in ");
                        sb3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb3.append(" ms");
                        sb = sb3.toString();
                    } else {
                        sb = " dropped while decoding";
                    }
                    sb22.append(sb);
                    qe4.b(sb22.toString());
                    qt2Var.a(iabVar2, atomicBoolean.get());
                }
            case 4:
                l5 l5Var = (l5) obj4;
                int i7 = WearReplyReceiver.a;
                gg7.w1(l5Var.a).n4((s8d) obj2, true, false);
                WearReplyReceiver.a(l5Var, (CharSequence) obj3, this.c, this.d, this.b, (int[]) obj);
                break;
            default:
                l5 l5Var2 = (l5) obj4;
                int i8 = WearReplyReceiver.a;
                gg7.w1(l5Var2.a).f4(true, (iqb) obj3);
                WearReplyReceiver.a(l5Var2, (CharSequence) obj2, this.c, this.d, this.b, (int[]) obj);
                break;
        }
    }

    public /* synthetic */ pd7(gg7 gg7Var, qtd qtdVar, long j, iqb iqbVar, bm6 bm6Var, int i, long j2) {
        this.e = gg7Var;
        this.f = qtdVar;
        this.c = j;
        this.h = iqbVar;
        this.n = bm6Var;
        this.b = i;
        this.d = j2;
    }

    public /* synthetic */ pd7(hba hbaVar, long j, long j2, int i, fac facVar, ArrayList arrayList, z77 z77Var) {
        this.e = hbaVar;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.f = facVar;
        this.h = arrayList;
        this.n = z77Var;
    }

    public /* synthetic */ pd7(qab qabVar, iab iabVar, qt2 qt2Var, long j, long j2, AtomicBoolean atomicBoolean, int i) {
        this.e = qabVar;
        this.f = iabVar;
        this.h = qt2Var;
        this.c = j;
        this.d = j2;
        this.n = atomicBoolean;
        this.b = i;
    }

    public /* synthetic */ pd7(WearReplyReceiver wearReplyReceiver, l5 l5Var, iqb iqbVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = l5Var;
        this.h = iqbVar;
        this.f = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }

    public /* synthetic */ pd7(WearReplyReceiver wearReplyReceiver, l5 l5Var, s8d s8dVar, CharSequence charSequence, long j, long j2, int i, int[] iArr) {
        this.e = l5Var;
        this.f = s8dVar;
        this.h = charSequence;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.n = iArr;
    }
}
