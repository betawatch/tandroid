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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class og2 implements qkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ og2(c cVar, String str, xkc xkcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = xkcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        nc8 nc8Var = (nc8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        se6 se6Var = nc8Var.W;
        int i = nc8Var.O;
        nc8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = nc8Var.P;
        if (inputGroupCall == null || inputGroupCall.id != getgroupcallstars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            li7.s1(i).k4(groupcallstars.users, false);
            li7.s1(i).d4(groupcallstars.chats, false);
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
            boolean z2 = (j == nc8Var.R && nc8Var.T == z) ? false : true;
            nc8Var.R = j;
            nc8Var.U = groupcallstars.top_donors;
            nc8Var.T = z;
            if (z2) {
                nc8Var.i();
            }
            nc8Var.s();
        }
        if (nc8Var.isAttachedToWindow()) {
            am.r(se6Var);
            am.g3(se6Var, 5000L);
        }
    }

    private final void c(Object obj, Object obj2) {
        li7 li7Var = (li7) this.b;
        qkc qkcVar = (qkc) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats == null) {
            qkcVar.a(null, tL_error);
            return;
        }
        ArrayList arrayList = new ArrayList(messages_chats.chats.size());
        li7Var.d4(messages_chats.chats, true);
        ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLRPC.Chat chat = arrayList2.get(i);
            i++;
            TLRPC.Chat chat2 = chat;
            if (chat2.creator && !ve2.p0(chat2) && !ve2.Y(chat2)) {
                arrayList.add(chat2);
            }
        }
        qkcVar.a(arrayList, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09ff  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a30  */
    @Override // qkc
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
        m41 b0;
        int i;
        JSONArray jSONArray;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        String str = "";
        byte b = 12;
        byte b2 = 13;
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
                yg2 yg2Var = (yg2) this.b;
                jg2 jg2Var = (jg2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    am.f3(new bc2(jg2Var, tL_error, b));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        am.f3(new bc2(yg2Var, jg2Var, b2));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                zk7 messagesStorage = yg2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new zd7(messagesStorage, arrayList2, (byte) 29));
                yg2Var.getMessagesStorage().o1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                yg2Var.getMessagesController().k4(tl_chatThemes.users, false);
                yg2Var.getMessagesController().d4(tl_chatThemes.chats, false);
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
                    p14 p14Var = new p14(yg2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    p14Var.p(0, null);
                    p14Var.p(1, null);
                    p14Var.n(0, null);
                    p14Var.n(1, null);
                    arrayList4.add(p14Var);
                }
                am.f3(new vf7((Object) yg2Var, (Object) tl_chatThemes, (Object) arrayList4, (Object) arrayList, (Object) jg2Var, (byte) 24));
                return;
            case 1:
                qd qdVar = (qd) this.b;
                du duVar = (du) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        qdVar.a(Boolean.TRUE);
                    }
                    duVar.run();
                    return;
                }
                return;
            case 2:
                jp0 jp0Var = (jp0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                jp0Var.h2.a.setLoading(false);
                if (jp0Var.getContext() != null) {
                    e S = LaunchActivity.S();
                    o76 o76Var = LaunchActivity.I1.w0;
                    if (S != null) {
                        if (!bool2.booleanValue()) {
                            if (str2 != null) {
                                jp0Var.dismiss();
                                m41.b0(S).Q(R.raw.error, 36, jh6.a0(null, null, 2131743452, str2)).j();
                                return;
                            }
                            return;
                        }
                        jp0Var.dismiss();
                        hw1 ha = hw1.ha(-jp0Var.S1.id);
                        S.presentFragment(ha);
                        S.whenFullyVisible(new d40(ha, tL_starsGiveawayOption, b2));
                        if (o76Var != null) {
                            o76Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((skc) this.b).a((Boolean) obj, (qk0) obj2, (rk0) this.c);
                return;
            case 4:
                mm1 mm1Var = (mm1) this.b;
                e eVar = (e) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    li7.s1(mm1Var.H).Z3(updates, false);
                }
                if (tL_error2 != null) {
                    am.f3(new ek1(eVar, tL_error2, (byte) 4));
                    return;
                }
                return;
            case 5:
                ((hw1) this.b).u9((ca7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 6:
                hw1 hw1Var = (hw1) this.b;
                p pVar = (p) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                hw1Var.X5 = 0;
                if (webpagepreview != null) {
                    hw1Var.getMessagesController().k4(webpagepreview.users, false);
                    hw1Var.getMessagesController().d4(webpagepreview.chats, false);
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
                                        hw1Var.getMessagesStorage().a.b(new lp1(hw1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
                rv1 rv1Var = (rv1) this.b;
                td2 td2Var = (td2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                hw1 hw1Var2 = rv1Var.a;
                if (tL_channels_channelParticipant != null) {
                    hw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                    hw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        rv1Var.d(td2Var, channelParticipant);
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
                        boolean z2 = vo2.h(chatActivityEnterView.I0(jwb.d6)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), az1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = az1Var2.getScrollY();
                        int max = Math.max(1, (az1Var2.getHeight() - az1Var2.getTotalPaddingTop()) - az1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        aq3 aq3Var = chatActivityEnterView.y6;
                        float f = aq3Var.E;
                        z = aq3Var.b(((scrollY * 0.9f) - f) - am.M(4.0f), ku2.g(max2, 0.9f, width, f) + am.M(4.0f), chatActivityEnterView.I0(jwb.Pe) | (-16777216), z2);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.F1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.G1 = aq3.J;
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
                                wb2 F0 = chatActivityEnterView.F0();
                                if (F0 != null) {
                                    if (chatActivityEnterView.K6 == null) {
                                        chatActivityEnterView.K6 = new op3();
                                    }
                                    if (F0.n == null) {
                                        F0.n = new q11(chatActivityEnterView, F0, b3);
                                    }
                                }
                                wb2 F02 = chatActivityEnterView.F0();
                                if (F02 != null) {
                                    F02.invalidate();
                                }
                                aq3 aq3Var2 = chatActivityEnterView.y6;
                                long j4 = aq3Var2.e;
                                chatActivityEnterView.F1 = j4 == 0 ? 0L : j4 + aq3Var2.a;
                                aq3Var2.H = new uw1(chatActivityEnterView, (byte) 23);
                                az1Var2.invalidate();
                                am.g3(new uw1(chatActivityEnterView, (byte) 24), 120 + j);
                            }
                            am.g3(new uw1(chatActivityEnterView, b3), Math.max(0L, j - 260));
                            ly1 ly1Var = new ly1(chatActivityEnterView, c == true ? 1 : 0);
                            chatActivityEnterView.C6 = ly1Var;
                            am.g3(ly1Var, j + 140);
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
                    am.g3(new uw1(chatActivityEnterView, b32), Math.max(0L, j - 260));
                    ly1 ly1Var2 = new ly1(chatActivityEnterView, c == true ? 1 : 0);
                    chatActivityEnterView.C6 = ly1Var2;
                    am.g3(ly1Var2, j + 140);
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
                    c8Var.setText(jh6.M0(2131747386, null));
                    c8Var.setSubtext(jh6.G((int) l.longValue(), "Stars", new Object[0]));
                    b32Var.m1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(jh6.M0(2131747388, null));
                    c8Var.setSubtext(null);
                    b32Var.m1.t(0L);
                    return;
                }
            case 10:
                ((v82) this.b).j0((vo8) ((qo8) this.c), true);
                return;
            case 11:
                sm3 sm3Var = (sm3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList5 = sm3Var.V;
                ArrayList arrayList6 = sm3Var.U;
                int i7 = sm3Var.Q;
                if (!TextUtils.equals(tL_contacts_search.q, sm3Var.h0) || TextUtils.isEmpty(sm3Var.h0)) {
                    return;
                }
                sm3Var.d0 = false;
                if (tL_contacts_found2 != null) {
                    zk7.a0(i7).o1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    li7.s1(i7).k4(tL_contacts_found2.users, false);
                    li7.s1(i7).d4(tL_contacts_found2.chats, false);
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
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (X12 = li7.s1(i7).X1(Long.valueOf(peer2.user_id))) != null && X12.bot && !hashSet.contains(Long.valueOf(X12.id))) {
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
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (X1 = li7.s1(i7).X1(Long.valueOf(peer4.user_id))) != null && X1.bot && !hashSet.contains(Long.valueOf(X1.id))) {
                            hashSet.add(Long.valueOf(X1.id));
                            arrayList5.add(X1);
                        }
                    }
                }
                ye9 ye9Var = sm3Var.d;
                if (ye9Var != null) {
                    ye9Var.z0(0);
                }
                sm3Var.O(true);
                return;
            case 12:
                um3 um3Var = (um3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search2 = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList9 = um3Var.V;
                ArrayList arrayList10 = um3Var.U;
                ArrayList arrayList11 = um3Var.T;
                int i10 = um3Var.Q;
                if (!TextUtils.equals(tL_contacts_search2.q, um3Var.e0) || TextUtils.isEmpty(um3Var.e0)) {
                    return;
                }
                um3Var.a0 = false;
                if (tL_contacts_found3 != null) {
                    zk7.a0(i10).o1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    li7.s1(i10).k4(tL_contacts_found3.users, false);
                    li7.s1(i10).d4(tL_contacts_found3.chats, false);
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
                            TLRPC.Chat M02 = li7.s1(i10).M0(Long.valueOf(peer6.channel_id));
                            if (M02 != null && ve2.V(M02) && !hashSet2.contains(Long.valueOf(M02.id))) {
                                hashSet2.add(Long.valueOf(M02.id));
                                arrayList11.add(M02);
                            }
                            j3 = j5;
                        }
                    }
                }
                long j6 = j3;
                arrayList10.clear();
                String lowerCase = um3Var.e0.toLowerCase();
                String L3 = am.L3(lowerCase);
                HashMap hashMap = li7.s1(i10).S4;
                lh7 lh7Var = hashMap != null ? (lh7) hashMap.get(Long.valueOf(j6)) : null;
                if (lh7Var != null) {
                    ArrayList arrayList13 = lh7Var.b;
                    if (!arrayList13.isEmpty()) {
                        int size5 = arrayList13.size();
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj4 = arrayList13.get(i12);
                            i12++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (ve2.V(chat)) {
                                    TLRPC.Chat M03 = li7.s1(i10).M0(Long.valueOf(chat.id));
                                    if (ve2.r0(chat) && (M03 == null || ve2.r0(M03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String L32 = am.L3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || gp9.t(" ", lowerCase, lowerCase2) || L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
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
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (M0 = li7.s1(i10).M0(Long.valueOf(peer8.channel_id))) != null && ve2.V(M0) && !hashSet2.contains(Long.valueOf(M0.id))) {
                            hashSet2.add(Long.valueOf(M0.id));
                            arrayList9.add(M0);
                        }
                    }
                }
                um3Var.O(true);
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
                oz4 oz4Var = (oz4) this.b;
                qkc qkcVar = (qkc) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = oz4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    oz4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    oz4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        oz4Var.j(tL_StarGiftAuctionState.gift.id, new tv0((Object) oz4Var, (Object) tL_StarGiftAuctionState, (Object) qkcVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    oz4Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                qkcVar.a(tL_StarGiftAuctionState, tL_error4);
                return;
            case 15:
                l61 l61Var = (l61) this.b;
                e eVar2 = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                l61Var.setLoading(false);
                if (eVar2.getContext() == null || eVar2.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    m41.e0(tL_error5);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = m41.b0(eVar2);
                        i = 2131749251;
                        ku2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            c75.g(eVar2, j2, null);
                            return;
                        }
                        b0 = m41.b0(eVar2);
                        i = 2131749249;
                        ku2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 16:
                String str4 = (String) this.b;
                xkc xkcVar = (xkc) this.c;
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
                xkcVar.a(v);
                return;
            case 17:
                c cVar = (c) this.b;
                o1d o1dVar = (o1d) this.c;
                g85 g85Var = (g85) obj;
                String str5 = (String) obj2;
                if (g85Var == null) {
                    c.m("enable backup: didnt get secret phrase: ".concat(str5 == null ? "NULL_ERROR" : str5));
                    o1dVar.a(str5 != null ? str5 : "NULL_ERROR");
                    return;
                }
                g85 b4 = g85Var.b();
                tx1 tx1Var = new tx1((Object) b4, (Object) o1dVar, (byte) 27);
                c.S("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TL_wallet.getBackupHolderDcs(), new sc((byte) 0), new wv0((Object) cVar, (Object) tx1Var, (Object) b4, (Object) WalletEngine2.secretPhraseToPublicKey(b4), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.n("failed to get public key from secret phrase", e2);
                    tx1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 18:
                c cVar2 = (c) this.b;
                p1d p1dVar = (p1d) this.c;
                g85 g85Var2 = (g85) obj;
                String str6 = (String) obj2;
                if (g85Var2 == null) {
                    c.m("prepare disable backup, cant get secret phrase: ".concat(str6 == null ? "NULL_ERROR" : str6));
                    p1dVar.a(null, str6 != null ? str6 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.S("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(g85Var2, null, new p75(cVar2, p1dVar, (byte) 0));
                return;
            case 19:
                c cVar3 = (c) this.b;
                tx1 tx1Var2 = (tx1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.S("enable backup: server accepted request");
                    cVar3.C0(walletState);
                    tx1Var2.a(null);
                    return;
                }
                c.m("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str7 = tL_error6.text;
                tx1Var2.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 20:
                w75 w75Var = (w75) this.b;
                qkc qkcVar2 = (qkc) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str8 = (String) obj2;
                if (w75Var.a) {
                    return;
                }
                qkcVar2.a(wallettransaction, str8);
                return;
            case 21:
                String str9 = (String) this.b;
                sr0 sr0Var = (sr0) this.c;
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
                        lf4.g(e3, true);
                    }
                }
                sr0Var.a(obj3);
                return;
            case 22:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                z95 z95Var = (z95) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str10 = (String) obj2;
                if (str10 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                z95Var.a(str10);
                return;
            case 23:
                ((g85) this.b).close();
                am.f3(new qi4((og2) this.c, (TL_wallet.inputTonConnectOauthSession) obj, (String) obj2, b2));
                return;
            case 24:
                ((g85) this.b).close();
                ((r95) this.c).a((ha5) obj, (String) obj2);
                return;
            case 25:
                xe5 xe5Var = (xe5) this.b;
                te2 te2Var = (te2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                te2 te2Var2 = xe5Var.P2;
                if (te2Var2 == null || (groupCall = te2Var2.b) == null) {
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
                    xe5Var.P2.a(longValue);
                    TL_phone.inviteConferenceCallParticipant inviteconferencecallparticipant = new TL_phone.inviteConferenceCallParticipant();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    inviteconferencecallparticipant.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = xe5Var.P2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    li7 s1 = li7.s1(xe5Var.a);
                    inviteconferencecallparticipant.user_id = s1.q1(s1.X1(l2));
                    inviteconferencecallparticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(inviteconferencecallparticipant, new gt0(xe5Var, longValue, hashSet4, atomicInteger, size7, te2Var, str11));
                }
                xe5Var.y0(true);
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
                xe5Var.G1(true, true);
                return;
            case 26:
                wb6 wb6Var = (wb6) this.b;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                wb6Var.c();
                if (tL_error7 == null) {
                    ay7.b(wb6Var.d, wb6Var.b, tL_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    wb6.d().I(R.raw.error, jh6.M0(2131753115, null), jh6.M0(2131753116, null)).j();
                    return;
                } else {
                    wb6.d().g0(tL_error7, false);
                    return;
                }
            case 27:
                b(obj, obj2);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                li7 li7Var = (li7) this.b;
                nq2 nq2Var = (nq2) this.c;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (nq2Var != null) {
                        am.f3(new zd7(nq2Var, tL_error8, b));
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
                li7Var.Z3(updates2, false);
                am.f3(new bf4((Object) li7Var, (Object) nq2Var, i2, (byte) 10));
                return;
        }
    }

    public /* synthetic */ og2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
