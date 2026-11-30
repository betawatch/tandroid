// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) obj).h();
                break;
            case 1:
                ((ig7) obj).run();
                break;
            case 2:
                ((p5) obj).dismiss();
                break;
            case 3:
                r6 r6Var = (r6) obj;
                a aVar = r6Var.b;
                r7 r7Var = (r7) view;
                if (!r7Var.t()) {
                    if (!r7Var.v()) {
                        r6Var.o(((Integer) view.getTag()).intValue());
                        break;
                    } else {
                        aVar.C(r7Var.T(true));
                        break;
                    }
                } else if (aVar.v0.a()) {
                    r7Var.U(null, null);
                    break;
                }
                break;
            case 4:
                l9 l9Var = (l9) obj;
                if (l9Var.e.size() != 1) {
                    new j9(l9Var.getContext()).show();
                    break;
                } else {
                    new ty(l9Var.getContext(), null, null, (hw4) l9Var.e.get(0)).show();
                    break;
                }
            case 5:
                eb ebVar = (eb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ebVar.getContext());
                String M0 = sc6.M0(2131742537, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131742538, null);
                alertDialog$Builder.j(sc6.M0(2131747550, null), new ta(ebVar));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                ib ibVar = (ib) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = ibVar.T1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    ibVar.T1 = null;
                }
                ej6 ej6Var = ibVar.V1;
                if (ej6Var != null && ibVar.U1 != null && ej6Var.m() >= ibVar.U1.size()) {
                    ibVar.V1 = null;
                }
                df1 df1Var = ibVar.b2;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = ibVar.T1;
                ej6 ej6Var2 = ibVar.V1;
                yf1 yf1Var = df1Var.a;
                yf1Var.w0 = tL_channelAdminLogEventsFilter2;
                yf1Var.y0 = ej6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && ej6Var2 == null) {
                    yf1Var.J.setSubtitle(sc6.M0(2131751031, null));
                } else {
                    yf1Var.J.setSubtitle(sc6.M0(2131750869, null));
                }
                yf1Var.W0(true);
                ibVar.dismiss();
                break;
            case 7:
                ((nd) obj).dismiss();
                break;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((bh2) view).c(atomicBoolean.get(), true);
                break;
            case 9:
                ((ih3) obj).run();
                break;
            case 10:
                ((es) obj).toggle();
                break;
            case 11:
                nv0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 12:
                ((lz) obj).dismiss();
                break;
            case 13:
                w60 w60Var = (w60) obj;
                if (view != w60Var.e) {
                    int i = ((v60) view).e;
                    if (w60Var.X() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(w60Var.getParentActivity());
                        String M02 = sc6.M0(2131748333, null);
                        hd hdVar2 = alertDialog$Builder2.a;
                        hdVar2.S = M02;
                        hdVar2.U = sc6.a0("AutoDeleteConfirmMessage", null, 2131753850, sc6.c0(i * 60));
                        alertDialog$Builder2.g(sc6.M0(2131752562, null), new wz((byte) 7));
                        alertDialog$Builder2.j(sc6.M0(2131751117, null), new o(w60Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        w60Var.Z(view, true);
                        break;
                    }
                } else {
                    ij.k(w60Var.getParentActivity(), null, new kp9((Object) w60Var, (byte) 8));
                    break;
                }
            case 14:
                ((ob0) obj).i0();
                break;
            case 15:
                ((dc0) obj).b(false);
                break;
            case 16:
                ((my) obj).run();
                break;
            case 17:
                ((my) obj).run();
                break;
            case 18:
                lq0 lq0Var = ((oq0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((hw1) lq0Var).a;
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.c1(keyboardButton);
                break;
            case 19:
                ((oz) obj).run();
                break;
            case 20:
                ((odc) obj).run();
                break;
            case 21:
                ((qr0) obj).w.e0(1);
                break;
            case 22:
                or0 or0Var = ((sr0) obj).d;
                rr0 rr0Var = or0Var.a;
                rr0 rr0Var2 = or0Var.a;
                TLRPC.Dialog S0 = rr0Var.getMessagesController().S0(rr0Var.a);
                if (S0 != null && S0.top_message != 0 && !rr0Var2.c0()) {
                    TLRPC.User X1 = rr0Var2.getMessagesController().X1(Long.valueOf(rr0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        rr0Var2.getMessagesController().G3(rr0Var2, rr0Var2.getMessagesController().X1(Long.valueOf(rr0Var2.a)), null, rr0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        rr0Var2.f0(false);
                        break;
                    }
                } else {
                    lr0 lr0Var = new lr0(rr0Var2, b2);
                    if (!rr0Var2.c0()) {
                        lr0Var.run();
                        break;
                    } else {
                        rr0Var2.getMessagesController().t5(lr0Var, rr0Var2.a);
                        break;
                    }
                }
                break;
            case 23:
                ((h21) ((e21) obj).o1).j();
                w21.e();
                break;
            case 24:
                ((u21) obj).f();
                break;
            case 25:
                y31 y31Var = (y31) obj;
                hn hnVar = y31Var.f;
                int i3 = y31Var.a;
                boolean z = y31Var.r;
                y31Var.r = !z;
                y31Var.h.c(sc6.M0(!z ? 2131753686 : 2131753683, null), true, true);
                hnVar.a();
                hnVar.c(sc6.M0(y31Var.r ? 2131753684 : 2131753685, null), true, true);
                boolean z2 = y31Var.r;
                int i4 = y31Var.x;
                if (z2) {
                    y31Var.x = i4 | 1;
                } else {
                    y31Var.x = i4 & (-2);
                }
                ce7.s1(i3).X3.edit().putInt("dialog_botflags" + y31Var.s, y31Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = ce7.s1(i3).j1(y31Var.s);
                toggleconnectedbotpaused.paused = y31Var.r;
                ConnectionsManager.getInstance(i3).sendRequest(toggleconnectedbotpaused, null);
                break;
            case 26:
                TL_account.TL_businessChatLink tL_businessChatLink = ((m41) obj).f;
                if (tL_businessChatLink != null) {
                    gl.g(tL_businessChatLink.link);
                    e31.b0(LaunchActivity.Q()).k(false).j();
                    break;
                }
                break;
            case 27:
                s61 s61Var = (s61) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(s61Var.getContext());
                String M03 = sc6.M0(2131752055, null);
                gn gnVar = s61Var.c;
                if (TextUtils.isEmpty(gnVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) gnVar.i) + ")";
                }
                String concat = M03.concat(str);
                hd hdVar3 = alertDialog$Builder3.a;
                hdVar3.S = concat;
                hdVar3.U = sc6.M0(2131744463, null);
                alertDialog$Builder3.j(s61Var.b.i, new tg0(s61Var, (byte) 22));
                alertDialog$Builder3.g(sc6.M0(2131752562, null), null);
                s61Var.d.showDialog(hdVar3);
                View c = hdVar3.c(-1);
                if (c instanceof TextView) {
                    int i5 = pqb.p7;
                    nrb.X((TextView) c, i5, null);
                    c.setBackground(pqb.H0(gl.M(6.0f), pqb.p1(0.12f, pqb.w0(null, i5, false))));
                    break;
                }
                break;
            case 28:
                a71 a71Var = (a71) ((y61) obj).f;
                a71Var.M = !a71Var.M;
                a71Var.z0(true);
                a71Var.x0();
                break;
            default:
                o71 o71Var = (o71) obj;
                switch (o71Var.f) {
                    case 0:
                        ((p71) o71Var.h).r.G.g(null, (d71) o71Var.getTag(), true);
                        break;
                    default:
                        ((u71) o71Var.h).n.G.g(null, (d71) o71Var.getTag(), true);
                        break;
                }
        }
    }
}
