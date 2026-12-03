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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ((fj7) obj).run();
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
                        aVar.F(r7Var.T(true));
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
                    new sz(l9Var.getContext(), null, null, (ty4) l9Var.e.get(0)).show();
                    break;
                }
            case 5:
                fb fbVar = (fb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fbVar.getContext());
                String M0 = pf6.M0(2131742458, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131742459, null);
                alertDialog$Builder.j(pf6.M0(2131747545, null), new ua(fbVar));
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                jb jbVar = (jb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    jbVar.P1 = null;
                }
                am6 am6Var = jbVar.R1;
                if (am6Var != null && jbVar.Q1 != null && am6Var.m() >= jbVar.Q1.size()) {
                    jbVar.R1 = null;
                }
                cg1 cg1Var = jbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.P1;
                am6 am6Var2 = jbVar.R1;
                xg1 xg1Var = cg1Var.a;
                xg1Var.w0 = tL_channelAdminLogEventsFilter2;
                xg1Var.y0 = am6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && am6Var2 == null) {
                    xg1Var.J.setSubtitle(pf6.M0(2131751031, null));
                } else {
                    xg1Var.J.setSubtitle(pf6.M0(2131750869, null));
                }
                xg1Var.X0(true);
                jbVar.dismiss();
                break;
            case 7:
                ((vd) obj).dismiss();
                break;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ii2) view).c(atomicBoolean.get(), true);
                break;
            case 9:
                ((bf3) obj).run();
                break;
            case 10:
                ((qs) obj).toggle();
                break;
            case 11:
                kw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 12:
                ((l00) obj).dismiss();
                break;
            case 13:
                t70 t70Var = (t70) obj;
                if (view != t70Var.e) {
                    int i = ((s70) view).e;
                    if (t70Var.Z() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(t70Var.getParentActivity());
                        String M02 = pf6.M0(2131748330, null);
                        pd pdVar2 = alertDialog$Builder2.a;
                        pdVar2.S = M02;
                        pdVar2.U = pf6.a0("AutoDeleteConfirmMessage", null, 2131753850, pf6.c0(i * 60));
                        alertDialog$Builder2.g(pf6.M0(2131752562, null), new v00((byte) 7));
                        alertDialog$Builder2.j(pf6.M0(2131751117, null), new o(t70Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        t70Var.b0(view, true);
                        break;
                    }
                } else {
                    qj.k(t70Var.getParentActivity(), null, new ls9((Object) t70Var, (byte) 8));
                    break;
                }
            case 14:
                ((lc0) obj).k0();
                break;
            case 15:
                ((ad0) obj).b(false);
                break;
            case 16:
                ((lz) obj).run();
                break;
            case 17:
                ((lz) obj).run();
                break;
            case 18:
                ir0 ir0Var = ((lr0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((gx1) ir0Var).a;
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.c1(keyboardButton);
                break;
            case 19:
                ((e00) obj).run();
                break;
            case 20:
                ((xgc) obj).run();
                break;
            case 21:
                ((ns0) obj).w.g0(1);
                break;
            case 22:
                ls0 ls0Var = ((ps0) obj).d;
                os0 os0Var = ls0Var.a;
                os0 os0Var2 = ls0Var.a;
                TLRPC.Dialog S0 = os0Var.getMessagesController().S0(os0Var.a);
                if (S0 != null && S0.top_message != 0 && !os0Var2.e0()) {
                    TLRPC.User X1 = os0Var2.getMessagesController().X1(Long.valueOf(os0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        os0Var2.getMessagesController().F3(os0Var2, os0Var2.getMessagesController().X1(Long.valueOf(os0Var2.a)), null, os0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        os0Var2.h0(false);
                        break;
                    }
                } else {
                    is0 is0Var = new is0(os0Var2, b2);
                    if (!os0Var2.e0()) {
                        is0Var.run();
                        break;
                    } else {
                        os0Var2.getMessagesController().s5(is0Var, os0Var2.a);
                        break;
                    }
                }
                break;
            case 23:
                ((e31) ((b31) obj).o1).j();
                t31.e();
                break;
            case 24:
                ((r31) obj).f();
                break;
            case 25:
                v41 v41Var = (v41) obj;
                un unVar = v41Var.f;
                int i3 = v41Var.a;
                boolean z = v41Var.r;
                v41Var.r = !z;
                v41Var.h.c(pf6.M0(!z ? 2131753686 : 2131753683, null), true, true);
                unVar.a();
                unVar.c(pf6.M0(v41Var.r ? 2131753684 : 2131753685, null), true, true);
                boolean z2 = v41Var.r;
                int i4 = v41Var.x;
                if (z2) {
                    v41Var.x = i4 | 1;
                } else {
                    v41Var.x = i4 & (-2);
                }
                zg7.s1(i3).X3.edit().putInt("dialog_botflags" + v41Var.s, v41Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = zg7.s1(i3).j1(v41Var.s);
                toggleconnectedbotpaused.paused = v41Var.r;
                ConnectionsManager.getInstance(i3).sendRequest(toggleconnectedbotpaused, null);
                break;
            case 26:
                TL_account.TL_businessChatLink tL_businessChatLink = ((j51) obj).f;
                if (tL_businessChatLink != null) {
                    ol.g(tL_businessChatLink.link);
                    b41.b0(LaunchActivity.Q()).k(false).j();
                    break;
                }
                break;
            case 27:
                p71 p71Var = (p71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(p71Var.getContext());
                String M03 = pf6.M0(2131752055, null);
                tn tnVar = p71Var.c;
                if (TextUtils.isEmpty(tnVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) tnVar.i) + ")";
                }
                String concat = M03.concat(str);
                pd pdVar3 = alertDialog$Builder3.a;
                pdVar3.S = concat;
                pdVar3.U = pf6.M0(2131744457, null);
                alertDialog$Builder3.j(p71Var.b.i, new ah0(p71Var, (byte) 23));
                alertDialog$Builder3.g(pf6.M0(2131752562, null), null);
                p71Var.d.showDialog(pdVar3);
                View c = pdVar3.c(-1);
                if (c instanceof TextView) {
                    int i5 = xtb.p7;
                    vub.X((TextView) c, i5, null);
                    c.setBackground(xtb.H0(ol.M(6.0f), xtb.p1(0.12f, xtb.w0(null, i5, false))));
                    break;
                }
                break;
            default:
                x71 x71Var = (x71) ((v71) obj).f;
                x71Var.M = !x71Var.M;
                x71Var.A0(true);
                x71Var.y0();
                break;
        }
    }
}
