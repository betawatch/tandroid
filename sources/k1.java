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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                ((wj7) obj).run();
                break;
            case 2:
                ((p5) obj).dismiss();
                break;
            case 3:
                s6 s6Var = (s6) obj;
                a aVar = s6Var.b;
                t7 t7Var = (t7) view;
                if (!t7Var.t()) {
                    if (!t7Var.v()) {
                        s6Var.o(((Integer) view.getTag()).intValue());
                        break;
                    } else {
                        aVar.F(t7Var.T(true));
                        break;
                    }
                } else if (aVar.v0.a()) {
                    t7Var.U(null, null);
                    break;
                }
                break;
            case 4:
                n9 n9Var = (n9) obj;
                if (n9Var.e.size() != 1) {
                    new l9(n9Var.getContext()).show();
                    break;
                } else {
                    new yz(n9Var.getContext(), null, null, (iz4) n9Var.e.get(0)).show();
                    break;
                }
            case 5:
                hb hbVar = (hb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hbVar.getContext());
                String M0 = fg6.M0(2131742414, null);
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.M0(2131742415, null);
                alertDialog$Builder.j(fg6.M0(2131747506, null), new wa(hbVar));
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                lb lbVar = (lb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = lbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    lbVar.P1 = null;
                }
                qm6 qm6Var = lbVar.R1;
                if (qm6Var != null && lbVar.Q1 != null && qm6Var.m() >= lbVar.Q1.size()) {
                    lbVar.R1 = null;
                }
                ig1 ig1Var = lbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = lbVar.P1;
                qm6 qm6Var2 = lbVar.R1;
                dh1 dh1Var = ig1Var.a;
                dh1Var.w0 = tL_channelAdminLogEventsFilter2;
                dh1Var.y0 = qm6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && qm6Var2 == null) {
                    dh1Var.J.setSubtitle(fg6.M0(2131751032, null));
                } else {
                    dh1Var.J.setSubtitle(fg6.M0(2131750870, null));
                }
                dh1Var.X0(true);
                lbVar.dismiss();
                break;
            case 7:
                ((ce) obj).dismiss();
                break;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ni2) view).c(atomicBoolean.get(), true);
                break;
            case 9:
                ((hf3) obj).run();
                break;
            case 10:
                ((ws) obj).toggle();
                break;
            case 11:
                qw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 12:
                ((r00) obj).dismiss();
                break;
            case 13:
                z70 z70Var = (z70) obj;
                if (view != z70Var.e) {
                    int i = ((y70) view).e;
                    if (z70Var.Z() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(z70Var.getParentActivity());
                        String M02 = fg6.M0(2131748331, null);
                        wd wdVar2 = alertDialog$Builder2.a;
                        wdVar2.S = M02;
                        wdVar2.U = fg6.a0("AutoDeleteConfirmMessage", null, 2131753850, fg6.c0(i * 60));
                        alertDialog$Builder2.g(fg6.M0(2131752563, null), new b10((byte) 7));
                        alertDialog$Builder2.j(fg6.M0(2131751118, null), new o(z70Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        z70Var.b0(view, true);
                        break;
                    }
                } else {
                    xj.k(z70Var.getParentActivity(), null, new bu9((Object) z70Var, (byte) 8));
                    break;
                }
            case 14:
                ((rc0) obj).k0();
                break;
            case 15:
                ((gd0) obj).b(false);
                break;
            case 16:
                ((rz) obj).run();
                break;
            case 17:
                ((rz) obj).run();
                break;
            case 18:
                or0 or0Var = ((rr0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((lx1) or0Var).a;
                int i2 = ChatActivityEnterView.W7;
                chatActivityEnterView.b1(keyboardButton);
                break;
            case 19:
                ((k00) obj).run();
                break;
            case 20:
                ((tic) obj).run();
                break;
            case 21:
                ((ts0) obj).w.g0(1);
                break;
            case 22:
                rs0 rs0Var = ((vs0) obj).d;
                us0 us0Var = rs0Var.a;
                us0 us0Var2 = rs0Var.a;
                TLRPC.Dialog S0 = us0Var.getMessagesController().S0(us0Var.a);
                if (S0 != null && S0.top_message != 0 && !us0Var2.e0()) {
                    TLRPC.User X1 = us0Var2.getMessagesController().X1(Long.valueOf(us0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        us0Var2.getMessagesController().H3(us0Var2, us0Var2.getMessagesController().X1(Long.valueOf(us0Var2.a)), null, us0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        us0Var2.h0(false);
                        break;
                    }
                } else {
                    os0 os0Var = new os0(us0Var2, b2);
                    if (!us0Var2.e0()) {
                        os0Var.run();
                        break;
                    } else {
                        us0Var2.getMessagesController().u5(os0Var, us0Var2.a);
                        break;
                    }
                }
                break;
            case 23:
                ((k31) ((h31) obj).o1).j();
                z31.e();
                break;
            case 24:
                ((x31) obj).f();
                break;
            case 25:
                b51 b51Var = (b51) obj;
                ao aoVar = b51Var.f;
                int i3 = b51Var.a;
                boolean z = b51Var.r;
                b51Var.r = !z;
                b51Var.h.c(fg6.M0(!z ? 2131753686 : 2131753683, null), true, true);
                aoVar.a();
                aoVar.c(fg6.M0(b51Var.r ? 2131753684 : 2131753685, null), true, true);
                boolean z2 = b51Var.r;
                int i4 = b51Var.x;
                if (z2) {
                    b51Var.x = i4 | 1;
                } else {
                    b51Var.x = i4 & (-2);
                }
                qh7.s1(i3).Z3.edit().putInt("dialog_botflags" + b51Var.s, b51Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = qh7.s1(i3).j1(b51Var.s);
                toggleconnectedbotpaused.paused = b51Var.r;
                ConnectionsManager.getInstance(i3).sendRequest(toggleconnectedbotpaused, null);
                break;
            case 26:
                TL_account.TL_businessChatLink tL_businessChatLink = ((p51) obj).f;
                if (tL_businessChatLink != null) {
                    ul.g(tL_businessChatLink.link);
                    h41.b0(LaunchActivity.Q()).k(false).j();
                    break;
                }
                break;
            case 27:
                v71 v71Var = (v71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(v71Var.getContext());
                String M03 = fg6.M0(2131752056, null);
                zn znVar = v71Var.c;
                if (TextUtils.isEmpty(znVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) znVar.i) + ")";
                }
                String concat = M03.concat(str);
                wd wdVar3 = alertDialog$Builder3.a;
                wdVar3.S = concat;
                wdVar3.U = fg6.M0(2131744413, null);
                alertDialog$Builder3.j(v71Var.b.i, new wh0(v71Var, (byte) 22));
                alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
                v71Var.d.showDialog(wdVar3);
                View f = wdVar3.f(-1);
                if (f instanceof TextView) {
                    int i5 = svb.p7;
                    qwb.X((TextView) f, i5, null);
                    f.setBackground(svb.I0(ul.M(6.0f), svb.r1(0.12f, svb.x0(null, i5, false))));
                    break;
                }
                break;
            case 28:
                d81 d81Var = (d81) ((b81) obj).f;
                d81Var.M = !d81Var.M;
                d81Var.A0(true);
                d81Var.y0();
                break;
            default:
                r81 r81Var = (r81) obj;
                switch (r81Var.f) {
                    case 0:
                        ((s81) r81Var.h).r.G.g(null, (g81) r81Var.getTag(), true);
                        break;
                    default:
                        ((x81) r81Var.h).n.G.g(null, (g81) r81Var.getTag(), true);
                        break;
                }
        }
    }
}
