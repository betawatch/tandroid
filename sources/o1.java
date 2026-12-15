// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                gb9 gb9Var = sj1Var.K;
                if (!g) {
                    gb9Var.L(86);
                    sj1Var.h.d();
                    break;
                } else {
                    gb9Var.J(0, false, false);
                    break;
                }
            case 12:
                yd2 yd2Var = (yd2) obj;
                if (yd2Var != null) {
                    yd2Var.k3(-1);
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
                gb9 gb9Var2 = fb2Var.S0;
                if (!g2) {
                    gb9Var2.L(86);
                    fb2Var.c0.e.d();
                    break;
                } else {
                    gb9Var2.J(0, false, false);
                    break;
                }
            case 19:
                yw3 yw3Var = (yw3) obj;
                yw3Var.c2 = null;
                yw3Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                bm.w1((kb4) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                wb5 wb5Var = (wb5) obj;
                if (!wb5Var.e) {
                    wb5Var.e = true;
                    f33 f33Var = wb5Var.h;
                    if (f33Var != null) {
                        f33Var.run();
                    }
                    if (!wb5Var.f) {
                        wb5Var.f = true;
                        wb5Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                jj5 jj5Var = (jj5) obj;
                boolean g3 = jj5Var.M.g();
                gb9 gb9Var3 = jj5Var.Q;
                if (!g3) {
                    gb9Var3.L(86);
                    jj5Var.f.d();
                    break;
                } else {
                    gb9Var3.J(0, false, false);
                    break;
                }
            case 25:
                eb6 eb6Var = (eb6) obj;
                eb6Var.W1 = false;
                eb6Var.o2.e0 = true;
                eb6Var.v2.invalidate();
                eb6Var.o2.invalidate();
                break;
            case 26:
                an6 an6Var = (an6) obj;
                gb9 gb9Var4 = an6Var.K;
                boolean g4 = an6Var.N.g();
                oj1 oj1Var = an6Var.n;
                if (!g4) {
                    oj1Var.setAnimation(gb9Var4);
                    gb9Var4.L(86);
                    oj1Var.setOnAnimationEndListener(new ol6(an6Var, (byte) 2));
                    oj1Var.d();
                    break;
                } else {
                    oj1Var.setAnimation(gb9Var4);
                    gb9Var4.J(0, false, false);
                    an6Var.M = true;
                    break;
                }
            case 27:
                ((m77) obj).s = null;
                break;
            case 28:
                ((vy0) obj).dismiss();
                break;
            default:
                ((g8b) obj).run();
                break;
        }
    }
}
