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
import org.telegram.tlgen.TLMethod_account_toggleConnectedBotPaused;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j1(Object obj, byte b) {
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
                ((s1) obj).h();
                break;
            case 1:
                ((us7) obj).run();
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
                } else if (aVar.y0.a()) {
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
                    new k10(o9Var.getContext(), null, null, (i55) o9Var.e.get(0)).show();
                    break;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = xo6.M0(2131742257, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131742258, null);
                alertDialog$Builder.j(xo6.M0(2131747393, null), new xa(ibVar));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                mb mbVar = (mb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.S1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    mbVar.S1 = null;
                }
                mv6 mv6Var = mbVar.U1;
                if (mv6Var != null && mbVar.T1 != null && mv6Var.m() >= mbVar.T1.size()) {
                    mbVar.U1 = null;
                }
                gi1 gi1Var = mbVar.a2;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.S1;
                mv6 mv6Var2 = mbVar.U1;
                aj1 aj1Var = gi1Var.a;
                aj1Var.z0 = tL_channelAdminLogEventsFilter2;
                aj1Var.B0 = mv6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && mv6Var2 == null) {
                    aj1Var.M.setSubtitle(xo6.M0(2131750997, null));
                } else {
                    aj1Var.M.setSubtitle(xo6.M0(2131750835, null));
                }
                aj1Var.f1(true);
                mbVar.dismiss();
                break;
            case 7:
                yc ycVar = (yc) obj;
                e eVar = ycVar.b;
                if (eVar instanceof yx1) {
                    ((yx1) eVar).ec(ycVar.d);
                    break;
                }
                break;
            case 8:
                ef efVar2 = (ef) obj;
                DialogInterface.OnClickListener onClickListener = efVar2.Q;
                if (onClickListener != null) {
                    onClickListener.onClick(efVar2, ((Integer) view.getTag()).intValue());
                }
                efVar2.dismiss();
                break;
            case 9:
                ((lf) obj).dismiss();
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((jl2) view).c(atomicBoolean.get(), true);
                break;
            case 11:
                ((kg3) obj).run();
                break;
            case 12:
                ((fu) obj).toggle();
                break;
            case 13:
                hy0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 14:
                ((c20) obj).dismiss();
                break;
            case 15:
                q90 q90Var = (q90) obj;
                if (view != q90Var.e) {
                    int i = ((p90) view).e;
                    if (q90Var.g0() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q90Var.getParentActivity());
                        String M02 = xo6.M0(2131748223, null);
                        ef efVar3 = alertDialog$Builder2.a;
                        efVar3.V = M02;
                        efVar3.X = xo6.a0("AutoDeleteConfirmMessage", null, 2131753819, xo6.c0(i * 60));
                        alertDialog$Builder2.g(xo6.M0(2131752532, null), new a00((byte) 9));
                        alertDialog$Builder2.j(xo6.M0(2131751083, null), new n(q90Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        q90Var.i0(view, true);
                        break;
                    }
                } else {
                    el.k(q90Var.getParentActivity(), null, new n4a((Object) q90Var, (byte) 8));
                    break;
                }
            case 16:
                ((ie0) obj).t0();
                break;
            case 17:
                ((xe0) obj).b(false);
                break;
            case 18:
                ((d10) obj).run();
                break;
            case 19:
                ((xo1) obj).run();
                break;
            case 20:
                kt0 kt0Var = ((nt0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((jz1) kt0Var).a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.i1(keyboardButton);
                break;
            case 21:
                ((h00) obj).run();
                break;
            case 22:
                ((gwc) obj).run();
                break;
            case 23:
                ((mu0) obj).w.n0(1);
                break;
            case 24:
                ku0 ku0Var = ((ou0) obj).d;
                nu0 nu0Var = ku0Var.a;
                nu0 nu0Var2 = ku0Var.a;
                TLRPC.Dialog T0 = nu0Var.getMessagesController().T0(nu0Var.a);
                if (T0 != null && T0.top_message != 0 && !nu0Var2.l0()) {
                    TLRPC.User a2 = nu0Var2.getMessagesController().a2(Long.valueOf(nu0Var2.a));
                    if (a2 != null && a2.bot_has_main_app) {
                        nu0Var2.getMessagesController().L3(nu0Var2, nu0Var2.getMessagesController().a2(Long.valueOf(nu0Var2.a)), null, nu0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        nu0Var2.o0(false);
                        break;
                    }
                } else {
                    iu0 iu0Var = new iu0(nu0Var2, b2);
                    if (!nu0Var2.l0()) {
                        iu0Var.run();
                        break;
                    } else {
                        nu0Var2.getMessagesController().y5(iu0Var, nu0Var2.a);
                        break;
                    }
                }
                break;
            case 25:
                ((h51) ((e51) obj).r1).j();
                w51.e();
                break;
            case 26:
                ((u51) obj).f();
                break;
            case 27:
                x61 x61Var = (x61) obj;
                kp kpVar = x61Var.f;
                int i2 = x61Var.a;
                boolean z = x61Var.r;
                x61Var.r = !z;
                x61Var.h.c(xo6.M0(!z ? 2131753655 : 2131753652, null), true, true);
                kpVar.a();
                kpVar.c(xo6.M0(x61Var.r ? 2131753653 : 2131753654, null), true, true);
                boolean z2 = x61Var.r;
                int i3 = x61Var.x;
                if (z2) {
                    x61Var.x = i3 | 1;
                } else {
                    x61Var.x = i3 & (-2);
                }
                pq7.v1(i2).c4.edit().putInt("dialog_botflags" + x61Var.s, x61Var.x).apply();
                TLMethod_account_toggleConnectedBotPaused tLMethod_account_toggleConnectedBotPaused = new TLMethod_account_toggleConnectedBotPaused();
                tLMethod_account_toggleConnectedBotPaused.peer = pq7.v1(i2).m1(x61Var.s);
                tLMethod_account_toggleConnectedBotPaused.paused = x61Var.r;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_toggleConnectedBotPaused, null);
                break;
            case 28:
                TL_account.TL_businessChatLink tL_businessChatLink = ((l71) obj).f;
                if (tL_businessChatLink != null) {
                    cn.g(tL_businessChatLink.link);
                    d61.b0(LaunchActivity.R()).k(false).j();
                    break;
                }
                break;
            default:
                u91 u91Var = (u91) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(u91Var.getContext());
                String M03 = xo6.M0(2131752021, null);
                jp jpVar = u91Var.c;
                if (TextUtils.isEmpty(jpVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) jpVar.i) + ")";
                }
                String concat = M03.concat(str);
                ef efVar4 = alertDialog$Builder3.a;
                efVar4.V = concat;
                efVar4.X = xo6.M0(2131744264, null);
                alertDialog$Builder3.j(u91Var.b.i, new wg0(u91Var, (byte) 25));
                alertDialog$Builder3.g(xo6.M0(2131752532, null), null);
                u91Var.d.showDialog(efVar4);
                View d = efVar4.d(-1);
                if (d instanceof TextView) {
                    int i4 = l8c.j7;
                    n9c.X((TextView) d, i4, null);
                    d.setBackground(l8c.H0(cn.M(6.0f), l8c.q1(0.12f, l8c.v0(null, i4, false))));
                    break;
                }
                break;
        }
    }
}
