// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.text.SpannableString;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class lg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 3;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ds7 f = ds7.f(((qg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(31, (TLRPC.ChatFull) obj, 0, bool, bool);
                break;
            case 1:
                ix2 ix2Var = (ix2) obj2;
                ix2Var.E = false;
                SharedPreferences.Editor edit = yg7.s1(ix2Var.currentAccount).Y3.edit();
                String str = ((TLRPC.TL_help_inviteText) obj).message;
                ix2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                break;
            case 2:
                ms3 ms3Var = (ms3) obj2;
                TLObject tLObject = (TLObject) obj;
                ls3 ls3Var = ms3Var.P;
                ls3 ls3Var2 = ms3Var.O;
                ls3 ls3Var3 = ms3Var.N;
                ls3 ls3Var4 = ms3Var.M;
                ls3 ls3Var5 = ms3Var.L;
                ls3 ls3Var6 = ms3Var.K;
                ms3Var.F = false;
                ms3Var.getUserConfig().b0 = System.currentTimeMillis();
                ms3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    TL_account.autoDownloadSettings autodownloadsettings = (TL_account.autoDownloadSettings) tLObject;
                    ls3Var6.d(autodownloadsettings.low);
                    ls3Var6.e = false;
                    ls3Var5.d(autodownloadsettings.medium);
                    ls3Var4.d(autodownloadsettings.high);
                    int i = 0;
                    while (i < 3) {
                        ls3 ls3Var7 = i == 0 ? ls3Var3 : i == 1 ? ls3Var2 : ls3Var;
                        if (ls3Var7.a(ls3Var6)) {
                            ls3Var7.d(autodownloadsettings.low);
                            ls3Var7.e = false;
                        } else if (ls3Var7.a(ls3Var5)) {
                            ls3Var7.d(autodownloadsettings.medium);
                        } else if (ls3Var7.a(ls3Var4)) {
                            ls3Var7.d(autodownloadsettings.high);
                        }
                        i++;
                    }
                    SharedPreferences.Editor edit2 = yg7.s1(ms3Var.currentAccount).Y3.edit();
                    edit2.putString("mobilePreset", ls3Var3.toString());
                    edit2.putString("wifiPreset", ls3Var2.toString());
                    edit2.putString("roamingPreset", ls3Var.toString());
                    edit2.putString("preset0", ls3Var6.toString());
                    edit2.putString("preset1", ls3Var5.toString());
                    edit2.putString("preset2", ls3Var4.toString());
                    edit2.commit();
                    ls3Var6.toString();
                    ls3Var5.toString();
                    ls3Var4.toString();
                    ms3Var.g();
                    break;
                }
                break;
            case 3:
                ms3 ms3Var2 = (ms3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = ms3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((s87) arrayList.get(i2)).F0().dc_id);
                        executeFast.bindLong(2, ((s87) arrayList.get(i2)).F0().id);
                        executeFast.step();
                        try {
                            pe4.H(ms3Var2.currentAccount);
                            pe4.O(((s87) arrayList.get(i2)).k, false, true).delete();
                        } catch (Exception e) {
                            ue4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 4:
                yg7.s1(((wy4) obj2).currentAccount).X3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                break;
            case 5:
                yg7 yg7Var = (yg7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                cda sendMessagesHelper = yg7Var.getSendMessagesHelper();
                sendMessagesHelper.getClass();
                if (message.reply_markup != null) {
                    List list = (List) sendMessagesHelper.s.remove(message.dialog_id + "_" + message.id);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            sendMessagesHelper.r.remove((String) it.next());
                        }
                    }
                }
                if (!message.out && message.dialog_id == 777000) {
                    TLRPC.MessageAction messageAction = message.action;
                    if (messageAction instanceof TLRPC.TL_messageActionWalletTonConnectRequest) {
                        TLRPC.TL_messageActionWalletTonConnectRequest tL_messageActionWalletTonConnectRequest = (TLRPC.TL_messageActionWalletTonConnectRequest) messageAction;
                        if (tL_messageActionWalletTonConnectRequest.accepted || tL_messageActionWalletTonConnectRequest.declined) {
                            c.D(yg7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            break;
                        }
                    }
                }
                break;
            case 6:
                of6 D0 = of6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i3 = ((yg7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = tL_langPackDifference.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, tL_langPackDifference, i3, false, null);
                        break;
                    }
                }
                break;
            case 7:
                of6.D0().Z0(((yg7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                break;
            case 8:
                yg7 yg7Var2 = (yg7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                yg7Var2.getDownloadController().s(false);
                yg7Var2.Z2(true);
                yg7Var2.K(true);
                yg7Var2.D3 = true;
                yg7Var2.Q2 = tL_config.megagroup_size_max;
                yg7Var2.O2 = tL_config.chat_size_max;
                yg7Var2.R2 = tL_config.edit_time_limit;
                yg7Var2.S2 = tL_config.rating_e_decay;
                yg7Var2.W2 = tL_config.stickers_recent_limit;
                yg7Var2.T2 = tL_config.revoke_time_limit;
                yg7Var2.U2 = tL_config.revoke_pm_time_limit;
                yg7Var2.V2 = tL_config.revoke_pm_inbox;
                yg7Var2.E3 = tL_config.fpnv_allowed;
                String str2 = tL_config.me_url_prefix;
                yg7Var2.N2 = str2;
                boolean z = tL_config.force_try_ipv6;
                if (str2.endsWith("/")) {
                    yg7Var2.N2 = wt2.n(1, 0, yg7Var2.N2);
                }
                boolean startsWith = yg7Var2.N2.startsWith("https://");
                String str3 = yg7Var2.N2;
                if (startsWith) {
                    yg7Var2.N2 = str3.substring(8);
                } else if (str3.startsWith("http://")) {
                    yg7Var2.N2 = yg7Var2.N2.substring(7);
                }
                yg7Var2.Z2 = tL_config.call_receive_timeout_ms;
                yg7Var2.a3 = tL_config.call_ring_timeout_ms;
                yg7Var2.b3 = tL_config.call_connect_timeout_ms;
                yg7Var2.c3 = tL_config.call_packet_timeout_ms;
                yg7Var2.j3 = tL_config.message_length_max;
                yg7Var2.k3 = tL_config.caption_length_max;
                yg7Var2.m3 = tL_config.preload_featured_stickers;
                String str4 = tL_config.gif_search_username;
                if (str4 != null) {
                    yg7Var2.p3 = str4;
                }
                if (yg7Var2.q3 != null) {
                    yg7Var2.q3 = tL_config.img_search_username;
                }
                yg7Var2.l3 = tL_config.blocked_mode;
                yg7Var2.r3 = tL_config.dc_txt_domain_name;
                yg7Var2.s3 = tL_config.webfile_dc_id;
                String str5 = tL_config.suggested_lang_code;
                if (str5 != null) {
                    String str6 = yg7Var2.t3;
                    Object[] objArr = str6 == null || !str6.equals(str5);
                    yg7Var2.t3 = tL_config.suggested_lang_code;
                    if (objArr != false) {
                        of6.D0().V0(yg7Var2.currentAccount, true);
                    }
                }
                wtb.k1(yg7Var2.currentAccount, false);
                wtb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                yg7Var2.i3 = null;
                yg7Var2.f3 = 2;
                yg7Var2.g3 = 0;
                cn9.s(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i4 = 0; i4 < split.length; i4++) {
                    String[] split2 = split[i4].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i4 == 0) {
                                    if (split2.length > 1) {
                                        yg7Var2.f3 = 3;
                                    } else {
                                        yg7Var2.f3 = 1;
                                    }
                                }
                                yg7Var2.g3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i4 == 0 && split2.length > 1) {
                                    yg7Var2.f3 = 4;
                                }
                                yg7Var2.g3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i4 == 0) {
                                    yg7Var2.f3 = 2;
                                }
                                yg7Var2.g3 |= 2;
                            }
                            if (split3.length > 1) {
                                yg7Var2.i3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = yg7Var2.Y3.edit();
                edit3.putBoolean("remoteConfigLoaded", yg7Var2.D3);
                edit3.putInt("maxGroupCount", yg7Var2.O2);
                edit3.putInt("maxMegagroupCount", yg7Var2.Q2);
                edit3.putInt("maxEditTime", yg7Var2.R2);
                edit3.putInt("ratingDecay", yg7Var2.S2);
                edit3.putInt("maxRecentGifsCount", yg7Var2.Y2);
                edit3.putInt("maxRecentStickersCount", yg7Var2.W2);
                edit3.putInt("maxFaveStickersCount", yg7Var2.X2);
                edit3.putInt("callReceiveTimeout", yg7Var2.Z2);
                edit3.putInt("callRingTimeout", yg7Var2.a3);
                edit3.putInt("callConnectTimeout", yg7Var2.b3);
                edit3.putInt("callPacketTimeout", yg7Var2.c3);
                edit3.putString("linkPrefix", yg7Var2.N2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", yg7Var2.d3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", yg7Var2.e3);
                edit3.putInt("maxMessageLength", yg7Var2.j3);
                edit3.putInt("maxCaptionLength", yg7Var2.k3);
                edit3.putBoolean("preloadFeaturedStickers", yg7Var2.m3);
                edit3.putInt("revokeTimeLimit", yg7Var2.T2);
                edit3.putInt("revokeTimePmLimit", yg7Var2.U2);
                edit3.putInt("mapProvider", yg7Var2.f3);
                String str7 = yg7Var2.i3;
                if (str7 != null) {
                    edit3.putString("pk", str7);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", yg7Var2.V2);
                edit3.putBoolean("fpnvAllowed", yg7Var2.E3);
                edit3.putBoolean("blockedCountry", yg7Var2.l3);
                edit3.putString("gifSearchBot", yg7Var2.p3);
                edit3.putString("imageSearchBot", yg7Var2.q3);
                edit3.putString("dcDomainName2", yg7Var2.r3);
                edit3.putInt("webFileDatacenterId", yg7Var2.s3);
                edit3.putString("suggestedLangCode", yg7Var2.t3);
                edit3.putBoolean("forceTryIpV6", z);
                String str8 = tL_config.autologin_token;
                yg7Var2.A3 = str8;
                edit3.putString("autologinToken", str8);
                edit3.commit();
                yg7Var2.getConnectionsManager().setForceTryIpV6(z);
                of6 D02 = of6.D0();
                int i5 = yg7Var2.currentAccount;
                int i6 = tL_config.lang_pack_version;
                int i7 = tL_config.base_lang_pack_version;
                lf6 lf6Var = D02.B;
                if (lf6Var != null && (lf6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i8 = D02.B.i;
                        if (i8 < i7) {
                            ue4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i8 + ", remote is " + i7 + ")");
                            D02.P = true;
                            lf6 lf6Var2 = D02.B;
                            D02.f(lf6Var2, lf6Var2.e, false, i5, new df6(D02, i5, (byte) 0));
                        } else {
                            ue4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i8 + ", remote is " + i7 + ")");
                        }
                    }
                    int i9 = D02.B.h;
                    if (i9 < i6) {
                        ue4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i9 + ", remote is " + i6 + ")");
                        D02.P = true;
                        lf6 lf6Var3 = D02.B;
                        D02.f(lf6Var3, lf6Var3.c, false, i5, new df6(D02, i5, (byte) 1));
                    } else {
                        ue4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i9 + ", remote is " + i6 + ")");
                    }
                }
                yg7Var2.getNotificationCenter().k(ds7.I2, new Object[0]);
                break;
            case 9:
                yg7 yg7Var3 = (yg7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                yg7Var3.i4(tL_messages_invitedUsers.updates.users, false);
                yg7Var3.b4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    yg7Var3.getNotificationCenter().k(29, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    qj.f(yg7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    break;
                } else {
                    yg7Var3.getNotificationCenter().k(30, new Object[0]);
                    break;
                }
                break;
            case 10:
                oj7 oj7Var = (oj7) obj2;
                s87 s87Var = (s87) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(s87Var.k.getObjectSize());
                    s87Var.k.serializeToStream(nativeByteBuffer);
                    int i10 = s87Var.a == 2 ? 1 : 0;
                    if (s87Var.f) {
                        i10 |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = oj7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, s87.B0(s87Var.k));
                    executeFast2.bindInteger(2, s87Var.e1());
                    executeFast2.bindLong(3, s87Var.k.random_id);
                    executeFast2.bindInteger(4, s87Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = s87Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str9 = s87Var.b;
                    if (str9 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str9);
                    }
                    String str10 = s87Var.c;
                    if (str10 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str10);
                    }
                    executeFast2.bindInteger(9, i10);
                    executeFast2.bindLong(10, s87.b2(oj7Var.currentAccount, s87Var.k, false, false));
                    executeFast2.bindInteger(11, (s87Var.I ? 1 : 0) + (s87Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    break;
                } catch (Exception e3) {
                    oj7Var.p(e3, true);
                    return;
                }
            case 11:
                b3b.v(((cda) obj2).currentAccount, false).e0((ArrayList) obj);
                break;
            case 12:
                p4c p4cVar = (p4c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (nj7 nj7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(nj7Var)).intValue();
                    TLRPC.TL_forumTopic f2 = p4cVar.f(-nj7Var.a, nj7Var.b);
                    if (f2 != null) {
                        f2.read_outbox_max_id = Math.max(f2.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-nj7Var.a));
                        TLRPC.Message message2 = f2.topMessage;
                        if (message2 != null && f2.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ds7.f(p4cVar.currentAccount).k(ds7.t5, (Long) it2.next(), Boolean.TRUE);
                }
                break;
            case 13:
                p4c p4cVar2 = (p4c) obj2;
                List list2 = (List) obj;
                zl6 zl6Var = p4cVar2.e;
                HashSet hashSet2 = new HashSet();
                zl6 zl6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    m4c m4cVar = (m4c) list2.get(i11);
                    if (m4cVar.i) {
                        if (zl6Var2 == null) {
                            zl6Var2 = new zl6();
                        }
                        ArrayList arrayList3 = (ArrayList) zl6Var2.f(m4cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            zl6Var2.k(m4cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (ne2.o0(p4cVar2.currentAccount, m4cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = m4cVar.c;
                        } else {
                            tL_forumTopic.id = (int) m4cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f3 = p4cVar2.f(-m4cVar.b, m4cVar.c);
                        if (f3 != null) {
                            if (m4cVar.j) {
                                int i12 = m4cVar.e;
                                if (i12 >= 0) {
                                    f3.unread_count = i12;
                                }
                                int i13 = m4cVar.d;
                                if (i13 >= 0) {
                                    f3.unread_mentions_count = i13;
                                }
                            } else {
                                zl6Var.l(p4c.p(f3.top_message, -m4cVar.b));
                                f3.topMessage = m4cVar.g;
                                f3.groupedMessages = m4cVar.h;
                                int i14 = m4cVar.f;
                                f3.top_message = i14;
                                f3.unread_count = m4cVar.e;
                                f3.unread_mentions_count = m4cVar.d;
                                zl6Var.k(p4c.p(i14, -m4cVar.b), f3);
                            }
                            int i15 = m4cVar.a;
                            if (i15 > 0) {
                                f3.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-m4cVar.b));
                        }
                        if (f3 != null && m4cVar.k) {
                            f3.totalMessagesCount = 0;
                            p4cVar2.k(m4cVar.b, m4cVar.c);
                        }
                    }
                }
                Iterator it3 = hashSet2.iterator();
                while (it3.hasNext()) {
                    p4cVar2.y(((Long) it3.next()).longValue(), true);
                }
                if (zl6Var2 != null) {
                    for (int i16 = 0; i16 < zl6Var2.m(); i16++) {
                        p4cVar2.v(-zl6Var2.j(i16), (ArrayList) zl6Var2.n(i16), null);
                    }
                    break;
                }
                break;
            case 14:
                p4c p4cVar3 = (p4c) obj2;
                e eVar = (e) obj;
                p4cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = of6.M0(2131748721, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.a0(null, null, 2131748691, Integer.valueOf(yg7.s1(p4cVar3.currentAccount).l4.z1.f()));
                alertDialog$Builder.j(of6.M0(2131747545, null), null);
                eVar.showDialog(pdVar);
                break;
            case 15:
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) obj;
                qc qcVar = ((b1) obj2).n2;
                qcVar.b.remove(tL_aiComposeTone);
                qcVar.d();
                qcVar.c();
                TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                savetone.tone = TL_aicompose.InputAiComposeTone.from(tL_aiComposeTone);
                savetone.unsave = true;
                ConnectionsManager.getInstance(qcVar.a).sendRequest(savetone, null);
                break;
            case 16:
                f0 f0Var = (f0) obj2;
                TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = (TL_aicompose.TL_aiComposeTone) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(ProfileActivity.Q2(tL_aiComposeTone2.author_id));
                    f0Var.dismiss();
                    break;
                }
                break;
            case 17:
                ((View.OnClickListener) obj).onClick((o5) obj2);
                break;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((x3a) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.F1 != z2) {
                    ValueAnimator valueAnimator = aVar.H1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f4 = aVar.G1;
                    aVar.F1 = z2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, canScrollVertically ? 0.0f : 1.0f);
                    aVar.H1 = ofFloat;
                    ofFloat.addUpdateListener(new r5(aVar, b2));
                    aVar.H1.addListener(new t5(aVar, z2, b4));
                    aVar.H1.setDuration(320L);
                    aVar.H1.setInterpolator(j63.h);
                    aVar.H1.start();
                    break;
                }
                break;
            case 19:
                a aVar2 = (a) obj2;
                boolean canScrollVertically2 = ((RecyclerView) obj).canScrollVertically(-1);
                boolean z3 = !canScrollVertically2;
                if (aVar2.F1 != z3) {
                    ValueAnimator valueAnimator2 = aVar2.H1;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    float f5 = aVar2.G1;
                    aVar2.F1 = z3;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f5, canScrollVertically2 ? 0.0f : 1.0f);
                    aVar2.H1 = ofFloat2;
                    ofFloat2.addUpdateListener(new r5(aVar2, b3));
                    aVar2.H1.addListener(new t5(aVar2, z3, null == true ? 1 : 0));
                    aVar2.H1.setDuration(320L);
                    aVar2.H1.setInterpolator(j63.h);
                    aVar2.H1.start();
                    break;
                }
                break;
            case 20:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                Drawable drawable = ActionBarLayout.w1;
                actionBarLayout.d0((e) obj, false);
                actionBarLayout.setVisibility(8);
                View view = actionBarLayout.I0;
                if (view != null) {
                    view.setVisibility(8);
                    break;
                }
                break;
            case 21:
                e eVar2 = (e) obj2;
                e eVar3 = (e) obj;
                Drawable drawable2 = ActionBarLayout.w1;
                if (eVar2 != null) {
                    eVar2.onTransitionAnimationEnd(false, false);
                }
                eVar3.onTransitionAnimationEnd(true, false);
                eVar3.onBecomeFullyVisible();
                break;
            case 22:
                cc ccVar = (cc) obj2;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (userFull != null) {
                    ccVar.Z = false;
                    TL_payments.starRefProgram starrefprogram = userFull.starref_program;
                    ccVar.b0 = starrefprogram;
                    if (starrefprogram == null) {
                        ccVar.Z = true;
                        ccVar.b0 = ccVar.E0();
                        ccVar.a0 = null;
                    } else {
                        TL_payments.starRefProgram starrefprogram2 = new TL_payments.starRefProgram();
                        ccVar.a0 = starrefprogram2;
                        TL_payments.starRefProgram starrefprogram3 = ccVar.b0;
                        starrefprogram2.commission_permille = starrefprogram3.commission_permille;
                        starrefprogram2.duration_months = starrefprogram3.duration_months;
                    }
                }
                ccVar.K0(true);
                break;
            case 23:
                qj8 qj8Var = (qj8) obj;
                if (((boolean[]) obj2)[0]) {
                    qj8Var.run();
                    break;
                }
                break;
            case 24:
                ((ts) obj2).c0((TLRPC.TL_messages_archivedStickers) obj);
                break;
            case 25:
                o oVar = (o) obj2;
                hu huVar = (hu) obj;
                ex exVar = oVar.L;
                if (exVar != null) {
                    exVar.a(true);
                }
                if (oVar.O0 == huVar) {
                    oVar.O0 = null;
                    break;
                }
                break;
            case 26:
                ((o) obj2).T0.d();
                ((AnimatorSet) obj).start();
                break;
            case 27:
                ((sv) obj2).b((SpannableString) obj);
                break;
            case 28:
                g10.a = (AudioManager) ((Context) obj2).getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                ((jt2) obj).e();
                break;
            default:
                e40 e40Var = (e40) obj2;
                Throwable th = (Throwable) obj;
                e40Var.getClass();
                e40Var.g(th instanceof Exception ? (Exception) th : new RuntimeException(th));
                break;
        }
    }
}
