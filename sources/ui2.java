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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui2 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ui2(c cVar, String str, ege egeVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = egeVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        tk8 tk8Var = (tk8) this.b;
        ted tedVar = (ted) this.c;
        ync yncVar = (ync) obj;
        yl6 yl6Var = tk8Var.c0;
        int i = tk8Var.R;
        tk8Var.b0 = false;
        TLRPC.InputGroupCall inputGroupCall = tk8Var.S;
        if (inputGroupCall == null || inputGroupCall.id != tedVar.call.id) {
            return;
        }
        if (yncVar != null) {
            wp7.w1(i).q4(yncVar.users, false);
            wp7.w1(i).j4(yncVar.chats, false);
            int i2 = 0;
            while (true) {
                if (i2 >= yncVar.top_donors.size()) {
                    break;
                }
                if (!yncVar.top_donors.get(i2).my) {
                    i2++;
                } else if (yncVar.top_donors.get(i2).stars > 0) {
                    z = true;
                }
            }
            z = false;
            long j = yncVar.total_stars;
            boolean z2 = (j == tk8Var.U && tk8Var.W == z) ? false : true;
            tk8Var.U = j;
            tk8Var.a0 = yncVar.top_donors;
            tk8Var.W = z;
            if (z2) {
                tk8Var.i();
            }
            tk8Var.s();
        }
        if (tk8Var.isAttachedToWindow()) {
            an.r(yl6Var);
            an.i3(yl6Var, 5000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08d9  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0a00  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a2b  */
    @Override // xfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        TLRPC.TL_contacts_found tL_contacts_found;
        TLRPC.User b2;
        TLRPC.User b22;
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        long j2;
        w51 b0;
        int i;
        JSONArray jSONArray;
        e1c e1cVar;
        TLRPC.GroupCall groupCall;
        VoIPService sharedInstance;
        String str = "";
        byte b = 15;
        long j3 = 0;
        boolean z2 = true;
        z2 = true;
        byte[] bArr = null;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                ej2 ej2Var = (ej2) this.b;
                oi2 oi2Var = (oi2) this.c;
                ofc ofcVar = (ofc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    an.h3(new be2(oi2Var, tL_error, (byte) 12));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(ofcVar instanceof pfc)) {
                    if (ofcVar instanceof qfc) {
                        an.h3(new be2(ej2Var, oi2Var, (byte) 13));
                        return;
                    }
                    return;
                }
                pfc pfcVar = (pfc) ofcVar;
                ms7 messagesStorage = ej2Var.getMessagesStorage();
                ArrayList<TLRPC.ChatTheme> arrayList2 = pfcVar.themes;
                messagesStorage.getClass();
                messagesStorage.K(new qq7(messagesStorage, arrayList2, (byte) 8));
                ej2Var.getMessagesStorage().r1(pfcVar.users, pfcVar.chats, true, true);
                ej2Var.getMessagesController().q4(pfcVar.users, false);
                ej2Var.getMessagesController().j4(pfcVar.chats, false);
                ArrayList<TLRPC.ChatTheme> arrayList3 = pfcVar.themes;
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
                    a64 a64Var = new a64(ej2Var.currentAccount, (TLRPC.TL_chatThemeUniqueGift) arrayList.get(i4));
                    a64Var.q(0, null);
                    a64Var.q(1, null);
                    a64Var.o(0, null);
                    a64Var.o(1, null);
                    arrayList4.add(a64Var);
                }
                an.h3(new jn7((Object) ej2Var, (Object) pfcVar, (Object) arrayList4, (Object) arrayList, (Object) oi2Var, (byte) 24));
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
                ugc ugcVar = (ugc) obj;
                bd bdVar = fdVar.H;
                ArrayList arrayList5 = fdVar.Q;
                ArrayList arrayList6 = fdVar.J;
                if (TextUtils.equals(str2, fdVar.K)) {
                    fdVar.O = -1;
                    fdVar.N = false;
                    if (ugcVar != null) {
                        arrayList6.addAll(ugcVar.models);
                        String str3 = ugcVar.next_offset;
                        fdVar.L = str3;
                        if (!TextUtils.isEmpty(str3) && !ugcVar.models.isEmpty()) {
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
                    an.h3(new b1(bdVar, (byte) 9));
                    return;
                }
                return;
            case 3:
                ho7 ho7Var = (ho7) this.b;
                ev evVar = (ev) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        ho7Var.a(Boolean.TRUE);
                    }
                    evVar.run();
                    return;
                }
                return;
            case 4:
                vq0 vq0Var = (vq0) this.b;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) this.c;
                Boolean bool2 = (Boolean) obj;
                String str4 = (String) obj2;
                vq0Var.k2.a.setLoading(false);
                if (vq0Var.getContext() != null) {
                    e T = LaunchActivity.T();
                    te6 te6Var = LaunchActivity.N1.z0;
                    if (T != null) {
                        if (!bool2.booleanValue()) {
                            if (str4 != null) {
                                vq0Var.dismiss();
                                w51.b0(T).Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, str4)).j();
                                return;
                            }
                            return;
                        }
                        vq0Var.dismiss();
                        qx1 ra = qx1.ra(-vq0Var.V1.id);
                        T.presentFragment(ra);
                        T.whenFullyVisible(new y20(ra, tL_starsGiveawayOption, b));
                        if (te6Var != null) {
                            te6Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((zfe) this.b).a((Boolean) obj, (yl0) obj2, (zl0) this.c);
                return;
            case 6:
                ((qx1) this.b).E9((hh7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 7:
                qx1 qx1Var = (qx1) this.b;
                o oVar = (o) this.c;
                TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) obj;
                qx1Var.c6 = 0;
                if (webpagepreview != null) {
                    qx1Var.getMessagesController().q4(webpagepreview.users, false);
                    qx1Var.getMessagesController().j4(webpagepreview.chats, false);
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
                                        qx1Var.getMessagesStorage().a.b(new wq1(qx1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, oVar, (byte) 2));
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
                ax1 ax1Var = (ax1) this.b;
                vf2 vf2Var = (vf2) this.c;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) obj;
                qx1 qx1Var2 = ax1Var.a;
                if (tL_channels_channelParticipant != null) {
                    qx1Var2.getMessagesController().q4(tL_channels_channelParticipant.users, false);
                    qx1Var2.getMessagesController().j4(tL_channels_channelParticipant.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipant.participant;
                    if (channelParticipant != null) {
                        ax1Var.d(vf2Var, channelParticipant);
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
                    o02 o02Var = chatActivityEnterView.I0;
                    Editable text = o02Var != null ? o02Var.getText() : null;
                    if (text == null || !str5.equals(text.toString())) {
                        chatActivityEnterView.m(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.m(true);
                        return;
                    }
                    o02 o02Var2 = chatActivityEnterView.I0;
                    Editable text2 = o02Var2.getText();
                    chatActivityEnterView.E0();
                    Layout layout = o02Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z3 = fr2.h(chatActivityEnterView.M0(fqd.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), o02Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = o02Var2.getScrollY();
                        int max = Math.max(1, (o02Var2.getHeight() - o02Var2.getTotalPaddingTop()) - o02Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        eu3 eu3Var = chatActivityEnterView.B6;
                        float f2 = eu3Var.E;
                        z = eu3Var.b(((scrollY * 0.9f) - f2) - an.M(4.0f), rw2.i(max2, 0.9f, width, f2) + an.M(4.0f), chatActivityEnterView.M0(fqd.Je) | (-16777216), z3);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.I1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.J1 = eu3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            o02Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(o02Var2);
                            }
                            if (z) {
                                chatActivityEnterView.B6.a(j);
                                vd2 I0 = chatActivityEnterView.I0();
                                if (I0 != null) {
                                    if (chatActivityEnterView.N6 == null) {
                                        chatActivityEnterView.N6 = new qt3();
                                    }
                                    if (I0.n == null) {
                                        I0.n = new z21((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                    }
                                }
                                vd2 I02 = chatActivityEnterView.I0();
                                if (I02 != null) {
                                    I02.invalidate();
                                }
                                eu3 eu3Var2 = chatActivityEnterView.B6;
                                long j4 = eu3Var2.e;
                                chatActivityEnterView.I1 = j4 == 0 ? 0L : j4 + eu3Var2.a;
                                eu3Var2.H = new ey1(chatActivityEnterView, (byte) 26);
                                o02Var2.invalidate();
                                an.i3(new ey1(chatActivityEnterView, (byte) 27), 120 + j);
                            }
                            an.i3(new ey1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                            yz1 yz1Var = new yz1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                            chatActivityEnterView.F6 = yz1Var;
                            an.i3(yz1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    o02Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    if (z) {
                    }
                    an.i3(new ey1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                    yz1 yz1Var2 = new yz1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                    chatActivityEnterView.F6 = yz1Var2;
                    an.i3(yz1Var2, j + 140);
                    return;
                }
                return;
            case 10:
                s42 s42Var = (s42) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                s42Var.s1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(oo6.M0(2131747293, null));
                    c8Var.setSubtext(oo6.G((int) l.longValue(), "Stars", new Object[0]));
                    s42Var.p1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(oo6.M0(2131747295, null));
                    c8Var.setSubtext(null);
                    s42Var.p1.t(0L);
                    return;
                }
            case 11:
                ((na2) this.b).k0((ax8) ((vw8) this.c), true);
                return;
            case 12:
                qq3 qq3Var = (qq3) this.b;
                g0d g0dVar = (g0d) this.c;
                TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList7 = qq3Var.Y;
                ArrayList arrayList8 = qq3Var.X;
                int i6 = qq3Var.T;
                if (!TextUtils.equals(g0dVar.q, qq3Var.k0) || TextUtils.isEmpty(qq3Var.k0)) {
                    return;
                }
                qq3Var.g0 = false;
                if (tL_contacts_found2 != null) {
                    ms7.b0(i6).r1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                    wp7.w1(i6).q4(tL_contacts_found2.users, false);
                    wp7.w1(i6).j4(tL_contacts_found2.chats, false);
                    tL_contacts_found = tL_contacts_found2;
                } else {
                    tL_contacts_found = null;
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
                        if ((peer2 instanceof TLRPC.TL_peerUser) && (b22 = wp7.w1(i6).b2(Long.valueOf(peer2.user_id))) != null && b22.bot && !hashSet.contains(Long.valueOf(b22.id))) {
                            hashSet.add(Long.valueOf(b22.id));
                            arrayList8.add(b22);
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
                        if ((peer4 instanceof TLRPC.TL_peerUser) && (b2 = wp7.w1(i6).b2(Long.valueOf(peer4.user_id))) != null && b2.bot && !hashSet.contains(Long.valueOf(b2.id))) {
                            hashSet.add(Long.valueOf(b2.id));
                            arrayList7.add(b2);
                        }
                    }
                }
                pn9 pn9Var = qq3Var.d;
                if (pn9Var != null) {
                    pn9Var.B0(0);
                }
                qq3Var.O(true);
                return;
            case 13:
                sq3 sq3Var = (sq3) this.b;
                g0d g0dVar2 = (g0d) this.c;
                TLRPC.TL_contacts_found tL_contacts_found3 = (TLRPC.TL_contacts_found) obj;
                ArrayList arrayList11 = sq3Var.Y;
                ArrayList arrayList12 = sq3Var.X;
                ArrayList arrayList13 = sq3Var.W;
                int i9 = sq3Var.T;
                if (!TextUtils.equals(g0dVar2.q, sq3Var.h0) || TextUtils.isEmpty(sq3Var.h0)) {
                    return;
                }
                sq3Var.d0 = false;
                if (tL_contacts_found3 != null) {
                    ms7.b0(i9).r1(tL_contacts_found3.users, tL_contacts_found3.chats, true, true);
                    wp7.w1(i9).q4(tL_contacts_found3.users, false);
                    wp7.w1(i9).j4(tL_contacts_found3.chats, false);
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
                        long j5 = j3;
                        if ((peer6 instanceof TLRPC.TL_peerChannel) && (O02 = wp7.w1(i9).O0(Long.valueOf(peer6.channel_id))) != null && xg2.V(O02) && !hashSet2.contains(Long.valueOf(O02.id))) {
                            hashSet2.add(Long.valueOf(O02.id));
                            arrayList13.add(O02);
                        }
                        j3 = j5;
                    }
                }
                long j6 = j3;
                arrayList12.clear();
                String lowerCase = sq3Var.h0.toLowerCase();
                String N3 = an.N3(lowerCase);
                HashMap hashMap = wp7.w1(i9).W4;
                xo7 xo7Var = hashMap == null ? null : (xo7) hashMap.get(Long.valueOf(j6));
                if (xo7Var != null) {
                    ArrayList arrayList15 = xo7Var.b;
                    if (!arrayList15.isEmpty()) {
                        int size5 = arrayList15.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj3 = arrayList15.get(i11);
                            i11++;
                            TLObject tLObject = (TLObject) obj3;
                            if (tLObject instanceof TLRPC.Chat) {
                                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                                if (xg2.V(chat)) {
                                    TLRPC.Chat O03 = wp7.w1(i9).O0(Long.valueOf(chat.id));
                                    if (xg2.r0(chat) && (O03 == null || xg2.r0(O03))) {
                                        String lowerCase2 = chat.title.toLowerCase();
                                        String N32 = an.N3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || dd9.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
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
                        if ((peer8 instanceof TLRPC.TL_peerChannel) && (O0 = wp7.w1(i9).O0(Long.valueOf(peer8.channel_id))) != null && xg2.V(O0) && !hashSet2.contains(Long.valueOf(O0.id))) {
                            hashSet2.add(Long.valueOf(O0.id));
                            arrayList11.add(O0);
                        }
                    }
                }
                sq3Var.O(true);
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
                g55 g55Var = (g55) this.b;
                xfe xfeVar = (xfe) this.c;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = g55Var.e;
                if (tL_StarGiftAuctionState != null) {
                    g55Var.getMessagesController().q4(tL_StarGiftAuctionState.users, false);
                    g55Var.getMessagesController().j4(tL_StarGiftAuctionState.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(tL_StarGiftAuctionState.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = tL_StarGiftAuctionState.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        g55Var.j(tL_StarGiftAuctionState.gift.id, new bx0((Object) g55Var, (Object) tL_StarGiftAuctionState, (Object) xfeVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    g55Var.f(starGift.id, tL_StarGiftAuctionState);
                }
                xfeVar.a(tL_StarGiftAuctionState, tL_error4);
                return;
            case 16:
                y71 y71Var = (y71) this.b;
                e eVar = (e) this.c;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = (TLRPC.TL_starsRevenueStatus) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                y71Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    w51.e0(tL_error5);
                    return;
                }
                if (tL_starsRevenueStatus != null) {
                    if (!tL_starsRevenueStatus.withdrawal_enabled) {
                        b0 = w51.b0(eVar);
                        i = 2131749163;
                        rw2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            md5.g(eVar, j2, null);
                            return;
                        }
                        b0 = w51.b0(eVar);
                        i = 2131749161;
                        rw2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 17:
                String str6 = (String) this.b;
                ege egeVar = (ege) this.c;
                uoc uocVar = (uoc) obj;
                if (uocVar != null) {
                    try {
                        JSONObject c = p4h.c(uocVar.response.data);
                        if (c.has("stack")) {
                            jSONArray = c.getJSONArray("stack");
                            if (c.has("exit_code") && c.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + c.getInt("exit_code"));
                            }
                        } else {
                            JSONObject jSONObject = c.getJSONObject("result");
                            if (jSONObject.has("exit_code") && jSONObject.getInt("exit_code") != 0) {
                                throw new Exception("received exit code: " + jSONObject.getInt("exit_code"));
                            }
                            jSONArray = jSONObject.getJSONArray("stack");
                        }
                        if (jSONArray.get(0) instanceof JSONArray) {
                            str = jSONArray.getJSONArray(0).getString(1);
                        } else if (jSONArray.get(0) instanceof JSONObject) {
                            str = jSONArray.getJSONObject(0).getString("value");
                        }
                        if (str.startsWith("0x")) {
                            bArr = Utilities.v(str.substring(2));
                        }
                    } catch (Exception e) {
                        c.p("failed to get public key of " + str6, e);
                    }
                }
                egeVar.a(bArr);
                return;
            case 18:
                c cVar = (c) this.b;
                lye lyeVar = (lye) this.c;
                qe5 qe5Var = (qe5) obj;
                String str7 = (String) obj2;
                if (qe5Var == null) {
                    c.o("enable backup: didnt get secret phrase: ".concat(str7 == null ? "NULL_ERROR" : str7));
                    lyeVar.a(str7 != null ? str7 : "NULL_ERROR");
                    return;
                }
                qe5 b3 = qe5Var.b();
                ow1 ow1Var = new ow1(b3, lyeVar, (byte) 29);
                c.V("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new rid(), new oc(objArr == true ? 1 : 0), new ex0((Object) cVar, (Object) ow1Var, (Object) b3, (Object) WalletEngine2.secretPhraseToPublicKey(b3), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.p("failed to get public key from secret phrase", e2);
                    ow1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 19:
                c cVar2 = (c) this.b;
                mye myeVar = (mye) this.c;
                qe5 qe5Var2 = (qe5) obj;
                String str8 = (String) obj2;
                if (qe5Var2 == null) {
                    c.o("prepare disable backup, cant get secret phrase: ".concat(str8 == null ? "NULL_ERROR" : str8));
                    myeVar.a(null, str8 != null ? str8 : "NULL_ERROR");
                    return;
                }
                mec mecVar = cVar2.f;
                if (mecVar != null && mecVar.available) {
                    TextUtils.isEmpty(mecVar.relayer_address);
                }
                c.V("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(qe5Var2, null, new yd5(cVar2, myeVar, objArr2 == true ? 1 : 0));
                return;
            case 20:
                c cVar3 = (c) this.b;
                ow1 ow1Var2 = (ow1) this.c;
                TL_wallet.WalletState walletState = (TL_wallet.WalletState) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.V("enable backup: server accepted request");
                    cVar3.G0(walletState);
                    ow1Var2.a(null);
                    return;
                }
                c.o("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str9 = tL_error6.text;
                ow1Var2.a(str9 != null ? str9 : "NULL_ERROR");
                return;
            case 21:
                ge5 ge5Var = (ge5) this.b;
                xfe xfeVar2 = (xfe) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (ge5Var.a) {
                    return;
                }
                xfeVar2.a(wallettransaction, str10);
                return;
            case 22:
                String str11 = (String) this.b;
                dt0 dt0Var = (dt0) this.c;
                uoc uocVar2 = (uoc) obj;
                if (((TLRPC.TL_error) obj2) == null && uocVar2 != null && (e1cVar = uocVar2.response) != null) {
                    try {
                        JSONArray optJSONArray = p4h.c(e1cVar.data).optJSONArray("records");
                        if (optJSONArray != null && optJSONArray.length() == 1) {
                            JSONObject jSONObject2 = optJSONArray.getJSONObject(0);
                            if (str11.equals(jSONObject2.optString("domain"))) {
                                String optString = jSONObject2.optString("dns_wallet", "");
                                if (WalletEngine2.isValidAddress(optString)) {
                                    bArr = optString;
                                }
                            }
                        }
                    } catch (JSONException e3) {
                        lk4.g(e3, true);
                    }
                }
                dt0Var.a(bArr);
                return;
            case 23:
                d4c[] d4cVarArr = (d4c[]) this.b;
                jg5 jg5Var = (jg5) this.c;
                d4c d4cVar = (d4c) obj;
                String str12 = (String) obj2;
                if (str12 == null) {
                    d4cVarArr[0] = d4cVar;
                }
                jg5Var.a(str12);
                return;
            case 24:
                ((qe5) this.b).close();
                an.h3(new in4((ui2) this.c, (d4c) obj, (String) obj2, b));
                return;
            case 25:
                ((qe5) this.b).close();
                ((bg5) this.c).a((rg5) obj, (String) obj2);
                return;
            case 26:
                nl5 nl5Var = (nl5) this.b;
                vg2 vg2Var = (vg2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                vg2 vg2Var2 = nl5Var.S2;
                if (vg2Var2 == null || (groupCall = vg2Var2.b) == null) {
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
                    nl5Var.S2.a(longValue);
                    xed xedVar = new xed();
                    TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
                    xedVar.call = tL_inputGroupCall;
                    TLRPC.GroupCall groupCall2 = nl5Var.S2.b;
                    tL_inputGroupCall.id = groupCall2.id;
                    tL_inputGroupCall.access_hash = groupCall2.access_hash;
                    wp7 w1 = wp7.w1(nl5Var.a);
                    xedVar.user_id = w1.u1(w1.b2(l2));
                    xedVar.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(nl5Var.a).sendRequest(xedVar, new pu0(nl5Var, longValue, hashSet4, atomicInteger, size7, vg2Var, str13));
                }
                nl5Var.z0(true);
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
                nl5Var.H1(true, true);
                return;
            case 27:
                cj6 cj6Var = (cj6) this.b;
                z8d z8dVar = (z8d) this.c;
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                cj6Var.c();
                if (tL_error7 == null) {
                    a68.b(cj6Var.d, cj6Var.b, z8dVar, urlAuthResult, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    cj6.d().I(R.raw.error, oo6.M0(2131753083, null), oo6.M0(2131753084, null)).j();
                    return;
                } else {
                    cj6.d().g0(tL_error7, false);
                    return;
                }
            case 28:
                b(obj, obj2);
                return;
            default:
                wp7 wp7Var = (wp7) this.b;
                xfe xfeVar3 = (xfe) this.c;
                yjc yjcVar = (yjc) obj;
                Object obj4 = (TLRPC.TL_error) obj2;
                if (yjcVar == null) {
                    xfeVar3.a(null, obj4);
                    return;
                }
                ArrayList arrayList17 = new ArrayList(yjcVar.chats.size());
                wp7Var.j4(yjcVar.chats, true);
                ArrayList<TLRPC.Chat> arrayList18 = yjcVar.chats;
                int size8 = arrayList18.size();
                while (i2 < size8) {
                    TLRPC.Chat chat2 = arrayList18.get(i2);
                    i2++;
                    TLRPC.Chat chat3 = chat2;
                    if (chat3.creator && !xg2.p0(chat3) && !xg2.Y(chat3)) {
                        arrayList17.add(chat3);
                    }
                }
                xfeVar3.a(arrayList17, null);
                return;
        }
    }

    public /* synthetic */ ui2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
