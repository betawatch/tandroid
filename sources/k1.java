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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
                    new tz(l9Var.getContext(), null, null, (uy4) l9Var.e.get(0)).show();
                    break;
                }
            case 5:
                fb fbVar = (fb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fbVar.getContext());
                String M0 = qf6.M0(2131742455, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131742456, null);
                alertDialog$Builder.j(qf6.M0(2131747545, null), new ua(fbVar));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                jb jbVar = (jb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    jbVar.P1 = null;
                }
                bm6 bm6Var = jbVar.R1;
                if (bm6Var != null && jbVar.Q1 != null && bm6Var.m() >= jbVar.Q1.size()) {
                    jbVar.R1 = null;
                }
                dg1 dg1Var = jbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.P1;
                bm6 bm6Var2 = jbVar.R1;
                yg1 yg1Var = dg1Var.a;
                yg1Var.w0 = tL_channelAdminLogEventsFilter2;
                yg1Var.y0 = bm6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && bm6Var2 == null) {
                    yg1Var.J.setSubtitle(qf6.M0(2131751031, null));
                } else {
                    yg1Var.J.setSubtitle(qf6.M0(2131750869, null));
                }
                yg1Var.X0(true);
                jbVar.dismiss();
                break;
            case 7:
                ((wd) obj).dismiss();
                break;
            case 8:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ji2) view).c(atomicBoolean.get(), true);
                break;
            case 9:
                ((cf3) obj).run();
                break;
            case 10:
                ((rs) obj).toggle();
                break;
            case 11:
                lw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 12:
                ((m00) obj).dismiss();
                break;
            case 13:
                u70 u70Var = (u70) obj;
                if (view != u70Var.e) {
                    int i = ((t70) view).e;
                    if (u70Var.Z() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(u70Var.getParentActivity());
                        String M02 = qf6.M0(2131748330, null);
                        qd qdVar2 = alertDialog$Builder2.a;
                        qdVar2.S = M02;
                        qdVar2.U = qf6.a0("AutoDeleteConfirmMessage", null, 2131753850, qf6.c0(i * 60));
                        alertDialog$Builder2.g(qf6.M0(2131752562, null), new w00((byte) 7));
                        alertDialog$Builder2.j(qf6.M0(2131751117, null), new o(u70Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        u70Var.b0(view, true);
                        break;
                    }
                } else {
                    rj.k(u70Var.getParentActivity(), null, new ls9((Object) u70Var, (byte) 8));
                    break;
                }
            case 14:
                ((mc0) obj).k0();
                break;
            case 15:
                ((bd0) obj).b(false);
                break;
            case 16:
                ((mz) obj).run();
                break;
            case 17:
                ((mz) obj).run();
                break;
            case 18:
                jr0 jr0Var = ((mr0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((hx1) jr0Var).a;
                int i2 = ChatActivityEnterView.Y7;
                chatActivityEnterView.b1(keyboardButton);
                break;
            case 19:
                ((f00) obj).run();
                break;
            case 20:
                ((xgc) obj).run();
                break;
            case 21:
                ((os0) obj).w.g0(1);
                break;
            case 22:
                ms0 ms0Var = ((qs0) obj).d;
                ps0 ps0Var = ms0Var.a;
                ps0 ps0Var2 = ms0Var.a;
                TLRPC.Dialog S0 = ps0Var.getMessagesController().S0(ps0Var.a);
                if (S0 != null && S0.top_message != 0 && !ps0Var2.e0()) {
                    TLRPC.User X1 = ps0Var2.getMessagesController().X1(Long.valueOf(ps0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        ps0Var2.getMessagesController().H3(ps0Var2, ps0Var2.getMessagesController().X1(Long.valueOf(ps0Var2.a)), null, ps0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        ps0Var2.h0(false);
                        break;
                    }
                } else {
                    js0 js0Var = new js0(ps0Var2, b2);
                    if (!ps0Var2.e0()) {
                        js0Var.run();
                        break;
                    } else {
                        ps0Var2.getMessagesController().u5(js0Var, ps0Var2.a);
                        break;
                    }
                }
                break;
            case 23:
                ((f31) ((c31) obj).o1).j();
                u31.e();
                break;
            case 24:
                ((s31) obj).f();
                break;
            case 25:
                w41 w41Var = (w41) obj;
                vn vnVar = w41Var.f;
                int i3 = w41Var.a;
                boolean z = w41Var.r;
                w41Var.r = !z;
                w41Var.h.c(qf6.M0(!z ? 2131753686 : 2131753683, null), true, true);
                vnVar.a();
                vnVar.c(qf6.M0(w41Var.r ? 2131753684 : 2131753685, null), true, true);
                boolean z2 = w41Var.r;
                int i4 = w41Var.x;
                if (z2) {
                    w41Var.x = i4 | 1;
                } else {
                    w41Var.x = i4 & (-2);
                }
                ah7.s1(i3).Z3.edit().putInt("dialog_botflags" + w41Var.s, w41Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = ah7.s1(i3).j1(w41Var.s);
                toggleconnectedbotpaused.paused = w41Var.r;
                ConnectionsManager.getInstance(i3).sendRequest(toggleconnectedbotpaused, null);
                break;
            case 26:
                TL_account.TL_businessChatLink tL_businessChatLink = ((k51) obj).f;
                if (tL_businessChatLink != null) {
                    pl.g(tL_businessChatLink.link);
                    c41.b0(LaunchActivity.Q()).k(false).j();
                    break;
                }
                break;
            case 27:
                q71 q71Var = (q71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(q71Var.getContext());
                String M03 = qf6.M0(2131752055, null);
                un unVar = q71Var.c;
                if (TextUtils.isEmpty(unVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) unVar.i) + ")";
                }
                String concat = M03.concat(str);
                qd qdVar3 = alertDialog$Builder3.a;
                qdVar3.S = concat;
                qdVar3.U = qf6.M0(2131744454, null);
                alertDialog$Builder3.j(q71Var.b.i, new bh0(q71Var, (byte) 23));
                alertDialog$Builder3.g(qf6.M0(2131752562, null), null);
                q71Var.d.showDialog(qdVar3);
                View c = qdVar3.c(-1);
                if (c instanceof TextView) {
                    int i5 = wtb.p7;
                    uub.X((TextView) c, i5, null);
                    c.setBackground(wtb.H0(pl.M(6.0f), wtb.p1(0.12f, wtb.w0(null, i5, false))));
                    break;
                }
                break;
            default:
                y71 y71Var = (y71) ((w71) obj).f;
                y71Var.M = !y71Var.M;
                y71Var.A0(true);
                y71Var.y0();
                break;
        }
    }
}
