// default package

import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                ((ll7) obj).run();
                break;
            case 2:
                ((o5) obj).dismiss();
                break;
            case 3:
                r6 r6Var = (r6) obj;
                a aVar = r6Var.b;
                r7 r7Var = (r7) view;
                if (!r7Var.t()) {
                    if (!r7Var.v()) {
                        r6Var.n(((Integer) view.getTag()).intValue());
                        break;
                    } else {
                        aVar.H(r7Var.T(true));
                        break;
                    }
                } else if (aVar.y0.a()) {
                    r7Var.U(null, null);
                    break;
                }
                break;
            case 4:
                m9 m9Var = (m9) obj;
                if (m9Var.e.size() != 1) {
                    new k9(m9Var.getContext()).show();
                    break;
                } else {
                    new t00(m9Var.getContext(), null, null, (c15) m9Var.e.get(0)).show();
                    break;
                }
            case 5:
                gb gbVar = (gb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gbVar.getContext());
                String M0 = ki6.M0(2131742260, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131742261, null);
                alertDialog$Builder.j(ki6.M0(2131747396, null), new va(gbVar));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                kb kbVar = (kb) obj;
                hub hubVar = kbVar.S1;
                if (hubVar.join && hubVar.leave && hubVar.edit_rank && hubVar.invite && hubVar.ban && hubVar.unban && hubVar.kick && hubVar.unkick && hubVar.promote && hubVar.demote && hubVar.info && hubVar.settings && hubVar.pinned && hubVar.edit && hubVar.delete && hubVar.group_call && hubVar.invites) {
                    kbVar.S1 = null;
                }
                xo6 xo6Var = kbVar.U1;
                if (xo6Var != null && kbVar.T1 != null && xo6Var.m() >= kbVar.T1.size()) {
                    kbVar.U1 = null;
                }
                sg1 sg1Var = kbVar.a2;
                hub hubVar2 = kbVar.S1;
                xo6 xo6Var2 = kbVar.U1;
                jh1 jh1Var = sg1Var.a;
                jh1Var.z0 = hubVar2;
                jh1Var.B0 = xo6Var2;
                if (hubVar2 == null && xo6Var2 == null) {
                    jh1Var.M.setSubtitle(ki6.M0(2131750997, null));
                } else {
                    jh1Var.M.setSubtitle(ki6.M0(2131750835, null));
                }
                jh1Var.f1(true);
                kbVar.dismiss();
                break;
            case 7:
                uc ucVar = (uc) obj;
                e eVar = ucVar.b;
                if (eVar instanceof yv1) {
                    ((yv1) eVar).ic(ucVar.d);
                    break;
                }
                break;
            case 8:
                ze zeVar2 = (ze) obj;
                DialogInterface.OnClickListener onClickListener = zeVar2.Q;
                if (onClickListener != null) {
                    onClickListener.onClick(zeVar2, ((Integer) view.getTag()).intValue());
                }
                zeVar2.dismiss();
                break;
            case 9:
                ((ff) obj).dismiss();
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((ni2) view).c(atomicBoolean.get(), true);
                break;
            case 11:
                ((ed3) obj).run();
                break;
            case 12:
                ((pt) obj).toggle();
                break;
            case 13:
                cx0 webView = ((k) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 14:
                ((l10) obj).dismiss();
                break;
            case 15:
                y80 y80Var = (y80) obj;
                byte b3 = 9;
                if (view != y80Var.e) {
                    int i = ((x80) view).e;
                    if (y80Var.h0() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(y80Var.getParentActivity());
                        String M02 = ki6.M0(2131748226, null);
                        ze zeVar3 = alertDialog$Builder2.a;
                        zeVar3.V = M02;
                        zeVar3.X = ki6.a0("AutoDeleteConfirmMessage", null, 2131753819, ki6.c0(i * 60));
                        alertDialog$Builder2.g(ki6.M0(2131752532, null), new jz((byte) 9));
                        alertDialog$Builder2.j(ki6.M0(2131751083, null), new n(y80Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        y80Var.j0(view, true);
                        break;
                    }
                } else {
                    qk.k(y80Var.getParentActivity(), null, new i75(y80Var, b3));
                    break;
                }
            case 16:
                ((qd0) obj).u0();
                break;
            case 17:
                ((de0) obj).b(false);
                break;
            case 18:
                ((m00) obj).run();
                break;
            case 19:
                ((gn1) obj).run();
                break;
            case 20:
                hs0 hs0Var = ((ks0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((ix1) hs0Var).a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.i1(keyboardButton);
                break;
            case 21:
                ((qz) obj).run();
                break;
            case 22:
                ((a6f) obj).run();
                break;
            case 23:
                ((jt0) obj).w.o0(1);
                break;
            case 24:
                pp6 pp6Var = ((lt0) obj).d;
                kt0 kt0Var = (kt0) pp6Var.b;
                kt0 kt0Var2 = (kt0) pp6Var.b;
                yxb U0 = kt0Var.getMessagesController().U0(kt0Var.a);
                boolean z = (U0 == null || U0.top_message == 0) ? false : true;
                long j = kt0Var2.a;
                if (z && !kt0Var2.m0()) {
                    qzc b22 = kt0Var2.getMessagesController().b2(Long.valueOf(kt0Var2.a));
                    if (b22 != null && b22.bot_has_main_app) {
                        kt0Var2.getMessagesController().N3(kt0Var2, kt0Var2.getMessagesController().b2(Long.valueOf(j)), null, kt0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        kt0Var2.p0(false);
                        break;
                    }
                } else {
                    gt0 gt0Var = new gt0(kt0Var2, b2);
                    if (!kt0Var2.m0()) {
                        gt0Var.run();
                        break;
                    } else {
                        kt0Var2.getMessagesController().A5(gt0Var, j);
                        break;
                    }
                }
                break;
            case 25:
                ((y31) ((v31) obj).r1).j();
                n41.e();
                break;
            case 26:
                ((l41) obj).f();
                break;
            case 27:
                o51 o51Var = (o51) obj;
                vo voVar = o51Var.f;
                int i2 = o51Var.a;
                boolean z2 = o51Var.r;
                o51Var.r = !z2;
                o51Var.h.c(ki6.M0(!z2 ? 2131753655 : 2131753652, null), true, true);
                voVar.a();
                voVar.c(ki6.M0(o51Var.r ? 2131753653 : 2131753654, null), true, true);
                boolean z3 = o51Var.r;
                int i3 = o51Var.x;
                if (z3) {
                    o51Var.x = i3 | 1;
                } else {
                    o51Var.x = i3 & (-2);
                }
                gj7.w1(i2).c4.edit().putInt("dialog_botflags" + o51Var.s, o51Var.x).apply();
                smd smdVar = new smd();
                smdVar.peer = gj7.w1(i2).n1(o51Var.s);
                smdVar.paused = o51Var.r;
                ConnectionsManager.getInstance(i2).sendRequest(smdVar, null);
                break;
            case 28:
                wrb wrbVar = ((c61) obj).f;
                if (wrbVar != null) {
                    nm.g(wrbVar.link);
                    u41.b0(LaunchActivity.R()).k(false).j();
                    break;
                }
                break;
            default:
                j81 j81Var = (j81) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(j81Var.getContext());
                String M03 = ki6.M0(2131752021, null);
                uo uoVar = j81Var.c;
                if (TextUtils.isEmpty(uoVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) uoVar.i) + ")";
                }
                String concat = M03.concat(str);
                ze zeVar4 = alertDialog$Builder3.a;
                zeVar4.V = concat;
                zeVar4.X = ki6.M0(2131744267, null);
                alertDialog$Builder3.j(j81Var.b.i, new ag0(j81Var, (byte) 25));
                alertDialog$Builder3.g(ki6.M0(2131752532, null), null);
                j81Var.d.showDialog(zeVar4);
                View d = zeVar4.d(-1);
                if (d instanceof TextView) {
                    int i4 = aje.j7;
                    cke.X((TextView) d, i4, null);
                    d.setBackground(aje.H0(nm.M(6.0f), aje.q1(0.12f, aje.v0(null, i4, false))));
                    break;
                }
                break;
        }
    }
}
