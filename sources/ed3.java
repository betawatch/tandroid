// default package

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ed3(wg3 wg3Var, vg3 vg3Var) {
        this.a = (byte) 3;
        this.b = wg3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        owa owaVar;
        oa4 oa4Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                fd3 fd3Var = (fd3) obj;
                if (!fd3Var.c) {
                    yu3 yu3Var = fd3Var.b;
                    if (yu3Var != null) {
                        yu3Var.c(fd3Var.a);
                    }
                    fd3Var.d.y.remove(fd3Var);
                    fd3Var.c = true;
                    break;
                }
                break;
            case 1:
                ((cd3) obj).c(null);
                break;
            case 2:
                gg3 gg3Var = (gg3) obj;
                if (gg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (owaVar = gg3Var.i) != null && owaVar.b && (oa4Var = gg3Var.a) != null) {
                    oa4Var.h.c(10, null).b();
                    break;
                }
                break;
            case 3:
                ((wg3) obj).h.o0();
                break;
            case 4:
                ((taf) obj).I0();
                break;
            case 5:
                ((ah3) obj).i.A0();
                break;
            case 6:
                dz0[] dz0VarArr = (dz0[]) obj;
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    dz0VarArr[0] = null;
                    break;
                }
                break;
            case 7:
                au3 q = au3.q(((j5) obj).a);
                q.getMessagesStorage().a.b(new wt3(q, b2));
                break;
            case 8:
                ((yn3) obj).updateColors();
                break;
            case 9:
                ((z3f) obj).updateColors();
                break;
            case 10:
                ((m9) obj).updateColors();
                break;
            case 11:
                ((zm3) ((fi2) obj).b).j0.setAlpha(1.0f);
                break;
            case 12:
                Bundle bundle = new Bundle();
                zm3 zm3Var = ((km3) obj).a;
                i = ((e) zm3Var).currentAccount;
                bundle.putLong("user_id", b6f.h(i).e());
                bundle.putBoolean("my_profile", true);
                zm3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 13:
                zm3 zm3Var2 = ((nm3) obj).L0;
                zm3Var2.showDialog(new lt8((e) zm3Var2, 9, true));
                zm3Var2.D0.setIsEditing(false);
                zm3Var2.l5(false);
                break;
            case 14:
                zm3 zm3Var3 = ((qm3) obj).b;
                zm3Var3.D0.setIsEditing(true);
                zm3Var3.l5(true);
                break;
            case 15:
                an3 an3Var = (an3) obj;
                an3Var.a.a(!r0.f, true);
                nm.i3(an3Var.f, 3000L);
                break;
            case 16:
                ((k5a) obj).W(false);
                break;
            case 17:
                i5a i5aVar = (i5a) obj;
                ll4 ll4Var = i5aVar.E0;
                if (ll4Var != null) {
                    ((hk3) ll4Var).h(false, null, i5aVar.C0, i5aVar.D0);
                    break;
                }
                break;
            case 18:
                xo3 xo3Var = (xo3) obj;
                xo3Var.c = uo3.d;
                xo3Var.M.clear();
                int i2 = xo3Var.J0;
                if (i2 >= 0 && i2 < xo3Var.b()) {
                    xo3Var.g(xo3Var.J0);
                }
                xo3Var.P();
                break;
            case 19:
                dp3 dp3Var = ((bp3) obj).d;
                dp3Var.s = false;
                dp3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(dp3Var);
                dp3Var.J = 0L;
                gpf gpfVar = (gpf) dp3Var;
                hpf hpfVar = gpfVar.P;
                if (hpfVar.d == gpfVar) {
                    hpfVar.h();
                    break;
                }
                break;
            case 20:
                ((fp3) obj).d(null, null);
                break;
            case 21:
                nm.J3((uy1) obj);
                break;
            case 22:
                ((ku3) obj).a(false);
                break;
            case 23:
                ((ww3) obj).a();
                break;
            case 24:
                nm.x1(((yca) obj).b.getEditText());
                break;
            case 25:
                ((zx3) obj).e();
                break;
            case 26:
                ((hy3) obj).removeSelfFromStack();
                break;
            case 27:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                break;
            case 28:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                break;
            default:
                ((EglRenderer) obj).renderFrameOnRenderThread();
                break;
        }
    }

    public /* synthetic */ ed3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
