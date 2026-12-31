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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qb3(gf3 gf3Var, ff3 ff3Var) {
        this.a = (byte) 3;
        this.b = gf3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rra rraVar;
        o84 o84Var;
        int i;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                rb3 rb3Var = (rb3) obj;
                if (!rb3Var.c) {
                    jt3 jt3Var = rb3Var.b;
                    if (jt3Var != null) {
                        jt3Var.c(rb3Var.a);
                    }
                    rb3Var.d.y.remove(rb3Var);
                    rb3Var.c = true;
                    break;
                }
                break;
            case 1:
                ((ob3) obj).c(null);
                break;
            case 2:
                qe3 qe3Var = (qe3) obj;
                if (qe3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (rraVar = qe3Var.i) != null && rraVar.b && (o84Var = qe3Var.a) != null) {
                    o84Var.h.c(10, null).b();
                    break;
                }
                break;
            case 3:
                ((gf3) obj).h.p0();
                break;
            case 4:
                ((smf) obj).v1();
                break;
            case 5:
                ((kf3) obj).i.k1();
                break;
            case 6:
                sy0[] sy0VarArr = (sy0[]) obj;
                sy0 sy0Var = sy0VarArr[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                    sy0VarArr[0] = null;
                    break;
                }
                break;
            case 7:
                ls3 q = ls3.q(((l5) obj).a);
                q.getMessagesStorage().a.b(new hs3(q, b2));
                break;
            case 8:
                ((hm3) obj).updateColors();
                break;
            case 9:
                ((vff) obj).updateColors();
                break;
            case 10:
                ((o9) obj).updateColors();
                break;
            case 11:
                ((jl3) ((tg2) obj).b).j0.setAlpha(1.0f);
                break;
            case 12:
                Bundle bundle = new Bundle();
                jl3 jl3Var = ((vk3) obj).a;
                i = ((e) jl3Var).currentAccount;
                bundle.putLong("user_id", zhf.h(i).e());
                bundle.putBoolean("my_profile", true);
                jl3Var.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 13:
                jl3 jl3Var2 = ((yk3) obj).L0;
                jl3Var2.showDialog(new gq8((e) jl3Var2, 9, true));
                jl3Var2.D0.setIsEditing(false);
                jl3Var2.m5(false);
                break;
            case 14:
                jl3 jl3Var3 = (jl3) ((uh2) obj).c;
                jl3Var3.D0.setIsEditing(true);
                jl3Var3.m5(true);
                break;
            case 15:
                kl3 kl3Var = (kl3) obj;
                kl3Var.a.a(!r0.f, true);
                pm.i3(kl3Var.f, 3000L);
                break;
            case 16:
                ((g1a) obj).W(false);
                break;
            case 17:
                on3 on3Var = ((mn3) obj).d;
                on3Var.s = false;
                on3Var.w = null;
                Choreographer.getInstance().removeFrameCallback(on3Var);
                on3Var.J = 0L;
                a1g a1gVar = (a1g) on3Var;
                b1g b1gVar = a1gVar.P;
                if (b1gVar.d == a1gVar) {
                    b1gVar.h();
                    break;
                }
                break;
            case 18:
                ((qn3) obj).f(null, null);
                break;
            case 19:
                ((vs3) obj).a(false);
                break;
            case 20:
                ((hv3) obj).a();
                break;
            case 21:
                pm.x1(((p8a) obj).b.getEditText());
                break;
            case 22:
                ((jw3) obj).e();
                break;
            case 23:
                ((rw3) obj).removeSelfFromStack();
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
                j4h.u(((px3) ((aw) obj).b).getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            default:
                px3 px3Var = ((ox3) obj).a;
                px3Var.q1.setVisibility(4);
                px3Var.p1.setVisibility(4);
                ImageView imageView = px3Var.v1;
                imageView.setEnabled(true);
                imageView.setAlpha(1.0f);
                break;
        }
    }

    public /* synthetic */ qb3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
