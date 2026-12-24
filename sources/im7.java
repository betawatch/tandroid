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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class im7 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ im7(wgb wgbVar, pq7 pq7Var, long j) {
        this.a = (byte) 18;
        this.d = wgbVar;
        this.b = pq7Var;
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
                pq7 pq7Var = (pq7) this.b;
                long j2 = this.c;
                mq7 mq7Var = (mq7) this.d;
                pq7Var.getClass();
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
                        cn.g3(new fe7(pq7Var, messages_sponsoredmessages, (byte) 20));
                        mv6 mv6Var = new mv6();
                        mv6 mv6Var2 = new mv6();
                        for (int i2 = 0; i2 < messages_sponsoredmessages.users.size(); i2++) {
                            TLRPC.User user = messages_sponsoredmessages.users.get(i2);
                            mv6Var.k(user.id, user);
                        }
                        for (int i3 = 0; i3 < messages_sponsoredmessages.chats.size(); i3++) {
                            TLRPC.Chat chat = messages_sponsoredmessages.chats.get(i3);
                            mv6Var2.k(chat.id, chat);
                        }
                        int size = messages_sponsoredmessages.messages.size();
                        int i4 = -10000000;
                        mv6 mv6Var3 = mv6Var;
                        while (i < size) {
                            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = messages_sponsoredmessages.messages.get(i);
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            if (!tL_sponsoredMessage.entities.isEmpty()) {
                                tL_message.entities = tL_sponsoredMessage.entities;
                                tL_message.flags |= 128;
                            }
                            tL_message.peer_id = pq7Var.B1(j2);
                            tL_message.flags |= 256;
                            tL_message.date = pq7Var.getConnectionsManager().getCurrentTime();
                            int i5 = i4 - 1;
                            tL_message.id = i4;
                            tL_message.message = tL_sponsoredMessage.message;
                            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
                            if (messageMedia != null) {
                                tL_message.flags |= 512;
                            }
                            tL_message.media = messageMedia;
                            mv6 mv6Var4 = mv6Var3;
                            fi7 fi7Var = new fi7(pq7Var.currentAccount, (TLRPC.Message) tL_message, mv6Var4, mv6Var2, true, true);
                            fi7Var.R0 = tL_sponsoredMessage.random_id;
                            fi7Var.S0 = tL_sponsoredMessage.title;
                            fi7Var.T0 = tL_sponsoredMessage.url;
                            fi7Var.U0 = tL_sponsoredMessage.recommended;
                            fi7Var.V0 = tL_sponsoredMessage.photo;
                            fi7Var.W0 = tL_sponsoredMessage.sponsor_info;
                            fi7Var.X0 = tL_sponsoredMessage.additional_info;
                            fi7Var.Y0 = tL_sponsoredMessage.button_text;
                            fi7Var.b1 = tL_sponsoredMessage.can_report;
                            fi7Var.Z0 = tL_sponsoredMessage.color;
                            fi7Var.a1 = tL_sponsoredMessage.media;
                            fi7Var.Z5();
                            fi7Var.C2 = new ArrayList();
                            fi7Var.s0(true);
                            arrayList.add(fi7Var);
                            i++;
                            mv6Var3 = mv6Var4;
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
                cn.g3(new sn7((Object) pq7Var, (Object) num, j2, (Object) mq7Var, (Object) num2, (byte) 9));
                break;
            case 1:
                pq7 pq7Var2 = (pq7) this.b;
                long j3 = this.c;
                dla dlaVar = (dla) this.d;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    pq7Var2.h4(tL_contacts_found.chats, false);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i6 = 0; i6 < tL_contacts_found.chats.size(); i6++) {
                        TLRPC.Chat chat2 = tL_contacts_found.chats.get(i6);
                        TLRPC.InputPeer o1 = pq7.o1(chat2);
                        if (chat2.id != j3 && hh2.R(chat2)) {
                            arrayList2.add(o1);
                        }
                    }
                    cn.g3(new a30(dlaVar, arrayList2, (byte) 12));
                    break;
                }
                break;
            case 2:
                ((ConferenceCall) this.b).lambda$requestLastBlock$3(this.c, (Runnable) this.d, tLObject, tL_error);
                break;
            case 3:
                pq7 pq7Var3 = (pq7) this.b;
                long j4 = this.c;
                k56 k56Var = (k56) this.d;
                String str = LaunchActivity.J1;
                cn.g3(new qn7(tLObject, pq7Var3, j4, k56Var));
                break;
            case 4:
                x57 x57Var = (x57) this.b;
                long j5 = this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    x57.P1(messages_messages.messages);
                    if (!messages_messages.messages.isEmpty()) {
                        wz5.T(messages_messages.messages);
                        x57Var.n(messages_messages.messages, messages_messages.users, messages_messages.chats, false, false);
                        x57Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                        ArrayList<TLRPC.Message> arrayList4 = messages_messages.messages;
                        if (!arrayList4.isEmpty()) {
                            x57Var.getMessagesStorage().a.b(new gp6((Object) x57Var, (Object) arrayList4, j5, (byte) 3));
                            break;
                        }
                    }
                }
                x57Var.getMessagesStorage().i2(j5, arrayList3, false, -1, 0, false, null);
                break;
            case 5:
                pq7 pq7Var4 = (pq7) this.b;
                long j6 = this.c;
                TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = (TLMethod_messages_setChatAvailableReactions) this.d;
                if (tLObject != null) {
                    pq7Var4.d4((TLRPC.Updates) tLObject, false);
                    TLRPC.ChatFull O0 = pq7Var4.O0(j6);
                    if (O0 != null) {
                        if (O0 instanceof TLRPC.TL_chatFull) {
                            O0.flags |= 262144;
                        }
                        if (O0 instanceof TLRPC.TL_channelFull) {
                            O0.flags |= TLObject.FLAG_30;
                        }
                        O0.available_reactions = tLMethod_messages_setChatAvailableReactions.available_reactions;
                        pq7Var4.getMessagesStorage().S1(O0, false);
                    }
                    cn.g3(new nl7(pq7Var4, j6, (byte) 15));
                    break;
                }
                break;
            case 6:
                pq7 pq7Var5 = (pq7) this.b;
                long j7 = this.c;
                TLMethod_messages_getMessagesViews tLMethod_messages_getMessagesViews = (TLMethod_messages_getMessagesViews) this.d;
                if (tLObject != null) {
                    TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) tLObject;
                    mv6 mv6Var5 = new mv6();
                    mv6 mv6Var6 = new mv6();
                    mv6 mv6Var7 = new mv6();
                    SparseIntArray sparseIntArray = (SparseIntArray) mv6Var5.f(j7);
                    SparseIntArray sparseIntArray2 = (SparseIntArray) mv6Var6.f(j7);
                    SparseArray sparseArray = (SparseArray) mv6Var7.f(j7);
                    for (int i7 = 0; i7 < tLMethod_messages_getMessagesViews.id.size() && i7 < tL_messages_messageViews.views.size(); i7++) {
                        TLRPC.TL_messageViews tL_messageViews = tL_messages_messageViews.views.get(i7);
                        if ((tL_messageViews.flags & 1) != 0) {
                            if (sparseIntArray == null) {
                                sparseIntArray = new SparseIntArray();
                                mv6Var5.k(j7, sparseIntArray);
                            }
                            sparseIntArray.put(tLMethod_messages_getMessagesViews.id.get(i7).intValue(), tL_messageViews.views);
                        }
                        if ((tL_messageViews.flags & 2) != 0) {
                            if (sparseIntArray2 == null) {
                                sparseIntArray2 = new SparseIntArray();
                                mv6Var6.k(j7, sparseIntArray2);
                            }
                            sparseIntArray2.put(tLMethod_messages_getMessagesViews.id.get(i7).intValue(), tL_messageViews.forwards);
                        }
                        if ((tL_messageViews.flags & 4) != 0) {
                            if (sparseArray == null) {
                                sparseArray = new SparseArray();
                                mv6Var7.k(j7, sparseArray);
                            }
                            sparseArray.put(tLMethod_messages_getMessagesViews.id.get(i7).intValue(), tL_messageViews.replies);
                        }
                    }
                    pq7Var5.getMessagesStorage().q1(tL_messages_messageViews.users, tL_messages_messageViews.chats, true, true);
                    pq7Var5.getMessagesStorage().e1(mv6Var5, mv6Var6, mv6Var7, false);
                    cn.g3(new p75((Object) pq7Var5, (Object) tL_messages_messageViews, (Object) mv6Var5, (Object) mv6Var6, (Object) mv6Var7, (byte) 26));
                    break;
                }
                break;
            case 7:
                pq7 pq7Var6 = (pq7) this.b;
                TLMethod_channels_inviteToChannel tLMethod_channels_inviteToChannel = (TLMethod_channels_inviteToChannel) this.d;
                long j8 = this.c;
                if (tL_error != null) {
                    cn.g3(new o57(pq7Var6, tL_error, tLMethod_channels_inviteToChannel, b));
                    break;
                } else if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                    TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                    pq7Var6.d4(tL_messages_invitedUsers.updates, false);
                    cn.g3(new ij2((Object) pq7Var6, (Object) tL_messages_invitedUsers, j8, (byte) 4));
                    break;
                }
                break;
            case 8:
                pq7 pq7Var7 = (pq7) this.b;
                sj7 sj7Var = (sj7) this.d;
                long j9 = this.c;
                if (tLObject instanceof TLRPC.TL_exportedContactToken) {
                    pq7Var7.V4 = (TLRPC.TL_exportedContactToken) tLObject;
                    cn.h3(new fe7(pq7Var7, sj7Var, (byte) 22), Math.max(0L, 0 - (System.currentTimeMillis() - j9)));
                    break;
                } else {
                    pq7Var7.U4 = false;
                    break;
                }
            case 9:
                cn.g3(new sn7(this.b, (Object) tL_error, (Object) tLObject, this.c, this.d, (byte) 11));
                break;
            case 10:
                pq7 pq7Var8 = (pq7) this.b;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                long j10 = this.c;
                TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                if (messages_messages2 != null) {
                    int i8 = messages_messages2.count;
                    if (i8 == 0) {
                        i8 = messages_messages2.messages.size();
                    }
                    int i9 = i8;
                    et7 messagesStorage = pq7Var8.getMessagesStorage();
                    messagesStorage.a.b(new wr7(messagesStorage, 0L, -inputPeer.channel_id, i9, (byte) 1));
                }
                if (j10 != 0) {
                    pq7Var8.getMessagesStorage().u1(j10);
                    break;
                }
                break;
            case 11:
                cn.g3(new qn7(this.b, (Object) tLObject, this.c, this.d, (byte) 18));
                break;
            case 12:
                pq7 pq7Var9 = (pq7) this.b;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.d;
                long j11 = this.c;
                if (tLObject != null) {
                    TLRPC.messages_Messages messages_messages3 = (TLRPC.messages_Messages) tLObject;
                    pq7Var9.u4(messages_messages3.messages, dialog.id);
                    if (messages_messages3.messages.isEmpty()) {
                        cn.g3(new uo7(pq7Var9, dialog, false ? 1 : 0));
                    } else {
                        if (g41.a) {
                            tk4.b("checkLastDialogMessage for " + dialog.id + " has message");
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
                        tL_dialog.spam = pq7Var9.u2(dialog.id);
                        long j12 = dialog.id;
                        tL_dialog.id = j12;
                        message.dialog_id = j12;
                        tL_messages_dialogs.users.addAll(messages_messages3.users);
                        tL_messages_dialogs.chats.addAll(messages_messages3.chats);
                        tL_messages_dialogs.dialogs.add(tL_dialog);
                        tL_messages_dialogs.messages.addAll(messages_messages3.messages);
                        tL_messages_dialogs.count = 1;
                        Utilities.d.b(new xn7((Object) pq7Var9, z, (Object) tL_messages_dialogs, (byte) (false ? 1 : 0)));
                        pq7Var9.getMessagesStorage().n1(messages_messages3.messages, true, true, false, pq7Var9.getDownloadController().l(), true, 0, 0L);
                    }
                }
                if (j11 != 0) {
                    pq7Var9.getMessagesStorage().u1(j11);
                }
                cn.g3(new uo7(pq7Var9, dialog, b));
                break;
            case 13:
                pq7 pq7Var10 = (pq7) this.b;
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
                        pq7Var10.Y3(tL_messages_dialogs2, null, null, tL_dialog2.folder_id, 0, 1, pq7Var10.M4, false, false, false);
                        if (j != 0) {
                            pq7Var10.getMessagesStorage().u1(j);
                        }
                        pq7Var10.X0.e(chat3.id);
                        break;
                    }
                }
                j = j13;
                if (j != 0) {
                }
                pq7Var10.X0.e(chat3.id);
                break;
            case 14:
                final xk9 xk9Var = (xk9) this.b;
                long j14 = this.c;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.d;
                int i10 = xk9Var.f;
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
                    final bh9 bh9Var = new bh9(xk9Var, arrayList8, (byte) 13);
                    if (hh2.T(chat4)) {
                        TLMethod_channels_getParticipants tLMethod_channels_getParticipants = new TLMethod_channels_getParticipants();
                        tLMethod_channels_getParticipants.limit = pq7.v1(i10).r4.c1.f();
                        tLMethod_channels_getParticipants.offset = 0;
                        tLMethod_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                        tLMethod_channels_getParticipants.channel = pq7.v1(i10).i1(chat4.id);
                        final byte b2 = 0;
                        ConnectionsManager.getInstance(i10).sendRequest(tLMethod_channels_getParticipants, new RequestDelegate() { // from class: uk9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b2) {
                                    case 0:
                                        final byte b3 = 0;
                                        final xk9 xk9Var2 = xk9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final bh9 bh9Var2 = bh9Var;
                                        cn.g3(new Runnable() { // from class: vk9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b4 = b3;
                                                bh9 bh9Var3 = bh9Var2;
                                                ArrayList arrayList12 = arrayList11;
                                                ArrayList arrayList13 = arrayList10;
                                                ArrayList arrayList14 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                xk9 xk9Var3 = xk9Var2;
                                                switch (b4) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                pq7.v1(xk9Var3.f).n4(user2, false, false);
                                                                int indexOf = arrayList14.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList13.add(new wk9(((Integer) arrayList12.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        bh9Var3.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                pq7.v1(xk9Var3.f).n4(user3, false, false);
                                                                int indexOf2 = arrayList14.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList13.add(new wk9(((Integer) arrayList12.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        bh9Var3.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final xk9 xk9Var3 = xk9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final bh9 bh9Var3 = bh9Var;
                                        cn.g3(new Runnable() { // from class: vk9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                bh9 bh9Var32 = bh9Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                xk9 xk9Var32 = xk9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                pq7.v1(xk9Var32.f).n4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new wk9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        bh9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                pq7.v1(xk9Var32.f).n4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new wk9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        bh9Var32.run();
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
                        ConnectionsManager.getInstance(i10).sendRequest(tLMethod_messages_getFullChat, new RequestDelegate() { // from class: uk9
                            @Override // org.telegram.tgnet.RequestDelegate
                            public final void run(final TLObject tLObject2, TLRPC.TL_error tL_error2) {
                                switch (b3) {
                                    case 0:
                                        final byte b32 = 0;
                                        final xk9 xk9Var2 = xk9Var;
                                        final ArrayList arrayList9 = arrayList5;
                                        final ArrayList arrayList10 = arrayList8;
                                        final ArrayList arrayList11 = arrayList6;
                                        final bh9 bh9Var2 = bh9Var;
                                        cn.g3(new Runnable() { // from class: vk9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b32;
                                                bh9 bh9Var32 = bh9Var2;
                                                ArrayList arrayList122 = arrayList11;
                                                ArrayList arrayList132 = arrayList10;
                                                ArrayList arrayList142 = arrayList9;
                                                TLObject tLObject3 = tLObject2;
                                                xk9 xk9Var32 = xk9Var2;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                pq7.v1(xk9Var32.f).n4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new wk9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        bh9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                pq7.v1(xk9Var32.f).n4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new wk9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        bh9Var32.run();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    default:
                                        final byte b4 = 1;
                                        final xk9 xk9Var3 = xk9Var;
                                        final ArrayList arrayList12 = arrayList5;
                                        final ArrayList arrayList13 = arrayList8;
                                        final ArrayList arrayList14 = arrayList6;
                                        final bh9 bh9Var3 = bh9Var;
                                        cn.g3(new Runnable() { // from class: vk9
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b42 = b4;
                                                bh9 bh9Var32 = bh9Var3;
                                                ArrayList arrayList122 = arrayList14;
                                                ArrayList arrayList132 = arrayList13;
                                                ArrayList arrayList142 = arrayList12;
                                                TLObject tLObject3 = tLObject2;
                                                xk9 xk9Var32 = xk9Var3;
                                                switch (b42) {
                                                    case 0:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                                                            for (int i13 = 0; i13 < tL_channels_channelParticipants.users.size(); i13++) {
                                                                TLRPC.User user2 = tL_channels_channelParticipants.users.get(i13);
                                                                pq7.v1(xk9Var32.f).n4(user2, false, false);
                                                                int indexOf = arrayList142.indexOf(Long.valueOf(user2.id));
                                                                if (!user2.self && indexOf >= 0) {
                                                                    arrayList132.add(new wk9(((Integer) arrayList122.get(indexOf)).intValue(), user2));
                                                                }
                                                            }
                                                        }
                                                        bh9Var32.run();
                                                        break;
                                                    default:
                                                        if (tLObject3 != null) {
                                                            TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject3;
                                                            for (int i14 = 0; i14 < tL_messages_chatFull.users.size(); i14++) {
                                                                TLRPC.User user3 = tL_messages_chatFull.users.get(i14);
                                                                pq7.v1(xk9Var32.f).n4(user3, false, false);
                                                                int indexOf2 = arrayList142.indexOf(Long.valueOf(user3.id));
                                                                if (!user3.self && indexOf2 >= 0) {
                                                                    arrayList132.add(new wk9(((Integer) arrayList122.get(indexOf2)).intValue(), user3));
                                                                }
                                                            }
                                                        }
                                                        bh9Var32.run();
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
                e8a e8aVar = (e8a) this.b;
                int[] iArr = (int[]) this.d;
                long j16 = this.c;
                int i13 = e8aVar.e;
                if (tLObject instanceof TL_phone.groupParticipants) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject;
                    pq7.v1(i13).o4(groupparticipants.users, false);
                    pq7.v1(i13).h4(groupparticipants.chats, false);
                    if (e8aVar.S != null) {
                        hwc.h(i13).e();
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
                        e8aVar.S.onMediaDescriptionAvailable(j16, (VoIPService.RequestedParticipant[]) arrayList9.toArray(new VoIPService.RequestedParticipant[0]));
                        break;
                    }
                }
                break;
            case 16:
                cn.g3(new sn7(this.b, this.d, (Object) tLObject, this.c, (Object) tL_error, (byte) 16));
                break;
            case 17:
                cn.g3(new ti9(this.b, (Object) tLObject, this.c, this.d, (byte) 9));
                break;
            case 18:
                wgb wgbVar = (wgb) this.d;
                pq7 pq7Var11 = (pq7) this.b;
                long j17 = this.c;
                wgbVar.getClass();
                cn.g3(new sn7(wgbVar, tLObject, pq7Var11, tL_error, j17));
                break;
            case 19:
                qjc qjcVar = (qjc) this.b;
                long j18 = this.c;
                ykc ykcVar = (ykc) this.d;
                qjcVar.getClass();
                cn.g3(new ti9((Object) qjcVar, (Object) tLObject, j18, (Object) ykcVar, (byte) 16));
                break;
            case 20:
                cn.g3(new sn7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 23));
                break;
            default:
                cn.g3(new sn7(this.b, this.d, (Object) tLObject, (Object) tL_error, this.c, (byte) 22));
                break;
        }
    }

    public /* synthetic */ im7(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    public /* synthetic */ im7(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
