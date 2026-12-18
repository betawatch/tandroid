// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        qw0 qw0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) ((o1) obj).b).e();
                break;
            case 1:
                ((ee) obj).O = null;
                break;
            case 2:
                cm.w1((ij) obj);
                break;
            case 3:
                ((ko1) obj).run();
                break;
            case 4:
                cm.w1((dk) obj);
                break;
            case 5:
                ((hq0) obj).a.G0(false);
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
                nx0 nx0Var = ((ww0) obj).e.U;
                if (nx0Var != null && (qw0Var = nx0Var.c) != null) {
                    qw0Var.z();
                    break;
                }
                break;
            case 8:
                qw0 qw0Var2 = ((ex0) obj).b.e.U.c;
                if (qw0Var2 != null) {
                    qw0Var2.z();
                    break;
                }
                break;
            case 9:
                cm.w1((k61) obj);
                break;
            case 10:
                ((mc1) obj).k1.onFragmentDestroy();
                break;
            case 11:
                mk1 mk1Var = (mk1) obj;
                boolean g = mk1Var.w.g();
                bi9 bi9Var = mk1Var.N;
                if (!g) {
                    bi9Var.L(86);
                    mk1Var.h.d();
                    break;
                } else {
                    bi9Var.J(0, false, false);
                    break;
                }
            case 12:
                bf2 bf2Var = (bf2) obj;
                if (bf2Var != null) {
                    bf2Var.m3(-1);
                    break;
                }
                break;
            case 13:
                w41 w41Var = ((w41[]) obj)[0];
                if (w41Var != null) {
                    w41Var.b();
                    break;
                }
                break;
            case 14:
                d42 d42Var = (d42) obj;
                d42Var.G4 = false;
                if (d42Var.H4 == dialogInterface) {
                    d42Var.H4 = null;
                    break;
                }
                break;
            case 15:
                w62 w62Var = (w62) obj;
                w62Var.h1 = null;
                w62Var.k0.post(new l62(w62Var, (byte) 3));
                break;
            case 16:
                y92 y92Var = (y92) obj;
                if (y92Var.A1 == dialogInterface) {
                    y92Var.A1 = null;
                    break;
                }
                break;
            case 17:
                ((ta2) obj).o0 = null;
                break;
            case 18:
                ic2 ic2Var = (ic2) obj;
                boolean g2 = ic2Var.s.g();
                bi9 bi9Var2 = ic2Var.V0;
                if (!g2) {
                    bi9Var2.L(86);
                    ic2Var.f0.e.d();
                    break;
                } else {
                    bi9Var2.J(0, false, false);
                    break;
                }
            case 19:
                lz3 lz3Var = (lz3) obj;
                lz3Var.f2 = null;
                lz3Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                cm.w1((xe4) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                lg5 lg5Var = (lg5) obj;
                if (!lg5Var.e) {
                    lg5Var.e = true;
                    k43 k43Var = lg5Var.h;
                    if (k43Var != null) {
                        k43Var.run();
                    }
                    if (!lg5Var.f) {
                        lg5Var.f = true;
                        lg5Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                co5 co5Var = (co5) obj;
                boolean g3 = co5Var.P.g();
                bi9 bi9Var3 = co5Var.T;
                if (!g3) {
                    bi9Var3.L(86);
                    co5Var.f.d();
                    break;
                } else {
                    bi9Var3.J(0, false, false);
                    break;
                }
            case 25:
                ig6 ig6Var = (ig6) obj;
                ig6Var.Z1 = false;
                ig6Var.r2.h0 = true;
                ig6Var.y2.invalidate();
                ig6Var.r2.invalidate();
                break;
            case 26:
                fs6 fs6Var = (fs6) obj;
                bi9 bi9Var4 = fs6Var.N;
                boolean g4 = fs6Var.Q.g();
                ik1 ik1Var = fs6Var.n;
                if (!g4) {
                    ik1Var.setAnimation(bi9Var4);
                    bi9Var4.L(86);
                    ik1Var.setOnAnimationEndListener(new tq6(fs6Var, (byte) 2));
                    ik1Var.d();
                    break;
                } else {
                    ik1Var.setAnimation(bi9Var4);
                    bi9Var4.J(0, false, false);
                    fs6Var.P = true;
                    break;
                }
            case 27:
                ((cd7) obj).s = null;
                break;
            case 28:
                ((jz0) obj).dismiss();
                break;
            default:
                ((ibb) obj).run();
                break;
        }
    }
}
