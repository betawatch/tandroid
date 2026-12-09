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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg2 implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pg2(c cVar, String str, glc glcVar) {
        this.a = (byte) 16;
        this.b = str;
        this.c = glcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        wc8 wc8Var = (wc8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        ue6 ue6Var = wc8Var.W;
        int i = wc8Var.O;
        wc8Var.V = false;
        TLRPC.InputGroupCall inputGroupCall = wc8Var.P;
        if (inputGroupCall == null || inputGroupCall.id != getgroupcallstars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            xi7.s1(i).k4(groupcallstars.users, false);
            xi7.s1(i).d4(groupcallstars.chats, false);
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
            boolean z2 = (j == wc8Var.R && wc8Var.T == z) ? false : true;
            wc8Var.R = j;
            wc8Var.U = groupcallstars.top_donors;
            wc8Var.T = z;
            if (z2) {
                wc8Var.i();
            }
            wc8Var.s();
        }
        if (wc8Var.isAttachedToWindow()) {
            bm.r(ue6Var);
            bm.g3(ue6Var, 5000L);
        }
    }

    private final void c(Object obj, Object obj2) {
        xi7 xi7Var = (xi7) this.b;
        zkc zkcVar = (zkc) this.c;
        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (messages_chats == null) {
            zkcVar.a(null, tL_error);
            return;
        }
        ArrayList arrayList = new ArrayList(messages_chats.chats.size());
        xi7Var.d4(messages_chats.chats, true);
        ArrayList<TLRPC.Chat> arrayList2 = messages_chats.chats;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            TLRPC.Chat chat = arrayList2.get(i);
            i++;
            TLRPC.Chat chat2 = chat;
            if (chat2.creator && !we2.p0(chat2) && !we2.Y(chat2)) {
                arrayList.add(chat2);
            }
        }
        zkcVar.a(arrayList, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09c4  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0a01  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0a07  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a32  */
    @Override // zkc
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
        byte b = 13;
        String str = "";
        byte b2 = 12;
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
                zg2 zg2Var = (zg2) this.b;
                kg2 kg2Var = (kg2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    bm.f3(new dc2(kg2Var, tL_error, b2));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        bm.f3(new dc2(zg2Var, kg2Var, b));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                ml7 messagesStorage = zg2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new le7(messagesStorage, arrayList2, (byte) 29));
                zg2Var.getMessagesStorage().o1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                zg2Var.getMessagesController().k4(tl_chatThemes.users, false);
                zg2Var.getMessagesController().d4(tl_chatThemes.chats, false);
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
                    r14 r14Var = new r14(zg2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    r14Var.p(0, null);
                    r14Var.p(1, null);
                    r14Var.n(0, null);
                    r14Var.n(1, null);
                    arrayList4.add(r14Var);
                }
                bm.f3(new ig7((Object) zg2Var, (Object) tl_chatThemes, (Object) arrayList4, (Object) arrayList, (Object) kg2Var, (byte) 24));
                return;
            case 1:
                rd rdVar = (rd) this.b;
                du duVar = (du) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        rdVar.a(Boolean.TRUE);
                    }
                    duVar.run();
                    return;
                }
                return;
            case 2:
                ip0 ip0Var = (ip0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                ip0Var.h2.a.setLoading(false);
                if (ip0Var.getContext() != null) {
                    e S = LaunchActivity.S();
                    s76 s76Var = LaunchActivity.H1.w0;
                    if (S != null) {
                        if (!bool2.booleanValue()) {
                            if (str2 != null) {
                                ip0Var.dismiss();
                                m41.b0(S).Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, str2)).j();
                                return;
                            }
                            return;
                        }
                        ip0Var.dismiss();
                        kw1 ga = kw1.ga(-ip0Var.S1.id);
                        S.presentFragment(ga);
                        S.whenFullyVisible(new f40(ga, tL_starsGiveawayOption, b));
                        if (s76Var != null) {
                            s76Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((blc) this.b).a((Boolean) obj, (pk0) obj2, (qk0) this.c);
                return;
            case 4:
                pm1 pm1Var = (pm1) this.b;
                e eVar = (e) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (updates != null) {
                    xi7.s1(pm1Var.H).Z3(updates, false);
                }
                if (tL_error2 != null) {
                    bm.f3(new hk1(eVar, tL_error2, (byte) 4));
                    return;
                }
                return;
            case 5:
                ((kw1) this.b).t9((pa7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 6:
                kw1 kw1Var = (kw1) this.b;
                p pVar = (p) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                kw1Var.X5 = 0;
                if (webpagepreview != null) {
                    kw1Var.getMessagesController().k4(webpagepreview.users, false);
                    kw1Var.getMessagesController().d4(webpagepreview.chats, false);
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
                                        kw1Var.getMessagesStorage().a.b(new np1(kw1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
                uv1 uv1Var = (uv1) this.b;
                vd2 vd2Var = (vd2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                kw1 kw1Var2 = uv1Var.a;
                if (tL_channels_channelParticipant != null) {
                    kw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                    kw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        uv1Var.d(vd2Var, channelParticipant);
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
                    ez1 ez1Var = chatActivityEnterView.F0;
                    Editable text = ez1Var != null ? ez1Var.getText() : null;
                    if (text == null || !str3.equals(text.toString())) {
                        chatActivityEnterView.k(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.k(true);
                        return;
                    }
                    ez1 ez1Var2 = chatActivityEnterView.F0;
                    Editable text2 = ez1Var2.getText();
                    chatActivityEnterView.B0();
                    Layout layout = ez1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z2 = vo2.h(chatActivityEnterView.I0(nwb.d6)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), ez1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = ez1Var2.getScrollY();
                        int max = Math.max(1, (ez1Var2.getHeight() - ez1Var2.getTotalPaddingTop()) - ez1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        bq3 bq3Var = chatActivityEnterView.y6;
                        float f = bq3Var.E;
                        z = bq3Var.b(((scrollY * 0.9f) - f) - bm.M(4.0f), lu2.g(max2, 0.9f, width, f) + bm.M(4.0f), chatActivityEnterView.I0(nwb.Pe) | (-16777216), z2);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.F1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.G1 = bq3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            ez1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(ez1Var2);
                            }
                            byte b3 = 20;
                            if (z) {
                                chatActivityEnterView.y6.a(j);
                                yb2 F0 = chatActivityEnterView.F0();
                                if (F0 != null) {
                                    if (chatActivityEnterView.K6 == null) {
                                        chatActivityEnterView.K6 = new pp3();
                                    }
                                    if (F0.n == null) {
                                        F0.n = new q11(chatActivityEnterView, F0, b3);
                                    }
                                }
                                yb2 F02 = chatActivityEnterView.F0();
                                if (F02 != null) {
                                    F02.invalidate();
                                }
                                bq3 bq3Var2 = chatActivityEnterView.y6;
                                long j4 = bq3Var2.e;
                                chatActivityEnterView.F1 = j4 == 0 ? 0L : j4 + bq3Var2.a;
                                bq3Var2.H = new xw1(chatActivityEnterView, (byte) 23);
                                ez1Var2.invalidate();
                                bm.g3(new xw1(chatActivityEnterView, (byte) 24), 120 + j);
                            }
                            bm.g3(new xw1(chatActivityEnterView, b3), Math.max(0L, j - 260));
                            py1 py1Var = new py1(chatActivityEnterView, c == true ? 1 : 0);
                            chatActivityEnterView.C6 = py1Var;
                            bm.g3(py1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    ez1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    byte b32 = 20;
                    if (z) {
                    }
                    bm.g3(new xw1(chatActivityEnterView, b32), Math.max(0L, j - 260));
                    py1 py1Var2 = new py1(chatActivityEnterView, c == true ? 1 : 0);
                    chatActivityEnterView.C6 = py1Var2;
                    bm.g3(py1Var2, j + 140);
                    return;
                }
                return;
            case 9:
                f32 f32Var = (f32) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                f32Var.p1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(kh6.M0(2131747394, null));
                    c8Var.setSubtext(kh6.G((int) l.longValue(), "Stars", new Object[0]));
                    f32Var.m1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(kh6.M0(2131747396, null));
                    c8Var.setSubtext(null);
                    f32Var.m1.t(0L);
                    return;
                }
            case 10:
                ((x82) this.b).j0((fp8) ((ap8) this.c), true);
                return;
            case 11:
                tm3 tm3Var = (tm3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList5 = tm3Var.V;
                ArrayList arrayList6 = tm3Var.U;
                int i7 = tm3Var.Q;
                if (!TextUtils.equals(tL_contacts_search.q, tm3Var.h0) || TextUtils.isEmpty(tm3Var.h0)) {
                    return;
                }
                tm3Var.d0 = false;
                if (tL_contacts_found2 != null) {
                    ml7.a0(i7).o1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    xi7.s1(i7).k4(tL_contacts_found2.users, false);
                    xi7.s1(i7).d4(tL_contacts_found2.chats, false);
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
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (X12 = xi7.s1(i7).X1(Long.valueOf(peer2.user_id))) != null && X12.bot && !hashSet.contains(Long.valueOf(X12.id))) {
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
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (X1 = xi7.s1(i7).X1(Long.valueOf(peer4.user_id))) != null && X1.bot && !hashSet.contains(Long.valueOf(X1.id))) {
                            hashSet.add(Long.valueOf(X1.id));
                            arrayList5.add(X1);
                        }
                    }
                }
                hf9 hf9Var = tm3Var.d;
                if (hf9Var != null) {
                    hf9Var.z0(0);
                }
                tm3Var.O(true);
                return;
            case 12:
                vm3 vm3Var = (vm3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search2 = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList9 = vm3Var.V;
                ArrayList arrayList10 = vm3Var.U;
                ArrayList arrayList11 = vm3Var.T;
                int i10 = vm3Var.Q;
                if (!TextUtils.equals(tL_contacts_search2.q, vm3Var.e0) || TextUtils.isEmpty(vm3Var.e0)) {
                    return;
                }
                vm3Var.a0 = false;
                if (tL_contacts_found3 != null) {
                    ml7.a0(i10).o1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    xi7.s1(i10).k4(tL_contacts_found3.users, false);
                    xi7.s1(i10).d4(tL_contacts_found3.chats, false);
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
                            TLRPC.Chat M02 = xi7.s1(i10).M0(Long.valueOf(peer6.channel_id));
                            if (M02 != null && we2.V(M02) && !hashSet2.contains(Long.valueOf(M02.id))) {
                                hashSet2.add(Long.valueOf(M02.id));
                                arrayList11.add(M02);
                            }
                            j3 = j5;
                        }
                    }
                }
                long j6 = j3;
                arrayList10.clear();
                String lowerCase = vm3Var.e0.toLowerCase();
                String L3 = bm.L3(lowerCase);
                HashMap hashMap = xi7.s1(i10).S4;
                zh7 zh7Var = hashMap != null ? (zh7) hashMap.get(Long.valueOf(j6)) : null;
                if (zh7Var != null) {
                    ArrayList arrayList13 = zh7Var.b;
                    if (!arrayList13.isEmpty()) {
                        int size5 = arrayList13.size();
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj4 = arrayList13.get(i12);
                            i12++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (we2.V(chat)) {
                                    TLRPC.Chat M03 = xi7.s1(i10).M0(Long.valueOf(chat.id));
                                    if (we2.r0(chat) && (M03 == null || we2.r0(M03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String L32 = bm.L3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || op9.t(" ", lowerCase, lowerCase2) || L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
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
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (M0 = xi7.s1(i10).M0(Long.valueOf(peer8.channel_id))) != null && we2.V(M0) && !hashSet2.contains(Long.valueOf(M0.id))) {
                            hashSet2.add(Long.valueOf(M0.id));
                            arrayList9.add(M0);
                        }
                    }
                }
                vm3Var.O(true);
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
                qz4 qz4Var = (qz4) this.b;
                zkc zkcVar = (zkc) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = qz4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    qz4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    qz4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        qz4Var.j(tL_StarGiftAuctionState.gift.id, new tv0((Object) qz4Var, (Object) tL_StarGiftAuctionState, (Object) zkcVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    qz4Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                zkcVar.a(tL_StarGiftAuctionState, tL_error4);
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
                        i = 2131749259;
                        lu2.u(null, i, b0, R.raw.error, 36);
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
                        i = 2131749257;
                        lu2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 16:
                String str4 = (String) this.b;
                glc glcVar = (glc) this.c;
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
                glcVar.a(v);
                return;
            case 17:
                c cVar = (c) this.b;
                x1d x1dVar = (x1d) this.c;
                h85 h85Var = (h85) obj;
                String str5 = (String) obj2;
                if (h85Var == null) {
                    c.m("enable backup: didnt get secret phrase: ".concat(str5 == null ? "NULL_ERROR" : str5));
                    x1dVar.a(str5 != null ? str5 : "NULL_ERROR");
                    return;
                }
                h85 b4 = h85Var.b();
                xx1 xx1Var = new xx1((Object) b4, (Object) x1dVar, (byte) 27);
                c.S("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TL_wallet.getBackupHolderDcs(), new tc((byte) 0), new wv0((Object) cVar, (Object) xx1Var, (Object) b4, (Object) WalletEngine2.secretPhraseToPublicKey(b4), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.n("failed to get public key from secret phrase", e2);
                    xx1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 18:
                c cVar2 = (c) this.b;
                y1d y1dVar = (y1d) this.c;
                h85 h85Var2 = (h85) obj;
                String str6 = (String) obj2;
                if (h85Var2 == null) {
                    c.m("prepare disable backup, cant get secret phrase: ".concat(str6 == null ? "NULL_ERROR" : str6));
                    y1dVar.a(null, str6 != null ? str6 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.S("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(h85Var2, null, new q75(cVar2, y1dVar, (byte) 0));
                return;
            case 19:
                c cVar3 = (c) this.b;
                xx1 xx1Var2 = (xx1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.S("enable backup: server accepted request");
                    cVar3.C0(walletState);
                    xx1Var2.a(null);
                    return;
                }
                c.m("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str7 = tL_error6.text;
                xx1Var2.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 20:
                x75 x75Var = (x75) this.b;
                zkc zkcVar2 = (zkc) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str8 = (String) obj2;
                if (x75Var.a) {
                    return;
                }
                zkcVar2.a(wallettransaction, str8);
                return;
            case 21:
                String str9 = (String) this.b;
                rr0 rr0Var = (rr0) this.c;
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
                        mf4.g(e3, true);
                    }
                }
                rr0Var.a(obj3);
                return;
            case 22:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                aa5 aa5Var = (aa5) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str10 = (String) obj2;
                if (str10 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                aa5Var.a(str10);
                return;
            case 23:
                ((h85) this.b).close();
                bm.f3(new ii4(this.c, obj, obj2, (byte) 14));
                return;
            case 24:
                ((h85) this.b).close();
                ((s95) this.c).a((ia5) obj, (String) obj2);
                return;
            case 25:
                xe5 xe5Var = (xe5) this.b;
                ue2 ue2Var = (ue2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                ue2 ue2Var2 = xe5Var.P2;
                if (ue2Var2 == null || (groupCall = ue2Var2.b) == null) {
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
                    xi7 s1 = xi7.s1(xe5Var.a);
                    inviteconferencecallparticipant.user_id = s1.q1(s1.X1(l2));
                    inviteconferencecallparticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(xe5Var.a).sendRequest(inviteconferencecallparticipant, new gt0(xe5Var, longValue, hashSet4, atomicInteger, size7, ue2Var, str11));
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
                xb6 xb6Var = (xb6) this.b;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                xb6Var.c();
                if (tL_error7 == null) {
                    ny7.b(xb6Var.d, xb6Var.b, tL_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    xb6.d().I(R.raw.error, kh6.M0(2131753114, null), kh6.M0(2131753115, null)).j();
                    return;
                } else {
                    xb6.d().g0(tL_error7, false);
                    return;
                }
            case 27:
                b(obj, obj2);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                xi7 xi7Var = (xi7) this.b;
                oq2 oq2Var = (oq2) this.c;
                TLRPC.Updates updates2 = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj2;
                if (updates2 == null) {
                    if (oq2Var != null) {
                        bm.f3(new le7(oq2Var, tL_error8, b2));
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
                xi7Var.Z3(updates2, false);
                bm.f3(new cf4((Object) xi7Var, (Object) oq2Var, i2, (byte) 10));
                return;
        }
    }

    public /* synthetic */ pg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
