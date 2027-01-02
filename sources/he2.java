// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class he2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ he2(Object obj, Object obj2, byte b) {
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
                jq7 f = jq7.f(((le2) obj2).currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(33, (nlb) obj, 0, bool, bool);
                break;
            case 1:
                wu2 wu2Var = (wu2) obj2;
                wu2Var.H = false;
                SharedPreferences.Editor edit = rd7.w1(wu2Var.currentAccount).d4.edit();
                String str = ((zjd) obj).message;
                wu2Var.y = str;
                edit.putString("invitelink", str);
                edit.putInt("invitelinktime", (int) (System.currentTimeMillis() / 1000));
                edit.commit();
                break;
            case 2:
                cr3 cr3Var = (cr3) obj2;
                TLObject tLObject = (TLObject) obj;
                br3 br3Var = cr3Var.S;
                br3 br3Var2 = cr3Var.R;
                br3 br3Var3 = cr3Var.Q;
                br3 br3Var4 = cr3Var.P;
                br3 br3Var5 = cr3Var.O;
                br3 br3Var6 = cr3Var.N;
                cr3Var.I = false;
                cr3Var.getUserConfig().e0 = System.currentTimeMillis();
                cr3Var.getUserConfig().u(false);
                if (tLObject != null) {
                    ydd yddVar = (ydd) tLObject;
                    br3Var6.d(yddVar.low);
                    br3Var6.e = false;
                    br3Var5.d(yddVar.medium);
                    br3Var4.d(yddVar.high);
                    int i = 0;
                    while (i < 3) {
                        br3 br3Var7 = i == 0 ? br3Var3 : i == 1 ? br3Var2 : br3Var;
                        if (br3Var7.a(br3Var6)) {
                            br3Var7.d(yddVar.low);
                            br3Var7.e = false;
                        } else if (br3Var7.a(br3Var5)) {
                            br3Var7.d(yddVar.medium);
                        } else if (br3Var7.a(br3Var4)) {
                            br3Var7.d(yddVar.high);
                        }
                        i++;
                    }
                    SharedPreferences.Editor edit2 = rd7.w1(cr3Var.currentAccount).d4.edit();
                    edit2.putString("mobilePreset", br3Var3.toString());
                    edit2.putString("wifiPreset", br3Var2.toString());
                    edit2.putString("roamingPreset", br3Var.toString());
                    edit2.putString("preset0", br3Var6.toString());
                    edit2.putString("preset1", br3Var5.toString());
                    edit2.putString("preset2", br3Var4.toString());
                    edit2.commit();
                    br3Var6.toString();
                    br3Var5.toString();
                    br3Var4.toString();
                    cr3Var.g();
                    break;
                }
                break;
            case 3:
                cr3 cr3Var2 = (cr3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    SQLitePreparedStatement executeFast = cr3Var2.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        executeFast.requery();
                        executeFast.bindInteger(1, ((n57) arrayList.get(i2)).I0().dc_id);
                        executeFast.bindLong(2, ((n57) arrayList.get(i2)).I0().id);
                        executeFast.step();
                        try {
                            sc4.I(cr3Var2.currentAccount);
                            sc4.P(((n57) arrayList.get(i2)).k, false, true).delete();
                        } catch (Exception e) {
                            xc4.g(e, true);
                        }
                    }
                    executeFast.dispose();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 4:
                rd7.w1(((xw4) obj2).currentAccount).d4(((uqd) obj).updates, false);
                break;
            case 5:
                rd7 rd7Var = (rd7) obj2;
                a9c a9cVar = (a9c) obj;
                u6a sendMessagesHelper = rd7Var.getSendMessagesHelper();
                sendMessagesHelper.getClass();
                if (a9cVar.reply_markup != null) {
                    List list = (List) sendMessagesHelper.s.remove(a9cVar.dialog_id + "_" + a9cVar.id);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            sendMessagesHelper.r.remove((String) it.next());
                        }
                    }
                }
                if (!a9cVar.out && a9cVar.dialog_id == 777000) {
                    b9c b9cVar = a9cVar.action;
                    if (b9cVar instanceof tcc) {
                        tcc tccVar = (tcc) b9cVar;
                        if (tccVar.accepted || tccVar.declined) {
                            c.F(rd7Var.currentAccount).g.o(a9cVar.id, tccVar.session_id);
                            break;
                        }
                    }
                }
                break;
            case 6:
                md6 D0 = md6.D0();
                e8c e8cVar = ((u4d) obj).difference;
                int i3 = ((rd7) obj2).currentAccount;
                if (D0.B != null) {
                    String lowerCase = e8cVar.lang_code.replace('-', '_').toLowerCase();
                    if (lowerCase.equals(D0.B.c) || lowerCase.equals(D0.B.e)) {
                        D0.b1(D0.B, e8cVar, i3, false, null);
                        break;
                    }
                }
                break;
            case 7:
                md6.D0().Z0(((rd7) obj2).currentAccount, ((v4d) obj).lang_code, false, null);
                break;
            case 8:
                rd7 rd7Var2 = (rd7) obj2;
                qnd qndVar = (qnd) obj;
                rd7Var2.o4(qndVar.updates.users, false);
                rd7Var2.h4(qndVar.updates.chats, false);
                ArrayList<jlb> arrayList2 = qndVar.updates.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    rd7Var2.getNotificationCenter().k(31, Long.valueOf(qndVar.updates.chats.get(0).id));
                    sk.f(rd7Var2.currentAccount, qndVar.updates.chats.get(0), qndVar);
                    break;
                } else {
                    rd7Var2.getNotificationCenter().k(32, new Object[0]);
                    break;
                }
                break;
            case 9:
                rd7 rd7Var3 = (rd7) obj2;
                mpb mpbVar = (mpb) obj;
                rd7Var3.getDownloadController().s(false);
                rd7Var3.c3(true);
                rd7Var3.K(true);
                rd7Var3.I3 = true;
                rd7Var3.V2 = mpbVar.megagroup_size_max;
                rd7Var3.T2 = mpbVar.chat_size_max;
                rd7Var3.W2 = mpbVar.edit_time_limit;
                rd7Var3.X2 = mpbVar.rating_e_decay;
                rd7Var3.b3 = mpbVar.stickers_recent_limit;
                rd7Var3.Y2 = mpbVar.revoke_time_limit;
                rd7Var3.Z2 = mpbVar.revoke_pm_time_limit;
                rd7Var3.a3 = mpbVar.revoke_pm_inbox;
                rd7Var3.J3 = mpbVar.fpnv_allowed;
                String str2 = mpbVar.me_url_prefix;
                rd7Var3.S2 = str2;
                boolean z = mpbVar.force_try_ipv6;
                if (str2.endsWith("/")) {
                    rd7Var3.S2 = sr2.n(1, 0, rd7Var3.S2);
                }
                boolean startsWith = rd7Var3.S2.startsWith("https://");
                String str3 = rd7Var3.S2;
                if (startsWith) {
                    rd7Var3.S2 = str3.substring(8);
                } else if (str3.startsWith("http://")) {
                    rd7Var3.S2 = rd7Var3.S2.substring(7);
                }
                rd7Var3.e3 = mpbVar.call_receive_timeout_ms;
                rd7Var3.f3 = mpbVar.call_ring_timeout_ms;
                rd7Var3.g3 = mpbVar.call_connect_timeout_ms;
                rd7Var3.h3 = mpbVar.call_packet_timeout_ms;
                rd7Var3.o3 = mpbVar.message_length_max;
                rd7Var3.p3 = mpbVar.caption_length_max;
                rd7Var3.r3 = mpbVar.preload_featured_stickers;
                String str4 = mpbVar.gif_search_username;
                if (str4 != null) {
                    rd7Var3.u3 = str4;
                }
                if (rd7Var3.v3 != null) {
                    rd7Var3.v3 = mpbVar.img_search_username;
                }
                rd7Var3.q3 = mpbVar.blocked_mode;
                rd7Var3.w3 = mpbVar.dc_txt_domain_name;
                rd7Var3.x3 = mpbVar.webfile_dc_id;
                String str5 = mpbVar.suggested_lang_code;
                if (str5 != null) {
                    String str6 = rd7Var3.y3;
                    Object[] objArr = str6 == null || !str6.equals(str5);
                    rd7Var3.y3 = mpbVar.suggested_lang_code;
                    if (objArr != false) {
                        md6.D0().V0(rd7Var3.currentAccount, true);
                    }
                }
                eve.l1(rd7Var3.currentAccount, false);
                eve.C(false);
                if (mpbVar.static_maps_provider == null) {
                    mpbVar.static_maps_provider = "telegram";
                }
                rd7Var3.n3 = null;
                rd7Var3.k3 = 2;
                rd7Var3.l3 = 0;
                s98.q(mpbVar.static_maps_provider, new StringBuilder("map providers = "));
                String[] split = mpbVar.static_maps_provider.split(",");
                for (int i4 = 0; i4 < split.length; i4++) {
                    String[] split2 = split[i4].split("\\+");
                    if (split2.length > 0) {
                        String[] split3 = split2[0].split(":");
                        if (split3.length > 0) {
                            if ("yandex".equals(split3[0])) {
                                if (i4 == 0) {
                                    if (split2.length > 1) {
                                        rd7Var3.k3 = 3;
                                    } else {
                                        rd7Var3.k3 = 1;
                                    }
                                }
                                rd7Var3.l3 |= 4;
                            } else if ("google".equals(split3[0])) {
                                if (i4 == 0 && split2.length > 1) {
                                    rd7Var3.k3 = 4;
                                }
                                rd7Var3.l3 |= 1;
                            } else if ("telegram".equals(split3[0])) {
                                if (i4 == 0) {
                                    rd7Var3.k3 = 2;
                                }
                                rd7Var3.l3 |= 2;
                            }
                            if (split3.length > 1) {
                                rd7Var3.n3 = split3[1];
                            }
                        }
                    }
                }
                SharedPreferences.Editor edit3 = rd7Var3.d4.edit();
                edit3.putBoolean("remoteConfigLoaded", rd7Var3.I3);
                edit3.putInt("maxGroupCount", rd7Var3.T2);
                edit3.putInt("maxMegagroupCount", rd7Var3.V2);
                edit3.putInt("maxEditTime", rd7Var3.W2);
                edit3.putInt("ratingDecay", rd7Var3.X2);
                edit3.putInt("maxRecentGifsCount", rd7Var3.d3);
                edit3.putInt("maxRecentStickersCount", rd7Var3.b3);
                edit3.putInt("maxFaveStickersCount", rd7Var3.c3);
                edit3.putInt("callReceiveTimeout", rd7Var3.e3);
                edit3.putInt("callRingTimeout", rd7Var3.f3);
                edit3.putInt("callConnectTimeout", rd7Var3.g3);
                edit3.putInt("callPacketTimeout", rd7Var3.h3);
                edit3.putString("linkPrefix", rd7Var3.S2);
                edit3.putInt("maxFolderPinnedDialogsCountDefault", rd7Var3.i3);
                edit3.putInt("maxFolderPinnedDialogsCountPremium", rd7Var3.j3);
                edit3.putInt("maxMessageLength", rd7Var3.o3);
                edit3.putInt("maxCaptionLength", rd7Var3.p3);
                edit3.putBoolean("preloadFeaturedStickers", rd7Var3.r3);
                edit3.putInt("revokeTimeLimit", rd7Var3.Y2);
                edit3.putInt("revokeTimePmLimit", rd7Var3.Z2);
                edit3.putInt("mapProvider", rd7Var3.k3);
                String str7 = rd7Var3.n3;
                if (str7 != null) {
                    edit3.putString("pk", str7);
                } else {
                    edit3.remove("pk");
                }
                edit3.putBoolean("canRevokePmInbox", rd7Var3.a3);
                edit3.putBoolean("fpnvAllowed", rd7Var3.J3);
                edit3.putBoolean("blockedCountry", rd7Var3.q3);
                edit3.putString("gifSearchBot", rd7Var3.u3);
                edit3.putString("imageSearchBot", rd7Var3.v3);
                edit3.putString("dcDomainName2", rd7Var3.w3);
                edit3.putInt("webFileDatacenterId", rd7Var3.x3);
                edit3.putString("suggestedLangCode", rd7Var3.y3);
                edit3.putBoolean("forceTryIpV6", z);
                String str8 = mpbVar.autologin_token;
                rd7Var3.F3 = str8;
                edit3.putString("autologinToken", str8);
                edit3.commit();
                rd7Var3.getConnectionsManager().setForceTryIpV6(z);
                md6 D02 = md6.D0();
                int i5 = rd7Var3.currentAccount;
                int i6 = mpbVar.lang_pack_version;
                int i7 = mpbVar.base_lang_pack_version;
                jd6 jd6Var = D02.B;
                if (jd6Var != null && (jd6Var.i() || D02.B.j())) {
                    if (D02.B.g()) {
                        int i8 = D02.B.i;
                        if (i8 < i7) {
                            xc4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is out of date, applying (local is " + i8 + ", remote is " + i7 + ")");
                            D02.P = true;
                            jd6 jd6Var2 = D02.B;
                            D02.f(jd6Var2, jd6Var2.e, false, i5, new bd6(D02, i5, (byte) 0));
                        } else {
                            xc4.b("LocaleController checkUpdateForCurrentRemoteLocale base version is up to date (local is " + i8 + ", remote is " + i7 + ")");
                        }
                    }
                    int i9 = D02.B.h;
                    if (i9 < i6) {
                        xc4.b("LocaleController checkUpdateForCurrentRemoteLocale version is out of date, applying (local is " + i9 + ", remote is " + i6 + ")");
                        D02.P = true;
                        jd6 jd6Var3 = D02.B;
                        D02.f(jd6Var3, jd6Var3.c, false, i5, new bd6(D02, i5, (byte) 1));
                    } else {
                        xc4.b("LocaleController checkUpdateForCurrentRemoteLocale version is up to date (local is " + i9 + ", remote is " + i6 + ")");
                    }
                }
                rd7Var3.getNotificationCenter().k(jq7.K2, new Object[0]);
                break;
            case 10:
                hg7 hg7Var = (hg7) obj2;
                n57 n57Var = (n57) obj;
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(n57Var.k.getObjectSize());
                    n57Var.k.serializeToStream(nativeByteBuffer);
                    int i10 = n57Var.a == 2 ? 1 : 0;
                    if (n57Var.f) {
                        i10 |= 2;
                    }
                    SQLitePreparedStatement executeFast2 = hg7Var.b.executeFast("REPLACE INTO unread_push_messages VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    executeFast2.bindLong(1, n57.E0(n57Var.k));
                    executeFast2.bindInteger(2, n57Var.j1());
                    executeFast2.bindLong(3, n57Var.k.random_id);
                    executeFast2.bindInteger(4, n57Var.k.date);
                    executeFast2.bindByteBuffer(5, nativeByteBuffer);
                    CharSequence charSequence = n57Var.v;
                    if (charSequence == null) {
                        executeFast2.bindNull(6);
                    } else {
                        executeFast2.bindString(6, charSequence.toString());
                    }
                    String str9 = n57Var.b;
                    if (str9 == null) {
                        executeFast2.bindNull(7);
                    } else {
                        executeFast2.bindString(7, str9);
                    }
                    String str10 = n57Var.c;
                    if (str10 == null) {
                        executeFast2.bindNull(8);
                    } else {
                        executeFast2.bindString(8, str10);
                    }
                    executeFast2.bindInteger(9, i10);
                    executeFast2.bindLong(10, n57.j2(hg7Var.currentAccount, n57Var.k, false, false));
                    executeFast2.bindInteger(11, (n57Var.I ? 1 : 0) + (n57Var.J ? 1 : 0));
                    executeFast2.step();
                    nativeByteBuffer.reuse();
                    executeFast2.dispose();
                    break;
                } catch (Exception e3) {
                    hg7Var.p(e3, true);
                    return;
                }
            case 11:
                nva.v(((u6a) obj2).currentAccount, false).e0((ArrayList) obj);
                break;
            case 12:
                t5f t5fVar = (t5f) obj2;
                HashMap hashMap = (HashMap) obj;
                HashSet hashSet = new HashSet();
                for (gg7 gg7Var : hashMap.keySet()) {
                    int intValue = ((Integer) hashMap.get(gg7Var)).intValue();
                    xvb g = t5fVar.g(-gg7Var.a, gg7Var.b);
                    if (g != null) {
                        g.read_outbox_max_id = Math.max(g.read_outbox_max_id, intValue);
                        hashSet.add(Long.valueOf(-gg7Var.a));
                        a9c a9cVar2 = g.topMessage;
                        if (a9cVar2 != null && g.read_outbox_max_id >= a9cVar2.id) {
                            a9cVar2.unread = false;
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    jq7.f(t5fVar.currentAccount).k(jq7.z5, (Long) it2.next(), Boolean.TRUE);
                }
                break;
            case 13:
                t5f t5fVar2 = (t5f) obj2;
                List list2 = (List) obj;
                xj6 xj6Var = t5fVar2.e;
                HashSet hashSet2 = new HashSet();
                xj6 xj6Var2 = null;
                for (int i11 = 0; i11 < list2.size(); i11++) {
                    q5f q5fVar = (q5f) list2.get(i11);
                    if (q5fVar.i) {
                        if (xj6Var2 == null) {
                            xj6Var2 = new xj6();
                        }
                        ArrayList arrayList3 = (ArrayList) xj6Var2.f(q5fVar.b);
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList();
                            xj6Var2.k(q5fVar.b, arrayList3);
                        }
                        yvb yvbVar = new yvb();
                        if (lc2.o0(t5fVar2.currentAccount, q5fVar.b)) {
                            umc umcVar = new umc();
                            yvbVar.from_id = umcVar;
                            umcVar.user_id = q5fVar.c;
                        } else {
                            yvbVar.id = (int) q5fVar.c;
                        }
                        arrayList3.add(yvbVar);
                    } else {
                        xvb g2 = t5fVar2.g(-q5fVar.b, q5fVar.c);
                        if (g2 != null) {
                            if (q5fVar.j) {
                                int i12 = q5fVar.e;
                                if (i12 >= 0) {
                                    g2.unread_count = i12;
                                }
                                int i13 = q5fVar.d;
                                if (i13 >= 0) {
                                    g2.unread_mentions_count = i13;
                                }
                            } else {
                                xj6Var.l(t5f.q(g2.top_message, -q5fVar.b));
                                g2.topMessage = q5fVar.g;
                                g2.groupedMessages = q5fVar.h;
                                int i14 = q5fVar.f;
                                g2.top_message = i14;
                                g2.unread_count = q5fVar.e;
                                g2.unread_mentions_count = q5fVar.d;
                                xj6Var.k(t5f.q(i14, -q5fVar.b), g2);
                            }
                            int i15 = q5fVar.a;
                            if (i15 > 0) {
                                g2.totalMessagesCount = i15;
                            }
                            hashSet2.add(Long.valueOf(-q5fVar.b));
                        }
                        if (g2 != null && q5fVar.k) {
                            g2.totalMessagesCount = 0;
                            t5fVar2.l(q5fVar.b, q5fVar.c);
                        }
                    }
                }
                Iterator it3 = hashSet2.iterator();
                while (it3.hasNext()) {
                    t5fVar2.z(((Long) it3.next()).longValue(), true);
                }
                if (xj6Var2 != null) {
                    for (int i16 = 0; i16 < xj6Var2.m(); i16++) {
                        t5fVar2.w(-xj6Var2.j(i16), (ArrayList) xj6Var2.n(i16), null);
                    }
                    break;
                }
                break;
            case 14:
                t5f t5fVar3 = (t5f) obj2;
                e eVar = (e) obj;
                t5fVar3.getClass();
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
                String M0 = md6.M0(2131748614, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.a0(null, null, 2131748584, Integer.valueOf(rd7.w1(t5fVar3.currentAccount).r4.H1.f()));
                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                eVar.showDialog(bfVar);
                break;
            case 15:
                cfb cfbVar = (cfb) obj;
                td tdVar = ((a1) obj2).q2;
                tdVar.b.remove(cfbVar);
                tdVar.d();
                tdVar.c();
                i0e i0eVar = new i0e();
                i0eVar.tone = hci.b(cfbVar);
                i0eVar.unsave = true;
                ConnectionsManager.getInstance(tdVar.a).sendRequest(i0eVar, null);
                break;
            case 16:
                e0 e0Var = (e0) obj2;
                cfb cfbVar2 = (cfb) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(cfbVar2.author_id));
                    e0Var.dismiss();
                    break;
                }
                break;
            case 17:
                ((View.OnClickListener) obj).onClick((p5) obj2);
                break;
            case 18:
                a aVar = (a) obj2;
                boolean canScrollVertically = ((by9) obj).canScrollVertically(-1);
                boolean z2 = !canScrollVertically;
                if (aVar.I1 != z2) {
                    ValueAnimator valueAnimator = aVar.K1;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float f2 = aVar.J1;
                    aVar.I1 = z2;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, canScrollVertically ? 0.0f : 1.0f);
                    aVar.K1 = ofFloat;
                    ofFloat.addUpdateListener(new s5(aVar, b2));
                    aVar.K1.addListener(new u5(aVar, z2, b4));
                    aVar.K1.setDuration(320L);
                    aVar.K1.setInterpolator(q33.h);
                    aVar.K1.start();
                    break;
                }
                break;
            case 19:
                a aVar2 = (a) obj2;
                boolean canScrollVertically2 = ((RecyclerView) obj).canScrollVertically(-1);
                boolean z3 = !canScrollVertically2;
                if (aVar2.I1 != z3) {
                    ValueAnimator valueAnimator2 = aVar2.K1;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    float f3 = aVar2.J1;
                    aVar2.I1 = z3;
                    ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f3, canScrollVertically2 ? 0.0f : 1.0f);
                    aVar2.K1 = ofFloat2;
                    ofFloat2.addUpdateListener(new s5(aVar2, b3));
                    aVar2.K1.addListener(new u5(aVar2, z3, null == true ? 1 : 0));
                    aVar2.K1.setDuration(320L);
                    aVar2.K1.setInterpolator(q33.h);
                    aVar2.K1.start();
                    break;
                }
                break;
            case 20:
                ActionBarLayout actionBarLayout = (ActionBarLayout) obj2;
                Drawable drawable = ActionBarLayout.z1;
                actionBarLayout.d0((e) obj, false);
                actionBarLayout.setVisibility(8);
                View view = actionBarLayout.L0;
                if (view != null) {
                    view.setVisibility(8);
                    break;
                }
                break;
            case 21:
                e eVar2 = (e) obj2;
                e eVar3 = (e) obj;
                Drawable drawable2 = ActionBarLayout.z1;
                if (eVar2 != null) {
                    eVar2.onTransitionAnimationEnd(false, false);
                }
                eVar3.onTransitionAnimationEnd(true, false);
                eVar3.onBecomeFullyVisible();
                break;
            case 22:
                fc fcVar = (fc) obj2;
                x8d x8dVar = (x8d) obj;
                if (x8dVar != null) {
                    fcVar.c0 = false;
                    zxc zxcVar = x8dVar.starref_program;
                    fcVar.e0 = zxcVar;
                    if (zxcVar == null) {
                        fcVar.c0 = true;
                        fcVar.e0 = fcVar.M0();
                        fcVar.d0 = null;
                    } else {
                        zxc zxcVar2 = new zxc();
                        fcVar.d0 = zxcVar2;
                        zxc zxcVar3 = fcVar.e0;
                        zxcVar2.commission_permille = zxcVar3.commission_permille;
                        zxcVar2.duration_months = zxcVar3.duration_months;
                    }
                }
                fcVar.S0(true);
                break;
            case 23:
                i4h.u(((lc) obj2).getContext(), (String) obj);
                break;
            case 24:
                ((View) obj2).postOnAnimation((ze) obj);
                break;
            case 25:
                xs8 xs8Var = (xs8) obj;
                if (((boolean[]) obj2)[0]) {
                    xs8Var.run();
                    break;
                }
                break;
            case 26:
                ((tt) obj2).i0((fld) obj);
                break;
            case 27:
                l lVar = (l) obj2;
                fv fvVar = (fv) obj;
                wx wxVar = lVar.O;
                if (wxVar != null) {
                    wxVar.a(true);
                }
                if (lVar.R0 == fvVar) {
                    lVar.R0 = null;
                    break;
                }
                break;
            case 28:
                ((l) obj2).W0.d();
                ((AnimatorSet) obj).start();
                break;
            default:
                ((nw) obj2).b((SpannableString) obj);
                break;
        }
    }
}
