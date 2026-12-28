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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg2 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jg2(c cVar, String str, d8f d8fVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = d8fVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        qd8 qd8Var = (qd8) this.b;
        b8e b8eVar = (b8e) this.c;
        pgd pgdVar = (pgd) obj;
        vf6 vf6Var = qd8Var.c0;
        int i = qd8Var.R;
        qd8Var.b0 = false;
        h4c h4cVar = qd8Var.S;
        if (h4cVar == null || h4cVar.id != b8eVar.call.id) {
            return;
        }
        if (pgdVar != null) {
            gj7.w1(i).q4(pgdVar.users, false);
            gj7.w1(i).j4(pgdVar.chats, false);
            int i2 = 0;
            while (true) {
                if (i2 >= pgdVar.top_donors.size()) {
                    break;
                }
                if (!pgdVar.top_donors.get(i2).my) {
                    i2++;
                } else if (pgdVar.top_donors.get(i2).stars > 0) {
                    z = true;
                }
            }
            z = false;
            long j = pgdVar.total_stars;
            boolean z2 = (j == qd8Var.U && qd8Var.W == z) ? false : true;
            qd8Var.U = j;
            qd8Var.a0 = pgdVar.top_donors;
            qd8Var.W = z;
            if (z2) {
                qd8Var.i();
            }
            qd8Var.s();
        }
        if (qd8Var.isAttachedToWindow()) {
            nm.r(vf6Var);
            nm.i3(vf6Var, 5000L);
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
    @Override // w7f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        j7d j7dVar;
        qzc b2;
        qzc b22;
        tub O0;
        tub O02;
        long j2;
        u41 b0;
        int i;
        JSONArray jSONArray;
        vxb vxbVar;
        a1c a1cVar;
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
                sg2 sg2Var = (sg2) this.b;
                eg2 eg2Var = (eg2) this.c;
                b3d b3dVar = (b3d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    nm.h3(new zb2(eg2Var, tL_error, (byte) 12));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(b3dVar instanceof c3d)) {
                    if (b3dVar instanceof d3d) {
                        nm.h3(new zb2(sg2Var, eg2Var, (byte) 13));
                        return;
                    }
                    return;
                }
                c3d c3dVar = (c3d) b3dVar;
                xl7 messagesStorage = sg2Var.getMessagesStorage();
                ArrayList<uwb> arrayList2 = c3dVar.themes;
                messagesStorage.getClass();
                messagesStorage.K(new yj7(messagesStorage, arrayList2, (byte) 8));
                sg2Var.getMessagesStorage().r1(c3dVar.users, c3dVar.chats, true, true);
                sg2Var.getMessagesController().q4(c3dVar.users, false);
                sg2Var.getMessagesController().j4(c3dVar.chats, false);
                ArrayList<uwb> arrayList3 = c3dVar.themes;
                int size = arrayList3.size();
                int i3 = 0;
                while (i3 < size) {
                    uwb uwbVar = arrayList3.get(i3);
                    i3++;
                    uwb uwbVar2 = uwbVar;
                    if (uwbVar2 instanceof wwb) {
                        arrayList.add((wwb) uwbVar2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList.size());
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    x24 x24Var = new x24(sg2Var.currentAccount, (wwb) arrayList.get(i4));
                    x24Var.q(0, null);
                    x24Var.q(1, null);
                    x24Var.o(0, null);
                    x24Var.o(1, null);
                    arrayList4.add(x24Var);
                }
                nm.h3(new sg7((Object) sg2Var, (Object) c3dVar, (Object) arrayList4, (Object) arrayList, (Object) eg2Var, (byte) 24));
                return;
            case 1:
                nc ncVar = (nc) this.b;
                x0 x0Var = (x0) this.c;
                e5d e5dVar = (e5d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (e5dVar != null) {
                    ncVar.a(e5dVar);
                } else {
                    ncVar.getClass();
                }
                x0Var.a(tL_error2);
                return;
            case 2:
                bd bdVar = (bd) this.b;
                String str2 = (String) this.c;
                y4d y4dVar = (y4d) obj;
                xc xcVar = bdVar.H;
                ArrayList arrayList5 = bdVar.Q;
                ArrayList arrayList6 = bdVar.J;
                if (TextUtils.equals(str2, bdVar.K)) {
                    bdVar.O = -1;
                    bdVar.N = false;
                    if (y4dVar != null) {
                        arrayList6.addAll(y4dVar.models);
                        String str3 = y4dVar.next_offset;
                        bdVar.L = str3;
                        if (!TextUtils.isEmpty(str3) && !y4dVar.models.isEmpty()) {
                            z2 = false;
                        }
                        bdVar.M = z2;
                        if (TextUtils.isEmpty(str2)) {
                            arrayList5.clear();
                            arrayList5.addAll(arrayList6);
                            bdVar.R = bdVar.L;
                            bdVar.S = bdVar.M;
                        }
                    } else {
                        bdVar.M = true;
                    }
                    xcVar.c();
                    nm.h3(new b1(xcVar, (byte) 9));
                    return;
                }
                return;
            case 3:
                sh7 sh7Var = (sh7) this.b;
                pu puVar = (pu) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        sh7Var.a(Boolean.TRUE);
                    }
                    puVar.run();
                    return;
                }
                return;
            case 4:
                yp0 yp0Var = (yp0) this.b;
                mqc mqcVar = (mqc) this.c;
                Boolean bool2 = (Boolean) obj;
                String str4 = (String) obj2;
                yp0Var.k2.a.setLoading(false);
                if (yp0Var.getContext() != null) {
                    e T = LaunchActivity.T();
                    u86 u86Var = LaunchActivity.N1.z0;
                    if (T != null) {
                        if (!bool2.booleanValue()) {
                            if (str4 != null) {
                                yp0Var.dismiss();
                                u41.b0(T).Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, str4)).j();
                                return;
                            }
                            return;
                        }
                        yp0Var.dismiss();
                        yv1 ra = yv1.ra(-yp0Var.V1.id);
                        T.presentFragment(ra);
                        T.whenFullyVisible(new j20(ra, mqcVar, b));
                        if (u86Var != null) {
                            u86Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((y7f) this.b).a((Boolean) obj, (el0) obj2, (fl0) this.c);
                return;
            case 6:
                ((yv1) this.b).E9((xa7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 7:
                yv1 yv1Var = (yv1) this.b;
                p pVar = (p) this.c;
                led ledVar = (led) obj;
                yv1Var.c6 = 0;
                if (ledVar != null) {
                    yv1Var.getMessagesController().q4(ledVar.users, false);
                    yv1Var.getMessagesController().j4(ledVar.chats, false);
                    TLRPC.MessageMedia messageMedia = ledVar.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage != null) {
                            pVar.a(Boolean.FALSE, null);
                            return;
                        }
                        j2d j2dVar = tL_messageMediaWebPage.webpage;
                        if (j2dVar == null || !"telegram_story".equals(j2dVar.type)) {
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
                                        yv1Var.getMessagesStorage().a.b(new mp1(yv1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
                kv1 kv1Var = (kv1) this.b;
                od2 od2Var = (od2) this.c;
                k6d k6dVar = (k6d) obj;
                yv1 yv1Var2 = kv1Var.a;
                if (k6dVar != null) {
                    yv1Var2.getMessagesController().q4(k6dVar.users, false);
                    yv1Var2.getMessagesController().j4(k6dVar.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = k6dVar.participant;
                    if (channelParticipant != null) {
                        kv1Var.d(od2Var, channelParticipant);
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
                    uy1 uy1Var = chatActivityEnterView.I0;
                    Editable text = uy1Var != null ? uy1Var.getText() : null;
                    if (text == null || !str5.equals(text.toString())) {
                        chatActivityEnterView.m(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.m(true);
                        return;
                    }
                    uy1 uy1Var2 = chatActivityEnterView.I0;
                    Editable text2 = uy1Var2.getText();
                    chatActivityEnterView.E0();
                    Layout layout = uy1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z3 = ro2.h(chatActivityEnterView.M0(aje.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), uy1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = uy1Var2.getScrollY();
                        int max = Math.max(1, (uy1Var2.getHeight() - uy1Var2.getTotalPaddingTop()) - uy1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        er3 er3Var = chatActivityEnterView.B6;
                        float f2 = er3Var.E;
                        z = er3Var.b(((scrollY * 0.9f) - f2) - nm.M(4.0f), du2.i(max2, 0.9f, width, f2) + nm.M(4.0f), chatActivityEnterView.M0(aje.Je) | (-16777216), z3);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.I1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.J1 = er3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            uy1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(uy1Var2);
                            }
                            if (z) {
                                chatActivityEnterView.B6.a(j);
                                tb2 I0 = chatActivityEnterView.I0();
                                if (I0 != null) {
                                    if (chatActivityEnterView.N6 == null) {
                                        chatActivityEnterView.N6 = new qq3();
                                    }
                                    if (I0.n == null) {
                                        I0.n = new y11((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                    }
                                }
                                tb2 I02 = chatActivityEnterView.I0();
                                if (I02 != null) {
                                    I02.invalidate();
                                }
                                er3 er3Var2 = chatActivityEnterView.B6;
                                long j4 = er3Var2.e;
                                chatActivityEnterView.I1 = j4 == 0 ? 0L : j4 + er3Var2.a;
                                er3Var2.H = new lw1(chatActivityEnterView, (byte) 26);
                                uy1Var2.invalidate();
                                nm.i3(new lw1(chatActivityEnterView, (byte) 27), 120 + j);
                            }
                            nm.i3(new lw1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                            ey1 ey1Var = new ey1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                            chatActivityEnterView.F6 = ey1Var;
                            nm.i3(ey1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    uy1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    if (z) {
                    }
                    nm.i3(new lw1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                    ey1 ey1Var2 = new ey1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                    chatActivityEnterView.F6 = ey1Var2;
                    nm.i3(ey1Var2, j + 140);
                    return;
                }
                return;
            case 10:
                v22 v22Var = (v22) this.b;
                a8 a8Var = (a8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                v22Var.s1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    a8Var.setText(ki6.M0(2131747293, null));
                    a8Var.setSubtext(ki6.G((int) l.longValue(), "Stars", new Object[0]));
                    v22Var.p1.t(l.longValue());
                    return;
                } else {
                    a8Var.setText(ki6.M0(2131747295, null));
                    a8Var.setSubtext(null);
                    v22Var.p1.t(0L);
                    return;
                }
            case 11:
                ((o82) this.b).k0((qp8) ((lp8) this.c), true);
                return;
            case 12:
                rn3 rn3Var = (rn3) this.b;
                rtd rtdVar = (rtd) this.c;
                j7d j7dVar2 = (j7d) obj;
                ArrayList arrayList7 = rn3Var.Y;
                ArrayList arrayList8 = rn3Var.X;
                int i6 = rn3Var.T;
                if (!TextUtils.equals(rtdVar.q, rn3Var.k0) || TextUtils.isEmpty(rn3Var.k0)) {
                    return;
                }
                rn3Var.g0 = false;
                if (j7dVar2 != null) {
                    xl7.b0(i6).r1(j7dVar2.users, j7dVar2.chats, true, true);
                    gj7.w1(i6).q4(j7dVar2.users, false);
                    gj7.w1(i6).j4(j7dVar2.chats, false);
                    j7dVar = j7dVar2;
                } else {
                    j7dVar = null;
                }
                HashSet hashSet = new HashSet();
                arrayList8.clear();
                if (j7dVar != null) {
                    ArrayList<cic> arrayList9 = j7dVar.my_results;
                    int size2 = arrayList9.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        cic cicVar = arrayList9.get(i7);
                        i7++;
                        cic cicVar2 = cicVar;
                        if ((cicVar2 instanceof tic) && (b22 = gj7.w1(i6).b2(Long.valueOf(cicVar2.user_id))) != null && b22.bot && !hashSet.contains(Long.valueOf(b22.id))) {
                            hashSet.add(Long.valueOf(b22.id));
                            arrayList8.add(b22);
                        }
                    }
                }
                arrayList7.clear();
                if (j7dVar != null) {
                    ArrayList<cic> arrayList10 = j7dVar.results;
                    int size3 = arrayList10.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        cic cicVar3 = arrayList10.get(i8);
                        i8++;
                        cic cicVar4 = cicVar3;
                        if ((cicVar4 instanceof tic) && (b2 = gj7.w1(i6).b2(Long.valueOf(cicVar4.user_id))) != null && b2.bot && !hashSet.contains(Long.valueOf(b2.id))) {
                            hashSet.add(Long.valueOf(b2.id));
                            arrayList7.add(b2);
                        }
                    }
                }
                kf9 kf9Var = rn3Var.d;
                if (kf9Var != null) {
                    kf9Var.B0(0);
                }
                rn3Var.O(true);
                return;
            case 13:
                tn3 tn3Var = (tn3) this.b;
                rtd rtdVar2 = (rtd) this.c;
                j7d j7dVar3 = (j7d) obj;
                ArrayList arrayList11 = tn3Var.Y;
                ArrayList arrayList12 = tn3Var.X;
                ArrayList arrayList13 = tn3Var.W;
                int i9 = tn3Var.T;
                if (!TextUtils.equals(rtdVar2.q, tn3Var.h0) || TextUtils.isEmpty(tn3Var.h0)) {
                    return;
                }
                tn3Var.d0 = false;
                if (j7dVar3 != null) {
                    xl7.b0(i9).r1(j7dVar3.users, j7dVar3.chats, true, true);
                    gj7.w1(i9).q4(j7dVar3.users, false);
                    gj7.w1(i9).j4(j7dVar3.chats, false);
                } else {
                    j7dVar3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList13.clear();
                if (j7dVar3 != null) {
                    ArrayList<cic> arrayList14 = j7dVar3.my_results;
                    int size4 = arrayList14.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        cic cicVar5 = arrayList14.get(i10);
                        i10++;
                        cic cicVar6 = cicVar5;
                        long j5 = j3;
                        if ((cicVar6 instanceof pic) && (O02 = gj7.w1(i9).O0(Long.valueOf(cicVar6.channel_id))) != null && pe2.V(O02) && !hashSet2.contains(Long.valueOf(O02.id))) {
                            hashSet2.add(Long.valueOf(O02.id));
                            arrayList13.add(O02);
                        }
                        j3 = j5;
                    }
                }
                long j6 = j3;
                arrayList12.clear();
                String lowerCase = tn3Var.h0.toLowerCase();
                String N3 = nm.N3(lowerCase);
                HashMap hashMap = gj7.w1(i9).W4;
                ii7 ii7Var = hashMap == null ? null : (ii7) hashMap.get(Long.valueOf(j6));
                if (ii7Var != null) {
                    ArrayList arrayList15 = ii7Var.b;
                    if (!arrayList15.isEmpty()) {
                        int size5 = arrayList15.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj3 = arrayList15.get(i11);
                            i11++;
                            TLObject tLObject = (TLObject) obj3;
                            if (tLObject instanceof tub) {
                                tub tubVar = (tub) tLObject;
                                if (pe2.V(tubVar)) {
                                    tub O03 = gj7.w1(i9).O0(Long.valueOf(tubVar.id));
                                    if (pe2.r0(tubVar) && (O03 == null || pe2.r0(O03))) {
                                        String lowerCase2 = tubVar.title.toLowerCase();
                                        String N32 = nm.N3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || g59.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                            if (!hashSet2.contains(Long.valueOf(tubVar.id))) {
                                                hashSet2.add(Long.valueOf(tubVar.id));
                                                arrayList12.add(tubVar);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList11.clear();
                if (j7dVar3 != null) {
                    ArrayList<cic> arrayList16 = j7dVar3.results;
                    int size6 = arrayList16.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        cic cicVar7 = arrayList16.get(i12);
                        i12++;
                        cic cicVar8 = cicVar7;
                        if ((cicVar8 instanceof pic) && (O0 = gj7.w1(i9).O0(Long.valueOf(cicVar8.channel_id))) != null && pe2.V(O0) && !hashSet2.contains(Long.valueOf(O0.id))) {
                            hashSet2.add(Long.valueOf(O0.id));
                            arrayList11.add(O0);
                        }
                    }
                }
                tn3Var.O(true);
                return;
            case 14:
                CancellationToken cancellationToken = (CancellationToken) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                i5d i5dVar = (i5d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (cancellationToken.isCancellationRequested()) {
                    return;
                }
                if (i5dVar == null || tL_error3 != null) {
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error3));
                    return;
                } else {
                    taskCompletionSource.trySetResult(i5dVar);
                    return;
                }
            case 15:
                g15 g15Var = (g15) this.b;
                w7f w7fVar = (w7f) this.c;
                nfd nfdVar = (nfd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = g15Var.e;
                if (nfdVar != null) {
                    g15Var.getMessagesController().q4(nfdVar.users, false);
                    g15Var.getMessagesController().j4(nfdVar.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(nfdVar.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = nfdVar.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        g15Var.j(nfdVar.gift.id, new bw0((Object) g15Var, (Object) nfdVar, (Object) w7fVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    g15Var.f(starGift.id, nfdVar);
                }
                w7fVar.a(nfdVar, tL_error4);
                return;
            case 16:
                v61 v61Var = (v61) this.b;
                e eVar = (e) this.c;
                pqc pqcVar = (pqc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                v61Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    u41.e0(tL_error5);
                    return;
                }
                if (pqcVar != null) {
                    if (!pqcVar.withdrawal_enabled) {
                        b0 = u41.b0(eVar);
                        i = 2131749163;
                        du2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = pqcVar.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            k95.g(eVar, j2, null);
                            return;
                        }
                        b0 = u41.b0(eVar);
                        i = 2131749161;
                        du2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 17:
                String str6 = (String) this.b;
                d8f d8fVar = (d8f) this.c;
                zhd zhdVar = (zhd) obj;
                if (zhdVar != null) {
                    try {
                        JSONObject c = twh.c(zhdVar.response.data);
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
                            bArr = Utilities.w(str.substring(2));
                        }
                    } catch (Exception e) {
                        c.p("failed to get public key of " + str6, e);
                    }
                }
                d8fVar.a(bArr);
                return;
            case 18:
                c cVar = (c) this.b;
                mqf mqfVar = (mqf) this.c;
                oa5 oa5Var = (oa5) obj;
                String str7 = (String) obj2;
                if (oa5Var == null) {
                    c.o("enable backup: didnt get secret phrase: ".concat(str7 == null ? "NULL_ERROR" : str7));
                    mqfVar.a(str7 != null ? str7 : "NULL_ERROR");
                    return;
                }
                oa5 b3 = oa5Var.b();
                av1 av1Var = new av1(b3, mqfVar, (byte) 29);
                c.V("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new xbe(), new lc(objArr == true ? 1 : 0), new ew0((Object) cVar, (Object) av1Var, (Object) b3, (Object) WalletEngine2.secretPhraseToPublicKey(b3), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.p("failed to get public key from secret phrase", e2);
                    av1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 19:
                c cVar2 = (c) this.b;
                nqf nqfVar = (nqf) this.c;
                oa5 oa5Var2 = (oa5) obj;
                String str8 = (String) obj2;
                if (oa5Var2 == null) {
                    c.o("prepare disable backup, cant get secret phrase: ".concat(str8 == null ? "NULL_ERROR" : str8));
                    nqfVar.a(null, str8 != null ? str8 : "NULL_ERROR");
                    return;
                }
                wyc wycVar = cVar2.f;
                if (wycVar != null && wycVar.available) {
                    TextUtils.isEmpty(wycVar.relayer_address);
                }
                c.V("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(oa5Var2, null, new w95(cVar2, nqfVar, objArr2 == true ? 1 : 0));
                return;
            case 20:
                c cVar3 = (c) this.b;
                av1 av1Var2 = (av1) this.c;
                a2d a2dVar = (a2d) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.V("enable backup: server accepted request");
                    cVar3.G0(a2dVar);
                    av1Var2.a(null);
                    return;
                }
                c.o("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str9 = tL_error6.text;
                av1Var2.a(str9 != null ? str9 : "NULL_ERROR");
                return;
            case 21:
                ea5 ea5Var = (ea5) this.b;
                w7f w7fVar2 = (w7f) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (ea5Var.a) {
                    return;
                }
                w7fVar2.a(wallettransaction, str10);
                return;
            case 22:
                String str11 = (String) this.b;
                fs0 fs0Var = (fs0) this.c;
                zhd zhdVar2 = (zhd) obj;
                if (((TLRPC.TL_error) obj2) == null && zhdVar2 != null && (vxbVar = zhdVar2.response) != null) {
                    try {
                        JSONArray optJSONArray = twh.c(vxbVar.data).optJSONArray("records");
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
                        tg4.g(e3, true);
                    }
                }
                fs0Var.a(bArr);
                return;
            case 23:
                a9c[] a9cVarArr = (a9c[]) this.b;
                gc5 gc5Var = (gc5) this.c;
                a9c a9cVar = (a9c) obj;
                String str12 = (String) obj2;
                if (str12 == null) {
                    a9cVarArr[0] = a9cVar;
                }
                gc5Var.a(str12);
                return;
            case 24:
                ((oa5) this.b).close();
                nm.h3(new rj4((jg2) this.c, (a9c) obj, (String) obj2, b));
                return;
            case 25:
                ((oa5) this.b).close();
                ((yb5) this.c).a((pc5) obj, (String) obj2);
                return;
            case 26:
                mg5 mg5Var = (mg5) this.b;
                ne2 ne2Var = (ne2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                ne2 ne2Var2 = mg5Var.S2;
                if (ne2Var2 == null || (a1cVar = ne2Var2.b) == null) {
                    return;
                }
                String str13 = a1cVar.invite_link;
                int size7 = hashSet3.size();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                HashSet hashSet4 = new HashSet();
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    Long l2 = (Long) it.next();
                    long longValue = l2.longValue();
                    mg5Var.S2.a(longValue);
                    f8e f8eVar = new f8e();
                    i4c i4cVar = new i4c();
                    f8eVar.call = i4cVar;
                    a1c a1cVar2 = mg5Var.S2.b;
                    i4cVar.id = a1cVar2.id;
                    i4cVar.access_hash = a1cVar2.access_hash;
                    gj7 w1 = gj7.w1(mg5Var.a);
                    f8eVar.user_id = w1.u1(w1.b2(l2));
                    f8eVar.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(mg5Var.a).sendRequest(f8eVar, new rt0(mg5Var, longValue, hashSet4, atomicInteger, size7, ne2Var, str13));
                }
                mg5Var.z0(true);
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
                mg5Var.H1(true, true);
                return;
            case 27:
                zc6 zc6Var = (zc6) this.b;
                h2e h2eVar = (h2e) this.c;
                mzc mzcVar = (mzc) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                zc6Var.c();
                if (tL_error7 == null) {
                    hz7.b(zc6Var.d, zc6Var.b, h2eVar, mzcVar, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    zc6.d().I(R.raw.error, ki6.M0(2131753083, null), ki6.M0(2131753084, null)).j();
                    return;
                } else {
                    zc6.d().g0(tL_error7, false);
                    return;
                }
            case 28:
                b(obj, obj2);
                return;
            default:
                gj7 gj7Var = (gj7) this.b;
                w7f w7fVar3 = (w7f) this.c;
                uad uadVar = (uad) obj;
                Object obj4 = (TLRPC.TL_error) obj2;
                if (uadVar == null) {
                    w7fVar3.a(null, obj4);
                    return;
                }
                ArrayList arrayList17 = new ArrayList(uadVar.chats.size());
                gj7Var.j4(uadVar.chats, true);
                ArrayList<tub> arrayList18 = uadVar.chats;
                int size8 = arrayList18.size();
                while (i2 < size8) {
                    tub tubVar2 = arrayList18.get(i2);
                    i2++;
                    tub tubVar3 = tubVar2;
                    if (tubVar3.creator && !pe2.p0(tubVar3) && !pe2.Y(tubVar3)) {
                        arrayList17.add(tubVar3);
                    }
                }
                w7fVar3.a(arrayList17, null);
                return;
        }
    }

    public /* synthetic */ jg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
