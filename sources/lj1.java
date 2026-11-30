// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lj1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        frb frbVar;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        TLRPC.Chat M0;
        uw1 uw1Var;
        byte b = this.a;
        a77 a77Var = null;
        char c = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                oj1 oj1Var = (oj1) obj2;
                nj1 nj1Var = (nj1) obj;
                fc2 fc2Var = oj1Var.a;
                nj1 nj1Var2 = oj1Var.E;
                if (nj1Var == nj1Var2) {
                    nj1Var2.n.c(false);
                    nj1 nj1Var3 = oj1Var.E;
                    if (!nj1Var3.g) {
                        TLObject tLObject = nj1Var3.o;
                        fc2 fc2Var2 = oj1Var.a;
                        if (fc2Var2.getDelegate() != null) {
                            fc2Var2.getDelegate().F1(fc2Var2, tLObject, true);
                        }
                    } else if (fc2Var.getDelegate() != null) {
                        fc2Var.getDelegate().k2();
                    }
                }
                oj1Var.E = null;
                oj1Var.F = null;
                oj1Var.A = false;
                oj1Var.z = false;
                oj1Var.x.c(false);
                VelocityTracker velocityTracker = oj1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    oj1Var.C = null;
                    break;
                }
                break;
            case 1:
                fl1 fl1Var = (fl1) obj2;
                fl1Var.g1.l(fl1Var, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                break;
            case 2:
                fl1 fl1Var2 = (fl1) obj2;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = fl1Var2.getMessageObject().e1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(fl1Var2.I).sendRequestTyped(tL_resolveStarGiftOffer, new af2((Object) fl1Var2, obj, (byte) 4));
                break;
            case 3:
                e31.b0((e) obj2).g0((TLRPC.TL_error) obj, false);
                break;
            case 4:
                cv1 cv1Var = (cv1) obj2;
                frb[] frbVarArr = (frb[]) obj;
                if (!cv1Var.dc && (frbVar = frbVarArr[0]) != null) {
                    frbVarArr[0] = null;
                    if (cv1Var.y0 == frbVar) {
                        cv1Var.y0 = null;
                    }
                    hl.C2(frbVar);
                    break;
                }
                break;
            case 5:
                cv1 cv1Var2 = (cv1) obj2;
                fc2 fc2Var3 = (fc2) obj;
                fc2Var3.getLocationInWindow(new int[2]);
                cv1Var2.O1.setTranslationY(fc2Var3.getTimeY() + ((r0[1] - r3.getTop()) - hl.M(120.0f)));
                cv1Var2.O1.p(0.0f, ((((-hl.M(16.0f)) + r0[0]) + fc2Var3.P9) + fc2Var3.N9) - (fc2Var3.Q9 / 2.0f));
                cv1Var2.O1.w();
                break;
            case 6:
                cv1 cv1Var3 = (cv1) obj2;
                cv1Var3.getClass();
                cv1Var3.presentFragment(ProfileActivity.P2(((TLRPC.User[]) obj)[0].id));
                break;
            case 7:
                ((cv1) obj2).p9((TLRPC.TL_inlineBotWebView) obj);
                break;
            case 8:
                ((hu0) obj2).a((TLRPC.User) obj);
                break;
            case 9:
                cv1 cv1Var4 = (cv1) obj2;
                n01.r(cv1Var4.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) obj).url), cv1Var4.y8 == 0, false);
                break;
            case 10:
                ((cv1) obj2).Ca((jw5) obj);
                break;
            case 11:
                ((cv1) obj2).u9((TLRPC.TL_messages_sendScheduledMessages) obj);
                break;
            case 12:
                cv1 cv1Var5 = (cv1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                cv1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    jj.t0(xd6.M0(2131745022, null), cv1Var5);
                    break;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    jj.t0(xd6.M0(2131753940, null), cv1Var5);
                    break;
                } else {
                    jj.t0(tL_error.text, cv1Var5);
                    break;
                }
            case 13:
                ((cv1) obj2).y6((ko1) obj);
                break;
            case 14:
                cv1 cv1Var6 = (cv1) obj2;
                int[] iArr = (int[]) obj;
                if (iArr[0] != 0) {
                    cv1Var6.getConnectionsManager().cancelRequest(iArr[0], true);
                    iArr[0] = 0;
                    break;
                }
                break;
            case 15:
                ((cv1) obj2).za((TLRPC.Chat) obj);
                break;
            case 16:
                ik6 ik6Var = (ik6) obj2;
                p pVar = (p) obj;
                if (ik6Var.m() == 1 && ik6Var.n(0) != null && ((ArrayList) ik6Var.n(0)).size() == 1) {
                    a77Var = (a77) ((ArrayList) ik6Var.n(0)).get(0);
                }
                if (a77Var != null && (message = a77Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < a77Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = a77Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            hl.d3(new lj1(pVar, a77Var.k.media.webpage, (byte) 17));
                            break;
                        }
                    }
                }
                hl.d3(new io1(pVar, c == true ? 1 : 0));
                break;
            case 17:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                break;
            case 18:
                cv1 cv1Var7 = (cv1) obj2;
                View view = (View) obj;
                if (cv1Var7.getParentActivity() != null) {
                    cv1Var7.Z0.setPadding(hl.M(7.33f), 0, hl.M(7.33f), 0);
                    cv1Var7.Z0.l(cv1Var7.L);
                    cv1Var7.Z0.r(16.0f);
                    cv1Var7.Z0.q(true);
                    cv1Var7.Z0.u(xd6.M0(2131753087, null));
                    cv1Var7.Z0.o(0.0f, 96.0f);
                    cv1Var7.Z0.setTranslationY(hl.M(10.0f) + ((view.getTop() - cv1Var7.Za) - cv1Var7.m1.getHeight()));
                    cv1Var7.m1.addView(cv1Var7.Z0, rwe.e(-1, 100, 87));
                    ni5 ni5Var = cv1Var7.Z0;
                    ni5Var.r0 = new my(cv1Var7, (byte) 28);
                    ni5Var.w();
                    pi5.x.b();
                    break;
                }
                break;
            case 19:
                ((cv1) obj2).m1.removeView((is1) obj);
                break;
            case 20:
                a77 a77Var2 = (a77) obj;
                cv1 cv1Var8 = ((aq1) obj2).s;
                SparseArray[] sparseArrayArr = cv1Var8.G6;
                a77 a77Var3 = (a77) sparseArrayArr[0].get(a77Var2.e1());
                if (a77Var3 != null && a77Var3 != a77Var2) {
                    a77 a77Var4 = (a77) sparseArrayArr[0].get(a77Var2.e1());
                    a77Var4.k.reactions = a77Var2.k.reactions;
                    a77Var2 = a77Var4;
                }
                cv1Var8.Xc(a77Var2, true);
                g89.f();
                break;
            case 21:
                fl1 fl1Var3 = (fl1) obj;
                cv1 cv1Var9 = ((gt1) ((dt1) obj2).f).a.R;
                int i2 = cv1.Ed;
                cv1Var9.gb();
                fl1Var3.getMessageObject().r = false;
                fl1Var3.invalidate();
                break;
            case 22:
                ni5 ni5Var2 = (ni5) obj;
                cv1 cv1Var10 = ((mu1) obj2).a;
                cv1Var10.m1.removeView(ni5Var2);
                if (ni5Var2 == cv1Var10.P1) {
                    cv1Var10.P1 = null;
                    break;
                }
                break;
            case 23:
                Long l = (Long) obj;
                cv1 cv1Var11 = ((gu1) obj2).V2.a;
                String str = (l.longValue() >= 0 || (M0 = cv1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                b00.v(TextUtils.isEmpty(str) ? xd6.M0(2131745901, null) : xd6.a0(null, null, 2131745902, str), e31.b0(cv1Var11), R.raw.contact_check, 36);
                break;
            case 24:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.X7;
                ((pv1) obj).run();
                o3f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                break;
            case 25:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.X7;
                if (chatActivityEnterView2.Q3 == tL_document && (uw1Var = chatActivityEnterView2.f1) != null && uw1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.B1();
                    chatActivityEnterView2.z5 = false;
                    break;
                }
                break;
            case 26:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.X7;
                jj.J(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new pdd(obj, (byte) 18), chatActivityEnterView3.K4);
                break;
            case 27:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                jw5 jw5Var = (jw5) obj;
                int i6 = ChatActivityEnterView.X7;
                if (chatActivityEnterView4.x7 == jw5Var) {
                    chatActivityEnterView4.x7 = null;
                    break;
                }
                break;
            case 28:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.X7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                break;
            default:
                ((orc) obj2).setPillAlpha(1.0f);
                hl.C2((FrameLayout) obj);
                break;
        }
    }
}
