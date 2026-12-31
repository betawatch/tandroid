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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                ((rg7) obj).run();
                break;
            case 2:
                ((q5) obj).dismiss();
                break;
            case 3:
                t6 t6Var = (t6) obj;
                a aVar = t6Var.b;
                t7 t7Var = (t7) view;
                if (!t7Var.t()) {
                    if (!t7Var.v()) {
                        t6Var.n(((Integer) view.getTag()).intValue());
                        break;
                    } else {
                        aVar.G(t7Var.U(true));
                        break;
                    }
                } else if (aVar.y0.a()) {
                    t7Var.V(null, null);
                    break;
                }
                break;
            case 4:
                o9 o9Var = (o9) obj;
                if (o9Var.e.size() != 1) {
                    new m9(o9Var.getContext()).show();
                    break;
                } else {
                    new p00(o9Var.getContext(), null, null, (ny4) o9Var.e.get(0)).show();
                    break;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = rf6.M0(2131742223, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131742224, null);
                alertDialog$Builder.j(rf6.M0(2131747363, null), new xa(ibVar));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                mb mbVar = (mb) obj;
                wpb wpbVar = mbVar.S1;
                if (wpbVar.join && wpbVar.leave && wpbVar.edit_rank && wpbVar.invite && wpbVar.ban && wpbVar.unban && wpbVar.kick && wpbVar.unkick && wpbVar.promote && wpbVar.demote && wpbVar.info && wpbVar.settings && wpbVar.pinned && wpbVar.edit && wpbVar.delete && wpbVar.group_call && wpbVar.invites) {
                    mbVar.S1 = null;
                }
                bm6 bm6Var = mbVar.U1;
                if (bm6Var != null && mbVar.T1 != null && bm6Var.m() >= mbVar.T1.size()) {
                    mbVar.U1 = null;
                }
                dg1 dg1Var = mbVar.a2;
                wpb wpbVar2 = mbVar.S1;
                bm6 bm6Var2 = mbVar.U1;
                vg1 vg1Var = dg1Var.a;
                vg1Var.z0 = wpbVar2;
                vg1Var.B0 = bm6Var2;
                if (wpbVar2 == null && bm6Var2 == null) {
                    vg1Var.M.setSubtitle(rf6.M0(2131750997, null));
                } else {
                    vg1Var.M.setSubtitle(rf6.M0(2131750835, null));
                }
                vg1Var.f1(true);
                mbVar.dismiss();
                break;
            case 7:
                wc wcVar = (wc) obj;
                e eVar = wcVar.b;
                if (eVar instanceof wu1) {
                    ((wu1) eVar).kc(wcVar.d);
                    break;
                }
                break;
            case 8:
                bf bfVar2 = (bf) obj;
                DialogInterface.OnClickListener onClickListener = bfVar2.Q;
                if (onClickListener != null) {
                    onClickListener.onClick(bfVar2, ((Integer) view.getTag()).intValue());
                }
                bfVar2.dismiss();
                break;
            case 9:
                ((hf) obj).dismiss();
                break;
            case 10:
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj;
                atomicBoolean.set(!atomicBoolean.get());
                ((bh2) view).c(atomicBoolean.get(), true);
                break;
            case 11:
                ((qb3) obj).run();
                break;
            case 12:
                ((rt) obj).toggle();
                break;
            case 13:
                sw0 webView = ((k) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 14:
                ((g10) obj).dismiss();
                break;
            case 15:
                t80 t80Var = (t80) obj;
                if (view != t80Var.e) {
                    int i = ((s80) view).e;
                    if (t80Var.e0() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(t80Var.getParentActivity());
                        String M02 = rf6.M0(2131748193, null);
                        bf bfVar3 = alertDialog$Builder2.a;
                        bfVar3.V = M02;
                        bfVar3.X = rf6.a0("AutoDeleteConfirmMessage", null, 2131753819, rf6.c0(i * 60));
                        alertDialog$Builder2.g(rf6.M0(2131752532, null), new fz((byte) 9));
                        alertDialog$Builder2.j(rf6.M0(2131751083, null), new n(t80Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        t80Var.i0(view, true);
                        break;
                    }
                } else {
                    sk.k(t80Var.getParentActivity(), null, new jt2((Object) t80Var, (byte) 8));
                    break;
                }
            case 16:
                ((ld0) obj).t0();
                break;
            case 17:
                ((yd0) obj).b(false);
                break;
            case 18:
                ((i00) obj).run();
                break;
            case 19:
                ((om1) obj).run();
                break;
            case 20:
                yr0 yr0Var = ((bs0) obj).d;
                TL_keyboard.KeyboardButton keyboardButton = (TL_keyboard.KeyboardButton) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((gw1) yr0Var).a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.j1(keyboardButton);
                break;
            case 21:
                ((mz) obj).run();
                break;
            case 22:
                ((yhf) obj).run();
                break;
            case 23:
                ((ys0) obj).w.n0(1);
                break;
            case 24:
                tm6 tm6Var = ((at0) obj).d;
                zs0 zs0Var = (zs0) tm6Var.b;
                zs0 zs0Var2 = (zs0) tm6Var.b;
                qub U0 = zs0Var.getMessagesController().U0(zs0Var.a);
                boolean z = (U0 == null || U0.top_message == 0) ? false : true;
                long j = zs0Var2.a;
                if (z && !zs0Var2.l0()) {
                    s8d b22 = zs0Var2.getMessagesController().b2(Long.valueOf(zs0Var2.a));
                    if (b22 != null && b22.bot_has_main_app) {
                        zs0Var2.getMessagesController().L3(zs0Var2, zs0Var2.getMessagesController().b2(Long.valueOf(j)), null, zs0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        zs0Var2.o0(false);
                        break;
                    }
                } else {
                    vs0 vs0Var = new vs0(zs0Var2, b2);
                    if (!zs0Var2.l0()) {
                        vs0Var.run();
                        break;
                    } else {
                        zs0Var2.getMessagesController().y5(vs0Var, j);
                        break;
                    }
                }
                break;
            case 25:
                ((n31) ((k31) obj).r1).j();
                c41.e();
                break;
            case 26:
                ((a41) obj).f();
                break;
            case 27:
                d51 d51Var = (d51) obj;
                xo xoVar = d51Var.f;
                int i2 = d51Var.a;
                boolean z2 = d51Var.r;
                d51Var.r = !z2;
                d51Var.h.c(rf6.M0(!z2 ? 2131753655 : 2131753652, null), true, true);
                xoVar.a();
                xoVar.c(rf6.M0(d51Var.r ? 2131753653 : 2131753654, null), true, true);
                boolean z3 = d51Var.r;
                int i3 = d51Var.x;
                if (z3) {
                    d51Var.x = i3 | 1;
                } else {
                    d51Var.x = i3 & (-2);
                }
                gg7.w1(i2).c4.edit().putInt("dialog_botflags" + d51Var.s, d51Var.x).apply();
                pyd pydVar = new pyd();
                pydVar.peer = gg7.w1(i2).n1(d51Var.s);
                pydVar.paused = d51Var.r;
                ConnectionsManager.getInstance(i2).sendRequest(pydVar, null);
                break;
            case 28:
                lnb lnbVar = ((r51) obj).f;
                if (lnbVar != null) {
                    pm.g(lnbVar.link);
                    j41.b0(LaunchActivity.R()).k(false).j();
                    break;
                }
                break;
            default:
                y71 y71Var = (y71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(y71Var.getContext());
                String M03 = rf6.M0(2131752021, null);
                wo woVar = y71Var.c;
                if (TextUtils.isEmpty(woVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) woVar.i) + ")";
                }
                String concat = M03.concat(str);
                bf bfVar4 = alertDialog$Builder3.a;
                bfVar4.V = concat;
                bfVar4.X = rf6.M0(2131744232, null);
                alertDialog$Builder3.j(y71Var.b.i, new uf0(y71Var, (byte) 25));
                alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                y71Var.d.showDialog(bfVar4);
                View d = bfVar4.d(-1);
                if (d instanceof TextView) {
                    int i4 = ave.j7;
                    bwe.X((TextView) d, i4, null);
                    d.setBackground(ave.H0(pm.M(6.0f), ave.q1(0.12f, ave.v0(null, i4, false))));
                    break;
                }
                break;
        }
    }
}
