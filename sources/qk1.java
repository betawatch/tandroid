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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qk1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        avb avbVar;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia;
        TLRPC.WebPage webPage;
        TLRPC.Chat M0;
        yx1 yx1Var;
        byte b = this.a;
        byte b2 = 2;
        k97 k97Var = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                tk1 tk1Var = (tk1) obj2;
                sk1 sk1Var = (sk1) obj;
                qd2 qd2Var = tk1Var.a;
                sk1 sk1Var2 = tk1Var.E;
                if (sk1Var == sk1Var2) {
                    sk1Var2.n.c(false);
                    sk1 sk1Var3 = tk1Var.E;
                    if (!sk1Var3.g) {
                        TLObject tLObject = sk1Var3.o;
                        qd2 qd2Var2 = tk1Var.a;
                        if (qd2Var2.getDelegate() != null) {
                            qd2Var2.getDelegate().E1(qd2Var2, tLObject, true);
                        }
                    } else if (qd2Var.getDelegate() != null) {
                        qd2Var.getDelegate().j2();
                    }
                }
                tk1Var.E = null;
                tk1Var.F = null;
                tk1Var.A = false;
                tk1Var.z = false;
                tk1Var.x.c(false);
                VelocityTracker velocityTracker = tk1Var.C;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    tk1Var.C = null;
                    break;
                }
                break;
            case 1:
                km1 km1Var = (km1) obj2;
                km1Var.f1.j(km1Var, ((TLRPC.TL_messageActionGiftCode) obj).slug);
                break;
            case 2:
                km1 km1Var2 = (km1) obj2;
                TL_payments.TL_resolveStarGiftOffer tL_resolveStarGiftOffer = new TL_payments.TL_resolveStarGiftOffer();
                tL_resolveStarGiftOffer.offer_msg_id = km1Var2.getMessageObject().f1();
                tL_resolveStarGiftOffer.decline = true;
                ConnectionsManager.getInstance(km1Var2.H).sendRequestTyped(tL_resolveStarGiftOffer, new lg2((Object) km1Var2, obj, (byte) 4));
                break;
            case 3:
                h41.b0((e) obj2).g0((TLRPC.TL_error) obj, false);
                break;
            case 4:
                gw1 gw1Var = (gw1) obj2;
                avb[] avbVarArr = (avb[]) obj;
                if (!gw1Var.ic && (avbVar = avbVarArr[0]) != null) {
                    avbVarArr[0] = null;
                    if (gw1Var.y0 == avbVar) {
                        gw1Var.y0 = null;
                    }
                    ul.D2(avbVar);
                    break;
                }
                break;
            case 5:
                gw1 gw1Var2 = (gw1) obj2;
                qd2 qd2Var3 = (qd2) obj;
                qd2Var3.getLocationInWindow(new int[2]);
                gw1Var2.O1.setTranslationY(qd2Var3.getTimeY() + ((r0[1] - r1.getTop()) - ul.M(120.0f)));
                gw1Var2.O1.p(0.0f, ((((-ul.M(16.0f)) + r0[0]) + qd2Var3.R9) + qd2Var3.P9) - (qd2Var3.S9 / 2.0f));
                gw1Var2.O1.w();
                break;
            case 6:
                ((lv0) obj2).a((TLRPC.User) obj);
                break;
            case 7:
                ((gw1) obj2).q9((TLRPC.TL_inlineBotWebView) obj);
                break;
            case 8:
                gw1 gw1Var3 = (gw1) obj2;
                gw1Var3.getClass();
                gw1Var3.presentFragment(ProfileActivity.a3(((TLRPC.User[]) obj)[0].id));
                break;
            case 9:
                ((gw1) obj2).Da((sy5) obj);
                break;
            case 10:
                gw1 gw1Var4 = (gw1) obj2;
                q11.r(gw1Var4.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) obj).url), gw1Var4.y8 == 0, false);
                break;
            case 11:
                ((gw1) obj2).v9((TLRPC.TL_messages_sendScheduledMessages) obj);
                break;
            case 12:
                gw1 gw1Var5 = (gw1) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                gw1Var5.getClass();
                if (tL_error.text.startsWith("SLOWMODE_WAIT_")) {
                    xj.t0(fg6.M0(2131744975, null), gw1Var5);
                    break;
                } else if (tL_error.text.equals("CHAT_SEND_MEDIA_FORBIDDEN")) {
                    xj.t0(fg6.M0(2131753940, null), gw1Var5);
                    break;
                } else {
                    xj.t0(tL_error.text, gw1Var5);
                    break;
                }
            case 13:
                ((gw1) obj2).z6((qp1) obj);
                break;
            case 14:
                gw1 gw1Var6 = (gw1) obj2;
                int[] iArr = (int[]) obj;
                if (iArr[0] != 0) {
                    gw1Var6.getConnectionsManager().cancelRequest(iArr[0], true);
                    iArr[0] = 0;
                    break;
                }
                break;
            case 15:
                ((gw1) obj2).Aa((TLRPC.Chat) obj);
                break;
            case 16:
                qm6 qm6Var = (qm6) obj2;
                p pVar = (p) obj;
                if (qm6Var.m() == 1 && qm6Var.n(0) != null && ((ArrayList) qm6Var.n(0)).size() == 1) {
                    k97Var = (k97) ((ArrayList) qm6Var.n(0)).get(0);
                }
                if (k97Var != null && (message = k97Var.k) != null && (messageMedia = message.media) != null && (webPage = messageMedia.webpage) != null && webPage.attributes != null) {
                    for (int i = 0; i < k97Var.k.media.webpage.attributes.size(); i++) {
                        TLRPC.WebPageAttribute webPageAttribute = k97Var.k.media.webpage.attributes.get(i);
                        if ((webPageAttribute instanceof TLRPC.TL_webPageAttributeStory) && ((TLRPC.TL_webPageAttributeStory) webPageAttribute).storyItem != null) {
                            ul.e3(new qk1(pVar, k97Var.k.media.webpage, (byte) 17));
                            break;
                        }
                    }
                }
                ul.e3(new hp1(pVar, (byte) 3));
                break;
            case 17:
                ((p) obj2).a(Boolean.TRUE, (TLRPC.WebPage) obj);
                break;
            case 18:
                gw1 gw1Var7 = (gw1) obj2;
                View view = (View) obj;
                if (gw1Var7.getParentActivity() != null) {
                    gw1Var7.Z0.setPadding(ul.M(7.33f), 0, ul.M(7.33f), 0);
                    gw1Var7.Z0.l(gw1Var7.L);
                    gw1Var7.Z0.r(16.0f);
                    gw1Var7.Z0.q(true);
                    gw1Var7.Z0.u(fg6.M0(2131753088, null));
                    gw1Var7.Z0.o(0.0f, 96.0f);
                    gw1Var7.Z0.setTranslationY(ul.M(10.0f) + ((view.getTop() - gw1Var7.Za) - gw1Var7.m1.getHeight()));
                    gw1Var7.m1.addView(gw1Var7.Z0, n0f.e(-1, 100, 87));
                    uk5 uk5Var = gw1Var7.Z0;
                    uk5Var.r0 = new rz(gw1Var7, b2);
                    uk5Var.w();
                    wk5.x.b();
                    break;
                }
                break;
            case 19:
                ((gw1) obj2).m1.removeView((mt1) obj);
                break;
            case 20:
                k97 k97Var2 = (k97) obj;
                gw1 gw1Var8 = ((fr1) obj2).s;
                SparseArray[] sparseArrayArr = gw1Var8.G6;
                k97 k97Var3 = (k97) sparseArrayArr[0].get(k97Var2.f1());
                if (k97Var3 != null && k97Var3 != k97Var2) {
                    k97 k97Var4 = (k97) sparseArrayArr[0].get(k97Var2.f1());
                    k97Var4.k.reactions = k97Var2.k.reactions;
                    k97Var2 = k97Var4;
                }
                gw1Var8.ad(k97Var2, true);
                sb9.f();
                break;
            case 21:
                km1 km1Var3 = (km1) obj;
                gw1 gw1Var9 = ((ku1) ((hu1) obj2).f).a.R;
                int i2 = gw1.Md;
                gw1Var9.hb();
                km1Var3.getMessageObject().r = false;
                km1Var3.invalidate();
                break;
            case 22:
                uk5 uk5Var2 = (uk5) obj;
                gw1 gw1Var10 = ((qv1) obj2).a;
                gw1Var10.m1.removeView(uk5Var2);
                if (uk5Var2 == gw1Var10.P1) {
                    gw1Var10.P1 = null;
                    break;
                }
                break;
            case 23:
                Long l = (Long) obj;
                gw1 gw1Var11 = ((kv1) obj2).R2.a;
                String str = (l.longValue() >= 0 || (M0 = gw1Var11.getMessagesController().M0(Long.valueOf(-l.longValue()))) == null) ? "" : M0.title;
                f10.v(TextUtils.isEmpty(str) ? fg6.M0(2131745855, null) : fg6.a0(null, null, 2131745856, str), h41.b0(gw1Var11), R.raw.contact_check, 36);
                break;
            case 24:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                int i3 = ChatActivityEnterView.W7;
                ((tw1) obj).run();
                n7f.c(chatActivityEnterView.R, chatActivityEnterView.F3);
                break;
            case 25:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) obj2;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) obj;
                int i4 = ChatActivityEnterView.W7;
                if (chatActivityEnterView2.Q3 == tL_document && (yx1Var = chatActivityEnterView2.f1) != null && yx1Var.getVisibility() == 0) {
                    chatActivityEnterView2.z5 = true;
                    chatActivityEnterView2.A1();
                    chatActivityEnterView2.z5 = false;
                    break;
                }
                break;
            case 26:
                ChatActivityEnterView chatActivityEnterView3 = (ChatActivityEnterView) obj2;
                int i5 = ChatActivityEnterView.W7;
                xj.I(chatActivityEnterView3.D3, chatActivityEnterView3.E3.a(), new in6((ix1) obj), chatActivityEnterView3.K4);
                break;
            case 27:
                ChatActivityEnterView chatActivityEnterView4 = (ChatActivityEnterView) obj2;
                sy5 sy5Var = (sy5) obj;
                int i6 = ChatActivityEnterView.W7;
                if (chatActivityEnterView4.w7 == sy5Var) {
                    chatActivityEnterView4.w7 = null;
                    break;
                }
                break;
            case 28:
                ChatActivityEnterView chatActivityEnterView5 = (ChatActivityEnterView) obj2;
                int i7 = ChatActivityEnterView.W7;
                chatActivityEnterView5.setFieldText((CharSequence) obj);
                chatActivityEnterView5.a0 = null;
                break;
            default:
                ((kvc) obj2).setPillAlpha(1.0f);
                ul.D2((FrameLayout) obj);
                break;
        }
    }
}
