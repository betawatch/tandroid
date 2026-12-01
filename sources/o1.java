// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        gv0 gv0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                break;
            case 1:
                ((hd) obj).L = null;
                break;
            case 2:
                gl.u1((mi) obj);
                break;
            case 3:
                ((vm1) obj).run();
                break;
            case 4:
                gl.u1((hj) obj);
                break;
            case 5:
                ((to0) obj).a.x0(false);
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
                cw0 cw0Var = ((mv0) obj).e.R;
                if (cw0Var != null && (gv0Var = cw0Var.c) != null) {
                    gv0Var.z();
                    break;
                }
                break;
            case 8:
                gv0 gv0Var2 = ((uv0) obj).b.e.R.c;
                if (gv0Var2 != null) {
                    gv0Var2.z();
                    break;
                }
                break;
            case 9:
                gl.u1((w41) obj);
                break;
            case 10:
                ((va1) obj).h1.onFragmentDestroy();
                break;
            case 11:
                ui1 ui1Var = (ui1) obj;
                boolean g = ui1Var.x.g();
                r69 r69Var = ui1Var.L;
                if (!g) {
                    r69Var.K(86);
                    ui1Var.n.d();
                    break;
                } else {
                    r69Var.I(0, false, false);
                    break;
                }
            case 12:
                yc2 yc2Var = (yc2) obj;
                if (yc2Var != null) {
                    yc2Var.i3(-1);
                    break;
                }
                break;
            case 13:
                h31 h31Var = ((h31[]) obj)[0];
                if (h31Var != null) {
                    h31Var.b();
                    break;
                }
                break;
            case 14:
                j22 j22Var = (j22) obj;
                j22Var.D4 = false;
                if (j22Var.E4 == dialogInterface) {
                    j22Var.E4 = null;
                    break;
                }
                break;
            case 15:
                c52 c52Var = (c52) obj;
                c52Var.e1 = null;
                c52Var.h0.post(new r42(c52Var, (byte) 3));
                break;
            case 16:
                b82 b82Var = (b82) obj;
                if (b82Var.x1 == dialogInterface) {
                    b82Var.x1 = null;
                    break;
                }
                break;
            case 17:
                ((w82) obj).l0 = null;
                break;
            case 18:
                ha2 ha2Var = (ha2) obj;
                boolean g2 = ha2Var.s.g();
                r69 r69Var2 = ha2Var.S0;
                if (!g2) {
                    r69Var2.K(86);
                    ha2Var.c0.e.d();
                    break;
                } else {
                    r69Var2.I(0, false, false);
                    break;
                }
            case 19:
                gv3 gv3Var = (gv3) obj;
                gv3Var.c2 = null;
                gv3Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                gl.u1((t94) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                l85 l85Var = (l85) obj;
                if (!l85Var.e) {
                    l85Var.e = true;
                    lm3 lm3Var = l85Var.h;
                    if (lm3Var != null) {
                        lm3Var.run();
                    }
                    if (!l85Var.f) {
                        l85Var.f = true;
                        l85Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                yf5 yf5Var = (yf5) obj;
                boolean g3 = yf5Var.O.g();
                r69 r69Var3 = yf5Var.S;
                if (!g3) {
                    r69Var3.K(86);
                    yf5Var.f.d();
                    break;
                } else {
                    r69Var3.I(0, false, false);
                    break;
                }
            case 25:
                p76 p76Var = (p76) obj;
                p76Var.W1 = false;
                p76Var.o2.e0 = true;
                p76Var.v2.invalidate();
                p76Var.o2.invalidate();
                break;
            case 26:
                kj6 kj6Var = (kj6) obj;
                r69 r69Var4 = kj6Var.K;
                boolean g4 = kj6Var.N.g();
                ri1 ri1Var = kj6Var.n;
                if (!g4) {
                    ri1Var.setAnimation(r69Var4);
                    r69Var4.K(86);
                    ri1Var.setOnAnimationEndListener(new zh6(kj6Var, (byte) 2));
                    ri1Var.d();
                    break;
                } else {
                    ri1Var.setAnimation(r69Var4);
                    r69Var4.I(0, false, false);
                    kj6Var.M = true;
                    break;
                }
            case 27:
                ((j47) obj).s = null;
                break;
            case 28:
                ((yx0) obj).dismiss();
                break;
            default:
                ((ubb) obj).run();
                break;
        }
    }
}
