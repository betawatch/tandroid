// default package

import android.content.DialogInterface;
import java.util.ArrayList;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                ((ro1) obj).run();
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
                an.x1((e71) obj);
                break;
            case 10:
                ((fd1) obj).k1.onFragmentDestroy();
                break;
            case 11:
                fl1 fl1Var = (fl1) obj;
                boolean g = fl1Var.w.g();
                qj9 qj9Var = fl1Var.N;
                if (!g) {
                    qj9Var.L(86);
                    fl1Var.h.d();
                    break;
                } else {
                    qj9Var.J(0, false, false);
                    break;
                }
            case 12:
                wf2 wf2Var = (wf2) obj;
                if (wf2Var != null) {
                    wf2Var.v3(-1);
                    break;
                }
                break;
            case 13:
                q51 q51Var = ((q51[]) obj)[0];
                if (q51Var != null) {
                    q51Var.b();
                    break;
                }
                break;
            case 14:
                t42 t42Var = (t42) obj;
                t42Var.G4 = false;
                if (t42Var.H4 == dialogInterface) {
                    t42Var.H4 = null;
                    break;
                }
                break;
            case 15:
                m72 m72Var = (m72) obj;
                m72Var.h1 = null;
                m72Var.k0.post(new b72(m72Var, (byte) 3));
                break;
            case 16:
                oa2 oa2Var = (oa2) obj;
                if (oa2Var.A1 == dialogInterface) {
                    oa2Var.A1 = null;
                    break;
                }
                break;
            case 17:
                ((ib2) obj).o0 = null;
                break;
            case 18:
                cd2 cd2Var = (cd2) obj;
                boolean g2 = cd2Var.s.g();
                qj9 qj9Var2 = cd2Var.W0;
                if (!g2) {
                    qj9Var2.L(86);
                    cd2Var.g0.e.d();
                    break;
                } else {
                    qj9Var2.J(0, false, false);
                    break;
                }
            case 19:
                o04 o04Var = (o04) obj;
                o04Var.f2 = null;
                o04Var.requestFocus();
                break;
            case 20:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(0);
                externalActionActivity.finish();
                break;
            case 21:
                an.x1((uf4) obj);
                break;
            case 22:
                float[] fArr = FragmentContextView.Z0;
                ((FragmentContextView) obj).c(false);
                break;
            case 23:
                jh5 jh5Var = (jh5) obj;
                if (!jh5Var.e) {
                    jh5Var.e = true;
                    f53 f53Var = jh5Var.h;
                    if (f53Var != null) {
                        f53Var.run();
                    }
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        jh5Var.b.c();
                        break;
                    }
                }
                break;
            case 24:
                ap5 ap5Var = (ap5) obj;
                boolean g3 = ap5Var.P.g();
                qj9 qj9Var3 = ap5Var.T;
                if (!g3) {
                    qj9Var3.L(86);
                    ap5Var.f.d();
                    break;
                } else {
                    qj9Var3.J(0, false, false);
                    break;
                }
            case 25:
                kh6 kh6Var = (kh6) obj;
                kh6Var.Z1 = false;
                kh6Var.r2.h0 = true;
                kh6Var.y2.invalidate();
                kh6Var.r2.invalidate();
                break;
            case 26:
                jt6 jt6Var = (jt6) obj;
                qj9 qj9Var4 = jt6Var.O;
                boolean g4 = jt6Var.R.g();
                bl1 bl1Var = jt6Var.n;
                if (!g4) {
                    bl1Var.setAnimation(qj9Var4);
                    qj9Var4.L(86);
                    bl1Var.setOnAnimationEndListener(new vr6(jt6Var, (byte) 2));
                    bl1Var.d();
                    break;
                } else {
                    bl1Var.setAnimation(qj9Var4);
                    qj9Var4.J(0, false, false);
                    jt6Var.Q = true;
                    break;
                }
            case 27:
                ((ie7) obj).s = null;
                break;
            case 28:
                ((d01) obj).dismiss();
                break;
            default:
                ((tcb) obj).run();
                break;
        }
    }
}
