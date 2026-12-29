// default package

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fd3(xg3 xg3Var, wg3 wg3Var) {
        this.a = (byte) 3;
        this.b = xg3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jya jyaVar;
        pa4 pa4Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                gd3 gd3Var = (gd3) obj;
                if (!gd3Var.c) {
                    zu3 zu3Var = gd3Var.b;
                    if (zu3Var != null) {
                        zu3Var.c(gd3Var.a);
                    }
                    gd3Var.d.y.remove(gd3Var);
                    gd3Var.c = true;
                    break;
                }
                break;
            case 1:
                ((dd3) obj).c(null);
                break;
            case 2:
                hg3 hg3Var = (hg3) obj;
                if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (jyaVar = hg3Var.i) != null && jyaVar.b && (pa4Var = hg3Var.a) != null) {
                    pa4Var.h.c(10, null).b();
                    break;
                }
                break;
            case 3:
                ((xg3) obj).h.B0();
                break;
            case 4:
                ((pef) obj).I0();
                break;
            case 5:
                ((bh3) obj).i.E0();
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
                bu3 q = bu3.q(((j5) obj).a);
                q.getMessagesStorage().a.b(new xt3(q, b2));
                break;
            case 8:
                ((zn3) obj).updateColors();
                break;
            case 9:
                ((q7f) obj).updateColors();
                break;
            case 10:
                ((m9) obj).updateColors();
                break;
            case 11:
                ((an3) ((gi2) obj).b).j0.setAlpha(1.0f);
                break;
            case 12:
                Bundle bundle = new Bundle();
                an3 an3Var = ((lm3) obj).a;
                i = ((e) an3Var).currentAccount;
                bundle.putLong("user_id", t9f.h(i).e());
                bundle.putBoolean("my_profile", true);
                an3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 13:
                an3 an3Var2 = ((om3) obj).L0;
                an3Var2.showDialog(new dv8((e) an3Var2, 9, true));
                an3Var2.D0.setIsEditing(false);
                an3Var2.l5(false);
                break;
            case 14:
                an3 an3Var3 = ((rm3) obj).b;
                an3Var3.D0.setIsEditing(true);
                an3Var3.l5(true);
                break;
            case 15:
                bn3 bn3Var = (bn3) obj;
                bn3Var.a.a(!r0.f, true);
                nm.i3(bn3Var.f, 3000L);
                break;
            case 16:
                ((g7a) obj).W(false);
                break;
            case 17:
                e7a e7aVar = (e7a) obj;
                ml4 ml4Var = e7aVar.E0;
                if (ml4Var != null) {
                    ((ik3) ml4Var).h(false, null, e7aVar.C0, e7aVar.D0);
                    break;
                }
                break;
            case 18:
                yo3 yo3Var = (yo3) obj;
                yo3Var.c = vo3.d;
                yo3Var.M.clear();
                int i2 = yo3Var.J0;
                if (i2 >= 0 && i2 < yo3Var.b()) {
                    yo3Var.g(yo3Var.J0);
                }
                yo3Var.P();
                break;
            case 19:
                ep3 ep3Var = ((cp3) obj).d;
                ep3Var.s = false;
                ep3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(ep3Var);
                ep3Var.J = 0L;
                atf atfVar = (atf) ep3Var;
                btf btfVar = atfVar.P;
                if (btfVar.d == atfVar) {
                    btfVar.h();
                    break;
                }
                break;
            case 20:
                ((gp3) obj).d(null, null);
                break;
            case 21:
                nm.J3((vy1) obj);
                break;
            case 22:
                ((lu3) obj).a(false);
                break;
            case 23:
                ((xw3) obj).a();
                break;
            case 24:
                nm.x1(((sea) obj).b.getEditText());
                break;
            case 25:
                ((ay3) obj).e();
                break;
            case 26:
                ((iy3) obj).removeSelfFromStack();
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

    public /* synthetic */ fd3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
