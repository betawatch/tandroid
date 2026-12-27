// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        kx0 kx0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) ((o1) obj).b).e();
                break;
            case 1:
                ((df) obj).O = null;
                break;
            case 2:
                an.x1((hk) obj);
                break;
            case 3:
                ((qo1) obj).run();
                break;
            case 4:
                an.x1((cl) obj);
                break;
            case 5:
                ((cr0) obj).a.G0(false);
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
                hy0 hy0Var = ((qx0) obj).e.U;
                if (hy0Var != null && (kx0Var = hy0Var.c) != null) {
                    kx0Var.z();
                    break;
                }
                break;
            case 8:
                kx0 kx0Var2 = ((yx0) obj).b.e.U.c;
                if (kx0Var2 != null) {
                    kx0Var2.z();
                    break;
                }
                break;
            case 9:
                an.x1((d71) obj);
                break;
            case 10:
                ((ed1) obj).k1.onFragmentDestroy();
                break;
            case 11:
                el1 el1Var = (el1) obj;
                boolean g = el1Var.w.g();
                qi9 qi9Var = el1Var.N;
                if (!g) {
                    qi9Var.L(86);
                    el1Var.h.d();
                    break;
                } else {
                    qi9Var.J(0, false, false);
                    break;
                }
            case 12:
                vf2 vf2Var = (vf2) obj;
                if (vf2Var != null) {
                    vf2Var.v3(-1);
                    break;
                }
                break;
            case 13:
                p51 p51Var = ((p51[]) obj)[0];
                if (p51Var != null) {
                    p51Var.b();
                    break;
                }
                break;
            case 14:
                s42 s42Var = (s42) obj;
                s42Var.G4 = false;
                if (s42Var.H4 == dialogInterface) {
                    s42Var.H4 = null;
                    break;
                }
                break;
            case 15:
                l72 l72Var = (l72) obj;
                l72Var.h1 = null;
                l72Var.k0.post(new a72(l72Var, (byte) 3));
                break;
            case 16:
                na2 na2Var = (na2) obj;
                if (na2Var.A1 == dialogInterface) {
                    na2Var.A1 = null;
                    break;
                }
                break;
            case 17:
                ((hb2) obj).o0 = null;
                break;
            case 18:
                bd2 bd2Var = (bd2) obj;
                boolean g2 = bd2Var.s.g();
                qi9 qi9Var2 = bd2Var.W0;
                if (!g2) {
                    qi9Var2.L(86);
                    bd2Var.g0.e.d();
                    break;
                } else {
                    qi9Var2.J(0, false, false);
                    break;
                }
            case 19:
                n04 n04Var = (n04) obj;
                n04Var.f2 = null;
                n04Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                an.x1((tf4) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                hh5 hh5Var = (hh5) obj;
                if (!hh5Var.e) {
                    hh5Var.e = true;
                    e53 e53Var = hh5Var.h;
                    if (e53Var != null) {
                        e53Var.run();
                    }
                    if (!hh5Var.f) {
                        hh5Var.f = true;
                        hh5Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                yo5 yo5Var = (yo5) obj;
                boolean g3 = yo5Var.P.g();
                qi9 qi9Var3 = yo5Var.T;
                if (!g3) {
                    qi9Var3.L(86);
                    yo5Var.f.d();
                    break;
                } else {
                    qi9Var3.J(0, false, false);
                    break;
                }
            case 25:
                ih6 ih6Var = (ih6) obj;
                ih6Var.Z1 = false;
                ih6Var.r2.h0 = true;
                ih6Var.y2.invalidate();
                ih6Var.r2.invalidate();
                break;
            case 26:
                ht6 ht6Var = (ht6) obj;
                qi9 qi9Var4 = ht6Var.O;
                boolean g4 = ht6Var.R.g();
                al1 al1Var = ht6Var.n;
                if (!g4) {
                    al1Var.setAnimation(qi9Var4);
                    qi9Var4.L(86);
                    al1Var.setOnAnimationEndListener(new tr6(ht6Var, (byte) 2));
                    al1Var.d();
                    break;
                } else {
                    al1Var.setAnimation(qi9Var4);
                    qi9Var4.J(0, false, false);
                    ht6Var.Q = true;
                    break;
                }
            case 27:
                ((ud7) obj).s = null;
                break;
            case 28:
                ((d01) obj).dismiss();
                break;
            default:
                ((ubb) obj).run();
                break;
        }
    }
}
