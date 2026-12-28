// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class pe2 {
    public static boolean A(int i, tub tubVar, int i2) {
        return y(i2, E(i, tubVar));
    }

    public static boolean B(tub tubVar) {
        if (!T(tubVar) || tubVar.creator) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights = tubVar.admin_rights;
        if (tL_chatAdminRights != null && tL_chatAdminRights.post_messages) {
            return true;
        }
        if (tubVar.broadcast || tubVar.gigagroup) {
            return tubVar.gigagroup && N(tubVar);
        }
        return true;
    }

    public static boolean C(TLRPC.TL_chatBannedRights tL_chatBannedRights, int i) {
        if (tL_chatBannedRights == null) {
            return false;
        }
        if (i == 0) {
            return tL_chatBannedRights.pin_messages;
        }
        if (i == 1) {
            return tL_chatBannedRights.change_info;
        }
        if (i == 3) {
            return tL_chatBannedRights.invite_users;
        }
        if (i == 26) {
            return tL_chatBannedRights.send_reactions;
        }
        if (i == 27) {
            return tL_chatBannedRights.manage_linked_peers;
        }
        switch (i) {
            case 6:
                return tL_chatBannedRights.send_messages;
            case 7:
                return tL_chatBannedRights.send_media;
            case 8:
                return tL_chatBannedRights.send_stickers;
            case 9:
                return tL_chatBannedRights.embed_links;
            case 10:
                return tL_chatBannedRights.send_polls;
            case 11:
                return tL_chatBannedRights.view_messages;
            default:
                switch (i) {
                    case 15:
                        return tL_chatBannedRights.manage_topics;
                    case 16:
                        return tL_chatBannedRights.send_photos;
                    case 17:
                        return tL_chatBannedRights.send_videos;
                    case 18:
                        return tL_chatBannedRights.send_audios;
                    case 19:
                        return tL_chatBannedRights.send_docs;
                    case 20:
                        return tL_chatBannedRights.send_voices;
                    case 21:
                        return tL_chatBannedRights.send_roundvideos;
                    case 22:
                        return tL_chatBannedRights.send_plain;
                    default:
                        return false;
                }
        }
    }

    public static String D(TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        StringBuilder sb = new StringBuilder(String.valueOf(tL_chatBannedRights.view_messages ? 1 : 0) + (tL_chatBannedRights.send_messages ? 1 : 0));
        sb.append(tL_chatBannedRights.send_media ? 1 : 0);
        StringBuilder sb2 = new StringBuilder(sb.toString() + (tL_chatBannedRights.send_stickers ? 1 : 0));
        sb2.append(tL_chatBannedRights.send_gifs ? 1 : 0);
        StringBuilder sb3 = new StringBuilder(sb2.toString() + (tL_chatBannedRights.send_games ? 1 : 0));
        sb3.append(tL_chatBannedRights.send_inline ? 1 : 0);
        StringBuilder sb4 = new StringBuilder(sb3.toString() + (tL_chatBannedRights.embed_links ? 1 : 0));
        sb4.append(tL_chatBannedRights.send_polls ? 1 : 0);
        StringBuilder sb5 = new StringBuilder(sb4.toString() + (tL_chatBannedRights.invite_users ? 1 : 0));
        sb5.append(tL_chatBannedRights.change_info ? 1 : 0);
        StringBuilder sb6 = new StringBuilder(sb5.toString() + (tL_chatBannedRights.pin_messages ? 1 : 0));
        sb6.append(tL_chatBannedRights.manage_topics ? 1 : 0);
        StringBuilder sb7 = new StringBuilder(sb6.toString() + (tL_chatBannedRights.send_photos ? 1 : 0));
        sb7.append(tL_chatBannedRights.send_videos ? 1 : 0);
        StringBuilder sb8 = new StringBuilder(sb7.toString() + (tL_chatBannedRights.send_roundvideos ? 1 : 0));
        sb8.append(tL_chatBannedRights.send_voices ? 1 : 0);
        StringBuilder sb9 = new StringBuilder(sb8.toString() + (tL_chatBannedRights.send_audios ? 1 : 0));
        sb9.append(tL_chatBannedRights.send_docs ? 1 : 0);
        StringBuilder sb10 = new StringBuilder(sb9.toString() + (tL_chatBannedRights.send_plain ? 1 : 0));
        sb10.append(tL_chatBannedRights.edit_rank ? 1 : 0);
        StringBuilder sb11 = new StringBuilder(sb10.toString() + (tL_chatBannedRights.send_reactions ? 1 : 0));
        sb11.append(tL_chatBannedRights.manage_linked_peers ? 1 : 0);
        return sb11.toString() + tL_chatBannedRights.until_date;
    }

    public static tub E(int i, tub tubVar) {
        if (tubVar == null || tubVar.linked_monoforum_id == 0) {
            return null;
        }
        return tubVar.monoforum ? gj7.w1(i).O0(Long.valueOf(tubVar.linked_monoforum_id)) : tubVar;
    }

    public static int F(tub tubVar) {
        if (tubVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = tubVar.color;
        return (!(peerColor instanceof TLRPC.TL_peerColor) || (peerColor.flags & 1) == 0) ? (int) (tubVar.id % 7) : peerColor.color;
    }

    public static long G(tub tubVar) {
        if (tubVar == null) {
            return 0L;
        }
        TLRPC.PeerColor peerColor = tubVar.color;
        if (!(peerColor instanceof TLRPC.TL_peerColor) || (peerColor.flags & 2) == 0) {
            return 0L;
        }
        return peerColor.background_emoji_id;
    }

    public static int H(d1c d1cVar) {
        if ((d1cVar.flags & 128) != 0) {
            return d1cVar.volume;
        }
        return 10000;
    }

    public static int I(tub tubVar) {
        if (tubVar == null) {
            return 0;
        }
        TLRPC.PeerColor peerColor = tubVar.profile_color;
        if (!(peerColor instanceof TLRPC.TL_peerColor) || (peerColor.flags & 1) == 0) {
            return -1;
        }
        return peerColor.color;
    }

    public static long J(tub tubVar) {
        if (tubVar == null) {
            return 0L;
        }
        TLRPC.EmojiStatus emojiStatus = tubVar.emoji_status;
        if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
            return ((TLRPC.TL_emojiStatusCollectible) emojiStatus).pattern_document_id;
        }
        TLRPC.PeerColor peerColor = tubVar.profile_color;
        if (!(peerColor instanceof TLRPC.TL_peerColor) || (peerColor.flags & 2) == 0) {
            return 0L;
        }
        return peerColor.background_emoji_id;
    }

    public static String K(tub tubVar, boolean z) {
        if (tubVar == null) {
            return null;
        }
        if (!TextUtils.isEmpty(tubVar.username) && !z) {
            return tubVar.username;
        }
        if (tubVar.usernames != null) {
            for (int i = 0; i < tubVar.usernames.size(); i++) {
                g1d g1dVar = tubVar.usernames.get(i);
                if (g1dVar != null && (((g1dVar.active && !z) || g1dVar.editable) && !TextUtils.isEmpty(g1dVar.username))) {
                    return g1dVar.username;
                }
            }
        }
        if (TextUtils.isEmpty(tubVar.username) || !z) {
            return null;
        }
        ArrayList<g1d> arrayList = tubVar.usernames;
        if (arrayList == null || arrayList.size() <= 0) {
            return tubVar.username;
        }
        return null;
    }

    public static String L(int i, tub tubVar) {
        return i == 23 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749204, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachGifRestrictedForever", null, 2131753922, new Object[0]) : ki6.a0("AttachGifRestricted", null, 2131753923, ki6.v(tubVar.banned_rights.until_date)) : i == 8 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749198, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachStickersRestrictedForever", null, 2131753887, new Object[0]) : ki6.a0("AttachStickersRestricted", null, 2131753888, ki6.v(tubVar.banned_rights.until_date)) : i == 16 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749201, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachPhotoRestrictedForever", null, 2131753898, new Object[0]) : ki6.a0("AttachPhotoRestricted", null, 2131753899, ki6.v(tubVar.banned_rights.until_date)) : i == 17 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749197, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachVideoRestrictedForever", null, 2131753883, new Object[0]) : ki6.a0("AttachVideoRestricted", null, 2131753884, ki6.v(tubVar.banned_rights.until_date)) : i == 19 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749206, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachDocumentsRestrictedForever", null, 2131753926, new Object[0]) : ki6.a0("AttachDocumentsRestricted", null, 2131753927, ki6.v(tubVar.banned_rights.until_date)) : i == 7 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749202, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachMediaRestrictedForever", null, 2131753908, new Object[0]) : ki6.a0("AttachMediaRestricted", null, 2131753909, ki6.v(tubVar.banned_rights.until_date)) : i == 18 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749207, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachAudioRestrictedForever", null, 2131753933, new Object[0]) : ki6.a0("AttachAudioRestricted", null, 2131753934, ki6.v(tubVar.banned_rights.until_date)) : i == 22 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749200, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachPlainRestrictedForever", null, 2131753896, new Object[0]) : ki6.a0("AttachPlainRestricted", null, 2131753897, ki6.v(tubVar.banned_rights.until_date)) : i == 21 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749199, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachRoundRestrictedForever", null, 2131753891, new Object[0]) : ki6.a0("AttachRoundRestricted", null, 2131753892, ki6.v(tubVar.banned_rights.until_date)) : i == 20 ? (tubVar == null || P(i, tubVar)) ? ki6.M0(2131749196, null) : nm.F1(tubVar.banned_rights) ? ki6.a0("AttachVoiceRestrictedForever", null, 2131753880, new Object[0]) : ki6.a0("AttachVoiceRestricted", null, 2131753881, ki6.v(tubVar.banned_rights.until_date)) : "";
    }

    public static long M(tub tubVar, vub vubVar, boolean z) {
        long j;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        cic cicVar;
        if (tubVar != null && vubVar != null && (cicVar = vubVar.default_send_as) != null) {
            long j2 = cicVar.user_id;
            if (j2 != 0) {
                return j2;
            }
            j = cicVar.channel_id;
            if (!z) {
                return j;
            }
        } else if (tubVar != null && (tL_chatAdminRights = tubVar.admin_rights) != null && tL_chatAdminRights.anonymous) {
            j = tubVar.id;
            if (!z) {
                return j;
            }
        } else {
            if (tubVar == null || !V(tubVar) || tubVar.signatures) {
                return b6f.h(b6f.w0).e();
            }
            j = tubVar.id;
            if (!z) {
                return j;
            }
        }
        return -j;
    }

    public static boolean N(tub tubVar) {
        if (tubVar == null) {
            return false;
        }
        if (tubVar.creator) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights = tubVar.admin_rights;
        return (tL_chatAdminRights == null || tL_chatAdminRights.flags == 0) ? false : true;
    }

    public static boolean O(tub tubVar, String str) {
        if (tubVar == null) {
            return false;
        }
        if (!TextUtils.isEmpty(tubVar.username)) {
            return tubVar.username.equalsIgnoreCase(str);
        }
        if (tubVar.usernames != null) {
            for (int i = 0; i < tubVar.usernames.size(); i++) {
                g1d g1dVar = tubVar.usernames.get(i);
                if (g1dVar != null && g1dVar.active && !TextUtils.isEmpty(g1dVar.username) && g1dVar.username.equalsIgnoreCase(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean P(int i, tub tubVar) {
        if (tubVar == null) {
            return false;
        }
        if (C(tubVar.banned_rights, i) && C(tubVar.default_banned_rights, i)) {
            return true;
        }
        return C(tubVar.default_banned_rights, i);
    }

    public static boolean Q(int i) {
        return i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 12 || i == 13 || i == 15;
    }

    public static boolean R(tub tubVar) {
        return (V(tubVar) || n0(tubVar)) && !p0(tubVar);
    }

    public static boolean S(int i, long j) {
        return T(gj7.w1(i).O0(Long.valueOf(j)));
    }

    public static boolean T(tub tubVar) {
        return (tubVar instanceof xwb) || (tubVar instanceof ywb) || Y(tubVar);
    }

    public static boolean U(int i, long j) {
        return V(gj7.w1(i).O0(Long.valueOf(j)));
    }

    public static boolean V(tub tubVar) {
        return T(tubVar) && !n0(tubVar);
    }

    public static boolean W(tub tubVar) {
        if (T(tubVar)) {
            return !tubVar.megagroup || tubVar.gigagroup;
        }
        return false;
    }

    public static boolean X(int i, tub tubVar) {
        tub O0;
        return (tubVar == null || tubVar.linked_community_id == 0 || (O0 = gj7.w1(i).O0(Long.valueOf(tubVar.linked_community_id))) == null || !O0.collapsed_in_dialogs) ? false : true;
    }

    public static boolean Y(tub tubVar) {
        return (tubVar instanceof jxb) || (tubVar instanceof kxb);
    }

    public static boolean Z(int i, long j) {
        gj7 w1 = gj7.w1(i);
        tub O0 = w1.O0(Long.valueOf(j));
        vub P0 = w1.P0(j);
        return (!n0(O0) || P0 == null || P0.linked_chat_id == 0) ? false : true;
    }

    public static boolean a(tub tubVar) {
        if (fna.m) {
            return true;
        }
        return tubVar != null && tubVar.forum_tabs;
    }

    public static boolean a0(tub tubVar) {
        return (tubVar instanceof hxb) || (tubVar instanceof ywb) || (tubVar instanceof kxb);
    }

    public static boolean b(tub tubVar) {
        if (!T(tubVar)) {
            return tubVar.migrated_to == null;
        }
        if (!tubVar.megagroup) {
            return false;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights = tubVar.admin_rights;
        return (tL_chatAdminRights != null && (tL_chatAdminRights.post_messages || tL_chatAdminRights.add_admins)) || tubVar.creator;
    }

    public static boolean b0(int i, long j) {
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.forum;
        }
        return false;
    }

    public static boolean c(tub tubVar) {
        return w(27, tubVar);
    }

    public static boolean c0(tub tubVar) {
        return tubVar != null && tubVar.forum;
    }

    public static boolean d(tub tubVar) {
        return w(1, tubVar);
    }

    public static boolean d0(int i, long j) {
        return j > 0 ? f0(i, gj7.w1(i).b2(Long.valueOf(j))) : e0(i, gj7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean e(int i, tub tubVar, TLRPC.TL_forumTopic tL_forumTopic) {
        TLRPC.Message message;
        TLRPC.Message message2;
        if (tL_forumTopic == null || tL_forumTopic.id != 1) {
            if (!w(13, tubVar)) {
                if (q0(i, tL_forumTopic) && (message = tL_forumTopic.topMessage) != null && (message2 = tL_forumTopic.topicStartMessage) != null) {
                    int i2 = message.id - message2.id;
                    ArrayList<xa7> arrayList = tL_forumTopic.groupedMessages;
                    if (i2 > Math.max(1, arrayList == null ? 0 : arrayList.size()) || !xa7.K5(tL_forumTopic.from_id, tL_forumTopic.topMessage.from_id)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e0(int i, tub tubVar) {
        return tubVar != null && g0(tubVar.linked_community_id, i, -tubVar.id);
    }

    public static boolean f(tub tubVar) {
        return w(14, tubVar);
    }

    public static boolean f0(int i, qzc qzcVar) {
        return qzcVar != null && g0(qzcVar.linked_community_id, i, qzcVar.id);
    }

    public static boolean g(int i, tub tubVar) {
        return A(i, tubVar, 24);
    }

    public static boolean g0(long j, int i, long j2) {
        vub P0;
        ArrayList<mxb> arrayList;
        if (j != 0 && j2 != 0 && (P0 = gj7.w1(i).P0(j)) != null && (arrayList = P0.linked_peers) != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                mxb mxbVar = arrayList.get(i2);
                i2++;
                mxb mxbVar2 = mxbVar;
                if (fj3.n(mxbVar2.peer) == j2 && esg.a(mxbVar2.flags, 1) && !mxbVar2.visible) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h(tub tubVar) {
        boolean z;
        if (tubVar == null) {
            return false;
        }
        if (tubVar.creator) {
            return true;
        }
        TLRPC.TL_chatBannedRights tL_chatBannedRights = tubVar.banned_rights;
        if (tL_chatBannedRights == null) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = tubVar.default_banned_rights;
            if (tL_chatBannedRights2 == null) {
                return true;
            }
            z = tL_chatBannedRights2.edit_rank;
        } else {
            z = tL_chatBannedRights.edit_rank;
        }
        return !z;
    }

    public static boolean h0(tub tubVar) {
        if (tubVar != null) {
            return i0(gj7.w1(b6f.w0).P0(tubVar.id));
        }
        return false;
    }

    public static boolean i(int i, tub tubVar, TLRPC.TL_forumTopic tL_forumTopic) {
        return y(15, tubVar) || q0(i, tL_forumTopic);
    }

    public static boolean i0(vub vubVar) {
        int i;
        return vubVar != null && (i = vubVar.boosts_unrestrict) > 0 && vubVar.boosts_applied - i >= 0;
    }

    public static boolean j(tub tubVar) {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        if (w(0, tubVar)) {
            return true;
        }
        return T(tubVar) && !tubVar.megagroup && (tL_chatAdminRights = tubVar.admin_rights) != null && tL_chatAdminRights.edit_messages;
    }

    public static boolean j0(tub tubVar) {
        return (tubVar == null || (tubVar instanceof fxb) || a0(tubVar) || tubVar.left || tubVar.kicked || tubVar.deactivated) ? false : true;
    }

    public static boolean k(tub tubVar) {
        if (!T(tubVar)) {
            return false;
        }
        if (!tubVar.megagroup && tubVar.signatures && N(tubVar) && B(tubVar)) {
            return true;
        }
        if (tubVar.megagroup) {
            return t0(tubVar) || tubVar.has_geo || tubVar.has_link;
        }
        return false;
    }

    public static boolean k0(tub tubVar) {
        if (tubVar == null || (tubVar instanceof fxb) || a0(tubVar) || tubVar.kicked || tubVar.deactivated) {
            return true;
        }
        TLRPC.TL_chatBannedRights tL_chatBannedRights = tubVar.banned_rights;
        return tL_chatBannedRights != null && tL_chatBannedRights.view_messages;
    }

    public static boolean l(tub tubVar) {
        if (h0(tubVar)) {
            return true;
        }
        return w(19, tubVar);
    }

    public static boolean l0(tub tubVar) {
        return tubVar == null || (tubVar instanceof fxb) || a0(tubVar) || tubVar.left || tubVar.deactivated;
    }

    public static boolean m(tub tubVar) {
        if (h0(tubVar)) {
            return true;
        }
        return w(9, tubVar);
    }

    public static boolean m0(int i, long j) {
        tub O0 = gj7.w1(i).O0(Long.valueOf(j));
        return T(O0) && O0.megagroup;
    }

    public static boolean n(tub tubVar) {
        if (r0(tubVar) && tubVar != null && tubVar.join_to_send) {
            return false;
        }
        if (h0(tubVar)) {
            return true;
        }
        return w(6, tubVar);
    }

    public static boolean n0(tub tubVar) {
        return T(tubVar) && tubVar.megagroup;
    }

    public static boolean o(tub tubVar) {
        if (h0(tubVar)) {
            return true;
        }
        return w(18, tubVar);
    }

    public static boolean o0(int i, long j) {
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.monoforum;
        }
        return false;
    }

    public static boolean p(tub tubVar) {
        if (h0(tubVar)) {
            return true;
        }
        return w(16, tubVar);
    }

    public static boolean p0(tub tubVar) {
        return tubVar != null && tubVar.monoforum;
    }

    public static boolean q(tub tubVar) {
        if (h0(tubVar)) {
            return true;
        }
        return w(22, tubVar);
    }

    public static boolean q0(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        if (tL_forumTopic == null) {
            return false;
        }
        if (tL_forumTopic.my) {
            return true;
        }
        cic cicVar = tL_forumTopic.from_id;
        return (cicVar instanceof tic) && cicVar.user_id == b6f.h(i).n;
    }

    public static boolean r(tub tubVar) {
        if (p0(tubVar)) {
            return false;
        }
        if (h0(tubVar)) {
            return true;
        }
        return w(10, tubVar);
    }

    public static boolean r0(tub tubVar) {
        return tubVar == null || (tubVar instanceof fxb) || a0(tubVar) || tubVar.left || tubVar.kicked || tubVar.deactivated;
    }

    public static boolean s(tub tubVar) {
        if (h0(tubVar)) {
            return true;
        }
        return w(21, tubVar);
    }

    public static boolean s0(tub tubVar) {
        vub P0;
        return (tubVar == null || (P0 = gj7.w1(b6f.w0).P0(tubVar.id)) == null || P0.boosts_unrestrict <= 0) ? false : true;
    }

    public static boolean t(tub tubVar) {
        if (h0(tubVar)) {
            return true;
        }
        return w(8, tubVar);
    }

    public static boolean t0(tub tubVar) {
        return !TextUtils.isEmpty(K(tubVar, false));
    }

    public static boolean u(tub tubVar) {
        if (h0(tubVar)) {
            return true;
        }
        return w(17, tubVar);
    }

    public static boolean u0(tub tubVar) {
        if (tubVar != null) {
            return (tubVar.forum && tubVar.forum_sidebar) || tubVar.monoforum;
        }
        return false;
    }

    public static boolean v(tub tubVar) {
        if (h0(tubVar)) {
            return true;
        }
        return w(20, tubVar);
    }

    public static boolean v0(int i, qzc qzcVar) {
        tub O0;
        return (qzcVar == null || qzcVar.linked_community_id == 0 || (O0 = gj7.w1(i).O0(Long.valueOf(qzcVar.linked_community_id))) == null || !O0.collapsed_in_dialogs) ? false : true;
    }

    public static boolean w(int i, tub tubVar) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        if (tubVar != null && !y(i, tubVar)) {
            if (!C(tubVar.banned_rights, i)) {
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
                            if ((tubVar.admin_rights != null || Q(i)) && ((tL_chatBannedRights = tubVar.default_banned_rights) != null ? C(tL_chatBannedRights, i) : !((tubVar instanceof TLRPC.TL_chat_layer92) || (tubVar instanceof TLRPC.TL_chat_old) || (tubVar instanceof TLRPC.TL_chat_old2) || (tubVar instanceof TLRPC.TL_channel_layer92) || (tubVar instanceof TLRPC.TL_channel_layer77) || (tubVar instanceof TLRPC.TL_channel_layer72) || (tubVar instanceof TLRPC.TL_channel_layer67) || (tubVar instanceof TLRPC.TL_channel_layer48) || (tubVar instanceof TLRPC.TL_channel_old)))) {
                            }
                            break;
                    }
                    return false;
                }
                if (tubVar.admin_rights != null) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean w0(vub vubVar, String str) {
        qwb qwbVar = vubVar.available_reactions;
        if (qwbVar instanceof rwb) {
            return true;
        }
        if (qwbVar instanceof twb) {
            twb twbVar = (twb) qwbVar;
            for (int i = 0; i < twbVar.reactions.size(); i++) {
                if ((twbVar.reactions.get(i) instanceof TLRPC.TL_reactionEmoji) && TextUtils.equals(((TLRPC.TL_reactionEmoji) twbVar.reactions.get(i)).emoticon, str)) {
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
    public static boolean x(tub tubVar, TLRPC.ChannelParticipant channelParticipant, int i) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        boolean z;
        if (tubVar != null) {
            if (channelParticipant != null) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = channelParticipant.admin_rights;
                if (tL_chatAdminRights != null) {
                    if (i == 0) {
                        z = tL_chatAdminRights.pin_messages;
                    } else if (i == 1) {
                        z = tL_chatAdminRights.change_info;
                    } else if (i == 2) {
                        z = tL_chatAdminRights.ban_users;
                    } else if (i == 3) {
                        z = tL_chatAdminRights.invite_users;
                    } else if (i == 4) {
                        z = tL_chatAdminRights.add_admins;
                    } else if (i == 5) {
                        z = tL_chatAdminRights.post_messages;
                    } else if (i != 27) {
                        switch (i) {
                            case 12:
                                z = tL_chatAdminRights.edit_messages;
                                break;
                            case 13:
                                z = tL_chatAdminRights.delete_messages;
                                break;
                            case 14:
                                z = tL_chatAdminRights.manage_call;
                                break;
                            case 15:
                                z = tL_chatAdminRights.manage_topics;
                                break;
                            default:
                                z = false;
                                break;
                        }
                    } else {
                        z = tL_chatAdminRights.manage_linked_peers;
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
                                if ((channelParticipant.admin_rights != null || Q(i)) && ((tL_chatBannedRights = tubVar.default_banned_rights) != null ? C(tL_chatBannedRights, i) : !((tubVar instanceof TLRPC.TL_chat_layer92) || (tubVar instanceof TLRPC.TL_chat_old) || (tubVar instanceof TLRPC.TL_chat_old2) || (tubVar instanceof TLRPC.TL_channel_layer92) || (tubVar instanceof TLRPC.TL_channel_layer77) || (tubVar instanceof TLRPC.TL_channel_layer72) || (tubVar instanceof TLRPC.TL_channel_layer67) || (tubVar instanceof TLRPC.TL_channel_layer48) || (tubVar instanceof TLRPC.TL_channel_old)))) {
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

    public static boolean y(int i, tub tubVar) {
        boolean z;
        if (tubVar != null) {
            if (!tubVar.creator) {
                TLRPC.TL_chatAdminRights tL_chatAdminRights = tubVar.admin_rights;
                if (tL_chatAdminRights != null) {
                    if (i == 0) {
                        z = tL_chatAdminRights.pin_messages;
                    } else if (i == 1) {
                        z = tL_chatAdminRights.change_info;
                    } else if (i == 2) {
                        z = tL_chatAdminRights.ban_users;
                    } else if (i == 3) {
                        z = tL_chatAdminRights.invite_users;
                    } else if (i == 4) {
                        z = tL_chatAdminRights.add_admins;
                    } else if (i == 5) {
                        z = tL_chatAdminRights.post_messages;
                    } else if (i == 24) {
                        z = tL_chatAdminRights.manage_direct_messages;
                    } else if (i == 25) {
                        z = tL_chatAdminRights.manage_ranks;
                    } else if (i == 27) {
                        z = tL_chatAdminRights.manage_linked_peers;
                    } else if (i != 28) {
                        switch (i) {
                            case 12:
                                z = tL_chatAdminRights.edit_messages;
                                break;
                            case 13:
                                z = tL_chatAdminRights.delete_messages;
                                break;
                            case 14:
                                z = tL_chatAdminRights.manage_call;
                                break;
                            case 15:
                                z = tL_chatAdminRights.manage_topics;
                                break;
                            default:
                                z = false;
                                break;
                        }
                    } else {
                        z = tL_chatAdminRights.manage_welcome_messages;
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
        return y(i2, E(i, gj7.w1(i).O0(Long.valueOf(-j))));
    }
}
