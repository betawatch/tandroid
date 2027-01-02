// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qi1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        jgf jgfVar;
        ml1 ml1Var;
        nue nueVar;
        a9c a9cVar;
        fec fecVar;
        xcd xcdVar;
        jlb O0;
        fw1 fw1Var;
        byte b = this.a;
        byte b2 = 2;
        n57 n57Var = null;
        Object[] objArr = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xi1 xi1Var = (xi1) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = xi1Var.j0;
                xi1Var.h0 = false;
                if (tLObject != null && xi1Var.getParentActivity() != null) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        xi1Var.P.removeView((View) arrayList.get(i));
                    }
                    arrayList.clear();
                    amd amdVar = (amd) tLObject;
                    int i2 = 0;
                    while (i2 < amdVar.chats.size()) {
                        nb nbVar = new nb(xi1Var.getParentActivity(), new ri1(xi1Var, objArr == true ? 1 : 0), false, 0);
                        nbVar.a(i2 == amdVar.chats.size() - 1, amdVar.chats.get(i2));
                        arrayList.add(nbVar);
                        xi1Var.P.addView(nbVar, f2i.o(-1, 72));
                        i2++;
                    }
                    xi1Var.u0();
                    break;
                }
                break;
            case 1:
                zj1 zj1Var = (zj1) obj2;
                usd usdVar = (usd) obj;
                zj1Var.t0 = usdVar;
                if (usdVar != null) {
                    zj1Var.u0 = usdVar.level;
                }
                ogf ogfVar = zj1Var.a1;
                if (ogfVar != null && (jgfVar = ogfVar.j3) != null) {
                    jgfVar.O(true);
                    break;
                }
                break;
            case 2:
                ((zj1) obj2).E((wrd) obj);
                break;
            case 3:
                ck1 ck1Var = (ck1) obj2;
                bk1 bk1Var = (bk1) obj;
                nb2 nb2Var = ck1Var.a;
                bk1 bk1Var2 = ck1Var.E;
                if (bk1Var == bk1Var2) {
                    bk1Var2.n.c(false);
                    bk1 bk1Var3 = ck1Var.E;
                    if (!bk1Var3.g) {
                        TLObject tLObject2 = bk1Var3.o;
                        nb2 nb2Var2 = ck1Var.a;
                        if (nb2Var2.getDelegate() != null) {
                            nb2Var2.getDelegate().v2(nb2Var2, tLObject2, true);
                        }
                    } else if (nb2Var.getDelegate() != null) {
                        nb2Var.getDelegate().Y2();
                    }
                }
                ck1Var.E = null;
                ck1Var.F = null;
                ck1Var.A = false;
                ck1Var.z = false;
                ck1Var.x.c(false);
                VelocityTracker velocityTracker = ck1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    ck1Var.C = null;
                    break;
                }
                break;
            case 4:
                pl1 pl1Var = (pl1) obj2;
                if (pl1Var.g0 == ((n57) obj) && (ml1Var = pl1Var.o0) != null) {
                    ml1Var.W(pl1Var);
                    break;
                }
                break;
            case 5:
                ku1 ku1Var = (ku1) obj2;
                nue[] nueVarArr = (nue[]) obj;
                if (!ku1Var.sc && (nueVar = nueVarArr[0]) != null) {
                    nueVarArr[0] = null;
                    if (ku1Var.C0 == nueVar) {
                        ku1Var.C0 = null;
                    }
                    pm.F2(nueVar);
                    break;
                }
                break;
            case 6:
                ku1 ku1Var2 = (ku1) obj2;
                nb2 nb2Var3 = (nb2) obj;
                nb2Var3.getLocationInWindow(new int[2]);
                ku1Var2.S1.setTranslationY(nb2Var3.getTimeY() + ((r0[1] - r1.getTop()) - pm.M(120.0f)));
                ku1Var2.S1.q(0.0f, ((((-pm.M(16.0f)) + r0[0]) + nb2Var3.ka) + nb2Var3.ia) - (nb2Var3.la / 2.0f));
                ku1Var2.S1.y();
                break;
            case 7:
                ku1 ku1Var3 = (ku1) obj2;
                ku1Var3.getClass();
                ku1Var3.presentFragment(ProfileActivity.m3(((w8d[]) obj)[0].id));
                break;
            case 8:
                ((ku1) obj2).B9((axb) obj);
                break;
            case 9:
                ((jv0) obj2).a((w8d) obj);
                break;
            case 10:
                ku1 ku1Var4 = (ku1) obj2;
                i4h.r(ku1Var4.getParentActivity(), Uri.parse(((ufb) obj).url), ku1Var4.E8 == 0, false);
                break;
            case 11:
                ((ku1) obj2).G9((ife) obj);
                break;
            case 12:
                ku1 ku1Var5 = (ku1) obj2;
                bvb bvbVar = (bvb) obj;
                ku1Var5.getClass();
                if (bvbVar.text.startsWith("SLOWMODE_WAIT_")) {
                    sk.t0(md6.M0(2131744794, null), ku1Var5);
                    break;
                } else if (bvbVar.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    sk.t0(md6.M0(2131753908, null), ku1Var5);
                    break;
                } else {
                    sk.t0(bvbVar.text, ku1Var5);
                    break;
                }
            case 13:
                ((ku1) obj2).Oa((uv5) obj);
                break;
            case 14:
                ((ku1) obj2).G6((ro1) obj);
                break;
            case 15:
                ku1 ku1Var6 = (ku1) obj2;
                int[] iArr = (int[]) obj;
                if (iArr[0] != 0) {
                    ku1Var6.getConnectionsManager().cancelRequest(iArr[0], true);
                    iArr[0] = 0;
                    break;
                }
                break;
            case 16:
                ((ku1) obj2).La((jlb) obj);
                break;
            case 17:
                xj6 xj6Var = (xj6) obj2;
                p pVar = (p) obj;
                if (xj6Var.m() == 1 && xj6Var.n(0) != null && ((ArrayList) xj6Var.n(0)).size() == 1) {
                    n57Var = (n57) ((ArrayList) xj6Var.n(0)).get(0);
                }
                if (n57Var != null && (a9cVar = n57Var.k) != null && (fecVar = a9cVar.media) != null && (xcdVar = fecVar.webpage) != null && xcdVar.attributes != null) {
                    for (int i3 = 0; i3 < n57Var.k.media.webpage.attributes.size(); i3++) {
                        ycd ycdVar = n57Var.k.media.webpage.attributes.get(i3);
                        if ((ycdVar instanceof ddd) && ((ddd) ycdVar).storyItem != null) {
                            pm.h3(new qi1(pVar, n57Var.k.media.webpage, (byte) 18));
                            break;
                        }
                    }
                }
                pm.h3(new ko1(pVar, (byte) 4));
                break;
            case 18:
                ((p) obj2).a(Boolean.TRUE, (xcd) obj);
                break;
            case 19:
                ku1 ku1Var7 = (ku1) obj2;
                View view = (View) obj;
                if (ku1Var7.getParentActivity() != null) {
                    ku1Var7.d1.setPadding(pm.M(7.33f), 0, pm.M(7.33f), 0);
                    ku1Var7.d1.l(ku1Var7.P, null);
                    ku1Var7.d1.s(16.0f);
                    ku1Var7.d1.r(true);
                    ku1Var7.d1.v(md6.M0(2131753057, null));
                    ku1Var7.d1.p(0.0f, 96.0f);
                    ku1Var7.d1.setTranslationY(pm.M(10.0f) + ((view.getTop() - ku1Var7.jb) - ku1Var7.q1.getHeight()));
                    ku1Var7.q1.addView(ku1Var7.d1, f2i.e(-1, 100, 87));
                    yh5 yh5Var = ku1Var7.d1;
                    yh5Var.u0 = new h00(ku1Var7, b2);
                    yh5Var.y();
                    ai5.x.b();
                    break;
                }
                break;
            case 20:
                ((ku1) obj2).q1.removeView((es1) obj);
                break;
            case 21:
                n57 n57Var2 = (n57) obj;
                ku1 ku1Var8 = ((jq1) obj2).s;
                SparseArray[] sparseArrayArr = ku1Var8.L6;
                n57 n57Var3 = (n57) sparseArrayArr[0].get(n57Var2.j1());
                if (n57Var3 != null && n57Var3 != n57Var2) {
                    n57 n57Var4 = (n57) sparseArrayArr[0].get(n57Var2.j1());
                    n57Var4.k.reactions = n57Var2.k.reactions;
                    n57Var2 = n57Var4;
                }
                ku1Var8.td(n57Var2, true);
                w59.f();
                break;
            case 22:
                pl1 pl1Var2 = (pl1) obj;
                ku1 ku1Var9 = ((ys1) ((tt1) obj2).f).a.U;
                int i4 = ku1.Yd;
                ku1Var9.sb();
                pl1Var2.getMessageObject().r = false;
                pl1Var2.invalidate();
                break;
            case 23:
                yh5 yh5Var2 = (yh5) obj;
                ku1 ku1Var10 = ((wt1) obj2).a;
                ku1Var10.q1.removeView(yh5Var2);
                if (yh5Var2 == ku1Var10.T1) {
                    ku1Var10.T1 = null;
                    break;
                }
                break;
            case 24:
                Long l = (Long) obj;
                ku1 ku1Var11 = ((wt1) ((ut1) obj2).V2).a;
                String str = (l.longValue() >= 0 || (O0 = ku1Var11.getMessagesController().O0(Long.valueOf(-l.longValue()))) == null) ? "" : O0.title;
                b50.w(TextUtils.isEmpty(str) ? md6.M0(2131745711, null) : md6.a0(null, null, 2131745712, str), d41.b0(ku1Var11), R.raw.contact_check, 36);
                break;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                ((xu1) obj).run();
                xai.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                break;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                rsb rsbVar = (rsb) obj;
                float f2 = ChatActivityEnterView.s9;
                if (chatActivityEnterView2.T3 == rsbVar && (fw1Var = chatActivityEnterView2.i1) != null && fw1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.I1();
                    chatActivityEnterView2.C5 = false;
                    break;
                }
                break;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.s9;
                sk.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new mm9(obj, (byte) 19), chatActivityEnterView3.N4);
                break;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                uv5 uv5Var = (uv5) obj;
                float f4 = ChatActivityEnterView.s9;
                if (chatActivityEnterView4.Q8 == uv5Var) {
                    chatActivityEnterView4.Q8 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                float f5 = ChatActivityEnterView.s9;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.d0 = null;
                break;
        }
    }
}
