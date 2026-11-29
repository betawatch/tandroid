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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
                ((eh7) obj).run();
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
                        aVar.D(r7Var.T(true));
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
                    new tz(l9Var.getContext(), null, null, (cx4) l9Var.e.get(0)).show();
                    break;
                }
            case 5:
                fb fbVar = (fb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fbVar.getContext());
                String M0 = nd6.M0(2131742513, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131742514, null);
                alertDialog$Builder.j(nd6.M0(2131747526, null), new ua(fbVar));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                jb jbVar = (jb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = jbVar.T1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    jbVar.T1 = null;
                }
                zj6 zj6Var = jbVar.V1;
                if (zj6Var != null && jbVar.U1 != null && zj6Var.m() >= jbVar.U1.size()) {
                    jbVar.V1 = null;
                }
                bg1 bg1Var = jbVar.b2;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = jbVar.T1;
                zj6 zj6Var2 = jbVar.V1;
                wg1 wg1Var = bg1Var.a;
                wg1Var.w0 = tL_channelAdminLogEventsFilter2;
                wg1Var.y0 = zj6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && zj6Var2 == null) {
                    wg1Var.J.setSubtitle(nd6.M0(2131751007, null));
                } else {
                    wg1Var.J.setSubtitle(nd6.M0(2131750845, null));
                }
                wg1Var.X0(true);
                jbVar.dismiss();
                break;
            case 7:
                uc ucVar = (uc) obj;
                e eVar = ucVar.b;
                if (eVar instanceof zv1) {
                    ((zv1) eVar).Ub(ucVar.d);
                    break;
                }
                break;
            case 8:
                ((oe) obj).dismiss();
                break;
            case 9:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ai2) view).c(atomicBoolean.get(), true);
                break;
            case 10:
                ((ke3) obj).run();
                break;
            case 11:
                ((et) obj).toggle();
                break;
            case 12:
                mw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 13:
                ((m00) obj).dismiss();
                break;
            case 14:
                w70 w70Var = (w70) obj;
                if (view != w70Var.e) {
                    int i = ((v70) view).e;
                    if (w70Var.Z() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(w70Var.getParentActivity());
                        String M02 = nd6.M0(2131748309, null);
                        ie ieVar2 = alertDialog$Builder2.a;
                        ieVar2.S = M02;
                        ieVar2.U = nd6.a0("AutoDeleteConfirmMessage", null, 2131753826, nd6.c0(i * 60));
                        alertDialog$Builder2.g(nd6.M0(2131752538, null), new w00((byte) 7));
                        alertDialog$Builder2.j(nd6.M0(2131751093, null), new o(w70Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        w70Var.b0(view, true);
                        break;
                    }
                } else {
                    jk.k(w70Var.getParentActivity(), null, new tp9((Object) w70Var, (byte) 9));
                    break;
                }
            case 15:
                ((oc0) obj).k0();
                break;
            case 16:
                ((dd0) obj).b(false);
                break;
            case 17:
                ((mz) obj).run();
                break;
            case 18:
                ((mz) obj).run();
                break;
            case 19:
                lr0 lr0Var = ((or0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((hx1) lr0Var).a;
                int i2 = ChatActivityEnterView.f8;
                chatActivityEnterView.e1(keyboardButton);
                break;
            case 20:
                ((f00) obj).run();
                break;
            case 21:
                ((zdc) obj).run();
                break;
            case 22:
                ((qs0) obj).w.g0(1);
                break;
            case 23:
                os0 os0Var = ((ss0) obj).d;
                rs0 rs0Var = os0Var.a;
                rs0 rs0Var2 = os0Var.a;
                TLRPC.Dialog T0 = rs0Var.getMessagesController().T0(rs0Var.a);
                if (T0 != null && T0.top_message != 0 && !rs0Var2.e0()) {
                    TLRPC.User Y1 = rs0Var2.getMessagesController().Y1(Long.valueOf(rs0Var2.a));
                    if (Y1 != null && Y1.bot_has_main_app) {
                        rs0Var2.getMessagesController().H3(rs0Var2, rs0Var2.getMessagesController().Y1(Long.valueOf(rs0Var2.a)), null, rs0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        rs0Var2.h0(false);
                        break;
                    }
                } else {
                    ls0 ls0Var = new ls0(rs0Var2, b2);
                    if (!rs0Var2.e0()) {
                        ls0Var.run();
                        break;
                    } else {
                        rs0Var2.getMessagesController().u5(ls0Var, rs0Var2.a);
                        break;
                    }
                }
                break;
            case 24:
                ((g31) ((d31) obj).o1).j();
                v31.e();
                break;
            case 25:
                ((t31) obj).f();
                break;
            case 26:
                x41 x41Var = (x41) obj;
                jo joVar = x41Var.f;
                int i3 = x41Var.a;
                boolean z = x41Var.r;
                x41Var.r = !z;
                x41Var.h.c(nd6.M0(!z ? 2131753662 : 2131753659, null), true, true);
                joVar.a();
                joVar.c(nd6.M0(x41Var.r ? 2131753660 : 2131753661, null), true, true);
                boolean z2 = x41Var.r;
                int i4 = x41Var.x;
                if (z2) {
                    x41Var.x = i4 | 1;
                } else {
                    x41Var.x = i4 & (-2);
                }
                ye7.t1(i3).X3.edit().putInt("dialog_botflags" + x41Var.s, x41Var.x).apply();
                TL_account.toggleConnectedBotPaused toggleconnectedbotpaused = new TL_account.toggleConnectedBotPaused();
                toggleconnectedbotpaused.peer = ye7.t1(i3).k1(x41Var.s);
                toggleconnectedbotpaused.paused = x41Var.r;
                ConnectionsManager.getInstance(i3).sendRequest(toggleconnectedbotpaused, null);
                break;
            case 27:
                TL_account.TL_businessChatLink tL_businessChatLink = ((l51) obj).f;
                if (tL_businessChatLink != null) {
                    hm.g(tL_businessChatLink.link);
                    d41.b0(LaunchActivity.Q()).k(false).j();
                    break;
                }
                break;
            case 28:
                r71 r71Var = (r71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(r71Var.getContext());
                String M03 = nd6.M0(2131752031, null);
                io ioVar = r71Var.c;
                if (TextUtils.isEmpty(ioVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) ioVar.i) + ")";
                }
                String concat = M03.concat(str);
                ie ieVar3 = alertDialog$Builder3.a;
                ieVar3.S = concat;
                ieVar3.U = nd6.M0(2131744439, null);
                alertDialog$Builder3.j(r71Var.b.i, new zg0(r71Var, (byte) 24));
                alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
                r71Var.d.showDialog(ieVar3);
                View c = ieVar3.c(-1);
                if (c instanceof TextView) {
                    int i5 = brb.p7;
                    asb.X((TextView) c, i5, null);
                    c.setBackground(brb.H0(hm.L(6.0f), brb.p1(0.12f, brb.w0(null, i5, false))));
                    break;
                }
                break;
            default:
                z71 z71Var = (z71) ((x71) obj).f;
                z71Var.M = !z71Var.M;
                z71Var.A0(true);
                z71Var.y0();
                break;
        }
    }
}
