// default package

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hg3(yj3 yj3Var, xj3 xj3Var) {
        this.a = (byte) 3;
        this.b = yj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y6b y6bVar;
        ie4 ie4Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ig3 ig3Var = (ig3) obj;
                if (!ig3Var.c) {
                    dy3 dy3Var = ig3Var.b;
                    if (dy3Var != null) {
                        dy3Var.c(ig3Var.a);
                    }
                    ig3Var.d.y.remove(ig3Var);
                    ig3Var.c = true;
                    break;
                }
                break;
            case 1:
                ((fg3) obj).c(null);
                break;
            case 2:
                ij3 ij3Var = (ij3) obj;
                if (ij3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (y6bVar = ij3Var.i) != null && y6bVar.b && (ie4Var = ij3Var.a) != null) {
                    ie4Var.h.c(10, null).b();
                    break;
                }
                break;
            case 3:
                ((yj3) obj).h.W();
                break;
            case 4:
                ((rzc) obj).e0();
                break;
            case 5:
                ((ck3) obj).i.l0();
                break;
            case 6:
                h01[] h01VarArr = (h01[]) obj;
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                    h01VarArr[0] = null;
                    break;
                }
                break;
            case 7:
                gx3 q = gx3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new cx3(q, b2));
                break;
            case 8:
                ((dr3) obj).updateColors();
                break;
            case 9:
                ((usc) obj).updateColors();
                break;
            case 10:
                ((o9) obj).updateColors();
                break;
            case 11:
                ((eq3) ((zk2) obj).b).j0.setAlpha(1.0f);
                break;
            case 12:
                Bundle bundle = new Bundle();
                eq3 eq3Var = ((pp3) obj).a;
                i = ((e) eq3Var).currentAccount;
                bundle.putLong("user_id", yuc.h(i).e());
                bundle.putBoolean("my_profile", true);
                eq3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 13:
                eq3 eq3Var2 = ((sp3) obj).L0;
                eq3Var2.showDialog(new a19((e) eq3Var2, 9, true));
                eq3Var2.D0.setIsEditing(false);
                eq3Var2.l5(false);
                break;
            case 14:
                eq3 eq3Var3 = ((vp3) obj).b;
                eq3Var3.D0.setIsEditing(true);
                eq3Var3.l5(true);
                break;
            case 15:
                fq3 fq3Var = (fq3) obj;
                fq3Var.a.a(!r0.f, true);
                cn.h3(fq3Var.f, 3000L);
                break;
            case 16:
                ((nea) obj).W(false);
                break;
            case 17:
                lea leaVar = (lea) obj;
                kp4 kp4Var = leaVar.E0;
                if (kp4Var != null) {
                    ((kn3) kp4Var).h(false, null, leaVar.C0, leaVar.D0);
                    break;
                }
                break;
            case 18:
                cs3 cs3Var = (cs3) obj;
                cs3Var.c = zr3.d;
                cs3Var.M.clear();
                int i2 = cs3Var.J0;
                if (i2 >= 0 && i2 < cs3Var.b()) {
                    cs3Var.g(cs3Var.J0);
                }
                cs3Var.P();
                break;
            case 19:
                is3 is3Var = ((gs3) obj).d;
                is3Var.s = false;
                is3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(is3Var);
                is3Var.J = 0L;
                ced cedVar = (ced) is3Var;
                ded dedVar = cedVar.P;
                if (dedVar.d == cedVar) {
                    dedVar.h();
                    break;
                }
                break;
            case 20:
                ((ks3) obj).d(null, null);
                break;
            case 21:
                cn.I3((u02) obj);
                break;
            case 22:
                ((qx3) obj).a(false);
                break;
            case 23:
                ((b04) obj).a();
                break;
            case 24:
                cn.x1(((ima) obj).b.getEditText());
                break;
            case 25:
                ((e14) obj).e();
                break;
            case 26:
                ((m14) obj).removeSelfFromStack();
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

    public /* synthetic */ hg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
