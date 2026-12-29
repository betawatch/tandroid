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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg2 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kg2(c cVar, String str, ubf ubfVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = ubfVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        if8 if8Var = (if8) this.b;
        yae yaeVar = (yae) this.c;
        jjd jjdVar = (jjd) obj;
        zf6 zf6Var = if8Var.c0;
        int i = if8Var.R;
        if8Var.b0 = false;
        y6c y6cVar = if8Var.S;
        if (y6cVar == null || y6cVar.id != yaeVar.call.id) {
            return;
        }
        if (jjdVar != null) {
            mk7.w1(i).o4(jjdVar.users, false);
            mk7.w1(i).h4(jjdVar.chats, false);
            int i2 = 0;
            while (true) {
                if (i2 >= jjdVar.top_donors.size()) {
                    break;
                }
                if (!jjdVar.top_donors.get(i2).my) {
                    i2++;
                } else if (jjdVar.top_donors.get(i2).stars > 0) {
                    z = true;
                }
            }
            z = false;
            long j = jjdVar.total_stars;
            boolean z2 = (j == if8Var.U && if8Var.W == z) ? false : true;
            if8Var.U = j;
            if8Var.a0 = jjdVar.top_donors;
            if8Var.W = z;
            if (z2) {
                if8Var.i();
            }
            if8Var.s();
        }
        if (if8Var.isAttachedToWindow()) {
            nm.r(zf6Var);
            nm.i3(zf6Var, 5000L);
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
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage;
        TLRPC.TL_webPageAttributeStory tL_webPageAttributeStory;
        boolean z;
        long j;
        InputMethodManager inputMethodManager;
        dad dadVar;
        k2d b2;
        k2d b22;
        bxb O0;
        bxb O02;
        long j2;
        v41 b0;
        int i;
        JSONArray jSONArray;
        d0c d0cVar;
        r3c r3cVar;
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
                tg2 tg2Var = (tg2) this.b;
                fg2 fg2Var = (fg2) this.c;
                v5d v5dVar = (v5d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    nm.h3(new ac2(fg2Var, tL_error, (byte) 12));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                if (!(v5dVar instanceof w5d)) {
                    if (v5dVar instanceof x5d) {
                        nm.h3(new ac2(tg2Var, fg2Var, (byte) 13));
                        return;
                    }
                    return;
                }
                w5d w5dVar = (w5d) v5dVar;
                cn7 messagesStorage = tg2Var.getMessagesStorage();
                ArrayList<czb> arrayList2 = w5dVar.themes;
                messagesStorage.getClass();
                messagesStorage.L(new fk7(messagesStorage, arrayList2, (byte) 11));
                tg2Var.getMessagesStorage().s1(w5dVar.users, w5dVar.chats, true, true);
                tg2Var.getMessagesController().o4(w5dVar.users, false);
                tg2Var.getMessagesController().h4(w5dVar.chats, false);
                ArrayList<czb> arrayList3 = w5dVar.themes;
                int size = arrayList3.size();
                int i3 = 0;
                while (i3 < size) {
                    czb czbVar = arrayList3.get(i3);
                    i3++;
                    czb czbVar2 = czbVar;
                    if (czbVar2 instanceof ezb) {
                        arrayList.add((ezb) czbVar2);
                    }
                }
                ArrayList arrayList4 = new ArrayList(arrayList.size());
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    y24 y24Var = new y24(tg2Var.currentAccount, (ezb) arrayList.get(i4));
                    y24Var.q(0, null);
                    y24Var.q(1, null);
                    y24Var.o(0, null);
                    y24Var.o(1, null);
                    arrayList4.add(y24Var);
                }
                nm.h3(new yh7((Object) tg2Var, (Object) w5dVar, (Object) arrayList4, (Object) arrayList, (Object) fg2Var, (byte) 24));
                return;
            case 1:
                nc ncVar = (nc) this.b;
                x0 x0Var = (x0) this.c;
                y7d y7dVar = (y7d) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (y7dVar != null) {
                    ncVar.a(y7dVar);
                } else {
                    ncVar.getClass();
                }
                x0Var.a(tL_error2);
                return;
            case 2:
                bd bdVar = (bd) this.b;
                String str2 = (String) this.c;
                s7d s7dVar = (s7d) obj;
                xc xcVar = bdVar.H;
                ArrayList arrayList5 = bdVar.Q;
                ArrayList arrayList6 = bdVar.J;
                if (TextUtils.equals(str2, bdVar.K)) {
                    bdVar.O = -1;
                    bdVar.N = false;
                    if (s7dVar != null) {
                        arrayList6.addAll(s7dVar.models);
                        String str3 = s7dVar.next_offset;
                        bdVar.L = str3;
                        if (!TextUtils.isEmpty(str3) && !s7dVar.models.isEmpty()) {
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
                xi7 xi7Var = (xi7) this.b;
                pu puVar = (pu) this.c;
                Boolean bool = (Boolean) obj2;
                if (((Boolean) obj).booleanValue()) {
                    if (bool.booleanValue()) {
                        xi7Var.a(Boolean.TRUE);
                    }
                    puVar.run();
                    return;
                }
                return;
            case 4:
                yp0 yp0Var = (yp0) this.b;
                etc etcVar = (etc) this.c;
                Boolean bool2 = (Boolean) obj;
                String str4 = (String) obj2;
                yp0Var.k2.a.setLoading(false);
                if (yp0Var.getContext() != null) {
                    e T = LaunchActivity.T();
                    x86 x86Var = LaunchActivity.N1.z0;
                    if (T != null) {
                        if (!bool2.booleanValue()) {
                            if (str4 != null) {
                                yp0Var.dismiss();
                                v41.b0(T).Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, str4)).j();
                                return;
                            }
                            return;
                        }
                        yp0Var.dismiss();
                        yv1 ra = yv1.ra(-yp0Var.V1.id);
                        T.presentFragment(ra);
                        T.whenFullyVisible(new j20(ra, etcVar, (byte) 15));
                        if (x86Var != null) {
                            x86Var.c(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((pbf) this.b).a((Boolean) obj, (el0) obj2, (fl0) this.c);
                return;
            case 6:
                ((yv1) this.b).E9((dc7) this.c, (Long) obj, (Runnable) obj2);
                return;
            case 7:
                yv1 yv1Var = (yv1) this.b;
                p pVar = (p) this.c;
                fhd fhdVar = (fhd) obj;
                yv1Var.c6 = 0;
                if (fhdVar != null) {
                    yv1Var.getMessagesController().o4(fhdVar.users, false);
                    yv1Var.getMessagesController().h4(fhdVar.chats, false);
                    TLRPC.MessageMedia messageMedia = fhdVar.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        tL_messageMediaWebPage = (TLRPC.TL_messageMediaWebPage) messageMedia;
                        if (tL_messageMediaWebPage != null) {
                            pVar.a(Boolean.FALSE, null);
                            return;
                        }
                        d5d d5dVar = tL_messageMediaWebPage.webpage;
                        if (d5dVar == null || !"telegram_story".equals(d5dVar.type)) {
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
                                        yv1Var.getMessagesStorage().a.b(new qp1(yv1Var, tL_messageMediaWebPage, tL_webPageAttributeStory, pVar, (byte) 2));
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
                pd2 pd2Var = (pd2) this.c;
                e9d e9dVar = (e9d) obj;
                yv1 yv1Var2 = kv1Var.a;
                if (e9dVar != null) {
                    yv1Var2.getMessagesController().o4(e9dVar.users, false);
                    yv1Var2.getMessagesController().h4(e9dVar.chats, false);
                    TLRPC.ChannelParticipant channelParticipant = e9dVar.participant;
                    if (channelParticipant != null) {
                        kv1Var.d(pd2Var, channelParticipant);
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
                    vy1 vy1Var = chatActivityEnterView.I0;
                    Editable text = vy1Var != null ? vy1Var.getText() : null;
                    if (text == null || !str5.equals(text.toString())) {
                        chatActivityEnterView.m(false);
                        return;
                    }
                    if (charSequence == null) {
                        chatActivityEnterView.m(true);
                        return;
                    }
                    vy1 vy1Var2 = chatActivityEnterView.I0;
                    Editable text2 = vy1Var2.getText();
                    chatActivityEnterView.E0();
                    Layout layout = vy1Var2.getLayout();
                    if (layout == null || layout.getWidth() <= 0) {
                        z = false;
                    } else {
                        boolean z3 = so2.h(chatActivityEnterView.M0(yle.X5)) < 0.5d;
                        float width = layout.getWidth();
                        StaticLayout build = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), vy1Var2.getPaint(), layout.getWidth()).build();
                        int scrollY = vy1Var2.getScrollY();
                        int max = Math.max(1, (vy1Var2.getHeight() - vy1Var2.getTotalPaddingTop()) - vy1Var2.getTotalPaddingBottom());
                        float max2 = Math.max(scrollY + max, Math.min(build.getHeight(), (max << 1) + scrollY));
                        fr3 fr3Var = chatActivityEnterView.B6;
                        float f2 = fr3Var.E;
                        z = fr3Var.b(((scrollY * 0.9f) - f2) - nm.M(4.0f), eu2.i(max2, 0.9f, width, f2) + nm.M(4.0f), chatActivityEnterView.M0(yle.Je) | (-16777216), z3);
                        if (z) {
                            j = Math.max(600L, Math.min(900L, (Math.max(layout.getLineCount(), build.getLineCount()) * 60) + 540));
                            chatActivityEnterView.I1 = SystemClock.uptimeMillis() + j;
                            chatActivityEnterView.J1 = fr3.J;
                            BaseInputConnection.removeComposingSpans(text2);
                            text2.replace(0, text2.length(), charSequence);
                            vy1Var2.setSelection(text2.length());
                            inputMethodManager = (InputMethodManager) chatActivityEnterView.getContext().getSystemService("input_method");
                            if (inputMethodManager != null) {
                                inputMethodManager.restartInput(vy1Var2);
                            }
                            if (z) {
                                chatActivityEnterView.B6.a(j);
                                ub2 I0 = chatActivityEnterView.I0();
                                if (I0 != null) {
                                    if (chatActivityEnterView.N6 == null) {
                                        chatActivityEnterView.N6 = new rq3();
                                    }
                                    if (I0.n == null) {
                                        I0.n = new z11((Object) chatActivityEnterView, (Object) I0, (byte) 20);
                                    }
                                }
                                ub2 I02 = chatActivityEnterView.I0();
                                if (I02 != null) {
                                    I02.invalidate();
                                }
                                fr3 fr3Var2 = chatActivityEnterView.B6;
                                long j4 = fr3Var2.e;
                                chatActivityEnterView.I1 = j4 == 0 ? 0L : j4 + fr3Var2.a;
                                fr3Var2.H = new lw1(chatActivityEnterView, (byte) 26);
                                vy1Var2.invalidate();
                                nm.i3(new lw1(chatActivityEnterView, (byte) 27), 120 + j);
                            }
                            nm.i3(new lw1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                            fy1 fy1Var = new fy1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                            chatActivityEnterView.F6 = fy1Var;
                            nm.i3(fy1Var, j + 140);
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
                    if (z) {
                    }
                    nm.i3(new lw1(chatActivityEnterView, (byte) 22), Math.max(0L, j - 260));
                    fy1 fy1Var2 = new fy1(chatActivityEnterView, z2 ? (byte) 1 : (byte) 0);
                    chatActivityEnterView.F6 = fy1Var2;
                    nm.i3(fy1Var2, j + 140);
                    return;
                }
                return;
            case 10:
                w22 w22Var = (w22) this.b;
                a8 a8Var = (a8) this.c;
                Long l = (Long) obj;
                ((Runnable) obj2).run();
                w22Var.s1.setStarsPrice(l.longValue());
                if (l.longValue() > 0) {
                    a8Var.setText(fj6.M0(2131747260, null));
                    a8Var.setSubtext(fj6.G((int) l.longValue(), "Stars", new Object[0]));
                    w22Var.p1.t(l.longValue());
                    return;
                } else {
                    a8Var.setText(fj6.M0(2131747262, null));
                    a8Var.setSubtext(null);
                    w22Var.p1.t(0L);
                    return;
                }
            case 11:
                ((p82) this.b).k0((ir8) ((dr8) this.c), true);
                return;
            case 12:
                sn3 sn3Var = (sn3) this.b;
                mwd mwdVar = (mwd) this.c;
                dad dadVar2 = (dad) obj;
                ArrayList arrayList7 = sn3Var.Y;
                ArrayList arrayList8 = sn3Var.X;
                int i6 = sn3Var.T;
                if (!TextUtils.equals(mwdVar.q, sn3Var.k0) || TextUtils.isEmpty(sn3Var.k0)) {
                    return;
                }
                sn3Var.g0 = false;
                if (dadVar2 != null) {
                    cn7.c0(i6).s1(dadVar2.users, dadVar2.chats, true, true);
                    mk7.w1(i6).o4(dadVar2.users, false);
                    mk7.w1(i6).h4(dadVar2.chats, false);
                    dadVar = dadVar2;
                } else {
                    dadVar = null;
                }
                HashSet hashSet = new HashSet();
                arrayList8.clear();
                if (dadVar != null) {
                    ArrayList<ukc> arrayList9 = dadVar.my_results;
                    int size2 = arrayList9.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        ukc ukcVar = arrayList9.get(i7);
                        i7++;
                        ukc ukcVar2 = ukcVar;
                        if ((ukcVar2 instanceof llc) && (b22 = mk7.w1(i6).b2(Long.valueOf(ukcVar2.user_id))) != null && b22.bot && !hashSet.contains(Long.valueOf(b22.id))) {
                            hashSet.add(Long.valueOf(b22.id));
                            arrayList8.add(b22);
                        }
                    }
                }
                arrayList7.clear();
                if (dadVar != null) {
                    ArrayList<ukc> arrayList10 = dadVar.results;
                    int size3 = arrayList10.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        ukc ukcVar3 = arrayList10.get(i8);
                        i8++;
                        ukc ukcVar4 = ukcVar3;
                        if ((ukcVar4 instanceof llc) && (b2 = mk7.w1(i6).b2(Long.valueOf(ukcVar4.user_id))) != null && b2.bot && !hashSet.contains(Long.valueOf(b2.id))) {
                            hashSet.add(Long.valueOf(b2.id));
                            arrayList7.add(b2);
                        }
                    }
                }
                ch9 ch9Var = sn3Var.d;
                if (ch9Var != null) {
                    ch9Var.B0(0);
                }
                sn3Var.O(true);
                return;
            case 13:
                un3 un3Var = (un3) this.b;
                mwd mwdVar2 = (mwd) this.c;
                dad dadVar3 = (dad) obj;
                ArrayList arrayList11 = un3Var.Y;
                ArrayList arrayList12 = un3Var.X;
                ArrayList arrayList13 = un3Var.W;
                int i9 = un3Var.T;
                if (!TextUtils.equals(mwdVar2.q, un3Var.h0) || TextUtils.isEmpty(un3Var.h0)) {
                    return;
                }
                un3Var.d0 = false;
                if (dadVar3 != null) {
                    cn7.c0(i9).s1(dadVar3.users, dadVar3.chats, true, true);
                    mk7.w1(i9).o4(dadVar3.users, false);
                    mk7.w1(i9).h4(dadVar3.chats, false);
                } else {
                    dadVar3 = null;
                }
                HashSet hashSet2 = new HashSet();
                arrayList13.clear();
                if (dadVar3 != null) {
                    ArrayList<ukc> arrayList14 = dadVar3.my_results;
                    int size4 = arrayList14.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        ukc ukcVar5 = arrayList14.get(i10);
                        i10++;
                        ukc ukcVar6 = ukcVar5;
                        long j5 = j3;
                        if ((ukcVar6 instanceof hlc) && (O02 = mk7.w1(i9).O0(Long.valueOf(ukcVar6.channel_id))) != null && qe2.V(O02) && !hashSet2.contains(Long.valueOf(O02.id))) {
                            hashSet2.add(Long.valueOf(O02.id));
                            arrayList13.add(O02);
                        }
                        j3 = j5;
                    }
                }
                long j6 = j3;
                arrayList12.clear();
                String lowerCase = un3Var.h0.toLowerCase();
                String N3 = nm.N3(lowerCase);
                HashMap hashMap = mk7.w1(i9).W4;
                nj7 nj7Var = hashMap == null ? null : (nj7) hashMap.get(Long.valueOf(j6));
                if (nj7Var != null) {
                    ArrayList arrayList15 = nj7Var.b;
                    if (!arrayList15.isEmpty()) {
                        int size5 = arrayList15.size();
                        int i11 = 0;
                        while (i11 < size5) {
                            Object obj3 = arrayList15.get(i11);
                            i11++;
                            TLObject tLObject = (TLObject) obj3;
                            if (tLObject instanceof bxb) {
                                bxb bxbVar = (bxb) tLObject;
                                if (qe2.V(bxbVar)) {
                                    bxb O03 = mk7.w1(i9).O0(Long.valueOf(bxbVar.id));
                                    if (qe2.r0(bxbVar) && (O03 == null || qe2.r0(O03))) {
                                        String lowerCase2 = bxbVar.title.toLowerCase();
                                        String N32 = nm.N3(lowerCase2);
                                        if (lowerCase2.startsWith(lowerCase) || y69.s(" ", lowerCase, lowerCase2) || N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                            if (!hashSet2.contains(Long.valueOf(bxbVar.id))) {
                                                hashSet2.add(Long.valueOf(bxbVar.id));
                                                arrayList12.add(bxbVar);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                arrayList11.clear();
                if (dadVar3 != null) {
                    ArrayList<ukc> arrayList16 = dadVar3.results;
                    int size6 = arrayList16.size();
                    int i12 = 0;
                    while (i12 < size6) {
                        ukc ukcVar7 = arrayList16.get(i12);
                        i12++;
                        ukc ukcVar8 = ukcVar7;
                        if ((ukcVar8 instanceof hlc) && (O0 = mk7.w1(i9).O0(Long.valueOf(ukcVar8.channel_id))) != null && qe2.V(O0) && !hashSet2.contains(Long.valueOf(O0.id))) {
                            hashSet2.add(Long.valueOf(O0.id));
                            arrayList11.add(O0);
                        }
                    }
                }
                un3Var.O(true);
                return;
            case 14:
                CancellationToken cancellationToken = (CancellationToken) this.b;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.c;
                c8d c8dVar = (c8d) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (cancellationToken.isCancellationRequested()) {
                    return;
                }
                if (c8dVar == null || tL_error3 != null) {
                    taskCompletionSource.trySetException(new ConnectionsManager.RequestException(tL_error3));
                    return;
                } else {
                    taskCompletionSource.trySetResult(c8dVar);
                    return;
                }
            case 15:
                h15 h15Var = (h15) this.b;
                nbf nbfVar = (nbf) this.c;
                hid hidVar = (hid) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = h15Var.e;
                if (hidVar != null) {
                    h15Var.getMessagesController().o4(hidVar.users, false);
                    h15Var.getMessagesController().h4(hidVar.chats, false);
                    boolean booleanValue = ((Boolean) longSparseArray.get(hidVar.gift.id, Boolean.FALSE)).booleanValue();
                    TL_stars.StarGift starGift = hidVar.gift;
                    if (!booleanValue) {
                        longSparseArray.put(starGift.id, Boolean.TRUE);
                        h15Var.j(hidVar.gift.id, new bw0((Object) h15Var, (Object) hidVar, (Object) nbfVar, (Object) tL_error4, (byte) 9));
                        return;
                    }
                    h15Var.f(starGift.id, hidVar);
                }
                nbfVar.a(hidVar, tL_error4);
                return;
            case 16:
                w61 w61Var = (w61) this.b;
                e eVar = (e) this.c;
                htc htcVar = (htc) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                w61Var.setLoading(false);
                if (eVar.getContext() == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error5 != null) {
                    v41.e0(tL_error5);
                    return;
                }
                if (htcVar != null) {
                    if (!htcVar.withdrawal_enabled) {
                        b0 = v41.b0(eVar);
                        i = 2131749163;
                        eu2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                    TL_stars.StarsAmount starsAmount = htcVar.available_balance;
                    if (starsAmount != null) {
                        j2 = Math.max(0L, starsAmount.amount);
                        if (j2 <= 0) {
                            l95.g(eVar, j2, null);
                            return;
                        }
                        b0 = v41.b0(eVar);
                        i = 2131749161;
                        eu2.v(null, i, b0, R.raw.error, 36);
                        return;
                    }
                }
                j2 = 0;
                if (j2 <= 0) {
                }
                break;
            case 17:
                String str6 = (String) this.b;
                ubf ubfVar = (ubf) this.c;
                tkd tkdVar = (tkd) obj;
                if (tkdVar != null) {
                    try {
                        JSONObject c = j0i.c(tkdVar.response.data);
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
                ubfVar.a(bArr);
                return;
            case 18:
                c cVar = (c) this.b;
                fuf fufVar = (fuf) this.c;
                pa5 pa5Var = (pa5) obj;
                String str7 = (String) obj2;
                if (pa5Var == null) {
                    c.o("enable backup: didnt get secret phrase: ".concat(str7 == null ? "NULL_ERROR" : str7));
                    fufVar.a(str7 != null ? str7 : "NULL_ERROR");
                    return;
                }
                pa5 b = pa5Var.b();
                ox1 ox1Var = new ox1(b, fufVar, (byte) 28);
                c.V("enable backup: got secret phrase");
                try {
                    ConnectionsManager.getInstance(cVar.a).sendRequestTyped(new tee(), new lc(objArr == true ? 1 : 0), new ew0((Object) cVar, (Object) ox1Var, (Object) b, (Object) WalletEngine2.secretPhraseToPublicKey(b), (byte) 4));
                    return;
                } catch (Exception e2) {
                    c.p("failed to get public key from secret phrase", e2);
                    ox1Var.a(e2.getMessage() != null ? e2.getMessage() : "NULL_ERROR");
                    return;
                }
            case 19:
                c cVar2 = (c) this.b;
                guf gufVar = (guf) this.c;
                pa5 pa5Var2 = (pa5) obj;
                String str8 = (String) obj2;
                if (pa5Var2 == null) {
                    c.o("prepare disable backup, cant get secret phrase: ".concat(str8 == null ? "NULL_ERROR" : str8));
                    gufVar.a(null, str8 != null ? str8 : "NULL_ERROR");
                    return;
                }
                q1d q1dVar = cVar2.f;
                if (q1dVar != null && q1dVar.available) {
                    TextUtils.isEmpty(q1dVar.relayer_address);
                }
                c.V("prepare disable backup: preparing transfer");
                cVar2.b.prepareRotateKey(pa5Var2, null, new x95(cVar2, gufVar, objArr2 == true ? 1 : 0));
                return;
            case 20:
                c cVar3 = (c) this.b;
                ox1 ox1Var2 = (ox1) this.c;
                u4d u4dVar = (u4d) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (tL_error6 == null) {
                    c.V("enable backup: server accepted request");
                    cVar3.G0(u4dVar);
                    ox1Var2.a(null);
                    return;
                }
                c.o("enable backup: server rejected request code=" + tL_error6.code + " error=" + tL_error6.text);
                String str9 = tL_error6.text;
                ox1Var2.a(str9 != null ? str9 : "NULL_ERROR");
                return;
            case 21:
                fa5 fa5Var = (fa5) this.b;
                nbf nbfVar2 = (nbf) this.c;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str10 = (String) obj2;
                if (fa5Var.a) {
                    return;
                }
                nbfVar2.a(wallettransaction, str10);
                return;
            case 22:
                String str11 = (String) this.b;
                fs0 fs0Var = (fs0) this.c;
                tkd tkdVar2 = (tkd) obj;
                if (((TLRPC.TL_error) obj2) == null && tkdVar2 != null && (d0cVar = tkdVar2.response) != null) {
                    try {
                        JSONArray optJSONArray = j0i.c(d0cVar.data).optJSONArray("records");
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
                        ug4.g(e3, true);
                    }
                }
                fs0Var.a(bArr);
                return;
            case 23:
                rbc[] rbcVarArr = (rbc[]) this.b;
                ic5 ic5Var = (ic5) this.c;
                rbc rbcVar = (rbc) obj;
                String str12 = (String) obj2;
                if (str12 == null) {
                    rbcVarArr[0] = rbcVar;
                }
                ic5Var.a(str12);
                return;
            case 24:
                ((pa5) this.b).close();
                nm.h3(new oj4(this.c, obj, obj2, (byte) 16));
                return;
            case 25:
                ((pa5) this.b).close();
                ((ac5) this.c).a((rc5) obj, (String) obj2);
                return;
            case 26:
                og5 og5Var = (og5) this.b;
                oe2 oe2Var = (oe2) this.c;
                Boolean bool3 = (Boolean) obj;
                HashSet hashSet3 = (HashSet) obj2;
                oe2 oe2Var2 = og5Var.S2;
                if (oe2Var2 == null || (r3cVar = oe2Var2.b) == null) {
                    return;
                }
                String str13 = r3cVar.invite_link;
                int size7 = hashSet3.size();
                AtomicInteger atomicInteger = new AtomicInteger(0);
                HashSet hashSet4 = new HashSet();
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    Long l2 = (Long) it.next();
                    long longValue = l2.longValue();
                    og5Var.S2.a(longValue);
                    cbe cbeVar = new cbe();
                    z6c z6cVar = new z6c();
                    cbeVar.call = z6cVar;
                    r3c r3cVar2 = og5Var.S2.b;
                    z6cVar.id = r3cVar2.id;
                    z6cVar.access_hash = r3cVar2.access_hash;
                    mk7 w1 = mk7.w1(og5Var.a);
                    cbeVar.user_id = w1.u1(w1.b2(l2));
                    cbeVar.video = bool3.booleanValue();
                    ConnectionsManager.getInstance(og5Var.a).sendRequest(cbeVar, new rt0(og5Var, longValue, hashSet4, atomicInteger, size7, oe2Var, str13));
                }
                og5Var.z0(true);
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
                og5Var.H1(true, true);
                return;
            case 27:
                dd6 dd6Var = (dd6) this.b;
                e5e e5eVar = (e5e) this.c;
                g2d g2dVar = (g2d) obj;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj2;
                dd6Var.c();
                if (tL_error7 == null) {
                    n08.b(dd6Var.d, dd6Var.b, e5eVar, g2dVar, null, null, null, false, null);
                    return;
                } else if ("URL_EXPIRED".equalsIgnoreCase(tL_error7.text)) {
                    dd6.d().I(R.raw.error, fj6.M0(2131753083, null), fj6.M0(2131753084, null)).j();
                    return;
                } else {
                    dd6.d().g0(tL_error7, false);
                    return;
                }
            case 28:
                b(obj, obj2);
                return;
            default:
                mk7 mk7Var = (mk7) this.b;
                nbf nbfVar3 = (nbf) this.c;
                odd oddVar = (odd) obj;
                Object obj4 = (TLRPC.TL_error) obj2;
                if (oddVar == null) {
                    nbfVar3.a(null, obj4);
                    return;
                }
                ArrayList arrayList17 = new ArrayList(oddVar.chats.size());
                mk7Var.h4(oddVar.chats, true);
                ArrayList<bxb> arrayList18 = oddVar.chats;
                int size8 = arrayList18.size();
                while (i2 < size8) {
                    bxb bxbVar2 = arrayList18.get(i2);
                    i2++;
                    bxb bxbVar3 = bxbVar2;
                    if (bxbVar3.creator && !qe2.p0(bxbVar3) && !qe2.Y(bxbVar3)) {
                        arrayList17.add(bxbVar3);
                    }
                }
                nbfVar3.a(arrayList17, null);
                return;
        }
    }

    public /* synthetic */ kg2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
