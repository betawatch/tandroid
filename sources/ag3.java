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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ag3(qj3 qj3Var, pj3 pj3Var) {
        this.a = (byte) 3;
        this.b = qj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r6b r6bVar;
        ce4 ce4Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bg3 bg3Var = (bg3) obj;
                if (!bg3Var.c) {
                    yx3 yx3Var = bg3Var.b;
                    if (yx3Var != null) {
                        yx3Var.c(bg3Var.a);
                    }
                    bg3Var.d.y.remove(bg3Var);
                    bg3Var.c = true;
                    break;
                }
                break;
            case 1:
                ((yf3) obj).c(null);
                break;
            case 2:
                aj3 aj3Var = (aj3) obj;
                if (aj3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (r6bVar = aj3Var.i) != null && r6bVar.b && (ce4Var = aj3Var.a) != null) {
                    ce4Var.h.c(10, null).b();
                    break;
                }
                break;
            case 3:
                ((qj3) obj).h.j0();
                break;
            case 4:
                ((tie) obj).q0();
                break;
            case 5:
                ((uj3) obj).i.u0();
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
                bx3 q = bx3.q(((k5) obj).a);
                q.getMessagesStorage().a.b(new xw3(q, b2));
                break;
            case 8:
                ((xq3) obj).updateColors();
                break;
            case 9:
                ((vbe) obj).updateColors();
                break;
            case 10:
                ((o9) obj).updateColors();
                break;
            case 11:
                ((yp3) ((rk2) obj).b).j0.setAlpha(1.0f);
                break;
            case 12:
                Bundle bundle = new Bundle();
                yp3 yp3Var = ((jp3) obj).a;
                i = ((e) yp3Var).currentAccount;
                bundle.putLong("user_id", aee.h(i).e());
                bundle.putBoolean("my_profile", true);
                yp3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 13:
                yp3 yp3Var2 = ((mp3) obj).L0;
                yp3Var2.showDialog(new w09((e) yp3Var2, 9, true));
                yp3Var2.D0.setIsEditing(false);
                yp3Var2.l5(false);
                break;
            case 14:
                yp3 yp3Var3 = ((pp3) obj).b;
                yp3Var3.D0.setIsEditing(true);
                yp3Var3.l5(true);
                break;
            case 15:
                zp3 zp3Var = (zp3) obj;
                zp3Var.a.a(!r0.f, true);
                an.i3(zp3Var.f, 3000L);
                break;
            case 16:
                ((gea) obj).W(false);
                break;
            case 17:
                ds3 ds3Var = ((bs3) obj).d;
                ds3Var.s = false;
                ds3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(ds3Var);
                ds3Var.J = 0L;
                fxe fxeVar = (fxe) ds3Var;
                gxe gxeVar = fxeVar.P;
                if (gxeVar.d == fxeVar) {
                    gxeVar.h();
                    break;
                }
                break;
            case 18:
                ((fs3) obj).d(null, null);
                break;
            case 19:
                an.J3((o02) obj);
                break;
            case 20:
                ((lx3) obj).a(false);
                break;
            case 21:
                ((wz3) obj).a();
                break;
            case 22:
                an.x1(((ama) obj).b.getEditText());
                break;
            case 23:
                ((a14) obj).e();
                break;
            case 24:
                ((i14) obj).removeSelfFromStack();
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
                f31.u(((h24) ((pw) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
        }
    }

    public /* synthetic */ ag3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
