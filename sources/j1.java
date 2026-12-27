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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                ((ps7) obj).run();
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
                    new i10(o9Var.getContext(), null, null, (d55) o9Var.e.get(0)).show();
                    break;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = qo6.M0(2131742260, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131742261, null);
                alertDialog$Builder.j(qo6.M0(2131747396, null), new xa(ibVar));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                mb mbVar = (mb) obj;
                z1c z1cVar = mbVar.S1;
                if (z1cVar.join && z1cVar.leave && z1cVar.edit_rank && z1cVar.invite && z1cVar.ban && z1cVar.unban && z1cVar.kick && z1cVar.unkick && z1cVar.promote && z1cVar.demote && z1cVar.info && z1cVar.settings && z1cVar.pinned && z1cVar.edit && z1cVar.delete && z1cVar.group_call && z1cVar.invites) {
                    mbVar.S1 = null;
                }
                fv6 fv6Var = mbVar.U1;
                if (fv6Var != null && mbVar.T1 != null && fv6Var.m() >= mbVar.T1.size()) {
                    mbVar.U1 = null;
                }
                ai1 ai1Var = mbVar.a2;
                z1c z1cVar2 = mbVar.S1;
                fv6 fv6Var2 = mbVar.U1;
                ui1 ui1Var = ai1Var.a;
                ui1Var.z0 = z1cVar2;
                ui1Var.B0 = fv6Var2;
                if (z1cVar2 == null && fv6Var2 == null) {
                    ui1Var.M.setSubtitle(qo6.M0(2131750997, null));
                } else {
                    ui1Var.M.setSubtitle(qo6.M0(2131750835, null));
                }
                ui1Var.f1(true);
                mbVar.dismiss();
                break;
            case 7:
                yc ycVar = (yc) obj;
                e eVar = ycVar.b;
                if (eVar instanceof rx1) {
                    ((rx1) eVar).ic(ycVar.d);
                    break;
                }
                break;
            case 8:
                df dfVar2 = (df) obj;
                DialogInterface.OnClickListener onClickListener = dfVar2.Q;
                if (onClickListener != null) {
                    onClickListener.onClick(dfVar2, ((Integer) view.getTag()).intValue());
                }
                dfVar2.dismiss();
                break;
            case 9:
                ((kf) obj).dismiss();
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((al2) view).c(atomicBoolean.get(), true);
                break;
            case 11:
                ((bg3) obj).run();
                break;
            case 12:
                ((du) obj).toggle();
                break;
            case 13:
                cy0 webView = ((m) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 14:
                ((a20) obj).dismiss();
                break;
            case 15:
                o90 o90Var = (o90) obj;
                if (view != o90Var.e) {
                    int i = ((n90) view).e;
                    if (o90Var.h0() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(o90Var.getParentActivity());
                        String M02 = qo6.M0(2131748226, null);
                        df dfVar3 = alertDialog$Builder2.a;
                        dfVar3.V = M02;
                        dfVar3.X = qo6.a0("AutoDeleteConfirmMessage", null, 2131753819, qo6.c0(i * 60));
                        alertDialog$Builder2.g(qo6.M0(2131752532, null), new yz((byte) 9));
                        alertDialog$Builder2.j(qo6.M0(2131751083, null), new n(o90Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        o90Var.j0(view, true);
                        break;
                    }
                } else {
                    dl.k(o90Var.getParentActivity(), null, new g4a((Object) o90Var, (byte) 8));
                    break;
                }
            case 16:
                ((ge0) obj).u0();
                break;
            case 17:
                ((ve0) obj).b(false);
                break;
            case 18:
                ((b10) obj).run();
                break;
            case 19:
                ((ro1) obj).run();
                break;
            case 20:
                ft0 ft0Var = ((it0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((cz1) ft0Var).a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.i1(keyboardButton);
                break;
            case 21:
                ((f00) obj).run();
                break;
            case 22:
                ((lfe) obj).run();
                break;
            case 23:
                ((hu0) obj).w.o0(1);
                break;
            case 24:
                fu0 fu0Var = ((ju0) obj).d;
                iu0 iu0Var = fu0Var.a;
                iu0 iu0Var2 = fu0Var.a;
                TLRPC.Dialog U0 = iu0Var.getMessagesController().U0(iu0Var.a);
                if (U0 != null && U0.top_message != 0 && !iu0Var2.m0()) {
                    TLRPC.User b22 = iu0Var2.getMessagesController().b2(Long.valueOf(iu0Var2.a));
                    if (b22 != null && b22.bot_has_main_app) {
                        iu0Var2.getMessagesController().N3(iu0Var2, iu0Var2.getMessagesController().b2(Long.valueOf(iu0Var2.a)), null, iu0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        iu0Var2.p0(false);
                        break;
                    }
                } else {
                    du0 du0Var = new du0(iu0Var2, b2);
                    if (!iu0Var2.m0()) {
                        du0Var.run();
                        break;
                    } else {
                        iu0Var2.getMessagesController().A5(du0Var, iu0Var2.a);
                        break;
                    }
                }
                break;
            case 25:
                ((b51) ((y41) obj).r1).j();
                q51.e();
                break;
            case 26:
                ((o51) obj).f();
                break;
            case 27:
                r61 r61Var = (r61) obj;
                ip ipVar = r61Var.f;
                int i2 = r61Var.a;
                boolean z = r61Var.r;
                r61Var.r = !z;
                r61Var.h.c(qo6.M0(!z ? 2131753655 : 2131753652, null), true, true);
                ipVar.a();
                ipVar.c(qo6.M0(r61Var.r ? 2131753653 : 2131753654, null), true, true);
                boolean z2 = r61Var.r;
                int i3 = r61Var.x;
                if (z2) {
                    r61Var.x = i3 | 1;
                } else {
                    r61Var.x = i3 & (-2);
                }
                kq7.w1(i2).c4.edit().putInt("dialog_botflags" + r61Var.s, r61Var.x).apply();
                nuc nucVar = new nuc();
                nucVar.peer = kq7.w1(i2).n1(r61Var.s);
                nucVar.paused = r61Var.r;
                ConnectionsManager.getInstance(i2).sendRequest(nucVar, null);
                break;
            case 28:
                TL_account.TL_businessChatLink tL_businessChatLink = ((f71) obj).f;
                if (tL_businessChatLink != null) {
                    an.g(tL_businessChatLink.link);
                    x51.b0(LaunchActivity.R()).k(false).j();
                    break;
                }
                break;
            default:
                o91 o91Var = (o91) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(o91Var.getContext());
                String M03 = qo6.M0(2131752021, null);
                hp hpVar = o91Var.c;
                if (TextUtils.isEmpty(hpVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) hpVar.i) + ")";
                }
                String concat = M03.concat(str);
                df dfVar4 = alertDialog$Builder3.a;
                dfVar4.V = concat;
                dfVar4.X = qo6.M0(2131744267, null);
                alertDialog$Builder3.j(o91Var.b.i, new tg0(o91Var, (byte) 25));
                alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
                o91Var.d.showDialog(dfVar4);
                View d = dfVar4.d(-1);
                if (d instanceof TextView) {
                    int i4 = ord.j7;
                    qsd.X((TextView) d, i4, null);
                    d.setBackground(ord.H0(an.M(6.0f), ord.q1(0.12f, ord.v0(null, i4, false))));
                    break;
                }
                break;
        }
    }
}
