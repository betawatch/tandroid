// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class u74 extends ph0 {
    public static volatile u74[] a = new u74[4];

    public static TLRPC.TL_message b(tzb tzbVar) {
        int i;
        int i2;
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.out = tzbVar.out;
        tL_message.id = (tzbVar.id & (-1879048193)) | 1610612736;
        cic cicVar = tzbVar.from_id;
        if (cicVar != null) {
            tL_message.from_id = cicVar;
            tL_message.flags |= 256;
        }
        tL_message.peer_id = tzbVar.peer_id;
        int i3 = tzbVar.anchor_msg_id;
        tL_message.ephemeralAnchorMsgId = i3;
        if (tzbVar.welcome || i3 != 0) {
            tL_message.ephemeralReceiverBotId = -1L;
        } else {
            tL_message.ephemeralReceiverBotId = tzbVar.receiver_id;
        }
        tL_message.date = tzbVar.date;
        tL_message.message = tzbVar.message;
        tL_message.transcribed = tzbVar.transcribed;
        tL_message.transcription_timestamps = tzbVar.transcription_timestamps;
        if (tzbVar.noforwards) {
            tL_message.noforwards = true;
            tL_message.flags |= 67108864;
        }
        if (tzbVar.invert_media) {
            tL_message.invert_media = true;
            tL_message.flags |= TLObject.FLAG_27;
        }
        ylc ylcVar = tzbVar.rich_message;
        if (ylcVar != null) {
            tL_message.rich_message = ylcVar;
            tL_message.flags2 |= TLObject.FLAG_13;
        }
        ArrayList<TLRPC.MessageEntity> arrayList = tzbVar.entities;
        if (arrayList != null && !arrayList.isEmpty()) {
            tL_message.entities = tzbVar.entities;
            tL_message.flags |= 128;
        }
        TLRPC.MessageMedia messageMedia = tzbVar.media;
        if (messageMedia != null && tzbVar.rich_message == null) {
            tL_message.media = messageMedia;
            tL_message.flags |= 512;
        }
        TLRPC.ReplyMarkup replyMarkup = tzbVar.reply_markup;
        if (replyMarkup != null) {
            tL_message.reply_markup = replyMarkup;
            tL_message.flags |= 64;
        }
        long j = tzbVar.via_bot_id;
        if (j != 0) {
            tL_message.via_bot_id = j;
            tL_message.flags |= 2048;
        }
        TLRPC.MessageReplyHeader messageReplyHeader = tzbVar.reply_to;
        if (messageReplyHeader != null) {
            TLRPC.MessageReplyHeader messageReplyHeader2 = (TLRPC.MessageReplyHeader) TLObject.deepCopy(messageReplyHeader, new as3((byte) 15));
            tL_message.reply_to = messageReplyHeader2;
            if (tzbVar.reply_to.reply_to_ephemeral && (i2 = messageReplyHeader2.reply_to_msg_id) != 0) {
                messageReplyHeader2.reply_to_msg_id = (i2 & (-1879048193)) | 1610612752;
            }
            if (messageReplyHeader2.reply_to_top_id == 0 && (i = tzbVar.top_msg_id) != 0) {
                messageReplyHeader2.reply_to_top_id = i;
                messageReplyHeader2.forum_topic = true;
                messageReplyHeader2.flags |= 2;
            }
            tL_message.flags |= 8;
        } else if (tzbVar.top_msg_id != 0) {
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.reply_to_top_id = tzbVar.top_msg_id;
            tL_messageReplyHeader.forum_topic = true;
            tL_messageReplyHeader.flags |= 2;
            tL_message.flags |= 8;
        }
        xa7.E0(tL_message);
        return tL_message;
    }

    public static uzb c(int i, TLRPC.Message message) {
        uzb uzbVar = new uzb();
        uzbVar.out = message.out;
        uzbVar.invert_media = message.invert_media;
        uzbVar.noforwards = message.noforwards;
        uzbVar.id = xa7.T(message.id);
        uzbVar.from_id = message.from_id;
        uzbVar.peer_id = message.peer_id;
        uzbVar.receiver_id = message.ephemeralReceiverBotId;
        if (i != 0) {
            uzbVar.top_msg_id = i;
            uzbVar.flags |= 2;
        }
        uzbVar.date = message.date;
        uzbVar.message = message.message;
        uzbVar.transcribed = message.transcribed;
        uzbVar.transcription_timestamps = message.transcription_timestamps;
        uzbVar.entities = message.entities;
        uzbVar.media = message.media;
        uzbVar.reply_markup = message.reply_markup;
        uzbVar.reply_to = message.reply_to;
        uzbVar.rich_message = message.rich_message;
        uzbVar.via_bot_id = message.via_bot_id;
        uzbVar.anchor_msg_id = message.ephemeralAnchorMsgId;
        return uzbVar;
    }

    public static u74 g(int i) {
        u74 u74Var;
        u74 u74Var2 = a[i];
        if (u74Var2 != null) {
            return u74Var2;
        }
        synchronized (u74.class) {
            u74Var = a[i];
            if (u74Var == null) {
                u74[] u74VarArr = a;
                u74 u74Var3 = new u74(i);
                u74VarArr[i] = u74Var3;
                u74Var = u74Var3;
            }
        }
        return u74Var;
    }

    public final boolean a(TLMethod tLMethod, List list, d8f d8fVar) {
        vub P0;
        vub P02;
        if (list == null || list.isEmpty() || (tLMethod instanceof bud)) {
            return true;
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
            TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod;
            if (tL_messages_sendMessage.ephemeralReceiverBotId != 0) {
                bud budVar = new bud();
                budVar.peer = tL_messages_sendMessage.peer;
                if (tL_messages_sendMessage.ephemeralReceiverBotId == -1) {
                    budVar.receiver_id = new d9c();
                    budVar.welcome = true;
                } else {
                    budVar.receiver_id = getMessagesController().s1(tL_messages_sendMessage.ephemeralReceiverBotId);
                }
                budVar.query_id = 0L;
                budVar.message = tL_messages_sendMessage.message;
                budVar.entities = tL_messages_sendMessage.entities;
                budVar.media = null;
                budVar.reply_markup = tL_messages_sendMessage.reply_markup;
                budVar.rich_message = tL_messages_sendMessage.rich_message;
                budVar.random_id = tL_messages_sendMessage.random_id;
                t6c t6cVar = tL_messages_sendMessage.reply_to;
                boolean z = t6cVar instanceof v6c;
                t6c t6cVar2 = t6cVar;
                if (z) {
                    v6c v6cVar = (v6c) t6cVar;
                    t6cVar2 = t6cVar;
                    if (xa7.s3(v6cVar.reply_to_msg_id)) {
                        u6c u6cVar = new u6c();
                        u6cVar.id = xa7.T(v6cVar.reply_to_msg_id);
                        t6cVar2 = u6cVar;
                    }
                }
                budVar.reply_to = t6cVar2;
                budVar.rich_message = tL_messages_sendMessage.rich_message;
                budVar.invert_media = tL_messages_sendMessage.invert_media;
                d8fVar.a(budVar);
                return false;
            }
            long m = fj3.m(tL_messages_sendMessage.peer);
            if (m < 0 && (P02 = getMessagesController().P0(-m)) != null) {
                long f = f(tL_messages_sendMessage.message, P02.bot_info);
                if (f != 0) {
                    tL_messages_sendMessage.ephemeralReceiverBotId = f;
                    return a(tLMethod, list, d8fVar);
                }
            }
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            if (tL_messages_sendMedia.ephemeralReceiverBotId != 0) {
                bud budVar2 = new bud();
                budVar2.peer = tL_messages_sendMedia.peer;
                if (tL_messages_sendMedia.ephemeralReceiverBotId == -1) {
                    budVar2.receiver_id = new d9c();
                    budVar2.welcome = true;
                } else {
                    budVar2.receiver_id = getMessagesController().s1(tL_messages_sendMedia.ephemeralReceiverBotId);
                }
                budVar2.query_id = 0L;
                budVar2.message = tL_messages_sendMedia.message;
                budVar2.entities = tL_messages_sendMedia.entities;
                budVar2.media = tL_messages_sendMedia.media;
                if (tL_messages_sendMedia.transcribed && !budVar2.welcome) {
                    budVar2.transcribed = true;
                    budVar2.transcription_timestamps = tL_messages_sendMedia.transcription_timestamps;
                }
                budVar2.reply_markup = tL_messages_sendMedia.reply_markup;
                budVar2.rich_message = null;
                budVar2.random_id = tL_messages_sendMedia.random_id;
                t6c t6cVar3 = tL_messages_sendMedia.reply_to;
                boolean z2 = t6cVar3 instanceof v6c;
                t6c t6cVar4 = t6cVar3;
                if (z2) {
                    v6c v6cVar2 = (v6c) t6cVar3;
                    t6cVar4 = t6cVar3;
                    if (xa7.s3(v6cVar2.reply_to_msg_id)) {
                        u6c u6cVar2 = new u6c();
                        u6cVar2.id = xa7.T(v6cVar2.reply_to_msg_id);
                        t6cVar4 = u6cVar2;
                    }
                }
                budVar2.reply_to = t6cVar4;
                budVar2.invert_media = tL_messages_sendMedia.invert_media;
                d8fVar.a(budVar2);
                return false;
            }
            long m2 = fj3.m(tL_messages_sendMedia.peer);
            if (m2 < 0 && (P0 = getMessagesController().P0(-m2)) != null) {
                long f2 = f(tL_messages_sendMedia.message, P0.bot_info);
                if (f2 != 0) {
                    tL_messages_sendMedia.ephemeralReceiverBotId = f2;
                    return a(tLMethod, list, d8fVar);
                }
            }
        }
        return true;
    }

    public final long d(long j, String str) {
        vub P0;
        if (j >= 0 || (P0 = getMessagesController().P0(-j)) == null) {
            return 0L;
        }
        return f(str, P0.bot_info);
    }

    public final long e(String str, xo6 xo6Var) {
        String str2;
        if (str != null && xo6Var != null && !xo6Var.i() && str.startsWith("/") && str.length() >= 2) {
            int indexOf = str.indexOf(32);
            String substring = indexOf != -1 ? str.substring(1, indexOf) : str.substring(1);
            int indexOf2 = substring.indexOf(64);
            if (indexOf2 != -1) {
                String substring2 = substring.substring(0, indexOf2);
                str2 = substring.substring(indexOf2 + 1);
                substring = substring2;
            } else {
                str2 = null;
            }
            if (substring.isEmpty()) {
                return 0L;
            }
            if (str2 != null) {
                for (int i = 0; i < xo6Var.m(); i++) {
                    oqb oqbVar = (oqb) xo6Var.n(i);
                    if (n6f.t(getMessagesController().b2(Long.valueOf(oqbVar.user_id)), str2)) {
                        ArrayList<lqb> arrayList = oqbVar.commands;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            lqb lqbVar = arrayList.get(i2);
                            i2++;
                            lqb lqbVar2 = lqbVar;
                            if (lqbVar2.command.equalsIgnoreCase(substring)) {
                                if (lqbVar2.ephemeral) {
                                    return oqbVar.user_id;
                                }
                                return 0L;
                            }
                        }
                    }
                }
                return 0L;
            }
            long j = 0;
            boolean z = false;
            for (int i3 = 0; i3 < xo6Var.m(); i3++) {
                oqb oqbVar2 = (oqb) xo6Var.n(i3);
                ArrayList<lqb> arrayList2 = oqbVar2.commands;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    lqb lqbVar3 = arrayList2.get(i4);
                    i4++;
                    lqb lqbVar4 = lqbVar3;
                    if (lqbVar4.command.equalsIgnoreCase(substring)) {
                        if (j != 0) {
                            return 0L;
                        }
                        j = oqbVar2.user_id;
                        z = lqbVar4.ephemeral;
                    }
                }
            }
            if (z) {
                return j;
            }
        }
        return 0L;
    }

    public final long f(String str, ArrayList arrayList) {
        if (str == null || arrayList == null || arrayList.isEmpty() || !str.startsWith("/") || str.length() < 2) {
            return 0L;
        }
        xo6 xo6Var = new xo6(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            oqb oqbVar = (oqb) obj;
            xo6Var.k(oqbVar.user_id, oqbVar);
        }
        return e(str, xo6Var);
    }
}
