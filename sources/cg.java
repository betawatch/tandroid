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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ cg(int i, long j, d01 d01Var, c1c c1cVar, bqd bqdVar, Context context) {
        this.a = (byte) 1;
        this.b = i;
        this.e = context;
        this.c = j;
        this.f = c1cVar;
        this.d = d01Var;
        this.h = bqdVar;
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
                y71 y71Var = (y71) this.f;
                d01 d01Var = (d01) this.d;
                long j2 = this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.h;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    wp7.w1(i).q4(updates.users, false);
                    wp7.w1(i).j4(updates.chats, false);
                    ArrayList z0 = wp7.z0(updates, xac.class);
                    int size = z0.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = z0.get(i2);
                        i2++;
                        groupCall = ((xac) obj).call;
                    }
                    Utilities.d.b(new ig(i, updates, (byte) 0));
                    if (groupCall != null && LaunchActivity.N1 != null) {
                        d01Var.dismiss();
                        xoa.B(i).q0(voa.a(j2, groupCall.invite_link));
                        e T = LaunchActivity.T();
                        if (T != null) {
                            if (T instanceof qx1) {
                                qx1 qx1Var = (qx1) T;
                                if (qx1Var.a() == j2 && qx1Var.k4 == 0) {
                                }
                            }
                            T.presentFragment(qx1.ra(j2));
                            break;
                        }
                    } else {
                        y71Var.setLoading(false);
                        break;
                    }
                } else if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    wp7.w1(i).q4(groupcall.users, false);
                    wp7.w1(i).j4(groupcall.chats, false);
                    if (LaunchActivity.N1 == null) {
                        y71Var.setLoading(false);
                        break;
                    } else {
                        TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                        TLRPC.GroupCall groupCall2 = groupcall.call;
                        tL_inputGroupCall.id = groupCall2.id;
                        tL_inputGroupCall.access_hash = groupCall2.access_hash;
                        d01Var.dismiss();
                        wpe.g(LaunchActivity.N1, i, tL_inputGroupCall, false, groupcall.call, null);
                        xoa.B(i).q0(voa.a(j2, groupcall.call.invite_link));
                        break;
                    }
                } else if (tL_error != null) {
                    g09.v(d01Var.H, null, tL_error, false);
                    break;
                }
                break;
            case 1:
                int i3 = this.b;
                Context context = (Context) this.e;
                long j3 = this.c;
                c1c c1cVar = (c1c) this.f;
                bw0.g(i3).f(context, j3, c1cVar.bot_id, new zi1(i3, j3, (d01) this.d, c1cVar, (bqd) this.h, context));
                break;
            case 2:
                final ri7 ri7Var = (ri7) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.h;
                TLObject tLObject2 = (TLObject) this.e;
                long j4 = this.c;
                final int i4 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.d;
                Integer num3 = 0;
                if (tL_error2 != null || !(tLObject2 instanceof Vector)) {
                    ri7Var.b();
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
                        if (obj2 instanceof c6c) {
                            c6c c6cVar = (c6c) obj2;
                            int i6 = c6cVar.date;
                            num = num3;
                            long j6 = c6cVar.user_id;
                            Long valueOf = Long.valueOf(j6);
                            if (j4 != j6) {
                                wp7.w1(i4).b2(valueOf);
                                arrayList4.add(new Pair(valueOf, Integer.valueOf(i6)));
                                arrayList2.add(valueOf);
                            }
                        } else {
                            num = num3;
                            if (obj2 instanceof Long) {
                                Long l = (Long) obj2;
                                if (j4 != l.longValue()) {
                                    if (l.longValue() > j5) {
                                        wp7.w1(i4).b2(l);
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
                                        wp7.w1(i4).O0(Long.valueOf(-l.longValue()));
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
                            ri7Var.a.add((Long) pair.first);
                            ri7Var.b.add((Integer) pair.second);
                            ri7Var.c.add((TLObject) hashMap.get(pair.first));
                        }
                        ri7Var.b();
                        break;
                    } else if (xg2.T(chat2)) {
                        oxc oxcVar = new oxc();
                        oxcVar.limit = wp7.w1(i4).r4.d1.f();
                        oxcVar.offset = 0;
                        oxcVar.filter = new TLRPC.TL_channelParticipantsRecent();
                        oxcVar.channel = wp7.w1(i4).j1(chat2.id);
                        final byte b = 0;
                        ConnectionsManager.getInstance(i4).sendRequest(oxcVar, new RequestDelegate() { // from class: oi7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (b) {
                                    case 0:
                                        final byte b2 = 0;
                                        final ri7 ri7Var2 = ri7Var;
                                        final int i8 = i4;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList5 = arrayList4;
                                        an.h3(new Runnable() { // from class: pi7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b3 = b2;
                                                int i9 = 0;
                                                ArrayList arrayList6 = arrayList5;
                                                HashMap hashMap3 = hashMap2;
                                                int i10 = i8;
                                                TLObject tLObject4 = tLObject3;
                                                ri7 ri7Var3 = ri7Var2;
                                                switch (b3) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            hhc hhcVar = (hhc) tLObject4;
                                                            for (int i11 = 0; i11 < hhcVar.users.size(); i11++) {
                                                                TLRPC.User user = hhcVar.users.get(i11);
                                                                wp7.w1(i10).p4(user, false, false);
                                                                hashMap3.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i9 < arrayList6.size()) {
                                                                Pair pair2 = (Pair) arrayList6.get(i9);
                                                                ri7Var3.a.add((Long) pair2.first);
                                                                ri7Var3.b.add((Integer) pair2.second);
                                                                ri7Var3.c.add((TLObject) hashMap3.get(pair2.first));
                                                                i9++;
                                                            }
                                                        }
                                                        ri7Var3.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            tjc tjcVar = (tjc) tLObject4;
                                                            for (int i12 = 0; i12 < tjcVar.users.size(); i12++) {
                                                                TLRPC.User user2 = tjcVar.users.get(i12);
                                                                wp7.w1(i10).p4(user2, false, false);
                                                                hashMap3.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i9 < arrayList6.size()) {
                                                                Pair pair3 = (Pair) arrayList6.get(i9);
                                                                ri7Var3.a.add((Long) pair3.first);
                                                                ri7Var3.b.add((Integer) pair3.second);
                                                                ri7Var3.c.add((TLObject) hashMap3.get(pair3.first));
                                                                i9++;
                                                            }
                                                        }
                                                        ri7Var3.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 1;
                                        final ri7 ri7Var3 = ri7Var;
                                        final int i9 = i4;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList6 = arrayList4;
                                        an.h3(new Runnable() { // from class: pi7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i92 = 0;
                                                ArrayList arrayList62 = arrayList6;
                                                HashMap hashMap32 = hashMap3;
                                                int i10 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                ri7 ri7Var32 = ri7Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            hhc hhcVar = (hhc) tLObject4;
                                                            for (int i11 = 0; i11 < hhcVar.users.size(); i11++) {
                                                                TLRPC.User user = hhcVar.users.get(i11);
                                                                wp7.w1(i10).p4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair2 = (Pair) arrayList62.get(i92);
                                                                ri7Var32.a.add((Long) pair2.first);
                                                                ri7Var32.b.add((Integer) pair2.second);
                                                                ri7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i92++;
                                                            }
                                                        }
                                                        ri7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            tjc tjcVar = (tjc) tLObject4;
                                                            for (int i12 = 0; i12 < tjcVar.users.size(); i12++) {
                                                                TLRPC.User user2 = tjcVar.users.get(i12);
                                                                wp7.w1(i10).p4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair3 = (Pair) arrayList62.get(i92);
                                                                ri7Var32.a.add((Long) pair3.first);
                                                                ri7Var32.b.add((Integer) pair3.second);
                                                                ri7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i92++;
                                                            }
                                                        }
                                                        ri7Var32.b();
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
                        k5d k5dVar = new k5d();
                        k5dVar.chat_id = chat2.id;
                        final byte b2 = 1;
                        ConnectionsManager.getInstance(i4).sendRequest(k5dVar, new RequestDelegate() { // from class: oi7
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject3, TLRPC.TL_error tL_error3) {
                                switch (b2) {
                                    case 0:
                                        final byte b22 = 0;
                                        final ri7 ri7Var2 = ri7Var;
                                        final int i8 = i4;
                                        final HashMap hashMap2 = hashMap;
                                        final ArrayList arrayList5 = arrayList4;
                                        an.h3(new Runnable() { // from class: pi7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b22;
                                                int i92 = 0;
                                                ArrayList arrayList62 = arrayList5;
                                                HashMap hashMap32 = hashMap2;
                                                int i10 = i8;
                                                TLObject tLObject4 = tLObject3;
                                                ri7 ri7Var32 = ri7Var2;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            hhc hhcVar = (hhc) tLObject4;
                                                            for (int i11 = 0; i11 < hhcVar.users.size(); i11++) {
                                                                TLRPC.User user = hhcVar.users.get(i11);
                                                                wp7.w1(i10).p4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair2 = (Pair) arrayList62.get(i92);
                                                                ri7Var32.a.add((Long) pair2.first);
                                                                ri7Var32.b.add((Integer) pair2.second);
                                                                ri7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i92++;
                                                            }
                                                        }
                                                        ri7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            tjc tjcVar = (tjc) tLObject4;
                                                            for (int i12 = 0; i12 < tjcVar.users.size(); i12++) {
                                                                TLRPC.User user2 = tjcVar.users.get(i12);
                                                                wp7.w1(i10).p4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair3 = (Pair) arrayList62.get(i92);
                                                                ri7Var32.a.add((Long) pair3.first);
                                                                ri7Var32.b.add((Integer) pair3.second);
                                                                ri7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i92++;
                                                            }
                                                        }
                                                        ri7Var32.b();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b3 = 1;
                                        final ri7 ri7Var3 = ri7Var;
                                        final int i9 = i4;
                                        final HashMap hashMap3 = hashMap;
                                        final ArrayList arrayList6 = arrayList4;
                                        an.h3(new Runnable() { // from class: pi7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b32 = b3;
                                                int i92 = 0;
                                                ArrayList arrayList62 = arrayList6;
                                                HashMap hashMap32 = hashMap3;
                                                int i10 = i9;
                                                TLObject tLObject4 = tLObject3;
                                                ri7 ri7Var32 = ri7Var3;
                                                switch (b32) {
                                                    case 0:
                                                        if (tLObject4 != null) {
                                                            hhc hhcVar = (hhc) tLObject4;
                                                            for (int i11 = 0; i11 < hhcVar.users.size(); i11++) {
                                                                TLRPC.User user = hhcVar.users.get(i11);
                                                                wp7.w1(i10).p4(user, false, false);
                                                                hashMap32.put(Long.valueOf(user.id), user);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair2 = (Pair) arrayList62.get(i92);
                                                                ri7Var32.a.add((Long) pair2.first);
                                                                ri7Var32.b.add((Integer) pair2.second);
                                                                ri7Var32.c.add((TLObject) hashMap32.get(pair2.first));
                                                                i92++;
                                                            }
                                                        }
                                                        ri7Var32.b();
                                                        break;
                                                    default:
                                                        if (tLObject4 != null) {
                                                            tjc tjcVar = (tjc) tLObject4;
                                                            for (int i12 = 0; i12 < tjcVar.users.size(); i12++) {
                                                                TLRPC.User user2 = tjcVar.users.get(i12);
                                                                wp7.w1(i10).p4(user2, false, false);
                                                                hashMap32.put(Long.valueOf(user2.id), user2);
                                                            }
                                                            while (i92 < arrayList62.size()) {
                                                                Pair pair3 = (Pair) arrayList62.get(i92);
                                                                ri7Var32.a.add((Long) pair3.first);
                                                                ri7Var32.b.add((Integer) pair3.second);
                                                                ri7Var32.c.add((TLObject) hashMap32.get(pair3.first));
                                                                i92++;
                                                            }
                                                        }
                                                        ri7Var32.b();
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
                v9b v9bVar = (v9b) this.h;
                runnable.run();
                w88.x(tL_starGiftUnique, j7 != 0 ? oo6.a0(null, null, 2131749521, str, cm3.r(i8, j7)) : oo6.a0(null, null, 2131749522, str), v9bVar);
                break;
            case 4:
                n9b n9bVar = (n9b) this.e;
                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) this.f;
                Boolean bool = (Boolean) this.d;
                String str2 = (String) this.h;
                int i9 = this.b;
                long j8 = this.c;
                n9bVar.run();
                w88.x(tL_starGiftUnique2, oo6.a0(null, null, bool.booleanValue() ? 2131749379 : 2131749380, str2), null);
                String str3 = tL_starGiftUnique2.slug;
                if (!TextUtils.isEmpty(str3)) {
                    an.i3(new sy1(i9, 0, j8, str3, true), w88.b[0]);
                    break;
                }
                break;
            case 5:
                ((b99) this.f).c((TLObject) this.e, (ms7) this.d, this.c, this.b, (ArrayList) this.h);
                break;
            case 6:
                ((vja) this.e).j((ArrayList) this.f, Integer.valueOf(this.b), Long.valueOf(this.c), (ArrayList) this.d, (ArrayList) this.h);
                break;
            default:
                hh7 hh7Var = (hh7) this.e;
                TLRPC.Message message = (TLRPC.Message) this.f;
                String str4 = (String) this.d;
                int[] iArr = (int[]) this.h;
                int i10 = this.b;
                long j9 = this.c;
                HashMap hashMap2 = j5e.R;
                if (hashMap2 != null) {
                    hashMap2.remove(Integer.valueOf(j5e.v(hh7Var)));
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
                j5e.u(hh7Var);
                ms7 b0 = ms7.b0(i10);
                b0.a.b(new k10((Object) b0, hh7Var.i1(), j9, (Object) message, (Object) str4, (byte) 6));
                q28 f = q28.f(i10);
                Boolean bool2 = Boolean.TRUE;
                f.k(q28.C1, hh7Var, null, null, bool2, bool2);
                int[] iArr2 = message.voiceTranscriptionWords;
                TLRPC.Message message2 = hh7Var.k;
                if (!TextUtils.isEmpty(str4) && message2 != null && !message2.transcribed && TextUtils.isEmpty(message2.message) && !hh7Var.r1 && hh7.d5(hh7Var.k)) {
                    int i11 = hh7Var.K1;
                    wp7 w1 = wp7.w1(i11);
                    TLRPC.Peer peer = message2.peer_id;
                    if (peer != null) {
                        long j10 = peer.channel_id;
                        if (j10 != 0) {
                            chat = w1.O0(Long.valueOf(j10));
                        }
                    }
                    if (hh7Var.u(chat)) {
                        s3d s3dVar = new s3d();
                        s3dVar.peer = w1.n1(hh7.E0(hh7Var.k));
                        s3dVar.id = hh7Var.i1();
                        s3dVar.message = str4;
                        s3dVar.transcribed = true;
                        if (iArr2 != null && iArr2.length >= 4) {
                            s3dVar.transcription_timestamps = new ArrayList<>();
                            for (int i12 = 0; i12 + 3 < iArr2.length; i12 += 4) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                tL_transcriptionTimestamp.offset = iArr2[i12];
                                tL_transcriptionTimestamp.time_ms = iArr2[i12 + 2];
                                s3dVar.transcription_timestamps.add(tL_transcriptionTimestamp);
                            }
                        }
                        if (z31.a) {
                            lk4.b("saving local transcription of msg_id=" + s3dVar.id + " on the server");
                        }
                        ConnectionsManager.getInstance(i11).sendRequest(s3dVar, new z2b(w1, s3dVar, (byte) 21));
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cg(ri7 ri7Var, TLRPC.TL_error tL_error, TLObject tLObject, long j, int i, TLRPC.Chat chat) {
        this.a = (byte) 2;
        this.f = ri7Var;
        this.h = tL_error;
        this.e = tLObject;
        this.c = j;
        this.b = i;
        this.d = chat;
    }

    public /* synthetic */ cg(b99 b99Var, TLObject tLObject, ms7 ms7Var, long j, int i, ArrayList arrayList) {
        this.a = (byte) 5;
        this.f = b99Var;
        this.e = tLObject;
        this.d = ms7Var;
        this.c = j;
        this.b = i;
        this.h = arrayList;
    }

    public /* synthetic */ cg(vja vjaVar, ArrayList arrayList, int i, long j, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 6;
        this.e = vjaVar;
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

    public /* synthetic */ cg(Runnable runnable, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, String str, int i, v9b v9bVar) {
        this.a = (byte) 3;
        this.e = runnable;
        this.f = tL_starGiftUnique;
        this.c = j;
        this.d = str;
        this.b = i;
        this.h = v9bVar;
    }

    public /* synthetic */ cg(TLObject tLObject, int i, y71 y71Var, d01 d01Var, long j, TLRPC.TL_error tL_error) {
        this.a = (byte) 0;
        this.e = tLObject;
        this.b = i;
        this.f = y71Var;
        this.d = d01Var;
        this.c = j;
        this.h = tL_error;
    }
}
