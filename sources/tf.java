// default package

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ tf(int i, long j, dz0 dz0Var, qxb qxbVar, wie wieVar, Context context) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = qxbVar;
        this.d = dz0Var;
        this.h = wieVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        Integer num2;
        Vector vector;
        int i;
        a1c a1cVar = null;
        r6 = null;
        tub tubVar = null;
        switch (this.a) {
            case 0:
                TLObject tLObject = (TLObject) this.e;
                int i2 = this.b;
                v61 v61Var = (v61) this.f;
                dz0 dz0Var = (dz0) this.d;
                long j = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.h;
                if (tLObject instanceof ezc) {
                    ezc ezcVar = (ezc) tLObject;
                    gj7.w1(i2).q4(ezcVar.users, false);
                    gj7.w1(i2).j4(ezcVar.chats, false);
                    ArrayList z0 = gj7.z0(ezcVar, hvc.class);
                    int size = z0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = z0.get(i3);
                        i3++;
                        a1cVar = ((hvc) obj).call;
                    }
                    Utilities.d.b(new gg(i2, ezcVar, (byte) 0));
                    if (a1cVar != null && LaunchActivity.N1 != null) {
                        dz0Var.dismiss();
                        vfa.B(i2).q0(tfa.a(j, a1cVar.invite_link));
                        e T = LaunchActivity.T();
                        if (T != null) {
                            if (T instanceof yv1) {
                                yv1 yv1Var = (yv1) T;
                                if (yv1Var.a() == j && yv1Var.k4 == 0) {
                                }
                            }
                            T.presentFragment(yv1.ra(j));
                            break;
                        }
                    } else {
                        v61Var.setLoading(false);
                        break;
                    }
                } else if (tLObject instanceof ogd) {
                    ogd ogdVar = (ogd) tLObject;
                    gj7.w1(i2).q4(ogdVar.users, false);
                    gj7.w1(i2).j4(ogdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        v61Var.setLoading(false);
                        break;
                    } else {
                        i4c i4cVar = new i4c();
                        a1c a1cVar2 = ogdVar.call;
                        i4cVar.id = a1cVar2.id;
                        i4cVar.access_hash = a1cVar2.access_hash;
                        dz0Var.dismiss();
                        yhf.g(LaunchActivity.N1, i2, i4cVar, false, ogdVar.call, null);
                        vfa.B(i2).q0(tfa.a(j, ogdVar.call.invite_link));
                        break;
                    }
                } else if (tL_error != null) {
                    vs8.v(dz0Var.H, null, tL_error, false);
                    break;
                }
                break;
            case 1:
                int i4 = this.b;
                Context context = (Context) this.e;
                long j2 = this.c;
                qxb qxbVar = (qxb) this.f;
                bv0.g(i4).f(context, j2, qxbVar.bot_id, new nh1(i4, j2, (dz0) this.d, qxbVar, (wie) this.h, context));
                break;
            case 2:
                final ec7 ec7Var = (ec7) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                TLObject tLObject2 = (TLObject) this.e;
                long j3 = this.c;
                final int i5 = this.b;
                tub tubVar2 = (tub) this.d;
                Integer num3 = 0;
                if (tL_error2 != null || !(tLObject2 instanceof Vector)) {
                    ec7Var.b();
                    break;
                } else {
                    Vector vector2 = (Vector) tLObject2;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    final ArrayList arrayList3 = new ArrayList();
                    int size2 = vector2.objects.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = vector2.objects.get(i6);
                        if (obj2 instanceof elc) {
                            elc elcVar = (elc) obj2;
                            int i7 = elcVar.date;
                            num = num3;
                            long j4 = elcVar.user_id;
                            Long valueOf = Long.valueOf(j4);
                            if (j3 != j4) {
                                gj7.w1(i5).b2(valueOf);
                                arrayList3.add(new Pair(valueOf, Integer.valueOf(i7)));
                                arrayList.add(valueOf);
                            }
                        } else {
                            num = num3;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j3 != l.longValue()) {
                                    if (l.longValue() > 0) {
                                        gj7.w1(i5).b2(l);
                                        num2 = num;
                                        arrayList3.add(new Pair(l, num2));
                                        arrayList.add(l);
                                        vector = vector2;
                                        i = i6;
                                        i6 = i + 1;
                                        vector2 = vector;
                                        num3 = num2;
                                    } else {
                                        num2 = num;
                                        vector = vector2;
                                        i = i6;
                                        gj7.w1(i5).O0(Long.valueOf(-l.longValue()));
                                        arrayList3.add(new Pair(l, num2));
                                        arrayList2.add(l);
                                        i6 = i + 1;
                                        vector2 = vector;
                                        num3 = num2;
                                    }
                                }
                            }
                        }
                        num2 = num;
                        vector = vector2;
                        i = i6;
                        i6 = i + 1;
                        vector2 = vector;
                        num3 = num2;
                    }
                    if (arrayList.isEmpty()) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            Pair pair = (Pair) arrayList3.get(i8);
                            ec7Var.a.add((Long) pair.first);
                            ec7Var.b.add((Integer) pair.second);
                            ec7Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        ec7Var.b();
                        break;
                    } else if (pe2.T(tubVar2)) {
                        zqd zqdVar = new zqd();
                        zqdVar.limit = gj7.w1(i5).r4.d1.f();
                        zqdVar.offset = 0;
                        zqdVar.filter = new oub((byte) 3);
                        zqdVar.channel = gj7.w1(i5).j1(tubVar2.id);
                        final byte b = 0;
                        ConnectionsManager.getInstance(i5).sendRequest(zqdVar, new RequestDelegate() { // from class: bc7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (b) {
                                    case 0:
                                        final byte b2 = 0;
                                        final ec7 ec7Var2 = ec7Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        nm.h3(new Runnable() { // from class: cc7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                int i10 = 0;
                                                ArrayList arrayList5 = arrayList4;
                                                HashMap hashMap3 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                ec7 ec7Var3 = ec7Var2;
                                                switch (b3) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            m6d m6dVar = (m6d) tLObject4;
                                                            for (int i12 = 0; i12 < m6dVar.users.size(); i12++) {
                                                                qzc qzcVar = m6dVar.users.get(i12);
                                                                gj7.w1(i11).p4(qzcVar, false, false);
                                                                hashMap3.put(Long.valueOf(qzcVar.id), qzcVar);
                                                            }
                                                            while (i10 < arrayList5.size()) {
                                                                Pair pair2 = (Pair) arrayList5.get(i10);
                                                                ec7Var3.a.add((Long) pair2.first);
                                                                ec7Var3.b.add((Integer) pair2.second);
                                                                ec7Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i10++;
                                                            }
                                                        }
                                                        ec7Var3.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            pad padVar = (pad) tLObject4;
                                                            for (int i13 = 0; i13 < padVar.users.size(); i13++) {
                                                                qzc qzcVar2 = padVar.users.get(i13);
                                                                gj7.w1(i11).p4(qzcVar2, false, false);
                                                                hashMap3.put(Long.valueOf(qzcVar2.id), qzcVar2);
                                                            }
                                                            while (i10 < arrayList5.size()) {
                                                                Pair pair3 = (Pair) arrayList5.get(i10);
                                                                ec7Var3.a.add((Long) pair3.first);
                                                                ec7Var3.b.add((Integer) pair3.second);
                                                                ec7Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i10++;
                                                            }
                                                        }
                                                        ec7Var3.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 1;
                                        final ec7 ec7Var3 = ec7Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        nm.h3(new Runnable() { // from class: cc7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                ec7 ec7Var32 = ec7Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            m6d m6dVar = (m6d) tLObject4;
                                                            for (int i12 = 0; i12 < m6dVar.users.size(); i12++) {
                                                                qzc qzcVar = m6dVar.users.get(i12);
                                                                gj7.w1(i11).p4(qzcVar, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar.id), qzcVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                ec7Var32.a.add((Long) pair2.first);
                                                                ec7Var32.b.add((Integer) pair2.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            pad padVar = (pad) tLObject4;
                                                            for (int i13 = 0; i13 < padVar.users.size(); i13++) {
                                                                qzc qzcVar2 = padVar.users.get(i13);
                                                                gj7.w1(i11).p4(qzcVar2, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar2.id), qzcVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                ec7Var32.a.add((Long) pair3.first);
                                                                ec7Var32.b.add((Integer) pair3.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    } else {
                        tyd tydVar = new tyd();
                        tydVar.chat_id = tubVar2.id;
                        final byte b2 = 1;
                        ConnectionsManager.getInstance(i5).sendRequest(tydVar, new RequestDelegate() { // from class: bc7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (b2) {
                                    case 0:
                                        final byte b22 = 0;
                                        final ec7 ec7Var2 = ec7Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        nm.h3(new Runnable() { // from class: cc7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList4;
                                                HashMap hashMap32 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                ec7 ec7Var32 = ec7Var2;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            m6d m6dVar = (m6d) tLObject4;
                                                            for (int i12 = 0; i12 < m6dVar.users.size(); i12++) {
                                                                qzc qzcVar = m6dVar.users.get(i12);
                                                                gj7.w1(i11).p4(qzcVar, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar.id), qzcVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                ec7Var32.a.add((Long) pair2.first);
                                                                ec7Var32.b.add((Integer) pair2.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            pad padVar = (pad) tLObject4;
                                                            for (int i13 = 0; i13 < padVar.users.size(); i13++) {
                                                                qzc qzcVar2 = padVar.users.get(i13);
                                                                gj7.w1(i11).p4(qzcVar2, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar2.id), qzcVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                ec7Var32.a.add((Long) pair3.first);
                                                                ec7Var32.b.add((Integer) pair3.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 1;
                                        final ec7 ec7Var3 = ec7Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        nm.h3(new Runnable() { // from class: cc7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                ec7 ec7Var32 = ec7Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            m6d m6dVar = (m6d) tLObject4;
                                                            for (int i12 = 0; i12 < m6dVar.users.size(); i12++) {
                                                                qzc qzcVar = m6dVar.users.get(i12);
                                                                gj7.w1(i11).p4(qzcVar, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar.id), qzcVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                ec7Var32.a.add((Long) pair2.first);
                                                                ec7Var32.b.add((Integer) pair2.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            pad padVar = (pad) tLObject4;
                                                            for (int i13 = 0; i13 < padVar.users.size(); i13++) {
                                                                qzc qzcVar2 = padVar.users.get(i13);
                                                                gj7.w1(i11).p4(qzcVar2, false, false);
                                                                hashMap32.put(Long.valueOf(qzcVar2.id), qzcVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                ec7Var32.a.add((Long) pair3.first);
                                                                ec7Var32.b.add((Integer) pair3.second);
                                                                ec7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        ec7Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                }
                            }
                        });
                        break;
                    }
                }
                break;
            case 3:
                Runnable runnable = (Runnable) this.e;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.f;
                long j5 = this.c;
                String str = (String) this.d;
                int i9 = this.b;
                sza szaVar = (sza) this.h;
                runnable.run();
                d28.x(tL_starGiftUnique, j5 != 0 ? ki6.a0(null, null, 2131749521, str, fj3.r(i9, j5)) : ki6.a0(null, null, 2131749522, str), szaVar);
                break;
            case 4:
                lza lzaVar = (lza) this.e;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.f;
                Boolean bool = (Boolean) this.d;
                String str2 = (String) this.h;
                int i10 = this.b;
                long j6 = this.c;
                lzaVar.run();
                d28.x(tL_starGiftUnique2, ki6.a0(null, null, bool.booleanValue() ? 2131749379 : 2131749380, str2), null);
                String str3 = tL_starGiftUnique2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    nm.i3(new zw1(i10, 0, j6, str3, true), d28.b[0]);
                    break;
                }
                break;
            case 5:
                ((g19) this.f).c((TLObject) this.e, (xl7) this.d, this.c, this.b, (ArrayList) this.h);
                break;
            case 6:
                ((saa) this.e).j((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                break;
            default:
                xa7 xa7Var = (xa7) this.e;
                TLRPC.Message message = (TLRPC.Message) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i11 = this.b;
                long j7 = this.c;
                HashMap hashMap2 = xxe.R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(xxe.v(xa7Var)));
                }
                message.voiceTranscription = str4;
                if (iArr.length <= 0) {
                    iArr = null;
                }
                message.voiceTranscriptionWords = iArr;
                message.voiceTranscriptionLocal = true;
                message.voiceTranscriptionFinal = true;
                message.voiceTranscriptionOpen = true;
                message.voiceTranscriptionId = 0L;
                xxe.u(xa7Var);
                xl7 b0 = xl7.b0(i11);
                b0.a.b(new v00((Object) b0, xa7Var.j1(), j7, (Object) message, (Object) str4, (byte) 6));
                yv7 f = yv7.f(i11);
                Boolean bool2 = Boolean.TRUE;
                f.k(yv7.C1, xa7Var, null, null, bool2, bool2);
                int[] iArr2 = message.voiceTranscriptionWords;
                TLRPC.Message message2 = xa7Var.k;
                if (!TextUtils.isEmpty(str4) && message2 != null && !message2.transcribed && TextUtils.isEmpty(message2.message) && !xa7Var.r1 && xa7.e5(xa7Var.k)) {
                    int i12 = xa7Var.K1;
                    gj7 w1 = gj7.w1(i12);
                    cic cicVar = message2.peer_id;
                    if (cicVar != null) {
                        long j8 = cicVar.channel_id;
                        if (j8 != 0) {
                            tubVar = w1.O0(Long.valueOf(j8));
                        }
                    }
                    if (xa7Var.u(tubVar)) {
                        cxd cxdVar = new cxd();
                        cxdVar.peer = w1.n1(xa7.E0(xa7Var.k));
                        cxdVar.id = xa7Var.j1();
                        cxdVar.message = str4;
                        cxdVar.transcribed = true;
                        if (iArr2 != null && iArr2.length >= 4) {
                            cxdVar.transcription_timestamps = new ArrayList<>();
                            for (int i13 = 0; i13 + 3 < iArr2.length; i13 += 4) {
                                ysc yscVar = new ysc();
                                yscVar.offset = iArr2[i13];
                                yscVar.time_ms = iArr2[i13 + 2];
                                cxdVar.transcription_timestamps.add(yscVar);
                            }
                        }
                        if (y21.a) {
                            tg4.b("saving local transcription of msg_id=" + cxdVar.id + " on the server");
                        }
                        ConnectionsManager.getInstance(i12).sendRequest(cxdVar, new ata(w1, cxdVar, (byte) 21));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tf(ec7 ec7Var, TLRPC.TL_error tL_error, TLObject tLObject, long j, int i, tub tubVar) {
        this.a = (byte) 2;
        this.f = ec7Var;
        this.h = tL_error;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = tubVar;
    }

    public /* synthetic */ tf(g19 g19Var, TLObject tLObject, xl7 xl7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = g19Var;
        this.e = tLObject;
        this.d = xl7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public /* synthetic */ tf(saa saaVar, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = saaVar;
        this.f = arrayList;
        this.b = i;
        this.c = j;
        this.d = arrayList2;
        this.h = arrayList3;
    }

    public /* synthetic */ tf(Object obj, TLObject tLObject, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.e = obj;
        this.f = tLObject;
        this.d = obj2;
        this.h = serializable;
        this.b = i;
        this.c = j;
    }

    public /* synthetic */ tf(Runnable runnable, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i, sza szaVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = tL_starGiftUnique;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = szaVar;
    }

    public /* synthetic */ tf(TLObject tLObject, int i, v61 v61Var, dz0 dz0Var, long j, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = v61Var;
        this.d = dz0Var;
        this.c = j;
        this.h = tL_error;
    }
}
