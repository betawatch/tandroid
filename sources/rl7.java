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
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.tlgen.TLMethod_messages_getFullChat;
import org.telegram.tlgen.TLMethod_messages_getMessagesViews;
import org.telegram.tlgen.TLMethod_messages_setChatAvailableReactions;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class rl7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rl7(xfb xfbVar, cq7 cq7Var, long j) {
        this.a = (byte) 18;
        this.d = xfbVar;
        this.b = cq7Var;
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
                cq7 cq7Var = (cq7) this.b;
                long j2 = this.c;
                zp7 zp7Var = (zp7) this.d;
                cq7Var.getClass();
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
                        cn.g3(new td7(cq7Var, messages_sponsoredmessages, (byte) 18));
                        jv6 jv6Var = new jv6();
                        jv6 jv6Var2 = new jv6();
                        for (int i2 = 0; i2 < messages_sponsoredmessages.users.size(); i2++) {
                            TLRPC.User user = messages_sponsoredmessages.users.get(i2);
                            jv6Var.k(user.id, user);
                        }
                        for (int i3 = 0; i3 < messages_sponsoredmessages.chats.size(); i3++) {
                            TLRPC.Chat chat = messages_sponsoredmessages.chats.get(i3);
                            jv6Var2.k(chat.id, chat);
                        }
                        int size = messages_sponsoredmessages.messages.size();
                        int i4 = -10000000;
                        jv6 jv6Var3 = jv6Var;
                        while (i < size) {
                            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = messages_sponsoredmessages.messages.get(i);
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            if (!tL_sponsoredMessage.entities.isEmpty()) {
                                tL_message.entities = tL_sponsoredMessage.entities;
                                tL_message.flags |= 128;
                            }
                            tL_message.peer_id = cq7Var.C1(j2);
                            tL_message.flags |= 256;
                            tL_message.date = cq7Var.getConnectionsManager().getCurrentTime();
                            int i5 = i4 - 1;
                            tL_message.id = i4;
                            tL_message.message = tL_sponsoredMessage.message;
                            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
                            if (messageMedia != null) {
                                tL_message.flags |= 512;
                            }
                            tL_message.media = messageMedia;
                            jv6 jv6Var4 = jv6Var3;
                            qh7 qh7Var = new qh7(cq7Var.currentAccount, (TLRPC.Message) tL_message, jv6Var4, jv6Var2, true, true);
                            qh7Var.R0 = tL_sponsoredMessage.random_id;
                            qh7Var.S0 = tL_sponsoredMessage.title;
                            qh7Var.T0 = tL_sponsoredMessage.url;
                            qh7Var.U0 = tL_sponsoredMessage.recommended;
                            qh7Var.V0 = tL_sponsoredMessage.photo;
                            qh7Var.W0 = tL_sponsoredMessage.sponsor_info;
                            qh7Var.X0 = tL_sponsoredMessage.additional_info;
                            qh7Var.Y0 = tL_sponsoredMessage.button_text;
                            qh7Var.b1 = tL_sponsoredMessage.can_report;
                            qh7Var.Z0 = tL_sponsoredMessage.color;
                            qh7Var.a1 = tL_sponsoredMessage.media;
                            qh7Var.Z5();
                            qh7Var.C2 = new ArrayList();
                            qh7Var.s0(true);
                            arrayList.add(qh7Var);
                            i++;
                            jv6Var3 = jv6Var4;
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
                cn.g3(new dn7((Object) cq7Var, (Object) num, j2, (Object) zp7Var, (Object) num2, (byte) 9));
                break;
            case 1:
                cq7 cq7Var2 = (cq7) this.b;
                long j3 = this.c;
                bka bkaVar = (bka) this.d;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    cq7Var2.i4(tL_contacts_found.chats, false);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < tL_contacts_found.chats.size(); i6++) {
                        TLRPC.Chat chat2 = tL_contacts_found.chats.get(i6);
                        TLRPC.InputPeer p1 = cq7.p1(chat2);
                        if (chat2.id != j3 && fh2.R(chat2)) {
                            arrayList2.add(p1);
                        }
                    }
                    cn.g3(new a30(bkaVar, arrayList2, (byte) 12));
                    break;
                }
                break;
            case 2:
                ((ConferenceCall) this.b).lambda$requestLastBlock$3(this.c, (Runnable) this.d, tLObject, tL_error);
                break;
            case 3:
                cq7 cq7Var3 = (cq7) this.b;
                long j4 = this.c;
                h56 h56Var = (h56) this.d;
                String str = LaunchActivity.I1;
                cn.g3(new bn7(tLObject, cq7Var3, j4, h56Var));
                break;
            case 4:
                i57 i57Var = (i57) this.b;
                long j5 = this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    i57.P1(messages_messages.messages);
                    if (!messages_messages.messages.isEmpty()) {
                        sz5.T(messages_messages.messages);
                        i57Var.n(messages_messages.messages, messages_messages.users, messages_messages.chats, false, false);
                        i57Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        if (!arrayList4.isEmpty()) {
                            i57Var.getMessagesStorage().a.b(new dp6((Object) i57Var, (Object) arrayList4, j5, (byte) 3));
                            break;
                        }
                    }
                }
                i57Var.getMessagesStorage().i2(j5, arrayList3, false, -1, 0, false, null);
                break;
            case 5:
                cq7 cq7Var4 = (cq7) this.b;
                long j6 = this.c;
                TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = (TLMethod_messages_setChatAvailableReactions) this.d;
                if (tLObject != null) {
                    cq7Var4.e4((TLRPC.Updates) tLObject, false);
                    TLRPC.ChatFull P0 = cq7Var4.P0(j6);
                    if (P0 != null) {
                        if (P0 instanceof TLRPC.TL_chatFull) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof TLRPC.TL_channelFull) {
                            P0.flags |= TLObject.FLAG_30;
                        }
                        P0.available_reactions = tLMethod_messages_setChatAvailableReactions.available_reactions;
                        cq7Var4.getMessagesStorage().S1(P0, false);
                    }
                    cn.g3(new xk7(cq7Var4, j6, (byte) 15));
                    break;
                }
                break;
            case 6:
                cq7 cq7Var5 = (cq7) this.b;
                long j7 = this.c;
                TLMethod_messages_getMessagesViews tLMethod_messages_getMessagesViews = (TLMethod_messages_getMessagesViews) this.d;
                if (tLObject != null) {
                    TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) tLObject;
                    jv6 jv6Var5 = new jv6();
                    jv6 jv6Var6 = new jv6();
                    jv6 jv6Var7 = new jv6();
                    SparseIntArray sparseIntArray = (SparseIntArray) jv6Var5.f(j7);
                    SparseIntArray sparseIntArray2 = (SparseIntArray) jv6Var6.f(j7);
                    SparseArray sparseArray = (SparseArray) jv6Var7.f(j7);
                    for (int i7 = 0; i7 < tLMethod_messages_getMessagesViews.id.size() && i7 < tL_messages_messageViews.views.size(); i7++) {
                        TLRPC.TL_messageViews tL_messageViews = tL_messages_messageViews.views.get(i7);
                        if ((tL_messageViews.flags & 1) != 0) {
                            if (sparseIntArray == null) {
                                sparseIntArray = new SparseIntArray();
                                jv6Var5.k(j7, sparseIntArray);
                            }
                            sparseIntArray.put(tLMethod_messages_getMessagesViews.id.get(i7).intValue(), tL_messageViews.views);
                        }
                        if ((tL_messageViews.flags & 2) != 0) {
                            if (sparseIntArray2 == null) {
                                sparseIntArray2 = new SparseIntArray();
                                jv6Var6.k(j7, sparseIntArray2);
                            }
                            sparseIntArray2.put(tLMethod_messages_getMessagesViews.id.get(i7).intValue(), tL_messageViews.forwards);
                        }
                        if ((tL_messageViews.flags & 4) != 0) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                                jv6Var7.k(j7, sparseArray);
                            }
                            sparseArray.put(tLMethod_messages_getMessagesViews.id.get(i7).intValue(), tL_messageViews.replies);
                        }
                    }
                    cq7Var5.getMessagesStorage().q1(tL_messages_messageViews.users, tL_messages_messageViews.chats, true, true);
                    cq7Var5.getMessagesStorage().e1(jv6Var5, jv6Var6, jv6Var7, false);
                    cn.g3(new m75((Object) cq7Var5, (Object) tL_messages_messageViews, (Object) jv6Var5, (Object) jv6Var6, (Object) jv6Var7, (byte) 26));
                    break;
                }
                break;
            case 7:
                cq7 cq7Var6 = (cq7) this.b;
                TLMethod_channels_inviteToChannel tLMethod_channels_inviteToChannel = (TLMethod_channels_inviteToChannel) this.d;
                long j8 = this.c;
                if (tL_error != null) {
                    cn.g3(new z47((Object) cq7Var6, (Object) tL_error, (Object) tLMethod_channels_inviteToChannel, b));
                    break;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    cq7Var6.e4(tL_messages_invitedUsers.updates, false);
                    cn.g3(new gj2((Object) cq7Var6, (Object) tL_messages_invitedUsers, j8, (byte) 4));
                    break;
                }
                break;
            case 8:
                cq7 cq7Var7 = (cq7) this.b;
                bi7 bi7Var = (bi7) this.d;
                long j9 = this.c;
                if (tLObject instanceof TLRPC.TL_exportedContactToken) {
                    cq7Var7.V4 = (TLRPC.TL_exportedContactToken) tLObject;
                    cn.h3(new td7(cq7Var7, bi7Var, (byte) 22), Math.max(0L, 0 - (System.currentTimeMillis() - j9)));
                    break;
                } else {
                    cq7Var7.U4 = false;
                    break;
                }
            case 9:
                cn.g3(new dn7(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 11));
                break;
            case 10:
                cq7 cq7Var8 = (cq7) this.b;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                long j10 = this.c;
                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                if (messages_messages2 != null) {
                    int i8 = messages_messages2.count;
                    if (i8 == 0) {
                        i8 = messages_messages2.messages.size();
                    }
                    int i9 = i8;
                    qs7 messagesStorage = cq7Var8.getMessagesStorage();
                    messagesStorage.a.b(new ir7(messagesStorage, 0L, -inputPeer.channel_id, i9, (byte) 1));
                }
                if (j10 != 0) {
                    cq7Var8.getMessagesStorage().u1(j10);
                    break;
                }
                break;
            case 11:
                cn.g3(new bn7(this.b, (Object) tLObject, this.c, this.d, (byte) 18));
                break;
            case 12:
                cq7 cq7Var9 = (cq7) this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                long j11 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages3 = (TLRPC.messages_Messages) tLObject;
                    cq7Var9.v4(messages_messages3.messages, dialog.id);
                    if (messages_messages3.messages.isEmpty()) {
                        cn.g3(new ho7(cq7Var9, dialog, false ? 1 : 0));
                    } else {
                        if (e41.a) {
                            rk4.b("checkLastDialogMessage for " + dialog.id + " has message");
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
                        tL_dialog.spam = cq7Var9.v2(dialog.id);
                        long j12 = dialog.id;
                        tL_dialog.id = j12;
                        message.dialog_id = j12;
                        tL_messages_dialogs.users.addAll(messages_messages3.users);
                        tL_messages_dialogs.chats.addAll(messages_messages3.chats);
                        tL_messages_dialogs.dialogs.add(tL_dialog);
                        tL_messages_dialogs.messages.addAll(messages_messages3.messages);
                        tL_messages_dialogs.count = 1;
                        Utilities.d.b(new jn7((Object) cq7Var9, z, (Object) tL_messages_dialogs, (byte) (false ? 1 : 0)));
                        cq7Var9.getMessagesStorage().n1(messages_messages3.messages, true, true, false, cq7Var9.getDownloadController().l(), true, 0, 0L);
                    }
                }
                if (j11 != 0) {
                    cq7Var9.getMessagesStorage().u1(j11);
                }
                cn.g3(new ho7(cq7Var9, dialog, b));
                break;
            case 13:
                cq7 cq7Var10 = (cq7) this.b;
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
                        cq7Var10.Z3(tL_messages_dialogs2, null, null, tL_dialog2.folder_id, 0, 1, cq7Var10.M4, false, false, false);
                        if (j != 0) {
                            cq7Var10.getMessagesStorage().u1(j);
                        }
                        cq7Var10.X0.e(chat3.id);
                        break;
                    }
                }
                j = j13;
                if (j != 0) {
                }
                cq7Var10.X0.e(chat3.id);
                break;
            case 14:
                final wj9 wj9Var = (wj9) this.b;
                long j14 = this.c;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.d;
                int i10 = wj9Var.f;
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
                        } else if (obj instanceof TLRPC.TL_readParticipantDate) {
                            TLRPC.TL_readParticipantDate tL_readParticipantDate = (TLRPC.TL_readParticipantDate) obj;
                            long j15 = tL_readParticipantDate.user_id;
                            int i12 = tL_readParticipantDate.date;
                            if (j14 != j15) {
                                arrayList5.add(Long.valueOf(j15));
                                arrayList6.add(Integer.valueOf(i12));
                            }
                        }
                    }
                    arrayList5.add(Long.valueOf(j14));
                    arrayList6.add(0);
                    final ArrayList arrayList8 = new ArrayList();
                    final jg9 jg9Var = new jg9(wj9Var, arrayList8, (byte) 10);
                    if (fh2.T(chat4)) {
                        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
                        tLMethod_channels_getParticipants.limit = cq7.w1(i10).r4.c1.f();
                        tLMethod_channels_getParticipants.offset = 0;
                        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                        tLMethod_channels_getParticipants.channel = cq7.w1(i10).j1(chat4.id);
                        final byte b2 = 0;
                        ConnectionsManager.getInstance(i10).sendRequest(tLMethod_channels_getParticipants, new RequestDelegate() { // from class: tj9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b2) {
                                    case 0:
                                        final byte b3 = 0;
                                        final wj9 wj9Var2 = wj9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final jg9 jg9Var2 = jg9Var;
                                        cn.g3(new Runnable() { // from class: uj9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b4 = b3;
                                                jg9 jg9Var3 = jg9Var2;
                                                ArrayList arrayList12 = arrayList11;
                                                ArrayList arrayList13 = arrayList10;
                                                ArrayList arrayList14 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                wj9 wj9Var3 = wj9Var2;
                                                switch (b4) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                cq7.w1(wj9Var3.f).o4(user2, false, false);
                                                                int indexOf = arrayList14.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList13.add(new vj9(((Integer) arrayList12.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        jg9Var3.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                cq7.w1(wj9Var3.f).o4(user3, false, false);
                                                                int indexOf2 = arrayList14.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList13.add(new vj9(((Integer) arrayList12.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        jg9Var3.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final wj9 wj9Var3 = wj9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final jg9 jg9Var3 = jg9Var;
                                        cn.g3(new Runnable() { // from class: uj9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                jg9 jg9Var32 = jg9Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                wj9 wj9Var32 = wj9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                cq7.w1(wj9Var32.f).o4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new vj9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        jg9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                cq7.w1(wj9Var32.f).o4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new vj9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        jg9Var32.run();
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
                        TLMethod_messages_getFullChat tLMethod_messages_getFullChat = new TLMethod_messages_getFullChat();
                        tLMethod_messages_getFullChat.chat_id = chat4.id;
                        final byte b3 = 1;
                        ConnectionsManager.getInstance(i10).sendRequest(tLMethod_messages_getFullChat, new RequestDelegate() { // from class: tj9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b3) {
                                    case 0:
                                        final byte b32 = 0;
                                        final wj9 wj9Var2 = wj9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final jg9 jg9Var2 = jg9Var;
                                        cn.g3(new Runnable() { // from class: uj9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b32;
                                                jg9 jg9Var32 = jg9Var2;
                                                ArrayList arrayList122 = arrayList11;
                                                ArrayList arrayList132 = arrayList10;
                                                ArrayList arrayList142 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                wj9 wj9Var32 = wj9Var2;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                cq7.w1(wj9Var32.f).o4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new vj9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        jg9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                cq7.w1(wj9Var32.f).o4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new vj9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        jg9Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final wj9 wj9Var3 = wj9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final jg9 jg9Var3 = jg9Var;
                                        cn.g3(new Runnable() { // from class: uj9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                jg9 jg9Var32 = jg9Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                wj9 wj9Var32 = wj9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                cq7.w1(wj9Var32.f).o4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new vj9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        jg9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                cq7.w1(wj9Var32.f).o4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new vj9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        jg9Var32.run();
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
                e7a e7aVar = (e7a) this.b;
                int[] iArr = (int[]) this.d;
                long j16 = this.c;
                int i13 = e7aVar.e;
                if (tLObject instanceof TL_phone.groupParticipants) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject;
                    cq7.w1(i13).p4(groupparticipants.users, false);
                    cq7.w1(i13).i4(groupparticipants.chats, false);
                    if (e7aVar.S != null) {
                        yuc.h(i13).e();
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
                        e7aVar.S.onMediaDescriptionAvailable(j16, (VoIPService.RequestedParticipant[]) arrayList9.toArray(new VoIPService.RequestedParticipant[0]));
                        break;
                    }
                }
                break;
            case 16:
                cn.g3(new dn7(this.b, this.d, (Object) tLObject, this.c, (Object) tL_error, (byte) 16));
                break;
            case 17:
                cn.g3(new th9(this.b, (Object) tLObject, this.c, this.d, (byte) 9));
                break;
            case 18:
                xfb xfbVar = (xfb) this.d;
                cq7 cq7Var11 = (cq7) this.b;
                long j17 = this.c;
                xfbVar.getClass();
                cn.g3(new dn7(xfbVar, tLObject, cq7Var11, tL_error, j17));
                break;
            case 19:
                gic gicVar = (gic) this.b;
                long j18 = this.c;
                ojc ojcVar = (ojc) this.d;
                gicVar.getClass();
                cn.g3(new th9((Object) gicVar, (Object) tLObject, j18, (Object) ojcVar, (byte) 16));
                break;
            case 20:
                cn.g3(new dn7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 23));
                break;
            default:
                cn.g3(new dn7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 22));
                break;
        }
    }

    public /* synthetic */ rl7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ rl7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
