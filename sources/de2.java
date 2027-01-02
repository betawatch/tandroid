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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class de2 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ de2(c cVar, String str, xjf xjfVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = xjfVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        y78 y78Var = (y78) this.b;
        hke hkeVar = (hke) this.c;
        jsd jsdVar = (jsd) obj;
        ka6 ka6Var = y78Var.c0;
        int i = y78Var.R;
        y78Var.b0 = false;
        j0c j0cVar = y78Var.S;
        if (j0cVar == null || j0cVar.id != hkeVar.call.id) {
            return;
        }
        if (jsdVar != null) {
            rd7.w1(i).o4(jsdVar.users, false);
            rd7.w1(i).h4(jsdVar.chats, false);
            int i2 = 0;
            while (true) {
                if (i2 >= jsdVar.top_donors.size()) {
                    break;
                }
                if (!jsdVar.top_donors.get(i2).my) {
                    i2++;
                } else if (jsdVar.top_donors.get(i2).stars > 0) {
                    z = true;
                }
            }
            z = false;
            long j = jsdVar.total_stars;
            boolean z2 = (j == y78Var.U && y78Var.W == z) ? false : true;
            y78Var.U = j;
            y78Var.a0 = jsdVar.top_donors;
            y78Var.W = z;
            if (z2) {
                y78Var.i();
            }
            y78Var.s();
        }
        if (y78Var.isAttachedToWindow()) {
            pm.r(ka6Var);
            pm.i3(ka6Var, 5000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x09f4  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0a26  */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        ifc ifcVar;
        ddd dddVar;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        jid jidVar;
        w8d b2;
        w8d b22;
        jlb O0;
        jlb O02;
        long j2;
        d41 b0;
        int i;
        JSONArray jSONArray;
        vpb vpbVar;
        lwb lwbVar;
        VoIPService sharedInstance;
        String str = "";
        long j3 = 0;
        boolean z2 = true;
        z2 = true;
        byte[] bArr = null;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                le2 le2Var = (le2) this.b;
                yg2 yg2Var = (yg2) this.c;
                aed aedVar = (aed) obj;
                bvb bvbVar = (bvb) obj2;
                if (bvbVar != null) {
                    pm.h3(new x92(yg2Var, bvbVar, (byte) 12));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(aedVar instanceof bed)) {
                    if (aedVar instanceof ced) {
                        pm.h3(new x92(le2Var, yg2Var, (byte) 13));
                        return;
                    }
                    return;
                }
                bed bedVar = (bed) aedVar;
                hg7 messagesStorage = le2Var.getMessagesStorage();
                ArrayList<job> arrayList2 = bedVar.themes;
                messagesStorage.getClass();
                messagesStorage.L(new kd7(messagesStorage, arrayList2, (byte) 10));
                le2Var.getMessagesStorage().s1(bedVar.users, bedVar.chats, true, true);
                le2Var.getMessagesController().o4(bedVar.users, false);
                le2Var.getMessagesController().h4(bedVar.chats, false);
                ArrayList<job> arrayList3 = bedVar.themes;
                int size = arrayList3.size();
                int i3 = 0;
                while (i3 < size) {
                    job jobVar = arrayList3.get(i3);
                    i3++;
                    job jobVar2 = jobVar;
                    if (jobVar2 instanceof lob) {
                        arrayList.add((lob) jobVar2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList.size());
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    oz3 oz3Var = new oz3(le2Var.currentAccount, (lob) arrayList.get(i4));
                    oz3Var.q(0, null);
                    oz3Var.q(1, null);
                    oz3Var.o(0, null);
                    oz3Var.o(1, null);
                    arrayList4.add(oz3Var);
                }
                pm.h3(new ib7((Object) le2Var, (Object) bedVar, (Object) arrayList4, (Object) arrayList, (Object) yg2Var, (byte) 24));
                return;
            case 1:
                oc ocVar = (oc) this.b;
                x0 x0Var = (x0) this.c;
                dgd dgdVar = (dgd) obj;
                bvb bvbVar2 = (bvb) obj2;
                if (dgdVar != null) {
                    ocVar.a(dgdVar);
                } else {
                    ocVar.getClass();
                }
                x0Var.a(bvbVar2);
                return;
            case 2:
                dd ddVar = (dd) this.b;
                String str2 = (String) this.c;
                xfd xfdVar = (xfd) obj;
                zc zcVar = ddVar.H;
                ArrayList arrayList5 = ddVar.Q;
                ArrayList arrayList6 = ddVar.J;
                if (TextUtils.equals(str2, ddVar.K)) {
                    ddVar.O = -1;
                    ddVar.N = false;
                    if (xfdVar != null) {
                        arrayList6.addAll(xfdVar.models);
                        String str3 = xfdVar.next_offset;
                        ddVar.L = str3;
                        if (!TextUtils.isEmpty(str3) && !xfdVar.models.isEmpty()) {
                            z2 = false;
                        }
                        ddVar.M = z2;
                        if (TextUtils.isEmpty(str2)) {
                            arrayList5.clear();
                            arrayList5.addAll(arrayList6);
                            ddVar.R = ddVar.L;
                            ddVar.S = ddVar.M;
                        }
                    } else {
                        ddVar.M = true;
                    }
                    zcVar.c();
                    pm.h3(new b1(zcVar, (byte) 9));
                    return;
                }
                return;
            case 3:
                ec7 ec7Var = (ec7) this.b;
                ru ruVar = (ru) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        ec7Var.a(Boolean.TRUE);
                    }
                    ruVar.run();
                    return;
                }
                return;
            case 4:
                op0 op0Var = (op0) this.b;
                eyc eycVar = (eyc) this.c;
                Boolean bool2 = (Boolean) obj;
                String str4 = (String) obj2;
                op0Var.k2.a.setLoading(false);
                if (op0Var.getContext() != null) {
                    e T = LaunchActivity.T();
                    h36 h36Var = LaunchActivity.N1.z0;
                    if (T != null) {
                        if (!bool2.booleanValue()) {
                            if (str4 != null) {
                                op0Var.dismiss();
                                d41.b0(T).Q(R.raw.error, 36, md6.a0(null, null, 2131743229, str4)).j();
                                return;
                            }
                            return;
                        }
                        op0Var.dismiss();
                        ku1 ra = ku1.ra(-op0Var.V1.id);
                        T.presentFragment(ra);
                        T.whenFullyVisible(new d20(ra, eycVar, (byte) 15));
                        if (h36Var != null) {
                            h36Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((sjf) this.b).a((Boolean) obj, (wk0) obj2, (xk0) this.c);
                return;
            case 6:
                ((ku1) this.b).E9((n57) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 7:
                ku1 ku1Var = (ku1) this.b;
                p pVar = (p) this.c;
                ypd ypdVar = (ypd) obj;
                ku1Var.c6 = 0;
                if (ypdVar != null) {
                    ku1Var.getMessagesController().o4(ypdVar.users, false);
                    ku1Var.getMessagesController().h4(ypdVar.chats, false);
                    fec fecVar = ypdVar.media;
                    if (fecVar instanceof ifc) {
                        ifcVar = (ifc) fecVar;
                        if (ifcVar != null) {
                            pVar.a(Boolean.FALSE, null);
                            return;
                        }
                        xcd xcdVar = ifcVar.webpage;
                        if (xcdVar == null || !"telegram_story".equals(xcdVar.type)) {
                            pVar.a(Boolean.valueOf(ifcVar.webpage != null), ifcVar.webpage);
                            return;
                        }
                        if (ifcVar.webpage.attributes != null) {
                            for (int i5 = 0; i5 < ifcVar.webpage.attributes.size(); i5++) {
                                if (ifcVar.webpage.attributes.get(i5) instanceof ddd) {
                                    dddVar = (ddd) ifcVar.webpage.attributes.get(i5);
                                    if (dddVar != null) {
                                        pVar.a(Boolean.FALSE, null);
                                        return;
                                    } else if (dddVar.storyItem != null) {
                                        pVar.a(Boolean.TRUE, ifcVar.webpage);
                                        return;
                                    } else {
                                        ku1Var.getMessagesStorage().a.b(new po1(ku1Var, ifcVar, dddVar, pVar, (byte) 2));
                                        return;
                                    }
                                }
                            }
                        }
                        dddVar = null;
                        if (dddVar != null) {
                        }
                    }
                }
                ifcVar = null;
                if (ifcVar != null) {
                }
                break;
            case 8:
                wt1 wt1Var = (wt1) this.b;
                nb2 nb2Var = (nb2) this.c;
                jhd jhdVar = (jhd) obj;
                ku1 ku1Var2 = wt1Var.a;
                if (jhdVar != null) {
                    ku1Var2.getMessagesController().o4(jhdVar.users, false);
                    ku1Var2.getMessagesController().h4(jhdVar.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = jhdVar.participant;
                    if (channelParticipant != null) {
                        wt1Var.d(nb2Var, channelParticipant);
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
                    hx1 hx1Var = chatActivityEnterView.I0;
                    Editable text = hx1Var != null ? hx1Var.getText() : null;
                    if (text == null || !str5.equals(text.toString())) {
                        chatActivityEnterView.l(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.l(true);
                        return;
                    }
                    hx1 hx1Var2 = chatActivityEnterView.I0;
                    Editable text2 = hx1Var2.getText();
                    chatActivityEnterView.E0();
                    Layout layout = hx1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z3 = im2.h(chatActivityEnterView.M0(eve.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), hx1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = hx1Var2.getScrollY();
                        int max = Math.max(1, (hx1Var2.getHeight() - hx1Var2.getTotalPaddingTop()) - hx1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        go3 go3Var = chatActivityEnterView.B6;
                        float f2 = go3Var.E;
                        z = go3Var.b(((scrollY * 0.9f) - f2) - pm.M(4.0f), sr2.i(max2, 0.9f, width, f2) + pm.M(4.0f), chatActivityEnterView.M0(eve.Je) | (-16777216), z3);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.I1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.J1 = go3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            hx1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(hx1Var2);
                            }
                            if (z) {
                                chatActivityEnterView.B6.a(j);
                                r92 I0 = chatActivityEnterView.I0();
                                if (I0 != null) {
                                    if (chatActivityEnterView.N6 == null) {
                                        chatActivityEnterView.N6 = new sn3();
                                    }
                                    if (I0.n == null) {
                                        I0.n = new j11((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                    }
                                }
                                r92 I02 = chatActivityEnterView.I0();
                                if (I02 != null) {
                                    I02.invalidate();
                                }
                                go3 go3Var2 = chatActivityEnterView.B6;
                                long j4 = go3Var2.e;
                                chatActivityEnterView.I1 = j4 == 0 ? 0L : j4 + go3Var2.a;
                                go3Var2.H = new xu1(chatActivityEnterView, (byte) 26);
                                hx1Var2.invalidate();
                                pm.i3(new xu1(chatActivityEnterView, (byte) 27), 120 + j);
                            }
                            pm.i3(new xu1(chatActivityEnterView, (byte) 18), Math.max(0L, j - 260));
                            sw1 sw1Var = new sw1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                            chatActivityEnterView.F6 = sw1Var;
                            pm.i3(sw1Var, j + 140);
                            return;
                        }
                    }
                    j = 0;
                    BaseInputConnection.removeComposingSpans(text2);
                    text2.replace(0, text2.length(), charSequence);
                    hx1Var2.setSelection(text2.length());
                    inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                    if (inputMethodManager != null) {
                    }
                    if (z) {
                    }
                    pm.i3(new xu1(chatActivityEnterView, (byte) 18), Math.max(0L, j - 260));
                    sw1 sw1Var2 = new sw1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                    chatActivityEnterView.F6 = sw1Var2;
                    pm.i3(sw1Var2, j + 140);
                    return;
                }
                return;
            case 10:
                f12 f12Var = (f12) this.b;
                c8 c8Var = (c8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                f12Var.s1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    c8Var.setText(md6.M0(2131747260, null));
                    c8Var.setSubtext(md6.G((int) l.longValue(), "Stars", new Object[0]));
                    f12Var.p1.t(l.longValue());
                    return;
                } else {
                    c8Var.setText(md6.M0(2131747262, null));
                    c8Var.setSubtext(null);
                    f12Var.p1.t(0L);
                    return;
                }
            case 11:
                ((s62) this.b).k0((tj8) ((pj8) this.c), true);
                return;
            case 12:
                vk3 vk3Var = (vk3) this.b;
                t5e t5eVar = (t5e) this.c;
                jid jidVar2 = (jid) obj;
                ArrayList arrayList7 = vk3Var.Y;
                ArrayList arrayList8 = vk3Var.X;
                int i6 = vk3Var.T;
                if (!TextUtils.equals(t5eVar.q, vk3Var.k0) || TextUtils.isEmpty(vk3Var.k0)) {
                    return;
                }
                vk3Var.g0 = false;
                if (jidVar2 != null) {
                    hg7.c0(i6).s1(jidVar2.users, jidVar2.chats, true, true);
                    rd7.w1(i6).o4(jidVar2.users, false);
                    rd7.w1(i6).h4(jidVar2.chats, false);
                    jidVar = jidVar2;
                } else {
                    jidVar = null;
                }
                HashSet hashSet = new HashSet();
                arrayList8.clear();
                if (jidVar != null) {
                    ArrayList<ylc> arrayList9 = jidVar.my_results;
                    int size2 = arrayList9.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        ylc ylcVar = arrayList9.get(i7);
                        i7++;
                        ylc ylcVar2 = ylcVar;
                        if ((ylcVar2 instanceof umc) && (b22 = rd7.w1(i6).b2(Long.valueOf(ylcVar2.user_id))) != null && b22.bot && !hashSet.contains(Long.valueOf(b22.id))) {
                            hashSet.add(Long.valueOf(b22.id));
                            arrayList8.add(b22);
                        }
                    }
                }
                arrayList7.clear();
                if (jidVar != null) {
                    ArrayList<ylc> arrayList10 = jidVar.results;
                    int size3 = arrayList10.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        ylc ylcVar3 = arrayList10.get(i8);
                        i8++;
                        ylc ylcVar4 = ylcVar3;
                        if ((ylcVar4 instanceof umc) && (b2 = rd7.w1(i6).b2(Long.valueOf(ylcVar4.user_id))) != null && b2.bot && !hashSet.contains(Long.valueOf(b2.id))) {
                            hashSet.add(Long.valueOf(b2.id));
                            arrayList7.add(b2);
                        }
                    }
                }
                a89 a89Var = vk3Var.d;
                if (a89Var != null) {
                    a89Var.B0(0);
                }
                vk3Var.O(true);
                return;
            case 13:
                ww9 ww9Var = (ww9) this.b;
                t5e t5eVar2 = (t5e) this.c;
                jid jidVar3 = (jid) obj;
                ArrayList arrayList11 = ww9Var.Y;
                ArrayList arrayList12 = ww9Var.X;
                ArrayList arrayList13 = ww9Var.W;
                int i9 = ww9Var.T;
                if (!TextUtils.equals(t5eVar2.q, ww9Var.h0) || TextUtils.isEmpty(ww9Var.h0)) {
                    return;
                }
                ww9Var.d0 = false;
                if (jidVar3 != null) {
                    hg7.c0(i9).s1(jidVar3.users, jidVar3.chats, true, true);
                    rd7.w1(i9).o4(jidVar3.users, false);
                    rd7.w1(i9).h4(jidVar3.chats, false);
                } else {
                    jidVar3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList13.clear();
                if (jidVar3 != null) {
                    ArrayList<ylc> arrayList14 = jidVar3.my_results;
                    int size4 = arrayList14.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        ylc ylcVar5 = arrayList14.get(i10);
                        i10++;
                        ylc ylcVar6 = ylcVar5;
                        long j5 = j3;
                        if ((ylcVar6 instanceof qmc) && (O02 = rd7.w1(i9).O0(Long.valueOf(ylcVar6.channel_id))) != null && lc2.V(O02) && !hashSet2.contains(Long.valueOf(O02.id))) {
                            hashSet2.add(Long.valueOf(O02.id));
                            arrayList13.add(O02);
                        }
                        j3 = j5;
                    }
                }
                long j6 = j3;
                arrayList12.clear();
                String lowerCase = ww9Var.h0.toLowerCase();
                String N3 = pm.N3(lowerCase);
                HashMap hashMap = rd7.w1(i9).W4;
                sc7 sc7Var = hashMap == null ? null : (sc7) hashMap.get(Long.valueOf(j6));
                if (sc7Var != null) {
                    ArrayList arrayList15 = sc7Var.b;
                    if (!arrayList15.isEmpty()) {
                        int size5 = arrayList15.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj3 = arrayList15.get(i11);
                            i11++;
                            TLObject tLObject = (TLObject) obj3;
                            if (tLObject instanceof jlb) {
                                jlb jlbVar = (jlb) tLObject;
                                if (lc2.V(jlbVar)) {
                                    jlb O03 = rd7.w1(i9).O0(Long.valueOf(jlbVar.id));
                                    if (lc2.r0(jlbVar) && (O03 == null || lc2.r0(O03))) {
                                        String lowerCase2 = jlbVar.title.toLowerCase();
                                        String N32 = pm.N3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || sr2.A(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                            if (!hashSet2.contains(Long.valueOf(jlbVar.id))) {
                                                hashSet2.add(Long.valueOf(jlbVar.id));
                                                arrayList12.add(jlbVar);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList11.clear();
                if (jidVar3 != null) {
                    ArrayList<ylc> arrayList16 = jidVar3.results;
                    int size6 = arrayList16.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        ylc ylcVar7 = arrayList16.get(i12);
                        i12++;
                        ylc ylcVar8 = ylcVar7;
                        if ((ylcVar8 instanceof qmc) && (O0 = rd7.w1(i9).O0(Long.valueOf(ylcVar8.channel_id))) != null && lc2.V(O0) && !hashSet2.contains(Long.valueOf(O0.id))) {
                            hashSet2.add(Long.valueOf(O0.id));
                            arrayList11.add(O0);
                        }
                    }
                }
                ww9Var.O(true);
                return;
            case 14:
                CancellationToken cancellationToken = (CancellationToken) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                hgd hgdVar = (hgd) obj;
                bvb bvbVar3 = (bvb) obj2;
                if (cancellationToken.isCancellationRequested()) {
                    return;
                }
                if (hgdVar == null || bvbVar3 != null) {
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(bvbVar3));
                    return;
                } else {
                    taskCompletionSource.trySetResult(hgdVar);
                    return;
                }
            case 15:
                xw4 xw4Var = (xw4) this.b;
                qjf qjfVar = (qjf) this.c;
                erd erdVar = (erd) obj;
                bvb bvbVar4 = (bvb) obj2;
                LongSparseArray longSparseArray = xw4Var.e;
                if (erdVar != null) {
                    xw4Var.getMessagesController().o4(erdVar.users, false);
                    xw4Var.getMessagesController().h4(erdVar.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(erdVar.gift.id, Boolean.FALSE)).booleanValue();
                    cwc cwcVar = erdVar.gift;
                    if (!booleanValue) {
                        longSparseArray.put(cwcVar.id, Boolean.TRUE);
                        xw4Var.j(erdVar.gift.id, new mv0((Object) xw4Var, (Object) erdVar, (Object) qjfVar, (Object) bvbVar4, (byte) 9));
                        return;
                    }
                    xw4Var.f(cwcVar.id, erdVar);
                }
                qjfVar.a(erdVar, bvbVar4);
                return;
            case 16:
                e61 e61Var = (e61) this.b;
                e eVar = (e) this.c;
                hyc hycVar = (hyc) obj;
                bvb bvbVar5 = (bvb) obj2;
                e61Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (bvbVar5 != null) {
                    d41.c0(bvbVar5);
                    return;
                }
                if (hycVar != null) {
                    if (!hycVar.withdrawal_enabled) {
                        b0 = d41.b0(eVar);
                        i = 2131749163;
                        sr2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    ayc aycVar = hycVar.available_balance;
                    if (aycVar != null) {
                        j2 = Math.max(0L, aycVar.amount);
                        if (j2 <= 0) {
                            u45.g(eVar, j2, null);
                            return;
                        }
                        b0 = d41.b0(eVar);
                        i = 2131749161;
                        sr2.u(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 17:
                String str6 = (String) this.b;
                xjf xjfVar = (xjf) this.c;
                ttd ttdVar = (ttd) obj;
                if (ttdVar != null) {
                    try {
                        JSONObject c = y8i.c(ttdVar.response.data);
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
                xjfVar.a(bArr);
                return;
            case 18:
                c cVar = (c) this.b;
                z1g z1gVar = (z1g) this.c;
                z55 z55Var = (z55) obj;
                String str7 = (String) obj2;
                if (z55Var == null) {
                    c.o("enable backup: didnt get secret phrase: ".concat(str7 == null ? "NULL_ERROR" : str7));
                    z1gVar.a(str7 != null ? str7 : "NULL_ERROR");
                    return;
                }
                z55 b = z55Var.b();
                aw1 aw1Var = new aw1(b, z1gVar, (byte) 28);
                c.V("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new coe(), new mc(objArr == true ? 1 : 0), new pv0((Object) cVar, (Object) aw1Var, (Object) b, (Object) WalletEngine2.secretPhraseToPublicKey(b), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.p("failed to get public key from secret phrase", e2);
                    aw1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 19:
                c cVar2 = (c) this.b;
                a2g a2gVar = (a2g) this.c;
                z55 z55Var2 = (z55) obj;
                String str8 = (String) obj2;
                if (z55Var2 == null) {
                    c.o("prepare disable backup, cant get secret phrase: ".concat(str8 == null ? "NULL_ERROR" : str8));
                    a2gVar.a(null, str8 != null ? str8 : "NULL_ERROR");
                    return;
                }
                c8d c8dVar = cVar2.f;
                if (c8dVar != null && c8dVar.available) {
                    TextUtils.isEmpty(c8dVar.relayer_address);
                }
                c.V("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(z55Var2, null, new f55(cVar2, a2gVar, objArr2 == true ? 1 : 0));
                return;
            case 20:
                c cVar3 = (c) this.b;
                aw1 aw1Var2 = (aw1) this.c;
                ecd ecdVar = (ecd) obj;
                bvb bvbVar6 = (bvb) obj2;
                if (bvbVar6 == null) {
                    c.V("enable backup: server accepted request");
                    cVar3.G0(ecdVar);
                    aw1Var2.a(null);
                    return;
                }
                c.o("enable backup: server rejected request code=" + bvbVar6.code + " error=" + bvbVar6.text);
                String str9 = bvbVar6.text;
                aw1Var2.a(str9 != null ? str9 : "NULL_ERROR");
                return;
            case 21:
                p55 p55Var = (p55) this.b;
                qjf qjfVar2 = (qjf) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (p55Var.a) {
                    return;
                }
                qjfVar2.a(wallettransaction, str10);
                return;
            case 22:
                String str11 = (String) this.b;
                ur0 ur0Var = (ur0) this.c;
                ttd ttdVar2 = (ttd) obj;
                if (((bvb) obj2) == null && ttdVar2 != null && (vpbVar = ttdVar2.response) != null) {
                    try {
                        JSONArray optJSONArray = y8i.c(vpbVar.data).optJSONArray("records");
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
                        xc4.g(e3, true);
                    }
                }
                ur0Var.a(bArr);
                return;
            case 23:
                f6c[] f6cVarArr = (f6c[]) this.b;
                s75 s75Var = (s75) this.c;
                f6c f6cVar = (f6c) obj;
                String str12 = (String) obj2;
                if (str12 == null) {
                    f6cVarArr[0] = f6cVar;
                }
                s75Var.a(str12);
                return;
            case 24:
                ((z55) this.b).close();
                pm.h3(new pf4(this.c, obj, obj2, (byte) 16));
                return;
            case 25:
                ((z55) this.b).close();
                ((k75) this.c).a((b85) obj, (String) obj2);
                return;
            case 26:
                vb5 vb5Var = (vb5) this.b;
                jc2 jc2Var = (jc2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                jc2 jc2Var2 = vb5Var.S2;
                if (jc2Var2 == null || (lwbVar = jc2Var2.b) == null) {
                    return;
                }
                String str13 = lwbVar.invite_link;
                int size7 = hashSet3.size();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                HashSet hashSet4 = new HashSet();
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    Long l2 = (Long) it.next();
                    long longValue = l2.longValue();
                    vb5Var.S2.a(longValue);
                    lke lkeVar = new lke();
                    k0c k0cVar = new k0c();
                    lkeVar.call = k0cVar;
                    lwb lwbVar2 = vb5Var.S2.b;
                    k0cVar.id = lwbVar2.id;
                    k0cVar.access_hash = lwbVar2.access_hash;
                    rd7 w1 = rd7.w1(vb5Var.a);
                    lkeVar.user_id = w1.u1(w1.b2(l2));
                    lkeVar.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(vb5Var.a).sendRequest(lkeVar, new dt0(vb5Var, longValue, hashSet4, atomicInteger, size7, jc2Var, str13));
                }
                vb5Var.z0(true);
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
                vb5Var.H1(true, true);
                return;
            case 27:
                m76 m76Var = (m76) this.b;
                lee leeVar = (lee) this.c;
                s8d s8dVar = (s8d) obj;
                bvb bvbVar7 = (bvb) obj2;
                m76Var.c();
                if (bvbVar7 == null) {
                    q5i.b(m76Var.d, m76Var.b, leeVar, s8dVar, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(bvbVar7.text)) {
                    m76.d().I(R.raw.error, md6.M0(2131753083, null), md6.M0(2131753084, null)).j();
                    return;
                } else {
                    m76.d().f0(bvbVar7, false);
                    return;
                }
            case 28:
                b(obj, obj2);
                return;
            default:
                rd7 rd7Var = (rd7) this.b;
                qjf qjfVar3 = (qjf) this.c;
                zld zldVar = (zld) obj;
                Object obj4 = (bvb) obj2;
                if (zldVar == null) {
                    qjfVar3.a(null, obj4);
                    return;
                }
                ArrayList arrayList17 = new ArrayList(zldVar.chats.size());
                rd7Var.h4(zldVar.chats, true);
                ArrayList<jlb> arrayList18 = zldVar.chats;
                int size8 = arrayList18.size();
                while (i2 < size8) {
                    jlb jlbVar2 = arrayList18.get(i2);
                    i2++;
                    jlb jlbVar3 = jlbVar2;
                    if (jlbVar3.creator && !lc2.p0(jlbVar3) && !lc2.Y(jlbVar3)) {
                        arrayList17.add(jlbVar3);
                    }
                }
                qjfVar3.a(arrayList17, null);
                return;
        }
    }

    public /* synthetic */ de2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
