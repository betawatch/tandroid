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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                es7 f = es7.f(((qg2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(31, (TLRPC.ChatFull) obj, 0, bool, bool);
                break;
            case 1:
                ix2 ix2Var = (ix2) obj2;
                ix2Var.E = false;
                SharedPreferences.Editor edit = zg7.s1(ix2Var.currentAccount).Y3.edit();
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
                    SharedPreferences.Editor edit2 = zg7.s1(ms3Var.currentAccount).Y3.edit();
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
                        executeFast.bindInteger(1, ((t87) arrayList.get(i2)).F0().dc_id);
                        executeFast.bindLong(2, ((t87) arrayList.get(i2)).F0().id);
                        executeFast.step();
                        try {
                            qe4.H(ms3Var2.currentAccount);
                            qe4.O(((t87) arrayList.get(i2)).k, false, true).delete();
                        } catch (Exception e) {
                            ve4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    break;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                    return;
                }
            case 4:
                zg7.s1(((xy4) obj2).currentAccount).X3(((TLRPC.TL_payments_paymentResult) obj).updates, false);
                break;
            case 5:
                zg7 zg7Var = (zg7) obj2;
                TLRPC.Message message = (TLRPC.Message) obj;
                dda sendMessagesHelper = zg7Var.getSendMessagesHelper();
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
                            c.D(zg7Var.currentAccount).g.o(message.id, tL_messageActionWalletTonConnectRequest.session_id);
                            break;
                        }
                    }
                }
                break;
            case 6:
                pf6 D0 = pf6.D0();
                TLRPC.TL_langPackDifference tL_langPackDifference = ((TL_update.TL_updateLangPack) obj).difference;
                int i3 = ((zg7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = tL_langPackDifference.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, tL_langPackDifference, i3, false, null);
                        break;
                    }
                }
                break;
            case 7:
                pf6.D0().Z0(((zg7) obj2).currentAccount, ((TL_update.TL_updateLangPackTooLong) obj).lang_code, false, null);
                break;
            case 8:
                zg7 zg7Var2 = (zg7) obj2;
                TLRPC.TL_config tL_config = (TLRPC.TL_config) obj;
                zg7Var2.getDownloadController().s(false);
                zg7Var2.Z2(true);
                zg7Var2.K(true);
                zg7Var2.D3 = true;
                zg7Var2.Q2 = tL_config.megagroup_size_max;
                zg7Var2.O2 = tL_config.chat_size_max;
                zg7Var2.R2 = tL_config.edit_time_limit;
                zg7Var2.S2 = tL_config.rating_e_decay;
                zg7Var2.W2 = tL_config.stickers_recent_limit;
                zg7Var2.T2 = tL_config.revoke_time_limit;
                zg7Var2.U2 = tL_config.revoke_pm_time_limit;
                zg7Var2.V2 = tL_config.revoke_pm_inbox;
                zg7Var2.E3 = tL_config.fpnv_allowed;
                String str2 = tL_config.me_url_prefix;
                zg7Var2.N2 = str2;
                boolean z = tL_config.force_try_ipv6;
                if (str2.endsWith("/")) {
                    zg7Var2.N2 = wt2.n(1, 0, zg7Var2.N2);
                }
                boolean startsWith = zg7Var2.N2.startsWith("https://");
                String str3 = zg7Var2.N2;
                if (startsWith) {
                    zg7Var2.N2 = str3.substring(8);
                } else if (str3.startsWith("http://")) {
                    zg7Var2.N2 = zg7Var2.N2.substring(7);
                }
                zg7Var2.Z2 = tL_config.call_receive_timeout_ms;
                zg7Var2.a3 = tL_config.call_ring_timeout_ms;
                zg7Var2.b3 = tL_config.call_connect_timeout_ms;
                zg7Var2.c3 = tL_config.call_packet_timeout_ms;
                zg7Var2.j3 = tL_config.message_length_max;
                zg7Var2.k3 = tL_config.caption_length_max;
                zg7Var2.m3 = tL_config.preload_featured_stickers;
                String str4 = tL_config.gif_search_username;
                if (str4 != null) {
                    zg7Var2.p3 = str4;
                }
                if (zg7Var2.q3 != null) {
                    zg7Var2.q3 = tL_config.img_search_username;
                }
                zg7Var2.l3 = tL_config.blocked_mode;
                zg7Var2.r3 = tL_config.dc_txt_domain_name;
                zg7Var2.s3 = tL_config.webfile_dc_id;
                String str5 = tL_config.suggested_lang_code;
                if (str5 != null) {
                    String str6 = zg7Var2.t3;
                    Object[] objArr = str6 == null || !str6.equals(str5);
                    zg7Var2.t3 = tL_config.suggested_lang_code;
                    if (objArr != false) {
                        pf6.D0().V0(zg7Var2.currentAccount, true);
                    }
                }
                xtb.k1(zg7Var2.currentAccount, false);
                xtb.F(false);
                if (tL_config.static_maps_provider == null) {
                    tL_config.static_maps_provider = "telegram";
                }
                zg7Var2.i3 = null;
                zg7Var2.f3 = 2;
                zg7Var2.g3 = 0;
                dn9.s(tL_config.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = tL_config.static_maps_provider.split(",");
                for (int i4 = 0; i4 < split.length; i4++) {
                    String[] split2 = split[i4].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i4 == 0) {
                                    if (split2.length > 1) {
                                        zg7Var2.f3 = 3;
                                    } else {
                                        zg7Var2.f3 = 1;
                                    }
                                }
                                zg7Var2.g3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i4 == 0 && split2.length > 1) {
                                    zg7Var2.f3 = 4;
                                }
                                zg7Var2.g3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i4 == 0) {
                                    zg7Var2.f3 = 2;
                                }
                                zg7Var2.g3 |= 2;
                            }
                            if (split3.length > 1) {
                                zg7Var2.i3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = zg7Var2.Y3.edit();
                edit3.putBoolean("remoteConfigLoaded", zg7Var2.D3);
                edit3.putInt("maxGroupCount", zg7Var2.O2);
                edit3.putInt("maxMegagroupCount", zg7Var2.Q2);
                edit3.putInt("maxEditTime", zg7Var2.R2);
                edit3.putInt("ratingDecay", zg7Var2.S2);
                edit3.putInt("maxRecentGifsCount", zg7Var2.Y2);
                edit3.putInt("maxRecentStickersCount", zg7Var2.W2);
                edit3.putInt("maxFaveStickersCount", zg7Var2.X2);
                edit3.putInt("callReceiveTimeout", zg7Var2.Z2);
                edit3.putInt("callRingTimeout", zg7Var2.a3);
                edit3.putInt("callConnectTimeout", zg7Var2.b3);
                edit3.putInt("callPacketTimeout", zg7Var2.c3);
                edit3.putString("linkPrefix", zg7Var2.N2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", zg7Var2.d3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", zg7Var2.e3);
                edit3.putInt("maxMessageLength", zg7Var2.j3);
                edit3.putInt("maxCaptionLength", zg7Var2.k3);
                edit3.putBoolean("preloadFeaturedStickers", zg7Var2.m3);
                edit3.putInt("revokeTimeLimit", zg7Var2.T2);
                edit3.putInt("revokeTimePmLimit", zg7Var2.U2);
                edit3.putInt("mapProvider", zg7Var2.f3);
                String str7 = zg7Var2.i3;
                if (str7 != null) {
                    edit3.putString("pk", str7);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", zg7Var2.V2);
                edit3.putBoolean("fpnvAllowed", zg7Var2.E3);
                edit3.putBoolean("blockedCountry", zg7Var2.l3);
                edit3.putString("gifSearchBot", zg7Var2.p3);
                edit3.putString("imageSearchBot", zg7Var2.q3);
                edit3.putString("dcDomainName2", zg7Var2.r3);
                edit3.putInt("webFileDatacenterId", zg7Var2.s3);
                edit3.putString("suggestedLangCode", zg7Var2.t3);
                edit3.putBoolean("forceTryIpV6", z);
                String str8 = tL_config.autologin_token;
                zg7Var2.A3 = str8;
                edit3.putString("autologinToken", str8);
                edit3.commit();
                zg7Var2.getConnectionsManager().setForceTryIpV6(z);
                pf6 D02 = pf6.D0();
                int i5 = zg7Var2.currentAccount;
                int i6 = tL_config.lang_pack_version;
                int i7 = tL_config.base_lang_pack_version;
                mf6 mf6Var = D02.B;
                if (mf6Var != null && (mf6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i8 = D02.B.i;
                        if (i8 < i7) {
                            ve4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i8 + ", remote is " + i7 + ")");
                            D02.P = true;
                            mf6 mf6Var2 = D02.B;
                            D02.f(mf6Var2, mf6Var2.e, false, i5, new ef6(D02, i5, (byte) 0));
                        } else {
                            ve4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i8 + ", remote is " + i7 + ")");
                        }
                    }
                    int i9 = D02.B.h;
                    if (i9 < i6) {
                        ve4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i9 + ", remote is " + i6 + ")");
                        D02.P = true;
                        mf6 mf6Var3 = D02.B;
                        D02.f(mf6Var3, mf6Var3.c, false, i5, new ef6(D02, i5, (byte) 1));
                    } else {
                        ve4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i9 + ", remote is " + i6 + ")");
                    }
                }
                zg7Var2.getNotificationCenter().k(es7.I2, new Object[0]);
                break;
            case 9:
                zg7 zg7Var3 = (zg7) obj2;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) obj;
                zg7Var3.i4(tL_messages_invitedUsers.updates.users, false);
                zg7Var3.b4(tL_messages_invitedUsers.updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = tL_messages_invitedUsers.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    zg7Var3.getNotificationCenter().k(29, Long.valueOf(tL_messages_invitedUsers.updates.chats.get(0).id));
                    qj.f(zg7Var3.currentAccount, tL_messages_invitedUsers.updates.chats.get(0), tL_messages_invitedUsers);
                    break;
                } else {
                    zg7Var3.getNotificationCenter().k(30, new Object[0]);
                    break;
                }
                break;
            case 10:
                pj7 pj7Var = (pj7) obj2;
                t87 t87Var = (t87) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(t87Var.k.getObjectSize());
                    t87Var.k.serializeToStream(nativeByteBuffer);
                    int i10 = t87Var.a == 2 ? 1 : 0;
                    if (t87Var.f) {
                        i10 |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = pj7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, t87.B0(t87Var.k));
                    executeFast2.bindInteger(2, t87Var.e1());
                    executeFast2.bindLong(3, t87Var.k.random_id);
                    executeFast2.bindInteger(4, t87Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = t87Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str9 = t87Var.b;
                    if (str9 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str9);
                    }
                    String str10 = t87Var.c;
                    if (str10 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str10);
                    }
                    executeFast2.bindInteger(9, i10);
                    executeFast2.bindLong(10, t87.b2(pj7Var.currentAccount, t87Var.k, false, false));
                    executeFast2.bindInteger(11, (t87Var.I ? 1 : 0) + (t87Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    break;
                } catch (Exception e3) {
                    pj7Var.p(e3, true);
                    return;
                }
            case 11:
                c3b.v(((dda) obj2).currentAccount, false).e0((ArrayList) obj);
                break;
            case 12:
                q4c q4cVar = (q4c) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (oj7 oj7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(oj7Var)).intValue();
                    TLRPC.TL_forumTopic f2 = q4cVar.f(-oj7Var.a, oj7Var.b);
                    if (f2 != null) {
                        f2.read_outbox_max_id = Math.max(f2.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-oj7Var.a));
                        TLRPC.Message message2 = f2.topMessage;
                        if (message2 != null && f2.read_outbox_max_id >= message2.id) {
                            message2.unread = false;
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    es7.f(q4cVar.currentAccount).k(es7.t5, (Long) it2.next(), Boolean.TRUE);
                }
                break;
            case 13:
                q4c q4cVar2 = (q4c) obj2;
                List list2 = (List) obj;
                am6 am6Var = q4cVar2.e;
                HashSet hashSet2 = new HashSet();
                am6 am6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    n4c n4cVar = (n4c) list2.get(i11);
                    if (n4cVar.i) {
                        if (am6Var2 == null) {
                            am6Var2 = new am6();
                        }
                        ArrayList arrayList3 = (ArrayList) am6Var2.f(n4cVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            am6Var2.k(n4cVar.b, arrayList3);
                        }
                        TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                        if (ne2.o0(q4cVar2.currentAccount, n4cVar.b)) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_forumTopic.from_id = tL_peerUser;
                            tL_peerUser.user_id = n4cVar.c;
                        } else {
                            tL_forumTopic.id = (int) n4cVar.c;
                        }
                        arrayList3.add(tL_forumTopic);
                    } else {
                        TLRPC.TL_forumTopic f3 = q4cVar2.f(-n4cVar.b, n4cVar.c);
                        if (f3 != null) {
                            if (n4cVar.j) {
                                int i12 = n4cVar.e;
                                if (i12 >= 0) {
                                    f3.unread_count = i12;
                                }
                                int i13 = n4cVar.d;
                                if (i13 >= 0) {
                                    f3.unread_mentions_count = i13;
                                }
                            } else {
                                am6Var.l(q4c.p(f3.top_message, -n4cVar.b));
                                f3.topMessage = n4cVar.g;
                                f3.groupedMessages = n4cVar.h;
                                int i14 = n4cVar.f;
                                f3.top_message = i14;
                                f3.unread_count = n4cVar.e;
                                f3.unread_mentions_count = n4cVar.d;
                                am6Var.k(q4c.p(i14, -n4cVar.b), f3);
                            }
                            int i15 = n4cVar.a;
                            if (i15 > 0) {
                                f3.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-n4cVar.b));
                        }
                        if (f3 != null && n4cVar.k) {
                            f3.totalMessagesCount = 0;
                            q4cVar2.k(n4cVar.b, n4cVar.c);
                        }
                    }
                }
                Iterator it3 = hashSet2.iterator();
                while (it3.hasNext()) {
                    q4cVar2.y(((Long) it3.next()).longValue(), true);
                }
                if (am6Var2 != null) {
                    for (int i16 = 0; i16 < am6Var2.m(); i16++) {
                        q4cVar2.v(-am6Var2.j(i16), (ArrayList) am6Var2.n(i16), null);
                    }
                    break;
                }
                break;
            case 14:
                q4c q4cVar3 = (q4c) obj2;
                e eVar = (e) obj;
                q4cVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = pf6.M0(2131748721, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.a0(null, null, 2131748691, Integer.valueOf(zg7.s1(q4cVar3.currentAccount).l4.y1.f()));
                alertDialog$Builder.j(pf6.M0(2131747545, null), null);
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
                boolean canScrollVertically = ((y3a) obj).canScrollVertically(-1);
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
                rj8 rj8Var = (rj8) obj;
                if (((boolean[]) obj2)[0]) {
                    rj8Var.run();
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
