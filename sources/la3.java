// default package

import android.os.Build;
import android.os.Bundle;
import android.view.Choreographer;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class la3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ la3(ce3 ce3Var, be3 be3Var) {
        this.a = (byte) 3;
        this.b = ce3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vma vmaVar;
        w64 w64Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ma3 ma3Var = (ma3) obj;
                if (!ma3Var.c) {
                    zr3 zr3Var = ma3Var.b;
                    if (zr3Var != null) {
                        zr3Var.c(ma3Var.a);
                    }
                    ma3Var.d.y.remove(ma3Var);
                    ma3Var.c = true;
                    break;
                }
                break;
            case 1:
                ((ja3) obj).c(null);
                break;
            case 2:
                md3 md3Var = (md3) obj;
                if (md3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (vmaVar = md3Var.i) != null && vmaVar.b && (w64Var = md3Var.a) != null) {
                    w64Var.h.c(10, null).b();
                    break;
                }
                break;
            case 3:
                ((ce3) obj).h.N();
                break;
            case 4:
                ((smf) obj).b0();
                break;
            case 5:
                ((ge3) obj).i.U();
                break;
            case 6:
                ny0[] ny0VarArr = (ny0[]) obj;
                ny0 ny0Var = ny0VarArr[0];
                if (ny0Var != null) {
                    ny0Var.dismiss();
                    ny0VarArr[0] = null;
                    break;
                }
                break;
            case 7:
                cr3 q = cr3.q(((l5) obj).a);
                q.getMessagesStorage().a.b(new xq3(q, b2));
                break;
            case 8:
                ((bl3) obj).updateColors();
                break;
            case 9:
                ((uff) obj).updateColors();
                break;
            case 10:
                ((o9) obj).updateColors();
                break;
            case 11:
                ((dk3) ((yf2) obj).b).j0.setAlpha(1.0f);
                break;
            case 12:
                Bundle bundle = new Bundle();
                dk3 dk3Var = ((pj3) obj).a;
                i = ((e) dk3Var).currentAccount;
                bundle.putLong("user_id", yhf.h(i).e());
                bundle.putBoolean("my_profile", true);
                dk3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 13:
                dk3 dk3Var2 = ((sj3) obj).L0;
                dk3Var2.showDialog(new gn8((e) dk3Var2, 9, true));
                dk3Var2.D0.setIsEditing(false);
                dk3Var2.m5(false);
                break;
            case 14:
                dk3 dk3Var3 = (dk3) ((nf3) obj).c;
                dk3Var3.D0.setIsEditing(true);
                dk3Var3.m5(true);
                break;
            case 15:
                ek3 ek3Var = (ek3) obj;
                ek3Var.a.a(!r0.f, true);
                pm.i3(ek3Var.f, 3000L);
                break;
            case 16:
                ((ww9) obj).W(false);
                break;
            case 17:
                gm3 gm3Var = ((em3) obj).d;
                gm3Var.s = false;
                gm3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(gm3Var);
                gm3Var.J = 0L;
                w0g w0gVar = (w0g) gm3Var;
                x0g x0gVar = w0gVar.P;
                if (x0gVar.d == w0gVar) {
                    x0gVar.h();
                    break;
                }
                break;
            case 18:
                ((im3) obj).f(null, null);
                break;
            case 19:
                ((mr3) obj).a(false);
                break;
            case 20:
                ((xt3) obj).a();
                break;
            case 21:
                pm.x1(((d4a) obj).b.getEditText());
                break;
            case 22:
                ((zu3) obj).e();
                break;
            case 23:
                ((gv3) obj).removeSelfFromStack();
                break;
            case 24:
                ((EglBase10Impl.EglConnection) obj).lambda$new$0();
                break;
            case 25:
                ((EglBase14Impl.EglConnection) obj).lambda$new$0();
                break;
            case 26:
                ((EglRenderer) obj).renderFrameOnRenderThread();
                break;
            case 27:
                ((EglBase.EglConnection) obj).release();
                break;
            case 28:
                i4h.u(((ew3) ((aw) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            default:
                ew3 ew3Var = ((dw3) obj).a;
                ew3Var.q1.setVisibility(4);
                ew3Var.p1.setVisibility(4);
                ImageView imageView = ew3Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                break;
        }
    }

    public /* synthetic */ la3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
