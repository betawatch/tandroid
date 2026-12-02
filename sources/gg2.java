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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg2 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gg2(c cVar, String str, qic qicVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = qicVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        ba8 ba8Var = (ba8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        zc6 zc6Var = ba8Var.W;
        int i = ba8Var.O;
        ba8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = ba8Var.P;
        if (inputGroupCall == null || inputGroupCall.id != getgroupcallstars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            zg7.s1(i).i4(groupcallstars.users, false);
            zg7.s1(i).b4(groupcallstars.chats, false);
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
            boolean z2 = (j == ba8Var.R && ba8Var.T == z) ? false : true;
            ba8Var.R = j;
            ba8Var.U = groupcallstars.top_donors;
            ba8Var.T = z;
            if (z2) {
                ba8Var.i();
            }
            ba8Var.s();
        }
        if (ba8Var.isAttachedToWindow()) {
            ol.r(zc6Var);
            ol.e3(zc6Var, 5000L);
        }
    }

    private final void c(Object obj, Object obj2) {
        zg7 zg7Var = (zg7) this.b;
        jic jicVar = (jic) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats == null) {
            jicVar.a(null, tL_error);
            return;
        }
        ArrayList arrayList = new ArrayList(messages_chats.chats.size());
        zg7Var.b4(messages_chats.chats, true);
        ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLRPC.Chat chat = arrayList2.get(i);
            i++;
            TLRPC.Chat chat2 = chat;
            if (chat2.creator && !ne2.p0(chat2) && !ne2.Y(chat2)) {
                arrayList.add(chat2);
            }
        }
        jicVar.a(arrayList, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09ff  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a30  */
    @Override // jic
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
        b41 b0;
        int i;
        JSONArray jSONArray;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        byte b = 12;
        String str = "";
        int i2 = 2;
        long j3 = 0;
        r10 = null;
        r10 = null;
        r10 = null;
        r10 = null;
        r10 = null;
        r10 = null;
        r10 = null;
        Object obj3 = null;
        r10 = null;
        r10 = null;
        Object v = null;
        TLRPC.TL_contacts_found tL_contacts_found = null;
        char c = 1;
        switch (this.a) {
            case 0:
                qg2 qg2Var = (qg2) this.b;
                bg2 bg2Var = (bg2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    ol.d3(new xb2(bg2Var, tL_error, (byte) 11));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        ol.d3(new xb2(qg2Var, bg2Var, b));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                pj7 messagesStorage = qg2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new wc7(messagesStorage, arrayList2, (byte) 21));
                qg2Var.getMessagesStorage().n1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                qg2Var.getMessagesController().i4(tl_chatThemes.users, false);
                qg2Var.getMessagesController().b4(tl_chatThemes.chats, false);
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
                    h14 h14Var = new h14(qg2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    h14Var.p(0, null);
                    h14Var.p(1, null);
                    h14Var.n(0, null);
                    h14Var.n(1, null);
                    arrayList4.add(h14Var);
                }
                ol.d3(new pe7((Object) qg2Var, (Object) tl_chatThemes, (Object) arrayList4, (Object) arrayList, (Object) bg2Var, (byte) 24));
                return;
            case 1:
                st stVar = (st) this.b;
                rt rtVar = (rt) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        stVar.a(Boolean.TRUE);
                    }
                    rtVar.run();
                    return;
                }
                return;
            case 2:
                xo0 xo0Var = (xo0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                xo0Var.h2.a.setLoading(false);
                if (xo0Var.getContext() != null) {
                    e S = LaunchActivity.S();
                    v56 v56Var = LaunchActivity.H1.w0;
                    if (S != null) {
                        if (!bool2.booleanValue()) {
                            if (str2 != null) {
                                xo0Var.dismiss();
                                b41.b0(S).Q(R.raw.error, 36, pf6.a0(null, null, 2131743519, str2)).j();
                                return;
                            }
                            return;
                        }
                        xo0Var.dismiss();
                        bw1 ga = bw1.ga(-xo0Var.S1.id);
                        S.presentFragment(ga);
                        S.whenFullyVisible(new w30(ga, tL_starsGiveawayOption, b));
                        if (v56Var != null) {
                            v56Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((lic) this.b).a((Boolean) obj, (ek0) obj2, (fk0) this.c);
                return;
            case 4:
                em1 em1Var = (em1) this.b;
                e eVar = (e) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    zg7.s1(em1Var.I).X3(updates, false);
                }
                if (tL_error2 != null) {
                    ol.d3(new kk1(eVar, tL_error2, (byte) 3));
                    return;
                }
                return;
            case 5:
                ((bw1) this.b).t9((t87) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 6:
                bw1 bw1Var = (bw1) this.b;
                p pVar = (p) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                bw1Var.X5 = 0;
                if (webpagepreview != null) {
                    bw1Var.getMessagesController().i4(webpagepreview.users, false);
                    bw1Var.getMessagesController().b4(webpagepreview.chats, false);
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
                                        bw1Var.getMessagesStorage().a.c(new cp1(bw1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
                lv1 lv1Var = (lv1) this.b;
                ld2 ld2Var = (ld2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                bw1 bw1Var2 = lv1Var.a;
                if (tL_channels_channelParticipant != null) {
                    bw1Var2.getMessagesController().i4(tL_channels_channelParticipant.users, false);
                    bw1Var2.getMessagesController().b4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        lv1Var.e(ld2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str3 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                int i6 = ChatActivityEnterView.Y7;
                chatActivityEnterView.B6 = -1;
                if (chatActivityEnterView.C6) {
                    vy1 vy1Var = chatActivityEnterView.F0;
                    Editable text = vy1Var != null ? vy1Var.getText() : null;
                    if (text == null || !str3.equals(text.toString())) {
                        chatActivityEnterView.k(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.k(true);
                        return;
                    }
                    vy1 vy1Var2 = chatActivityEnterView.F0;
                    Editable text2 = vy1Var2.getText();
                    chatActivityEnterView.C0();
                    Layout layout = vy1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z2 = lo2.h(chatActivityEnterView.J0(xtb.d6)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), vy1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = vy1Var2.getScrollY();
                        int max = Math.max(1, (vy1Var2.getHeight() - vy1Var2.getTotalPaddingTop()) - vy1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        sp3 sp3Var = chatActivityEnterView.A6;
                        float f = sp3Var.E;
                        z = sp3Var.b(((scrollY * 0.9f) - f) - ol.M(4.0f), wt2.i(max2, 0.9f, width, f) + ol.M(4.0f), chatActivityEnterView.J0(xtb.Pe) | (-16777216), z2);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.F1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.G1 = sp3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            vy1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(vy1Var2);
                            }
                            byte b2 = 20;
                            if (z) {
                                chatActivityEnterView.A6.a(j);
                                ob2 G0 = chatActivityEnterView.G0();
                                if (G0 != null) {
                                    if (chatActivityEnterView.M6 == null) {
                                        chatActivityEnterView.M6 = new gp3();
                                    }
                                    if (G0.n == null) {
                                        G0.n = new f11(chatActivityEnterView, G0, b2);
                                    }
                                }
                                ob2 G02 = chatActivityEnterView.G0();
                                if (G02 != null) {
                                    G02.invalidate();
                                }
                                sp3 sp3Var2 = chatActivityEnterView.A6;
                                long j4 = sp3Var2.e;
                                chatActivityEnterView.F1 = j4 == 0 ? 0L : j4 + sp3Var2.a;
                                sp3Var2.H = new ow1(chatActivityEnterView, (byte) 23);
                                vy1Var2.invalidate();
                                ol.e3(new ow1(chatActivityEnterView, (byte) 24), 120 + j);
                            }
                            ol.e3(new ow1(chatActivityEnterView, b2), Math.max(0L, j - 260));
                            fy1 fy1Var = new fy1(chatActivityEnterView, c == true ? 1 : 0);
                            chatActivityEnterView.E6 = fy1Var;
                            ol.e3(fy1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    vy1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    byte b22 = 20;
                    if (z) {
                    }
                    ol.e3(new ow1(chatActivityEnterView, b22), Math.max(0L, j - 260));
                    fy1 fy1Var2 = new fy1(chatActivityEnterView, c == true ? 1 : 0);
                    chatActivityEnterView.E6 = fy1Var2;
                    ol.e3(fy1Var2, j + 140);
                    return;
                }
                return;
            case 9:
                w22 w22Var = (w22) this.b;
                a8 a8Var = (a8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                w22Var.p1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    a8Var.setText(pf6.M0(2131747442, null));
                    a8Var.setSubtext(pf6.G((int) l.longValue(), "Stars", new Object[0]));
                    w22Var.m1.t(l.longValue());
                    return;
                } else {
                    a8Var.setText(pf6.M0(2131747444, null));
                    a8Var.setSubtext(null);
                    w22Var.m1.t(0L);
                    return;
                }
            case 10:
                ((o82) this.b).j0((km8) ((fm8) this.c), true);
                return;
            case 11:
                jm3 jm3Var = (jm3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList5 = jm3Var.V;
                ArrayList arrayList6 = jm3Var.U;
                int i7 = jm3Var.Q;
                if (!TextUtils.equals(tL_contacts_search.q, jm3Var.h0) || TextUtils.isEmpty(jm3Var.h0)) {
                    return;
                }
                jm3Var.d0 = false;
                if (tL_contacts_found2 != null) {
                    pj7.a0(i7).n1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    zg7.s1(i7).i4(tL_contacts_found2.users, false);
                    zg7.s1(i7).b4(tL_contacts_found2.chats, false);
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
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (X12 = zg7.s1(i7).X1(Long.valueOf(peer2.user_id))) != null && X12.bot && !hashSet.contains(Long.valueOf(X12.id))) {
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
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (X1 = zg7.s1(i7).X1(Long.valueOf(peer4.user_id))) != null && X1.bot && !hashSet.contains(Long.valueOf(X1.id))) {
                            hashSet.add(Long.valueOf(X1.id));
                            arrayList5.add(X1);
                        }
                    }
                }
                mc9 mc9Var = jm3Var.d;
                if (mc9Var != null) {
                    mc9Var.z0(0);
                }
                jm3Var.O(true);
                return;
            case 12:
                lm3 lm3Var = (lm3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search2 = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList9 = lm3Var.V;
                ArrayList arrayList10 = lm3Var.U;
                ArrayList arrayList11 = lm3Var.T;
                int i10 = lm3Var.Q;
                if (!TextUtils.equals(tL_contacts_search2.q, lm3Var.e0) || TextUtils.isEmpty(lm3Var.e0)) {
                    return;
                }
                lm3Var.a0 = false;
                if (tL_contacts_found3 != null) {
                    pj7.a0(i10).n1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    zg7.s1(i10).i4(tL_contacts_found3.users, false);
                    zg7.s1(i10).b4(tL_contacts_found3.chats, false);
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
                            TLRPC.Chat M02 = zg7.s1(i10).M0(Long.valueOf(peer6.channel_id));
                            if (M02 != null && ne2.V(M02) && !hashSet2.contains(Long.valueOf(M02.id))) {
                                hashSet2.add(Long.valueOf(M02.id));
                                arrayList11.add(M02);
                            }
                            j3 = j5;
                        }
                    }
                }
                long j6 = j3;
                arrayList10.clear();
                String lowerCase = lm3Var.e0.toLowerCase();
                String J3 = ol.J3(lowerCase);
                HashMap hashMap = zg7.s1(i10).O4;
                bg7 bg7Var = hashMap != null ? (bg7) hashMap.get(Long.valueOf(j6)) : null;
                if (bg7Var != null) {
                    ArrayList arrayList13 = bg7Var.b;
                    if (!arrayList13.isEmpty()) {
                        int size5 = arrayList13.size();
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj4 = arrayList13.get(i12);
                            i12++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (ne2.V(chat)) {
                                    TLRPC.Chat M03 = zg7.s1(i10).M0(Long.valueOf(chat.id));
                                    if (ne2.r0(chat) && (M03 == null || ne2.r0(M03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String J32 = ol.J3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || dn9.t(" ", lowerCase, lowerCase2) || J32.startsWith(J3) || J32.contains(" ".concat(J3))) {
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
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (M0 = zg7.s1(i10).M0(Long.valueOf(peer8.channel_id))) != null && ne2.V(M0) && !hashSet2.contains(Long.valueOf(M0.id))) {
                            hashSet2.add(Long.valueOf(M0.id));
                            arrayList9.add(M0);
                        }
                    }
                }
                lm3Var.O(true);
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
                xy4 xy4Var = (xy4) this.b;
                jic jicVar = (jic) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = xy4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    xy4Var.getMessagesController().i4(tL_StarGiftAuctionState.users, false);
                    xy4Var.getMessagesController().b4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        xy4Var.j(tL_StarGiftAuctionState.gift.id, new iv0((Object) xy4Var, (Object) tL_StarGiftAuctionState, (Object) jicVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    xy4Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                jicVar.a(tL_StarGiftAuctionState, tL_error4);
                return;
            case 15:
                a61 a61Var = (a61) this.b;
                e eVar2 = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                a61Var.setLoading(false);
                if (eVar2.getContext() == null || eVar2.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    b41.e0(tL_error5);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = b41.b0(eVar2);
                        i = 2131749267;
                        wt2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            j55.g(eVar2, j2, null);
                            return;
                        }
                        b0 = b41.b0(eVar2);
                        i = 2131749265;
                        wt2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 16:
                String str4 = (String) this.b;
                qic qicVar = (qic) this.c;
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
                qicVar.a(v);
                return;
            case 17:
                c cVar = (c) this.b;
                izc izcVar = (izc) this.c;
                m65 m65Var = (m65) obj;
                String str5 = (String) obj2;
                if (m65Var == null) {
                    c.m("enable backup: didnt get secret phrase: ".concat(str5 == null ? "NULL_ERROR" : str5));
                    izcVar.a(str5 != null ? str5 : "NULL_ERROR");
                    return;
                }
                m65 b3 = m65Var.b();
                ty1 ty1Var = new ty1((Object) b3, (Object) izcVar, (byte) 26);
                c.S("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TL_wallet.getBackupHolderDcs(), new pc((byte) 0), new lv0((Object) cVar, (Object) ty1Var, (Object) b3, (Object) WalletEngine2.secretPhraseToPublicKey(b3), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.n("failed to get public key from secret phrase", e2);
                    ty1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 18:
                c cVar2 = (c) this.b;
                jzc jzcVar = (jzc) this.c;
                m65 m65Var2 = (m65) obj;
                String str6 = (String) obj2;
                if (m65Var2 == null) {
                    c.m("prepare disable backup, cant get secret phrase: ".concat(str6 == null ? "NULL_ERROR" : str6));
                    jzcVar.a(null, str6 != null ? str6 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.S("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(m65Var2, null, new w55(cVar2, jzcVar, (byte) 0));
                return;
            case 19:
                c cVar3 = (c) this.b;
                ty1 ty1Var2 = (ty1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.S("enable backup: server accepted request");
                    cVar3.C0(walletState);
                    ty1Var2.a(null);
                    return;
                }
                c.m("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str7 = tL_error6.text;
                ty1Var2.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 20:
                c65 c65Var = (c65) this.b;
                jic jicVar2 = (jic) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str8 = (String) obj2;
                if (c65Var.a) {
                    return;
                }
                jicVar2.a(wallettransaction, str8);
                return;
            case 21:
                String str9 = (String) this.b;
                gr0 gr0Var = (gr0) this.c;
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
                        ve4.g(e3, true);
                    }
                }
                gr0Var.a(obj3);
                return;
            case 22:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                g85 g85Var = (g85) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str10 = (String) obj2;
                if (str10 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                g85Var.a(str10);
                return;
            case 23:
                ((m65) this.b).close();
                ol.d3(new ph4(this.c, obj, obj2, (byte) 15));
                return;
            case 24:
                ((m65) this.b).close();
                ((y75) this.c).a((o85) obj, (String) obj2);
                return;
            case 25:
                ed5 ed5Var = (ed5) this.b;
                le2 le2Var = (le2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                le2 le2Var2 = ed5Var.P2;
                if (le2Var2 == null || (groupCall = le2Var2.b) == null) {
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
                    ed5Var.P2.a(longValue);
                    TL_phone.inviteConferenceCallParticipant inviteconferencecallparticipant = new TL_phone.inviteConferenceCallParticipant();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    inviteconferencecallparticipant.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = ed5Var.P2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    zg7 s1 = zg7.s1(ed5Var.a);
                    inviteconferencecallparticipant.user_id = s1.q1(s1.X1(l2));
                    inviteconferencecallparticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(ed5Var.a).sendRequest(inviteconferencecallparticipant, new vs0(ed5Var, longValue, hashSet4, atomicInteger, size7, le2Var, str11));
                }
                ed5Var.y0(true);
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
                ed5Var.G1(true, true);
                return;
            case 26:
                ca6 ca6Var = (ca6) this.b;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                ca6Var.c();
                if (tL_error7 == null) {
                    sv7.b(ca6Var.d, ca6Var.b, tL_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    ca6.d().I(R.raw.error, pf6.M0(2131753113, null), pf6.M0(2131753114, null)).j();
                    return;
                } else {
                    ca6.d().g0(tL_error7, false);
                    return;
                }
            case 27:
                b(obj, obj2);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                zg7 zg7Var = (zg7) this.b;
                eq2 eq2Var = (eq2) this.c;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (eq2Var != null) {
                        ol.d3(new wc7(eq2Var, tL_error8, (byte) 9));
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
                zg7Var.X3(updates2, false);
                ol.d3(new le4((Object) zg7Var, (Object) eq2Var, i2, (byte) 10));
                return;
        }
    }

    public /* synthetic */ gg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
