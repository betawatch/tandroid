// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u54 extends jh0 {
    public static volatile u54[] a = new u54[4];

    public static thc b(fxb fxbVar) {
        int i;
        int i2;
        thc thcVar = new thc();
        thcVar.out = fxbVar.out;
        thcVar.id = (fxbVar.id & (-1879048193)) | 1610612736;
        bnc bncVar = fxbVar.from_id;
        if (bncVar != null) {
            thcVar.from_id = bncVar;
            thcVar.flags |= 256;
        }
        thcVar.peer_id = fxbVar.peer_id;
        int i3 = fxbVar.anchor_msg_id;
        thcVar.ephemeralAnchorMsgId = i3;
        if (fxbVar.welcome || i3 != 0) {
            thcVar.ephemeralReceiverBotId = -1L;
        } else {
            thcVar.ephemeralReceiverBotId = fxbVar.receiver_id;
        }
        thcVar.date = fxbVar.date;
        thcVar.message = fxbVar.message;
        thcVar.transcribed = fxbVar.transcribed;
        thcVar.transcription_timestamps = fxbVar.transcription_timestamps;
        if (fxbVar.noforwards) {
            thcVar.noforwards = true;
            thcVar.flags |= 67108864;
        }
        if (fxbVar.invert_media) {
            thcVar.invert_media = true;
            thcVar.flags |= TLObject.FLAG_27;
        }
        trc trcVar = fxbVar.rich_message;
        if (trcVar != null) {
            thcVar.rich_message = trcVar;
            thcVar.flags2 |= TLObject.FLAG_13;
        }
        ArrayList<fec> arrayList = fxbVar.entities;
        if (arrayList != null && !arrayList.isEmpty()) {
            thcVar.entities = fxbVar.entities;
            thcVar.flags |= 128;
        }
        mfc mfcVar = fxbVar.media;
        if (mfcVar != null && fxbVar.rich_message == null) {
            thcVar.media = mfcVar;
            thcVar.flags |= 512;
        }
        TLRPC.ReplyMarkup replyMarkup = fxbVar.reply_markup;
        if (replyMarkup != null) {
            thcVar.reply_markup = replyMarkup;
            thcVar.flags |= 64;
        }
        long j = fxbVar.via_bot_id;
        if (j != 0) {
            thcVar.via_bot_id = j;
            thcVar.flags |= 2048;
        }
        ihc ihcVar = fxbVar.reply_to;
        if (ihcVar != null) {
            ihc ihcVar2 = (ihc) TLObject.deepCopy(ihcVar, new lq3((byte) 14));
            thcVar.reply_to = ihcVar2;
            if (fxbVar.reply_to.reply_to_ephemeral && (i2 = ihcVar2.reply_to_msg_id) != 0) {
                ihcVar2.reply_to_msg_id = (i2 & (-1879048193)) | 1610612752;
            }
            if (ihcVar2.reply_to_top_id == 0 && (i = fxbVar.top_msg_id) != 0) {
                ihcVar2.reply_to_top_id = i;
                ihcVar2.forum_topic = true;
                ihcVar2.flags |= 2;
            }
            thcVar.flags |= 8;
        } else if (fxbVar.top_msg_id != 0) {
            jhc jhcVar = new jhc();
            thcVar.reply_to = jhcVar;
            jhcVar.reply_to_top_id = fxbVar.top_msg_id;
            jhcVar.forum_topic = true;
            jhcVar.flags |= 2;
            thcVar.flags |= 8;
        }
        z77.E0(thcVar);
        return thcVar;
    }

    public static gxb c(int i, fac facVar) {
        gxb gxbVar = new gxb();
        gxbVar.out = facVar.out;
        gxbVar.invert_media = facVar.invert_media;
        gxbVar.noforwards = facVar.noforwards;
        gxbVar.id = z77.T(facVar.id);
        gxbVar.from_id = facVar.from_id;
        gxbVar.peer_id = facVar.peer_id;
        gxbVar.receiver_id = facVar.ephemeralReceiverBotId;
        if (i != 0) {
            gxbVar.top_msg_id = i;
            gxbVar.flags |= 2;
        }
        gxbVar.date = facVar.date;
        gxbVar.message = facVar.message;
        gxbVar.transcribed = facVar.transcribed;
        gxbVar.transcription_timestamps = facVar.transcription_timestamps;
        gxbVar.entities = facVar.entities;
        gxbVar.media = facVar.media;
        gxbVar.reply_markup = facVar.reply_markup;
        gxbVar.reply_to = facVar.reply_to;
        gxbVar.rich_message = facVar.rich_message;
        gxbVar.via_bot_id = facVar.via_bot_id;
        gxbVar.anchor_msg_id = facVar.ephemeralAnchorMsgId;
        return gxbVar;
    }

    public static u54 g(int i) {
        u54 u54Var;
        u54 u54Var2 = a[i];
        if (u54Var2 != null) {
            return u54Var2;
        }
        synchronized (u54.class) {
            u54Var = a[i];
            if (u54Var == null) {
                u54[] u54VarArr = a;
                u54 u54Var3 = new u54(i);
                u54VarArr[i] = u54Var3;
                u54Var = u54Var3;
            }
        }
        return u54Var;
    }

    public final boolean a(TLMethod tLMethod, List list, yjf yjfVar) {
        lqb P0;
        lqb P02;
        if (list == null || list.isEmpty() || (tLMethod instanceof y5e)) {
            return true;
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMessage) {
            TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod;
            if (tL_messages_sendMessage.ephemeralReceiverBotId != 0) {
                y5e y5eVar = new y5e();
                y5eVar.peer = tL_messages_sendMessage.peer;
                if (tL_messages_sendMessage.ephemeralReceiverBotId == -1) {
                    y5eVar.receiver_id = new y7c();
                    y5eVar.welcome = true;
                } else {
                    y5eVar.receiver_id = getMessagesController().s1(tL_messages_sendMessage.ephemeralReceiverBotId);
                }
                y5eVar.query_id = 0L;
                y5eVar.message = tL_messages_sendMessage.message;
                y5eVar.entities = tL_messages_sendMessage.entities;
                y5eVar.media = null;
                y5eVar.reply_markup = tL_messages_sendMessage.reply_markup;
                y5eVar.rich_message = tL_messages_sendMessage.rich_message;
                y5eVar.random_id = tL_messages_sendMessage.random_id;
                l5c l5cVar = tL_messages_sendMessage.reply_to;
                boolean z = l5cVar instanceof n5c;
                l5c l5cVar2 = l5cVar;
                if (z) {
                    n5c n5cVar = (n5c) l5cVar;
                    l5cVar2 = l5cVar;
                    if (z77.t3(n5cVar.reply_to_msg_id)) {
                        m5c m5cVar = new m5c();
                        m5cVar.id = z77.T(n5cVar.reply_to_msg_id);
                        l5cVar2 = m5cVar;
                    }
                }
                y5eVar.reply_to = l5cVar2;
                y5eVar.rich_message = tL_messages_sendMessage.rich_message;
                y5eVar.invert_media = tL_messages_sendMessage.invert_media;
                yjfVar.a(y5eVar);
                return false;
            }
            long m = nth.m(tL_messages_sendMessage.peer);
            if (m < 0 && (P02 = getMessagesController().P0(-m)) != null) {
                long f = f(tL_messages_sendMessage.message, P02.bot_info);
                if (f != 0) {
                    tL_messages_sendMessage.ephemeralReceiverBotId = f;
                    return a(tLMethod, list, yjfVar);
                }
            }
        }
        if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod;
            if (tL_messages_sendMedia.ephemeralReceiverBotId != 0) {
                y5e y5eVar2 = new y5e();
                y5eVar2.peer = tL_messages_sendMedia.peer;
                if (tL_messages_sendMedia.ephemeralReceiverBotId == -1) {
                    y5eVar2.receiver_id = new y7c();
                    y5eVar2.welcome = true;
                } else {
                    y5eVar2.receiver_id = getMessagesController().s1(tL_messages_sendMedia.ephemeralReceiverBotId);
                }
                y5eVar2.query_id = 0L;
                y5eVar2.message = tL_messages_sendMedia.message;
                y5eVar2.entities = tL_messages_sendMedia.entities;
                y5eVar2.media = tL_messages_sendMedia.media;
                if (tL_messages_sendMedia.transcribed && !y5eVar2.welcome) {
                    y5eVar2.transcribed = true;
                    y5eVar2.transcription_timestamps = tL_messages_sendMedia.transcription_timestamps;
                }
                y5eVar2.reply_markup = tL_messages_sendMedia.reply_markup;
                y5eVar2.rich_message = null;
                y5eVar2.random_id = tL_messages_sendMedia.random_id;
                l5c l5cVar3 = tL_messages_sendMedia.reply_to;
                boolean z2 = l5cVar3 instanceof n5c;
                l5c l5cVar4 = l5cVar3;
                if (z2) {
                    n5c n5cVar2 = (n5c) l5cVar3;
                    l5cVar4 = l5cVar3;
                    if (z77.t3(n5cVar2.reply_to_msg_id)) {
                        m5c m5cVar2 = new m5c();
                        m5cVar2.id = z77.T(n5cVar2.reply_to_msg_id);
                        l5cVar4 = m5cVar2;
                    }
                }
                y5eVar2.reply_to = l5cVar4;
                y5eVar2.invert_media = tL_messages_sendMedia.invert_media;
                yjfVar.a(y5eVar2);
                return false;
            }
            long m2 = nth.m(tL_messages_sendMedia.peer);
            if (m2 < 0 && (P0 = getMessagesController().P0(-m2)) != null) {
                long f2 = f(tL_messages_sendMedia.message, P0.bot_info);
                if (f2 != 0) {
                    tL_messages_sendMedia.ephemeralReceiverBotId = f2;
                    return a(tLMethod, list, yjfVar);
                }
            }
        }
        return true;
    }

    public final long d(long j, String str) {
        lqb P0;
        if (j >= 0 || (P0 = getMessagesController().P0(-j)) == null) {
            return 0L;
        }
        return f(str, P0.bot_info);
    }

    public final long e(String str, bm6 bm6Var) {
        String str2;
        if (str != null && bm6Var != null && !bm6Var.i() && str.startsWith("/") && str.length() >= 2) {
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
                for (int i = 0; i < bm6Var.m(); i++) {
                    qlb qlbVar = (qlb) bm6Var.n(i);
                    if (iif.t(getMessagesController().b2(Long.valueOf(qlbVar.user_id)), str2)) {
                        ArrayList<nlb> arrayList = qlbVar.commands;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            nlb nlbVar = arrayList.get(i2);
                            i2++;
                            nlb nlbVar2 = nlbVar;
                            if (nlbVar2.command.equalsIgnoreCase(substring)) {
                                if (nlbVar2.ephemeral) {
                                    return qlbVar.user_id;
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
            for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                qlb qlbVar2 = (qlb) bm6Var.n(i3);
                ArrayList<nlb> arrayList2 = qlbVar2.commands;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    nlb nlbVar3 = arrayList2.get(i4);
                    i4++;
                    nlb nlbVar4 = nlbVar3;
                    if (nlbVar4.command.equalsIgnoreCase(substring)) {
                        if (j != 0) {
                            return 0L;
                        }
                        j = qlbVar2.user_id;
                        z = nlbVar4.ephemeral;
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
        bm6 bm6Var = new bm6(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qlb qlbVar = (qlb) obj;
            bm6Var.k(qlbVar.user_id, qlbVar);
        }
        return e(str, bm6Var);
    }
}
