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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ tf(int i, long j, dz0 dz0Var, yzb yzbVar, ule uleVar, Context context) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = yzbVar;
        this.d = dz0Var;
        this.h = uleVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        Integer num2;
        Vector vector;
        int i;
        r3c r3cVar = null;
        r6 = null;
        bxb bxbVar = null;
        switch (this.a) {
            case 0:
                TLObject tLObject = (TLObject) this.e;
                int i2 = this.b;
                w61 w61Var = (w61) this.f;
                dz0 dz0Var = (dz0) this.d;
                long j = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.h;
                if (tLObject instanceof y1d) {
                    y1d y1dVar = (y1d) tLObject;
                    mk7.w1(i2).o4(y1dVar.users, false);
                    mk7.w1(i2).h4(y1dVar.chats, false);
                    ArrayList z0 = mk7.z0(y1dVar, ayc.class);
                    int size = z0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = z0.get(i3);
                        i3++;
                        r3cVar = ((ayc) obj).call;
                    }
                    Utilities.d.b(new gg(i2, y1dVar, (byte) 0));
                    if (r3cVar != null && LaunchActivity.N1 != null) {
                        dz0Var.dismiss();
                        oha.B(i2).q0(mha.a(j, r3cVar.invite_link));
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
                        w61Var.setLoading(false);
                        break;
                    }
                } else if (tLObject instanceof ijd) {
                    ijd ijdVar = (ijd) tLObject;
                    mk7.w1(i2).o4(ijdVar.users, false);
                    mk7.w1(i2).h4(ijdVar.chats, false);
                    if (LaunchActivity.N1 == null) {
                        w61Var.setLoading(false);
                        break;
                    } else {
                        z6c z6cVar = new z6c();
                        r3c r3cVar2 = ijdVar.call;
                        z6cVar.id = r3cVar2.id;
                        z6cVar.access_hash = r3cVar2.access_hash;
                        dz0Var.dismiss();
                        ulf.g(LaunchActivity.N1, i2, z6cVar, false, ijdVar.call, null);
                        oha.B(i2).q0(mha.a(j, ijdVar.call.invite_link));
                        break;
                    }
                } else if (tL_error != null) {
                    nu8.v(dz0Var.H, null, tL_error, false);
                    break;
                }
                break;
            case 1:
                int i4 = this.b;
                Context context = (Context) this.e;
                long j2 = this.c;
                yzb yzbVar = (yzb) this.f;
                bv0.g(i4).f(context, j2, yzbVar.bot_id, new oh1(i4, j2, (dz0) this.d, yzbVar, (ule) this.h, context));
                break;
            case 2:
                final kd7 kd7Var = (kd7) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                TLObject tLObject2 = (TLObject) this.e;
                long j3 = this.c;
                final int i5 = this.b;
                bxb bxbVar2 = (bxb) this.d;
                Integer num3 = 0;
                if (tL_error2 != null || !(tLObject2 instanceof Vector)) {
                    kd7Var.b();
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
                        if (obj2 instanceof wnc) {
                            wnc wncVar = (wnc) obj2;
                            int i7 = wncVar.date;
                            num = num3;
                            long j4 = wncVar.user_id;
                            Long valueOf = Long.valueOf(j4);
                            if (j3 != j4) {
                                mk7.w1(i5).b2(valueOf);
                                arrayList3.add(new Pair(valueOf, Integer.valueOf(i7)));
                                arrayList.add(valueOf);
                            }
                        } else {
                            num = num3;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j3 != l.longValue()) {
                                    if (l.longValue() > 0) {
                                        mk7.w1(i5).b2(l);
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
                                        mk7.w1(i5).O0(Long.valueOf(-l.longValue()));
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
                            kd7Var.a.add((Long) pair.first);
                            kd7Var.b.add((Integer) pair.second);
                            kd7Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        kd7Var.b();
                        break;
                    } else if (qe2.T(bxbVar2)) {
                        utd utdVar = new utd();
                        utdVar.limit = mk7.w1(i5).r4.f1.f();
                        utdVar.offset = 0;
                        utdVar.filter = new wwb((byte) 3);
                        utdVar.channel = mk7.w1(i5).j1(bxbVar2.id);
                        final byte b = 0;
                        ConnectionsManager.getInstance(i5).sendRequest(utdVar, new RequestDelegate() { // from class: hd7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (b) {
                                    case 0:
                                        final byte b2 = 0;
                                        final kd7 kd7Var2 = kd7Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        nm.h3(new Runnable() { // from class: id7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                int i10 = 0;
                                                ArrayList arrayList5 = arrayList4;
                                                HashMap hashMap3 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                kd7 kd7Var3 = kd7Var2;
                                                switch (b3) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            g9d g9dVar = (g9d) tLObject4;
                                                            for (int i12 = 0; i12 < g9dVar.users.size(); i12++) {
                                                                k2d k2dVar = g9dVar.users.get(i12);
                                                                mk7.w1(i11).n4(k2dVar, false, false);
                                                                hashMap3.put(Long.valueOf(k2dVar.id), k2dVar);
                                                            }
                                                            while (i10 < arrayList5.size()) {
                                                                Pair pair2 = (Pair) arrayList5.get(i10);
                                                                kd7Var3.a.add((Long) pair2.first);
                                                                kd7Var3.b.add((Integer) pair2.second);
                                                                kd7Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i10++;
                                                            }
                                                        }
                                                        kd7Var3.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            jdd jddVar = (jdd) tLObject4;
                                                            for (int i13 = 0; i13 < jddVar.users.size(); i13++) {
                                                                k2d k2dVar2 = jddVar.users.get(i13);
                                                                mk7.w1(i11).n4(k2dVar2, false, false);
                                                                hashMap3.put(Long.valueOf(k2dVar2.id), k2dVar2);
                                                            }
                                                            while (i10 < arrayList5.size()) {
                                                                Pair pair3 = (Pair) arrayList5.get(i10);
                                                                kd7Var3.a.add((Long) pair3.first);
                                                                kd7Var3.b.add((Integer) pair3.second);
                                                                kd7Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i10++;
                                                            }
                                                        }
                                                        kd7Var3.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 1;
                                        final kd7 kd7Var3 = kd7Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        nm.h3(new Runnable() { // from class: id7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                kd7 kd7Var32 = kd7Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            g9d g9dVar = (g9d) tLObject4;
                                                            for (int i12 = 0; i12 < g9dVar.users.size(); i12++) {
                                                                k2d k2dVar = g9dVar.users.get(i12);
                                                                mk7.w1(i11).n4(k2dVar, false, false);
                                                                hashMap32.put(Long.valueOf(k2dVar.id), k2dVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                kd7Var32.a.add((Long) pair2.first);
                                                                kd7Var32.b.add((Integer) pair2.second);
                                                                kd7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        kd7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            jdd jddVar = (jdd) tLObject4;
                                                            for (int i13 = 0; i13 < jddVar.users.size(); i13++) {
                                                                k2d k2dVar2 = jddVar.users.get(i13);
                                                                mk7.w1(i11).n4(k2dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(k2dVar2.id), k2dVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                kd7Var32.a.add((Long) pair3.first);
                                                                kd7Var32.b.add((Integer) pair3.second);
                                                                kd7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        kd7Var32.b();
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
                        o1e o1eVar = new o1e();
                        o1eVar.chat_id = bxbVar2.id;
                        final byte b2 = 1;
                        ConnectionsManager.getInstance(i5).sendRequest(o1eVar, new RequestDelegate() { // from class: hd7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (b2) {
                                    case 0:
                                        final byte b22 = 0;
                                        final kd7 kd7Var2 = kd7Var;
                                        final int i9 = i5;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList4 = arrayList3;
                                        nm.h3(new Runnable() { // from class: id7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList4;
                                                HashMap hashMap32 = hashMap2;
                                                int i11 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                kd7 kd7Var32 = kd7Var2;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            g9d g9dVar = (g9d) tLObject4;
                                                            for (int i12 = 0; i12 < g9dVar.users.size(); i12++) {
                                                                k2d k2dVar = g9dVar.users.get(i12);
                                                                mk7.w1(i11).n4(k2dVar, false, false);
                                                                hashMap32.put(Long.valueOf(k2dVar.id), k2dVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                kd7Var32.a.add((Long) pair2.first);
                                                                kd7Var32.b.add((Integer) pair2.second);
                                                                kd7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        kd7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            jdd jddVar = (jdd) tLObject4;
                                                            for (int i13 = 0; i13 < jddVar.users.size(); i13++) {
                                                                k2d k2dVar2 = jddVar.users.get(i13);
                                                                mk7.w1(i11).n4(k2dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(k2dVar2.id), k2dVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                kd7Var32.a.add((Long) pair3.first);
                                                                kd7Var32.b.add((Integer) pair3.second);
                                                                kd7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        kd7Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 1;
                                        final kd7 kd7Var3 = kd7Var;
                                        final int i10 = i5;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList5 = arrayList3;
                                        nm.h3(new Runnable() { // from class: id7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i102 = 0;
                                                ArrayList arrayList52 = arrayList5;
                                                HashMap hashMap32 = hashMap3;
                                                int i11 = i10;
                                                TLObject tLObject4 = tLObject3;
                                                kd7 kd7Var32 = kd7Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            g9d g9dVar = (g9d) tLObject4;
                                                            for (int i12 = 0; i12 < g9dVar.users.size(); i12++) {
                                                                k2d k2dVar = g9dVar.users.get(i12);
                                                                mk7.w1(i11).n4(k2dVar, false, false);
                                                                hashMap32.put(Long.valueOf(k2dVar.id), k2dVar);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair2 = (Pair) arrayList52.get(i102);
                                                                kd7Var32.a.add((Long) pair2.first);
                                                                kd7Var32.b.add((Integer) pair2.second);
                                                                kd7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i102++;
                                                            }
                                                        }
                                                        kd7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            jdd jddVar = (jdd) tLObject4;
                                                            for (int i13 = 0; i13 < jddVar.users.size(); i13++) {
                                                                k2d k2dVar2 = jddVar.users.get(i13);
                                                                mk7.w1(i11).n4(k2dVar2, false, false);
                                                                hashMap32.put(Long.valueOf(k2dVar2.id), k2dVar2);
                                                            }
                                                            while (i102 < arrayList52.size()) {
                                                                Pair pair3 = (Pair) arrayList52.get(i102);
                                                                kd7Var32.a.add((Long) pair3.first);
                                                                kd7Var32.b.add((Integer) pair3.second);
                                                                kd7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i102++;
                                                            }
                                                        }
                                                        kd7Var32.b();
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
                m1b m1bVar = (m1b) this.h;
                runnable.run();
                v38.x(tL_starGiftUnique, j5 != 0 ? fj6.a0(null, null, 2131749521, str, gj3.r(i9, j5)) : fj6.a0(null, null, 2131749522, str), m1bVar);
                break;
            case 4:
                f1b f1bVar = (f1b) this.e;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.f;
                Boolean bool = (Boolean) this.d;
                String str2 = (String) this.h;
                int i10 = this.b;
                long j6 = this.c;
                f1bVar.run();
                v38.x(tL_starGiftUnique2, fj6.a0(null, null, bool.booleanValue() ? 2131749379 : 2131749380, str2), null);
                String str3 = tL_starGiftUnique2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    nm.i3(new zw1(i10, 0, j6, str3, true), v38.b[0]);
                    break;
                }
                break;
            case 5:
                ((x29) this.f).c((TLObject) this.e, (cn7) this.d, this.c, this.b, (ArrayList) this.h);
                break;
            case 6:
                ((w6a) this.e).j((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                break;
            default:
                dc7 dc7Var = (dc7) this.e;
                TLRPC.Message message = (TLRPC.Message) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i11 = this.b;
                long j7 = this.c;
                HashMap hashMap2 = a1f.R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(a1f.v(dc7Var)));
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
                a1f.u(dc7Var);
                cn7 c0 = cn7.c0(i11);
                c0.a.b(new v00((Object) c0, dc7Var.j1(), j7, (Object) message, (Object) str4, (byte) 6));
                ex7 f = ex7.f(i11);
                Boolean bool2 = Boolean.TRUE;
                f.k(ex7.C1, dc7Var, null, null, bool2, bool2);
                int[] iArr2 = message.voiceTranscriptionWords;
                TLRPC.Message message2 = dc7Var.k;
                if (!TextUtils.isEmpty(str4) && message2 != null && !message2.transcribed && TextUtils.isEmpty(message2.message) && !dc7Var.r1 && dc7.f5(dc7Var.k)) {
                    int i12 = dc7Var.K1;
                    mk7 w1 = mk7.w1(i12);
                    ukc ukcVar = message2.peer_id;
                    if (ukcVar != null) {
                        long j8 = ukcVar.channel_id;
                        if (j8 != 0) {
                            bxbVar = w1.O0(Long.valueOf(j8));
                        }
                    }
                    if (dc7Var.u(bxbVar)) {
                        xzd xzdVar = new xzd();
                        xzdVar.peer = w1.n1(dc7.E0(dc7Var.k));
                        xzdVar.id = dc7Var.j1();
                        xzdVar.message = str4;
                        xzdVar.transcribed = true;
                        if (iArr2 != null && iArr2.length >= 4) {
                            xzdVar.transcription_timestamps = new ArrayList<>();
                            for (int i13 = 0; i13 + 3 < iArr2.length; i13 += 4) {
                                qvc qvcVar = new qvc();
                                qvcVar.offset = iArr2[i13];
                                qvcVar.time_ms = iArr2[i13 + 2];
                                xzdVar.transcription_timestamps.add(qvcVar);
                            }
                        }
                        if (z21.a) {
                            ug4.b("saving local transcription of msg_id=" + xzdVar.id + " on the server");
                        }
                        ConnectionsManager.getInstance(i12).sendRequest(xzdVar, new sua(w1, xzdVar, (byte) 22));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ tf(kd7 kd7Var, TLRPC.TL_error tL_error, TLObject tLObject, long j, int i, bxb bxbVar) {
        this.a = (byte) 2;
        this.f = kd7Var;
        this.h = tL_error;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = bxbVar;
    }

    public /* synthetic */ tf(x29 x29Var, TLObject tLObject, cn7 cn7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = x29Var;
        this.e = tLObject;
        this.d = cn7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public /* synthetic */ tf(w6a w6aVar, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = w6aVar;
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

    public /* synthetic */ tf(Runnable runnable, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i, m1b m1bVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = tL_starGiftUnique;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = m1bVar;
    }

    public /* synthetic */ tf(TLObject tLObject, int i, w61 w61Var, dz0 dz0Var, long j, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = w61Var;
        this.d = dz0Var;
        this.c = j;
        this.h = tL_error;
    }
}
