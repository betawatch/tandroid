// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
        wv0 wv0Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s1) ((o1) obj).b).e();
                break;
            case 1:
                ((bf) obj).O = null;
                break;
            case 2:
                pm.x1((zj) obj);
                break;
            case 3:
                ((hm1) obj).run();
                break;
            case 4:
                pm.x1((rk) obj);
                break;
            case 5:
                ((wp0) ((ke) obj).b).G0(false);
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
                sw0 sw0Var = ((cw0) obj).e.U;
                if (sw0Var != null && (wv0Var = sw0Var.c) != null) {
                    wv0Var.m1();
                    break;
                }
                break;
            case 8:
                wv0 wv0Var2 = ((kw0) obj).b.e.U.c;
                if (wv0Var2 != null) {
                    wv0Var2.m1();
                    break;
                }
                break;
            case 9:
                pm.x1((k51) obj);
                break;
            case 10:
                ((cb1) ((db1) obj).l1).onFragmentDestroy();
                break;
            case 11:
                xi1 xi1Var = (xi1) obj;
                boolean g = xi1Var.w.g();
                n39 n39Var = xi1Var.N;
                if (!g) {
                    n39Var.L(86);
                    xi1Var.h.d();
                    break;
                } else {
                    n39Var.J(0, false, false);
                    break;
                }
            case 12:
                nb2 nb2Var = (nb2) obj;
                if (nb2Var != null) {
                    nb2Var.x3(-1);
                    break;
                }
                break;
            case 13:
                w31 w31Var = ((w31[]) obj)[0];
                if (w31Var != null) {
                    w31Var.b();
                    break;
                }
                break;
            case 14:
                f12 f12Var = (f12) obj;
                f12Var.G4 = false;
                if (f12Var.H4 == dialogInterface) {
                    f12Var.H4 = null;
                    break;
                }
                break;
            case 15:
                w32 w32Var = (w32) obj;
                w32Var.h1 = null;
                w32Var.k0.post(new p32(w32Var, (byte) 4));
                break;
            case 16:
                s62 s62Var = (s62) obj;
                if (s62Var.A1 == dialogInterface) {
                    s62Var.A1 = null;
                    break;
                }
                break;
            case 17:
                ((k72) obj).o0 = null;
                break;
            case 18:
                b92 b92Var = (b92) obj;
                boolean g2 = b92Var.s.g();
                n39 n39Var2 = b92Var.W0;
                if (!g2) {
                    n39Var2.L(86);
                    b92Var.g0.e.d();
                    break;
                } else {
                    n39Var2.J(0, false, false);
                    break;
                }
            case 19:
                ou3 ou3Var = (ou3) obj;
                ou3Var.f2 = null;
                ou3Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                pm.x1((m84) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                r85 r85Var = (r85) obj;
                if (!r85Var.e) {
                    r85Var.e = true;
                    wz2 wz2Var = r85Var.h;
                    if (wz2Var != null) {
                        wz2Var.run();
                    }
                    if (!r85Var.f) {
                        r85Var.f = true;
                        r85Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                ue5 ue5Var = (ue5) obj;
                boolean g3 = ue5Var.P.g();
                n39 n39Var3 = ue5Var.T;
                if (!g3) {
                    n39Var3.L(86);
                    ue5Var.f.d();
                    break;
                } else {
                    n39Var3.J(0, false, false);
                    break;
                }
            case 25:
                u56 u56Var = (u56) obj;
                u56Var.Z1 = false;
                u56Var.r2.h0 = true;
                u56Var.y2.invalidate();
                u56Var.r2.invalidate();
                break;
            case 26:
                bi6 bi6Var = (bi6) obj;
                n39 n39Var4 = bi6Var.O;
                boolean g4 = bi6Var.R.g();
                ti1 ti1Var = bi6Var.n;
                if (!g4) {
                    ti1Var.setAnimation(n39Var4);
                    n39Var4.L(86);
                    ti1Var.setOnAnimationEndListener(new ng6(bi6Var, (byte) 2));
                    ti1Var.d();
                    break;
                } else {
                    ti1Var.setAnimation(n39Var4);
                    n39Var4.J(0, false, false);
                    bi6Var.Q = true;
                    break;
                }
            case 27:
                ((a27) obj).s = null;
                break;
            case 28:
                ((ny0) obj).dismiss();
                break;
            default:
                ((kqa) obj).run();
                break;
        }
    }
}
