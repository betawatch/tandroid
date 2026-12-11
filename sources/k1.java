// default package

import android.content.DialogInterface;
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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                ((pk7) obj).run();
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
                        s6Var.n(((Integer) view.getTag()).intValue());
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
                    new d00(n9Var.getContext(), null, null, (kz4) n9Var.e.get(0)).show();
                    break;
                }
            case 5:
                hb hbVar = (hb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hbVar.getContext());
                String M0 = jh6.M0(2131742391, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131742392, null);
                alertDialog$Builder.j(jh6.M0(2131747489, null), new wa(hbVar));
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                lb lbVar = (lb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = lbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    lbVar.P1 = null;
                }
                vn6 vn6Var = lbVar.R1;
                if (vn6Var != null && lbVar.Q1 != null && vn6Var.m() >= lbVar.Q1.size()) {
                    lbVar.R1 = null;
                }
                kg1 kg1Var = lbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = lbVar.P1;
                vn6 vn6Var2 = lbVar.R1;
                fh1 fh1Var = kg1Var.a;
                fh1Var.w0 = tL_channelAdminLogEventsFilter2;
                fh1Var.y0 = vn6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && vn6Var2 == null) {
                    fh1Var.J.setSubtitle(jh6.M0(2131751033, null));
                } else {
                    fh1Var.J.setSubtitle(jh6.M0(2131750871, null));
                }
                fh1Var.Y0(true);
                lbVar.dismiss();
                break;
            case 7:
                ce ceVar2 = (ce) obj;
                DialogInterface.OnClickListener onClickListener = ceVar2.N;
                if (onClickListener != null) {
                    onClickListener.onClick(ceVar2, ((Integer) view.getTag()).intValue());
                }
                ceVar2.dismiss();
                break;
            case 8:
                ((ie) obj).dismiss();
                break;
            case 9:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ri2) view).c(atomicBoolean.get(), true);
                break;
            case 10:
                ((kf3) obj).run();
                break;
            case 11:
                ((ct) obj).toggle();
                break;
            case 12:
                uw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 13:
                ((v00) obj).dismiss();
                break;
            case 14:
                e80 e80Var = (e80) obj;
                if (view != e80Var.e) {
                    int i = ((d80) view).e;
                    if (e80Var.a0() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(e80Var.getParentActivity());
                        String M02 = jh6.M0(2131748314, null);
                        ce ceVar3 = alertDialog$Builder2.a;
                        ceVar3.S = M02;
                        ceVar3.U = jh6.a0("AutoDeleteConfirmMessage", null, 2131753851, jh6.c0(i * 60));
                        alertDialog$Builder2.g(jh6.M0(2131752564, null), new f10((byte) 7));
                        alertDialog$Builder2.j(jh6.M0(2131751119, null), new o(e80Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        e80Var.c0(view, true);
                        break;
                    }
                } else {
                    ck.k(e80Var.getParentActivity(), null, new ou9((Object) e80Var, (byte) 9));
                    break;
                }
            case 15:
                ((wc0) obj).n0();
                break;
            case 16:
                ((ld0) obj).b(false);
                break;
            case 17:
                ((wz) obj).run();
                break;
            case 18:
                ((wz) obj).run();
                break;
            case 19:
                ur0 ur0Var = ((xr0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((lx1) ur0Var).a;
                int i2 = ChatActivityEnterView.W7;
                chatActivityEnterView.b1(keyboardButton);
                break;
            case 20:
                ((tz) obj).run();
                break;
            case 21:
                ((cjc) obj).run();
                break;
            case 22:
                ((ys0) obj).w.h0(1);
                break;
            case 23:
                ws0 ws0Var = ((at0) obj).d;
                zs0 zs0Var = ws0Var.a;
                zs0 zs0Var2 = ws0Var.a;
                TLRPC.Dialog S0 = zs0Var.getMessagesController().S0(zs0Var.a);
                if (S0 != null && S0.top_message != 0 && !zs0Var2.f0()) {
                    TLRPC.User X1 = zs0Var2.getMessagesController().X1(Long.valueOf(zs0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        zs0Var2.getMessagesController().H3(zs0Var2, zs0Var2.getMessagesController().X1(Long.valueOf(zs0Var2.a)), null, zs0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        zs0Var2.i0(false);
                        break;
                    }
                } else {
                    us0 us0Var = new us0(zs0Var2, b2);
                    if (!zs0Var2.f0()) {
                        us0Var.run();
                        break;
                    } else {
                        zs0Var2.getMessagesController().u5(us0Var, zs0Var2.a);
                        break;
                    }
                }
                break;
            case 24:
                ((p31) ((m31) obj).o1).j();
                e41.e();
                break;
            case 25:
                ((c41) obj).f();
                break;
            case 26:
                g51 g51Var = (g51) obj;
                io ioVar = g51Var.f;
                int i3 = g51Var.a;
                boolean z = g51Var.r;
                g51Var.r = !z;
                g51Var.h.c(jh6.M0(!z ? 2131753687 : 2131753684, null), true, true);
                ioVar.a();
                ioVar.c(jh6.M0(g51Var.r ? 2131753685 : 2131753686, null), true, true);
                boolean z2 = g51Var.r;
                int i4 = g51Var.x;
                if (z2) {
                    g51Var.x = i4 | 1;
                } else {
                    g51Var.x = i4 & (-2);
                }
                li7.s1(i3).Z3.edit().putInt("dialog_botflags" + g51Var.s, g51Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = li7.s1(i3).j1(g51Var.s);
                toggleconnectedbotpaused.paused = g51Var.r;
                ConnectionsManager.getInstance(i3).sendRequest(toggleconnectedbotpaused, null);
                break;
            case 27:
                TL_account.TL_businessChatLink tL_businessChatLink = ((u51) obj).f;
                if (tL_businessChatLink != null) {
                    am.g(tL_businessChatLink.link);
                    m41.b0(LaunchActivity.Q()).k(false).j();
                    break;
                }
                break;
            case 28:
                a81 a81Var = (a81) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(a81Var.getContext());
                String M03 = jh6.M0(2131752057, null);
                ho hoVar = a81Var.c;
                if (TextUtils.isEmpty(hoVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) hoVar.i) + ")";
                }
                String concat = M03.concat(str);
                ce ceVar4 = alertDialog$Builder3.a;
                ceVar4.S = concat;
                ceVar4.U = jh6.M0(2131744390, null);
                alertDialog$Builder3.j(a81Var.b.i, new mh0(a81Var, (byte) 23));
                alertDialog$Builder3.g(jh6.M0(2131752564, null), null);
                a81Var.d.showDialog(ceVar4);
                View d = ceVar4.d(-1);
                if (d instanceof TextView) {
                    int i5 = jwb.p7;
                    hxb.X((TextView) d, i5, null);
                    d.setBackground(jwb.I0(am.M(6.0f), jwb.r1(0.12f, jwb.x0(null, i5, false))));
                    break;
                }
                break;
            default:
                i81 i81Var = (i81) ((g81) obj).f;
                i81Var.M = !i81Var.M;
                i81Var.B0(true);
                i81Var.z0();
                break;
        }
    }
}
