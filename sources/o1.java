// default package

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        uv0 uv0Var;
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t1) ((p1) obj).b).e();
                break;
            case 1:
                ((ie) obj).L = null;
                break;
            case 2:
                hm.t1((nj) obj);
                break;
            case 3:
                ((hn1) obj).run();
                break;
            case 4:
                hm.t1((ik) obj);
                break;
            case 5:
                ((ip0) obj).a.y0(false);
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
                qw0 qw0Var = ((aw0) obj).e.R;
                if (qw0Var != null && (uv0Var = qw0Var.c) != null) {
                    uv0Var.z();
                    break;
                }
                break;
            case 8:
                uv0 uv0Var2 = ((iw0) obj).b.e.R.c;
                if (uv0Var2 != null) {
                    uv0Var2.z();
                    break;
                }
                break;
            case 9:
                hm.t1((k51) obj);
                break;
            case 10:
                ((jb1) obj).l1.onFragmentDestroy();
                break;
            case 11:
                gj1 gj1Var = (gj1) obj;
                boolean g = gj1Var.x.g();
                q49 q49Var = gj1Var.L;
                if (!g) {
                    q49Var.K(86);
                    gj1Var.n.d();
                    break;
                } else {
                    q49Var.I(0, false, false);
                    break;
                }
            case 12:
                bd2 bd2Var = (bd2) obj;
                if (bd2Var != null) {
                    bd2Var.i3(-1);
                    break;
                }
                break;
            case 13:
                v31 v31Var = ((v31[]) obj)[0];
                if (v31Var != null) {
                    v31Var.b();
                    break;
                }
                break;
            case 14:
                ((o22) obj).z4 = false;
                break;
            case 15:
                i52 i52Var = (i52) obj;
                i52Var.U0 = null;
                i52Var.T.post(new b52(i52Var, b2));
                break;
            case 16:
                ((y82) obj).P = null;
                break;
            case 17:
                ja2 ja2Var = (ja2) obj;
                boolean g2 = ja2Var.s.g();
                q49 q49Var2 = ja2Var.S0;
                if (!g2) {
                    q49Var2.K(86);
                    ja2Var.c0.e.d();
                    break;
                } else {
                    q49Var2.I(0, false, false);
                    break;
                }
            case 18:
                gv3 gv3Var = (gv3) obj;
                gv3Var.c2 = null;
                gv3Var.requestFocus();
                break;
            case 19:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 20:
                hm.t1((p94) obj);
                break;
            case 21:
                float[] fArr = FragmentContextView.W0;
                ((FragmentContextView) obj).c(false);
                break;
            case 22:
                f75 f75Var = (f75) obj;
                if (!f75Var.e) {
                    f75Var.e = true;
                    om3 om3Var = f75Var.h;
                    if (om3Var != null) {
                        om3Var.run();
                    }
                    if (!f75Var.f) {
                        f75Var.f = true;
                        f75Var.b.c();
                        break;
                    }
                }
                break;
            case 23:
                re5 re5Var = (re5) obj;
                boolean g3 = re5Var.O.g();
                q49 q49Var3 = re5Var.S;
                if (!g3) {
                    q49Var3.K(86);
                    re5Var.f.d();
                    break;
                } else {
                    q49Var3.I(0, false, false);
                    break;
                }
            case 24:
                j66 j66Var = (j66) obj;
                j66Var.a2 = false;
                j66Var.s2.e0 = true;
                j66Var.z2.invalidate();
                j66Var.s2.invalidate();
                break;
            case 25:
                di6 di6Var = (di6) obj;
                q49 q49Var4 = di6Var.K;
                boolean g4 = di6Var.N.g();
                dj1 dj1Var = di6Var.n;
                if (!g4) {
                    dj1Var.setAnimation(q49Var4);
                    q49Var4.K(86);
                    dj1Var.setOnAnimationEndListener(new rg6(di6Var, b2));
                    dj1Var.d();
                    break;
                } else {
                    dj1Var.setAnimation(q49Var4);
                    q49Var4.I(0, false, false);
                    di6Var.M = true;
                    break;
                }
            case 26:
                ((c37) obj).s = null;
                break;
            case 27:
                ((my0) obj).dismiss();
                break;
            case 28:
                ((bab) obj).run();
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                ((PhotoViewer) obj).Q1 = null;
                break;
        }
    }
}
