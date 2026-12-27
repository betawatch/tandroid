// default package

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bg3(rj3 rj3Var, qj3 qj3Var) {
        this.a = (byte) 3;
        this.b = rj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q7b q7bVar;
        de4 de4Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                cg3 cg3Var = (cg3) obj;
                if (!cg3Var.c) {
                    zx3 zx3Var = cg3Var.b;
                    if (zx3Var != null) {
                        zx3Var.c(cg3Var.a);
                    }
                    cg3Var.d.y.remove(cg3Var);
                    cg3Var.c = true;
                    break;
                }
                break;
            case 1:
                ((zf3) obj).c(null);
                break;
            case 2:
                bj3 bj3Var = (bj3) obj;
                if (bj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (q7bVar = bj3Var.i) != null && q7bVar.b && (de4Var = bj3Var.a) != null) {
                    de4Var.h.c(10, null).b();
                    break;
                }
                break;
            case 3:
                ((rj3) obj).h.i0();
                break;
            case 4:
                ((ike) obj).q0();
                break;
            case 5:
                ((vj3) obj).i.u0();
                break;
            case 6:
                d01[] d01VarArr = (d01[]) obj;
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                    d01VarArr[0] = null;
                    break;
                }
                break;
            case 7:
                cx3 q = cx3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new yw3(q, b2));
                break;
            case 8:
                ((yq3) obj).updateColors();
                break;
            case 9:
                ((hde) obj).updateColors();
                break;
            case 10:
                ((o9) obj).updateColors();
                break;
            case 11:
                ((zp3) ((sk2) obj).b).j0.setAlpha(1.0f);
                break;
            case 12:
                Bundle bundle = new Bundle();
                zp3 zp3Var = ((kp3) obj).a;
                i = ((e) zp3Var).currentAccount;
                bundle.putLong("user_id", mfe.h(i).e());
                bundle.putBoolean("my_profile", true);
                zp3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 13:
                zp3 zp3Var2 = ((np3) obj).L0;
                zp3Var2.showDialog(new w19((e) zp3Var2, 9, true));
                zp3Var2.D0.setIsEditing(false);
                zp3Var2.l5(false);
                break;
            case 14:
                zp3 zp3Var3 = ((qp3) obj).b;
                zp3Var3.D0.setIsEditing(true);
                zp3Var3.l5(true);
                break;
            case 15:
                aq3 aq3Var = (aq3) obj;
                aq3Var.a.a(!r0.f, true);
                an.i3(aq3Var.f, 3000L);
                break;
            case 16:
                ((ffa) obj).W(false);
                break;
            case 17:
                es3 es3Var = ((cs3) obj).d;
                es3Var.s = false;
                es3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(es3Var);
                es3Var.J = 0L;
                uye uyeVar = (uye) es3Var;
                vye vyeVar = uyeVar.P;
                if (vyeVar.d == uyeVar) {
                    vyeVar.h();
                    break;
                }
                break;
            case 18:
                ((gs3) obj).d(null, null);
                break;
            case 19:
                an.J3((p02) obj);
                break;
            case 20:
                ((mx3) obj).a(false);
                break;
            case 21:
                ((xz3) obj).a();
                break;
            case 22:
                an.x1(((ana) obj).b.getEditText());
                break;
            case 23:
                ((b14) obj).e();
                break;
            case 24:
                ((j14) obj).removeSelfFromStack();
                break;
            case 25:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                break;
            case 26:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                break;
            case 27:
                ((EglRenderer) obj).renderFrameOnRenderThread();
                break;
            case 28:
                ((EglBase.EglConnection) obj).release();
                break;
            default:
                g31.u(((i24) ((pw) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }

    public /* synthetic */ bg3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
