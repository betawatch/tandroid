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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                ((qm7) obj).run();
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
                        aVar.H(r7Var.U(true));
                        break;
                    }
                } else if (aVar.y0.a()) {
                    r7Var.V(null, null);
                    break;
                }
                break;
            case 4:
                m9 m9Var = (m9) obj;
                if (m9Var.e.size() != 1) {
                    new k9(m9Var.getContext()).show();
                    break;
                } else {
                    new t00(m9Var.getContext(), null, null, (d15) m9Var.e.get(0)).show();
                    break;
                }
            case 5:
                gb gbVar = (gb) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gbVar.getContext());
                String M0 = fj6.M0(2131742225, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131742226, null);
                alertDialog$Builder.j(fj6.M0(2131747363, null), new va(gbVar));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                kb kbVar = (kb) obj;
                pwb pwbVar = kbVar.S1;
                if (pwbVar.join && pwbVar.leave && pwbVar.edit_rank && pwbVar.invite && pwbVar.ban && pwbVar.unban && pwbVar.kick && pwbVar.unkick && pwbVar.promote && pwbVar.demote && pwbVar.info && pwbVar.settings && pwbVar.pinned && pwbVar.edit && pwbVar.delete && pwbVar.group_call && pwbVar.invites) {
                    kbVar.S1 = null;
                }
                sp6 sp6Var = kbVar.U1;
                if (sp6Var != null && kbVar.T1 != null && sp6Var.m() >= kbVar.T1.size()) {
                    kbVar.U1 = null;
                }
                tg1 tg1Var = kbVar.a2;
                pwb pwbVar2 = kbVar.S1;
                sp6 sp6Var2 = kbVar.U1;
                kh1 kh1Var = tg1Var.a;
                kh1Var.z0 = pwbVar2;
                kh1Var.B0 = sp6Var2;
                if (pwbVar2 == null && sp6Var2 == null) {
                    kh1Var.M.setSubtitle(fj6.M0(2131750997, null));
                } else {
                    kh1Var.M.setSubtitle(fj6.M0(2131750835, null));
                }
                kh1Var.f1(true);
                kbVar.dismiss();
                break;
            case 7:
                uc ucVar = (uc) obj;
                e eVar = ucVar.b;
                if (eVar instanceof yv1) {
                    ((yv1) eVar).kc(ucVar.d);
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
                ((oi2) view).c(atomicBoolean.get(), true);
                break;
            case 11:
                ((fd3) obj).run();
                break;
            case 12:
                ((pt) obj).toggle();
                break;
            case 13:
                dx0 webView = ((k) obj).f.getWebView();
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
                        String M02 = fj6.M0(2131748193, null);
                        ze zeVar3 = alertDialog$Builder2.a;
                        zeVar3.V = M02;
                        zeVar3.X = fj6.a0("AutoDeleteConfirmMessage", null, 2131753819, fj6.c0(i * 60));
                        alertDialog$Builder2.g(fj6.M0(2131752532, null), new jz((byte) 9));
                        alertDialog$Builder2.j(fj6.M0(2131751083, null), new n(y80Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        y80Var.j0(view, true);
                        break;
                    }
                } else {
                    qk.k(y80Var.getParentActivity(), null, new j75(y80Var, b3));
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
                ((hn1) obj).run();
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
                ((s9f) obj).run();
                break;
            case 23:
                ((jt0) obj).w.o0(1);
                break;
            case 24:
                kq6 kq6Var = ((lt0) obj).d;
                kt0 kt0Var = (kt0) kq6Var.b;
                kt0 kt0Var2 = (kt0) kq6Var.b;
                g0c U0 = kt0Var.getMessagesController().U0(kt0Var.a);
                boolean z = (U0 == null || U0.top_message == 0) ? false : true;
                long j = kt0Var2.a;
                if (z && !kt0Var2.m0()) {
                    k2d b22 = kt0Var2.getMessagesController().b2(Long.valueOf(kt0Var2.a));
                    if (b22 != null && b22.bot_has_main_app) {
                        kt0Var2.getMessagesController().L3(kt0Var2, kt0Var2.getMessagesController().b2(Long.valueOf(j)), null, kt0Var2.getClassGuid(), null, false, false);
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
                        kt0Var2.getMessagesController().y5(gt0Var, j);
                        break;
                    }
                }
                break;
            case 25:
                ((z31) ((w31) obj).r1).j();
                o41.e();
                break;
            case 26:
                ((m41) obj).f();
                break;
            case 27:
                p51 p51Var = (p51) obj;
                vo voVar = p51Var.f;
                int i2 = p51Var.a;
                boolean z2 = p51Var.r;
                p51Var.r = !z2;
                p51Var.h.c(fj6.M0(!z2 ? 2131753655 : 2131753652, null), true, true);
                voVar.a();
                voVar.c(fj6.M0(p51Var.r ? 2131753653 : 2131753654, null), true, true);
                boolean z3 = p51Var.r;
                int i3 = p51Var.x;
                if (z3) {
                    p51Var.x = i3 | 1;
                } else {
                    p51Var.x = i3 & (-2);
                }
                mk7.w1(i2).c4.edit().putInt("dialog_botflags" + p51Var.s, p51Var.x).apply();
                npd npdVar = new npd();
                npdVar.peer = mk7.w1(i2).n1(p51Var.s);
                npdVar.paused = p51Var.r;
                ConnectionsManager.getInstance(i2).sendRequest(npdVar, null);
                break;
            case 28:
                eub eubVar = ((d61) obj).f;
                if (eubVar != null) {
                    nm.g(eubVar.link);
                    v41.b0(LaunchActivity.R()).k(false).j();
                    break;
                }
                break;
            default:
                k81 k81Var = (k81) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(k81Var.getContext());
                String M03 = fj6.M0(2131752021, null);
                uo uoVar = k81Var.c;
                if (TextUtils.isEmpty(uoVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) uoVar.i) + ")";
                }
                String concat = M03.concat(str);
                ze zeVar4 = alertDialog$Builder3.a;
                zeVar4.V = concat;
                zeVar4.X = fj6.M0(2131744234, null);
                alertDialog$Builder3.j(k81Var.b.i, new ag0(k81Var, (byte) 25));
                alertDialog$Builder3.g(fj6.M0(2131752532, null), null);
                k81Var.d.showDialog(zeVar4);
                View d = zeVar4.d(-1);
                if (d instanceof TextView) {
                    int i4 = yle.j7;
                    ane.X((TextView) d, i4, null);
                    d.setBackground(yle.H0(nm.M(6.0f), yle.q1(0.12f, yle.v0(null, i4, false))));
                    break;
                }
                break;
        }
    }
}
