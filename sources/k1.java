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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                ((sl7) obj).run();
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
                        aVar.G(t7Var.T(true));
                        break;
                    }
                } else if (aVar.v0.a()) {
                    t7Var.U(null, null);
                    break;
                }
                break;
            case 4:
                o9 o9Var = (o9) obj;
                if (o9Var.e.size() != 1) {
                    new m9(o9Var.getContext()).show();
                    break;
                } else {
                    new e00(o9Var.getContext(), null, null, (d05) o9Var.e.get(0)).show();
                    break;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = ki6.M0(2131742371, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ki6.M0(2131742372, null);
                alertDialog$Builder.j(ki6.M0(2131747473, null), new xa(ibVar));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                mb mbVar = (mb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    mbVar.P1 = null;
                }
                wo6 wo6Var = mbVar.R1;
                if (wo6Var != null && mbVar.Q1 != null && wo6Var.m() >= mbVar.Q1.size()) {
                    mbVar.R1 = null;
                }
                og1 og1Var = mbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.P1;
                wo6 wo6Var2 = mbVar.R1;
                ih1 ih1Var = og1Var.a;
                ih1Var.w0 = tL_channelAdminLogEventsFilter2;
                ih1Var.y0 = wo6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && wo6Var2 == null) {
                    ih1Var.J.setSubtitle(ki6.M0(2131751033, null));
                } else {
                    ih1Var.J.setSubtitle(ki6.M0(2131750871, null));
                }
                ih1Var.Y0(true);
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
                ((dj2) view).c(atomicBoolean.get(), true);
                break;
            case 10:
                ((xf3) obj).run();
                break;
            case 11:
                ((dt) obj).toggle();
                break;
            case 12:
                uw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 13:
                ((w00) obj).dismiss();
                break;
            case 14:
                f80 f80Var = (f80) obj;
                if (view != f80Var.e) {
                    int i = ((e80) view).e;
                    if (f80Var.a0() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(f80Var.getParentActivity());
                        String M02 = ki6.M0(2131748305, null);
                        de deVar3 = alertDialog$Builder2.a;
                        deVar3.S = M02;
                        deVar3.U = ki6.a0("AutoDeleteConfirmMessage", null, 2131753851, ki6.c0(i * 60));
                        alertDialog$Builder2.g(ki6.M0(2131752564, null), new g10((byte) 7));
                        alertDialog$Builder2.j(ki6.M0(2131751119, null), new o(f80Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        f80Var.c0(view, true);
                        break;
                    }
                } else {
                    dk.k(f80Var.getParentActivity(), null, new bw9((Object) f80Var, (byte) 8));
                    break;
                }
            case 15:
                ((xc0) obj).n0();
                break;
            case 16:
                ((md0) obj).b(false);
                break;
            case 17:
                ((xz) obj).run();
                break;
            case 18:
                ((xz) obj).run();
                break;
            case 19:
                ur0 ur0Var = ((xr0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((mx1) ur0Var).a;
                int i2 = ChatActivityEnterView.U7;
                chatActivityEnterView.b1(keyboardButton);
                break;
            case 20:
                ((uz) obj).run();
                break;
            case 21:
                ((glc) obj).run();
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
                jo joVar = g51Var.f;
                int i3 = g51Var.a;
                boolean z = g51Var.r;
                g51Var.r = !z;
                g51Var.h.c(ki6.M0(!z ? 2131753687 : 2131753684, null), true, true);
                joVar.a();
                joVar.c(ki6.M0(g51Var.r ? 2131753685 : 2131753686, null), true, true);
                boolean z2 = g51Var.r;
                int i4 = g51Var.x;
                if (z2) {
                    g51Var.x = i4 | 1;
                } else {
                    g51Var.x = i4 & (-2);
                }
                oj7.s1(i3).Z3.edit().putInt("dialog_botflags" + g51Var.s, g51Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = oj7.s1(i3).j1(g51Var.s);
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
                d81 d81Var = (d81) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(d81Var.getContext());
                String M03 = ki6.M0(2131752057, null);
                io ioVar = d81Var.c;
                if (TextUtils.isEmpty(ioVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) ioVar.i) + ")";
                }
                String concat = M03.concat(str);
                de deVar4 = alertDialog$Builder3.a;
                deVar4.S = concat;
                deVar4.U = ki6.M0(2131744374, null);
                alertDialog$Builder3.j(d81Var.b.i, new mh0(d81Var, (byte) 23));
                alertDialog$Builder3.g(ki6.M0(2131752564, null), null);
                d81Var.d.showDialog(deVar4);
                View d = deVar4.d(-1);
                if (d instanceof TextView) {
                    int i5 = gyb.j7;
                    izb.X((TextView) d, i5, null);
                    d.setBackground(gyb.G0(bm.M(6.0f), gyb.p1(0.12f, gyb.v0(null, i5, false))));
                    break;
                }
                break;
            default:
                l81 l81Var = (l81) ((j81) obj).f;
                l81Var.M = !l81Var.M;
                l81Var.B0(true);
                l81Var.z0();
                break;
        }
    }
}
