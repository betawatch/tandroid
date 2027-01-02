// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d44 extends ih0 {
    public static volatile d44[] a = new d44[4];

    public static lgc b(xub xubVar) {
        int i;
        int i2;
        lgc lgcVar = new lgc();
        lgcVar.out = xubVar.out;
        lgcVar.id = (xubVar.id & (-1879048193)) | 1610612736;
        ylc ylcVar = xubVar.from_id;
        if (ylcVar != null) {
            lgcVar.from_id = ylcVar;
            lgcVar.flags |= 256;
        }
        lgcVar.peer_id = xubVar.peer_id;
        int i3 = xubVar.anchor_msg_id;
        lgcVar.ephemeralAnchorMsgId = i3;
        if (xubVar.welcome || i3 != 0) {
            lgcVar.ephemeralReceiverBotId = -1L;
        } else {
            lgcVar.ephemeralReceiverBotId = xubVar.receiver_id;
        }
        lgcVar.date = xubVar.date;
        lgcVar.message = xubVar.message;
        lgcVar.transcribed = xubVar.transcribed;
        lgcVar.transcription_timestamps = xubVar.transcription_timestamps;
        if (xubVar.noforwards) {
            lgcVar.noforwards = true;
            lgcVar.flags |= 67108864;
        }
        if (xubVar.invert_media) {
            lgcVar.invert_media = true;
            lgcVar.flags |= TLObject.FLAG_27;
        }
        prc prcVar = xubVar.rich_message;
        if (prcVar != null) {
            lgcVar.rich_message = prcVar;
            lgcVar.flags2 |= TLObject.FLAG_13;
        }
        ArrayList<wcc> arrayList = xubVar.entities;
        if (arrayList != null && !arrayList.isEmpty()) {
            lgcVar.entities = xubVar.entities;
            lgcVar.flags |= 128;
        }
        fec fecVar = xubVar.media;
        if (fecVar != null && xubVar.rich_message == null) {
            lgcVar.media = fecVar;
            lgcVar.flags |= 512;
        }
        rqc rqcVar = xubVar.reply_markup;
        if (rqcVar != null) {
            lgcVar.reply_markup = rqcVar;
            lgcVar.flags |= 64;
        }
        long j = xubVar.via_bot_id;
        if (j != 0) {
            lgcVar.via_bot_id = j;
            lgcVar.flags |= 2048;
        }
        agc agcVar = xubVar.reply_to;
        if (agcVar != null) {
            agc agcVar2 = (agc) TLObject.deepCopy(agcVar, new cp3((byte) 14));
            lgcVar.reply_to = agcVar2;
            if (xubVar.reply_to.reply_to_ephemeral && (i2 = agcVar2.reply_to_msg_id) != 0) {
                agcVar2.reply_to_msg_id = (i2 & (-1879048193)) | 1610612752;
            }
            if (agcVar2.reply_to_top_id == 0 && (i = xubVar.top_msg_id) != 0) {
                agcVar2.reply_to_top_id = i;
                agcVar2.forum_topic = true;
                agcVar2.flags |= 2;
            }
            lgcVar.flags |= 8;
        } else if (xubVar.top_msg_id != 0) {
            bgc bgcVar = new bgc();
            lgcVar.reply_to = bgcVar;
            bgcVar.reply_to_top_id = xubVar.top_msg_id;
            bgcVar.forum_topic = true;
            bgcVar.flags |= 2;
            lgcVar.flags |= 8;
        }
        n57.E0(lgcVar);
        return lgcVar;
    }

    public static yub c(int i, a9c a9cVar) {
        yub yubVar = new yub();
        yubVar.out = a9cVar.out;
        yubVar.invert_media = a9cVar.invert_media;
        yubVar.noforwards = a9cVar.noforwards;
        yubVar.id = n57.T(a9cVar.id);
        yubVar.from_id = a9cVar.from_id;
        yubVar.peer_id = a9cVar.peer_id;
        yubVar.receiver_id = a9cVar.ephemeralReceiverBotId;
        if (i != 0) {
            yubVar.top_msg_id = i;
            yubVar.flags |= 2;
        }
        yubVar.date = a9cVar.date;
        yubVar.message = a9cVar.message;
        yubVar.transcribed = a9cVar.transcribed;
        yubVar.transcription_timestamps = a9cVar.transcription_timestamps;
        yubVar.entities = a9cVar.entities;
        yubVar.media = a9cVar.media;
        yubVar.reply_markup = a9cVar.reply_markup;
        yubVar.reply_to = a9cVar.reply_to;
        yubVar.rich_message = a9cVar.rich_message;
        yubVar.via_bot_id = a9cVar.via_bot_id;
        yubVar.anchor_msg_id = a9cVar.ephemeralAnchorMsgId;
        return yubVar;
    }

    public static d44 g(int i) {
        d44 d44Var;
        d44 d44Var2 = a[i];
        if (d44Var2 != null) {
            return d44Var2;
        }
        synchronized (d44.class) {
            d44Var = a[i];
            if (d44Var == null) {
                d44[] d44VarArr = a;
                d44 d44Var3 = new d44(i);
                d44VarArr[i] = d44Var3;
                d44Var = d44Var3;
            }
        }
        return d44Var;
    }

    public final boolean a(TLMethod tLMethod, List list, xjf xjfVar) {
        nlb P0;
        nlb P02;
        if (list == null || list.isEmpty() || (tLMethod instanceof d6e)) {
            return true;
        }
        if (tLMethod instanceof dfe) {
            dfe dfeVar = (dfe) tLMethod;
            if (dfeVar.ephemeralReceiverBotId != 0) {
                d6e d6eVar = new d6e();
                d6eVar.peer = dfeVar.peer;
                if (dfeVar.ephemeralReceiverBotId == -1) {
                    d6eVar.receiver_id = new i6c();
                    d6eVar.welcome = true;
                } else {
                    d6eVar.receiver_id = getMessagesController().s1(dfeVar.ephemeralReceiverBotId);
                }
                d6eVar.query_id = 0L;
                d6eVar.message = dfeVar.message;
                d6eVar.entities = dfeVar.entities;
                d6eVar.media = null;
                d6eVar.reply_markup = dfeVar.reply_markup;
                d6eVar.rich_message = dfeVar.rich_message;
                d6eVar.random_id = dfeVar.random_id;
                v3c v3cVar = dfeVar.reply_to;
                boolean z = v3cVar instanceof x3c;
                v3c v3cVar2 = v3cVar;
                if (z) {
                    x3c x3cVar = (x3c) v3cVar;
                    v3cVar2 = v3cVar;
                    if (n57.t3(x3cVar.reply_to_msg_id)) {
                        w3c w3cVar = new w3c();
                        w3cVar.id = n57.T(x3cVar.reply_to_msg_id);
                        v3cVar2 = w3cVar;
                    }
                }
                d6eVar.reply_to = v3cVar2;
                d6eVar.rich_message = dfeVar.rich_message;
                d6eVar.invert_media = dfeVar.invert_media;
                xjfVar.a(d6eVar);
                return false;
            }
            long m = pth.m(dfeVar.peer);
            if (m < 0 && (P02 = getMessagesController().P0(-m)) != null) {
                long f = f(dfeVar.message, P02.bot_info);
                if (f != 0) {
                    dfeVar.ephemeralReceiverBotId = f;
                    return a(tLMethod, list, xjfVar);
                }
            }
        }
        if (tLMethod instanceof cfe) {
            cfe cfeVar = (cfe) tLMethod;
            if (cfeVar.ephemeralReceiverBotId != 0) {
                d6e d6eVar2 = new d6e();
                d6eVar2.peer = cfeVar.peer;
                if (cfeVar.ephemeralReceiverBotId == -1) {
                    d6eVar2.receiver_id = new i6c();
                    d6eVar2.welcome = true;
                } else {
                    d6eVar2.receiver_id = getMessagesController().s1(cfeVar.ephemeralReceiverBotId);
                }
                d6eVar2.query_id = 0L;
                d6eVar2.message = cfeVar.message;
                d6eVar2.entities = cfeVar.entities;
                d6eVar2.media = cfeVar.media;
                if (cfeVar.transcribed && !d6eVar2.welcome) {
                    d6eVar2.transcribed = true;
                    d6eVar2.transcription_timestamps = cfeVar.transcription_timestamps;
                }
                d6eVar2.reply_markup = cfeVar.reply_markup;
                d6eVar2.rich_message = null;
                d6eVar2.random_id = cfeVar.random_id;
                v3c v3cVar3 = cfeVar.reply_to;
                boolean z2 = v3cVar3 instanceof x3c;
                v3c v3cVar4 = v3cVar3;
                if (z2) {
                    x3c x3cVar2 = (x3c) v3cVar3;
                    v3cVar4 = v3cVar3;
                    if (n57.t3(x3cVar2.reply_to_msg_id)) {
                        w3c w3cVar2 = new w3c();
                        w3cVar2.id = n57.T(x3cVar2.reply_to_msg_id);
                        v3cVar4 = w3cVar2;
                    }
                }
                d6eVar2.reply_to = v3cVar4;
                d6eVar2.invert_media = cfeVar.invert_media;
                xjfVar.a(d6eVar2);
                return false;
            }
            long m2 = pth.m(cfeVar.peer);
            if (m2 < 0 && (P0 = getMessagesController().P0(-m2)) != null) {
                long f2 = f(cfeVar.message, P0.bot_info);
                if (f2 != 0) {
                    cfeVar.ephemeralReceiverBotId = f2;
                    return a(tLMethod, list, xjfVar);
                }
            }
        }
        return true;
    }

    public final long d(long j, String str) {
        nlb P0;
        if (j >= 0 || (P0 = getMessagesController().P0(-j)) == null) {
            return 0L;
        }
        return f(str, P0.bot_info);
    }

    public final long e(String str, xj6 xj6Var) {
        String str2;
        if (str != null && xj6Var != null && !xj6Var.i() && str.startsWith("/") && str.length() >= 2) {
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
                for (int i = 0; i < xj6Var.m(); i++) {
                    igb igbVar = (igb) xj6Var.n(i);
                    if (hif.t(getMessagesController().b2(Long.valueOf(igbVar.user_id)), str2)) {
                        ArrayList<fgb> arrayList = igbVar.commands;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            fgb fgbVar = arrayList.get(i2);
                            i2++;
                            fgb fgbVar2 = fgbVar;
                            if (fgbVar2.command.equalsIgnoreCase(substring)) {
                                if (fgbVar2.ephemeral) {
                                    return igbVar.user_id;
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
            for (int i3 = 0; i3 < xj6Var.m(); i3++) {
                igb igbVar2 = (igb) xj6Var.n(i3);
                ArrayList<fgb> arrayList2 = igbVar2.commands;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    fgb fgbVar3 = arrayList2.get(i4);
                    i4++;
                    fgb fgbVar4 = fgbVar3;
                    if (fgbVar4.command.equalsIgnoreCase(substring)) {
                        if (j != 0) {
                            return 0L;
                        }
                        j = igbVar2.user_id;
                        z = fgbVar4.ephemeral;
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
        xj6 xj6Var = new xj6(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            igb igbVar = (igb) obj;
            xj6Var.k(igbVar.user_id, igbVar);
        }
        return e(str, xj6Var);
    }
}
