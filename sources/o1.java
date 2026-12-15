// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        cw0 cw0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                break;
            case 1:
                ((de) obj).L = null;
                break;
            case 2:
                bm.w1((hj) obj);
                break;
            case 3:
                ((on1) obj).run();
                break;
            case 4:
                bm.w1((ck) obj);
                break;
            case 5:
                ((rp0) obj).a.z0(false);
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
                zw0 zw0Var = ((iw0) obj).e.R;
                if (zw0Var != null && (cw0Var = zw0Var.c) != null) {
                    cw0Var.z();
                    break;
                }
                break;
            case 8:
                cw0 cw0Var2 = ((qw0) obj).b.e.R.c;
                if (cw0Var2 != null) {
                    cw0Var2.z();
                    break;
                }
                break;
            case 9:
                bm.w1((t51) obj);
                break;
            case 10:
                ((vb1) obj).h1.onFragmentDestroy();
                break;
            case 11:
                sj1 sj1Var = (sj1) obj;
                boolean g = sj1Var.w.g();
                ab9 ab9Var = sj1Var.K;
                if (!g) {
                    ab9Var.L(86);
                    sj1Var.h.d();
                    break;
                } else {
                    ab9Var.J(0, false, false);
                    break;
                }
            case 12:
                yd2 yd2Var = (yd2) obj;
                if (yd2Var != null) {
                    yd2Var.j3(-1);
                    break;
                }
                break;
            case 13:
                e41 e41Var = ((e41[]) obj)[0];
                if (e41Var != null) {
                    e41Var.b();
                    break;
                }
                break;
            case 14:
                b32 b32Var = (b32) obj;
                b32Var.D4 = false;
                if (b32Var.E4 == dialogInterface) {
                    b32Var.E4 = null;
                    break;
                }
                break;
            case 15:
                u52 u52Var = (u52) obj;
                u52Var.e1 = null;
                u52Var.h0.post(new j52(u52Var, (byte) 3));
                break;
            case 16:
                v82 v82Var = (v82) obj;
                if (v82Var.x1 == dialogInterface) {
                    v82Var.x1 = null;
                    break;
                }
                break;
            case 17:
                ((q92) obj).l0 = null;
                break;
            case 18:
                fb2 fb2Var = (fb2) obj;
                boolean g2 = fb2Var.s.g();
                ab9 ab9Var2 = fb2Var.S0;
                if (!g2) {
                    ab9Var2.L(86);
                    fb2Var.c0.e.d();
                    break;
                } else {
                    ab9Var2.J(0, false, false);
                    break;
                }
            case 19:
                vw3 vw3Var = (vw3) obj;
                vw3Var.c2 = null;
                vw3Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                bm.w1((hb4) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                qb5 qb5Var = (qb5) obj;
                if (!qb5Var.e) {
                    qb5Var.e = true;
                    f33 f33Var = qb5Var.h;
                    if (f33Var != null) {
                        f33Var.run();
                    }
                    if (!qb5Var.f) {
                        qb5Var.f = true;
                        qb5Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                ej5 ej5Var = (ej5) obj;
                boolean g3 = ej5Var.M.g();
                ab9 ab9Var3 = ej5Var.Q;
                if (!g3) {
                    ab9Var3.L(86);
                    ej5Var.f.d();
                    break;
                } else {
                    ab9Var3.J(0, false, false);
                    break;
                }
            case 25:
                za6 za6Var = (za6) obj;
                za6Var.W1 = false;
                za6Var.o2.e0 = true;
                za6Var.v2.invalidate();
                za6Var.o2.invalidate();
                break;
            case 26:
                vm6 vm6Var = (vm6) obj;
                ab9 ab9Var4 = vm6Var.K;
                boolean g4 = vm6Var.N.g();
                oj1 oj1Var = vm6Var.n;
                if (!g4) {
                    oj1Var.setAnimation(ab9Var4);
                    ab9Var4.L(86);
                    oj1Var.setOnAnimationEndListener(new jl6(vm6Var, (byte) 2));
                    oj1Var.d();
                    break;
                } else {
                    oj1Var.setAnimation(ab9Var4);
                    ab9Var4.J(0, false, false);
                    vm6Var.M = true;
                    break;
                }
            case 27:
                ((g77) obj).s = null;
                break;
            case 28:
                ((vy0) obj).dismiss();
                break;
            default:
                ((u8b) obj).run();
                break;
        }
    }
}
