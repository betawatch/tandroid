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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class kl7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kl7(rfb rfbVar, wp7 wp7Var, long j) {
        this.a = (byte) 18;
        this.d = rfbVar;
        this.b = wp7Var;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x023c  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        Integer num;
        Integer num2;
        Integer num3;
        long j;
        byte b = 1;
        boolean z = false;
        switch (this.a) {
            case 0:
                int i = 0;
                wp7 wp7Var = (wp7) this.b;
                long j2 = this.c;
                tp7 tp7Var = (tp7) this.d;
                wp7Var.getClass();
                Integer num4 = null;
                if (tLObject instanceof TLRPC.messages_SponsoredMessages) {
                    TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) tLObject;
                    if (messages_sponsoredmessages.messages.isEmpty()) {
                        num3 = null;
                    } else {
                        if ((messages_sponsoredmessages instanceof TLRPC.TL_messages_sponsoredMessages) && (messages_sponsoredmessages.flags & 1) > 0) {
                            num4 = Integer.valueOf(messages_sponsoredmessages.posts_between);
                        }
                        ArrayList arrayList = new ArrayList();
                        an.h3(new md7(wp7Var, messages_sponsoredmessages, (byte) 19));
                        dv6 dv6Var = new dv6();
                        dv6 dv6Var2 = new dv6();
                        for (int i2 = 0; i2 < messages_sponsoredmessages.users.size(); i2++) {
                            TLRPC.User user = messages_sponsoredmessages.users.get(i2);
                            dv6Var.k(user.id, user);
                        }
                        for (int i3 = 0; i3 < messages_sponsoredmessages.chats.size(); i3++) {
                            TLRPC.Chat chat = messages_sponsoredmessages.chats.get(i3);
                            dv6Var2.k(chat.id, chat);
                        }
                        int size = messages_sponsoredmessages.messages.size();
                        int i4 = -10000000;
                        dv6 dv6Var3 = dv6Var;
                        while (i < size) {
                            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = messages_sponsoredmessages.messages.get(i);
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            if (!tL_sponsoredMessage.entities.isEmpty()) {
                                tL_message.entities = tL_sponsoredMessage.entities;
                                tL_message.flags |= 128;
                            }
                            tL_message.peer_id = wp7Var.C1(j2);
                            tL_message.flags |= 256;
                            tL_message.date = wp7Var.getConnectionsManager().getCurrentTime();
                            int i5 = i4 - 1;
                            tL_message.id = i4;
                            tL_message.message = tL_sponsoredMessage.message;
                            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
                            if (messageMedia != null) {
                                tL_message.flags |= 512;
                            }
                            tL_message.media = messageMedia;
                            dv6 dv6Var4 = dv6Var3;
                            hh7 hh7Var = new hh7(wp7Var.currentAccount, (TLRPC.Message) tL_message, dv6Var4, dv6Var2, true, true);
                            hh7Var.R0 = tL_sponsoredMessage.random_id;
                            hh7Var.S0 = tL_sponsoredMessage.title;
                            hh7Var.T0 = tL_sponsoredMessage.url;
                            hh7Var.U0 = tL_sponsoredMessage.recommended;
                            hh7Var.V0 = tL_sponsoredMessage.photo;
                            hh7Var.W0 = tL_sponsoredMessage.sponsor_info;
                            hh7Var.X0 = tL_sponsoredMessage.additional_info;
                            hh7Var.Y0 = tL_sponsoredMessage.button_text;
                            hh7Var.b1 = tL_sponsoredMessage.can_report;
                            hh7Var.Z0 = tL_sponsoredMessage.color;
                            hh7Var.a1 = tL_sponsoredMessage.media;
                            hh7Var.Z5();
                            hh7Var.C2 = new ArrayList();
                            hh7Var.s0(true);
                            arrayList.add(hh7Var);
                            i++;
                            dv6Var3 = dv6Var4;
                            i4 = i5;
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
                an.h3(new fn7((Object) wp7Var, (Object) num, j2, (Object) tp7Var, (Object) num2, (byte) 9));
                break;
            case 1:
                wp7 wp7Var2 = (wp7) this.b;
                long j3 = this.c;
                uja ujaVar = (uja) this.d;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    wp7Var2.j4(tL_contacts_found.chats, false);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < tL_contacts_found.chats.size(); i6++) {
                        TLRPC.Chat chat2 = tL_contacts_found.chats.get(i6);
                        TLRPC.InputPeer p1 = wp7.p1(chat2);
                        if (chat2.id != j3 && xg2.R(chat2)) {
                            arrayList2.add(p1);
                        }
                    }
                    an.h3(new y20(ujaVar, arrayList2, (byte) 12));
                    break;
                }
                break;
            case 2:
                ((ConferenceCall) this.b).lambda$requestLastBlock$3(this.c, (Runnable) this.d, tLObject, tL_error);
                break;
            case 3:
                wp7 wp7Var3 = (wp7) this.b;
                long j4 = this.c;
                a56 a56Var = (a56) this.d;
                String str = LaunchActivity.I1;
                an.h3(new dn7(tLObject, wp7Var3, j4, a56Var));
                break;
            case 4:
                c57 c57Var = (c57) this.b;
                long j5 = this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    c57.P1(messages_messages.messages);
                    if (!messages_messages.messages.isEmpty()) {
                        lz5.T(messages_messages.messages);
                        c57Var.n(messages_messages.messages, messages_messages.users, messages_messages.chats, false, false);
                        c57Var.getMessagesStorage().r1(messages_messages.users, messages_messages.chats, true, true);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        if (!arrayList4.isEmpty()) {
                            c57Var.getMessagesStorage().a.b(new xo6((Object) c57Var, (Object) arrayList4, j5, (byte) 2));
                            break;
                        }
                    }
                }
                c57Var.getMessagesStorage().j2(j5, arrayList3, false, -1, 0, false, null);
                break;
            case 5:
                wp7 wp7Var4 = (wp7) this.b;
                long j6 = this.c;
                y9d y9dVar = (y9d) this.d;
                if (tLObject != null) {
                    wp7Var4.f4((TLRPC.Updates) tLObject, false);
                    TLRPC.ChatFull P0 = wp7Var4.P0(j6);
                    if (P0 != null) {
                        if (P0 instanceof TLRPC.TL_chatFull) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof TLRPC.TL_channelFull) {
                            P0.flags |= TLObject.FLAG_30;
                        }
                        P0.available_reactions = y9dVar.available_reactions;
                        wp7Var4.getMessagesStorage().T1(P0, false);
                    }
                    an.h3(new mk7(wp7Var4, j6, (byte) 16));
                    break;
                }
                break;
            case 6:
                wp7 wp7Var5 = (wp7) this.b;
                long j7 = this.c;
                u5d u5dVar = (u5d) this.d;
                if (tLObject != null) {
                    elc elcVar = (elc) tLObject;
                    dv6 dv6Var5 = new dv6();
                    dv6 dv6Var6 = new dv6();
                    dv6 dv6Var7 = new dv6();
                    SparseIntArray sparseIntArray = (SparseIntArray) dv6Var5.f(j7);
                    SparseIntArray sparseIntArray2 = (SparseIntArray) dv6Var6.f(j7);
                    SparseArray sparseArray = (SparseArray) dv6Var7.f(j7);
                    for (int i7 = 0; i7 < u5dVar.id.size() && i7 < elcVar.views.size(); i7++) {
                        TLRPC.TL_messageViews tL_messageViews = elcVar.views.get(i7);
                        if ((tL_messageViews.flags & 1) != 0) {
                            if (sparseIntArray == null) {
                                sparseIntArray = new SparseIntArray();
                                dv6Var5.k(j7, sparseIntArray);
                            }
                            sparseIntArray.put(u5dVar.id.get(i7).intValue(), tL_messageViews.views);
                        }
                        if ((tL_messageViews.flags & 2) != 0) {
                            if (sparseIntArray2 == null) {
                                sparseIntArray2 = new SparseIntArray();
                                dv6Var6.k(j7, sparseIntArray2);
                            }
                            sparseIntArray2.put(u5dVar.id.get(i7).intValue(), tL_messageViews.forwards);
                        }
                        if ((tL_messageViews.flags & 4) != 0) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                                dv6Var7.k(j7, sparseArray);
                            }
                            sparseArray.put(u5dVar.id.get(i7).intValue(), tL_messageViews.replies);
                        }
                    }
                    wp7Var5.getMessagesStorage().r1(elcVar.users, elcVar.chats, true, true);
                    wp7Var5.getMessagesStorage().f1(dv6Var5, dv6Var6, dv6Var7, false);
                    an.h3(new i75((Object) wp7Var5, (Object) elcVar, (Object) dv6Var5, (Object) dv6Var6, (Object) dv6Var7, (byte) 27));
                    break;
                }
                break;
            case 7:
                wp7 wp7Var6 = (wp7) this.b;
                qxc qxcVar = (qxc) this.d;
                long j8 = this.c;
                if (tL_error != null) {
                    an.h3(new t47((Object) wp7Var6, (Object) tL_error, (Object) qxcVar, b));
                    break;
                } else if (tLObject instanceof clc) {
                    clc clcVar = (clc) tLObject;
                    wp7Var6.f4(clcVar.updates, false);
                    an.h3(new yi2((Object) wp7Var6, (Object) clcVar, j8, (byte) 4));
                    break;
                }
                break;
            case 8:
                wp7 wp7Var7 = (wp7) this.b;
                sh7 sh7Var = (sh7) this.d;
                long j9 = this.c;
                if (tLObject instanceof t1c) {
                    wp7Var7.V4 = (t1c) tLObject;
                    an.i3(new md7(wp7Var7, sh7Var, (byte) 21), Math.max(0L, 0 - (System.currentTimeMillis() - j9)));
                    break;
                } else {
                    wp7Var7.U4 = false;
                    break;
                }
            case 9:
                an.h3(new fn7(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 11));
                break;
            case 10:
                wp7 wp7Var8 = (wp7) this.b;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                long j10 = this.c;
                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                if (messages_messages2 != null) {
                    int i8 = messages_messages2.count;
                    if (i8 == 0) {
                        i8 = messages_messages2.messages.size();
                    }
                    int i9 = i8;
                    ms7 messagesStorage = wp7Var8.getMessagesStorage();
                    messagesStorage.a.b(new cr7(messagesStorage, 0L, -inputPeer.channel_id, i9, (byte) 1));
                }
                if (j10 != 0) {
                    wp7Var8.getMessagesStorage().v1(j10);
                    break;
                }
                break;
            case 11:
                an.h3(new dn7(this.b, (Object) tLObject, this.c, this.d, (byte) 18));
                break;
            case 12:
                wp7 wp7Var9 = (wp7) this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                long j11 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages3 = (TLRPC.messages_Messages) tLObject;
                    wp7Var9.w4(messages_messages3.messages, dialog.id);
                    if (messages_messages3.messages.isEmpty()) {
                        an.h3(new bo7(wp7Var9, dialog, false ? 1 : 0));
                    } else {
                        if (z31.a) {
                            lk4.b("checkLastDialogMessage for " + dialog.id + " has message");
                        }
                        TLRPC.TL_messages_dialogs tL_messages_dialogs = new TLRPC.TL_messages_dialogs();
                        TLRPC.Message message = messages_messages3.messages.get(0);
                        TLRPC.TL_dialog tL_dialog = new TLRPC.TL_dialog();
                        tL_dialog.flags = dialog.flags;
                        tL_dialog.top_message = message.id;
                        tL_dialog.last_message_date = message.date;
                        tL_dialog.notify_settings = dialog.notify_settings;
                        tL_dialog.pts = dialog.pts;
                        tL_dialog.unread_count = dialog.unread_count;
                        tL_dialog.unread_mark = dialog.unread_mark;
                        tL_dialog.unread_mentions_count = dialog.unread_mentions_count;
                        tL_dialog.unread_reactions_count = dialog.unread_reactions_count;
                        tL_dialog.unread_poll_votes_count = dialog.unread_poll_votes_count;
                        tL_dialog.read_inbox_max_id = dialog.read_inbox_max_id;
                        tL_dialog.read_outbox_max_id = dialog.read_outbox_max_id;
                        tL_dialog.pinned = dialog.pinned;
                        tL_dialog.pinnedNum = dialog.pinnedNum;
                        tL_dialog.folder_id = dialog.folder_id;
                        tL_dialog.spam = wp7Var9.v2(dialog.id);
                        long j12 = dialog.id;
                        tL_dialog.id = j12;
                        message.dialog_id = j12;
                        tL_messages_dialogs.users.addAll(messages_messages3.users);
                        tL_messages_dialogs.chats.addAll(messages_messages3.chats);
                        tL_messages_dialogs.dialogs.add(tL_dialog);
                        tL_messages_dialogs.messages.addAll(messages_messages3.messages);
                        tL_messages_dialogs.count = 1;
                        Utilities.d.b(new an7((Object) wp7Var9, z, (Object) tL_messages_dialogs, (byte) (false ? 1 : 0)));
                        wp7Var9.getMessagesStorage().o1(messages_messages3.messages, true, true, false, wp7Var9.getDownloadController().l(), true, 0, 0L);
                    }
                }
                if (j11 != 0) {
                    wp7Var9.getMessagesStorage().v1(j11);
                }
                an.h3(new bo7(wp7Var9, dialog, b));
                break;
            case 13:
                wp7 wp7Var10 = (wp7) this.b;
                long j13 = this.c;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.d;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (!tL_messages_peerDialogs.dialogs.isEmpty() && !tL_messages_peerDialogs.chats.isEmpty()) {
                        TLRPC.TL_dialog tL_dialog2 = (TLRPC.TL_dialog) tL_messages_peerDialogs.dialogs.get(0);
                        TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs2.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                        tL_messages_dialogs2.messages.addAll(tL_messages_peerDialogs.messages);
                        tL_messages_dialogs2.users.addAll(tL_messages_peerDialogs.users);
                        tL_messages_dialogs2.chats.addAll(tL_messages_peerDialogs.chats);
                        j = j13;
                        wp7Var10.a4(tL_messages_dialogs2, null, null, tL_dialog2.folder_id, 0, 1, wp7Var10.M4, false, false, false);
                        if (j != 0) {
                            wp7Var10.getMessagesStorage().v1(j);
                        }
                        wp7Var10.X0.e(chat3.id);
                        break;
                    }
                }
                j = j13;
                if (j != 0) {
                }
                wp7Var10.X0.e(chat3.id);
                break;
            case 14:
                final rj9 rj9Var = (rj9) this.b;
                long j14 = this.c;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.d;
                int i10 = rj9Var.f;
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
                            if (j14 != l.longValue()) {
                                arrayList5.add(l);
                                arrayList6.add(0);
                            }
                        } else if (obj instanceof c6c) {
                            c6c c6cVar = (c6c) obj;
                            long j15 = c6cVar.user_id;
                            int i12 = c6cVar.date;
                            if (j14 != j15) {
                                arrayList5.add(Long.valueOf(j15));
                                arrayList6.add(Integer.valueOf(i12));
                            }
                        }
                    }
                    arrayList5.add(Long.valueOf(j14));
                    arrayList6.add(0);
                    final ArrayList arrayList8 = new ArrayList();
                    final eg9 eg9Var = new eg9(rj9Var, arrayList8, (byte) 10);
                    if (xg2.T(chat4)) {
                        oxc oxcVar = new oxc();
                        oxcVar.limit = wp7.w1(i10).r4.d1.f();
                        oxcVar.offset = 0;
                        oxcVar.filter = new TLRPC.TL_channelParticipantsRecent();
                        oxcVar.channel = wp7.w1(i10).j1(chat4.id);
                        final byte b2 = 0;
                        ConnectionsManager.getInstance(i10).sendRequest(oxcVar, new RequestDelegate() { // from class: oj9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b2) {
                                    case 0:
                                        final byte b3 = 0;
                                        final rj9 rj9Var2 = rj9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final eg9 eg9Var2 = eg9Var;
                                        an.h3(new Runnable() { // from class: pj9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b4 = b3;
                                                eg9 eg9Var3 = eg9Var2;
                                                ArrayList arrayList12 = arrayList11;
                                                ArrayList arrayList13 = arrayList10;
                                                ArrayList arrayList14 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                rj9 rj9Var3 = rj9Var2;
                                                switch (b4) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            hhc hhcVar = (hhc) tLObject3;
                                                            for (int i13 = 0; i13 < hhcVar.users.size(); i13++) {
                                                                TLRPC.User user2 = hhcVar.users.get(i13);
                                                                wp7.w1(rj9Var3.f).p4(user2, false, false);
                                                                int indexOf = arrayList14.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList13.add(new qj9(((Integer) arrayList12.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        eg9Var3.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            tjc tjcVar = (tjc) tLObject3;
                                                            for (int i14 = 0; i14 < tjcVar.users.size(); i14++) {
                                                                TLRPC.User user3 = tjcVar.users.get(i14);
                                                                wp7.w1(rj9Var3.f).p4(user3, false, false);
                                                                int indexOf2 = arrayList14.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList13.add(new qj9(((Integer) arrayList12.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        eg9Var3.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final rj9 rj9Var3 = rj9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final eg9 eg9Var3 = eg9Var;
                                        an.h3(new Runnable() { // from class: pj9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                eg9 eg9Var32 = eg9Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                rj9 rj9Var32 = rj9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            hhc hhcVar = (hhc) tLObject3;
                                                            for (int i13 = 0; i13 < hhcVar.users.size(); i13++) {
                                                                TLRPC.User user2 = hhcVar.users.get(i13);
                                                                wp7.w1(rj9Var32.f).p4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new qj9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        eg9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            tjc tjcVar = (tjc) tLObject3;
                                                            for (int i14 = 0; i14 < tjcVar.users.size(); i14++) {
                                                                TLRPC.User user3 = tjcVar.users.get(i14);
                                                                wp7.w1(rj9Var32.f).p4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new qj9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        eg9Var32.run();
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
                        k5dVar.chat_id = chat4.id;
                        final byte b3 = 1;
                        ConnectionsManager.getInstance(i10).sendRequest(k5dVar, new RequestDelegate() { // from class: oj9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b3) {
                                    case 0:
                                        final byte b32 = 0;
                                        final rj9 rj9Var2 = rj9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final eg9 eg9Var2 = eg9Var;
                                        an.h3(new Runnable() { // from class: pj9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b32;
                                                eg9 eg9Var32 = eg9Var2;
                                                ArrayList arrayList122 = arrayList11;
                                                ArrayList arrayList132 = arrayList10;
                                                ArrayList arrayList142 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                rj9 rj9Var32 = rj9Var2;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            hhc hhcVar = (hhc) tLObject3;
                                                            for (int i13 = 0; i13 < hhcVar.users.size(); i13++) {
                                                                TLRPC.User user2 = hhcVar.users.get(i13);
                                                                wp7.w1(rj9Var32.f).p4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new qj9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        eg9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            tjc tjcVar = (tjc) tLObject3;
                                                            for (int i14 = 0; i14 < tjcVar.users.size(); i14++) {
                                                                TLRPC.User user3 = tjcVar.users.get(i14);
                                                                wp7.w1(rj9Var32.f).p4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new qj9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        eg9Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final rj9 rj9Var3 = rj9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final eg9 eg9Var3 = eg9Var;
                                        an.h3(new Runnable() { // from class: pj9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                eg9 eg9Var32 = eg9Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                rj9 rj9Var32 = rj9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            hhc hhcVar = (hhc) tLObject3;
                                                            for (int i13 = 0; i13 < hhcVar.users.size(); i13++) {
                                                                TLRPC.User user2 = hhcVar.users.get(i13);
                                                                wp7.w1(rj9Var32.f).p4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new qj9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        eg9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            tjc tjcVar = (tjc) tLObject3;
                                                            for (int i14 = 0; i14 < tjcVar.users.size(); i14++) {
                                                                TLRPC.User user3 = tjcVar.users.get(i14);
                                                                wp7.w1(rj9Var32.f).p4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new qj9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        eg9Var32.run();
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
                y6a y6aVar = (y6a) this.b;
                int[] iArr = (int[]) this.d;
                long j16 = this.c;
                int i13 = y6aVar.e;
                if (tLObject instanceof TL_phone.groupParticipants) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject;
                    wp7.w1(i13).q4(groupparticipants.users, false);
                    wp7.w1(i13).j4(groupparticipants.chats, false);
                    if (y6aVar.S != null) {
                        aee.h(i13).e();
                        ArrayList arrayList9 = new ArrayList();
                        for (int i14 : iArr) {
                            ArrayList<TLRPC.GroupCallParticipant> arrayList10 = groupparticipants.participants;
                            int size3 = arrayList10.size();
                            int i15 = 0;
                            while (true) {
                                if (i15 < size3) {
                                    TLRPC.GroupCallParticipant groupCallParticipant = arrayList10.get(i15);
                                    i15++;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = groupCallParticipant;
                                    if (groupCallParticipant2.source == i14) {
                                        arrayList9.add(new VoIPService.RequestedParticipant(groupCallParticipant2, i14));
                                    }
                                }
                            }
                        }
                        y6aVar.S.onMediaDescriptionAvailable(j16, (VoIPService.RequestedParticipant[]) arrayList9.toArray(new VoIPService.RequestedParticipant[0]));
                        break;
                    }
                }
                break;
            case 16:
                an.h3(new fn7(this.b, this.d, (Object) tLObject, this.c, (Object) tL_error, (byte) 16));
                break;
            case 17:
                an.h3(new oh9(this.b, (Object) tLObject, this.c, this.d, (byte) 9));
                break;
            case 18:
                rfb rfbVar = (rfb) this.d;
                wp7 wp7Var11 = (wp7) this.b;
                long j17 = this.c;
                rfbVar.getClass();
                an.h3(new fn7(rfbVar, tLObject, wp7Var11, tL_error, j17));
                break;
            case 19:
                h1e h1eVar = (h1e) this.b;
                long j18 = this.c;
                p2e p2eVar = (p2e) this.d;
                h1eVar.getClass();
                an.h3(new oh9((Object) h1eVar, (Object) tLObject, j18, (Object) p2eVar, (byte) 16));
                break;
            case 20:
                an.h3(new fn7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 23));
                break;
            default:
                an.h3(new fn7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 22));
                break;
        }
    }

    public /* synthetic */ kl7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ kl7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
