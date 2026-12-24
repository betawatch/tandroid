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
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStars;
import org.telegram.tlgen.TLMethod_phone_inviteConferenceCallParticipant;
import org.telegram.tlgen.TLMethod_wallet_getBackupHolderDcs;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ej2 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ej2(c cVar, String str, kyc kycVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = kycVar;
    }

    private final void b(Object obj, Object obj2) {
        kj6 kj6Var = (kj6) this.b;
        TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.c;
        TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        kj6Var.c();
        if (tL_error == null) {
            t68.b(kj6Var.d, kj6Var.b, tLMethod_messages_requestUrlAuth, urlAuthResult, null, null, null, false, null);
        } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
            kj6.d().I(R.raw.error, xo6.M0(2131753083, null), xo6.M0(2131753084, null)).j();
        } else {
            kj6.d().g0(tL_error, false);
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        yl8 yl8Var = (yl8) this.b;
        TLMethod_phone_getGroupCallStars tLMethod_phone_getGroupCallStars = (TLMethod_phone_getGroupCallStars) this.c;
        TL_phone.groupCallStars groupcallstars = (TL_phone.groupCallStars) obj;
        hm6 hm6Var = yl8Var.c0;
        int i = yl8Var.R;
        yl8Var.b0 = false;
        TLRPC.InputGroupCall inputGroupCall = yl8Var.S;
        if (inputGroupCall == null || inputGroupCall.id != tLMethod_phone_getGroupCallStars.call.id) {
            return;
        }
        if (groupcallstars != null) {
            pq7.v1(i).o4(groupcallstars.users, false);
            pq7.v1(i).h4(groupcallstars.chats, false);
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
            boolean z2 = (j == yl8Var.U && yl8Var.W == z) ? false : true;
            yl8Var.U = j;
            yl8Var.a0 = groupcallstars.top_donors;
            yl8Var.W = z;
            if (z2) {
                yl8Var.i();
            }
            yl8Var.s();
        }
        if (yl8Var.isAttachedToWindow()) {
            cn.r(hm6Var);
            cn.h3(hm6Var, 5000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x088a  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x09b0  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x09db  */
    @Override // dyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        TLRPC.User a2;
        TLRPC.User a22;
        TLRPC.Chat N0;
        long j2;
        d61 b0;
        int i;
        JSONArray jSONArray;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        byte b = 9;
        String str = "";
        byte b2 = 15;
        long j3 = 0;
        r12 = null;
        r12 = null;
        r12 = null;
        r12 = null;
        r12 = null;
        r12 = null;
        r12 = null;
        Object obj3 = null;
        r12 = null;
        r12 = null;
        Object v = null;
        TLRPC.TL_contacts_found tL_contacts_found = null;
        boolean z2 = true;
        z2 = true;
        int i2 = 0;
        switch (this.a) {
            case 0:
                oj2 oj2Var = (oj2) this.b;
                yi2 yi2Var = (yi2) this.c;
                TL_account.ChatThemes chatThemes = (TL_account.ChatThemes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    cn.g3(new ke2(yi2Var, tL_error, (byte) 12));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(chatThemes instanceof TL_account.Tl_chatThemes)) {
                    if (chatThemes instanceof TL_account.TL_chatThemesNotModified) {
                        cn.g3(new ke2(oj2Var, yi2Var, (byte) 13));
                        return;
                    }
                    return;
                }
                TL_account.Tl_chatThemes tl_chatThemes = (TL_account.Tl_chatThemes) chatThemes;
                et7 messagesStorage = oj2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = tl_chatThemes.themes;
                messagesStorage.getClass();
                messagesStorage.J(new ar7(messagesStorage, arrayList2, b));
                oj2Var.getMessagesStorage().q1(tl_chatThemes.users, tl_chatThemes.chats, true, true);
                oj2Var.getMessagesController().o4(tl_chatThemes.users, false);
                oj2Var.getMessagesController().h4(tl_chatThemes.chats, false);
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
                    h64 h64Var = new h64(oj2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    h64Var.q(0, null);
                    h64Var.q(1, null);
                    h64Var.o(0, null);
                    h64Var.o(1, null);
                    arrayList4.add(h64Var);
                }
                cn.g3(new fo7((Object) oj2Var, (Object) tl_chatThemes, (Object) arrayList4, (Object) arrayList, (Object) yi2Var, (byte) 24));
                return;
            case 1:
                qc qcVar = (qc) this.b;
                x0 x0Var = (x0) this.c;
                TL_agent.settings settingsVar = (TL_agent.settings) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (settingsVar != null) {
                    qcVar.a(settingsVar);
                } else {
                    qcVar.getClass();
                }
                x0Var.a(tL_error2);
                return;
            case 2:
                fd fdVar = (fd) this.b;
                String str2 = (String) this.c;
                TL_agent.TL_models tL_models = (TL_agent.TL_models) obj;
                bd bdVar = fdVar.H;
                ArrayList arrayList5 = fdVar.Q;
                ArrayList arrayList6 = fdVar.J;
                if (TextUtils.equals(str2, fdVar.K)) {
                    fdVar.O = -1;
                    fdVar.N = false;
                    if (tL_models != null) {
                        arrayList6.addAll(tL_models.models);
                        String str3 = tL_models.next_offset;
                        fdVar.L = str3;
                        if (!TextUtils.isEmpty(str3) && !tL_models.models.isEmpty()) {
                            z2 = false;
                        }
                        fdVar.M = z2;
                        if (TextUtils.isEmpty(str2)) {
                            arrayList5.clear();
                            arrayList5.addAll(arrayList6);
                            fdVar.R = fdVar.L;
                            fdVar.S = fdVar.M;
                        }
                    } else {
                        fdVar.M = true;
                    }
                    bdVar.c();
                    cn.g3(new b1(bdVar, b));
                    return;
                }
                return;
            case 3:
                se seVar = (se) this.b;
                gv gvVar = (gv) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        seVar.a(Boolean.TRUE);
                    }
                    gvVar.run();
                    return;
                }
                return;
            case 4:
                zq0 zq0Var = (zq0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str4 = (String) obj2;
                zq0Var.k2.a.setLoading(false);
                if (zq0Var.getContext() != null) {
                    e T = LaunchActivity.T();
                    df6 df6Var = LaunchActivity.O1.z0;
                    if (T != null) {
                        if (!bool2.booleanValue()) {
                            if (str4 != null) {
                                zq0Var.dismiss();
                                d61.b0(T).Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, str4)).j();
                                return;
                            }
                            return;
                        }
                        zq0Var.dismiss();
                        yx1 na = yx1.na(-zq0Var.V1.id);
                        T.presentFragment(na);
                        T.whenFullyVisible(new a30(na, tL_starsGiveawayOption, b2));
                        if (df6Var != null) {
                            df6Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((fyc) this.b).a((Boolean) obj, (bm0) obj2, (cm0) this.c);
                return;
            case 6:
                ((yx1) this.b).A9((fi7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 7:
                yx1 yx1Var = (yx1) this.b;
                o oVar = (o) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                yx1Var.b6 = 0;
                if (webpagepreview != null) {
                    yx1Var.getMessagesController().o4(webpagepreview.users, false);
                    yx1Var.getMessagesController().h4(webpagepreview.chats, false);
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
                                        yx1Var.getMessagesStorage().a.b(new dr1(yx1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, oVar, (byte) 2));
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
            case 8:
                ix1 ix1Var = (ix1) this.b;
                eg2 eg2Var = (eg2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                yx1 yx1Var2 = ix1Var.a;
                if (tL_channels_channelParticipant != null) {
                    yx1Var2.getMessagesController().o4(tL_channels_channelParticipant.users, false);
                    yx1Var2.getMessagesController().h4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        ix1Var.d(eg2Var, channelParticipant);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str5 = (String) this.c;
                CharSequence charSequence = (CharSequence) obj;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.C6 = -1;
                if (chatActivityEnterView.D6) {
                    w02 w02Var = chatActivityEnterView.I0;
                    Editable text = w02Var != null ? w02Var.getText() : null;
                    if (text == null || !str5.equals(text.toString())) {
                        chatActivityEnterView.m(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.m(true);
                        return;
                    }
                    w02 w02Var2 = chatActivityEnterView.I0;
                    Editable text2 = w02Var2.getText();
                    chatActivityEnterView.E0();
                    Layout layout = w02Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z3 = or2.h(chatActivityEnterView.M0(l8c.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), w02Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = w02Var2.getScrollY();
                        int max = Math.max(1, (w02Var2.getHeight() - w02Var2.getTotalPaddingTop()) - w02Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        lu3 lu3Var = chatActivityEnterView.B6;
                        float f2 = lu3Var.E;
                        z = lu3Var.b(((scrollY * 0.9f) - f2) - cn.M(4.0f), ax2.i(max2, 0.9f, width, f2) + cn.M(4.0f), chatActivityEnterView.M0(l8c.Je) | (-16777216), z3);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.I1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.J1 = lu3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            w02Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(w02Var2);
                            }
                            if (z) {
                                chatActivityEnterView.B6.a(j);
                                ee2 I0 = chatActivityEnterView.I0();
                                if (I0 != null) {
                                    if (chatActivityEnterView.N6 == null) {
                                        chatActivityEnterView.N6 = new yt3();
                                    }
                                    if (I0.n == null) {
                                        I0.n = new g31((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                    }
                                }
                                ee2 I02 = chatActivityEnterView.I0();
                                if (I02 != null) {
                                    I02.invalidate();
                                }
                                lu3 lu3Var2 = chatActivityEnterView.B6;
                                long j4 = lu3Var2.e;
                                chatActivityEnterView.I1 = j4 == 0 ? 0L : j4 + lu3Var2.a;
                                lu3Var2.H = new my1(chatActivityEnterView, (byte) 26);
                                w02Var2.invalidate();
                                cn.h3(new my1(chatActivityEnterView, (byte) 27), 120 + j);
                            }
                            cn.h3(new my1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                            g02 g02Var = new g02(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                            chatActivityEnterView.F6 = g02Var;
                            cn.h3(g02Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    w02Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    if (z) {
                    }
                    cn.h3(new my1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                    g02 g02Var2 = new g02(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                    chatActivityEnterView.F6 = g02Var2;
                    cn.h3(g02Var2, j + 140);
                    return;
                }
                return;
            case 10:
                a52 a52Var = (a52) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                a52Var.s1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(xo6.M0(2131747290, null));
                    c8Var.setSubtext(xo6.G((int) l.longValue(), "Stars", new Object[0]));
                    a52Var.p1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(xo6.M0(2131747292, null));
                    c8Var.setSubtext(null);
                    a52Var.p1.t(0L);
                    return;
                }
            case 11:
                ((va2) this.b).j0((fy8) ((ay8) this.c), true);
                return;
            case 12:
                yq3 yq3Var = (yq3) this.b;
                TLMethod_contacts_search tLMethod_contacts_search = (TLMethod_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList7 = yq3Var.Y;
                ArrayList arrayList8 = yq3Var.X;
                int i6 = yq3Var.T;
                if (!TextUtils.equals(tLMethod_contacts_search.q, yq3Var.k0) || TextUtils.isEmpty(yq3Var.k0)) {
                    return;
                }
                yq3Var.g0 = false;
                if (tL_contacts_found2 != null) {
                    et7.a0(i6).q1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    pq7.v1(i6).o4(tL_contacts_found2.users, false);
                    pq7.v1(i6).h4(tL_contacts_found2.chats, false);
                    tL_contacts_found = tL_contacts_found2;
                }
                HashSet hashSet = new HashSet();
                arrayList8.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList9 = tL_contacts_found.my_results;
                    int size2 = arrayList9.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        TLRPC.Peer peer = arrayList9.get(i7);
                        i7++;
                        TLRPC.Peer peer2 = peer;
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (a22 = pq7.v1(i6).a2(Long.valueOf(peer2.user_id))) != null && a22.bot && !hashSet.contains(Long.valueOf(a22.id))) {
                            hashSet.add(Long.valueOf(a22.id));
                            arrayList8.add(a22);
                        }
                    }
                }
                arrayList7.clear();
                if (tL_contacts_found != null) {
                    ArrayList<TLRPC.Peer> arrayList10 = tL_contacts_found.results;
                    int size3 = arrayList10.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        TLRPC.Peer peer3 = arrayList10.get(i8);
                        i8++;
                        TLRPC.Peer peer4 = peer3;
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (a2 = pq7.v1(i6).a2(Long.valueOf(peer4.user_id))) != null && a2.bot && !hashSet.contains(Long.valueOf(a2.id))) {
                            hashSet.add(Long.valueOf(a2.id));
                            arrayList7.add(a2);
                        }
                    }
                }
                uo9 uo9Var = yq3Var.d;
                if (uo9Var != null) {
                    uo9Var.B0(0);
                }
                yq3Var.O(true);
                return;
            case 13:
                ar3 ar3Var = (ar3) this.b;
                TLMethod_contacts_search tLMethod_contacts_search2 = (TLMethod_contacts_search) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList11 = ar3Var.Y;
                ArrayList arrayList12 = ar3Var.X;
                ArrayList arrayList13 = ar3Var.W;
                int i9 = ar3Var.T;
                if (!TextUtils.equals(tLMethod_contacts_search2.q, ar3Var.h0) || TextUtils.isEmpty(ar3Var.h0)) {
                    return;
                }
                ar3Var.d0 = false;
                if (tL_contacts_found3 != null) {
                    et7.a0(i9).q1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    pq7.v1(i9).o4(tL_contacts_found3.users, false);
                    pq7.v1(i9).h4(tL_contacts_found3.chats, false);
                } else {
                    tL_contacts_found3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList13.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList14 = tL_contacts_found3.my_results;
                    int size4 = arrayList14.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        TLRPC.Peer peer5 = arrayList14.get(i10);
                        i10++;
                        TLRPC.Peer peer6 = peer5;
                        if (peer6 instanceof TLRPC.TL_peerChannel) {
                            long j5 = j3;
                            TLRPC.Chat N02 = pq7.v1(i9).N0(Long.valueOf(peer6.channel_id));
                            if (N02 != null && hh2.V(N02) && !hashSet2.contains(Long.valueOf(N02.id))) {
                                hashSet2.add(Long.valueOf(N02.id));
                                arrayList13.add(N02);
                            }
                            j3 = j5;
                        }
                    }
                }
                long j6 = j3;
                arrayList12.clear();
                String lowerCase = ar3Var.h0.toLowerCase();
                String M3 = cn.M3(lowerCase);
                HashMap hashMap = pq7.v1(i9).W4;
                qp7 qp7Var = hashMap != null ? (qp7) hashMap.get(Long.valueOf(j6)) : null;
                if (qp7Var != null) {
                    ArrayList arrayList15 = qp7Var.b;
                    if (!arrayList15.isEmpty()) {
                        int size5 = arrayList15.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj4 = arrayList15.get(i11);
                            i11++;
                            TLObject tLObject = (TLObject) obj4;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (hh2.V(chat)) {
                                    TLRPC.Chat N03 = pq7.v1(i9).N0(Long.valueOf(chat.id));
                                    if (hh2.r0(chat) && (N03 == null || hh2.r0(N03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String M32 = cn.M3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || dg9.t(" ", lowerCase, lowerCase2) || M32.startsWith(M3) || M32.contains(" ".concat(M3))) {
                                            if (!hashSet2.contains(Long.valueOf(chat.id))) {
                                                hashSet2.add(Long.valueOf(chat.id));
                                                arrayList12.add(chat);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList11.clear();
                if (tL_contacts_found3 != null) {
                    ArrayList<TLRPC.Peer> arrayList16 = tL_contacts_found3.results;
                    int size6 = arrayList16.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        TLRPC.Peer peer7 = arrayList16.get(i12);
                        i12++;
                        TLRPC.Peer peer8 = peer7;
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (N0 = pq7.v1(i9).N0(Long.valueOf(peer8.channel_id))) != null && hh2.V(N0) && !hashSet2.contains(Long.valueOf(N0.id))) {
                            hashSet2.add(Long.valueOf(N0.id));
                            arrayList11.add(N0);
                        }
                    }
                }
                ar3Var.O(true);
                return;
            case 14:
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
            case 15:
                m55 m55Var = (m55) this.b;
                dyc dycVar = (dyc) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = m55Var.e;
                if (tL_StarGiftAuctionState != null) {
                    m55Var.getMessagesController().o4(tL_StarGiftAuctionState.users, false);
                    m55Var.getMessagesController().h4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        m55Var.j(tL_StarGiftAuctionState.gift.id, new gx0((Object) m55Var, (Object) tL_StarGiftAuctionState, (Object) dycVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    m55Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                dycVar.a(tL_StarGiftAuctionState, tL_error4);
                return;
            case 16:
                f81 f81Var = (f81) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                f81Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    d61.e0(tL_error5);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = d61.b0(eVar);
                        i = 2131749160;
                        ax2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            ud5.g(eVar, j2, null);
                            return;
                        }
                        b0 = d61.b0(eVar);
                        i = 2131749158;
                        ax2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 17:
                String str6 = (String) this.b;
                kyc kycVar = (kyc) this.c;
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
                        c.p("failed to get public key of " + str6, e);
                    }
                }
                kycVar.a(v);
                return;
            case 18:
                c cVar = (c) this.b;
                qgd qgdVar = (qgd) this.c;
                ye5 ye5Var = (ye5) obj;
                String str7 = (String) obj2;
                if (ye5Var == null) {
                    c.o("enable backup: didnt get secret phrase: ".concat(str7 == null ? "NULL_ERROR" : str7));
                    qgdVar.a(str7 != null ? str7 : "NULL_ERROR");
                    return;
                }
                ye5 b3 = ye5Var.b();
                ww1 ww1Var = new ww1(b3, qgdVar, (byte) 29);
                c.V("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new TLMethod_wallet_getBackupHolderDcs(), new oc((byte) 0), new jx0((Object) cVar, (Object) ww1Var, (Object) b3, (Object) WalletEngine2.secretPhraseToPublicKey(b3), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.p("failed to get public key from secret phrase", e2);
                    ww1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 19:
                c cVar2 = (c) this.b;
                rgd rgdVar = (rgd) this.c;
                ye5 ye5Var2 = (ye5) obj;
                String str8 = (String) obj2;
                if (ye5Var2 == null) {
                    c.o("prepare disable backup, cant get secret phrase: ".concat(str8 == null ? "NULL_ERROR" : str8));
                    rgdVar.a(null, str8 != null ? str8 : "NULL_ERROR");
                    return;
                }
                TL_update.TL_updateWalletGaslessInfo tL_updateWalletGaslessInfo = cVar2.f;
                if (tL_updateWalletGaslessInfo != null && tL_updateWalletGaslessInfo.available) {
                    TextUtils.isEmpty(tL_updateWalletGaslessInfo.relayer_address);
                }
                c.V("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(ye5Var2, null, new he5(cVar2, rgdVar, (byte) 0));
                return;
            case 20:
                c cVar3 = (c) this.b;
                ww1 ww1Var2 = (ww1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.V("enable backup: server accepted request");
                    cVar3.G0(walletState);
                    ww1Var2.a(null);
                    return;
                }
                c.o("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str9 = tL_error6.text;
                ww1Var2.a(str9 != null ? str9 : "NULL_ERROR");
                return;
            case 21:
                oe5 oe5Var = (oe5) this.b;
                dyc dycVar2 = (dyc) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (oe5Var.a) {
                    return;
                }
                dycVar2.a(wallettransaction, str10);
                return;
            case 22:
                String str11 = (String) this.b;
                it0 it0Var = (it0) this.c;
                TL_toncenter.apiResponse apiresponse2 = (TL_toncenter.apiResponse) obj;
                if (((TLRPC.TL_error) obj2) == null && apiresponse2 != null && apiresponse2.response != null) {
                    try {
                        JSONArray optJSONArray = new JSONObject(apiresponse2.response.data).optJSONArray("records");
                        if (optJSONArray != null && optJSONArray.length() == 1) {
                            JSONObject jSONObject3 = optJSONArray.getJSONObject(0);
                            if (str11.equals(jSONObject3.optString("domain"))) {
                                String optString = jSONObject3.optString("dns_wallet", "");
                                if (WalletEngine2.isValidAddress(optString)) {
                                    obj3 = optString;
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        tk4.g(e3, true);
                    }
                }
                it0Var.a(obj3);
                return;
            case 23:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) this.b;
                tg5 tg5Var = (tg5) this.c;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                String str12 = (String) obj2;
                if (str12 == null) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                }
                tg5Var.a(str12);
                return;
            case 24:
                ((ye5) this.b).close();
                cn.g3(new qn4((ej2) this.c, (TL_wallet.inputTonConnectOauthSession) obj, (String) obj2, b2));
                return;
            case 25:
                ((ye5) this.b).close();
                ((lg5) this.c).a((bh5) obj, (String) obj2);
                return;
            case 26:
                yl5 yl5Var = (yl5) this.b;
                fh2 fh2Var = (fh2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                fh2 fh2Var2 = yl5Var.S2;
                if (fh2Var2 == null || (groupCall = fh2Var2.b) == null) {
                    return;
                }
                String str13 = groupCall.invite_link;
                int size7 = hashSet3.size();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                HashSet hashSet4 = new HashSet();
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    Long l2 = (Long) it.next();
                    long longValue = l2.longValue();
                    yl5Var.S2.a(longValue);
                    TLMethod_phone_inviteConferenceCallParticipant tLMethod_phone_inviteConferenceCallParticipant = new TLMethod_phone_inviteConferenceCallParticipant();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    tLMethod_phone_inviteConferenceCallParticipant.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = yl5Var.S2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    pq7 v1 = pq7.v1(yl5Var.a);
                    tLMethod_phone_inviteConferenceCallParticipant.user_id = v1.t1(v1.a2(l2));
                    tLMethod_phone_inviteConferenceCallParticipant.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_phone_inviteConferenceCallParticipant, new uu0(yl5Var, longValue, hashSet4, atomicInteger, size7, fh2Var, str13));
                }
                yl5Var.z0(true);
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
                yl5Var.H1(true, true);
                return;
            case 27:
                b(obj, obj2);
                return;
            case 28:
                c(obj, obj2);
                return;
            default:
                pq7 pq7Var = (pq7) this.b;
                dyc dycVar3 = (dyc) this.c;
                TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) obj;
                Object obj5 = (TLRPC.TL_error) obj2;
                if (messages_chats == null) {
                    dycVar3.a(null, obj5);
                    return;
                }
                ArrayList arrayList17 = new ArrayList(messages_chats.chats.size());
                pq7Var.h4(messages_chats.chats, true);
                ArrayList<TLRPC.Chat> arrayList18 = messages_chats.chats;
                int size8 = arrayList18.size();
                while (i2 < size8) {
                    TLRPC.Chat chat2 = arrayList18.get(i2);
                    i2++;
                    TLRPC.Chat chat3 = chat2;
                    if (chat3.creator && !hh2.p0(chat3) && !hh2.Y(chat3)) {
                        arrayList17.add(chat3);
                    }
                }
                dycVar3.a(arrayList17, null);
                return;
        }
    }

    public /* synthetic */ ej2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
