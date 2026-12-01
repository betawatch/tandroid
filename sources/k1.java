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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                ((li7) obj).run();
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
                        aVar.G(r7Var.T(true));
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
                    new fz(l9Var.getContext(), null, null, (yx4) l9Var.e.get(0)).show();
                    break;
                }
            case 5:
                eb ebVar = (eb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ebVar.getContext());
                String M0 = ue6.M0(2131742462, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ue6.M0(2131742463, null);
                alertDialog$Builder.j(ue6.M0(2131747548, null), new ta(ebVar));
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                ib ibVar = (ib) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = ibVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    ibVar.P1 = null;
                }
                fl6 fl6Var = ibVar.R1;
                if (fl6Var != null && ibVar.Q1 != null && fl6Var.m() >= ibVar.Q1.size()) {
                    ibVar.R1 = null;
                }
                pf1 pf1Var = ibVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = ibVar.P1;
                fl6 fl6Var2 = ibVar.R1;
                kg1 kg1Var = pf1Var.a;
                kg1Var.w0 = tL_channelAdminLogEventsFilter2;
                kg1Var.y0 = fl6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && fl6Var2 == null) {
                    kg1Var.J.setSubtitle(ue6.M0(2131751031, null));
                } else {
                    kg1Var.J.setSubtitle(ue6.M0(2131750869, null));
                }
                kg1Var.X0(true);
                ibVar.dismiss();
                break;
            case 7:
                ((nd) obj).dismiss();
                break;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((vh2) view).c(atomicBoolean.get(), true);
                break;
            case 9:
                ((ie3) obj).run();
                break;
            case 10:
                ((ds) obj).toggle();
                break;
            case 11:
                yv0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 12:
                ((yz) obj).dismiss();
                break;
            case 13:
                g70 g70Var = (g70) obj;
                if (view != g70Var.e) {
                    int i = ((f70) view).e;
                    if (g70Var.Z() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(g70Var.getParentActivity());
                        String M02 = ue6.M0(2131748333, null);
                        hd hdVar2 = alertDialog$Builder2.a;
                        hdVar2.S = M02;
                        hdVar2.U = ue6.a0("AutoDeleteConfirmMessage", null, 2131753850, ue6.c0(i * 60));
                        alertDialog$Builder2.g(ue6.M0(2131752562, null), new i00((byte) 7));
                        alertDialog$Builder2.j(ue6.M0(2131751117, null), new o(g70Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        g70Var.b0(view, true);
                        break;
                    }
                } else {
                    ij.k(g70Var.getParentActivity(), null, new vr9((Object) g70Var, (byte) 8));
                    break;
                }
            case 14:
                ((yb0) obj).k0();
                break;
            case 15:
                ((nc0) obj).b(false);
                break;
            case 16:
                ((yy) obj).run();
                break;
            case 17:
                ((yy) obj).run();
                break;
            case 18:
                wq0 wq0Var = ((zq0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((tw1) wq0Var).a;
                int i2 = ChatActivityEnterView.X7;
                chatActivityEnterView.c1(keyboardButton);
                break;
            case 19:
                ((rz) obj).run();
                break;
            case 20:
                ((cgc) obj).run();
                break;
            case 21:
                ((bs0) obj).w.g0(1);
                break;
            case 22:
                zr0 zr0Var = ((ds0) obj).d;
                cs0 cs0Var = zr0Var.a;
                cs0 cs0Var2 = zr0Var.a;
                TLRPC.Dialog S0 = cs0Var.getMessagesController().S0(cs0Var.a);
                if (S0 != null && S0.top_message != 0 && !cs0Var2.e0()) {
                    TLRPC.User X1 = cs0Var2.getMessagesController().X1(Long.valueOf(cs0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        cs0Var2.getMessagesController().G3(cs0Var2, cs0Var2.getMessagesController().X1(Long.valueOf(cs0Var2.a)), null, cs0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        cs0Var2.h0(false);
                        break;
                    }
                } else {
                    wr0 wr0Var = new wr0(cs0Var2, b2);
                    if (!cs0Var2.e0()) {
                        wr0Var.run();
                        break;
                    } else {
                        cs0Var2.getMessagesController().t5(wr0Var, cs0Var2.a);
                        break;
                    }
                }
                break;
            case 23:
                ((s21) ((p21) obj).o1).j();
                h31.e();
                break;
            case 24:
                ((f31) obj).f();
                break;
            case 25:
                j41 j41Var = (j41) obj;
                hn hnVar = j41Var.f;
                int i3 = j41Var.a;
                boolean z = j41Var.r;
                j41Var.r = !z;
                j41Var.h.c(ue6.M0(!z ? 2131753686 : 2131753683, null), true, true);
                hnVar.a();
                hnVar.c(ue6.M0(j41Var.r ? 2131753684 : 2131753685, null), true, true);
                boolean z2 = j41Var.r;
                int i4 = j41Var.x;
                if (z2) {
                    j41Var.x = i4 | 1;
                } else {
                    j41Var.x = i4 & (-2);
                }
                fg7.s1(i3).X3.edit().putInt("dialog_botflags" + j41Var.s, j41Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = fg7.s1(i3).j1(j41Var.s);
                toggleconnectedbotpaused.paused = j41Var.r;
                ConnectionsManager.getInstance(i3).sendRequest(toggleconnectedbotpaused, null);
                break;
            case 26:
                TL_account.TL_businessChatLink tL_businessChatLink = ((x41) obj).f;
                if (tL_businessChatLink != null) {
                    gl.g(tL_businessChatLink.link);
                    p31.b0(LaunchActivity.Q()).k(false).j();
                    break;
                }
                break;
            case 27:
                d71 d71Var = (d71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(d71Var.getContext());
                String M03 = ue6.M0(2131752055, null);
                gn gnVar = d71Var.c;
                if (TextUtils.isEmpty(gnVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) gnVar.i) + ")";
                }
                String concat = M03.concat(str);
                hd hdVar3 = alertDialog$Builder3.a;
                hdVar3.S = concat;
                hdVar3.U = ue6.M0(2131744461, null);
                alertDialog$Builder3.j(d71Var.b.i, new ng0(d71Var, (byte) 23));
                alertDialog$Builder3.g(ue6.M0(2131752562, null), null);
                d71Var.d.showDialog(hdVar3);
                View c = hdVar3.c(-1);
                if (c instanceof TextView) {
                    int i5 = etb.p7;
                    cub.X((TextView) c, i5, null);
                    c.setBackground(etb.H0(gl.M(6.0f), etb.p1(0.12f, etb.w0(null, i5, false))));
                    break;
                }
                break;
            default:
                l71 l71Var = (l71) ((j71) obj).f;
                l71Var.M = !l71Var.M;
                l71Var.A0(true);
                l71Var.y0();
                break;
        }
    }
}
