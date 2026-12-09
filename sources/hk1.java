// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vvb vvbVar;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        TLRPC.Chat M0;
        dy1 dy1Var;
        byte b = this.a;
        byte b2 = 2;
        pa7 pa7Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((vk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
            case 1:
                yk1 yk1Var = (yk1) obj2;
                xk1 xk1Var = (xk1) obj;
                vd2 vd2Var = yk1Var.a;
                xk1 xk1Var2 = yk1Var.E;
                if (xk1Var == xk1Var2) {
                    xk1Var2.n.c(false);
                    xk1 xk1Var3 = yk1Var.E;
                    if (!xk1Var3.g) {
                        TLObject tLObject = xk1Var3.o;
                        vd2 vd2Var2 = yk1Var.a;
                        if (vd2Var2.getDelegate() != null) {
                            vd2Var2.getDelegate().G1(vd2Var2, tLObject, true);
                        }
                    } else if (vd2Var.getDelegate() != null) {
                        vd2Var.getDelegate().l2();
                    }
                }
                yk1Var.E = null;
                yk1Var.F = null;
                yk1Var.A = false;
                yk1Var.z = false;
                yk1Var.x.c(false);
                VelocityTracker velocityTracker = yk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    yk1Var.C = null;
                    break;
                }
                break;
            case 2:
                pm1 pm1Var = (pm1) obj2;
                pm1Var.f1.j(pm1Var, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                break;
            case 3:
                pm1 pm1Var2 = (pm1) obj2;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = pm1Var2.getMessageObject().f1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(pm1Var2.H).sendRequestTyped(tL_resolveStarGiftOffer, new pg2((Object) pm1Var2, obj, (byte) 4));
                break;
            case 4:
                m41.b0((e) obj2).g0((TLRPC.TL_error) obj, false);
                break;
            case 5:
                kw1 kw1Var = (kw1) obj2;
                vvb[] vvbVarArr = (vvb[]) obj;
                if (!kw1Var.ic && (vvbVar = vvbVarArr[0]) != null) {
                    vvbVarArr[0] = null;
                    if (kw1Var.y0 == vvbVar) {
                        kw1Var.y0 = null;
                    }
                    bm.E2(vvbVar);
                    break;
                }
                break;
            case 6:
                kw1 kw1Var2 = (kw1) obj2;
                vd2 vd2Var3 = (vd2) obj;
                vd2Var3.getLocationInWindow(new int[2]);
                kw1Var2.O1.setTranslationY(vd2Var3.getTimeY() + ((r0[1] - r1.getTop()) - bm.M(120.0f)));
                kw1Var2.O1.p(0.0f, ((((-bm.M(16.0f)) + r0[0]) + vd2Var3.R9) + vd2Var3.P9) - (vd2Var3.S9 / 2.0f));
                kw1Var2.O1.w();
                break;
            case 7:
                ((qv0) obj2).a((TLRPC.User) obj);
                break;
            case 8:
                ((kw1) obj2).q9((TLRPC.TL_inlineBotWebView) obj);
                break;
            case 9:
                kw1 kw1Var3 = (kw1) obj2;
                kw1Var3.getClass();
                kw1Var3.presentFragment(ProfileActivity.a3(((TLRPC.User[]) obj)[0].id));
                break;
            case 10:
                ((kw1) obj2).Da((wz5) obj);
                break;
            case 11:
                kw1 kw1Var4 = (kw1) obj2;
                v11.r(kw1Var4.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) obj).url), kw1Var4.y8 == 0, false);
                break;
            case 12:
                ((kw1) obj2).v9((TLRPC.TL_messages_sendScheduledMessages) obj);
                break;
            case 13:
                kw1 kw1Var5 = (kw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                kw1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    dk.t0(kh6.M0(2131744966, null), kw1Var5);
                    break;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    dk.t0(kh6.M0(2131753940, null), kw1Var5);
                    break;
                } else {
                    dk.t0(tL_error.text, kw1Var5);
                    break;
                }
            case 14:
                ((kw1) obj2).z6((up1) obj);
                break;
            case 15:
                kw1 kw1Var6 = (kw1) obj2;
                int[] iArr = (int[]) obj;
                if (iArr[0] != 0) {
                    kw1Var6.getConnectionsManager().cancelRequest(iArr[0], true);
                    iArr[0] = 0;
                    break;
                }
                break;
            case 16:
                ((kw1) obj2).Aa((TLRPC.Chat) obj);
                break;
            case 17:
                wn6 wn6Var = (wn6) obj2;
                p pVar = (p) obj;
                if (wn6Var.m() == 1 && wn6Var.n(0) != null && ((ArrayList) wn6Var.n(0)).size() == 1) {
                    pa7Var = (pa7) ((ArrayList) wn6Var.n(0)).get(0);
                }
                if (pa7Var != null && (message = pa7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < pa7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = pa7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            bm.f3(new hk1(pVar, pa7Var.k.media.webpage, (byte) 18));
                            break;
                        }
                    }
                }
                bm.f3(new wj1(pVar, (byte) 5));
                break;
            case 18:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                break;
            case 19:
                kw1 kw1Var7 = (kw1) obj2;
                View view = (View) obj;
                if (kw1Var7.getParentActivity() != null) {
                    kw1Var7.Z0.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    kw1Var7.Z0.l(kw1Var7.L);
                    kw1Var7.Z0.r(16.0f);
                    kw1Var7.Z0.q(true);
                    kw1Var7.Z0.u(kh6.M0(2131753088, null));
                    kw1Var7.Z0.o(0.0f, 96.0f);
                    kw1Var7.Z0.setTranslationY(bm.M(10.0f) + ((view.getTop() - kw1Var7.Za) - kw1Var7.m1.getHeight()));
                    kw1Var7.m1.addView(kw1Var7.Z0, k1f.e(-1, 100, 87));
                    yl5 yl5Var = kw1Var7.Z0;
                    yl5Var.r0 = new xz(kw1Var7, b2);
                    yl5Var.w();
                    am5.x.b();
                    break;
                }
                break;
            case 20:
                ((kw1) obj2).m1.removeView((qt1) obj);
                break;
            case 21:
                pa7 pa7Var2 = (pa7) obj;
                kw1 kw1Var8 = ((kr1) obj2).s;
                SparseArray[] sparseArrayArr = kw1Var8.G6;
                pa7 pa7Var3 = (pa7) sparseArrayArr[0].get(pa7Var2.f1());
                if (pa7Var3 != null && pa7Var3 != pa7Var2) {
                    pa7 pa7Var4 = (pa7) sparseArrayArr[0].get(pa7Var2.f1());
                    pa7Var4.k.reactions = pa7Var2.k.reactions;
                    pa7Var2 = pa7Var4;
                }
                kw1Var8.ad(pa7Var2, true);
                xc9.f();
                break;
            case 22:
                pm1 pm1Var3 = (pm1) obj;
                kw1 kw1Var9 = ((ou1) ((lu1) obj2).f).a.R;
                int i2 = kw1.Md;
                kw1Var9.hb();
                pm1Var3.getMessageObject().r = false;
                pm1Var3.invalidate();
                break;
            case 23:
                yl5 yl5Var2 = (yl5) obj;
                kw1 kw1Var10 = ((uv1) obj2).a;
                kw1Var10.m1.removeView(yl5Var2);
                if (yl5Var2 == kw1Var10.P1) {
                    kw1Var10.P1 = null;
                    break;
                }
                break;
            case 24:
                Long l = (Long) obj;
                kw1 kw1Var11 = ((ov1) obj2).R2.a;
                String str = (l.longValue() >= 0 || (M0 = kw1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                k10.v(TextUtils.isEmpty(str) ? kh6.M0(2131745846, null) : kh6.a0(null, null, 2131745847, str), m41.b0(kw1Var11), R.raw.contact_check, 36);
                break;
            case 25:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.W7;
                ((xw1) obj).run();
                j8f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                break;
            case 26:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.W7;
                if (chatActivityEnterView2.Q3 == tL_document && (dy1Var = chatActivityEnterView2.f1) != null && dy1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.A1();
                    chatActivityEnterView2.z5 = false;
                    break;
                }
                break;
            case 27:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.W7;
                dk.I(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new oo6((mx1) obj), chatActivityEnterView3.K4);
                break;
            case 28:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                wz5 wz5Var = (wz5) obj;
                int i6 = ChatActivityEnterView.W7;
                if (chatActivityEnterView4.w7 == wz5Var) {
                    chatActivityEnterView4.w7 = null;
                    break;
                }
                break;
            default:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.W7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                break;
        }
    }
}
