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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                ((cl7) obj).run();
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
                        aVar.G(t7Var.T(true));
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
                    new e00(n9Var.getContext(), null, null, (mz4) n9Var.e.get(0)).show();
                    break;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = kh6.M0(2131742405, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.M0(2131742406, null);
                alertDialog$Builder.j(kh6.M0(2131747497, null), new xa(ibVar));
                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                mb mbVar = (mb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    mbVar.P1 = null;
                }
                wn6 wn6Var = mbVar.R1;
                if (wn6Var != null && mbVar.Q1 != null && wn6Var.m() >= mbVar.Q1.size()) {
                    mbVar.R1 = null;
                }
                mg1 mg1Var = mbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.P1;
                wn6 wn6Var2 = mbVar.R1;
                hh1 hh1Var = mg1Var.a;
                hh1Var.w0 = tL_channelAdminLogEventsFilter2;
                hh1Var.y0 = wn6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && wn6Var2 == null) {
                    hh1Var.J.setSubtitle(kh6.M0(2131751032, null));
                } else {
                    hh1Var.J.setSubtitle(kh6.M0(2131750870, null));
                }
                hh1Var.X0(true);
                mbVar.dismiss();
                break;
            case 7:
                de deVar2 = (de) obj;
                DialogInterface.OnClickListener onClickListener = deVar2.N;
                if (onClickListener != null) {
                    onClickListener.onClick(deVar2, ((Integer) view.getTag()).intValue());
                }
                deVar2.dismiss();
                break;
            case 8:
                ((je) obj).dismiss();
                break;
            case 9:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ri2) view).c(atomicBoolean.get(), true);
                break;
            case 10:
                ((ed3) obj).run();
                break;
            case 11:
                ((ct) obj).toggle();
                break;
            case 12:
                vw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 13:
                ((w00) obj).dismiss();
                break;
            case 14:
                e80 e80Var = (e80) obj;
                if (view != e80Var.e) {
                    int i = ((d80) view).e;
                    if (e80Var.Z() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(e80Var.getParentActivity());
                        String M02 = kh6.M0(2131748322, null);
                        de deVar3 = alertDialog$Builder2.a;
                        deVar3.S = M02;
                        deVar3.U = kh6.a0("AutoDeleteConfirmMessage", null, 2131753850, kh6.c0(i * 60));
                        alertDialog$Builder2.g(kh6.M0(2131752563, null), new g10((byte) 7));
                        alertDialog$Builder2.j(kh6.M0(2131751118, null), new o(e80Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        e80Var.b0(view, true);
                        break;
                    }
                } else {
                    dk.k(e80Var.getParentActivity(), null, new xu9((Object) e80Var, (byte) 8));
                    break;
                }
            case 15:
                ((wc0) obj).k0();
                break;
            case 16:
                ((ld0) obj).b(false);
                break;
            case 17:
                ((xz) obj).run();
                break;
            case 18:
                ((xz) obj).run();
                break;
            case 19:
                tr0 tr0Var = ((wr0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((px1) tr0Var).a;
                int i2 = ChatActivityEnterView.W7;
                chatActivityEnterView.b1(keyboardButton);
                break;
            case 20:
                ((bz) obj).run();
                break;
            case 21:
                ((mjc) obj).run();
                break;
            case 22:
                ((ys0) obj).w.g0(1);
                break;
            case 23:
                ws0 ws0Var = ((at0) obj).d;
                zs0 zs0Var = ws0Var.a;
                zs0 zs0Var2 = ws0Var.a;
                TLRPC.Dialog S0 = zs0Var.getMessagesController().S0(zs0Var.a);
                if (S0 != null && S0.top_message != 0 && !zs0Var2.e0()) {
                    TLRPC.User X1 = zs0Var2.getMessagesController().X1(Long.valueOf(zs0Var2.a));
                    if (X1 != null && X1.bot_has_main_app) {
                        zs0Var2.getMessagesController().H3(zs0Var2, zs0Var2.getMessagesController().X1(Long.valueOf(zs0Var2.a)), null, zs0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        zs0Var2.h0(false);
                        break;
                    }
                } else {
                    ts0 ts0Var = new ts0(zs0Var2, b2);
                    if (!zs0Var2.e0()) {
                        ts0Var.run();
                        break;
                    } else {
                        zs0Var2.getMessagesController().u5(ts0Var, zs0Var2.a);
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
                g51Var.h.c(kh6.M0(!z ? 2131753686 : 2131753683, null), true, true);
                ioVar.a();
                ioVar.c(kh6.M0(g51Var.r ? 2131753684 : 2131753685, null), true, true);
                boolean z2 = g51Var.r;
                int i4 = g51Var.x;
                if (z2) {
                    g51Var.x = i4 | 1;
                } else {
                    g51Var.x = i4 & (-2);
                }
                xi7.s1(i3).Z3.edit().putInt("dialog_botflags" + g51Var.s, g51Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = xi7.s1(i3).j1(g51Var.s);
                toggleconnectedbotpaused.paused = g51Var.r;
                ConnectionsManager.getInstance(i3).sendRequest(toggleconnectedbotpaused, null);
                break;
            case 27:
                TL_account.TL_businessChatLink tL_businessChatLink = ((u51) obj).f;
                if (tL_businessChatLink != null) {
                    bm.g(tL_businessChatLink.link);
                    m41.b0(LaunchActivity.Q()).k(false).j();
                    break;
                }
                break;
            case 28:
                a81 a81Var = (a81) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(a81Var.getContext());
                String M03 = kh6.M0(2131752056, null);
                ho hoVar = a81Var.c;
                if (TextUtils.isEmpty(hoVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) hoVar.i) + ")";
                }
                String concat = M03.concat(str);
                de deVar4 = alertDialog$Builder3.a;
                deVar4.S = concat;
                deVar4.U = kh6.M0(2131744404, null);
                alertDialog$Builder3.j(a81Var.b.i, new lh0(a81Var, (byte) 23));
                alertDialog$Builder3.g(kh6.M0(2131752563, null), null);
                a81Var.d.showDialog(deVar4);
                View d = deVar4.d(-1);
                if (d instanceof TextView) {
                    int i5 = nwb.p7;
                    lxb.X((TextView) d, i5, null);
                    d.setBackground(nwb.I0(bm.M(6.0f), nwb.r1(0.12f, nwb.x0(null, i5, false))));
                    break;
                }
                break;
            default:
                i81 i81Var = (i81) ((g81) obj).f;
                i81Var.M = !i81Var.M;
                i81Var.A0(true);
                i81Var.y0();
                break;
        }
    }
}
