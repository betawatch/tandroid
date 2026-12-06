// default package

import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg2 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lg2(c cVar, String str, mkc mkcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = mkcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        rb8 rb8Var = (rb8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        od6 od6Var = rb8Var.W;
        int i = rb8Var.O;
        rb8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = rb8Var.P;
        if (inputGroupCall == null || inputGroupCall.id != getgroupcallstars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            qh7.s1(i).k4(groupcallstars.users, false);
            qh7.s1(i).d4(groupcallstars.chats, false);
            int i2 = 0;
            while (true) {
                if (i2 >= groupcallstars.top_donors.size()) {
                    break;
                }
                if (!groupcallstars.top_donors.get(i2).my) {
                    i2++;
                } else if (groupcallstars.top_donors.get(i2).stars > 0) {
                    z = true;
                }
            }
            z = false;
            long j = groupcallstars.total_stars;
            boolean z2 = (j == rb8Var.R && rb8Var.T == z) ? false : true;
            rb8Var.R = j;
            rb8Var.U = groupcallstars.top_donors;
            rb8Var.T = z;
            if (z2) {
                rb8Var.i();
            }
            rb8Var.s();
        }
        if (rb8Var.isAttachedToWindow()) {
            ul.r(od6Var);
            ul.f3(od6Var, 5000L);
        }
    }

    private final void c(Object obj, Object obj2) {
        qh7 qh7Var = (qh7) this.b;
        fkc fkcVar = (fkc) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats == null) {
            fkcVar.a(null, tL_error);
            return;
        }
        ArrayList arrayList = new ArrayList(messages_chats.chats.size());
        qh7Var.d4(messages_chats.chats, true);
        ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLRPC.Chat chat = arrayList2.get(i);
            i++;
            TLRPC.Chat chat2 = chat;
            if (chat2.creator && !se2.p0(chat2) && !se2.Y(chat2)) {
                arrayList.add(chat2);
            }
        }
        fkcVar.a(arrayList, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09c4  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0a07  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a32  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        TLRPC.User X1;
        TLRPC.User X12;
        TLRPC.Chat M0;
        long j2;
        h41 b0;
        int i;
        JSONArray jSONArray;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        byte b = 12;
        byte b2 = 26;
        String str = "";
        int i2 = 2;
        long j3 = 0;
        r11 = null;
        r11 = null;
        r11 = null;
        r11 = null;
        r11 = null;
        r11 = null;
        r11 = null;
        Object obj3 = null;
        r11 = null;
        r11 = null;
        Object v = null;
        TLRPC.TL_contacts_found tL_contacts_found = null;
        char c = 1;
        switch (this.a) {
            case 0:
                vg2 vg2Var = (vg2) this.b;
                gg2 gg2Var = (gg2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    ul.e3(new cc2(gg2Var, tL_error, (byte) 11));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        ul.e3(new cc2(vg2Var, gg2Var, b));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                gk7 messagesStorage = vg2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new od7(messagesStorage, arrayList2, b2));
                vg2Var.getMessagesStorage().o1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                vg2Var.getMessagesController().k4(tl_chatThemes.users, false);
                vg2Var.getMessagesController().d4(tl_chatThemes.chats, false);
                ArrayList<TLRPC.ChatTheme> arrayList3 = tl_chatThemes.themes;
                int size = arrayList3.size();
                int i3 = 0;
                while (i3 < size) {
                    TLRPC.ChatTheme chatTheme = arrayList3.get(i3);
                    i3++;
                    TLRPC.ChatTheme chatTheme2 = chatTheme;
                    if (chatTheme2 instanceof TLRPC.TL_chatThemeUniqueGift) {
                        arrayList.add((TLRPC.TL_chatThemeUniqueGift) chatTheme2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList.size());
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    m14 m14Var = new m14(vg2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    m14Var.p(0, null);
                    m14Var.p(1, null);
                    m14Var.n(0, null);
                    m14Var.n(1, null);
                    arrayList4.add(m14Var);
                }
                ul.e3(new cf7((Object) vg2Var, (Object) tl_chatThemes, (Object) arrayList4, (Object) arrayList, (Object) gg2Var, (byte) 24));
                return;
            case 1:
                yt ytVar = (yt) this.b;
                xt xtVar = (xt) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        ytVar.a(Boolean.TRUE);
                    }
                    xtVar.run();
                    return;
                }
                return;
            case 2:
                dp0 dp0Var = (dp0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                dp0Var.h2.a.setLoading(false);
                if (dp0Var.getContext() != null) {
                    e S = LaunchActivity.S();
                    k66 k66Var = LaunchActivity.H1.w0;
                    if (S != null) {
                        if (!bool2.booleanValue()) {
                            if (str2 != null) {
                                dp0Var.dismiss();
                                h41.b0(S).Q(R.raw.error, 36, fg6.a0(null, null, 2131743475, str2)).j();
                                return;
                            }
                            return;
                        }
                        dp0Var.dismiss();
                        gw1 ga = gw1.ga(-dp0Var.S1.id);
                        S.presentFragment(ga);
                        S.whenFullyVisible(new c40(ga, tL_starsGiveawayOption, b));
                        if (k66Var != null) {
                            k66Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((hkc) this.b).a((Boolean) obj, (kk0) obj2, (lk0) this.c);
                return;
            case 4:
                km1 km1Var = (km1) this.b;
                e eVar = (e) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    qh7.s1(km1Var.H).Z3(updates, false);
                }
                if (tL_error2 != null) {
                    ul.e3(new qk1(eVar, tL_error2, (byte) 3));
                    return;
                }
                return;
            case 5:
                ((gw1) this.b).t9((k97) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 6:
                gw1 gw1Var = (gw1) this.b;
                p pVar = (p) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                gw1Var.X5 = 0;
                if (webpagepreview != null) {
                    gw1Var.getMessagesController().k4(webpagepreview.users, false);
                    gw1Var.getMessagesController().d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage != null) {
                            pVar.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (webPage == null || !"telegram_story".equals(webPage.type)) {
                            pVar.a(Boolean.valueOf(tL_messageMediaWebPage.webpage != null), tL_messageMediaWebPage.webpage);
                            return;
                        }
                        if (tL_messageMediaWebPage.webpage.attributes != null) {
                            for (int i5 = 0; i5 < tL_messageMediaWebPage.webpage.attributes.size(); i5++) {
                                if (tL_messageMediaWebPage.webpage.attributes.get(i5) instanceof TLRPC.TL_webPageAttributeStory) {
                                    tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) tL_messageMediaWebPage.webpage.attributes.get(i5);
                                    if (tL_webPageAttributeStory != null) {
                                        pVar.a(Boolean.FALSE, null);
                                        return;
                                    } else if (tL_webPageAttributeStory.storyItem != null) {
                                        pVar.a(Boolean.TRUE, tL_messageMediaWebPage.webpage);
                                        return;
                                    } else {
                                        gw1Var.getMessagesStorage().a.b(new jp1(gw1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
                                        return;
                                    }
                                }
                            }
                        }
                        tL_webPageAttributeStory = null;
                        if (tL_webPageAttributeStory != null) {
                        }
                    }
                }
                tL_messageMediaWebPage = null;
                if (tL_messageMediaWebPage != null) {
                }
                break;
            case 7:
                qv1 qv1Var = (qv1) this.b;
                qd2 qd2Var = (qd2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                gw1 gw1Var2 = qv1Var.a;
                if (tL_channels_channelParticipant != null) {
                    gw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                    gw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        qv1Var.d(qd2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str3 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                int i6 = ChatActivityEnterView.W7;
                chatActivityEnterView.z6 = -1;
                if (chatActivityEnterView.A6) {
                    az1 az1Var = chatActivityEnterView.F0;
                    Editable text = az1Var != null ? az1Var.getText() : null;
                    if (text == null || !str3.equals(text.toString())) {
                        chatActivityEnterView.k(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.k(true);
                        return;
                    }
                    az1 az1Var2 = chatActivityEnterView.F0;
                    Editable text2 = az1Var2.getText();
                    chatActivityEnterView.B0();
                    Layout layout = az1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z2 = qo2.h(chatActivityEnterView.I0(svb.d6)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), az1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = az1Var2.getScrollY();
                        int max = Math.max(1, (az1Var2.getHeight() - az1Var2.getTotalPaddingTop()) - az1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        yp3 yp3Var = chatActivityEnterView.y6;
                        float f = yp3Var.E;
                        z = yp3Var.b(((scrollY * 0.9f) - f) - ul.M(4.0f), gu2.g(max2, 0.9f, width, f) + ul.M(4.0f), chatActivityEnterView.I0(svb.Pe) | (-16777216), z2);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.F1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.G1 = yp3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            az1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(az1Var2);
                            }
                            byte b3 = 20;
                            if (z) {
                                chatActivityEnterView.y6.a(j);
                                tb2 F0 = chatActivityEnterView.F0();
                                if (F0 != null) {
                                    if (chatActivityEnterView.K6 == null) {
                                        chatActivityEnterView.K6 = new mp3();
                                    }
                                    if (F0.n == null) {
                                        F0.n = new l11(chatActivityEnterView, F0, b3);
                                    }
                                }
                                tb2 F02 = chatActivityEnterView.F0();
                                if (F02 != null) {
                                    F02.invalidate();
                                }
                                yp3 yp3Var2 = chatActivityEnterView.y6;
                                long j4 = yp3Var2.e;
                                chatActivityEnterView.F1 = j4 == 0 ? 0L : j4 + yp3Var2.a;
                                yp3Var2.H = new tw1(chatActivityEnterView, (byte) 23);
                                az1Var2.invalidate();
                                ul.f3(new tw1(chatActivityEnterView, (byte) 24), 120 + j);
                            }
                            ul.f3(new tw1(chatActivityEnterView, b3), Math.max(0L, j - 260));
                            ky1 ky1Var = new ky1(chatActivityEnterView, c == true ? 1 : 0);
                            chatActivityEnterView.C6 = ky1Var;
                            ul.f3(ky1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    az1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    byte b32 = 20;
                    if (z) {
                    }
                    ul.f3(new tw1(chatActivityEnterView, b32), Math.max(0L, j - 260));
                    ky1 ky1Var2 = new ky1(chatActivityEnterView, c == true ? 1 : 0);
                    chatActivityEnterView.C6 = ky1Var2;
                    ul.f3(ky1Var2, j + 140);
                    return;
                }
                return;
            case 9:
                b32 b32Var = (b32) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                b32Var.p1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(fg6.M0(2131747403, null));
                    c8Var.setSubtext(fg6.G((int) l.longValue(), "Stars", new Object[0]));
                    b32Var.m1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(fg6.M0(2131747405, null));
                    c8Var.setSubtext(null);
                    b32Var.m1.t(0L);
                    return;
                }
            case 10:
                ((t82) this.b).j0((yn8) ((tn8) this.c), true);
                return;
            case 11:
                pm3 pm3Var = (pm3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList5 = pm3Var.V;
                ArrayList arrayList6 = pm3Var.U;
                int i7 = pm3Var.Q;
                if (!TextUtils.equals(tL_contacts_search.q, pm3Var.h0) || TextUtils.isEmpty(pm3Var.h0)) {
                    return;
                }
                pm3Var.d0 = false;
                if (tL_contacts_found2 != null) {
                    gk7.a0(i7).o1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    qh7.s1(i7).k4(tL_contacts_found2.users, false);
                    qh7.s1(i7).d4(tL_contacts_found2.chats, false);
                    tL_contacts_found = tL_contacts_found2;
                }
                HashSet hashSet = new HashSet();
                arrayList6.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList7 = tL_contacts_found.my_results;
                    int size2 = arrayList7.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        TLRPC.Peer peer = arrayList7.get(i8);
                        i8++;
                        TLRPC.Peer peer2 = peer;
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (X12 = qh7.s1(i7).X1(Long.valueOf(peer2.user_id))) != null && X12.bot && !hashSet.contains(Long.valueOf(X12.id))) {
                            hashSet.add(Long.valueOf(X12.id));
                            arrayList6.add(X12);
                        }
                    }
                }
                arrayList5.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList8 = tL_contacts_found.results;
                    int size3 = arrayList8.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        TLRPC.Peer peer3 = arrayList8.get(i9);
                        i9++;
                        TLRPC.Peer peer4 = peer3;
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (X1 = qh7.s1(i7).X1(Long.valueOf(peer4.user_id))) != null && X1.bot && !hashSet.contains(Long.valueOf(X1.id))) {
                            hashSet.add(Long.valueOf(X1.id));
                            arrayList5.add(X1);
                        }
                    }
                }
                ce9 ce9Var = pm3Var.d;
                if (ce9Var != null) {
                    ce9Var.z0(0);
                }
                pm3Var.O(true);
                return;
            case 12:
                rm3 rm3Var = (rm3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search2 = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList9 = rm3Var.V;
                ArrayList arrayList10 = rm3Var.U;
                ArrayList arrayList11 = rm3Var.T;
                int i10 = rm3Var.Q;
                if (!TextUtils.equals(tL_contacts_search2.q, rm3Var.e0) || TextUtils.isEmpty(rm3Var.e0)) {
                    return;
                }
                rm3Var.a0 = false;
                if (tL_contacts_found3 != null) {
                    gk7.a0(i10).o1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    qh7.s1(i10).k4(tL_contacts_found3.users, false);
                    qh7.s1(i10).d4(tL_contacts_found3.chats, false);
                } else {
                    tL_contacts_found3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList11.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList12 = tL_contacts_found3.my_results;
                    int size4 = arrayList12.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        TLRPC.Peer peer5 = arrayList12.get(i11);
                        i11++;
                        TLRPC.Peer peer6 = peer5;
                        if (peer6 instanceof TLRPC.TL_peerChannel) {
                            long j5 = j3;
                            TLRPC.Chat M02 = qh7.s1(i10).M0(Long.valueOf(peer6.channel_id));
                            if (M02 != null && se2.V(M02) && !hashSet2.contains(Long.valueOf(M02.id))) {
                                hashSet2.add(Long.valueOf(M02.id));
                                arrayList11.add(M02);
                            }
                            j3 = j5;
                        }
                    }
                }
                long j6 = j3;
                arrayList10.clear();
                String lowerCase = rm3Var.e0.toLowerCase();
                String K3 = ul.K3(lowerCase);
                HashMap hashMap = qh7.s1(i10).S4;
                sg7 sg7Var = hashMap != null ? (sg7) hashMap.get(Long.valueOf(j6)) : null;
                if (sg7Var != null) {
                    ArrayList arrayList13 = sg7Var.b;
                    if (!arrayList13.isEmpty()) {
                        int size5 = arrayList13.size();
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj4 = arrayList13.get(i12);
                            i12++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (se2.V(chat)) {
                                    TLRPC.Chat M03 = qh7.s1(i10).M0(Long.valueOf(chat.id));
                                    if (se2.r0(chat) && (M03 == null || se2.r0(M03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String K32 = ul.K3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || to9.t(" ", lowerCase, lowerCase2) || K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
                                            if (!hashSet2.contains(Long.valueOf(chat.id))) {
                                                hashSet2.add(Long.valueOf(chat.id));
                                                arrayList10.add(chat);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList9.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList14 = tL_contacts_found3.results;
                    int size6 = arrayList14.size();
                    int i13 = 0;
                    while (i13 < size6) {
                        TLRPC.Peer peer7 = arrayList14.get(i13);
                        i13++;
                        TLRPC.Peer peer8 = peer7;
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (M0 = qh7.s1(i10).M0(Long.valueOf(peer8.channel_id))) != null && se2.V(M0) && !hashSet2.contains(Long.valueOf(M0.id))) {
                            hashSet2.add(Long.valueOf(M0.id));
                            arrayList9.add(M0);
                        }
                    }
                }
                rm3Var.O(true);
                return;
            case 13:
                CancellationToken cancellationToken = (CancellationToken) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (cancellationToken.isCancellationRequested()) {
                    return;
                }
                if (auth_authorization == null || tL_error3 != null) {
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error3));
                    return;
                } else {
                    taskCompletionSource.trySetResult(auth_authorization);
                    return;
                }
            case 14:
                mz4 mz4Var = (mz4) this.b;
                fkc fkcVar = (fkc) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = mz4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    mz4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    mz4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        mz4Var.j(tL_StarGiftAuctionState.gift.id, new ov0((Object) mz4Var, (Object) tL_StarGiftAuctionState, (Object) fkcVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    mz4Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                fkcVar.a(tL_StarGiftAuctionState, tL_error4);
                return;
            case 15:
                g61 g61Var = (g61) this.b;
                e eVar2 = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                g61Var.setLoading(false);
                if (eVar2.getContext() == null || eVar2.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    h41.e0(tL_error5);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = h41.b0(eVar2);
                        i = 2131749268;
                        gu2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            y55.g(eVar2, j2, null);
                            return;
                        }
                        b0 = h41.b0(eVar2);
                        i = 2131749266;
                        gu2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 16:
                String str4 = (String) this.b;
                mkc mkcVar = (mkc) this.c;
                TL_toncenter.apiResponse apiresponse = (TL_toncenter.apiResponse) obj;
                if (apiresponse != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(apiresponse.response.data);
                        if (jSONObject.has("stack")) {
                            jSONArray = jSONObject.getJSONArray("stack");
                            if (jSONObject.has("exit_code") && jSONObject.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + jSONObject.getInt("exit_code"));
                            }
                        } else {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                            if (jSONObject2.has("exit_code") && jSONObject2.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + jSONObject2.getInt("exit_code"));
                            }
                            jSONArray = jSONObject2.getJSONArray("stack");
                        }
                        if (jSONArray.get(0) instanceof JSONArray) {
                            str = jSONArray.getJSONArray(0).getString(1);
                        } else if (jSONArray.get(0) instanceof JSONObject) {
                            str = jSONArray.getJSONObject(0).getString("value");
                        }
                        if (str.startsWith("0x")) {
                            v = Utilities.v(str.substring(2));
                        }
                    } catch (Exception e) {
                        c.n("failed to get public key of " + str4, e);
                    }
                }
                mkcVar.a(v);
                return;
            case 17:
                c cVar = (c) this.b;
                e1d e1dVar = (e1d) this.c;
                b75 b75Var = (b75) obj;
                String str5 = (String) obj2;
                if (b75Var == null) {
                    c.m("enable backup: didnt get secret phrase: ".concat(str5 == null ? "NULL_ERROR" : str5));
                    e1dVar.a(str5 != null ? str5 : "NULL_ERROR");
                    return;
                }
                b75 b4 = b75Var.b();
                yy1 yy1Var = new yy1(b4, e1dVar, b2);
                c.S("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TL_wallet.getBackupHolderDcs(), new sc((byte) 0), new rv0((Object) cVar, (Object) yy1Var, (Object) b4, (Object) WalletEngine2.secretPhraseToPublicKey(b4), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.n("failed to get public key from secret phrase", e2);
                    yy1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 18:
                c cVar2 = (c) this.b;
                f1d f1dVar = (f1d) this.c;
                b75 b75Var2 = (b75) obj;
                String str6 = (String) obj2;
                if (b75Var2 == null) {
                    c.m("prepare disable backup, cant get secret phrase: ".concat(str6 == null ? "NULL_ERROR" : str6));
                    f1dVar.a(null, str6 != null ? str6 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.S("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(b75Var2, null, new l65(cVar2, f1dVar, (byte) 0));
                return;
            case 19:
                c cVar3 = (c) this.b;
                yy1 yy1Var2 = (yy1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.S("enable backup: server accepted request");
                    cVar3.C0(walletState);
                    yy1Var2.a(null);
                    return;
                }
                c.m("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str7 = tL_error6.text;
                yy1Var2.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 20:
                r65 r65Var = (r65) this.b;
                fkc fkcVar2 = (fkc) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str8 = (String) obj2;
                if (r65Var.a) {
                    return;
                }
                fkcVar2.a(wallettransaction, str8);
                return;
            case 21:
                String str9 = (String) this.b;
                mr0 mr0Var = (mr0) this.c;
                TL_toncenter.apiResponse apiresponse2 = (TL_toncenter.apiResponse) obj;
                if (((TLRPC.TL_error) obj2) == null && apiresponse2 != null && apiresponse2.response != null) {
                    try {
                        JSONArray optJSONArray = new JSONObject(apiresponse2.response.data).optJSONArray("records");
                        if (optJSONArray != null && optJSONArray.length() == 1) {
                            JSONObject jSONObject3 = optJSONArray.getJSONObject(0);
                            if (str9.equals(jSONObject3.optString("domain"))) {
                                String optString = jSONObject3.optString("dns_wallet", "");
                                if (WalletEngine2.isValidAddress(optString)) {
                                    obj3 = optString;
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        if4.g(e3, true);
                    }
                }
                mr0Var.a(obj3);
                return;
            case 22:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                v85 v85Var = (v85) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str10 = (String) obj2;
                if (str10 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                v85Var.a(str10);
                return;
            case 23:
                ((b75) this.b).close();
                ul.e3(new ei4(this.c, obj, obj2, (byte) 15));
                return;
            case 24:
                ((b75) this.b).close();
                ((n85) this.c).a((d95) obj, (String) obj2);
                return;
            case 25:
                td5 td5Var = (td5) this.b;
                qe2 qe2Var = (qe2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                qe2 qe2Var2 = td5Var.P2;
                if (qe2Var2 == null || (groupCall = qe2Var2.b) == null) {
                    return;
                }
                String str11 = groupCall.invite_link;
                int size7 = hashSet3.size();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                HashSet hashSet4 = new HashSet();
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    Long l2 = (Long) it.next();
                    long longValue = l2.longValue();
                    td5Var.P2.a(longValue);
                    TL_phone.inviteConferenceCallParticipant inviteconferencecallparticipant = new TL_phone.inviteConferenceCallParticipant();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    inviteconferencecallparticipant.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = td5Var.P2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    qh7 s1 = qh7.s1(td5Var.a);
                    inviteconferencecallparticipant.user_id = s1.q1(s1.X1(l2));
                    inviteconferencecallparticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(td5Var.a).sendRequest(inviteconferencecallparticipant, new bt0(td5Var, longValue, hashSet4, atomicInteger, size7, qe2Var, str11));
                }
                td5Var.y0(true);
                if (!bool3.booleanValue() || (sharedInstance = VoIPService.getSharedInstance()) == null || sharedInstance.getVideoState(false) == 2 || sharedInstance.getVideoState(false) == 1) {
                    return;
                }
                sharedInstance.createCaptureDevice(false);
                if (!sharedInstance.isFrontFaceCamera()) {
                    sharedInstance.switchCamera();
                }
                sharedInstance.requestVideoCall(false);
                sharedInstance.setVideoState(false, 2);
                sharedInstance.setMicMute(false, false, true);
                sharedInstance.switchToSpeaker();
                td5Var.G1(true, true);
                return;
            case 26:
                sa6 sa6Var = (sa6) this.b;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                sa6Var.c();
                if (tL_error7 == null) {
                    ix7.b(sa6Var.d, sa6Var.b, tL_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    sa6.d().I(R.raw.error, fg6.M0(2131753114, null), fg6.M0(2131753115, null)).j();
                    return;
                } else {
                    sa6.d().g0(tL_error7, false);
                    return;
                }
            case 27:
                b(obj, obj2);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                qh7 qh7Var = (qh7) this.b;
                jq2 jq2Var = (jq2) this.c;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (jq2Var != null) {
                        ul.e3(new od7(jq2Var, tL_error8, (byte) 9));
                        return;
                    }
                    return;
                }
                ArrayList<TLRPC.Update> arrayList15 = updates2.updates;
                int size8 = arrayList15.size();
                int i14 = 0;
                while (true) {
                    if (i14 < size8) {
                        TLRPC.Update update = arrayList15.get(i14);
                        i14++;
                        TLRPC.Update update2 = update;
                        if (update2 instanceof TL_update.TL_updateNewMessage) {
                            TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) update2).message.action;
                            if (!(messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest)) {
                                if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                                    i2 = 1;
                                }
                            }
                        }
                    } else {
                        i2 = 0;
                    }
                }
                qh7Var.Z3(updates2, false);
                ul.e3(new ye4((Object) qh7Var, (Object) jq2Var, i2, (byte) 10));
                return;
        }
    }

    public /* synthetic */ lg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
