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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                ((um7) obj).run();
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
                o9 o9Var = (o9) obj;
                if (o9Var.e.size() != 1) {
                    new m9(o9Var.getContext()).show();
                    break;
                } else {
                    new f00(o9Var.getContext(), null, null, (h05) o9Var.e.get(0)).show();
                    break;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = wi6.M0(2131742288, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.M0(2131742289, null);
                alertDialog$Builder.j(wi6.M0(2131747424, null), new xa(ibVar));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                mb mbVar = (mb) obj;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter = mbVar.P1;
                if (tL_channelAdminLogEventsFilter.join && tL_channelAdminLogEventsFilter.leave && tL_channelAdminLogEventsFilter.edit_rank && tL_channelAdminLogEventsFilter.invite && tL_channelAdminLogEventsFilter.ban && tL_channelAdminLogEventsFilter.unban && tL_channelAdminLogEventsFilter.kick && tL_channelAdminLogEventsFilter.unkick && tL_channelAdminLogEventsFilter.promote && tL_channelAdminLogEventsFilter.demote && tL_channelAdminLogEventsFilter.info && tL_channelAdminLogEventsFilter.settings && tL_channelAdminLogEventsFilter.pinned && tL_channelAdminLogEventsFilter.edit && tL_channelAdminLogEventsFilter.delete && tL_channelAdminLogEventsFilter.group_call && tL_channelAdminLogEventsFilter.invites) {
                    mbVar.P1 = null;
                }
                kp6 kp6Var = mbVar.R1;
                if (kp6Var != null && mbVar.Q1 != null && kp6Var.m() >= mbVar.Q1.size()) {
                    mbVar.R1 = null;
                }
                lg1 lg1Var = mbVar.X1;
                TLRPC.TL_channelAdminLogEventsFilter tL_channelAdminLogEventsFilter2 = mbVar.P1;
                kp6 kp6Var2 = mbVar.R1;
                fh1 fh1Var = lg1Var.a;
                fh1Var.w0 = tL_channelAdminLogEventsFilter2;
                fh1Var.y0 = kp6Var2;
                if (tL_channelAdminLogEventsFilter2 == null && kp6Var2 == null) {
                    fh1Var.J.setSubtitle(wi6.M0(2131751030, null));
                } else {
                    fh1Var.J.setSubtitle(wi6.M0(2131750868, null));
                }
                fh1Var.Y0(true);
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
                ((uf3) obj).run();
                break;
            case 11:
                ((dt) obj).toggle();
                break;
            case 12:
                qw0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 13:
                ((x00) obj).dismiss();
                break;
            case 14:
                f80 f80Var = (f80) obj;
                if (view != f80Var.e) {
                    int i = ((e80) view).e;
                    if (f80Var.Z() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(f80Var.getParentActivity());
                        String M02 = wi6.M0(2131748256, null);
                        de deVar3 = alertDialog$Builder2.a;
                        deVar3.S = M02;
                        deVar3.U = wi6.a0("AutoDeleteConfirmMessage", null, 2131753851, wi6.c0(i * 60));
                        alertDialog$Builder2.g(wi6.M0(2131752564, null), new sz((byte) 8));
                        alertDialog$Builder2.j(wi6.M0(2131751116, null), new o(f80Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        f80Var.b0(view, true);
                        break;
                    }
                } else {
                    dk.k(f80Var.getParentActivity(), null, new vx9((Object) f80Var, (byte) 9));
                    break;
                }
            case 15:
                ((xc0) obj).m0();
                break;
            case 16:
                ((md0) obj).b(false);
                break;
            case 17:
                ((yz) obj).run();
                break;
            case 18:
                ((an1) obj).run();
                break;
            case 19:
                sr0 sr0Var = ((vr0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((fx1) sr0Var).a;
                int i2 = ChatActivityEnterView.V7;
                chatActivityEnterView.c1(keyboardButton);
                break;
            case 20:
                ((vz) obj).run();
                break;
            case 21:
                ((ync) obj).run();
                break;
            case 22:
                ((us0) obj).w.g0(1);
                break;
            case 23:
                ss0 ss0Var = ((ws0) obj).d;
                vs0 vs0Var = ss0Var.a;
                vs0 vs0Var2 = ss0Var.a;
                TLRPC.Dialog S0 = vs0Var.getMessagesController().S0(vs0Var.a);
                if (S0 != null && S0.top_message != 0 && !vs0Var2.e0()) {
                    TLRPC.User Z1 = vs0Var2.getMessagesController().Z1(Long.valueOf(vs0Var2.a));
                    if (Z1 != null && Z1.bot_has_main_app) {
                        vs0Var2.getMessagesController().J3(vs0Var2, vs0Var2.getMessagesController().Z1(Long.valueOf(vs0Var2.a)), null, vs0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        vs0Var2.h0(false);
                        break;
                    }
                } else {
                    qs0 qs0Var = new qs0(vs0Var2, b2);
                    if (!vs0Var2.e0()) {
                        qs0Var.run();
                        break;
                    } else {
                        vs0Var2.getMessagesController().w5(qs0Var, vs0Var2.a);
                        break;
                    }
                }
                break;
            case 24:
                ((m31) ((j31) obj).o1).j();
                b41.e();
                break;
            case 25:
                ((z31) obj).f();
                break;
            case 26:
                d51 d51Var = (d51) obj;
                jo joVar = d51Var.f;
                int i3 = d51Var.a;
                boolean z = d51Var.r;
                d51Var.r = !z;
                d51Var.h.c(wi6.M0(!z ? 2131753687 : 2131753684, null), true, true);
                joVar.a();
                joVar.c(wi6.M0(d51Var.r ? 2131753685 : 2131753686, null), true, true);
                boolean z2 = d51Var.r;
                int i4 = d51Var.x;
                if (z2) {
                    d51Var.x = i4 | 1;
                } else {
                    d51Var.x = i4 & (-2);
                }
                pk7.u1(i3).Z3.edit().putInt("dialog_botflags" + d51Var.s, d51Var.x).apply();
                TLMethod_account_toggleConnectedBotPaused tLMethod_account_toggleConnectedBotPaused = new TLMethod_account_toggleConnectedBotPaused();
                tLMethod_account_toggleConnectedBotPaused.peer = pk7.u1(i3).l1(d51Var.s);
                tLMethod_account_toggleConnectedBotPaused.paused = d51Var.r;
                ConnectionsManager.getInstance(i3).sendRequest(tLMethod_account_toggleConnectedBotPaused, null);
                break;
            case 27:
                TL_account.TL_businessChatLink tL_businessChatLink = ((r51) obj).f;
                if (tL_businessChatLink != null) {
                    bm.g(tL_businessChatLink.link);
                    j41.b0(LaunchActivity.R()).k(false).j();
                    break;
                }
                break;
            case 28:
                a81 a81Var = (a81) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(a81Var.getContext());
                String M03 = wi6.M0(2131752054, null);
                io ioVar = a81Var.c;
                if (TextUtils.isEmpty(ioVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) ioVar.i) + ")";
                }
                String concat = M03.concat(str);
                de deVar4 = alertDialog$Builder3.a;
                deVar4.S = concat;
                deVar4.U = wi6.M0(2131744295, null);
                alertDialog$Builder3.j(a81Var.b.i, new mh0(a81Var, (byte) 23));
                alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                a81Var.d.showDialog(deVar4);
                View d = deVar4.d(-1);
                if (d instanceof TextView) {
                    int i5 = p0c.j7;
                    r1c.X((TextView) d, i5, null);
                    d.setBackground(p0c.H0(bm.M(6.0f), p0c.p1(0.12f, p0c.v0(null, i5, false))));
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
