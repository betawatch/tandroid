// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_sendScheduledMessages;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dl1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        suc sucVar;
        co1 co1Var;
        t7c t7cVar;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        TLRPC.Chat N0;
        tz1 tz1Var;
        byte b = this.a;
        byte b2 = 2;
        fi7 fi7Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ll1) obj2).k0((String) obj);
                break;
            case 1:
                pm1 pm1Var = (pm1) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                pm1Var.t0 = tL_premium_boostsStatus;
                if (tL_premium_boostsStatus != null) {
                    pm1Var.u0 = tL_premium_boostsStatus.level;
                }
                yuc yucVar = pm1Var.a1;
                if (yucVar != null && (sucVar = yucVar.j3) != null) {
                    sucVar.O(true);
                    break;
                }
                break;
            case 2:
                ((pm1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
            case 3:
                sm1 sm1Var = (sm1) obj2;
                rm1 rm1Var = (rm1) obj;
                eg2 eg2Var = sm1Var.a;
                rm1 rm1Var2 = sm1Var.E;
                if (rm1Var == rm1Var2) {
                    rm1Var2.n.c(false);
                    rm1 rm1Var3 = sm1Var.E;
                    if (!rm1Var3.g) {
                        TLObject tLObject = rm1Var3.o;
                        eg2 eg2Var2 = sm1Var.a;
                        if (eg2Var2.getDelegate() != null) {
                            eg2Var2.getDelegate().C1(eg2Var2, tLObject, true);
                        }
                    } else if (eg2Var.getDelegate() != null) {
                        eg2Var.getDelegate().g2();
                    }
                }
                sm1Var.E = null;
                sm1Var.F = null;
                sm1Var.A = false;
                sm1Var.z = false;
                sm1Var.x.c(false);
                VelocityTracker velocityTracker = sm1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    sm1Var.C = null;
                    break;
                }
                break;
            case 4:
                fo1 fo1Var = (fo1) obj2;
                if (fo1Var.g0 == ((fi7) obj) && (co1Var = fo1Var.o0) != null) {
                    co1Var.z0(fo1Var);
                    break;
                }
                break;
            case 5:
                yx1 yx1Var = (yx1) obj2;
                t7c[] t7cVarArr = (t7c[]) obj;
                if (!yx1Var.rc && (t7cVar = t7cVarArr[0]) != null) {
                    t7cVarArr[0] = null;
                    if (yx1Var.C0 == t7cVar) {
                        yx1Var.C0 = null;
                    }
                    cn.F2(t7cVar);
                    break;
                }
                break;
            case 6:
                yx1 yx1Var2 = (yx1) obj2;
                eg2 eg2Var3 = (eg2) obj;
                eg2Var3.getLocationInWindow(new int[2]);
                yx1Var2.S1.setTranslationY(eg2Var3.getTimeY() + ((r0[1] - r1.getTop()) - cn.M(120.0f)));
                yx1Var2.S1.q(0.0f, ((((-cn.M(16.0f)) + r0[0]) + eg2Var3.X9) + eg2Var3.V9) - (eg2Var3.Y9 / 2.0f));
                yx1Var2.S1.y();
                break;
            case 7:
                ((dx0) obj2).a((TLRPC.User) obj);
                break;
            case 8:
                yx1 yx1Var3 = (yx1) obj2;
                yx1Var3.getClass();
                yx1Var3.presentFragment(ProfileActivity.m3(((TLRPC.User[]) obj)[0].id));
                break;
            case 9:
                ((yx1) obj2).x9((TLRPC.TL_inlineBotWebView) obj);
                break;
            case 10:
                ((yx1) obj2).Ka((g76) obj);
                break;
            case 11:
                yx1 yx1Var4 = (yx1) obj2;
                m31.r(yx1Var4.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) obj).url), yx1Var4.D8 == 0, false);
                break;
            case 12:
                ((yx1) obj2).C9((TLMethod_messages_sendScheduledMessages) obj);
                break;
            case 13:
                yx1 yx1Var5 = (yx1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                yx1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    el.t0(xo6.M0(2131744826, null), yx1Var5);
                    break;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    el.t0(xo6.M0(2131753908, null), yx1Var5);
                    break;
                } else {
                    el.t0(tL_error.text, yx1Var5);
                    break;
                }
            case 14:
                yx1 yx1Var6 = (yx1) obj2;
                int[] iArr = (int[]) obj;
                if (iArr[0] != 0) {
                    yx1Var6.getConnectionsManager().cancelRequest(iArr[0], true);
                    iArr[0] = 0;
                    break;
                }
                break;
            case 15:
                ((yx1) obj2).F6((lr1) obj);
                break;
            case 16:
                ((yx1) obj2).Ha((TLRPC.Chat) obj);
                break;
            case 17:
                mv6 mv6Var = (mv6) obj2;
                o oVar = (o) obj;
                if (mv6Var.m() == 1 && mv6Var.n(0) != null && ((ArrayList) mv6Var.n(0)).size() == 1) {
                    fi7Var = (fi7) ((ArrayList) mv6Var.n(0)).get(0);
                }
                if (fi7Var != null && (message = fi7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < fi7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = fi7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            cn.g3(new dl1(oVar, fi7Var.k.media.webpage, (byte) 18));
                            break;
                        }
                    }
                }
                cn.g3(new zq1(oVar, (byte) 4));
                break;
            case 18:
                ((o) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                break;
            case 19:
                yx1 yx1Var7 = (yx1) obj2;
                View view = (View) obj;
                if (yx1Var7.getParentActivity() != null) {
                    yx1Var7.d1.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
                    yx1Var7.d1.l(yx1Var7.P, null);
                    yx1Var7.d1.s(16.0f);
                    yx1Var7.d1.r(true);
                    yx1Var7.d1.v(xo6.M0(2131753057, null));
                    yx1Var7.d1.p(0.0f, 96.0f);
                    yx1Var7.d1.setTranslationY(cn.M(10.0f) + ((view.getTop() - yx1Var7.ib) - yx1Var7.q1.getHeight()));
                    yx1Var7.q1.addView(yx1Var7.d1, mgf.e(-1, 100, 87));
                    ws5 ws5Var = yx1Var7.d1;
                    ws5Var.u0 = new d10(yx1Var7, b2);
                    ws5Var.y();
                    ys5.x.b();
                    break;
                }
                break;
            case 20:
                ((yx1) obj2).q1.removeView((dv1) obj);
                break;
            case 21:
                fi7 fi7Var2 = (fi7) obj;
                yx1 yx1Var8 = ((zs1) obj2).s;
                SparseArray[] sparseArrayArr = yx1Var8.K6;
                fi7 fi7Var3 = (fi7) sparseArrayArr[0].get(fi7Var2.i1());
                if (fi7Var3 != null && fi7Var3 != fi7Var2) {
                    fi7 fi7Var4 = (fi7) sparseArrayArr[0].get(fi7Var2.i1());
                    fi7Var4.k.reactions = fi7Var2.k.reactions;
                    fi7Var2 = fi7Var4;
                }
                yx1Var8.md(fi7Var2, true);
                lm9.f();
                break;
            case 22:
                fo1 fo1Var2 = (fo1) obj;
                yx1 yx1Var9 = ((aw1) ((xv1) obj2).f).a.U;
                int i2 = yx1.Xd;
                yx1Var9.ob();
                fo1Var2.getMessageObject().r = false;
                fo1Var2.invalidate();
                break;
            case 23:
                ws5 ws5Var2 = (ws5) obj;
                yx1 yx1Var10 = ((ix1) obj2).a;
                yx1Var10.q1.removeView(ws5Var2);
                if (ws5Var2 == yx1Var10.T1) {
                    yx1Var10.T1 = null;
                    break;
                }
                break;
            case 24:
                Long l = (Long) obj;
                yx1 yx1Var11 = ((cx1) obj2).U2.a;
                String str = (l.longValue() >= 0 || (N0 = yx1Var11.getMessagesController().N0(Long.valueOf(-l.longValue()))) == null) ? "" : N0.title;
                y50.w(TextUtils.isEmpty(str) ? xo6.M0(2131745741, null) : xo6.a0(null, null, 2131745742, str), d61.b0(yx1Var11), R.raw.contact_check, 36);
                break;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                float f = ChatActivityEnterView.s9;
                ((my1) obj).run();
                nnf.c(chatActivityEnterView.U, chatActivityEnterView.I3);
                break;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                float f2 = ChatActivityEnterView.s9;
                if (chatActivityEnterView2.T3 == tL_document && (tz1Var = chatActivityEnterView2.i1) != null && tz1Var.getVisibility() == 0) {
                    chatActivityEnterView2.C5 = true;
                    chatActivityEnterView2.H1();
                    chatActivityEnterView2.C5 = false;
                    break;
                }
                break;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                float f3 = ChatActivityEnterView.s9;
                el.I(chatActivityEnterView3.G3, chatActivityEnterView3.H3.a(), new fxd(obj, (byte) 17), chatActivityEnterView3.N4);
                break;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                g76 g76Var = (g76) obj;
                float f4 = ChatActivityEnterView.s9;
                if (chatActivityEnterView4.Q8 == g76Var) {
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
