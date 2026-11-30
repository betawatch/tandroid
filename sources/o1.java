// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
        uu0 uu0Var;
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                break;
            case 1:
                ((id) obj).L = null;
                break;
            case 2:
                hl.u1((ni) obj);
                break;
            case 3:
                ((jm1) obj).run();
                break;
            case 4:
                hl.u1((ij) obj);
                break;
            case 5:
                ((io0) obj).a.x0(false);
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
                rv0 rv0Var = ((av0) obj).e.R;
                if (rv0Var != null && (uu0Var = rv0Var.c) != null) {
                    uu0Var.z();
                    break;
                }
                break;
            case 8:
                uu0 uu0Var2 = ((jv0) obj).b.e.R.c;
                if (uu0Var2 != null) {
                    uu0Var2.z();
                    break;
                }
                break;
            case 9:
                hl.u1((l41) obj);
                break;
            case 10:
                ((ja1) obj).l1.onFragmentDestroy();
                break;
            case 11:
                ii1 ii1Var = (ii1) obj;
                boolean g = ii1Var.x.g();
                p59 p59Var = ii1Var.L;
                if (!g) {
                    p59Var.K(86);
                    ii1Var.n.d();
                    break;
                } else {
                    p59Var.I(0, false, false);
                    break;
                }
            case 12:
                fc2 fc2Var = (fc2) obj;
                if (fc2Var != null) {
                    fc2Var.i3(-1);
                    break;
                }
                break;
            case 13:
                w21 w21Var = ((w21[]) obj)[0];
                if (w21Var != null) {
                    w21Var.b();
                    break;
                }
                break;
            case 14:
                ((s12) obj).z4 = false;
                break;
            case 15:
                m42 m42Var = (m42) obj;
                m42Var.U0 = null;
                m42Var.T.post(new f42(m42Var, b2));
                break;
            case 16:
                ((c82) obj).P = null;
                break;
            case 17:
                n92 n92Var = (n92) obj;
                boolean g2 = n92Var.s.g();
                p59 p59Var2 = n92Var.S0;
                if (!g2) {
                    p59Var2.K(86);
                    n92Var.c0.e.d();
                    break;
                } else {
                    p59Var2.I(0, false, false);
                    break;
                }
            case 18:
                lu3 lu3Var = (lu3) obj;
                lu3Var.c2 = null;
                lu3Var.requestFocus();
                break;
            case 19:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 20:
                hl.u1((x84) obj);
                break;
            case 21:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                break;
            case 22:
                n75 n75Var = (n75) obj;
                if (!n75Var.e) {
                    n75Var.e = true;
                    tl3 tl3Var = n75Var.h;
                    if (tl3Var != null) {
                        tl3Var.run();
                    }
                    if (!n75Var.f) {
                        n75Var.f = true;
                        n75Var.b.c();
                        break;
                    }
                }
                break;
            case 23:
                ze5 ze5Var = (ze5) obj;
                boolean g3 = ze5Var.O.g();
                p59 p59Var3 = ze5Var.S;
                if (!g3) {
                    p59Var3.K(86);
                    ze5Var.f.d();
                    break;
                } else {
                    p59Var3.I(0, false, false);
                    break;
                }
            case 24:
                s66 s66Var = (s66) obj;
                s66Var.a2 = false;
                s66Var.s2.e0 = true;
                s66Var.z2.invalidate();
                s66Var.s2.invalidate();
                break;
            case 25:
                mi6 mi6Var = (mi6) obj;
                p59 p59Var4 = mi6Var.K;
                boolean g4 = mi6Var.N.g();
                fi1 fi1Var = mi6Var.n;
                if (!g4) {
                    fi1Var.setAnimation(p59Var4);
                    p59Var4.K(86);
                    fi1Var.setOnAnimationEndListener(new bh6(mi6Var, b2));
                    fi1Var.d();
                    break;
                } else {
                    fi1Var.setAnimation(p59Var4);
                    p59Var4.I(0, false, false);
                    mi6Var.M = true;
                    break;
                }
            case 26:
                ((k37) obj).s = null;
                break;
            case 27:
                ((nx0) obj).dismiss();
                break;
            case 28:
                ((lqa) obj).run();
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                break;
        }
    }
}
