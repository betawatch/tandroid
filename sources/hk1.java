// default package

import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        im1 im1Var;
        exb exbVar;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        TLRPC.Chat M0;
        zx1 zx1Var;
        byte b = this.a;
        byte b2 = 2;
        xa7 xa7Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((vk1) obj2).E((TLRPC.TL_payments_starsRevenueStats) obj);
                break;
            case 1:
                yk1 yk1Var = (yk1) obj2;
                xk1 xk1Var = (xk1) obj;
                yd2 yd2Var = yk1Var.a;
                xk1 xk1Var2 = yk1Var.E;
                if (xk1Var == xk1Var2) {
                    xk1Var2.n.c(false);
                    xk1 xk1Var3 = yk1Var.E;
                    if (!xk1Var3.g) {
                        TLObject tLObject = xk1Var3.o;
                        yd2 yd2Var2 = yk1Var.a;
                        if (yd2Var2.getDelegate() != null) {
                            yd2Var2.getDelegate().V1(yd2Var2, tLObject, true);
                        }
                    } else if (yd2Var.getDelegate() != null) {
                        yd2Var.getDelegate().z2();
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
                lm1 lm1Var = (lm1) obj2;
                if (lm1Var.d0 == ((xa7) obj) && (im1Var = lm1Var.l0) != null) {
                    im1Var.I(lm1Var);
                    break;
                }
                break;
            case 3:
                gw1 gw1Var = (gw1) obj2;
                exb[] exbVarArr = (exb[]) obj;
                if (!gw1Var.lc && (exbVar = exbVarArr[0]) != null) {
                    exbVarArr[0] = null;
                    if (gw1Var.y0 == exbVar) {
                        gw1Var.y0 = null;
                    }
                    bm.E2(exbVar);
                    break;
                }
                break;
            case 4:
                gw1 gw1Var2 = (gw1) obj2;
                yd2 yd2Var3 = (yd2) obj;
                yd2Var3.getLocationInWindow(new int[2]);
                gw1Var2.O1.setTranslationY(yd2Var3.getTimeY() + ((r0[1] - r1.getTop()) - bm.M(120.0f)));
                gw1Var2.O1.p(0.0f, ((((-bm.M(16.0f)) + r0[0]) + yd2Var3.U9) + yd2Var3.S9) - (yd2Var3.V9 / 2.0f));
                gw1Var2.O1.w();
                break;
            case 5:
                ((qv0) obj2).a((TLRPC.User) obj);
                break;
            case 6:
                ((gw1) obj2).n9((TLRPC.TL_inlineBotWebView) obj);
                break;
            case 7:
                gw1 gw1Var3 = (gw1) obj2;
                gw1Var3.getClass();
                gw1Var3.presentFragment(ProfileActivity.b3(((TLRPC.User[]) obj)[0].id));
                break;
            case 8:
                ((gw1) obj2).Aa((q06) obj);
                break;
            case 9:
                gw1 gw1Var4 = (gw1) obj2;
                v11.r(gw1Var4.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) obj).url), gw1Var4.y8 == 0, false);
                break;
            case 10:
                ((gw1) obj2).s9((TLRPC.TL_messages_sendScheduledMessages) obj);
                break;
            case 11:
                gw1 gw1Var5 = (gw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                gw1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    dk.t0(fi6.M0(2131744936, null), gw1Var5);
                    break;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    dk.t0(fi6.M0(2131753940, null), gw1Var5);
                    break;
                } else {
                    dk.t0(tL_error.text, gw1Var5);
                    break;
                }
            case 12:
                ((gw1) obj2).y6((rp1) obj);
                break;
            case 13:
                gw1 gw1Var6 = (gw1) obj2;
                int[] iArr = (int[]) obj;
                if (iArr[0] != 0) {
                    gw1Var6.getConnectionsManager().cancelRequest(iArr[0], true);
                    iArr[0] = 0;
                    break;
                }
                break;
            case 14:
                ((gw1) obj2).xa((TLRPC.Chat) obj);
                break;
            case 15:
                ro6 ro6Var = (ro6) obj2;
                p pVar = (p) obj;
                if (ro6Var.m() == 1 && ro6Var.n(0) != null && ((ArrayList) ro6Var.n(0)).size() == 1) {
                    xa7Var = (xa7) ((ArrayList) ro6Var.n(0)).get(0);
                }
                if (xa7Var != null && (message = xa7Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < xa7Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = xa7Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            bm.f3(new hk1(pVar, xa7Var.k.media.webpage, (byte) 16));
                            break;
                        }
                    }
                }
                bm.f3(new hp1(pVar, (byte) 3));
                break;
            case 16:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                break;
            case 17:
                gw1 gw1Var7 = (gw1) obj2;
                View view = (View) obj;
                if (gw1Var7.getParentActivity() != null) {
                    gw1Var7.Z0.setPadding(bm.M(7.33f), 0, bm.M(7.33f), 0);
                    gw1Var7.Z0.l(gw1Var7.L);
                    gw1Var7.Z0.r(16.0f);
                    gw1Var7.Z0.q(true);
                    gw1Var7.Z0.u(fi6.M0(2131753089, null));
                    gw1Var7.Z0.o(0.0f, 96.0f);
                    gw1Var7.Z0.setTranslationY(bm.M(10.0f) + ((view.getTop() - gw1Var7.cb) - gw1Var7.m1.getHeight()));
                    gw1Var7.m1.addView(gw1Var7.Z0, x2f.e(-1, 100, 87));
                    sm5 sm5Var = gw1Var7.Z0;
                    sm5Var.r0 = new xz(gw1Var7, b2);
                    sm5Var.w();
                    um5.x.b();
                    break;
                }
                break;
            case 18:
                ((gw1) obj2).m1.removeView((nt1) obj);
                break;
            case 19:
                xa7 xa7Var2 = (xa7) obj;
                gw1 gw1Var8 = ((gr1) obj2).s;
                SparseArray[] sparseArrayArr = gw1Var8.G6;
                xa7 xa7Var3 = (xa7) sparseArrayArr[0].get(xa7Var2.f1());
                if (xa7Var3 != null && xa7Var3 != xa7Var2) {
                    xa7 xa7Var4 = (xa7) sparseArrayArr[0].get(xa7Var2.f1());
                    xa7Var4.k.reactions = xa7Var2.k.reactions;
                    xa7Var2 = xa7Var4;
                }
                gw1Var8.Zc(xa7Var2, true);
                qd9.f();
                break;
            case 20:
                lm1 lm1Var2 = (lm1) obj;
                gw1 gw1Var9 = ((ku1) ((hu1) obj2).f).a.R;
                int i2 = gw1.Pd;
                gw1Var9.eb();
                lm1Var2.getMessageObject().r = false;
                lm1Var2.invalidate();
                break;
            case 21:
                sm5 sm5Var2 = (sm5) obj;
                gw1 gw1Var10 = ((qv1) obj2).a;
                gw1Var10.m1.removeView(sm5Var2);
                if (sm5Var2 == gw1Var10.P1) {
                    gw1Var10.P1 = null;
                    break;
                }
                break;
            case 22:
                Long l = (Long) obj;
                gw1 gw1Var11 = ((kv1) obj2).R2.a;
                String str = (l.longValue() >= 0 || (M0 = gw1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                o40.w(TextUtils.isEmpty(str) ? fi6.M0(2131745822, null) : fi6.a0(null, null, 2131745823, str), m41.b0(gw1Var11), R.raw.contact_check, 36);
                break;
            case 23:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.U7;
                ((uw1) obj).run();
                u9f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                break;
            case 24:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.U7;
                if (chatActivityEnterView2.Q3 == tL_document && (zx1Var = chatActivityEnterView2.f1) != null && zx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.A1();
                    chatActivityEnterView2.z5 = false;
                    break;
                }
                break;
            case 25:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.U7;
                dk.I(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new rjd((ix1) obj), chatActivityEnterView3.K4);
                break;
            case 26:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                q06 q06Var = (q06) obj;
                int i6 = ChatActivityEnterView.U7;
                if (chatActivityEnterView4.u7 == q06Var) {
                    chatActivityEnterView4.u7 = null;
                    break;
                }
                break;
            case 27:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.U7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                break;
            case 28:
                ((nxc) obj2).setPillAlpha(1.0f);
                bm.E2((FrameLayout) obj);
                break;
            default:
                ((pxc) obj2).a((uo3) obj);
                break;
        }
    }
}
