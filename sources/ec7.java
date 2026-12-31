// default package

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ec7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ec7(j0b j0bVar, gg7 gg7Var, long j) {
        this.a = (byte) 18;
        this.d = j0bVar;
        this.b = gg7Var;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0522  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, jxb jxbVar) {
        Integer num;
        Integer num2;
        Integer num3;
        long j;
        long j2;
        byte b = 1;
        boolean z = false;
        switch (this.a) {
            case 0:
                gg7 gg7Var = (gg7) this.b;
                long j3 = this.c;
                dg7 dg7Var = (dg7) this.d;
                gg7Var.getClass();
                Integer num4 = null;
                if (tLObject instanceof zod) {
                    zod zodVar = (zod) tLObject;
                    if (zodVar.messages.isEmpty()) {
                        num3 = null;
                    } else {
                        if ((zodVar instanceof apd) && (zodVar.flags & 1) > 0) {
                            num4 = Integer.valueOf(zodVar.posts_between);
                        }
                        ArrayList arrayList = new ArrayList();
                        pm.h3(new a27(gg7Var, zodVar, (byte) 24));
                        bm6 bm6Var = new bm6();
                        bm6 bm6Var2 = new bm6();
                        for (int i = 0; i < zodVar.users.size(); i++) {
                            s8d s8dVar = zodVar.users.get(i);
                            bm6Var.k(s8dVar.id, s8dVar);
                        }
                        for (int i2 = 0; i2 < zodVar.chats.size(); i2++) {
                            iqb iqbVar = zodVar.chats.get(i2);
                            bm6Var2.k(iqbVar.id, iqbVar);
                        }
                        int size = zodVar.messages.size();
                        int i3 = -10000000;
                        int i4 = 0;
                        bm6 bm6Var3 = bm6Var;
                        while (i4 < size) {
                            cwc cwcVar = zodVar.messages.get(i4);
                            thc thcVar = new thc();
                            if (!cwcVar.entities.isEmpty()) {
                                thcVar.entities = cwcVar.entities;
                                thcVar.flags |= 128;
                            }
                            thcVar.peer_id = gg7Var.C1(j3);
                            thcVar.flags |= 256;
                            thcVar.date = gg7Var.getConnectionsManager().getCurrentTime();
                            int i5 = i3 - 1;
                            thcVar.id = i3;
                            thcVar.message = cwcVar.message;
                            mfc mfcVar = cwcVar.media;
                            if (mfcVar != null) {
                                thcVar.flags |= 512;
                            }
                            thcVar.media = mfcVar;
                            bm6 bm6Var4 = bm6Var3;
                            z77 z77Var = new z77(gg7Var.currentAccount, (fac) thcVar, bm6Var4, bm6Var2, true, true);
                            z77Var.R0 = cwcVar.random_id;
                            z77Var.S0 = cwcVar.title;
                            z77Var.T0 = cwcVar.url;
                            z77Var.U0 = cwcVar.recommended;
                            z77Var.V0 = cwcVar.photo;
                            z77Var.W0 = cwcVar.sponsor_info;
                            z77Var.X0 = cwcVar.additional_info;
                            z77Var.Y0 = cwcVar.button_text;
                            z77Var.b1 = cwcVar.can_report;
                            z77Var.Z0 = cwcVar.color;
                            z77Var.a1 = cwcVar.media;
                            z77Var.b6();
                            z77Var.C2 = new ArrayList();
                            z77Var.s0(true);
                            arrayList.add(z77Var);
                            i4++;
                            bm6Var3 = bm6Var4;
                            i3 = i5;
                        }
                        num3 = num4;
                        num4 = arrayList;
                    }
                    num2 = num3;
                    num = num4;
                } else {
                    num = null;
                    num2 = null;
                }
                pm.h3(new fd7((Object) gg7Var, (Object) num, j3, (Object) dg7Var, (Object) num2, (byte) 9));
                break;
            case 1:
                gg7 gg7Var2 = (gg7) this.b;
                long j4 = this.c;
                m6a m6aVar = (m6a) this.d;
                if (tLObject instanceof fid) {
                    fid fidVar = (fid) tLObject;
                    gg7Var2.h4(fidVar.chats, false);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < fidVar.chats.size(); i6++) {
                        iqb iqbVar2 = fidVar.chats.get(i6);
                        h4c o1 = gg7.o1(iqbVar2);
                        if (iqbVar2.id != j4 && gd2.R(iqbVar2)) {
                            arrayList2.add(o1);
                        }
                    }
                    pm.h3(new e20(m6aVar, arrayList2, (byte) 12));
                    break;
                }
                break;
            case 2:
                ((ConferenceCall) this.b).lambda$requestLastBlock$3(this.c, (Runnable) this.d, tLObject, jxbVar);
                break;
            case 3:
                gg7 gg7Var3 = (gg7) this.b;
                long j5 = this.c;
                vv5 vv5Var = (vv5) this.d;
                String str = LaunchActivity.I1;
                pm.h3(new dd7(tLObject, gg7Var3, j5, vv5Var));
                break;
            case 4:
                cw6 cw6Var = (cw6) this.b;
                long j6 = this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                if (jxbVar == null) {
                    pnd pndVar = (pnd) tLObject;
                    cw6.P1(pndVar.messages);
                    if (!pndVar.messages.isEmpty()) {
                        sq5.T(pndVar.messages);
                        cw6Var.n(pndVar.messages, pndVar.users, pndVar.chats, false, false);
                        cw6Var.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                        ArrayList<fac> arrayList4 = pndVar.messages;
                        if (!arrayList4.isEmpty()) {
                            cw6Var.getMessagesStorage().a.b(new ag6((Object) cw6Var, (Object) arrayList4, j6, (byte) 2));
                            break;
                        }
                    }
                }
                cw6Var.getMessagesStorage().k2(j6, arrayList3, false, -1, 0, false, null);
                break;
            case 5:
                gg7 gg7Var4 = (gg7) this.b;
                long j7 = this.c;
                iqb iqbVar3 = (iqb) this.d;
                if (tLObject != null) {
                    ynd yndVar = (ynd) tLObject;
                    if (!yndVar.dialogs.isEmpty() && !yndVar.chats.isEmpty()) {
                        evb evbVar = (evb) yndVar.dialogs.get(0);
                        gmd gmdVar = new gmd();
                        gmdVar.dialogs.addAll(yndVar.dialogs);
                        gmdVar.messages.addAll(yndVar.messages);
                        gmdVar.users.addAll(yndVar.users);
                        gmdVar.chats.addAll(yndVar.chats);
                        j = 0;
                        j2 = j7;
                        gg7Var4.Y3(gmdVar, null, null, evbVar.folder_id, 0, 1, gg7Var4.M4, false, false, false);
                        if (j2 != j) {
                            gg7Var4.getMessagesStorage().w1(j2);
                        }
                        gg7Var4.X0.e(iqbVar3.id);
                        break;
                    }
                }
                j = 0;
                j2 = j7;
                if (j2 != j) {
                }
                gg7Var4.X0.e(iqbVar3.id);
                break;
            case 6:
                gg7 gg7Var5 = (gg7) this.b;
                long j8 = this.c;
                bbe bbeVar = (bbe) this.d;
                if (tLObject != null) {
                    ond ondVar = (ond) tLObject;
                    bm6 bm6Var5 = new bm6();
                    bm6 bm6Var6 = new bm6();
                    bm6 bm6Var7 = new bm6();
                    SparseIntArray sparseIntArray = (SparseIntArray) bm6Var5.f(j8);
                    SparseIntArray sparseIntArray2 = (SparseIntArray) bm6Var6.f(j8);
                    SparseArray sparseArray = (SparseArray) bm6Var7.f(j8);
                    for (int i7 = 0; i7 < bbeVar.id.size() && i7 < ondVar.views.size(); i7++) {
                        shc shcVar = ondVar.views.get(i7);
                        if ((shcVar.flags & 1) != 0) {
                            if (sparseIntArray == null) {
                                sparseIntArray = new SparseIntArray();
                                bm6Var5.k(j8, sparseIntArray);
                            }
                            sparseIntArray.put(bbeVar.id.get(i7).intValue(), shcVar.views);
                        }
                        if ((shcVar.flags & 2) != 0) {
                            if (sparseIntArray2 == null) {
                                sparseIntArray2 = new SparseIntArray();
                                bm6Var6.k(j8, sparseIntArray2);
                            }
                            sparseIntArray2.put(bbeVar.id.get(i7).intValue(), shcVar.forwards);
                        }
                        if ((shcVar.flags & 4) != 0) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                                bm6Var7.k(j8, sparseArray);
                            }
                            sparseArray.put(bbeVar.id.get(i7).intValue(), shcVar.replies);
                        }
                    }
                    gg7Var5.getMessagesStorage().s1(ondVar.users, ondVar.chats, true, true);
                    gg7Var5.getMessagesStorage().g1(bm6Var5, bm6Var6, bm6Var7, false);
                    pm.h3(new t05((Object) gg7Var5, (Object) ondVar, (Object) bm6Var5, (Object) bm6Var6, (Object) bm6Var7, (byte) 27));
                    break;
                }
                break;
            case 7:
                gg7 gg7Var6 = (gg7) this.b;
                long j9 = this.c;
                efe efeVar = (efe) this.d;
                if (tLObject != null) {
                    gg7Var6.d4((g8d) tLObject, false);
                    lqb P0 = gg7Var6.P0(j9);
                    if (P0 != null) {
                        if (P0 instanceof lrb) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof mqb) {
                            P0.flags |= TLObject.FLAG_30;
                        }
                        P0.available_reactions = efeVar.available_reactions;
                        gg7Var6.getMessagesStorage().U1(P0, false);
                    }
                    pm.h3(new ce7(gg7Var6, j9, (byte) 17));
                    break;
                }
                break;
            case 8:
                gg7 gg7Var7 = (gg7) this.b;
                y2e y2eVar = (y2e) this.d;
                long j10 = this.c;
                if (jxbVar != null) {
                    pm.h3(new ft6(gg7Var7, jxbVar, y2eVar, b));
                    break;
                } else if (tLObject instanceof lnd) {
                    lnd lndVar = (lnd) tLObject;
                    gg7Var7.d4(lndVar.updates, false);
                    pm.h3(new bf2((Object) gg7Var7, (Object) lndVar, j10, (byte) 4));
                    break;
                }
                break;
            case 9:
                gg7 gg7Var8 = (gg7) this.b;
                i87 i87Var = (i87) this.d;
                long j11 = this.c;
                if (tLObject instanceof pxb) {
                    gg7Var8.V4 = (pxb) tLObject;
                    pm.i3(new a27(gg7Var8, i87Var, (byte) 25), Math.max(0L, 0 - (System.currentTimeMillis() - j11)));
                    break;
                } else {
                    gg7Var8.U4 = false;
                    break;
                }
            case 10:
                pm.h3(new fd7(this.b, (Object) jxbVar, (Object) tLObject, this.c, this.d, (byte) 11));
                break;
            case 11:
                pm.h3(new dd7(this.b, (Object) tLObject, this.c, this.d, (byte) 18));
                break;
            case 12:
                gg7 gg7Var9 = (gg7) this.b;
                h4c h4cVar = (h4c) this.d;
                long j12 = this.c;
                pnd pndVar2 = (pnd) tLObject;
                if (pndVar2 != null) {
                    int i8 = pndVar2.count;
                    if (i8 == 0) {
                        i8 = pndVar2.messages.size();
                    }
                    int i9 = i8;
                    wi7 messagesStorage = gg7Var9.getMessagesStorage();
                    messagesStorage.a.b(new mh7(messagesStorage, 0L, -h4cVar.channel_id, i9, (byte) 1));
                }
                if (j12 != 0) {
                    gg7Var9.getMessagesStorage().w1(j12);
                    break;
                }
                break;
            case 13:
                gg7 gg7Var10 = (gg7) this.b;
                qub qubVar = (qub) this.d;
                long j13 = this.c;
                if (tLObject != null) {
                    pnd pndVar3 = (pnd) tLObject;
                    gg7Var10.u4(pndVar3.messages, qubVar.id);
                    if (pndVar3.messages.isEmpty()) {
                        pm.h3(new pe7(gg7Var10, qubVar, false ? 1 : 0));
                    } else {
                        if (n21.a) {
                            qe4.b("checkLastDialogMessage for " + qubVar.id + " has message");
                        }
                        gmd gmdVar2 = new gmd();
                        fac facVar = pndVar3.messages.get(0);
                        evb evbVar2 = new evb();
                        evbVar2.flags = qubVar.flags;
                        evbVar2.top_message = facVar.id;
                        evbVar2.last_message_date = facVar.date;
                        evbVar2.notify_settings = qubVar.notify_settings;
                        evbVar2.pts = qubVar.pts;
                        evbVar2.unread_count = qubVar.unread_count;
                        evbVar2.unread_mark = qubVar.unread_mark;
                        evbVar2.unread_mentions_count = qubVar.unread_mentions_count;
                        evbVar2.unread_reactions_count = qubVar.unread_reactions_count;
                        evbVar2.unread_poll_votes_count = qubVar.unread_poll_votes_count;
                        evbVar2.read_inbox_max_id = qubVar.read_inbox_max_id;
                        evbVar2.read_outbox_max_id = qubVar.read_outbox_max_id;
                        evbVar2.pinned = qubVar.pinned;
                        evbVar2.pinnedNum = qubVar.pinnedNum;
                        evbVar2.folder_id = qubVar.folder_id;
                        evbVar2.spam = gg7Var10.v2(qubVar.id);
                        long j14 = qubVar.id;
                        evbVar2.id = j14;
                        facVar.dialog_id = j14;
                        gmdVar2.users.addAll(pndVar3.users);
                        gmdVar2.chats.addAll(pndVar3.chats);
                        gmdVar2.dialogs.add(evbVar2);
                        gmdVar2.messages.addAll(pndVar3.messages);
                        gmdVar2.count = 1;
                        Utilities.d.b(new kd7((Object) gg7Var10, z, (Object) gmdVar2, (byte) (false ? 1 : 0)));
                        gg7Var10.getMessagesStorage().p1(pndVar3.messages, true, true, false, gg7Var10.getDownloadController().l(), true, 0, 0L);
                    }
                }
                if (j13 != 0) {
                    gg7Var10.getMessagesStorage().w1(j13);
                }
                pm.h3(new pe7(gg7Var10, qubVar, b));
                break;
            case 14:
                final b89 b89Var = (b89) this.b;
                long j15 = this.c;
                iqb iqbVar4 = (iqb) this.d;
                int i10 = b89Var.f;
                if (tLObject instanceof Vector) {
                    final ArrayList arrayList5 = new ArrayList();
                    final ArrayList arrayList6 = new ArrayList();
                    ArrayList<T> arrayList7 = ((Vector) tLObject).objects;
                    int size2 = arrayList7.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj = arrayList7.get(i11);
                        i11++;
                        if (obj instanceof Long) {
                            Long l = (Long) obj;
                            if (j15 != l.longValue()) {
                                arrayList5.add(l);
                                arrayList6.add(0);
                            }
                        } else if (obj instanceof zqc) {
                            zqc zqcVar = (zqc) obj;
                            long j16 = zqcVar.user_id;
                            int i12 = zqcVar.date;
                            if (j15 != j16) {
                                arrayList5.add(Long.valueOf(j16));
                                arrayList6.add(Integer.valueOf(i12));
                            }
                        }
                    }
                    arrayList5.add(Long.valueOf(j15));
                    arrayList6.add(0);
                    final ArrayList arrayList8 = new ArrayList();
                    final e49 e49Var = new e49(b89Var, arrayList8, (byte) 15);
                    if (gd2.T(iqbVar4)) {
                        w2e w2eVar = new w2e();
                        w2eVar.limit = gg7.w1(i10).r4.f1.f();
                        w2eVar.offset = 0;
                        w2eVar.filter = new dqb((byte) 3);
                        w2eVar.channel = gg7.w1(i10).j1(iqbVar4.id);
                        final byte b2 = 0;
                        ConnectionsManager.getInstance(i10).sendRequest(w2eVar, new RequestDelegate() { // from class: y79
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, jxb jxbVar2) {
                                switch (b2) {
                                    case 0:
                                        final byte b3 = 1;
                                        final b89 b89Var2 = b89Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final e49 e49Var2 = e49Var;
                                        pm.h3(new Runnable() { // from class: z79
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b4 = b3;
                                                e49 e49Var3 = e49Var2;
                                                ArrayList arrayList12 = arrayList11;
                                                ArrayList arrayList13 = arrayList10;
                                                ArrayList arrayList14 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                b89 b89Var3 = b89Var2;
                                                switch (b4) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            qld qldVar = (qld) tLObject3;
                                                            for (int i13 = 0; i13 < qldVar.users.size(); i13++) {
                                                                s8d s8dVar2 = qldVar.users.get(i13);
                                                                gg7.w1(b89Var3.f).n4(s8dVar2, false, false);
                                                                int indexOf = arrayList14.indexOf(Long.valueOf(s8dVar2.id));
                                                                if (!s8dVar2.self && indexOf >= 0) {
                                                                    arrayList13.add(new a89(((Integer) arrayList12.get(indexOf)).intValue(), s8dVar2));
                                                                }
                                                            }
                                                        }
                                                        e49Var3.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            ihd ihdVar = (ihd) tLObject3;
                                                            for (int i14 = 0; i14 < ihdVar.users.size(); i14++) {
                                                                s8d s8dVar3 = ihdVar.users.get(i14);
                                                                gg7.w1(b89Var3.f).n4(s8dVar3, false, false);
                                                                int indexOf2 = arrayList14.indexOf(Long.valueOf(s8dVar3.id));
                                                                if (!s8dVar3.self && indexOf2 >= 0) {
                                                                    arrayList13.add(new a89(((Integer) arrayList12.get(indexOf2)).intValue(), s8dVar3));
                                                                }
                                                            }
                                                        }
                                                        e49Var3.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 0;
                                        final b89 b89Var3 = b89Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final e49 e49Var3 = e49Var;
                                        pm.h3(new Runnable() { // from class: z79
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                e49 e49Var32 = e49Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                b89 b89Var32 = b89Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            qld qldVar = (qld) tLObject3;
                                                            for (int i13 = 0; i13 < qldVar.users.size(); i13++) {
                                                                s8d s8dVar2 = qldVar.users.get(i13);
                                                                gg7.w1(b89Var32.f).n4(s8dVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(s8dVar2.id));
                                                                if (!s8dVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new a89(((Integer) arrayList122.get(indexOf)).intValue(), s8dVar2));
                                                                }
                                                            }
                                                        }
                                                        e49Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            ihd ihdVar = (ihd) tLObject3;
                                                            for (int i14 = 0; i14 < ihdVar.users.size(); i14++) {
                                                                s8d s8dVar3 = ihdVar.users.get(i14);
                                                                gg7.w1(b89Var32.f).n4(s8dVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(s8dVar3.id));
                                                                if (!s8dVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new a89(((Integer) arrayList122.get(indexOf2)).intValue(), s8dVar3));
                                                                }
                                                            }
                                                        }
                                                        e49Var32.run();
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
                        pae paeVar = new pae();
                        paeVar.chat_id = iqbVar4.id;
                        final byte b3 = 1;
                        ConnectionsManager.getInstance(i10).sendRequest(paeVar, new RequestDelegate() { // from class: y79
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, jxb jxbVar2) {
                                switch (b3) {
                                    case 0:
                                        final byte b32 = 1;
                                        final b89 b89Var2 = b89Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final e49 e49Var2 = e49Var;
                                        pm.h3(new Runnable() { // from class: z79
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b32;
                                                e49 e49Var32 = e49Var2;
                                                ArrayList arrayList122 = arrayList11;
                                                ArrayList arrayList132 = arrayList10;
                                                ArrayList arrayList142 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                b89 b89Var32 = b89Var2;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            qld qldVar = (qld) tLObject3;
                                                            for (int i13 = 0; i13 < qldVar.users.size(); i13++) {
                                                                s8d s8dVar2 = qldVar.users.get(i13);
                                                                gg7.w1(b89Var32.f).n4(s8dVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(s8dVar2.id));
                                                                if (!s8dVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new a89(((Integer) arrayList122.get(indexOf)).intValue(), s8dVar2));
                                                                }
                                                            }
                                                        }
                                                        e49Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            ihd ihdVar = (ihd) tLObject3;
                                                            for (int i14 = 0; i14 < ihdVar.users.size(); i14++) {
                                                                s8d s8dVar3 = ihdVar.users.get(i14);
                                                                gg7.w1(b89Var32.f).n4(s8dVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(s8dVar3.id));
                                                                if (!s8dVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new a89(((Integer) arrayList122.get(indexOf2)).intValue(), s8dVar3));
                                                                }
                                                            }
                                                        }
                                                        e49Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 0;
                                        final b89 b89Var3 = b89Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final e49 e49Var3 = e49Var;
                                        pm.h3(new Runnable() { // from class: z79
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                e49 e49Var32 = e49Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                b89 b89Var32 = b89Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            qld qldVar = (qld) tLObject3;
                                                            for (int i13 = 0; i13 < qldVar.users.size(); i13++) {
                                                                s8d s8dVar2 = qldVar.users.get(i13);
                                                                gg7.w1(b89Var32.f).n4(s8dVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(s8dVar2.id));
                                                                if (!s8dVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new a89(((Integer) arrayList122.get(indexOf)).intValue(), s8dVar2));
                                                                }
                                                            }
                                                        }
                                                        e49Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            ihd ihdVar = (ihd) tLObject3;
                                                            for (int i14 = 0; i14 < ihdVar.users.size(); i14++) {
                                                                s8d s8dVar3 = ihdVar.users.get(i14);
                                                                gg7.w1(b89Var32.f).n4(s8dVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(s8dVar3.id));
                                                                if (!s8dVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new a89(((Integer) arrayList122.get(indexOf2)).intValue(), s8dVar3));
                                                                }
                                                            }
                                                        }
                                                        e49Var32.run();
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
            case 15:
                iu9 iu9Var = (iu9) this.b;
                int[] iArr = (int[]) this.d;
                long j17 = this.c;
                int i13 = iu9Var.e;
                if (tLObject instanceof gsd) {
                    gsd gsdVar = (gsd) tLObject;
                    gg7.w1(i13).o4(gsdVar.users, false);
                    gg7.w1(i13).h4(gsdVar.chats, false);
                    if (iu9Var.S != null) {
                        zhf.h(i13).e();
                        ArrayList arrayList9 = new ArrayList();
                        for (int i14 : iArr) {
                            ArrayList<xyb> arrayList10 = gsdVar.participants;
                            int size3 = arrayList10.size();
                            int i15 = 0;
                            while (true) {
                                if (i15 < size3) {
                                    xyb xybVar = arrayList10.get(i15);
                                    i15++;
                                    xyb xybVar2 = xybVar;
                                    if (xybVar2.source == i14) {
                                        arrayList9.add(new VoIPService.RequestedParticipant(xybVar2, i14));
                                    }
                                }
                            }
                        }
                        iu9Var.S.onMediaDescriptionAvailable(j17, (VoIPService.RequestedParticipant[]) arrayList9.toArray(new VoIPService.RequestedParticipant[0]));
                        break;
                    }
                }
                break;
            case 16:
                pm.h3(new fd7(this.b, this.d, (Object) tLObject, this.c, (Object) jxbVar, (byte) 16));
                break;
            case 17:
                pm.h3(new a69(this.b, (Object) tLObject, this.c, this.d, (byte) 9));
                break;
            case 18:
                j0b j0bVar = (j0b) this.d;
                gg7 gg7Var11 = (gg7) this.b;
                long j18 = this.c;
                j0bVar.getClass();
                pm.h3(new fd7(j0bVar, tLObject, gg7Var11, jxbVar, j18));
                break;
            case 19:
                r5f r5fVar = (r5f) this.b;
                long j19 = this.c;
                r6f r6fVar = (r6f) this.d;
                r5fVar.getClass();
                pm.h3(new a69((Object) r5fVar, (Object) tLObject, j19, (Object) r6fVar, (byte) 16));
                break;
            case 20:
                pm.h3(new fd7(this.b, this.d, (Object) tLObject, (Object) jxbVar, this.c, (byte) 24));
                break;
            default:
                pm.h3(new fd7(this.b, this.d, (Object) tLObject, (Object) jxbVar, this.c, (byte) 23));
                break;
        }
    }

    public /* synthetic */ ec7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ ec7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
