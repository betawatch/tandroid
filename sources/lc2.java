// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class lc2 {
    public static boolean A(int i, jlb jlbVar, int i2) {
        return y(i2, E(i, jlbVar));
    }

    public static boolean B(jlb jlbVar) {
        if (!T(jlbVar) || jlbVar.creator) {
            return true;
        }
        klb klbVar = jlbVar.admin_rights;
        if (klbVar != null && klbVar.post_messages) {
            return true;
        }
        if (jlbVar.broadcast || jlbVar.gigagroup) {
            return jlbVar.gigagroup && N(jlbVar);
        }
        return true;
    }

    public static boolean C(mlb mlbVar, int i) {
        if (mlbVar == null) {
            return false;
        }
        if (i == 0) {
            return mlbVar.pin_messages;
        }
        if (i == 1) {
            return mlbVar.change_info;
        }
        if (i == 3) {
            return mlbVar.invite_users;
        }
        if (i == 26) {
            return mlbVar.send_reactions;
        }
        if (i == 27) {
            return mlbVar.manage_linked_peers;
        }
        switch (i) {
            case 6:
                return mlbVar.send_messages;
            case 7:
                return mlbVar.send_media;
            case 8:
                return mlbVar.send_stickers;
            case 9:
                return mlbVar.embed_links;
            case 10:
                return mlbVar.send_polls;
            case 11:
                return mlbVar.view_messages;
            default:
                switch (i) {
                    case 15:
                        return mlbVar.manage_topics;
                    case 16:
                        return mlbVar.send_photos;
                    case 17:
                        return mlbVar.send_videos;
                    case 18:
                        return mlbVar.send_audios;
                    case 19:
                        return mlbVar.send_docs;
                    case 20:
                        return mlbVar.send_voices;
                    case 21:
                        return mlbVar.send_roundvideos;
                    case 22:
                        return mlbVar.send_plain;
                    default:
                        return false;
                }
        }
    }

    public static String D(mlb mlbVar) {
        StringBuilder sb = new StringBuilder(String.valueOf(mlbVar.view_messages ? 1 : 0) + (mlbVar.send_messages ? 1 : 0));
        sb.append(mlbVar.send_media ? 1 : 0);
        StringBuilder sb2 = new StringBuilder(sb.toString() + (mlbVar.send_stickers ? 1 : 0));
        sb2.append(mlbVar.send_gifs ? 1 : 0);
        StringBuilder sb3 = new StringBuilder(sb2.toString() + (mlbVar.send_games ? 1 : 0));
        sb3.append(mlbVar.send_inline ? 1 : 0);
        StringBuilder sb4 = new StringBuilder(sb3.toString() + (mlbVar.embed_links ? 1 : 0));
        sb4.append(mlbVar.send_polls ? 1 : 0);
        StringBuilder sb5 = new StringBuilder(sb4.toString() + (mlbVar.invite_users ? 1 : 0));
        sb5.append(mlbVar.change_info ? 1 : 0);
        StringBuilder sb6 = new StringBuilder(sb5.toString() + (mlbVar.pin_messages ? 1 : 0));
        sb6.append(mlbVar.manage_topics ? 1 : 0);
        StringBuilder sb7 = new StringBuilder(sb6.toString() + (mlbVar.send_photos ? 1 : 0));
        sb7.append(mlbVar.send_videos ? 1 : 0);
        StringBuilder sb8 = new StringBuilder(sb7.toString() + (mlbVar.send_roundvideos ? 1 : 0));
        sb8.append(mlbVar.send_voices ? 1 : 0);
        StringBuilder sb9 = new StringBuilder(sb8.toString() + (mlbVar.send_audios ? 1 : 0));
        sb9.append(mlbVar.send_docs ? 1 : 0);
        StringBuilder sb10 = new StringBuilder(sb9.toString() + (mlbVar.send_plain ? 1 : 0));
        sb10.append(mlbVar.edit_rank ? 1 : 0);
        StringBuilder sb11 = new StringBuilder(sb10.toString() + (mlbVar.send_reactions ? 1 : 0));
        sb11.append(mlbVar.manage_linked_peers ? 1 : 0);
        return sb11.toString() + mlbVar.until_date;
    }

    public static jlb E(int i, jlb jlbVar) {
        if (jlbVar == null || jlbVar.linked_monoforum_id == 0) {
            return null;
        }
        return jlbVar.monoforum ? rd7.w1(i).O0(Long.valueOf(jlbVar.linked_monoforum_id)) : jlbVar;
    }

    public static int F(jlb jlbVar) {
        if (jlbVar == null) {
            return 0;
        }
        amc amcVar = jlbVar.color;
        return (!(amcVar instanceof cmc) || (amcVar.flags & 1) == 0) ? (int) (jlbVar.id % 7) : amcVar.color;
    }

    public static long G(jlb jlbVar) {
        if (jlbVar == null) {
            return 0L;
        }
        amc amcVar = jlbVar.color;
        if (!(amcVar instanceof cmc) || (amcVar.flags & 2) == 0) {
            return 0L;
        }
        return amcVar.background_emoji_id;
    }

    public static int H(pwb pwbVar) {
        if ((pwbVar.flags & 128) != 0) {
            return pwbVar.volume;
        }
        return 10000;
    }

    public static int I(jlb jlbVar) {
        if (jlbVar == null) {
            return 0;
        }
        amc amcVar = jlbVar.profile_color;
        if (!(amcVar instanceof cmc) || (amcVar.flags & 1) == 0) {
            return -1;
        }
        return amcVar.color;
    }

    public static long J(jlb jlbVar) {
        if (jlbVar == null) {
            return 0L;
        }
        xtb xtbVar = jlbVar.emoji_status;
        if (xtbVar instanceof ztb) {
            return ((ztb) xtbVar).pattern_document_id;
        }
        amc amcVar = jlbVar.profile_color;
        if (!(amcVar instanceof cmc) || (amcVar.flags & 2) == 0) {
            return 0L;
        }
        return amcVar.background_emoji_id;
    }

    public static String K(boolean z, jlb jlbVar) {
        if (jlbVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(jlbVar.username) && !z) {
            return jlbVar.username;
        }
        if (jlbVar.usernames != null) {
            for (int i = 0; i < jlbVar.usernames.size(); i++) {
                wad wadVar = jlbVar.usernames.get(i);
                if (wadVar != null && (((wadVar.active && !z) || wadVar.editable) && !TextUtils.isEmpty(wadVar.username))) {
                    return wadVar.username;
                }
            }
        }
        if (TextUtils.isEmpty(jlbVar.username) || !z) {
            return null;
        }
        ArrayList<wad> arrayList = jlbVar.usernames;
        if (arrayList == null || arrayList.size() <= 0) {
            return jlbVar.username;
        }
        return null;
    }

    public static String L(int i, jlb jlbVar) {
        return i == 23 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749204, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachGifRestrictedForever", null, 2131753922, new Object[0]) : md6.a0("AttachGifRestricted", null, 2131753923, md6.v(jlbVar.banned_rights.until_date)) : i == 8 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749198, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachStickersRestrictedForever", null, 2131753887, new Object[0]) : md6.a0("AttachStickersRestricted", null, 2131753888, md6.v(jlbVar.banned_rights.until_date)) : i == 16 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749201, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachPhotoRestrictedForever", null, 2131753898, new Object[0]) : md6.a0("AttachPhotoRestricted", null, 2131753899, md6.v(jlbVar.banned_rights.until_date)) : i == 17 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749197, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachVideoRestrictedForever", null, 2131753883, new Object[0]) : md6.a0("AttachVideoRestricted", null, 2131753884, md6.v(jlbVar.banned_rights.until_date)) : i == 19 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749206, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachDocumentsRestrictedForever", null, 2131753926, new Object[0]) : md6.a0("AttachDocumentsRestricted", null, 2131753927, md6.v(jlbVar.banned_rights.until_date)) : i == 7 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749202, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]) : md6.a0("AttachMediaRestricted", null, 2131753909, md6.v(jlbVar.banned_rights.until_date)) : i == 18 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749207, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachAudioRestrictedForever", null, 2131753933, new Object[0]) : md6.a0("AttachAudioRestricted", null, 2131753934, md6.v(jlbVar.banned_rights.until_date)) : i == 22 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749200, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachPlainRestrictedForever", null, 2131753896, new Object[0]) : md6.a0("AttachPlainRestricted", null, 2131753897, md6.v(jlbVar.banned_rights.until_date)) : i == 21 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749199, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachRoundRestrictedForever", null, 2131753891, new Object[0]) : md6.a0("AttachRoundRestricted", null, 2131753892, md6.v(jlbVar.banned_rights.until_date)) : i == 20 ? (jlbVar == null || P(i, jlbVar)) ? md6.M0(2131749196, null) : pm.F1(jlbVar.banned_rights) ? md6.a0("AttachVoiceRestrictedForever", null, 2131753880, new Object[0]) : md6.a0("AttachVoiceRestricted", null, 2131753881, md6.v(jlbVar.banned_rights.until_date)) : "";
    }

    public static long M(jlb jlbVar, nlb nlbVar, boolean z) {
        long j;
        klb klbVar;
        ylc ylcVar;
        if (jlbVar != null && nlbVar != null && (ylcVar = nlbVar.default_send_as) != null) {
            long j2 = ylcVar.user_id;
            if (j2 != 0) {
                return j2;
            }
            j = ylcVar.channel_id;
            if (!z) {
                return j;
            }
        } else if (jlbVar != null && (klbVar = jlbVar.admin_rights) != null && klbVar.anonymous) {
            j = jlbVar.id;
            if (!z) {
                return j;
            }
        } else {
            if (jlbVar == null || !V(jlbVar) || jlbVar.signatures) {
                return yhf.h(yhf.w0).e();
            }
            j = jlbVar.id;
            if (!z) {
                return j;
            }
        }
        return -j;
    }

    public static boolean N(jlb jlbVar) {
        if (jlbVar == null) {
            return false;
        }
        if (jlbVar.creator) {
            return true;
        }
        klb klbVar = jlbVar.admin_rights;
        return (klbVar == null || klbVar.flags == 0) ? false : true;
    }

    public static boolean O(jlb jlbVar, String str) {
        if (jlbVar == null) {
            return false;
        }
        if (!TextUtils.isEmpty(jlbVar.username)) {
            return jlbVar.username.equalsIgnoreCase(str);
        }
        if (jlbVar.usernames != null) {
            for (int i = 0; i < jlbVar.usernames.size(); i++) {
                wad wadVar = jlbVar.usernames.get(i);
                if (wadVar != null && wadVar.active && !TextUtils.isEmpty(wadVar.username) && wadVar.username.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean P(int i, jlb jlbVar) {
        if (jlbVar == null) {
            return false;
        }
        if (C(jlbVar.banned_rights, i) && C(jlbVar.default_banned_rights, i)) {
            return true;
        }
        return C(jlbVar.default_banned_rights, i);
    }

    public static boolean Q(int i) {
        return i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 12 || i == 13 || i == 15;
    }

    public static boolean R(jlb jlbVar) {
        return (V(jlbVar) || n0(jlbVar)) && !p0(jlbVar);
    }

    public static boolean S(int i, long j) {
        return T(rd7.w1(i).O0(Long.valueOf(j)));
    }

    public static boolean T(jlb jlbVar) {
        return (jlbVar instanceof mob) || (jlbVar instanceof nob) || Y(jlbVar);
    }

    public static boolean U(int i, long j) {
        return V(rd7.w1(i).O0(Long.valueOf(j)));
    }

    public static boolean V(jlb jlbVar) {
        return T(jlbVar) && !n0(jlbVar);
    }

    public static boolean W(jlb jlbVar) {
        if (T(jlbVar)) {
            return !jlbVar.megagroup || jlbVar.gigagroup;
        }
        return false;
    }

    public static boolean X(int i, jlb jlbVar) {
        jlb O0;
        return (jlbVar == null || jlbVar.linked_community_id == 0 || (O0 = rd7.w1(i).O0(Long.valueOf(jlbVar.linked_community_id))) == null || !O0.collapsed_in_dialogs) ? false : true;
    }

    public static boolean Y(jlb jlbVar) {
        return (jlbVar instanceof hpb) || (jlbVar instanceof ipb);
    }

    public static boolean Z(int i, long j) {
        rd7 w1 = rd7.w1(i);
        jlb O0 = w1.O0(Long.valueOf(j));
        nlb P0 = w1.P0(j);
        return (!n0(O0) || P0 == null || P0.linked_chat_id == 0) ? false : true;
    }

    public static boolean a(jlb jlbVar) {
        if (yda.m) {
            return true;
        }
        return jlbVar != null && jlbVar.forum_tabs;
    }

    public static boolean a0(jlb jlbVar) {
        return (jlbVar instanceof fpb) || (jlbVar instanceof nob) || (jlbVar instanceof ipb);
    }

    public static boolean b(jlb jlbVar) {
        if (!T(jlbVar)) {
            return jlbVar.migrated_to == null;
        }
        if (!jlbVar.megagroup) {
            return false;
        }
        klb klbVar = jlbVar.admin_rights;
        return (klbVar != null && (klbVar.post_messages || klbVar.add_admins)) || jlbVar.creator;
    }

    public static boolean b0(int i, long j) {
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.forum;
        }
        return false;
    }

    public static boolean c(jlb jlbVar) {
        return w(27, jlbVar);
    }

    public static boolean c0(jlb jlbVar) {
        return jlbVar != null && jlbVar.forum;
    }

    public static boolean d(jlb jlbVar) {
        return w(1, jlbVar);
    }

    public static boolean d0(int i, long j) {
        return j > 0 ? f0(i, rd7.w1(i).b2(Long.valueOf(j))) : e0(i, rd7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean e(int i, jlb jlbVar, xvb xvbVar) {
        a9c a9cVar;
        a9c a9cVar2;
        if (xvbVar == null || xvbVar.id != 1) {
            if (!w(13, jlbVar)) {
                if (q0(i, xvbVar) && (a9cVar = xvbVar.topMessage) != null && (a9cVar2 = xvbVar.topicStartMessage) != null) {
                    int i2 = a9cVar.id - a9cVar2.id;
                    ArrayList<n57> arrayList = xvbVar.groupedMessages;
                    if (i2 > Math.max(1, arrayList == null ? 0 : arrayList.size()) || !n57.L5(xvbVar.from_id, xvbVar.topMessage.from_id)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e0(int i, jlb jlbVar) {
        return jlbVar != null && g0(jlbVar.linked_community_id, i, -jlbVar.id);
    }

    public static boolean f(jlb jlbVar) {
        return w(14, jlbVar);
    }

    public static boolean f0(int i, w8d w8dVar) {
        return w8dVar != null && g0(w8dVar.linked_community_id, i, w8dVar.id);
    }

    public static boolean g(int i, jlb jlbVar) {
        return A(i, jlbVar, 24);
    }

    public static boolean g0(long j, int i, long j2) {
        nlb P0;
        ArrayList<kpb> arrayList;
        if (j != 0 && j2 != 0 && (P0 = rd7.w1(i).P0(j)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                kpb kpbVar = arrayList.get(i2);
                i2++;
                kpb kpbVar2 = kpbVar;
                if (pth.n(kpbVar2.peer) == j2 && h3h.a(kpbVar2.flags, 1) && !kpbVar2.visible) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h(jlb jlbVar) {
        boolean z;
        if (jlbVar == null) {
            return false;
        }
        if (jlbVar.creator) {
            return true;
        }
        mlb mlbVar = jlbVar.banned_rights;
        if (mlbVar == null) {
            mlb mlbVar2 = jlbVar.default_banned_rights;
            if (mlbVar2 == null) {
                return true;
            }
            z = mlbVar2.edit_rank;
        } else {
            z = mlbVar.edit_rank;
        }
        return !z;
    }

    public static boolean h0(jlb jlbVar) {
        if (jlbVar != null) {
            return i0(rd7.w1(yhf.w0).P0(jlbVar.id));
        }
        return false;
    }

    public static boolean i(int i, jlb jlbVar, xvb xvbVar) {
        return y(15, jlbVar) || q0(i, xvbVar);
    }

    public static boolean i0(nlb nlbVar) {
        int i;
        return nlbVar != null && (i = nlbVar.boosts_unrestrict) > 0 && nlbVar.boosts_applied - i >= 0;
    }

    public static boolean j(jlb jlbVar) {
        klb klbVar;
        if (w(0, jlbVar)) {
            return true;
        }
        return T(jlbVar) && !jlbVar.megagroup && (klbVar = jlbVar.admin_rights) != null && klbVar.edit_messages;
    }

    public static boolean j0(jlb jlbVar) {
        return (jlbVar == null || (jlbVar instanceof dpb) || a0(jlbVar) || jlbVar.left || jlbVar.kicked || jlbVar.deactivated) ? false : true;
    }

    public static boolean k(jlb jlbVar) {
        if (!T(jlbVar)) {
            return false;
        }
        if (!jlbVar.megagroup && jlbVar.signatures && N(jlbVar) && B(jlbVar)) {
            return true;
        }
        if (jlbVar.megagroup) {
            return t0(jlbVar) || jlbVar.has_geo || jlbVar.has_link;
        }
        return false;
    }

    public static boolean k0(jlb jlbVar) {
        if (jlbVar == null || (jlbVar instanceof dpb) || a0(jlbVar) || jlbVar.kicked || jlbVar.deactivated) {
            return true;
        }
        mlb mlbVar = jlbVar.banned_rights;
        return mlbVar != null && mlbVar.view_messages;
    }

    public static boolean l(jlb jlbVar) {
        if (h0(jlbVar)) {
            return true;
        }
        return w(19, jlbVar);
    }

    public static boolean l0(jlb jlbVar) {
        return jlbVar == null || (jlbVar instanceof dpb) || a0(jlbVar) || jlbVar.left || jlbVar.deactivated;
    }

    public static boolean m(jlb jlbVar) {
        if (h0(jlbVar)) {
            return true;
        }
        return w(9, jlbVar);
    }

    public static boolean m0(int i, long j) {
        jlb O0 = rd7.w1(i).O0(Long.valueOf(j));
        return T(O0) && O0.megagroup;
    }

    public static boolean n(jlb jlbVar) {
        if (r0(jlbVar) && jlbVar != null && jlbVar.join_to_send) {
            return false;
        }
        if (h0(jlbVar)) {
            return true;
        }
        return w(6, jlbVar);
    }

    public static boolean n0(jlb jlbVar) {
        return T(jlbVar) && jlbVar.megagroup;
    }

    public static boolean o(jlb jlbVar) {
        if (h0(jlbVar)) {
            return true;
        }
        return w(18, jlbVar);
    }

    public static boolean o0(int i, long j) {
        jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.monoforum;
        }
        return false;
    }

    public static boolean p(jlb jlbVar) {
        if (h0(jlbVar)) {
            return true;
        }
        return w(16, jlbVar);
    }

    public static boolean p0(jlb jlbVar) {
        return jlbVar != null && jlbVar.monoforum;
    }

    public static boolean q(jlb jlbVar) {
        if (h0(jlbVar)) {
            return true;
        }
        return w(22, jlbVar);
    }

    public static boolean q0(int i, xvb xvbVar) {
        if (xvbVar == null) {
            return false;
        }
        if (xvbVar.my) {
            return true;
        }
        ylc ylcVar = xvbVar.from_id;
        return (ylcVar instanceof umc) && ylcVar.user_id == yhf.h(i).n;
    }

    public static boolean r(jlb jlbVar) {
        if (p0(jlbVar)) {
            return false;
        }
        if (h0(jlbVar)) {
            return true;
        }
        return w(10, jlbVar);
    }

    public static boolean r0(jlb jlbVar) {
        return jlbVar == null || (jlbVar instanceof dpb) || a0(jlbVar) || jlbVar.left || jlbVar.kicked || jlbVar.deactivated;
    }

    public static boolean s(jlb jlbVar) {
        if (h0(jlbVar)) {
            return true;
        }
        return w(21, jlbVar);
    }

    public static boolean s0(jlb jlbVar) {
        nlb P0;
        return (jlbVar == null || (P0 = rd7.w1(yhf.w0).P0(jlbVar.id)) == null || P0.boosts_unrestrict <= 0) ? false : true;
    }

    public static boolean t(jlb jlbVar) {
        if (h0(jlbVar)) {
            return true;
        }
        return w(8, jlbVar);
    }

    public static boolean t0(jlb jlbVar) {
        return !TextUtils.isEmpty(K(false, jlbVar));
    }

    public static boolean u(jlb jlbVar) {
        if (h0(jlbVar)) {
            return true;
        }
        return w(17, jlbVar);
    }

    public static boolean u0(jlb jlbVar) {
        if (jlbVar != null) {
            return (jlbVar.forum && jlbVar.forum_sidebar) || jlbVar.monoforum;
        }
        return false;
    }

    public static boolean v(jlb jlbVar) {
        if (h0(jlbVar)) {
            return true;
        }
        return w(20, jlbVar);
    }

    public static boolean v0(int i, w8d w8dVar) {
        jlb O0;
        return (w8dVar == null || w8dVar.linked_community_id == 0 || (O0 = rd7.w1(i).O0(Long.valueOf(w8dVar.linked_community_id))) == null || !O0.collapsed_in_dialogs) ? false : true;
    }

    public static boolean w(int i, jlb jlbVar) {
        mlb mlbVar;
        if (jlbVar != null && !y(i, jlbVar)) {
            if (!C(jlbVar.banned_rights, i)) {
                if (i != 0 && i != 1 && i != 3 && i != 26 && i != 27) {
                    switch (i) {
                        default:
                            switch (i) {
                            }
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                            if ((jlbVar.admin_rights != null || Q(i)) && ((mlbVar = jlbVar.default_banned_rights) != null ? C(mlbVar, i) : !((jlbVar instanceof TLRPC.TL_chat_layer92) || (jlbVar instanceof TLRPC.TL_chat_old) || (jlbVar instanceof TLRPC.TL_chat_old2) || (jlbVar instanceof TLRPC.TL_channel_layer92) || (jlbVar instanceof TLRPC.TL_channel_layer77) || (jlbVar instanceof TLRPC.TL_channel_layer72) || (jlbVar instanceof TLRPC.TL_channel_layer67) || (jlbVar instanceof TLRPC.TL_channel_layer48) || (jlbVar instanceof TLRPC.TL_channel_old)))) {
                            }
                            break;
                    }
                    return false;
                }
                if (jlbVar.admin_rights != null) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean w0(nlb nlbVar, String str) {
        fob fobVar = nlbVar.available_reactions;
        if (fobVar instanceof gob) {
            return true;
        }
        if (fobVar instanceof iob) {
            iob iobVar = (iob) fobVar;
            for (int i = 0; i < iobVar.reactions.size(); i++) {
                if ((iobVar.reactions.get(i) instanceof eqc) && TextUtils.equals(((eqc) iobVar.reactions.get(i)).emoticon, str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r2 == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x(jlb jlbVar, TLRPC.ChannelParticipant channelParticipant, int i) {
        mlb mlbVar;
        boolean z;
        if (jlbVar != null) {
            if (channelParticipant != null) {
                klb klbVar = channelParticipant.admin_rights;
                if (klbVar != null) {
                    if (i == 0) {
                        z = klbVar.pin_messages;
                    } else if (i == 1) {
                        z = klbVar.change_info;
                    } else if (i == 2) {
                        z = klbVar.ban_users;
                    } else if (i == 3) {
                        z = klbVar.invite_users;
                    } else if (i == 4) {
                        z = klbVar.add_admins;
                    } else if (i == 5) {
                        z = klbVar.post_messages;
                    } else if (i != 27) {
                        switch (i) {
                            case 12:
                                z = klbVar.edit_messages;
                                break;
                            case 13:
                                z = klbVar.delete_messages;
                                break;
                            case 14:
                                z = klbVar.manage_call;
                                break;
                            case 15:
                                z = klbVar.manage_topics;
                                break;
                            default:
                                z = false;
                                break;
                        }
                    } else {
                        z = klbVar.manage_linked_peers;
                    }
                }
                if (!C(channelParticipant.banned_rights, i)) {
                    if (i != 0 && i != 1 && i != 3 && i != 26 && i != 27) {
                        switch (i) {
                            default:
                                switch (i) {
                                }
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                                if ((channelParticipant.admin_rights != null || Q(i)) && ((mlbVar = jlbVar.default_banned_rights) != null ? C(mlbVar, i) : !((jlbVar instanceof TLRPC.TL_chat_layer92) || (jlbVar instanceof TLRPC.TL_chat_old) || (jlbVar instanceof TLRPC.TL_chat_old2) || (jlbVar instanceof TLRPC.TL_channel_layer92) || (jlbVar instanceof TLRPC.TL_channel_layer77) || (jlbVar instanceof TLRPC.TL_channel_layer72) || (jlbVar instanceof TLRPC.TL_channel_layer67) || (jlbVar instanceof TLRPC.TL_channel_layer48) || (jlbVar instanceof TLRPC.TL_channel_old)))) {
                                }
                                break;
                        }
                        return false;
                    }
                    if (channelParticipant.admin_rights != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean y(int i, jlb jlbVar) {
        boolean z;
        if (jlbVar != null) {
            if (!jlbVar.creator) {
                klb klbVar = jlbVar.admin_rights;
                if (klbVar != null) {
                    if (i == 0) {
                        z = klbVar.pin_messages;
                    } else if (i == 1) {
                        z = klbVar.change_info;
                    } else if (i == 2) {
                        z = klbVar.ban_users;
                    } else if (i == 3) {
                        z = klbVar.invite_users;
                    } else if (i == 4) {
                        z = klbVar.add_admins;
                    } else if (i == 5) {
                        z = klbVar.post_messages;
                    } else if (i == 24) {
                        z = klbVar.manage_direct_messages;
                    } else if (i == 25) {
                        z = klbVar.manage_ranks;
                    } else if (i == 27) {
                        z = klbVar.manage_linked_peers;
                    } else if (i != 28) {
                        switch (i) {
                            case 12:
                                z = klbVar.edit_messages;
                                break;
                            case 13:
                                z = klbVar.delete_messages;
                                break;
                            case 14:
                                z = klbVar.manage_call;
                                break;
                            case 15:
                                z = klbVar.manage_topics;
                                break;
                            default:
                                z = false;
                                break;
                        }
                    } else {
                        z = klbVar.manage_welcome_messages;
                    }
                    if (z) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean z(int i, int i2, long j) {
        return y(i2, E(i, rd7.w1(i).O0(Long.valueOf(-j))));
    }
}
