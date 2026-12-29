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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class eg7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ eg7(f7b f7bVar, mk7 mk7Var, long j) {
        this.a = (byte) 18;
        this.d = f7bVar;
        this.b = mk7Var;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0522  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Integer num;
        Integer num2;
        Integer num3;
        long j;
        long j2;
        byte b = 1;
        boolean z = false;
        switch (this.a) {
            case 0:
                mk7 mk7Var = (mk7) this.b;
                long j3 = this.c;
                jk7 jk7Var = (jk7) this.d;
                mk7Var.getClass();
                Integer num4 = null;
                if (tLObject instanceof qgd) {
                    qgd qgdVar = (qgd) tLObject;
                    if (qgdVar.messages.isEmpty()) {
                        num3 = null;
                    } else {
                        if ((qgdVar instanceof rgd) && (qgdVar.flags & 1) > 0) {
                            num4 = Integer.valueOf(qgdVar.posts_between);
                        }
                        ArrayList arrayList = new ArrayList();
                        nm.h3(new y57(mk7Var, qgdVar, (byte) 23));
                        sp6 sp6Var = new sp6();
                        sp6 sp6Var2 = new sp6();
                        for (int i = 0; i < qgdVar.users.size(); i++) {
                            k2d k2dVar = qgdVar.users.get(i);
                            sp6Var.k(k2dVar.id, k2dVar);
                        }
                        for (int i2 = 0; i2 < qgdVar.chats.size(); i2++) {
                            bxb bxbVar = qgdVar.chats.get(i2);
                            sp6Var2.k(bxbVar.id, bxbVar);
                        }
                        int size = qgdVar.messages.size();
                        int i3 = -10000000;
                        int i4 = 0;
                        sp6 sp6Var3 = sp6Var;
                        while (i4 < size) {
                            trc trcVar = qgdVar.messages.get(i4);
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            if (!trcVar.entities.isEmpty()) {
                                tL_message.entities = trcVar.entities;
                                tL_message.flags |= 128;
                            }
                            tL_message.peer_id = mk7Var.C1(j3);
                            tL_message.flags |= 256;
                            tL_message.date = mk7Var.getConnectionsManager().getCurrentTime();
                            int i5 = i3 - 1;
                            tL_message.id = i3;
                            tL_message.message = trcVar.message;
                            TLRPC.MessageMedia messageMedia = trcVar.media;
                            if (messageMedia != null) {
                                tL_message.flags |= 512;
                            }
                            tL_message.media = messageMedia;
                            sp6 sp6Var4 = sp6Var3;
                            dc7 dc7Var = new dc7(mk7Var.currentAccount, (TLRPC.Message) tL_message, sp6Var4, sp6Var2, true, true);
                            dc7Var.R0 = trcVar.random_id;
                            dc7Var.S0 = trcVar.title;
                            dc7Var.T0 = trcVar.url;
                            dc7Var.U0 = trcVar.recommended;
                            dc7Var.V0 = trcVar.photo;
                            dc7Var.W0 = trcVar.sponsor_info;
                            dc7Var.X0 = trcVar.additional_info;
                            dc7Var.Y0 = trcVar.button_text;
                            dc7Var.b1 = trcVar.can_report;
                            dc7Var.Z0 = trcVar.color;
                            dc7Var.a1 = trcVar.media;
                            dc7Var.b6();
                            dc7Var.C2 = new ArrayList();
                            dc7Var.s0(true);
                            arrayList.add(dc7Var);
                            i4++;
                            sp6Var3 = sp6Var4;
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
                nm.h3(new sh7((Object) mk7Var, (Object) num, j3, (Object) jk7Var, (Object) num2, (byte) 9));
                break;
            case 1:
                mk7 mk7Var2 = (mk7) this.b;
                long j4 = this.c;
                mca mcaVar = (mca) this.d;
                if (tLObject instanceof dad) {
                    dad dadVar = (dad) tLObject;
                    mk7Var2.h4(dadVar.chats, false);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < dadVar.chats.size(); i6++) {
                        bxb bxbVar2 = dadVar.chats.get(i6);
                        g8c o1 = mk7.o1(bxbVar2);
                        if (bxbVar2.id != j4 && qe2.R(bxbVar2)) {
                            arrayList2.add(o1);
                        }
                    }
                    nm.h3(new j20(mcaVar, arrayList2, (byte) 12));
                    break;
                }
                break;
            case 2:
                ((ConferenceCall) this.b).lambda$requestLastBlock$3(this.c, (Runnable) this.d, tLObject, tL_error);
                break;
            case 3:
                mk7 mk7Var3 = (mk7) this.b;
                long j5 = this.c;
                hz5 hz5Var = (hz5) this.d;
                String str = LaunchActivity.I1;
                nm.h3(new qh7(tLObject, mk7Var3, j5, hz5Var));
                break;
            case 4:
                zz6 zz6Var = (zz6) this.b;
                long j6 = this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                if (tL_error == null) {
                    ifd ifdVar = (ifd) tLObject;
                    zz6.P1(ifdVar.messages);
                    if (!ifdVar.messages.isEmpty()) {
                        zt5.T(ifdVar.messages);
                        zz6Var.n(ifdVar.messages, ifdVar.users, ifdVar.chats, false, false);
                        zz6Var.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                        ArrayList<TLRPC.Message> arrayList4 = ifdVar.messages;
                        if (!arrayList4.isEmpty()) {
                            zz6Var.getMessagesStorage().a.b(new oj6((Object) zz6Var, (Object) arrayList4, j6, (byte) 2));
                            break;
                        }
                    }
                }
                zz6Var.getMessagesStorage().k2(j6, arrayList3, false, -1, 0, false, null);
                break;
            case 5:
                mk7 mk7Var4 = (mk7) this.b;
                long j7 = this.c;
                bxb bxbVar3 = (bxb) this.d;
                if (tLObject != null) {
                    ofd ofdVar = (ofd) tLObject;
                    if (!ofdVar.dialogs.isEmpty() && !ofdVar.chats.isEmpty()) {
                        q0c q0cVar = (q0c) ofdVar.dialogs.get(0);
                        zdd zddVar = new zdd();
                        zddVar.dialogs.addAll(ofdVar.dialogs);
                        zddVar.messages.addAll(ofdVar.messages);
                        zddVar.users.addAll(ofdVar.users);
                        zddVar.chats.addAll(ofdVar.chats);
                        j = 0;
                        j2 = j7;
                        mk7Var4.Y3(zddVar, null, null, q0cVar.folder_id, 0, 1, mk7Var4.M4, false, false, false);
                        if (j2 != j) {
                            mk7Var4.getMessagesStorage().w1(j2);
                        }
                        mk7Var4.X0.e(bxbVar3.id);
                        break;
                    }
                }
                j = 0;
                j2 = j7;
                if (j2 != j) {
                }
                mk7Var4.X0.e(bxbVar3.id);
                break;
            case 6:
                mk7 mk7Var5 = (mk7) this.b;
                long j8 = this.c;
                a2e a2eVar = (a2e) this.d;
                if (tLObject != null) {
                    hfd hfdVar = (hfd) tLObject;
                    sp6 sp6Var5 = new sp6();
                    sp6 sp6Var6 = new sp6();
                    sp6 sp6Var7 = new sp6();
                    SparseIntArray sparseIntArray = (SparseIntArray) sp6Var5.f(j8);
                    SparseIntArray sparseIntArray2 = (SparseIntArray) sp6Var6.f(j8);
                    SparseArray sparseArray = (SparseArray) sp6Var7.f(j8);
                    for (int i7 = 0; i7 < a2eVar.id.size() && i7 < hfdVar.views.size(); i7++) {
                        ric ricVar = hfdVar.views.get(i7);
                        if ((ricVar.flags & 1) != 0) {
                            if (sparseIntArray == null) {
                                sparseIntArray = new SparseIntArray();
                                sp6Var5.k(j8, sparseIntArray);
                            }
                            sparseIntArray.put(a2eVar.id.get(i7).intValue(), ricVar.views);
                        }
                        if ((ricVar.flags & 2) != 0) {
                            if (sparseIntArray2 == null) {
                                sparseIntArray2 = new SparseIntArray();
                                sp6Var6.k(j8, sparseIntArray2);
                            }
                            sparseIntArray2.put(a2eVar.id.get(i7).intValue(), ricVar.forwards);
                        }
                        if ((ricVar.flags & 4) != 0) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                                sp6Var7.k(j8, sparseArray);
                            }
                            sparseArray.put(a2eVar.id.get(i7).intValue(), ricVar.replies);
                        }
                    }
                    mk7Var5.getMessagesStorage().s1(hfdVar.users, hfdVar.chats, true, true);
                    mk7Var5.getMessagesStorage().g1(sp6Var5, sp6Var6, sp6Var7, false);
                    nm.h3(new j35((Object) mk7Var5, (Object) hfdVar, (Object) sp6Var5, (Object) sp6Var6, (Object) sp6Var7, (byte) 27));
                    break;
                }
                break;
            case 7:
                mk7 mk7Var6 = (mk7) this.b;
                long j9 = this.c;
                d6e d6eVar = (d6e) this.d;
                if (tLObject != null) {
                    mk7Var6.d4((y1d) tLObject, false);
                    dxb P0 = mk7Var6.P0(j9);
                    if (P0 != null) {
                        if (P0 instanceof yxb) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof exb) {
                            P0.flags |= TLObject.FLAG_30;
                        }
                        P0.available_reactions = d6eVar.available_reactions;
                        mk7Var6.getMessagesStorage().U1(P0, false);
                    }
                    nm.h3(new ki7(mk7Var6, j9, (byte) 16));
                    break;
                }
                break;
            case 8:
                mk7 mk7Var7 = (mk7) this.b;
                wtd wtdVar = (wtd) this.d;
                long j10 = this.c;
                if (tL_error != null) {
                    nm.h3(new qz6(mk7Var7, tL_error, wtdVar, b));
                    break;
                } else if (tLObject instanceof efd) {
                    efd efdVar = (efd) tLObject;
                    mk7Var7.d4(efdVar.updates, false);
                    nm.h3(new og2((Object) mk7Var7, (Object) efdVar, j10, (byte) 4));
                    break;
                }
                break;
            case 9:
                mk7 mk7Var8 = (mk7) this.b;
                mc7 mc7Var = (mc7) this.d;
                long j11 = this.c;
                if (tLObject instanceof s2c) {
                    mk7Var8.V4 = (s2c) tLObject;
                    nm.i3(new y57(mk7Var8, mc7Var, (byte) 25), Math.max(0L, 0 - (System.currentTimeMillis() - j11)));
                    break;
                } else {
                    mk7Var8.U4 = false;
                    break;
                }
            case 10:
                nm.h3(new sh7(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 10));
                break;
            case 11:
                nm.h3(new qh7(this.b, (Object) tLObject, this.c, this.d, (byte) 18));
                break;
            case 12:
                mk7 mk7Var9 = (mk7) this.b;
                g8c g8cVar = (g8c) this.d;
                long j12 = this.c;
                ifd ifdVar2 = (ifd) tLObject;
                if (ifdVar2 != null) {
                    int i8 = ifdVar2.count;
                    if (i8 == 0) {
                        i8 = ifdVar2.messages.size();
                    }
                    int i9 = i8;
                    cn7 messagesStorage = mk7Var9.getMessagesStorage();
                    messagesStorage.a.b(new ql7(messagesStorage, 0L, -g8cVar.channel_id, i9, (byte) 1));
                }
                if (j12 != 0) {
                    mk7Var9.getMessagesStorage().w1(j12);
                    break;
                }
                break;
            case 13:
                mk7 mk7Var10 = (mk7) this.b;
                g0c g0cVar = (g0c) this.d;
                long j13 = this.c;
                if (tLObject != null) {
                    ifd ifdVar3 = (ifd) tLObject;
                    mk7Var10.u4(ifdVar3.messages, g0cVar.id);
                    if (ifdVar3.messages.isEmpty()) {
                        nm.h3(new pi7(mk7Var10, g0cVar, false ? 1 : 0));
                    } else {
                        if (z21.a) {
                            ug4.b("checkLastDialogMessage for " + g0cVar.id + " has message");
                        }
                        zdd zddVar2 = new zdd();
                        TLRPC.Message message = ifdVar3.messages.get(0);
                        q0c q0cVar2 = new q0c();
                        q0cVar2.flags = g0cVar.flags;
                        q0cVar2.top_message = message.id;
                        q0cVar2.last_message_date = message.date;
                        q0cVar2.notify_settings = g0cVar.notify_settings;
                        q0cVar2.pts = g0cVar.pts;
                        q0cVar2.unread_count = g0cVar.unread_count;
                        q0cVar2.unread_mark = g0cVar.unread_mark;
                        q0cVar2.unread_mentions_count = g0cVar.unread_mentions_count;
                        q0cVar2.unread_reactions_count = g0cVar.unread_reactions_count;
                        q0cVar2.unread_poll_votes_count = g0cVar.unread_poll_votes_count;
                        q0cVar2.read_inbox_max_id = g0cVar.read_inbox_max_id;
                        q0cVar2.read_outbox_max_id = g0cVar.read_outbox_max_id;
                        q0cVar2.pinned = g0cVar.pinned;
                        q0cVar2.pinnedNum = g0cVar.pinnedNum;
                        q0cVar2.folder_id = g0cVar.folder_id;
                        q0cVar2.spam = mk7Var10.v2(g0cVar.id);
                        long j14 = g0cVar.id;
                        q0cVar2.id = j14;
                        message.dialog_id = j14;
                        zddVar2.users.addAll(ifdVar3.users);
                        zddVar2.chats.addAll(ifdVar3.chats);
                        zddVar2.dialogs.add(q0cVar2);
                        zddVar2.messages.addAll(ifdVar3.messages);
                        zddVar2.count = 1;
                        Utilities.d.b(new lh7((Object) mk7Var10, z, (Object) zddVar2, (byte) (false ? 1 : 0)));
                        mk7Var10.getMessagesStorage().p1(ifdVar3.messages, true, true, false, mk7Var10.getDownloadController().l(), true, 0, 0L);
                    }
                }
                if (j13 != 0) {
                    mk7Var10.getMessagesStorage().w1(j13);
                }
                nm.h3(new pi7(mk7Var10, g0cVar, b));
                break;
            case 14:
                final jd9 jd9Var = (jd9) this.b;
                long j15 = this.c;
                bxb bxbVar4 = (bxb) this.d;
                int i10 = jd9Var.f;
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
                        } else if (obj instanceof wnc) {
                            wnc wncVar = (wnc) obj;
                            long j16 = wncVar.user_id;
                            int i12 = wncVar.date;
                            if (j15 != j16) {
                                arrayList5.add(Long.valueOf(j16));
                                arrayList6.add(Integer.valueOf(i12));
                            }
                        }
                    }
                    arrayList5.add(Long.valueOf(j15));
                    arrayList6.add(0);
                    final ArrayList arrayList8 = new ArrayList();
                    final n99 n99Var = new n99(jd9Var, arrayList8, (byte) 15);
                    if (qe2.T(bxbVar4)) {
                        utd utdVar = new utd();
                        utdVar.limit = mk7.w1(i10).r4.f1.f();
                        utdVar.offset = 0;
                        utdVar.filter = new wwb((byte) 3);
                        utdVar.channel = mk7.w1(i10).j1(bxbVar4.id);
                        final byte b2 = 0;
                        ConnectionsManager.getInstance(i10).sendRequest(utdVar, new RequestDelegate() { // from class: gd9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b2) {
                                    case 0:
                                        final byte b3 = 0;
                                        final jd9 jd9Var2 = jd9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final n99 n99Var2 = n99Var;
                                        nm.h3(new Runnable() { // from class: hd9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b4 = b3;
                                                n99 n99Var3 = n99Var2;
                                                ArrayList arrayList12 = arrayList11;
                                                ArrayList arrayList13 = arrayList10;
                                                ArrayList arrayList14 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                jd9 jd9Var3 = jd9Var2;
                                                switch (b4) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            g9d g9dVar = (g9d) tLObject3;
                                                            for (int i13 = 0; i13 < g9dVar.users.size(); i13++) {
                                                                k2d k2dVar2 = g9dVar.users.get(i13);
                                                                mk7.w1(jd9Var3.f).n4(k2dVar2, false, false);
                                                                int indexOf = arrayList14.indexOf(Long.valueOf(k2dVar2.id));
                                                                if (!k2dVar2.self && indexOf >= 0) {
                                                                    arrayList13.add(new id9(((Integer) arrayList12.get(indexOf)).intValue(), k2dVar2));
                                                                }
                                                            }
                                                        }
                                                        n99Var3.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            jdd jddVar = (jdd) tLObject3;
                                                            for (int i14 = 0; i14 < jddVar.users.size(); i14++) {
                                                                k2d k2dVar3 = jddVar.users.get(i14);
                                                                mk7.w1(jd9Var3.f).n4(k2dVar3, false, false);
                                                                int indexOf2 = arrayList14.indexOf(Long.valueOf(k2dVar3.id));
                                                                if (!k2dVar3.self && indexOf2 >= 0) {
                                                                    arrayList13.add(new id9(((Integer) arrayList12.get(indexOf2)).intValue(), k2dVar3));
                                                                }
                                                            }
                                                        }
                                                        n99Var3.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final jd9 jd9Var3 = jd9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final n99 n99Var3 = n99Var;
                                        nm.h3(new Runnable() { // from class: hd9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                n99 n99Var32 = n99Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                jd9 jd9Var32 = jd9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            g9d g9dVar = (g9d) tLObject3;
                                                            for (int i13 = 0; i13 < g9dVar.users.size(); i13++) {
                                                                k2d k2dVar2 = g9dVar.users.get(i13);
                                                                mk7.w1(jd9Var32.f).n4(k2dVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(k2dVar2.id));
                                                                if (!k2dVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new id9(((Integer) arrayList122.get(indexOf)).intValue(), k2dVar2));
                                                                }
                                                            }
                                                        }
                                                        n99Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            jdd jddVar = (jdd) tLObject3;
                                                            for (int i14 = 0; i14 < jddVar.users.size(); i14++) {
                                                                k2d k2dVar3 = jddVar.users.get(i14);
                                                                mk7.w1(jd9Var32.f).n4(k2dVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(k2dVar3.id));
                                                                if (!k2dVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new id9(((Integer) arrayList122.get(indexOf2)).intValue(), k2dVar3));
                                                                }
                                                            }
                                                        }
                                                        n99Var32.run();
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
                        o1eVar.chat_id = bxbVar4.id;
                        final byte b3 = 1;
                        ConnectionsManager.getInstance(i10).sendRequest(o1eVar, new RequestDelegate() { // from class: gd9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b3) {
                                    case 0:
                                        final byte b32 = 0;
                                        final jd9 jd9Var2 = jd9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final n99 n99Var2 = n99Var;
                                        nm.h3(new Runnable() { // from class: hd9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b32;
                                                n99 n99Var32 = n99Var2;
                                                ArrayList arrayList122 = arrayList11;
                                                ArrayList arrayList132 = arrayList10;
                                                ArrayList arrayList142 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                jd9 jd9Var32 = jd9Var2;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            g9d g9dVar = (g9d) tLObject3;
                                                            for (int i13 = 0; i13 < g9dVar.users.size(); i13++) {
                                                                k2d k2dVar2 = g9dVar.users.get(i13);
                                                                mk7.w1(jd9Var32.f).n4(k2dVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(k2dVar2.id));
                                                                if (!k2dVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new id9(((Integer) arrayList122.get(indexOf)).intValue(), k2dVar2));
                                                                }
                                                            }
                                                        }
                                                        n99Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            jdd jddVar = (jdd) tLObject3;
                                                            for (int i14 = 0; i14 < jddVar.users.size(); i14++) {
                                                                k2d k2dVar3 = jddVar.users.get(i14);
                                                                mk7.w1(jd9Var32.f).n4(k2dVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(k2dVar3.id));
                                                                if (!k2dVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new id9(((Integer) arrayList122.get(indexOf2)).intValue(), k2dVar3));
                                                                }
                                                            }
                                                        }
                                                        n99Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final jd9 jd9Var3 = jd9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final n99 n99Var3 = n99Var;
                                        nm.h3(new Runnable() { // from class: hd9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                n99 n99Var32 = n99Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                jd9 jd9Var32 = jd9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            g9d g9dVar = (g9d) tLObject3;
                                                            for (int i13 = 0; i13 < g9dVar.users.size(); i13++) {
                                                                k2d k2dVar2 = g9dVar.users.get(i13);
                                                                mk7.w1(jd9Var32.f).n4(k2dVar2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(k2dVar2.id));
                                                                if (!k2dVar2.self && indexOf >= 0) {
                                                                    arrayList132.add(new id9(((Integer) arrayList122.get(indexOf)).intValue(), k2dVar2));
                                                                }
                                                            }
                                                        }
                                                        n99Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            jdd jddVar = (jdd) tLObject3;
                                                            for (int i14 = 0; i14 < jddVar.users.size(); i14++) {
                                                                k2d k2dVar3 = jddVar.users.get(i14);
                                                                mk7.w1(jd9Var32.f).n4(k2dVar3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(k2dVar3.id));
                                                                if (!k2dVar3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new id9(((Integer) arrayList122.get(indexOf2)).intValue(), k2dVar3));
                                                                }
                                                            }
                                                        }
                                                        n99Var32.run();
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
                g0a g0aVar = (g0a) this.b;
                int[] iArr = (int[]) this.d;
                long j17 = this.c;
                int i13 = g0aVar.e;
                if (tLObject instanceof mjd) {
                    mjd mjdVar = (mjd) tLObject;
                    mk7.w1(i13).o4(mjdVar.users, false);
                    mk7.w1(i13).h4(mjdVar.chats, false);
                    if (g0aVar.S != null) {
                        t9f.h(i13).e();
                        ArrayList arrayList9 = new ArrayList();
                        for (int i14 : iArr) {
                            ArrayList<u3c> arrayList10 = mjdVar.participants;
                            int size3 = arrayList10.size();
                            int i15 = 0;
                            while (true) {
                                if (i15 < size3) {
                                    u3c u3cVar = arrayList10.get(i15);
                                    i15++;
                                    u3c u3cVar2 = u3cVar;
                                    if (u3cVar2.source == i14) {
                                        arrayList9.add(new VoIPService.RequestedParticipant(u3cVar2, i14));
                                    }
                                }
                            }
                        }
                        g0aVar.S.onMediaDescriptionAvailable(j17, (VoIPService.RequestedParticipant[]) arrayList9.toArray(new VoIPService.RequestedParticipant[0]));
                        break;
                    }
                }
                break;
            case 16:
                nm.h3(new sh7(this.b, this.d, (Object) tLObject, this.c, (Object) tL_error, (byte) 16));
                break;
            case 17:
                nm.h3(new hb9(this.b, (Object) tLObject, this.c, this.d, (byte) 9));
                break;
            case 18:
                f7b f7bVar = (f7b) this.d;
                mk7 mk7Var11 = (mk7) this.b;
                long j18 = this.c;
                f7bVar.getClass();
                nm.h3(new sh7(f7bVar, tLObject, mk7Var11, tL_error, j18));
                break;
            case 19:
                wwe wweVar = (wwe) this.b;
                long j19 = this.c;
                gye gyeVar = (gye) this.d;
                wweVar.getClass();
                nm.h3(new hb9((Object) wweVar, (Object) tLObject, j19, (Object) gyeVar, (byte) 16));
                break;
            case 20:
                nm.h3(new sh7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 23));
                break;
            default:
                nm.h3(new sh7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 24));
                break;
        }
    }

    public /* synthetic */ eg7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ eg7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
