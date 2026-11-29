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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ta7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ta7(c0b c0bVar, ye7 ye7Var, long j) {
        this.a = (byte) 18;
        this.d = c0bVar;
        this.b = ye7Var;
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
        byte b = 8;
        byte b2 = 1;
        int i = 0;
        switch (this.a) {
            case 0:
                ye7 ye7Var = (ye7) this.b;
                long j2 = this.c;
                ve7 ve7Var = (ve7) this.d;
                ye7Var.getClass();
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
                        hm.c3(new sa7(ye7Var, messages_sponsoredmessages, (byte) 5));
                        zj6 zj6Var = new zj6();
                        zj6 zj6Var2 = new zj6();
                        for (int i2 = 0; i2 < messages_sponsoredmessages.users.size(); i2++) {
                            TLRPC.User user = messages_sponsoredmessages.users.get(i2);
                            zj6Var.k(user.id, user);
                        }
                        for (int i3 = 0; i3 < messages_sponsoredmessages.chats.size(); i3++) {
                            TLRPC.Chat chat = messages_sponsoredmessages.chats.get(i3);
                            zj6Var2.k(chat.id, chat);
                        }
                        int size = messages_sponsoredmessages.messages.size();
                        int i4 = -10000000;
                        zj6 zj6Var3 = zj6Var;
                        while (i < size) {
                            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = messages_sponsoredmessages.messages.get(i);
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            if (!tL_sponsoredMessage.entities.isEmpty()) {
                                tL_message.entities = tL_sponsoredMessage.entities;
                                tL_message.flags |= 128;
                            }
                            tL_message.peer_id = ye7Var.z1(j2);
                            tL_message.flags |= 256;
                            tL_message.date = ye7Var.getConnectionsManager().getCurrentTime();
                            int i5 = i4 - 1;
                            tL_message.id = i4;
                            tL_message.message = tL_sponsoredMessage.message;
                            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
                            if (messageMedia != null) {
                                tL_message.flags |= 512;
                            }
                            tL_message.media = messageMedia;
                            zj6 zj6Var4 = zj6Var3;
                            s67 s67Var = new s67(ye7Var.currentAccount, (TLRPC.Message) tL_message, zj6Var4, zj6Var2, true, true);
                            s67Var.R0 = tL_sponsoredMessage.random_id;
                            s67Var.S0 = tL_sponsoredMessage.title;
                            s67Var.T0 = tL_sponsoredMessage.url;
                            s67Var.U0 = tL_sponsoredMessage.recommended;
                            s67Var.V0 = tL_sponsoredMessage.photo;
                            s67Var.W0 = tL_sponsoredMessage.sponsor_info;
                            s67Var.X0 = tL_sponsoredMessage.additional_info;
                            s67Var.Y0 = tL_sponsoredMessage.button_text;
                            s67Var.b1 = tL_sponsoredMessage.can_report;
                            s67Var.Z0 = tL_sponsoredMessage.color;
                            s67Var.a1 = tL_sponsoredMessage.media;
                            s67Var.K5();
                            s67Var.B2 = new ArrayList();
                            s67Var.r0(true);
                            arrayList.add(s67Var);
                            i++;
                            zj6Var3 = zj6Var4;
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
                hm.c3(new ic7((Object) ye7Var, (Object) num, j2, (Object) ve7Var, (Object) num2, (byte) 9));
                break;
            case 1:
                ye7 ye7Var2 = (ye7) this.b;
                long j3 = this.c;
                i5a i5aVar = (i5a) this.d;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ye7Var2.d4(tL_contacts_found.chats, false);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < tL_contacts_found.chats.size(); i6++) {
                        TLRPC.Chat chat2 = tL_contacts_found.chats.get(i6);
                        TLRPC.InputPeer m1 = ye7.m1(chat2);
                        if (chat2.id != j3 && de2.R(chat2)) {
                            arrayList2.add(m1);
                        }
                    }
                    hm.c3(new x30(i5aVar, arrayList2, (byte) 10));
                    break;
                }
                break;
            case 2:
                ((ConferenceCall) this.b).lambda$requestLastBlock$3(this.c, (Runnable) this.d, tLObject, tL_error);
                break;
            case 3:
                ye7 ye7Var3 = (ye7) this.b;
                long j4 = this.c;
                gu5 gu5Var = (gu5) this.d;
                String str = LaunchActivity.C1;
                hm.c3(new gc7(tLObject, ye7Var3, j4, gu5Var));
                break;
            case 4:
                iu6 iu6Var = (iu6) this.b;
                long j5 = this.c;
                TLRPC.TL_messages_getMessages tL_messages_getMessages = (TLRPC.TL_messages_getMessages) this.d;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    iu6.O1(messages_messages.messages);
                    if (!messages_messages.messages.isEmpty()) {
                        dp5.S(messages_messages.messages);
                        iu6Var.m(messages_messages.messages, messages_messages.users, messages_messages.chats, false, false);
                        iu6Var.getMessagesStorage().n1(messages_messages.users, messages_messages.chats, true, true);
                        ArrayList<TLRPC.Message> arrayList3 = messages_messages.messages;
                        if (!arrayList3.isEmpty()) {
                            iu6Var.getMessagesStorage().a.c(new as6((Object) iu6Var, (Object) arrayList3, j5, (byte) 1));
                            break;
                        }
                    }
                }
                iu6Var.getMessagesStorage().e2(j5, tL_messages_getMessages.id, false, -1, 0, false, null);
                break;
            case 5:
                ye7 ye7Var4 = (ye7) this.b;
                long j6 = this.c;
                TLRPC.TL_messages_setChatAvailableReactions tL_messages_setChatAvailableReactions = (TLRPC.TL_messages_setChatAvailableReactions) this.d;
                if (tLObject != null) {
                    ye7Var4.Z3((TLRPC.Updates) tLObject, false);
                    TLRPC.ChatFull O0 = ye7Var4.O0(j6);
                    if (O0 != null) {
                        if (O0 instanceof TLRPC.TL_chatFull) {
                            O0.flags |= 262144;
                        }
                        if (O0 instanceof TLRPC.TL_channelFull) {
                            O0.flags |= TLObject.FLAG_30;
                        }
                        O0.available_reactions = tL_messages_setChatAvailableReactions.available_reactions;
                        ye7Var4.getMessagesStorage().P1(O0, false);
                    }
                    hm.c3(new w97(ye7Var4, j6, (byte) 16));
                    break;
                }
                break;
            case 6:
                ye7 ye7Var5 = (ye7) this.b;
                long j7 = this.c;
                TLRPC.TL_messages_getMessagesViews tL_messages_getMessagesViews = (TLRPC.TL_messages_getMessagesViews) this.d;
                if (tLObject != null) {
                    TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) tLObject;
                    zj6 zj6Var5 = new zj6();
                    zj6 zj6Var6 = new zj6();
                    zj6 zj6Var7 = new zj6();
                    SparseIntArray sparseIntArray = (SparseIntArray) zj6Var5.f(j7);
                    SparseIntArray sparseIntArray2 = (SparseIntArray) zj6Var6.f(j7);
                    SparseArray sparseArray = (SparseArray) zj6Var7.f(j7);
                    for (int i7 = 0; i7 < tL_messages_getMessagesViews.id.size() && i7 < tL_messages_messageViews.views.size(); i7++) {
                        TLRPC.TL_messageViews tL_messageViews = tL_messages_messageViews.views.get(i7);
                        if ((tL_messageViews.flags & 1) != 0) {
                            if (sparseIntArray == null) {
                                sparseIntArray = new SparseIntArray();
                                zj6Var5.k(j7, sparseIntArray);
                            }
                            sparseIntArray.put(tL_messages_getMessagesViews.id.get(i7).intValue(), tL_messageViews.views);
                        }
                        if ((tL_messageViews.flags & 2) != 0) {
                            if (sparseIntArray2 == null) {
                                sparseIntArray2 = new SparseIntArray();
                                zj6Var6.k(j7, sparseIntArray2);
                            }
                            sparseIntArray2.put(tL_messages_getMessagesViews.id.get(i7).intValue(), tL_messageViews.forwards);
                        }
                        if ((tL_messageViews.flags & 4) != 0) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                                zj6Var7.k(j7, sparseArray);
                            }
                            sparseArray.put(tL_messages_getMessagesViews.id.get(i7).intValue(), tL_messageViews.replies);
                        }
                    }
                    ye7Var5.getMessagesStorage().n1(tL_messages_messageViews.users, tL_messages_messageViews.chats, true, true);
                    ye7Var5.getMessagesStorage().b1(zj6Var5, zj6Var6, zj6Var7, false);
                    hm.c3(new my4((Object) ye7Var5, (Object) tL_messages_messageViews, (Object) zj6Var5, (Object) zj6Var6, (Object) zj6Var7, (byte) 25));
                    break;
                }
                break;
            case 7:
                ye7 ye7Var6 = (ye7) this.b;
                TLRPC.TL_channels_inviteToChannel tL_channels_inviteToChannel = (TLRPC.TL_channels_inviteToChannel) this.d;
                long j8 = this.c;
                if (tL_error != null) {
                    hm.c3(new bu6((Object) ye7Var6, (Object) tL_error, (Object) tL_channels_inviteToChannel, b2));
                    break;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    ye7Var6.Z3(tL_messages_invitedUsers.updates, false);
                    hm.c3(new ag2((Object) ye7Var6, (Object) tL_messages_invitedUsers, j8, (byte) 4));
                    break;
                }
                break;
            case 8:
                ye7 ye7Var7 = (ye7) this.b;
                nk7 nk7Var = (nk7) this.d;
                long j9 = this.c;
                if (tLObject instanceof TLRPC.TL_exportedContactToken) {
                    ye7Var7.O4 = (TLRPC.TL_exportedContactToken) tLObject;
                    hm.d3(new sa7(ye7Var7, nk7Var, b), Math.max(0L, 0 - (System.currentTimeMillis() - j9)));
                    break;
                } else {
                    ye7Var7.N4 = false;
                    break;
                }
            case 9:
                hm.c3(new ic7(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 10));
                break;
            case 10:
                ye7 ye7Var8 = (ye7) this.b;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                long j10 = this.c;
                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                if (messages_messages2 != null) {
                    int i8 = messages_messages2.count;
                    if (i8 == 0) {
                        i8 = messages_messages2.messages.size();
                    }
                    int i9 = i8;
                    nh7 messagesStorage = ye7Var8.getMessagesStorage();
                    messagesStorage.a.c(new eg7(messagesStorage, 0L, -inputPeer.channel_id, i9, (byte) 1));
                }
                if (j10 != 0) {
                    ye7Var8.getMessagesStorage().r1(j10);
                    break;
                }
                break;
            case 11:
                hm.c3(new gc7(this.b, (Object) tLObject, this.c, this.d, (byte) 15));
                break;
            case 12:
                ye7 ye7Var9 = (ye7) this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                long j11 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages3 = (TLRPC.messages_Messages) tLObject;
                    ye7Var9.q4(messages_messages3.messages, dialog.id);
                    if (messages_messages3.messages.isEmpty()) {
                        hm.c3(new cd7(ye7Var9, dialog, false ? 1 : 0));
                    } else {
                        if (f21.a) {
                            fd4.b("checkLastDialogMessage for " + dialog.id + " has message");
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
                        tL_dialog.spam = ye7Var9.s2(dialog.id);
                        long j12 = dialog.id;
                        tL_dialog.id = j12;
                        message.dialog_id = j12;
                        tL_messages_dialogs.users.addAll(messages_messages3.users);
                        tL_messages_dialogs.chats.addAll(messages_messages3.chats);
                        tL_messages_dialogs.dialogs.add(tL_dialog);
                        tL_messages_dialogs.messages.addAll(messages_messages3.messages);
                        tL_messages_dialogs.count = 1;
                        Utilities.d.c(new ec7((Object) ye7Var9, false ? 1 : 0, (Object) tL_messages_dialogs, (byte) (false ? 1 : 0)));
                        ye7Var9.getMessagesStorage().k1(messages_messages3.messages, true, true, false, ye7Var9.getDownloadController().l(), true, 0, 0L);
                    }
                }
                if (j11 != 0) {
                    ye7Var9.getMessagesStorage().r1(j11);
                }
                hm.c3(new cd7(ye7Var9, dialog, b2));
                break;
            case 13:
                ye7 ye7Var10 = (ye7) this.b;
                long j13 = this.c;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.d;
                if (tLObject != null) {
                    TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) tLObject;
                    if (!tL_messages_peerDialogs.dialogs.isEmpty() && !tL_messages_peerDialogs.chats.isEmpty()) {
                        TLRPC.TL_dialog tL_dialog2 = (TLRPC.TL_dialog) tL_messages_peerDialogs.dialogs.get(0);
                        j = j13;
                        TLRPC.TL_messages_dialogs tL_messages_dialogs2 = new TLRPC.TL_messages_dialogs();
                        tL_messages_dialogs2.dialogs.addAll(tL_messages_peerDialogs.dialogs);
                        tL_messages_dialogs2.messages.addAll(tL_messages_peerDialogs.messages);
                        tL_messages_dialogs2.users.addAll(tL_messages_peerDialogs.users);
                        tL_messages_dialogs2.chats.addAll(tL_messages_peerDialogs.chats);
                        ye7Var10.U3(tL_messages_dialogs2, null, null, tL_dialog2.folder_id, 0, 1, ye7Var10.F4, false, false, false);
                        if (j != 0) {
                            ye7Var10.getMessagesStorage().r1(j);
                        }
                        ye7Var10.S0.e(chat3.id);
                        break;
                    }
                }
                j = j13;
                if (j != 0) {
                }
                ye7Var10.S0.e(chat3.id);
                break;
            case 14:
                final r59 r59Var = (r59) this.b;
                long j14 = this.c;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.d;
                int i10 = r59Var.f;
                if (tLObject instanceof Vector) {
                    final ArrayList arrayList4 = new ArrayList();
                    final ArrayList arrayList5 = new ArrayList();
                    ArrayList<T> arrayList6 = ((Vector) tLObject).objects;
                    int size2 = arrayList6.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj = arrayList6.get(i11);
                        i11++;
                        if (obj instanceof Long) {
                            Long l = (Long) obj;
                            if (j14 != l.longValue()) {
                                arrayList4.add(l);
                                arrayList5.add(0);
                            }
                        } else if (obj instanceof TLRPC.TL_readParticipantDate) {
                            TLRPC.TL_readParticipantDate tL_readParticipantDate = (TLRPC.TL_readParticipantDate) obj;
                            long j15 = tL_readParticipantDate.user_id;
                            int i12 = tL_readParticipantDate.date;
                            if (j14 != j15) {
                                arrayList4.add(Long.valueOf(j15));
                                arrayList5.add(Integer.valueOf(i12));
                            }
                        }
                    }
                    arrayList4.add(Long.valueOf(j14));
                    arrayList5.add(0);
                    final ArrayList arrayList7 = new ArrayList();
                    final d29 d29Var = new d29(r59Var, arrayList7, b);
                    if (de2.T(chat4)) {
                        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
                        tL_channels_getParticipants.limit = ye7.t1(i10).m4.V0.f();
                        tL_channels_getParticipants.offset = 0;
                        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                        tL_channels_getParticipants.channel = ye7.t1(i10).i1(chat4.id);
                        final byte b3 = 0;
                        ConnectionsManager.getInstance(i10).sendRequest(tL_channels_getParticipants, new RequestDelegate() { // from class: n59
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b3) {
                                    case 0:
                                        final byte b4 = 0;
                                        final r59 r59Var2 = r59Var;
                                        final ArrayList arrayList8 = arrayList4;
                                        final ArrayList arrayList9 = arrayList7;
                                        final ArrayList arrayList10 = arrayList5;
                                        final d29 d29Var2 = d29Var;
                                        hm.c3(new Runnable() { // from class: o59
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b5 = b4;
                                                d29 d29Var3 = d29Var2;
                                                ArrayList arrayList11 = arrayList10;
                                                ArrayList arrayList12 = arrayList9;
                                                ArrayList arrayList13 = arrayList8;
                                                TLObject tLObject3 = tLObject2;
                                                r59 r59Var3 = r59Var2;
                                                switch (b5) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                ye7.t1(r59Var3.f).j4(user2, false, false);
                                                                int indexOf = arrayList13.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList12.add(new q59(((Integer) arrayList11.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        d29Var3.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                ye7.t1(r59Var3.f).j4(user3, false, false);
                                                                int indexOf2 = arrayList13.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList12.add(new q59(((Integer) arrayList11.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        d29Var3.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b5 = 1;
                                        final r59 r59Var3 = r59Var;
                                        final ArrayList arrayList11 = arrayList4;
                                        final ArrayList arrayList12 = arrayList7;
                                        final ArrayList arrayList13 = arrayList5;
                                        final d29 d29Var3 = d29Var;
                                        hm.c3(new Runnable() { // from class: o59
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b5;
                                                d29 d29Var32 = d29Var3;
                                                ArrayList arrayList112 = arrayList13;
                                                ArrayList arrayList122 = arrayList12;
                                                ArrayList arrayList132 = arrayList11;
                                                TLObject tLObject3 = tLObject2;
                                                r59 r59Var32 = r59Var3;
                                                switch (b52) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                ye7.t1(r59Var32.f).j4(user2, false, false);
                                                                int indexOf = arrayList132.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList122.add(new q59(((Integer) arrayList112.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        d29Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                ye7.t1(r59Var32.f).j4(user3, false, false);
                                                                int indexOf2 = arrayList132.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList122.add(new q59(((Integer) arrayList112.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        d29Var32.run();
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
                        TLRPC.TL_messages_getFullChat tL_messages_getFullChat = new TLRPC.TL_messages_getFullChat();
                        tL_messages_getFullChat.chat_id = chat4.id;
                        final byte b4 = 1;
                        ConnectionsManager.getInstance(i10).sendRequest(tL_messages_getFullChat, new RequestDelegate() { // from class: n59
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b4) {
                                    case 0:
                                        final byte b42 = 0;
                                        final r59 r59Var2 = r59Var;
                                        final ArrayList arrayList8 = arrayList4;
                                        final ArrayList arrayList9 = arrayList7;
                                        final ArrayList arrayList10 = arrayList5;
                                        final d29 d29Var2 = d29Var;
                                        hm.c3(new Runnable() { // from class: o59
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b42;
                                                d29 d29Var32 = d29Var2;
                                                ArrayList arrayList112 = arrayList10;
                                                ArrayList arrayList122 = arrayList9;
                                                ArrayList arrayList132 = arrayList8;
                                                TLObject tLObject3 = tLObject2;
                                                r59 r59Var32 = r59Var2;
                                                switch (b52) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                ye7.t1(r59Var32.f).j4(user2, false, false);
                                                                int indexOf = arrayList132.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList122.add(new q59(((Integer) arrayList112.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        d29Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                ye7.t1(r59Var32.f).j4(user3, false, false);
                                                                int indexOf2 = arrayList132.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList122.add(new q59(((Integer) arrayList112.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        d29Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b5 = 1;
                                        final r59 r59Var3 = r59Var;
                                        final ArrayList arrayList11 = arrayList4;
                                        final ArrayList arrayList12 = arrayList7;
                                        final ArrayList arrayList13 = arrayList5;
                                        final d29 d29Var3 = d29Var;
                                        hm.c3(new Runnable() { // from class: o59
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b52 = b5;
                                                d29 d29Var32 = d29Var3;
                                                ArrayList arrayList112 = arrayList13;
                                                ArrayList arrayList122 = arrayList12;
                                                ArrayList arrayList132 = arrayList11;
                                                TLObject tLObject3 = tLObject2;
                                                r59 r59Var32 = r59Var3;
                                                switch (b52) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                ye7.t1(r59Var32.f).j4(user2, false, false);
                                                                int indexOf = arrayList132.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList122.add(new q59(((Integer) arrayList112.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        d29Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                ye7.t1(r59Var32.f).j4(user3, false, false);
                                                                int indexOf2 = arrayList132.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList122.add(new q59(((Integer) arrayList112.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        d29Var32.run();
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
                vs9 vs9Var = (vs9) this.b;
                int[] iArr = (int[]) this.d;
                long j16 = this.c;
                int i13 = vs9Var.e;
                if (tLObject instanceof TL_phone.groupParticipants) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject;
                    ye7.t1(i13).k4(groupparticipants.users, false);
                    ye7.t1(i13).d4(groupparticipants.chats, false);
                    if (vs9Var.P != null) {
                        aec.h(i13).e();
                        ArrayList arrayList8 = new ArrayList();
                        for (int i14 : iArr) {
                            ArrayList<TLRPC.GroupCallParticipant> arrayList9 = groupparticipants.participants;
                            int size3 = arrayList9.size();
                            int i15 = 0;
                            while (true) {
                                if (i15 < size3) {
                                    TLRPC.GroupCallParticipant groupCallParticipant = arrayList9.get(i15);
                                    i15++;
                                    TLRPC.GroupCallParticipant groupCallParticipant2 = groupCallParticipant;
                                    if (groupCallParticipant2.source == i14) {
                                        arrayList8.add(new VoIPService.RequestedParticipant(groupCallParticipant2, i14));
                                    }
                                }
                            }
                        }
                        vs9Var.P.onMediaDescriptionAvailable(j16, (VoIPService.RequestedParticipant[]) arrayList8.toArray(new VoIPService.RequestedParticipant[0]));
                        break;
                    }
                }
                break;
            case 16:
                hm.c3(new ic7(this.b, this.d, (Object) tLObject, this.c, (Object) tL_error, (byte) 16));
                break;
            case 17:
                hm.c3(new o39(this.b, (Object) tLObject, this.c, this.d, (byte) 9));
                break;
            case 18:
                c0b c0bVar = (c0b) this.d;
                ye7 ye7Var11 = (ye7) this.b;
                long j17 = this.c;
                c0bVar.getClass();
                hm.c3(new ic7(c0bVar, tLObject, ye7Var11, tL_error, j17));
                break;
            case 19:
                s1c s1cVar = (s1c) this.b;
                long j18 = this.c;
                e3c e3cVar = (e3c) this.d;
                s1cVar.getClass();
                hm.c3(new o39((Object) s1cVar, (Object) tLObject, j18, (Object) e3cVar, (byte) 15));
                break;
            case 20:
                hm.c3(new ic7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 23));
                break;
            default:
                hm.c3(new ic7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 22));
                break;
        }
    }

    public /* synthetic */ ta7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ ta7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
