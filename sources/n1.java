// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
        kw0 kw0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) ((o1) obj).b).e();
                break;
            case 1:
                ((ze) obj).O = null;
                break;
            case 2:
                nm.x1((xj) obj);
                break;
            case 3:
                ((gn1) obj).run();
                break;
            case 4:
                nm.x1((pk) obj);
                break;
            case 5:
                ((hq0) ((ie) obj).b).G0(false);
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
                hx0 hx0Var = ((qw0) obj).e.U;
                if (hx0Var != null && (kw0Var = hx0Var.c) != null) {
                    kw0Var.x0();
                    break;
                }
                break;
            case 8:
                kw0 kw0Var2 = ((yw0) obj).b.e.U.c;
                if (kw0Var2 != null) {
                    kw0Var2.x0();
                    break;
                }
                break;
            case 9:
                nm.x1((b61) obj);
                break;
            case 10:
                ((xb1) obj).k1.onFragmentDestroy();
                break;
            case 11:
                uj1 uj1Var = (uj1) obj;
                boolean g = uj1Var.w.g();
                pa9 pa9Var = uj1Var.N;
                if (!g) {
                    pa9Var.L(86);
                    uj1Var.h.d();
                    break;
                } else {
                    pa9Var.J(0, false, false);
                    break;
                }
            case 12:
                od2 od2Var = (od2) obj;
                if (od2Var != null) {
                    od2Var.v3(-1);
                    break;
                }
                break;
            case 13:
                n41 n41Var = ((n41[]) obj)[0];
                if (n41Var != null) {
                    n41Var.b();
                    break;
                }
                break;
            case 14:
                v22 v22Var = (v22) obj;
                v22Var.G4 = false;
                if (v22Var.H4 == dialogInterface) {
                    v22Var.H4 = null;
                    break;
                }
                break;
            case 15:
                m52 m52Var = (m52) obj;
                m52Var.h1 = null;
                m52Var.k0.post(new f52(m52Var, (byte) 4));
                break;
            case 16:
                o82 o82Var = (o82) obj;
                if (o82Var.A1 == dialogInterface) {
                    o82Var.A1 = null;
                    break;
                }
                break;
            case 17:
                ((h92) obj).o0 = null;
                break;
            case 18:
                ab2 ab2Var = (ab2) obj;
                boolean g2 = ab2Var.s.g();
                pa9 pa9Var2 = ab2Var.W0;
                if (!g2) {
                    pa9Var2.L(86);
                    ab2Var.g0.e.d();
                    break;
                } else {
                    pa9Var2.J(0, false, false);
                    break;
                }
            case 19:
                nx3 nx3Var = (nx3) obj;
                nx3Var.f2 = null;
                nx3Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                nm.x1((ec4) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                fd5 fd5Var = (fd5) obj;
                if (!fd5Var.e) {
                    fd5Var.e = true;
                    k23 k23Var = fd5Var.h;
                    if (k23Var != null) {
                        k23Var.run();
                    }
                    if (!fd5Var.f) {
                        fd5Var.f = true;
                        fd5Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                nj5 nj5Var = (nj5) obj;
                boolean g3 = nj5Var.P.g();
                pa9 pa9Var3 = nj5Var.T;
                if (!g3) {
                    pa9Var3.L(86);
                    nj5Var.f.d();
                    break;
                } else {
                    pa9Var3.J(0, false, false);
                    break;
                }
            case 25:
                gb6 gb6Var = (gb6) obj;
                gb6Var.Z1 = false;
                gb6Var.r2.h0 = true;
                gb6Var.y2.invalidate();
                gb6Var.r2.invalidate();
                break;
            case 26:
                bn6 bn6Var = (bn6) obj;
                pa9 pa9Var4 = bn6Var.O;
                boolean g4 = bn6Var.R.g();
                qj1 qj1Var = bn6Var.n;
                if (!g4) {
                    qj1Var.setAnimation(pa9Var4);
                    pa9Var4.L(86);
                    qj1Var.setOnAnimationEndListener(new ol6(bn6Var, (byte) 2));
                    qj1Var.d();
                    break;
                } else {
                    qj1Var.setAnimation(pa9Var4);
                    pa9Var4.J(0, false, false);
                    bn6Var.Q = true;
                    break;
                }
            case 27:
                ((k77) obj).s = null;
                break;
            case 28:
                ((dz0) obj).dismiss();
                break;
            default:
                ((zya) obj).run();
                break;
        }
    }
}
