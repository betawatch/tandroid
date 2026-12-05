// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        tv0 tv0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                break;
            case 1:
                ((qd) obj).L = null;
                break;
            case 2:
                pl.v1((vi) obj);
                break;
            case 3:
                ((hn1) obj).run();
                break;
            case 4:
                pl.v1((qj) obj);
                break;
            case 5:
                ((gp0) obj).a.y0(false);
                break;
            case 6:
                Runnable[] runnableArr = (Runnable[]) obj;
                Runnable runnable = runnableArr[0];
                if (runnable != null) {
                    runnable.run();
                    runnableArr[0] = null;
                    break;
                }
                break;
            case 7:
                pw0 pw0Var = ((zv0) obj).e.R;
                if (pw0Var != null && (tv0Var = pw0Var.c) != null) {
                    tv0Var.z();
                    break;
                }
                break;
            case 8:
                tv0 tv0Var2 = ((hw0) obj).b.e.R.c;
                if (tv0Var2 != null) {
                    tv0Var2.z();
                    break;
                }
                break;
            case 9:
                pl.v1((j51) obj);
                break;
            case 10:
                ((ib1) obj).h1.onFragmentDestroy();
                break;
            case 11:
                hj1 hj1Var = (hj1) obj;
                boolean g = hj1Var.x.g();
                u89 u89Var = hj1Var.L;
                if (!g) {
                    u89Var.L(86);
                    hj1Var.n.d();
                    break;
                } else {
                    u89Var.J(0, false, false);
                    break;
                }
            case 12:
                ld2 ld2Var = (ld2) obj;
                if (ld2Var != null) {
                    ld2Var.i3(-1);
                    break;
                }
                break;
            case 13:
                u31 u31Var = ((u31[]) obj)[0];
                if (u31Var != null) {
                    u31Var.b();
                    break;
                }
                break;
            case 14:
                w22 w22Var = (w22) obj;
                w22Var.D4 = false;
                if (w22Var.E4 == dialogInterface) {
                    w22Var.E4 = null;
                    break;
                }
                break;
            case 15:
                p52 p52Var = (p52) obj;
                p52Var.e1 = null;
                p52Var.h0.post(new e52(p52Var, (byte) 3));
                break;
            case 16:
                o82 o82Var = (o82) obj;
                if (o82Var.x1 == dialogInterface) {
                    o82Var.x1 = null;
                    break;
                }
                break;
            case 17:
                ((j92) obj).l0 = null;
                break;
            case 18:
                ua2 ua2Var = (ua2) obj;
                boolean g2 = ua2Var.s.g();
                u89 u89Var2 = ua2Var.S0;
                if (!g2) {
                    u89Var2.L(86);
                    ua2Var.c0.e.d();
                    break;
                } else {
                    u89Var2.J(0, false, false);
                    break;
                }
            case 19:
                bw3 bw3Var = (bw3) obj;
                bw3Var.c2 = null;
                bw3Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                pl.v1((ma4) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                o95 o95Var = (o95) obj;
                if (!o95Var.e) {
                    o95Var.e = true;
                    en3 en3Var = o95Var.h;
                    if (en3Var != null) {
                        en3Var.run();
                    }
                    if (!o95Var.f) {
                        o95Var.f = true;
                        o95Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                ah5 ah5Var = (ah5) obj;
                boolean g3 = ah5Var.O.g();
                u89 u89Var3 = ah5Var.S;
                if (!g3) {
                    u89Var3.L(86);
                    ah5Var.f.d();
                    break;
                } else {
                    u89Var3.J(0, false, false);
                    break;
                }
            case 25:
                u86 u86Var = (u86) obj;
                u86Var.W1 = false;
                u86Var.o2.e0 = true;
                u86Var.v2.invalidate();
                u86Var.o2.invalidate();
                break;
            case 26:
                pk6 pk6Var = (pk6) obj;
                u89 u89Var4 = pk6Var.K;
                boolean g4 = pk6Var.N.g();
                ej1 ej1Var = pk6Var.n;
                if (!g4) {
                    ej1Var.setAnimation(u89Var4);
                    u89Var4.L(86);
                    ej1Var.setOnAnimationEndListener(new ej6(pk6Var, (byte) 2));
                    ej1Var.d();
                    break;
                } else {
                    ej1Var.setAnimation(u89Var4);
                    u89Var4.J(0, false, false);
                    pk6Var.M = true;
                    break;
                }
            case 27:
                ((n57) obj).s = null;
                break;
            case 28:
                ((ly0) obj).dismiss();
                break;
            default:
                ((icb) obj).run();
                break;
        }
    }
}
