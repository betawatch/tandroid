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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai2 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ai2(c cVar, String str, yvc yvcVar) {
        this.a = (byte) 15;
        this.b = str;
        this.c = yvcVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        mk8 mk8Var = (mk8) this.b;
        TL_phone.getGroupCallStars getgroupcallstars = (TL_phone.getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        xk6 xk6Var = mk8Var.c0;
        int i = mk8Var.R;
        mk8Var.b0 = false;
        TLRPC.InputGroupCall inputGroupCall = mk8Var.S;
        if (inputGroupCall == null || inputGroupCall.id != getgroupcallstars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            ep7.s1(i).k4(groupcallstars.users, false);
            ep7.s1(i).d4(groupcallstars.chats, false);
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
            boolean z2 = (j == mk8Var.U && mk8Var.W == z) ? false : true;
            mk8Var.U = j;
            mk8Var.a0 = groupcallstars.top_donors;
            mk8Var.W = z;
            if (z2) {
                mk8Var.i();
            }
            mk8Var.s();
        }
        if (mk8Var.isAttachedToWindow()) {
            cm.r(xk6Var);
            cm.g3(xk6Var, 5000L);
        }
    }

    private final void c(Object obj, Object obj2) {
        int i;
        ep7 ep7Var = (ep7) this.b;
        es2 es2Var = (es2) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        if (updates == null) {
            if (es2Var != null) {
                cm.f3(new kg7(es2Var, tL_error, (byte) 20));
                return;
            }
            return;
        }
        ArrayList<TLRPC.Update> arrayList = updates.updates;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = 0;
                break;
            }
            TLRPC.Update update = arrayList.get(i2);
            i2++;
            TLRPC.Update update2 = update;
            if (update2 instanceof TL_update.TL_updateNewMessage) {
                TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) update2).message.action;
                if (messageAction instanceof TLRPC.TL_messageActionNoForwardsRequest) {
                    i = 2;
                    break;
                } else if (messageAction instanceof TLRPC.TL_messageActionNoForwardsToggle) {
                    i = 1;
                    break;
                }
            }
        }
        ep7Var.Z3(updates, false);
        cm.f3(new fj4((Object) ep7Var, (Object) es2Var, i, (byte) 10));
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x08f3  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0a18  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0a1e  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0a49  */
    @Override // rvc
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
        d51 b0;
        int i;
        JSONArray jSONArray;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        String str = "";
        long j3 = 0;
        char c = 1;
        ArrayList<TLRPC.Chat> arrayList = null;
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
        int i2 = 0;
        switch (this.a) {
            case 0:
                ki2 ki2Var = (ki2) this.b;
                vh2 vh2Var = (vh2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    cm.f3(new nd2(vh2Var, tL_error, (byte) 11));
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        cm.f3(new nd2(ki2Var, vh2Var, (byte) 12));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                sr7 messagesStorage = ki2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList3 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new dq7(messagesStorage, arrayList3, (byte) 7));
                ki2Var.getMessagesStorage().q1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                ki2Var.getMessagesController().k4(tl_chatThemes.users, false);
                ki2Var.getMessagesController().d4(tl_chatThemes.chats, false);
                ArrayList<TLRPC.ChatTheme> arrayList4 = tl_chatThemes.themes;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    TLRPC.ChatTheme chatTheme = arrayList4.get(i3);
                    i3++;
                    TLRPC.ChatTheme chatTheme2 = chatTheme;
                    if (chatTheme2 instanceof TLRPC.TL_chatThemeUniqueGift) {
                        arrayList2.add((TLRPC.TL_chatThemeUniqueGift) chatTheme2);
                    }
                }
                ArrayList arrayList5 = new ArrayList(arrayList2.size());
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    a54 a54Var = new a54(ki2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList2.get(i4));
                    a54Var.p(0, null);
                    a54Var.p(1, null);
                    a54Var.n(0, null);
                    a54Var.n(1, null);
                    arrayList5.add(a54Var);
                }
                cm.f3(new nm7((Object) ki2Var, (Object) tl_chatThemes, (Object) arrayList5, (Object) arrayList2, (Object) vh2Var, (byte) 24));
                return;
            case 1:
                sd sdVar = (sd) this.b;
                gu guVar = (gu) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        sdVar.a(Boolean.TRUE);
                    }
                    guVar.run();
                    return;
                }
                return;
            case 2:
                zp0 zp0Var = (zp0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str2 = (String) obj2;
                zp0Var.k2.a.setLoading(false);
                if (zp0Var.getContext() != null) {
                    e S = LaunchActivity.S();
                    vd6 vd6Var = LaunchActivity.L1.z0;
                    if (S != null) {
                        if (!bool2.booleanValue()) {
                            if (str2 != null) {
                                zp0Var.dismiss();
                                d51.b0(S).Q(R.raw.error, 36, on6.a0(null, null, 2131743400, str2)).j();
                                return;
                            }
                            return;
                        }
                        zp0Var.dismiss();
                        zw1 ka = zw1.ka(-zp0Var.V1.id);
                        S.presentFragment(ka);
                        S.whenFullyVisible(new n40(ka, tL_starsGiveawayOption, (byte) 14));
                        if (vd6Var != null) {
                            vd6Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((tvc) this.b).a((Boolean) obj, (bl0) obj2, (cl0) this.c);
                return;
            case 4:
                ((zw1) this.b).x9((ug7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 5:
                zw1 zw1Var = (zw1) this.b;
                o oVar = (o) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                zw1Var.a6 = 0;
                if (webpagepreview != null) {
                    zw1Var.getMessagesController().k4(webpagepreview.users, false);
                    zw1Var.getMessagesController().d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage != null) {
                            oVar.a(Boolean.FALSE, null);
                            return;
                        }
                        TLRPC.WebPage webPage = tL_messageMediaWebPage.webpage;
                        if (webPage == null || !"telegram_story".equals(webPage.type)) {
                            oVar.a(Boolean.valueOf(tL_messageMediaWebPage.webpage != null), tL_messageMediaWebPage.webpage);
                            return;
                        }
                        if (tL_messageMediaWebPage.webpage.attributes != null) {
                            for (int i5 = 0; i5 < tL_messageMediaWebPage.webpage.attributes.size(); i5++) {
                                if (tL_messageMediaWebPage.webpage.attributes.get(i5) instanceof TLRPC.TL_webPageAttributeStory) {
                                    tL_webPageAttributeStory = (TLRPC.TL_webPageAttributeStory) tL_messageMediaWebPage.webpage.attributes.get(i5);
                                    if (tL_webPageAttributeStory != null) {
                                        oVar.a(Boolean.FALSE, null);
                                        return;
                                    } else if (tL_webPageAttributeStory.storyItem != null) {
                                        oVar.a(Boolean.TRUE, tL_messageMediaWebPage.webpage);
                                        return;
                                    } else {
                                        zw1Var.getMessagesStorage().a.b(new eq1((Object) zw1Var, (Object) tL_messageMediaWebPage, (Object) tL_webPageAttributeStory, (Object) oVar, (byte) 2));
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
            case 6:
                jw1 jw1Var = (jw1) this.b;
                bf2 bf2Var = (bf2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                zw1 zw1Var2 = jw1Var.a;
                if (tL_channels_channelParticipant != null) {
                    zw1Var2.getMessagesController().k4(tL_channels_channelParticipant.users, false);
                    zw1Var2.getMessagesController().d4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        jw1Var.d(bf2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str3 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                float f = ChatActivityEnterView.j9;
                chatActivityEnterView.C6 = -1;
                if (chatActivityEnterView.D6) {
                    yz1 yz1Var = chatActivityEnterView.I0;
                    Editable text = yz1Var != null ? yz1Var.getText() : null;
                    if (text == null || !str3.equals(text.toString())) {
                        chatActivityEnterView.l(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.l(true);
                        return;
                    }
                    yz1 yz1Var2 = chatActivityEnterView.I0;
                    Editable text2 = yz1Var2.getText();
                    chatActivityEnterView.D0();
                    Layout layout = yz1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z2 = lq2.h(chatActivityEnterView.L0(j6c.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), yz1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = yz1Var2.getScrollY();
                        int max = Math.max(1, (yz1Var2.getHeight() - yz1Var2.getTotalPaddingTop()) - yz1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        et3 et3Var = chatActivityEnterView.B6;
                        float f2 = et3Var.E;
                        z = et3Var.b(((scrollY * 0.9f) - f2) - cm.M(4.0f), xv2.i(max2, 0.9f, width, f2) + cm.M(4.0f), chatActivityEnterView.L0(j6c.Je) | (-16777216), z2);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.I1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.J1 = et3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            yz1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(yz1Var2);
                            }
                            if (z) {
                                chatActivityEnterView.B6.a(j);
                                dd2 H0 = chatActivityEnterView.H0();
                                if (H0 != null) {
                                    if (chatActivityEnterView.N6 == null) {
                                        chatActivityEnterView.N6 = new rs3();
                                    }
                                    if (H0.n == null) {
                                        H0.n = new g21((Object) chatActivityEnterView, (Object) H0, (byte) 20);
                                    }
                                }
                                dd2 H02 = chatActivityEnterView.H0();
                                if (H02 != null) {
                                    H02.invalidate();
                                }
                                et3 et3Var2 = chatActivityEnterView.B6;
                                long j4 = et3Var2.e;
                                chatActivityEnterView.I1 = j4 == 0 ? 0L : j4 + et3Var2.a;
                                et3Var2.H = new ox1(chatActivityEnterView, (byte) 24);
                                yz1Var2.invalidate();
                                cm.g3(new ox1(chatActivityEnterView, (byte) 25), 120 + j);
                            }
                            cm.g3(new ox1(chatActivityEnterView, (byte) 21), Math.max(0L, j - 260));
                            iz1 iz1Var = new iz1(chatActivityEnterView, c == true ? 1 : 0);
                            chatActivityEnterView.F6 = iz1Var;
                            cm.g3(iz1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    yz1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    if (z) {
                    }
                    cm.g3(new ox1(chatActivityEnterView, (byte) 21), Math.max(0L, j - 260));
                    iz1 iz1Var2 = new iz1(chatActivityEnterView, c == true ? 1 : 0);
                    chatActivityEnterView.F6 = iz1Var2;
                    cm.g3(iz1Var2, j + 140);
                    return;
                }
                return;
            case 8:
                d42 d42Var = (d42) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                d42Var.s1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(on6.M0(2131747334, null));
                    c8Var.setSubtext(on6.G((int) l.longValue(), "Stars", new Object[0]));
                    d42Var.p1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(on6.M0(2131747336, null));
                    c8Var.setSubtext(null);
                    d42Var.p1.t(0L);
                    return;
                }
            case 9:
                ((y92) this.b).j0((sw8) ((nw8) this.c), true);
                return;
            case 10:
                tp3 tp3Var = (tp3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList6 = tp3Var.Y;
                ArrayList arrayList7 = tp3Var.X;
                int i6 = tp3Var.T;
                if (!TextUtils.equals(tL_contacts_search.q, tp3Var.k0) || TextUtils.isEmpty(tp3Var.k0)) {
                    return;
                }
                tp3Var.g0 = false;
                if (tL_contacts_found2 != null) {
                    sr7.a0(i6).q1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    ep7.s1(i6).k4(tL_contacts_found2.users, false);
                    ep7.s1(i6).d4(tL_contacts_found2.chats, false);
                    tL_contacts_found = tL_contacts_found2;
                }
                HashSet hashSet = new HashSet();
                arrayList7.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList8 = tL_contacts_found.my_results;
                    int size2 = arrayList8.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        TLRPC.Peer peer = arrayList8.get(i7);
                        i7++;
                        TLRPC.Peer peer2 = peer;
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (X12 = ep7.s1(i6).X1(Long.valueOf(peer2.user_id))) != null && X12.bot && !hashSet.contains(Long.valueOf(X12.id))) {
                            hashSet.add(Long.valueOf(X12.id));
                            arrayList7.add(X12);
                        }
                    }
                }
                arrayList6.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList9 = tL_contacts_found.results;
                    int size3 = arrayList9.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        TLRPC.Peer peer3 = arrayList9.get(i8);
                        i8++;
                        TLRPC.Peer peer4 = peer3;
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (X1 = ep7.s1(i6).X1(Long.valueOf(peer4.user_id))) != null && X1.bot && !hashSet.contains(Long.valueOf(X1.id))) {
                            hashSet.add(Long.valueOf(X1.id));
                            arrayList6.add(X1);
                        }
                    }
                }
                bn9 bn9Var = tp3Var.d;
                if (bn9Var != null) {
                    bn9Var.B0(0);
                }
                tp3Var.O(true);
                return;
            case 11:
                vp3 vp3Var = (vp3) this.b;
                TLRPC.TL_contacts_search tL_contacts_search2 = (TLRPC.TL_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList10 = vp3Var.Y;
                ArrayList arrayList11 = vp3Var.X;
                ArrayList arrayList12 = vp3Var.W;
                int i9 = vp3Var.T;
                if (!TextUtils.equals(tL_contacts_search2.q, vp3Var.h0) || TextUtils.isEmpty(vp3Var.h0)) {
                    return;
                }
                vp3Var.d0 = false;
                if (tL_contacts_found3 != null) {
                    sr7.a0(i9).q1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    ep7.s1(i9).k4(tL_contacts_found3.users, false);
                    ep7.s1(i9).d4(tL_contacts_found3.chats, false);
                } else {
                    tL_contacts_found3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList12.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList13 = tL_contacts_found3.my_results;
                    int size4 = arrayList13.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        TLRPC.Peer peer5 = arrayList13.get(i10);
                        i10++;
                        TLRPC.Peer peer6 = peer5;
                        if (peer6 instanceof TLRPC.TL_peerChannel) {
                            long j5 = j3;
                            TLRPC.Chat M02 = ep7.s1(i9).M0(Long.valueOf(peer6.channel_id));
                            if (M02 != null && dg2.V(M02) && !hashSet2.contains(Long.valueOf(M02.id))) {
                                hashSet2.add(Long.valueOf(M02.id));
                                arrayList12.add(M02);
                            }
                            j3 = j5;
                        }
                    }
                }
                long j6 = j3;
                arrayList11.clear();
                String lowerCase = vp3Var.h0.toLowerCase();
                String L3 = cm.L3(lowerCase);
                HashMap hashMap = ep7.s1(i9).V4;
                fo7 fo7Var = hashMap != null ? (fo7) hashMap.get(Long.valueOf(j6)) : null;
                if (fo7Var != null) {
                    ArrayList arrayList14 = fo7Var.b;
                    if (!arrayList14.isEmpty()) {
                        int size5 = arrayList14.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj4 = arrayList14.get(i11);
                            i11++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (dg2.V(chat)) {
                                    TLRPC.Chat M03 = ep7.s1(i9).M0(Long.valueOf(chat.id));
                                    if (dg2.r0(chat) && (M03 == null || dg2.r0(M03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String L32 = cm.L3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || le9.t(" ", lowerCase, lowerCase2) || L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                            if (!hashSet2.contains(Long.valueOf(chat.id))) {
                                                hashSet2.add(Long.valueOf(chat.id));
                                                arrayList11.add(chat);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList10.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList15 = tL_contacts_found3.results;
                    int size6 = arrayList15.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        TLRPC.Peer peer7 = arrayList15.get(i12);
                        i12++;
                        TLRPC.Peer peer8 = peer7;
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (M0 = ep7.s1(i9).M0(Long.valueOf(peer8.channel_id))) != null && dg2.V(M0) && !hashSet2.contains(Long.valueOf(M0.id))) {
                            hashSet2.add(Long.valueOf(M0.id));
                            arrayList10.add(M0);
                        }
                    }
                }
                vp3Var.O(true);
                return;
            case 12:
                CancellationToken cancellationToken = (CancellationToken) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (cancellationToken.isCancellationRequested()) {
                    return;
                }
                if (auth_authorization == null || tL_error2 != null) {
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error2));
                    return;
                } else {
                    taskCompletionSource.trySetResult(auth_authorization);
                    return;
                }
            case 13:
                i45 i45Var = (i45) this.b;
                rvc rvcVar = (rvc) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = i45Var.e;
                if (tL_StarGiftAuctionState != null) {
                    i45Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    i45Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        i45Var.j(tL_StarGiftAuctionState.gift.id, new hw0((Object) i45Var, (Object) tL_StarGiftAuctionState, (Object) rvcVar, (Object) tL_error3, (byte) 9));
                        return;
                    }
                    i45Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                rvcVar.a(tL_StarGiftAuctionState, tL_error3);
                return;
            case 14:
                f71 f71Var = (f71) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                f71Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error4 != null) {
                    d51.e0(tL_error4);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = d51.b0(eVar);
                        i = 2131749206;
                        xv2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            lc5.g(eVar, j2, null);
                            return;
                        }
                        b0 = d51.b0(eVar);
                        i = 2131749204;
                        xv2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 15:
                String str4 = (String) this.b;
                yvc yvcVar = (yvc) this.c;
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
                yvcVar.a(v);
                return;
            case 16:
                c cVar = (c) this.b;
                ded dedVar = (ded) this.c;
                pd5 pd5Var = (pd5) obj;
                String str5 = (String) obj2;
                if (pd5Var == null) {
                    c.m("enable backup: didnt get secret phrase: ".concat(str5 == null ? "NULL_ERROR" : str5));
                    dedVar.a(str5 != null ? str5 : "NULL_ERROR");
                    return;
                }
                pd5 b = pd5Var.b();
                py1 py1Var = new py1((Object) b, (Object) dedVar, (byte) 27);
                c.S("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TL_wallet.getBackupHolderDcs(), new tc((byte) 0), new kw0((Object) cVar, (Object) py1Var, (Object) b, (Object) WalletEngine2.secretPhraseToPublicKey(b), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.n("failed to get public key from secret phrase", e2);
                    py1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 17:
                c cVar2 = (c) this.b;
                eed eedVar = (eed) this.c;
                pd5 pd5Var2 = (pd5) obj;
                String str6 = (String) obj2;
                if (pd5Var2 == null) {
                    c.m("prepare disable backup, cant get secret phrase: ".concat(str6 == null ? "NULL_ERROR" : str6));
                    eedVar.a(null, str6 != null ? str6 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.S("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(pd5Var2, null, new yc5(cVar2, eedVar, (byte) 0));
                return;
            case 18:
                c cVar3 = (c) this.b;
                py1 py1Var2 = (py1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                if (tL_error5 == null) {
                    c.S("enable backup: server accepted request");
                    cVar3.D0(walletState);
                    py1Var2.a(null);
                    return;
                }
                c.m("enable backup: server rejected request code=" + tL_error5.code + " error=" + tL_error5.text);
                String str7 = tL_error5.text;
                py1Var2.a(str7 != null ? str7 : "NULL_ERROR");
                return;
            case 19:
                fd5 fd5Var = (fd5) this.b;
                rvc rvcVar2 = (rvc) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str8 = (String) obj2;
                if (fd5Var.a) {
                    return;
                }
                rvcVar2.a(wallettransaction, str8);
                return;
            case 20:
                String str9 = (String) this.b;
                is0 is0Var = (is0) this.c;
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
                        pj4.g(e3, true);
                    }
                }
                is0Var.a(obj3);
                return;
            case 21:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                kf5 kf5Var = (kf5) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str10 = (String) obj2;
                if (str10 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                kf5Var.a(str10);
                return;
            case 22:
                ((pd5) this.b).close();
                cm.f3(new dn4(this.c, obj, obj2, (byte) 13));
                return;
            case 23:
                ((pd5) this.b).close();
                ((bf5) this.c).a((sf5) obj, (String) obj2);
                return;
            case 24:
                rk5 rk5Var = (rk5) this.b;
                bg2 bg2Var = (bg2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                bg2 bg2Var2 = rk5Var.S2;
                if (bg2Var2 == null || (groupCall = bg2Var2.b) == null) {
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
                    rk5Var.S2.a(longValue);
                    TL_phone.inviteConferenceCallParticipant inviteconferencecallparticipant = new TL_phone.inviteConferenceCallParticipant();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    inviteconferencecallparticipant.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = rk5Var.S2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    ep7 s1 = ep7.s1(rk5Var.a);
                    inviteconferencecallparticipant.user_id = s1.q1(s1.X1(l2));
                    inviteconferencecallparticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(rk5Var.a).sendRequest(inviteconferencecallparticipant, new ut0(rk5Var, longValue, hashSet4, atomicInteger, size7, bg2Var, str11));
                }
                rk5Var.x0(true);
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
                rk5Var.G1(true, true);
                return;
            case 25:
                bi6 bi6Var = (bi6) this.b;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                bi6Var.c();
                if (tL_error6 == null) {
                    e58.b(bi6Var.d, bi6Var.b, tL_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error6.text)) {
                    bi6.d().I(R.raw.error, on6.M0(2131753115, null), on6.M0(2131753116, null)).j();
                    return;
                } else {
                    bi6.d().g0(tL_error6, false);
                    return;
                }
            case 26:
                b(obj, obj2);
                return;
            case 27:
                ep7 ep7Var = (ep7) this.b;
                rvc rvcVar3 = (rvc) this.c;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                Object obj5 = (TLRPC.TL_error) obj2;
                if (messages_chats == null) {
                    rvcVar3.a(null, obj5);
                    return;
                }
                ArrayList arrayList16 = new ArrayList(messages_chats.chats.size());
                ep7Var.d4(messages_chats.chats, true);
                ArrayList<TLRPC.Chat> arrayList17 = messages_chats.chats;
                int size8 = arrayList17.size();
                while (i2 < size8) {
                    TLRPC.Chat chat2 = arrayList17.get(i2);
                    i2++;
                    TLRPC.Chat chat3 = chat2;
                    if (chat3.creator && !dg2.p0(chat3) && !dg2.Y(chat3)) {
                        arrayList16.add(chat3);
                    }
                }
                rvcVar3.a(arrayList16, null);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                ep7 ep7Var2 = (ep7) this.b;
                di2 di2Var = (di2) this.c;
                TLRPC.messages_Chats messages_chats2 = (TLRPC.messages_Chats) obj;
                if (messages_chats2 != null) {
                    ep7Var2.d4(messages_chats2.chats, false);
                    arrayList = messages_chats2.chats;
                    ep7Var2.N4 = arrayList;
                }
                di2Var.a(arrayList);
                return;
        }
    }

    public /* synthetic */ ai2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
