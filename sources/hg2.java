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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg2 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hg2(c cVar, String str, qic qicVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = qicVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        ba8 ba8Var = (ba8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        ad6 ad6Var = ba8Var.W;
        int i = ba8Var.O;
        ba8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = ba8Var.P;
        if (inputGroupCall == null || inputGroupCall.id != getgroupcallstars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            ah7.s1(i).k4(groupcallstars.users, false);
            ah7.s1(i).d4(groupcallstars.chats, false);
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
            pl.r(ad6Var);
            pl.f3(ad6Var, 5000L);
        }
    }

    private final void c(Object obj, Object obj2) {
        ah7 ah7Var = (ah7) this.b;
        jic jicVar = (jic) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats == null) {
            jicVar.a(null, tL_error);
            return;
        }
        ArrayList arrayList = new ArrayList(messages_chats.chats.size());
        ah7Var.d4(messages_chats.chats, true);
        ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLRPC.Chat chat = arrayList2.get(i);
            i++;
            TLRPC.Chat chat2 = chat;
            if (chat2.creator && !oe2.p0(chat2) && !oe2.Y(chat2)) {
                arrayList.add(chat2);
            }
        }
        jicVar.a(arrayList, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x08e6  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09c3  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0a00  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a31  */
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
        c41 b0;
        int i;
        JSONArray jSONArray;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        byte b = 12;
        byte b2 = 23;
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
                rg2 rg2Var = (rg2) this.b;
                cg2 cg2Var = (cg2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    pl.e3(new yb2(cg2Var, tL_error, (byte) 11));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        pl.e3(new yb2(rg2Var, cg2Var, b));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                pj7 messagesStorage = rg2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new hd7(messagesStorage, arrayList2, b2));
                rg2Var.getMessagesStorage().o1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                rg2Var.getMessagesController().k4(tl_chatThemes.users, false);
                rg2Var.getMessagesController().d4(tl_chatThemes.chats, false);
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
                    i14 i14Var = new i14(rg2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    i14Var.p(0, null);
                    i14Var.p(1, null);
                    i14Var.n(0, null);
                    i14Var.n(1, null);
                    arrayList4.add(i14Var);
                }
                pl.e3(new pe7((Object) rg2Var, (Object) tl_chatThemes, (Object) arrayList4, (Object) arrayList, (Object) cg2Var, (byte) 24));
                return;
            case 1:
                tt ttVar = (tt) this.b;
                st stVar = (st) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        ttVar.a(Boolean.TRUE);
                    }
                    stVar.run();
                    return;
                }
                return;
            case 2:
                yo0 yo0Var = (yo0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                yo0Var.h2.a.setLoading(false);
                if (yo0Var.getContext() != null) {
                    e S = LaunchActivity.S();
                    w56 w56Var = LaunchActivity.H1.w0;
                    if (S != null) {
                        if (!bool2.booleanValue()) {
                            if (str2 != null) {
                                yo0Var.dismiss();
                                c41.b0(S).Q(R.raw.error, 36, qf6.a0(null, null, 2131743517, str2)).j();
                                return;
                            }
                            return;
                        }
                        yo0Var.dismiss();
                        cw1 ga = cw1.ga(-yo0Var.S1.id);
                        S.presentFragment(ga);
                        S.whenFullyVisible(new x30(ga, tL_starsGiveawayOption, b));
                        if (w56Var != null) {
                            w56Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((lic) this.b).a((Boolean) obj, (fk0) obj2, (gk0) this.c);
                return;
            case 4:
                fm1 fm1Var = (fm1) this.b;
                e eVar = (e) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    ah7.s1(fm1Var.I).Z3(updates, false);
                }
                if (tL_error2 != null) {
                    pl.e3(new lk1(eVar, tL_error2, (byte) 3));
                    return;
                }
                return;
            case 5:
                ((cw1) this.b).t9((u87) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 6:
                cw1 cw1Var = (cw1) this.b;
                p pVar = (p) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                cw1Var.X5 = 0;
                if (webpagepreview != null) {
                    cw1Var.getMessagesController().k4(webpagepreview.users, false);
                    cw1Var.getMessagesController().d4(webpagepreview.chats, false);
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
                                        cw1Var.getMessagesStorage().a.b(new ep1(cw1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
                mv1 mv1Var = (mv1) this.b;
                md2 md2Var = (md2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                cw1 cw1Var2 = mv1Var.a;
                if (tL_channels_channelParticipant != null) {
                    cw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                    cw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        mv1Var.e(md2Var, channelParticipant);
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
                    wy1 wy1Var = chatActivityEnterView.F0;
                    Editable text = wy1Var != null ? wy1Var.getText() : null;
                    if (text == null || !str3.equals(text.toString())) {
                        chatActivityEnterView.k(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.k(true);
                        return;
                    }
                    wy1 wy1Var2 = chatActivityEnterView.F0;
                    Editable text2 = wy1Var2.getText();
                    chatActivityEnterView.B0();
                    Layout layout = wy1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z2 = mo2.h(chatActivityEnterView.I0(wtb.d6)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), wy1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = wy1Var2.getScrollY();
                        int max = Math.max(1, (wy1Var2.getHeight() - wy1Var2.getTotalPaddingTop()) - wy1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        tp3 tp3Var = chatActivityEnterView.A6;
                        float f = tp3Var.E;
                        z = tp3Var.b(((scrollY * 0.9f) - f) - pl.M(4.0f), zt2.h(max2, 0.9f, width, f) + pl.M(4.0f), chatActivityEnterView.I0(wtb.Pe) | (-16777216), z2);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.F1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.G1 = tp3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            wy1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(wy1Var2);
                            }
                            byte b3 = 20;
                            if (z) {
                                chatActivityEnterView.A6.a(j);
                                pb2 F0 = chatActivityEnterView.F0();
                                if (F0 != null) {
                                    if (chatActivityEnterView.M6 == null) {
                                        chatActivityEnterView.M6 = new hp3();
                                    }
                                    if (F0.n == null) {
                                        F0.n = new g11(chatActivityEnterView, F0, b3);
                                    }
                                }
                                pb2 F02 = chatActivityEnterView.F0();
                                if (F02 != null) {
                                    F02.invalidate();
                                }
                                tp3 tp3Var2 = chatActivityEnterView.A6;
                                long j4 = tp3Var2.e;
                                chatActivityEnterView.F1 = j4 == 0 ? 0L : j4 + tp3Var2.a;
                                tp3Var2.H = new pw1(chatActivityEnterView, b2);
                                wy1Var2.invalidate();
                                pl.f3(new pw1(chatActivityEnterView, (byte) 24), 120 + j);
                            }
                            pl.f3(new pw1(chatActivityEnterView, b3), Math.max(0L, j - 260));
                            gy1 gy1Var = new gy1(chatActivityEnterView, c == true ? 1 : 0);
                            chatActivityEnterView.E6 = gy1Var;
                            pl.f3(gy1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    wy1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    byte b32 = 20;
                    if (z) {
                    }
                    pl.f3(new pw1(chatActivityEnterView, b32), Math.max(0L, j - 260));
                    gy1 gy1Var2 = new gy1(chatActivityEnterView, c == true ? 1 : 0);
                    chatActivityEnterView.E6 = gy1Var2;
                    pl.f3(gy1Var2, j + 140);
                    return;
                }
                return;
            case 9:
                x22 x22Var = (x22) this.b;
                a8 a8Var = (a8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                x22Var.p1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    a8Var.setText(qf6.M0(2131747442, null));
                    a8Var.setSubtext(qf6.G((int) l.longValue(), "Stars", new Object[0]));
                    x22Var.m1.t(l.longValue());
                    return;
                } else {
                    a8Var.setText(qf6.M0(2131747444, null));
                    a8Var.setSubtext(null);
                    x22Var.m1.t(0L);
                    return;
                }
            case 10:
                ((p82) this.b).j0((km8) ((fm8) this.c), true);
                return;
            case 11:
                km3 km3Var = (km3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList5 = km3Var.V;
                ArrayList arrayList6 = km3Var.U;
                int i7 = km3Var.Q;
                if (!TextUtils.equals(tL_contacts_search.q, km3Var.h0) || TextUtils.isEmpty(km3Var.h0)) {
                    return;
                }
                km3Var.d0 = false;
                if (tL_contacts_found2 != null) {
                    pj7.a0(i7).o1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    ah7.s1(i7).k4(tL_contacts_found2.users, false);
                    ah7.s1(i7).d4(tL_contacts_found2.chats, false);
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
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (X12 = ah7.s1(i7).X1(Long.valueOf(peer2.user_id))) != null && X12.bot && !hashSet.contains(Long.valueOf(X12.id))) {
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
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (X1 = ah7.s1(i7).X1(Long.valueOf(peer4.user_id))) != null && X1.bot && !hashSet.contains(Long.valueOf(X1.id))) {
                            hashSet.add(Long.valueOf(X1.id));
                            arrayList5.add(X1);
                        }
                    }
                }
                mc9 mc9Var = km3Var.d;
                if (mc9Var != null) {
                    mc9Var.z0(0);
                }
                km3Var.O(true);
                return;
            case 12:
                mm3 mm3Var = (mm3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search2 = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList9 = mm3Var.V;
                ArrayList arrayList10 = mm3Var.U;
                ArrayList arrayList11 = mm3Var.T;
                int i10 = mm3Var.Q;
                if (!TextUtils.equals(tL_contacts_search2.q, mm3Var.e0) || TextUtils.isEmpty(mm3Var.e0)) {
                    return;
                }
                mm3Var.a0 = false;
                if (tL_contacts_found3 != null) {
                    pj7.a0(i10).o1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    ah7.s1(i10).k4(tL_contacts_found3.users, false);
                    ah7.s1(i10).d4(tL_contacts_found3.chats, false);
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
                            TLRPC.Chat M02 = ah7.s1(i10).M0(Long.valueOf(peer6.channel_id));
                            if (M02 != null && oe2.V(M02) && !hashSet2.contains(Long.valueOf(M02.id))) {
                                hashSet2.add(Long.valueOf(M02.id));
                                arrayList11.add(M02);
                            }
                            j3 = j5;
                        }
                    }
                }
                long j6 = j3;
                arrayList10.clear();
                String lowerCase = mm3Var.e0.toLowerCase();
                String K3 = pl.K3(lowerCase);
                HashMap hashMap = ah7.s1(i10).Q4;
                cg7 cg7Var = hashMap != null ? (cg7) hashMap.get(Long.valueOf(j6)) : null;
                if (cg7Var != null) {
                    ArrayList arrayList13 = cg7Var.b;
                    if (!arrayList13.isEmpty()) {
                        int size5 = arrayList13.size();
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj4 = arrayList13.get(i12);
                            i12++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (oe2.V(chat)) {
                                    TLRPC.Chat M03 = ah7.s1(i10).M0(Long.valueOf(chat.id));
                                    if (oe2.r0(chat) && (M03 == null || oe2.r0(M03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String K32 = pl.K3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || ep9.s(" ", lowerCase, lowerCase2) || K32.startsWith(K3) || K32.contains(" ".concat(K3))) {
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
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (M0 = ah7.s1(i10).M0(Long.valueOf(peer8.channel_id))) != null && oe2.V(M0) && !hashSet2.contains(Long.valueOf(M0.id))) {
                            hashSet2.add(Long.valueOf(M0.id));
                            arrayList9.add(M0);
                        }
                    }
                }
                mm3Var.O(true);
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
                yy4 yy4Var = (yy4) this.b;
                jic jicVar = (jic) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = yy4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    yy4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    yy4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        yy4Var.j(tL_StarGiftAuctionState.gift.id, new jv0((Object) yy4Var, (Object) tL_StarGiftAuctionState, (Object) jicVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    yy4Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                jicVar.a(tL_StarGiftAuctionState, tL_error4);
                return;
            case 15:
                b61 b61Var = (b61) this.b;
                e eVar2 = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                b61Var.setLoading(false);
                if (eVar2.getContext() == null || eVar2.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    c41.e0(tL_error5);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = c41.b0(eVar2);
                        i = 2131749267;
                        zt2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            k55.g(eVar2, j2, null);
                            return;
                        }
                        b0 = c41.b0(eVar2);
                        i = 2131749265;
                        zt2.v(null, i, b0, R.raw.error, 36);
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
                n65 n65Var = (n65) obj;
                String str5 = (String) obj2;
                if (n65Var == null) {
                    c.m("enable backup: didnt get secret phrase: ".concat(str5 == null ? "NULL_ERROR" : str5));
                    izcVar.a(str5 != null ? str5 : "NULL_ERROR");
                    return;
                }
                n65 b4 = n65Var.b();
                uy1 uy1Var = new uy1((Object) b4, (Object) izcVar, (byte) 26);
                c.S("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TL_wallet.getBackupHolderDcs(), new qc((byte) 0), new mv0((Object) cVar, (Object) uy1Var, (Object) b4, (Object) WalletEngine2.secretPhraseToPublicKey(b4), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.n("failed to get public key from secret phrase", e2);
                    uy1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 18:
                c cVar2 = (c) this.b;
                jzc jzcVar = (jzc) this.c;
                n65 n65Var2 = (n65) obj;
                String str6 = (String) obj2;
                if (n65Var2 == null) {
                    c.m("prepare disable backup, cant get secret phrase: ".concat(str6 == null ? "NULL_ERROR" : str6));
                    jzcVar.a(null, str6 != null ? str6 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.S("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(n65Var2, null, new x55(cVar2, jzcVar, (byte) 0));
                return;
            case 19:
                c cVar3 = (c) this.b;
                uy1 uy1Var2 = (uy1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.S("enable backup: server accepted request");
                    cVar3.C0(walletState);
                    uy1Var2.a(null);
                    return;
                }
                c.m("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str7 = tL_error6.text;
                uy1Var2.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 20:
                d65 d65Var = (d65) this.b;
                jic jicVar2 = (jic) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str8 = (String) obj2;
                if (d65Var.a) {
                    return;
                }
                jicVar2.a(wallettransaction, str8);
                return;
            case 21:
                String str9 = (String) this.b;
                hr0 hr0Var = (hr0) this.c;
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
                hr0Var.a(obj3);
                return;
            case 22:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                h85 h85Var = (h85) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str10 = (String) obj2;
                if (str10 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                h85Var.a(str10);
                return;
            case 23:
                ((n65) this.b).close();
                pl.e3(new ph4(this.c, obj, obj2, (byte) 15));
                return;
            case 24:
                ((n65) this.b).close();
                ((z75) this.c).a((p85) obj, (String) obj2);
                return;
            case 25:
                fd5 fd5Var = (fd5) this.b;
                me2 me2Var = (me2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                me2 me2Var2 = fd5Var.P2;
                if (me2Var2 == null || (groupCall = me2Var2.b) == null) {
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
                    fd5Var.P2.a(longValue);
                    TL_phone.inviteConferenceCallParticipant inviteconferencecallparticipant = new TL_phone.inviteConferenceCallParticipant();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    inviteconferencecallparticipant.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = fd5Var.P2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    ah7 s1 = ah7.s1(fd5Var.a);
                    inviteconferencecallparticipant.user_id = s1.q1(s1.X1(l2));
                    inviteconferencecallparticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(fd5Var.a).sendRequest(inviteconferencecallparticipant, new ws0(fd5Var, longValue, hashSet4, atomicInteger, size7, me2Var, str11));
                }
                fd5Var.y0(true);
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
                fd5Var.G1(true, true);
                return;
            case 26:
                da6 da6Var = (da6) this.b;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                da6Var.c();
                if (tL_error7 == null) {
                    sv7.b(da6Var.d, da6Var.b, tL_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    da6.d().I(R.raw.error, qf6.M0(2131753113, null), qf6.M0(2131753114, null)).j();
                    return;
                } else {
                    da6.d().g0(tL_error7, false);
                    return;
                }
            case 27:
                b(obj, obj2);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                ah7 ah7Var = (ah7) this.b;
                fq2 fq2Var = (fq2) this.c;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (fq2Var != null) {
                        pl.e3(new hd7(fq2Var, tL_error8, (byte) 7));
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
                ah7Var.Z3(updates2, false);
                pl.e3(new le4((Object) ah7Var, (Object) fq2Var, i2, (byte) 10));
                return;
        }
    }

    public /* synthetic */ hg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
