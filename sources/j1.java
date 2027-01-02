// default package

import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                ((ce7) obj).run();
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
                    new o00(o9Var.getContext(), null, null, (tw4) o9Var.e.get(0)).show();
                    break;
                }
            case 5:
                ib ibVar = (ib) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ibVar.getContext());
                String M0 = md6.M0(2131742161, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131742162, null);
                alertDialog$Builder.j(md6.M0(2131747363, null), new xa(ibVar));
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                break;
            case 6:
                mb mbVar = (mb) obj;
                vkb vkbVar = mbVar.S1;
                if (vkbVar.join && vkbVar.leave && vkbVar.edit_rank && vkbVar.invite && vkbVar.ban && vkbVar.unban && vkbVar.kick && vkbVar.unkick && vkbVar.promote && vkbVar.demote && vkbVar.info && vkbVar.settings && vkbVar.pinned && vkbVar.edit && vkbVar.delete && vkbVar.group_call && vkbVar.invites) {
                    mbVar.S1 = null;
                }
                xj6 xj6Var = mbVar.U1;
                if (xj6Var != null && mbVar.T1 != null && xj6Var.m() >= mbVar.T1.size()) {
                    mbVar.U1 = null;
                }
                xf1 xf1Var = mbVar.a2;
                vkb vkbVar2 = mbVar.S1;
                xj6 xj6Var2 = mbVar.U1;
                pg1 pg1Var = xf1Var.a;
                pg1Var.z0 = vkbVar2;
                pg1Var.B0 = xj6Var2;
                if (vkbVar2 == null && xj6Var2 == null) {
                    pg1Var.M.setSubtitle(md6.M0(2131750997, null));
                } else {
                    pg1Var.M.setSubtitle(md6.M0(2131750835, null));
                }
                pg1Var.f1(true);
                mbVar.dismiss();
                break;
            case 7:
                wc wcVar = (wc) obj;
                e eVar = wcVar.b;
                if (eVar instanceof ku1) {
                    ((ku1) eVar).kc(wcVar.d);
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
                ((gg2) view).c(atomicBoolean.get(), true);
                break;
            case 11:
                ((la3) obj).run();
                break;
            case 12:
                ((rt) obj).toggle();
                break;
            case 13:
                ow0 webView = ((k) obj).f.getWebView();
                if (webView != null) {
                    webView.reload();
                    break;
                }
                break;
            case 14:
                ((f10) obj).dismiss();
                break;
            case 15:
                s80 s80Var = (s80) obj;
                if (view != s80Var.e) {
                    int i = ((r80) view).e;
                    if (s80Var.e0() == 0 && i > 0) {
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(s80Var.getParentActivity());
                        String M02 = md6.M0(2131748193, null);
                        bf bfVar3 = alertDialog$Builder2.a;
                        bfVar3.V = M02;
                        bfVar3.X = md6.a0("AutoDeleteConfirmMessage", null, 2131753819, md6.c0(i * 60));
                        alertDialog$Builder2.g(md6.M0(2131752532, null), new ez((byte) 9));
                        alertDialog$Builder2.j(md6.M0(2131751083, null), new n(s80Var, view, (byte) 16));
                        alertDialog$Builder2.o();
                        break;
                    } else {
                        s80Var.h0(view, true);
                        break;
                    }
                } else {
                    sk.k(s80Var.getParentActivity(), null, new t25(s80Var));
                    break;
                }
            case 16:
                ((kd0) obj).u0();
                break;
            case 17:
                ((xd0) obj).b(false);
                break;
            case 18:
                ((h00) obj).run();
                break;
            case 19:
                ((hm1) obj).run();
                break;
            case 20:
                vr0 vr0Var = ((yr0) obj).d;
                q7c q7cVar = (q7c) view.getTag();
                ChatActivityEnterView chatActivityEnterView = ((uv1) vr0Var).a;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.j1(q7cVar);
                break;
            case 21:
                ((lz) obj).run();
                break;
            case 22:
                ((xhf) obj).run();
                break;
            case 23:
                ((vs0) obj).w.m0(1);
                break;
            case 24:
                pk6 pk6Var = ((xs0) obj).d;
                ws0 ws0Var = (ws0) pk6Var.b;
                ws0 ws0Var2 = (ws0) pk6Var.b;
                krb U0 = ws0Var.getMessagesController().U0(ws0Var.a);
                boolean z = (U0 == null || U0.top_message == 0) ? false : true;
                long j = ws0Var2.a;
                if (z && !ws0Var2.k0()) {
                    w8d b22 = ws0Var2.getMessagesController().b2(Long.valueOf(ws0Var2.a));
                    if (b22 != null && b22.bot_has_main_app) {
                        ws0Var2.getMessagesController().L3(ws0Var2, ws0Var2.getMessagesController().b2(Long.valueOf(j)), null, ws0Var2.getClassGuid(), null, false, false);
                        break;
                    } else {
                        ws0Var2.n0(false);
                        break;
                    }
                } else {
                    ss0 ss0Var = new ss0(ws0Var2, b2);
                    if (!ws0Var2.k0()) {
                        ss0Var.run();
                        break;
                    } else {
                        ws0Var2.getMessagesController().y5(ss0Var, j);
                        break;
                    }
                }
                break;
            case 25:
                ((h31) ((f31) obj).r1).j();
                w31.e();
                break;
            case 26:
                ((u31) obj).f();
                break;
            case 27:
                x41 x41Var = (x41) obj;
                xo xoVar = x41Var.f;
                int i2 = x41Var.a;
                boolean z2 = x41Var.r;
                x41Var.r = !z2;
                x41Var.h.c(md6.M0(!z2 ? 2131753655 : 2131753652, null), true, true);
                xoVar.a();
                xoVar.c(md6.M0(x41Var.r ? 2131753653 : 2131753654, null), true, true);
                boolean z3 = x41Var.r;
                int i3 = x41Var.x;
                if (z3) {
                    x41Var.x = i3 | 1;
                } else {
                    x41Var.x = i3 & (-2);
                }
                rd7.w1(i2).c4.edit().putInt("dialog_botflags" + x41Var.s, x41Var.x).apply();
                uyd uydVar = new uyd();
                uydVar.peer = rd7.w1(i2).n1(x41Var.s);
                uydVar.paused = x41Var.r;
                ConnectionsManager.getInstance(i2).sendRequest(uydVar, null);
                break;
            case 28:
                cib cibVar = ((l51) obj).f;
                if (cibVar != null) {
                    pm.g(cibVar.link);
                    d41.b0(LaunchActivity.R()).k(false).j();
                    break;
                }
                break;
            default:
                s71 s71Var = (s71) obj;
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(s71Var.getContext());
                String M03 = md6.M0(2131752021, null);
                wo woVar = s71Var.c;
                if (TextUtils.isEmpty(woVar.i)) {
                    str = "";
                } else {
                    str = " (" + ((Object) woVar.i) + ")";
                }
                String concat = M03.concat(str);
                bf bfVar4 = alertDialog$Builder3.a;
                bfVar4.V = concat;
                bfVar4.X = md6.M0(2131744197, null);
                alertDialog$Builder3.j(s71Var.b.i, new tf0(s71Var, (byte) 25));
                alertDialog$Builder3.g(md6.M0(2131752532, null), null);
                s71Var.d.showDialog(bfVar4);
                View d = bfVar4.d(-1);
                if (d instanceof TextView) {
                    int i4 = eve.j7;
                    fwe.X((TextView) d, i4, null);
                    d.setBackground(eve.H0(pm.M(6.0f), eve.q1(0.12f, eve.v0(null, i4, false))));
                    break;
                }
                break;
        }
    }
}
