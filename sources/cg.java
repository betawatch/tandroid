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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ cg(int i, long j, d01 d01Var, j2c j2cVar, krd krdVar, Context context) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = j2cVar;
        this.d = d01Var;
        this.h = krdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        Integer num2;
        ArrayList arrayList;
        Vector vector;
        long j = 0;
        TLRPC.GroupCall groupCall = null;
        r5 = null;
        TLRPC.Chat chat = null;
        switch (this.a) {
            case 0:
                TLObject tLObject = (TLObject) this.e;
                int i = this.b;
                z71 z71Var = (z71) this.f;
                d01 d01Var = (d01) this.d;
                long j2 = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.h;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kq7.w1(i).q4(updates.users, false);
                    kq7.w1(i).j4(updates.chats, false);
                    ArrayList z0 = kq7.z0(updates, fcc.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = z0.get(i2);
                        i2++;
                        groupCall = ((fcc) obj).call;
                    }
                    Utilities.d.b(new ig(i, updates, (byte) 0));
                    if (groupCall != null && LaunchActivity.N1 != null) {
                        d01Var.dismiss();
                        wpa.B(i).q0(upa.a(j2, groupCall.invite_link));
                        e T = LaunchActivity.T();
                        if (T != null) {
                            if (T instanceof rx1) {
                                rx1 rx1Var = (rx1) T;
                                if (rx1Var.a() == j2 && rx1Var.k4 == 0) {
                                }
                            }
                            T.presentFragment(rx1.ra(j2));
                            break;
                        }
                    } else {
                        z71Var.setLoading(false);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    kq7.w1(i).q4(groupcall.users, false);
                    kq7.w1(i).j4(groupcall.chats, false);
                    if (LaunchActivity.N1 == null) {
                        z71Var.setLoading(false);
                        break;
                    } else {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall.id = groupCall2.id;
                        tL_inputGroupCall.access_hash = groupCall2.access_hash;
                        d01Var.dismiss();
                        lre.g(LaunchActivity.N1, i, tL_inputGroupCall, false, groupcall.call, null);
                        wpa.B(i).q0(upa.a(j2, groupcall.call.invite_link));
                        break;
                    }
                } else if (tL_error != null) {
                    g19.v(d01Var.H, null, tL_error, false);
                    break;
                }
                break;
            case 1:
                int i3 = this.b;
                Context context = (Context) this.e;
                long j3 = this.c;
                j2c j2cVar = (j2c) this.f;
                bw0.g(i3).f(context, j3, j2cVar.bot_id, new aj1(i3, j3, (d01) this.d, j2cVar, (krd) this.h, context));
                break;
            case 2:
                final fj7 fj7Var = (fj7) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                TLObject tLObject2 = (TLObject) this.e;
                long j4 = this.c;
                final int i4 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                Integer num3 = 0;
                if (tL_error2 != null || !(tLObject2 instanceof Vector)) {
                    fj7Var.b();
                    break;
                } else {
                    Vector vector2 = (Vector) tLObject2;
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    final HashMap hashMap = new HashMap();
                    final ArrayList arrayList4 = new ArrayList();
                    int size2 = vector2.objects.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        long j5 = j;
                        Object obj2 = vector2.objects.get(i5);
                        if (obj2 instanceof k7c) {
                            k7c k7cVar = (k7c) obj2;
                            int i6 = k7cVar.date;
                            num = num3;
                            long j6 = k7cVar.user_id;
                            Long valueOf = Long.valueOf(j6);
                            if (j4 != j6) {
                                kq7.w1(i4).b2(valueOf);
                                arrayList4.add(new Pair(valueOf, Integer.valueOf(i6)));
                                arrayList2.add(valueOf);
                            }
                        } else {
                            num = num3;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j4 != l.longValue()) {
                                    if (l.longValue() > j5) {
                                        kq7.w1(i4).b2(l);
                                        num2 = num;
                                        arrayList4.add(new Pair(l, num2));
                                        arrayList2.add(l);
                                        arrayList = arrayList2;
                                        vector = vector2;
                                        i5++;
                                        vector2 = vector;
                                        arrayList2 = arrayList;
                                        j = j5;
                                        num3 = num2;
                                    } else {
                                        num2 = num;
                                        arrayList = arrayList2;
                                        vector = vector2;
                                        kq7.w1(i4).O0(Long.valueOf(-l.longValue()));
                                        arrayList4.add(new Pair(l, num2));
                                        arrayList3.add(l);
                                        i5++;
                                        vector2 = vector;
                                        arrayList2 = arrayList;
                                        j = j5;
                                        num3 = num2;
                                    }
                                }
                            }
                        }
                        num2 = num;
                        arrayList = arrayList2;
                        vector = vector2;
                        i5++;
                        vector2 = vector;
                        arrayList2 = arrayList;
                        j = j5;
                        num3 = num2;
                    }
                    if (arrayList2.isEmpty()) {
                        for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                            Pair pair = (Pair) arrayList4.get(i7);
                            fj7Var.a.add((Long) pair.first);
                            fj7Var.b.add((Integer) pair.second);
                            fj7Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        fj7Var.b();
                        break;
                    } else if (yg2.T(chat2)) {
                        wyc wycVar = new wyc();
                        wycVar.limit = kq7.w1(i4).r4.e1.f();
                        wycVar.offset = 0;
                        wycVar.filter = new TLRPC.TL_channelParticipantsRecent();
                        wycVar.channel = kq7.w1(i4).j1(chat2.id);
                        final byte b = 0;
                        ConnectionsManager.getInstance(i4).sendRequest(wycVar, new RequestDelegate() { // from class: cj7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (b) {
                                    case 0:
                                        final byte b2 = 0;
                                        final fj7 fj7Var2 = fj7Var;
                                        final int i8 = i4;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList5 = arrayList4;
                                        an.h3(new Runnable() { // from class: dj7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                int i9 = 0;
                                                ArrayList arrayList6 = arrayList5;
                                                HashMap hashMap3 = hashMap2;
                                                int i10 = i8;
                                                TLObject tLObject4 = tLObject3;
                                                fj7 fj7Var3 = fj7Var2;
                                                switch (b3) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            pic picVar = (pic) tLObject4;
                                                            for (int i11 = 0; i11 < picVar.users.size(); i11++) {
                                                                TLRPC.User user = picVar.users.get(i11);
                                                                kq7.w1(i10).p4(user, false, false);
                                                                hashMap3.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i9 < arrayList6.size()) {
                                                                Pair pair2 = (Pair) arrayList6.get(i9);
                                                                fj7Var3.a.add((Long) pair2.first);
                                                                fj7Var3.b.add((Integer) pair2.second);
                                                                fj7Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i9++;
                                                            }
                                                        }
                                                        fj7Var3.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            blc blcVar = (blc) tLObject4;
                                                            for (int i12 = 0; i12 < blcVar.users.size(); i12++) {
                                                                TLRPC.User user2 = blcVar.users.get(i12);
                                                                kq7.w1(i10).p4(user2, false, false);
                                                                hashMap3.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i9 < arrayList6.size()) {
                                                                Pair pair3 = (Pair) arrayList6.get(i9);
                                                                fj7Var3.a.add((Long) pair3.first);
                                                                fj7Var3.b.add((Integer) pair3.second);
                                                                fj7Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i9++;
                                                            }
                                                        }
                                                        fj7Var3.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 1;
                                        final fj7 fj7Var3 = fj7Var;
                                        final int i9 = i4;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList6 = arrayList4;
                                        an.h3(new Runnable() { // from class: dj7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i92 = 0;
                                                ArrayList arrayList62 = arrayList6;
                                                HashMap hashMap32 = hashMap3;
                                                int i10 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                fj7 fj7Var32 = fj7Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            pic picVar = (pic) tLObject4;
                                                            for (int i11 = 0; i11 < picVar.users.size(); i11++) {
                                                                TLRPC.User user = picVar.users.get(i11);
                                                                kq7.w1(i10).p4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair2 = (Pair) arrayList62.get(i92);
                                                                fj7Var32.a.add((Long) pair2.first);
                                                                fj7Var32.b.add((Integer) pair2.second);
                                                                fj7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i92++;
                                                            }
                                                        }
                                                        fj7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            blc blcVar = (blc) tLObject4;
                                                            for (int i12 = 0; i12 < blcVar.users.size(); i12++) {
                                                                TLRPC.User user2 = blcVar.users.get(i12);
                                                                kq7.w1(i10).p4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair3 = (Pair) arrayList62.get(i92);
                                                                fj7Var32.a.add((Long) pair3.first);
                                                                fj7Var32.b.add((Integer) pair3.second);
                                                                fj7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i92++;
                                                            }
                                                        }
                                                        fj7Var32.b();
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
                        s6d s6dVar = new s6d();
                        s6dVar.chat_id = chat2.id;
                        final byte b2 = 1;
                        ConnectionsManager.getInstance(i4).sendRequest(s6dVar, new RequestDelegate() { // from class: cj7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (b2) {
                                    case 0:
                                        final byte b22 = 0;
                                        final fj7 fj7Var2 = fj7Var;
                                        final int i8 = i4;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList5 = arrayList4;
                                        an.h3(new Runnable() { // from class: dj7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                int i92 = 0;
                                                ArrayList arrayList62 = arrayList5;
                                                HashMap hashMap32 = hashMap2;
                                                int i10 = i8;
                                                TLObject tLObject4 = tLObject3;
                                                fj7 fj7Var32 = fj7Var2;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            pic picVar = (pic) tLObject4;
                                                            for (int i11 = 0; i11 < picVar.users.size(); i11++) {
                                                                TLRPC.User user = picVar.users.get(i11);
                                                                kq7.w1(i10).p4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair2 = (Pair) arrayList62.get(i92);
                                                                fj7Var32.a.add((Long) pair2.first);
                                                                fj7Var32.b.add((Integer) pair2.second);
                                                                fj7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i92++;
                                                            }
                                                        }
                                                        fj7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            blc blcVar = (blc) tLObject4;
                                                            for (int i12 = 0; i12 < blcVar.users.size(); i12++) {
                                                                TLRPC.User user2 = blcVar.users.get(i12);
                                                                kq7.w1(i10).p4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair3 = (Pair) arrayList62.get(i92);
                                                                fj7Var32.a.add((Long) pair3.first);
                                                                fj7Var32.b.add((Integer) pair3.second);
                                                                fj7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i92++;
                                                            }
                                                        }
                                                        fj7Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 1;
                                        final fj7 fj7Var3 = fj7Var;
                                        final int i9 = i4;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList6 = arrayList4;
                                        an.h3(new Runnable() { // from class: dj7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i92 = 0;
                                                ArrayList arrayList62 = arrayList6;
                                                HashMap hashMap32 = hashMap3;
                                                int i10 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                fj7 fj7Var32 = fj7Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            pic picVar = (pic) tLObject4;
                                                            for (int i11 = 0; i11 < picVar.users.size(); i11++) {
                                                                TLRPC.User user = picVar.users.get(i11);
                                                                kq7.w1(i10).p4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair2 = (Pair) arrayList62.get(i92);
                                                                fj7Var32.a.add((Long) pair2.first);
                                                                fj7Var32.b.add((Integer) pair2.second);
                                                                fj7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i92++;
                                                            }
                                                        }
                                                        fj7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            blc blcVar = (blc) tLObject4;
                                                            for (int i12 = 0; i12 < blcVar.users.size(); i12++) {
                                                                TLRPC.User user2 = blcVar.users.get(i12);
                                                                kq7.w1(i10).p4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair3 = (Pair) arrayList62.get(i92);
                                                                fj7Var32.a.add((Long) pair3.first);
                                                                fj7Var32.b.add((Integer) pair3.second);
                                                                fj7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i92++;
                                                            }
                                                        }
                                                        fj7Var32.b();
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
                long j7 = this.c;
                String str = (String) this.d;
                int i8 = this.b;
                uab uabVar = (uab) this.h;
                runnable.run();
                u98.x(tL_starGiftUnique, j7 != 0 ? qo6.a0(null, null, 2131749521, str, dm3.r(i8, j7)) : qo6.a0(null, null, 2131749522, str), uabVar);
                break;
            case 4:
                mab mabVar = (mab) this.e;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.f;
                Boolean bool = (Boolean) this.d;
                String str2 = (String) this.h;
                int i9 = this.b;
                long j8 = this.c;
                mabVar.run();
                u98.x(tL_starGiftUnique2, qo6.a0(null, null, bool.booleanValue() ? 2131749379 : 2131749380, str2), null);
                String str3 = tL_starGiftUnique2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    an.i3(new ty1(i9, 0, j8, str3, true), u98.b[0]);
                    break;
                }
                break;
            case 5:
                ((aa9) this.f).c((TLObject) this.e, (at7) this.d, this.c, this.b, (ArrayList) this.h);
                break;
            case 6:
                ((qha) this.e).j((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                break;
            default:
                vh7 vh7Var = (vh7) this.e;
                TLRPC.Message message = (TLRPC.Message) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i10 = this.b;
                long j9 = this.c;
                HashMap hashMap2 = v6e.R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(v6e.v(vh7Var)));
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
                v6e.u(vh7Var);
                at7 b0 = at7.b0(i10);
                b0.a.b(new k10((Object) b0, vh7Var.i1(), j9, (Object) message, (Object) str4, (byte) 6));
                e38 f = e38.f(i10);
                Boolean bool2 = Boolean.TRUE;
                f.k(e38.C1, vh7Var, null, null, bool2, bool2);
                int[] iArr2 = message.voiceTranscriptionWords;
                TLRPC.Message message2 = vh7Var.k;
                if (!TextUtils.isEmpty(str4) && message2 != null && !message2.transcribed && TextUtils.isEmpty(message2.message) && !vh7Var.r1 && vh7.d5(vh7Var.k)) {
                    int i11 = vh7Var.K1;
                    kq7 w1 = kq7.w1(i11);
                    TLRPC.Peer peer = message2.peer_id;
                    if (peer != null) {
                        long j10 = peer.channel_id;
                        if (j10 != 0) {
                            chat = w1.O0(Long.valueOf(j10));
                        }
                    }
                    if (vh7Var.u(chat)) {
                        a5d a5dVar = new a5d();
                        a5dVar.peer = w1.n1(vh7.E0(vh7Var.k));
                        a5dVar.id = vh7Var.i1();
                        a5dVar.message = str4;
                        a5dVar.transcribed = true;
                        if (iArr2 != null && iArr2.length >= 4) {
                            a5dVar.transcription_timestamps = new ArrayList<>();
                            for (int i12 = 0; i12 + 3 < iArr2.length; i12 += 4) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                tL_transcriptionTimestamp.offset = iArr2[i12];
                                tL_transcriptionTimestamp.time_ms = iArr2[i12 + 2];
                                a5dVar.transcription_timestamps.add(tL_transcriptionTimestamp);
                            }
                        }
                        if (a41.a) {
                            mk4.b("saving local transcription of msg_id=" + a5dVar.id + " on the server");
                        }
                        ConnectionsManager.getInstance(i11).sendRequest(a5dVar, new x3b(w1, a5dVar, (byte) 22));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cg(fj7 fj7Var, TLRPC.TL_error tL_error, TLObject tLObject, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 2;
        this.f = fj7Var;
        this.h = tL_error;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = chat;
    }

    public /* synthetic */ cg(aa9 aa9Var, TLObject tLObject, at7 at7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = aa9Var;
        this.e = tLObject;
        this.d = at7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public /* synthetic */ cg(qha qhaVar, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = qhaVar;
        this.f = arrayList;
        this.b = i;
        this.c = j;
        this.d = arrayList2;
        this.h = arrayList3;
    }

    public /* synthetic */ cg(Object obj, TLObject tLObject, Object obj2, Serializable serializable, int i, long j, byte b) {
        this.a = b;
        this.e = obj;
        this.f = tLObject;
        this.d = obj2;
        this.h = serializable;
        this.b = i;
        this.c = j;
    }

    public /* synthetic */ cg(Runnable runnable, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i, uab uabVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = tL_starGiftUnique;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = uabVar;
    }

    public /* synthetic */ cg(TLObject tLObject, int i, z71 z71Var, d01 d01Var, long j, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = z71Var;
        this.d = d01Var;
        this.c = j;
        this.h = tL_error;
    }
}
