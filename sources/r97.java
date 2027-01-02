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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class r97 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r97(lva lvaVar, rd7 rd7Var, long j) {
        this.a = (byte) 18;
        this.d = lvaVar;
        this.b = rd7Var;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0520  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, bvb bvbVar) {
        Integer num;
        Integer num2;
        Integer num3;
        long j;
        long j2;
        byte b = 1;
        boolean z = false;
        switch (this.a) {
            case 0:
                rd7 rd7Var = (rd7) this.b;
                long j3 = this.c;
                od7 od7Var = (od7) this.d;
                rd7Var.getClass();
                Integer num4 = null;
                if (tLObject instanceof fpd) {
                    fpd fpdVar = (fpd) tLObject;
                    if (fpdVar.messages.isEmpty()) {
                        num3 = null;
                    } else {
                        if ((fpdVar instanceof gpd) && (fpdVar.flags & 1) > 0) {
                            num4 = Integer.valueOf(fpdVar.posts_between);
                        }
                        ArrayList arrayList = new ArrayList();
                        pm.h3(new tz6(rd7Var, fpdVar, (byte) 24));
                        xj6 xj6Var = new xj6();
                        xj6 xj6Var2 = new xj6();
                        for (int i = 0; i < fpdVar.users.size(); i++) {
                            w8d w8dVar = fpdVar.users.get(i);
                            xj6Var.k(w8dVar.id, w8dVar);
                        }
                        for (int i2 = 0; i2 < fpdVar.chats.size(); i2++) {
                            jlb jlbVar = fpdVar.chats.get(i2);
                            xj6Var2.k(jlbVar.id, jlbVar);
                        }
                        int size = fpdVar.messages.size();
                        int i3 = -10000000;
                        int i4 = 0;
                        xj6 xj6Var3 = xj6Var;
                        while (i4 < size) {
                            zvc zvcVar = fpdVar.messages.get(i4);
                            lgc lgcVar = new lgc();
                            if (!zvcVar.entities.isEmpty()) {
                                lgcVar.entities = zvcVar.entities;
                                lgcVar.flags |= 128;
                            }
                            lgcVar.peer_id = rd7Var.C1(j3);
                            lgcVar.flags |= 256;
                            lgcVar.date = rd7Var.getConnectionsManager().getCurrentTime();
                            int i5 = i3 - 1;
                            lgcVar.id = i3;
                            lgcVar.message = zvcVar.message;
                            fec fecVar = zvcVar.media;
                            if (fecVar != null) {
                                lgcVar.flags |= 512;
                            }
                            lgcVar.media = fecVar;
                            xj6 xj6Var4 = xj6Var3;
                            n57 n57Var = new n57(rd7Var.currentAccount, (a9c) lgcVar, xj6Var4, xj6Var2, true, true);
                            n57Var.R0 = zvcVar.random_id;
                            n57Var.S0 = zvcVar.title;
                            n57Var.T0 = zvcVar.url;
                            n57Var.U0 = zvcVar.recommended;
                            n57Var.V0 = zvcVar.photo;
                            n57Var.W0 = zvcVar.sponsor_info;
                            n57Var.X0 = zvcVar.additional_info;
                            n57Var.Y0 = zvcVar.button_text;
                            n57Var.b1 = zvcVar.can_report;
                            n57Var.Z0 = zvcVar.color;
                            n57Var.a1 = zvcVar.media;
                            n57Var.b6();
                            n57Var.C2 = new ArrayList();
                            n57Var.s0(true);
                            arrayList.add(n57Var);
                            i4++;
                            xj6Var3 = xj6Var4;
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
                pm.h3(new sa7((Object) rd7Var, (Object) num, j3, (Object) od7Var, (Object) num2, (byte) 9));
                break;
            case 1:
                rd7 rd7Var2 = (rd7) this.b;
                long j4 = this.c;
                b2a b2aVar = (b2a) this.d;
                if (tLObject instanceof jid) {
                    jid jidVar = (jid) tLObject;
                    rd7Var2.h4(jidVar.chats, false);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < jidVar.chats.size(); i6++) {
                        jlb jlbVar2 = jidVar.chats.get(i6);
                        r2c o1 = rd7.o1(jlbVar2);
                        if (jlbVar2.id != j4 && lc2.R(jlbVar2)) {
                            arrayList2.add(o1);
                        }
                    }
                    pm.h3(new d20(b2aVar, arrayList2, (byte) 12));
                    break;
                }
                break;
            case 2:
                ((ConferenceCall) this.b).lambda$requestLastBlock$3(this.c, (Runnable) this.d, tLObject, bvbVar);
                break;
            case 3:
                rd7 rd7Var3 = (rd7) this.b;
                long j5 = this.c;
                vt5 vt5Var = (vt5) this.d;
                String str = LaunchActivity.I1;
                pm.h3(new qa7(tLObject, rd7Var3, j5, vt5Var));
                break;
            case 4:
                ut6 ut6Var = (ut6) this.b;
                long j6 = this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                if (bvbVar == null) {
                    und undVar = (und) tLObject;
                    ut6.P1(undVar.messages);
                    if (!undVar.messages.isEmpty()) {
                        uo5.T(undVar.messages);
                        ut6Var.n(undVar.messages, undVar.users, undVar.chats, false, false);
                        ut6Var.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                        ArrayList<a9c> arrayList4 = undVar.messages;
                        if (!arrayList4.isEmpty()) {
                            ut6Var.getMessagesStorage().a.b(new vd6((Object) ut6Var, (Object) arrayList4, j6, (byte) 2));
                            break;
                        }
                    }
                }
                ut6Var.getMessagesStorage().k2(j6, arrayList3, false, -1, 0, false, null);
                break;
            case 5:
                rd7 rd7Var4 = (rd7) this.b;
                long j7 = this.c;
                jlb jlbVar3 = (jlb) this.d;
                if (tLObject != null) {
                    dod dodVar = (dod) tLObject;
                    if (!dodVar.dialogs.isEmpty() && !dodVar.chats.isEmpty()) {
                        yrb yrbVar = (yrb) dodVar.dialogs.get(0);
                        lmd lmdVar = new lmd();
                        lmdVar.dialogs.addAll(dodVar.dialogs);
                        lmdVar.messages.addAll(dodVar.messages);
                        lmdVar.users.addAll(dodVar.users);
                        lmdVar.chats.addAll(dodVar.chats);
                        j = 0;
                        j2 = j7;
                        rd7Var4.Y3(lmdVar, null, null, yrbVar.folder_id, 0, 1, rd7Var4.M4, false, false, false);
                        if (j2 != j) {
                            rd7Var4.getMessagesStorage().w1(j2);
                        }
                        rd7Var4.X0.e(jlbVar3.id);
                        break;
                    }
                }
                j = 0;
                j2 = j7;
                if (j2 != j) {
                }
                rd7Var4.X0.e(jlbVar3.id);
                break;
            case 6:
                rd7 rd7Var5 = (rd7) this.b;
                long j8 = this.c;
                gbe gbeVar = (gbe) this.d;
                if (tLObject != null) {
                    tnd tndVar = (tnd) tLObject;
                    xj6 xj6Var5 = new xj6();
                    xj6 xj6Var6 = new xj6();
                    xj6 xj6Var7 = new xj6();
                    SparseIntArray sparseIntArray = (SparseIntArray) xj6Var5.f(j8);
                    SparseIntArray sparseIntArray2 = (SparseIntArray) xj6Var6.f(j8);
                    SparseArray sparseArray = (SparseArray) xj6Var7.f(j8);
                    for (int i7 = 0; i7 < gbeVar.id.size() && i7 < tndVar.views.size(); i7++) {
                        kgc kgcVar = tndVar.views.get(i7);
                        if ((kgcVar.flags & 1) != 0) {
                            if (sparseIntArray == null) {
                                sparseIntArray = new SparseIntArray();
                                xj6Var5.k(j8, sparseIntArray);
                            }
                            sparseIntArray.put(gbeVar.id.get(i7).intValue(), kgcVar.views);
                        }
                        if ((kgcVar.flags & 2) != 0) {
                            if (sparseIntArray2 == null) {
                                sparseIntArray2 = new SparseIntArray();
                                xj6Var6.k(j8, sparseIntArray2);
                            }
                            sparseIntArray2.put(gbeVar.id.get(i7).intValue(), kgcVar.forwards);
                        }
                        if ((kgcVar.flags & 4) != 0) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                                xj6Var7.k(j8, sparseArray);
                            }
                            sparseArray.put(gbeVar.id.get(i7).intValue(), kgcVar.replies);
                        }
                    }
                    rd7Var5.getMessagesStorage().s1(tndVar.users, tndVar.chats, true, true);
                    rd7Var5.getMessagesStorage().g1(xj6Var5, xj6Var6, xj6Var7, false);
                    pm.h3(new xy4((Object) rd7Var5, (Object) tndVar, (Object) xj6Var5, (Object) xj6Var6, (Object) xj6Var7, (byte) 27));
                    break;
                }
                break;
            case 7:
                rd7 rd7Var6 = (rd7) this.b;
                long j9 = this.c;
                mfe mfeVar = (mfe) this.d;
                if (tLObject != null) {
                    rd7Var6.d4((k8d) tLObject, false);
                    nlb P0 = rd7Var6.P0(j9);
                    if (P0 != null) {
                        if (P0 instanceof rmb) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof olb) {
                            P0.flags |= TLObject.FLAG_30;
                        }
                        P0.available_reactions = mfeVar.available_reactions;
                        rd7Var6.getMessagesStorage().U1(P0, false);
                    }
                    pm.h3(new u77(rd7Var6, j9, (byte) 17));
                    break;
                }
                break;
            case 8:
                rd7 rd7Var7 = (rd7) this.b;
                d3e d3eVar = (d3e) this.d;
                long j10 = this.c;
                if (bvbVar != null) {
                    pm.h3(new ar6(rd7Var7, bvbVar, d3eVar, b));
                    break;
                } else if (tLObject instanceof qnd) {
                    qnd qndVar = (qnd) tLObject;
                    rd7Var7.d4(qndVar.updates, false);
                    pm.h3(new ge2((Object) rd7Var7, (Object) qndVar, j10, (byte) 4));
                    break;
                }
                break;
            case 9:
                rd7 rd7Var8 = (rd7) this.b;
                w57 w57Var = (w57) this.d;
                long j11 = this.c;
                if (tLObject instanceof ivb) {
                    rd7Var8.V4 = (ivb) tLObject;
                    pm.i3(new tz6(rd7Var8, w57Var, (byte) 25), Math.max(0L, 0 - (System.currentTimeMillis() - j11)));
                    break;
                } else {
                    rd7Var8.U4 = false;
                    break;
                }
            case 10:
                pm.h3(new sa7(this.b, (Object) bvbVar, (Object) tLObject, this.c, this.d, (byte) 11));
                break;
            case 11:
                pm.h3(new qa7(this.b, (Object) tLObject, this.c, this.d, (byte) 18));
                break;
            case 12:
                rd7 rd7Var9 = (rd7) this.b;
                r2c r2cVar = (r2c) this.d;
                long j12 = this.c;
                und undVar2 = (und) tLObject;
                if (undVar2 != null) {
                    int i8 = undVar2.count;
                    if (i8 == 0) {
                        i8 = undVar2.messages.size();
                    }
                    int i9 = i8;
                    hg7 messagesStorage = rd7Var9.getMessagesStorage();
                    messagesStorage.a.b(new xe7(messagesStorage, 0L, -r2cVar.channel_id, i9, (byte) 1));
                }
                if (j12 != 0) {
                    rd7Var9.getMessagesStorage().w1(j12);
                    break;
                }
                break;
            case 13:
                rd7 rd7Var10 = (rd7) this.b;
                krb krbVar = (krb) this.d;
                long j13 = this.c;
                if (tLObject != null) {
                    und undVar3 = (und) tLObject;
                    rd7Var10.u4(undVar3.messages, krbVar.id);
                    if (undVar3.messages.isEmpty()) {
                        pm.h3(new bc7(rd7Var10, krbVar, false ? 1 : 0));
                    } else {
                        if (i21.a) {
                            xc4.b("checkLastDialogMessage for " + krbVar.id + " has message");
                        }
                        lmd lmdVar2 = new lmd();
                        a9c a9cVar = undVar3.messages.get(0);
                        yrb yrbVar2 = new yrb();
                        yrbVar2.flags = krbVar.flags;
                        yrbVar2.top_message = a9cVar.id;
                        yrbVar2.last_message_date = a9cVar.date;
                        yrbVar2.notify_settings = krbVar.notify_settings;
                        yrbVar2.pts = krbVar.pts;
                        yrbVar2.unread_count = krbVar.unread_count;
                        yrbVar2.unread_mark = krbVar.unread_mark;
                        yrbVar2.unread_mentions_count = krbVar.unread_mentions_count;
                        yrbVar2.unread_reactions_count = krbVar.unread_reactions_count;
                        yrbVar2.unread_poll_votes_count = krbVar.unread_poll_votes_count;
                        yrbVar2.read_inbox_max_id = krbVar.read_inbox_max_id;
                        yrbVar2.read_outbox_max_id = krbVar.read_outbox_max_id;
                        yrbVar2.pinned = krbVar.pinned;
                        yrbVar2.pinnedNum = krbVar.pinnedNum;
                        yrbVar2.folder_id = krbVar.folder_id;
                        yrbVar2.spam = rd7Var10.v2(krbVar.id);
                        long j14 = krbVar.id;
                        yrbVar2.id = j14;
                        a9cVar.dialog_id = j14;
                        lmdVar2.users.addAll(undVar3.users);
                        lmdVar2.chats.addAll(undVar3.chats);
                        lmdVar2.dialogs.add(yrbVar2);
                        lmdVar2.messages.addAll(undVar3.messages);
                        Utilities.d.b(new xa7((Object) rd7Var10, z, (Object) lmdVar2, (byte) (false ? 1 : 0)));
                        rd7Var10.getMessagesStorage().p1(undVar3.messages, true, true, false, rd7Var10.getDownloadController().l(), true, 0, 0L);
                    }
                }
                if (j13 != 0) {
                    rd7Var10.getMessagesStorage().w1(j13);
                }
                pm.h3(new bc7(rd7Var10, krbVar, b));
                break;
            case 14:
                final n49 n49Var = (n49) this.b;
                long j15 = this.c;
                jlb jlbVar4 = (jlb) this.d;
                int i10 = n49Var.f;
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
                        } else if (obj instanceof iqc) {
                            iqc iqcVar = (iqc) obj;
                            long j16 = iqcVar.user_id;
                            int i12 = iqcVar.date;
                            if (j15 != j16) {
                                arrayList5.add(Long.valueOf(j16));
                                arrayList6.add(Integer.valueOf(i12));
                            }
                        }
                    }
                    arrayList5.add(Long.valueOf(j15));
                    arrayList6.add(0);
                    final ArrayList arrayList8 = new ArrayList();
                    final u09 u09Var = new u09(n49Var, arrayList8, (byte) 15);
                    if (lc2.T(jlbVar4)) {
                        b3e b3eVar = new b3e();
                        b3eVar.limit = rd7.w1(i10).r4.f1.f();
                        b3eVar.offset = 0;
                        b3eVar.filter = new elb((byte) 3);
                        b3eVar.channel = rd7.w1(i10).j1(jlbVar4.id);
                        final byte b2 = 0;
                        ConnectionsManager.getInstance(i10).sendRequest(b3eVar, new RequestDelegate() { // from class: k49
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, bvb bvbVar2) {
                                switch (b2) {
                                    case 0:
                                        final byte b3 = 1;
                                        final n49 n49Var2 = n49Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final u09 u09Var2 = u09Var;
                                        pm.h3(new Runnable() { // from class: l49
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b4 = b3;
                                                u09 u09Var3 = u09Var2;
                                                ArrayList arrayList12 = arrayList11;
                                                ArrayList arrayList13 = arrayList10;
                                                ArrayList arrayList14 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                n49 n49Var3 = n49Var2;
                                                switch (b4) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            uld uldVar = (uld) tLObject3;
                                                            for (int i13 = 0; i13 < uldVar.users.size(); i13++) {
                                                                w8d w8dVar2 = uldVar.users.get(i13);
                                                                rd7.w1(n49Var3.f).n4(w8dVar2, false, false);
                                                                int indexOf = arrayList14.indexOf(Long.valueOf(w8dVar2.id));
                                                                if (!w8dVar2.self && indexOf >= 0) {
                                                                    arrayList13.add(new m49(((Integer) arrayList12.get(indexOf)).intValue(), w8dVar2));
                                                                }
                                                            }
                                                        }
                                                        u09Var3.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            mhd mhdVar = (mhd) tLObject3;
                                                            for (int i14 = 0; i14 < mhdVar.users.size(); i14++) {
                                                                w8d w8dVar3 = mhdVar.users.get(i14);
                                                                rd7.w1(n49Var3.f).n4(w8dVar3, false, false);
                                                                int indexOf2 = arrayList14.indexOf(Long.valueOf(w8dVar3.id));
                                                                if (!w8dVar3.self && indexOf2 >= 0) {
                                                                    arrayList13.add(new m49(((Integer) arrayList12.get(indexOf2)).intValue(), w8dVar3));
                                                                }
                                                            }
                                                        }
                                                        u09Var3.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 0;
                                        final n49 n49Var3 = n49Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final u09 u09Var3 = u09Var;
                                        pm.h3(new Runnable() { // from class: l49
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                u09 u09Var32 = u09Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                n49 n49Var32 = n49Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            uld uldVar = (uld) tLObject3;
                                                            for (int i13 = 0; i13 < uldVar.users.size(); i13++) {
                                                                w8d w8dVar2 = uldVar.users.get(i13);
                                                                rd7.w1(n49Var32.f).n4(w8dVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(w8dVar2.id));
                                                                if (!w8dVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new m49(((Integer) arrayList122.get(indexOf)).intValue(), w8dVar2));
                                                                }
                                                            }
                                                        }
                                                        u09Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            mhd mhdVar = (mhd) tLObject3;
                                                            for (int i14 = 0; i14 < mhdVar.users.size(); i14++) {
                                                                w8d w8dVar3 = mhdVar.users.get(i14);
                                                                rd7.w1(n49Var32.f).n4(w8dVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(w8dVar3.id));
                                                                if (!w8dVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new m49(((Integer) arrayList122.get(indexOf2)).intValue(), w8dVar3));
                                                                }
                                                            }
                                                        }
                                                        u09Var32.run();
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
                        uae uaeVar = new uae();
                        uaeVar.chat_id = jlbVar4.id;
                        final byte b3 = 1;
                        ConnectionsManager.getInstance(i10).sendRequest(uaeVar, new RequestDelegate() { // from class: k49
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, bvb bvbVar2) {
                                switch (b3) {
                                    case 0:
                                        final byte b32 = 1;
                                        final n49 n49Var2 = n49Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final u09 u09Var2 = u09Var;
                                        pm.h3(new Runnable() { // from class: l49
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b32;
                                                u09 u09Var32 = u09Var2;
                                                ArrayList arrayList122 = arrayList11;
                                                ArrayList arrayList132 = arrayList10;
                                                ArrayList arrayList142 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                n49 n49Var32 = n49Var2;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            uld uldVar = (uld) tLObject3;
                                                            for (int i13 = 0; i13 < uldVar.users.size(); i13++) {
                                                                w8d w8dVar2 = uldVar.users.get(i13);
                                                                rd7.w1(n49Var32.f).n4(w8dVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(w8dVar2.id));
                                                                if (!w8dVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new m49(((Integer) arrayList122.get(indexOf)).intValue(), w8dVar2));
                                                                }
                                                            }
                                                        }
                                                        u09Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            mhd mhdVar = (mhd) tLObject3;
                                                            for (int i14 = 0; i14 < mhdVar.users.size(); i14++) {
                                                                w8d w8dVar3 = mhdVar.users.get(i14);
                                                                rd7.w1(n49Var32.f).n4(w8dVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(w8dVar3.id));
                                                                if (!w8dVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new m49(((Integer) arrayList122.get(indexOf2)).intValue(), w8dVar3));
                                                                }
                                                            }
                                                        }
                                                        u09Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 0;
                                        final n49 n49Var3 = n49Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final u09 u09Var3 = u09Var;
                                        pm.h3(new Runnable() { // from class: l49
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                u09 u09Var32 = u09Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                n49 n49Var32 = n49Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            uld uldVar = (uld) tLObject3;
                                                            for (int i13 = 0; i13 < uldVar.users.size(); i13++) {
                                                                w8d w8dVar2 = uldVar.users.get(i13);
                                                                rd7.w1(n49Var32.f).n4(w8dVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(w8dVar2.id));
                                                                if (!w8dVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new m49(((Integer) arrayList122.get(indexOf)).intValue(), w8dVar2));
                                                                }
                                                            }
                                                        }
                                                        u09Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            mhd mhdVar = (mhd) tLObject3;
                                                            for (int i14 = 0; i14 < mhdVar.users.size(); i14++) {
                                                                w8d w8dVar3 = mhdVar.users.get(i14);
                                                                rd7.w1(n49Var32.f).n4(w8dVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(w8dVar3.id));
                                                                if (!w8dVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new m49(((Integer) arrayList122.get(indexOf2)).intValue(), w8dVar3));
                                                                }
                                                            }
                                                        }
                                                        u09Var32.run();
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
                zp9 zp9Var = (zp9) this.b;
                int[] iArr = (int[]) this.d;
                long j17 = this.c;
                int i13 = zp9Var.e;
                if (tLObject instanceof msd) {
                    msd msdVar = (msd) tLObject;
                    rd7.w1(i13).o4(msdVar.users, false);
                    rd7.w1(i13).h4(msdVar.chats, false);
                    if (zp9Var.S != null) {
                        yhf.h(i13).e();
                        ArrayList arrayList9 = new ArrayList();
                        for (int i14 : iArr) {
                            ArrayList<pwb> arrayList10 = msdVar.participants;
                            int size3 = arrayList10.size();
                            int i15 = 0;
                            while (true) {
                                if (i15 < size3) {
                                    pwb pwbVar = arrayList10.get(i15);
                                    i15++;
                                    pwb pwbVar2 = pwbVar;
                                    if (pwbVar2.source == i14) {
                                        arrayList9.add(new VoIPService.RequestedParticipant(pwbVar2, i14));
                                    }
                                }
                            }
                        }
                        zp9Var.S.onMediaDescriptionAvailable(j17, (VoIPService.RequestedParticipant[]) arrayList9.toArray(new VoIPService.RequestedParticipant[0]));
                        break;
                    }
                }
                break;
            case 16:
                pm.h3(new sa7(this.b, this.d, (Object) tLObject, this.c, (Object) bvbVar, (byte) 16));
                break;
            case 17:
                pm.h3(new n29(this.b, (Object) tLObject, this.c, this.d, (byte) 9));
                break;
            case 18:
                lva lvaVar = (lva) this.d;
                rd7 rd7Var11 = (rd7) this.b;
                long j18 = this.c;
                lvaVar.getClass();
                pm.h3(new sa7(lvaVar, tLObject, rd7Var11, bvbVar, j18));
                break;
            case 19:
                t5f t5fVar = (t5f) this.b;
                long j19 = this.c;
                t6f t6fVar = (t6f) this.d;
                t5fVar.getClass();
                pm.h3(new n29((Object) t5fVar, (Object) tLObject, j19, (Object) t6fVar, (byte) 16));
                break;
            case 20:
                pm.h3(new sa7(this.b, this.d, (Object) tLObject, (Object) bvbVar, this.c, (byte) 24));
                break;
            default:
                pm.h3(new sa7(this.b, this.d, (Object) tLObject, (Object) bvbVar, this.c, (byte) 23));
                break;
        }
    }

    public /* synthetic */ r97(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ r97(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
