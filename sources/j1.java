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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                ((gs7) obj).run();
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
                        aVar.H(t7Var.T(true));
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
                    new k10(o9Var.getContext(), null, null, (g55) o9Var.e.get(0)).show();
                    break;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = uo6.M0(2131742260, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131742261, null);
                alertDialog$Builder.j(uo6.M0(2131747396, null), new xa(ibVar));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                mb mbVar = (mb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.S1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    mbVar.S1 = null;
                }
                jv6 jv6Var = mbVar.U1;
                if (jv6Var != null && mbVar.T1 != null && jv6Var.m() >= mbVar.T1.size()) {
                    mbVar.U1 = null;
                }
                ei1 ei1Var = mbVar.a2;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.S1;
                jv6 jv6Var2 = mbVar.U1;
                yi1 yi1Var = ei1Var.a;
                yi1Var.z0 = tL_channelAdminLogEventsFilter2;
                yi1Var.B0 = jv6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && jv6Var2 == null) {
                    yi1Var.M.setSubtitle(uo6.M0(2131750997, null));
                } else {
                    yi1Var.M.setSubtitle(uo6.M0(2131750835, null));
                }
                yi1Var.f1(true);
                mbVar.dismiss();
                break;
            case 7:
                yc ycVar = (yc) obj;
                e eVar = ycVar.b;
                if (eVar instanceof wx1) {
                    ((wx1) eVar).fc(ycVar.d);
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
                ((hl2) view).c(atomicBoolean.get(), true);
                break;
            case 11:
                ((hg3) obj).run();
                break;
            case 12:
                ((fu) obj).toggle();
                break;
            case 13:
                gy0 webView = ((m) obj).f.getWebView();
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
                        String M02 = uo6.M0(2131748226, null);
                        ef efVar3 = alertDialog$Builder2.a;
                        efVar3.V = M02;
                        efVar3.X = uo6.a0("AutoDeleteConfirmMessage", null, 2131753819, uo6.c0(i * 60));
                        alertDialog$Builder2.g(uo6.M0(2131752532, null), new a00((byte) 9));
                        alertDialog$Builder2.j(uo6.M0(2131751083, null), new n(q90Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        q90Var.i0(view, true);
                        break;
                    }
                } else {
                    el.k(q90Var.getParentActivity(), null, new m3a((Object) q90Var, (byte) 8));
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
                ((vo1) obj).run();
                break;
            case 20:
                jt0 jt0Var = ((mt0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((hz1) jt0Var).a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.i1(keyboardButton);
                break;
            case 21:
                ((h00) obj).run();
                break;
            case 22:
                ((xuc) obj).run();
                break;
            case 23:
                ((lu0) obj).w.n0(1);
                break;
            case 24:
                ju0 ju0Var = ((nu0) obj).d;
                mu0 mu0Var = ju0Var.a;
                mu0 mu0Var2 = ju0Var.a;
                TLRPC.Dialog U0 = mu0Var.getMessagesController().U0(mu0Var.a);
                if (U0 != null && U0.top_message != 0 && !mu0Var2.l0()) {
                    TLRPC.User b22 = mu0Var2.getMessagesController().b2(Long.valueOf(mu0Var2.a));
                    if (b22 != null && b22.bot_has_main_app) {
                        mu0Var2.getMessagesController().M3(mu0Var2, mu0Var2.getMessagesController().b2(Long.valueOf(mu0Var2.a)), null, mu0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        mu0Var2.o0(false);
                        break;
                    }
                } else {
                    hu0 hu0Var = new hu0(mu0Var2, b2);
                    if (!mu0Var2.l0()) {
                        hu0Var.run();
                        break;
                    } else {
                        mu0Var2.getMessagesController().z5(hu0Var, mu0Var2.a);
                        break;
                    }
                }
                break;
            case 25:
                ((f51) ((c51) obj).r1).j();
                u51.e();
                break;
            case 26:
                ((s51) obj).f();
                break;
            case 27:
                v61 v61Var = (v61) obj;
                kp kpVar = v61Var.f;
                int i2 = v61Var.a;
                boolean z = v61Var.r;
                v61Var.r = !z;
                v61Var.h.c(uo6.M0(!z ? 2131753655 : 2131753652, null), true, true);
                kpVar.a();
                kpVar.c(uo6.M0(v61Var.r ? 2131753653 : 2131753654, null), true, true);
                boolean z2 = v61Var.r;
                int i3 = v61Var.x;
                if (z2) {
                    v61Var.x = i3 | 1;
                } else {
                    v61Var.x = i3 & (-2);
                }
                cq7.w1(i2).c4.edit().putInt("dialog_botflags" + v61Var.s, v61Var.x).apply();
                TLMethod_account_toggleConnectedBotPaused tLMethod_account_toggleConnectedBotPaused = new TLMethod_account_toggleConnectedBotPaused();
                tLMethod_account_toggleConnectedBotPaused.peer = cq7.w1(i2).n1(v61Var.s);
                tLMethod_account_toggleConnectedBotPaused.paused = v61Var.r;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_toggleConnectedBotPaused, null);
                break;
            case 28:
                TL_account.TL_businessChatLink tL_businessChatLink = ((j71) obj).f;
                if (tL_businessChatLink != null) {
                    cn.g(tL_businessChatLink.link);
                    b61.b0(LaunchActivity.R()).k(false).j();
                    break;
                }
                break;
            default:
                s91 s91Var = (s91) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(s91Var.getContext());
                String M03 = uo6.M0(2131752021, null);
                jp jpVar = s91Var.c;
                if (TextUtils.isEmpty(jpVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) jpVar.i) + ")";
                }
                String concat = M03.concat(str);
                ef efVar4 = alertDialog$Builder3.a;
                efVar4.V = concat;
                efVar4.X = uo6.M0(2131744267, null);
                alertDialog$Builder3.j(s91Var.b.i, new wg0(s91Var, (byte) 25));
                alertDialog$Builder3.g(uo6.M0(2131752532, null), null);
                s91Var.d.showDialog(efVar4);
                View d = efVar4.d(-1);
                if (d instanceof TextView) {
                    int i4 = d7c.j7;
                    f8c.X((TextView) d, i4, null);
                    d.setBackground(d7c.H0(cn.M(6.0f), d7c.q1(0.12f, d7c.v0(null, i4, false))));
                    break;
                }
                break;
        }
    }
}
