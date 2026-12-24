// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n1 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        px0 px0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) ((o1) obj).b).e();
                break;
            case 1:
                ((ef) obj).O = null;
                break;
            case 2:
                cn.x1((ik) obj);
                break;
            case 3:
                ((xo1) obj).run();
                break;
            case 4:
                cn.x1((dl) obj);
                break;
            case 5:
                ((hr0) obj).a.G0(false);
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
                my0 my0Var = ((vx0) obj).e.U;
                if (my0Var != null && (px0Var = my0Var.c) != null) {
                    px0Var.z();
                    break;
                }
                break;
            case 8:
                px0 px0Var2 = ((dy0) obj).b.e.U.c;
                if (px0Var2 != null) {
                    px0Var2.z();
                    break;
                }
                break;
            case 9:
                cn.x1((k71) obj);
                break;
            case 10:
                ((ld1) obj).k1.onFragmentDestroy();
                break;
            case 11:
                ll1 ll1Var = (ll1) obj;
                boolean g = ll1Var.w.g();
                vj9 vj9Var = ll1Var.N;
                if (!g) {
                    vj9Var.L(86);
                    ll1Var.h.d();
                    break;
                } else {
                    vj9Var.J(0, false, false);
                    break;
                }
            case 12:
                eg2 eg2Var = (eg2) obj;
                if (eg2Var != null) {
                    eg2Var.u3(-1);
                    break;
                }
                break;
            case 13:
                w51 w51Var = ((w51[]) obj)[0];
                if (w51Var != null) {
                    w51Var.b();
                    break;
                }
                break;
            case 14:
                a52 a52Var = (a52) obj;
                a52Var.G4 = false;
                if (a52Var.H4 == dialogInterface) {
                    a52Var.H4 = null;
                    break;
                }
                break;
            case 15:
                t72 t72Var = (t72) obj;
                t72Var.h1 = null;
                t72Var.k0.post(new i72(t72Var, (byte) 3));
                break;
            case 16:
                va2 va2Var = (va2) obj;
                if (va2Var.A1 == dialogInterface) {
                    va2Var.A1 = null;
                    break;
                }
                break;
            case 17:
                ((qb2) obj).o0 = null;
                break;
            case 18:
                jd2 jd2Var = (jd2) obj;
                boolean g2 = jd2Var.s.g();
                vj9 vj9Var2 = jd2Var.W0;
                if (!g2) {
                    vj9Var2.L(86);
                    jd2Var.g0.e.d();
                    break;
                } else {
                    vj9Var2.J(0, false, false);
                    break;
                }
            case 19:
                t04 t04Var = (t04) obj;
                t04Var.f2 = null;
                t04Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                cn.x1((bg4) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                sh5 sh5Var = (sh5) obj;
                if (!sh5Var.e) {
                    sh5Var.e = true;
                    n53 n53Var = sh5Var.h;
                    if (n53Var != null) {
                        n53Var.run();
                    }
                    if (!sh5Var.f) {
                        sh5Var.f = true;
                        sh5Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                jp5 jp5Var = (jp5) obj;
                boolean g3 = jp5Var.P.g();
                vj9 vj9Var3 = jp5Var.T;
                if (!g3) {
                    vj9Var3.L(86);
                    jp5Var.f.d();
                    break;
                } else {
                    vj9Var3.J(0, false, false);
                    break;
                }
            case 25:
                rh6 rh6Var = (rh6) obj;
                rh6Var.Z1 = false;
                rh6Var.r2.h0 = true;
                rh6Var.y2.invalidate();
                rh6Var.r2.invalidate();
                break;
            case 26:
                qt6 qt6Var = (qt6) obj;
                vj9 vj9Var4 = qt6Var.O;
                boolean g4 = qt6Var.R.g();
                hl1 hl1Var = qt6Var.n;
                if (!g4) {
                    hl1Var.setAnimation(vj9Var4);
                    vj9Var4.L(86);
                    hl1Var.setOnAnimationEndListener(new cs6(qt6Var, (byte) 2));
                    hl1Var.d();
                    break;
                } else {
                    hl1Var.setAnimation(vj9Var4);
                    vj9Var4.J(0, false, false);
                    qt6Var.Q = true;
                    break;
                }
            case 27:
                ((qe7) obj).s = null;
                break;
            case 28:
                ((i01) obj).dismiss();
                break;
            default:
                ((adb) obj).run();
                break;
        }
    }
}
