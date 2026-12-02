// default package

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sv5 sv5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tb tbVar = ((sc5) obj).g;
                if (tbVar != null) {
                    tbVar.invalidate();
                    break;
                }
                break;
            case 1:
                ((gd5) obj).invalidate();
                break;
            case 2:
                qd5 qd5Var = (qd5) obj;
                GroupCallMessage groupCallMessage = qd5Var.I;
                if (groupCallMessage != null) {
                    qd5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    qd5Var.b.a(qd5Var.I.isSendError(), true);
                    break;
                }
                break;
            case 3:
                ((fe5) obj).requestLayout();
                break;
            case 4:
                ((me5) obj).h(true);
                break;
            case 5:
                we5 we5Var = (we5) obj;
                int i = we5.W;
                xe5 xe5Var = we5Var.V;
                ue5 ue5Var = xe5Var.b;
                if (ue5Var != null) {
                    if (ue5Var.a.contains(we5Var) || xe5Var.b.c.contains(we5Var)) {
                        xe5Var.b.i(false);
                        break;
                    }
                }
                break;
            case 6:
                hf5 hf5Var = (hf5) obj;
                hf5Var.Q0 = null;
                hf5Var.setVisibleParticipant(true);
                break;
            case 7:
                sg5 sg5Var = (sg5) obj;
                sg5Var.E = null;
                sg5Var.F = null;
                sg5Var.G = null;
                sg5Var.H = null;
                sg5Var.J = null;
                sg5Var.I = null;
                sg5Var.K = 0.0d;
                sg5Var.e0(false, true);
                sg5Var.d.n(null, null, sg5Var.r, null);
                sg5Var.f.setAnimation(sg5Var.S);
                sg5Var.S.H(0);
                break;
            case 8:
                wt2.v(null, 2131749124, b41.b0(((ch5) obj).c), R.raw.done, 36);
                break;
            case 9:
                yk3 yk3Var = ((q2a) ((yi5) obj)).f0;
                if (!yk3Var.x0.canScrollVertically(-1)) {
                    yk3Var.w0.g1(0, 0);
                    break;
                }
                break;
            case 10:
                ((ck5) obj).b.a();
                break;
            case 11:
                zm0 zm0Var = (zm0) obj;
                Utilities.g.c(new ph4((Object) zm0Var, (Object) new ArrayList(((ik5) zm0Var.c).f), (Object) ((ik5) zm0Var.c).r, (byte) 24));
                break;
            case 12:
                ((co4) obj).T();
                break;
            case 13:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                break;
            case 14:
                ((cr5) ((hk) obj).b).e(null);
                break;
            case 15:
                ((ImageReceiver) obj).invalidate();
                break;
            case 16:
                ys5 ys5Var = (ys5) obj;
                o79 o79Var = ys5Var.l1;
                if (ys5Var.n1) {
                    o79Var.getAnimatedDrawable().F(0);
                    o79Var.setAnimation(ys5Var.o1);
                    o79Var.d();
                    break;
                }
                break;
            case 17:
                tv5 tv5Var = (tv5) obj;
                sv5 sv5Var2 = tv5Var.J;
                int i2 = xtb.d6;
                int w0 = xtb.w0(null, i2, false);
                int i3 = sv5.E;
                sv5Var2.a(R.drawable.intro_powerful_mask, 17, w0, true);
                tv5Var.J.c();
                sv5 sv5Var3 = tv5Var.J;
                sv5Var3.b(sv5Var3.w, 23, true);
                tv5Var.J.d();
                Intro.a(xtb.w0(null, i2, false));
                break;
            case 18:
                long currentTimeMillis = System.currentTimeMillis();
                tv5 tv5Var2 = (tv5) ((rv5) obj).b;
                Intro.setPage(tv5Var2.I);
                Intro.setDate((currentTimeMillis - tv5Var2.K) / 1000.0f);
                Intro.onDrawFrame(0);
                sv5 sv5Var4 = tv5Var2.J;
                if (sv5Var4 != null && sv5Var4.isAlive() && (eGLDisplay = (sv5Var = tv5Var2.J).c) != null && (eGLSurface = sv5Var.f) != null) {
                    try {
                        sv5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 19:
                tv5 tv5Var3 = (tv5) ((mv0) obj).c;
                tv5Var3.presentFragment(new sl6(), true);
                tv5Var3.N = true;
                break;
            case 20:
                ((sv5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 21:
                cw5 cw5Var = (cw5) obj;
                cw5Var.f.e.smoothScrollTo(0, cw5Var.getHeight());
                break;
            case 22:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 23:
                km4 km4Var = (km4) obj;
                o16 o16Var = (o16) km4Var.c;
                if (o16Var != o16.b) {
                    if (o16Var == o16.c) {
                        km4Var.a(o16.d, true);
                        break;
                    }
                } else {
                    km4Var.a(o16.a, true);
                    break;
                }
                break;
            case 24:
                h26 h26Var = ((kh8) obj).U1;
                if (h26Var != null) {
                    h26Var.D0();
                    break;
                }
                break;
            case 25:
                ((j11) obj).b();
                break;
            case 26:
                ((o56) obj).a.B0.setVisibility(8);
                break;
            case 27:
                z56 z56Var = (z56) obj;
                LaunchActivity launchActivity = z56Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    z56Var.requestLayout();
                    break;
                }
                break;
            case 28:
                j86 j86Var = ((b86) obj).c;
                j86Var.n1.presentFragment(p7b.e0(j86Var.Z0(), true));
                break;
            default:
                aa6 aa6Var = (aa6) obj;
                q59 q59Var = aa6Var.d;
                if (q59Var != null) {
                    aa6Var.i0(q59Var.getCurrentLink());
                    break;
                }
                break;
        }
    }
}
