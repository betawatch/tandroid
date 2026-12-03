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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tv5 tv5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tb tbVar = ((tc5) obj).g;
                if (tbVar != null) {
                    tbVar.invalidate();
                    break;
                }
                break;
            case 1:
                ((hd5) obj).invalidate();
                break;
            case 2:
                rd5 rd5Var = (rd5) obj;
                GroupCallMessage groupCallMessage = rd5Var.I;
                if (groupCallMessage != null) {
                    rd5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    rd5Var.b.a(rd5Var.I.isSendError(), true);
                    break;
                }
                break;
            case 3:
                ((ge5) obj).requestLayout();
                break;
            case 4:
                ((ne5) obj).h(true);
                break;
            case 5:
                xe5 xe5Var = (xe5) obj;
                int i = xe5.W;
                ye5 ye5Var = xe5Var.V;
                ve5 ve5Var = ye5Var.b;
                if (ve5Var != null) {
                    if (ve5Var.a.contains(xe5Var) || ye5Var.b.c.contains(xe5Var)) {
                        ye5Var.b.i(false);
                        break;
                    }
                }
                break;
            case 6:
                if5 if5Var = (if5) obj;
                if5Var.Q0 = null;
                if5Var.setVisibleParticipant(true);
                break;
            case 7:
                tg5 tg5Var = (tg5) obj;
                tg5Var.E = null;
                tg5Var.F = null;
                tg5Var.G = null;
                tg5Var.H = null;
                tg5Var.J = null;
                tg5Var.I = null;
                tg5Var.K = 0.0d;
                tg5Var.e0(false, true);
                tg5Var.d.n(null, null, tg5Var.r, null);
                tg5Var.f.setAnimation(tg5Var.S);
                tg5Var.S.I(0);
                break;
            case 8:
                zt2.v(null, 2131749124, c41.b0(((dh5) obj).c), R.raw.done, 36);
                break;
            case 9:
                zk3 zk3Var = ((q2a) ((zi5) obj)).f0;
                if (!zk3Var.x0.canScrollVertically(-1)) {
                    zk3Var.w0.g1(0, 0);
                    break;
                }
                break;
            case 10:
                ((dk5) obj).b.a();
                break;
            case 11:
                an0 an0Var = (an0) obj;
                Utilities.g.b(new ph4((Object) an0Var, (Object) new ArrayList(((jk5) an0Var.c).f), (Object) ((jk5) an0Var.c).r, (byte) 24));
                break;
            case 12:
                ((do4) obj).T();
                break;
            case 13:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                break;
            case 14:
                ((dr5) ((ik) obj).b).e(null);
                break;
            case 15:
                ((ImageReceiver) obj).invalidate();
                break;
            case 16:
                zs5 zs5Var = (zs5) obj;
                o79 o79Var = zs5Var.l1;
                if (zs5Var.n1) {
                    o79Var.getAnimatedDrawable().G(0);
                    o79Var.setAnimation(zs5Var.o1);
                    o79Var.d();
                    break;
                }
                break;
            case 17:
                uv5 uv5Var = (uv5) obj;
                tv5 tv5Var2 = uv5Var.J;
                int i2 = wtb.d6;
                int w0 = wtb.w0(null, i2, false);
                int i3 = tv5.E;
                tv5Var2.a(R.drawable.intro_powerful_mask, 17, w0, true);
                uv5Var.J.c();
                tv5 tv5Var3 = uv5Var.J;
                tv5Var3.b(tv5Var3.w, 23, true);
                uv5Var.J.d();
                Intro.a(wtb.w0(null, i2, false));
                break;
            case 18:
                long currentTimeMillis = System.currentTimeMillis();
                uv5 uv5Var2 = (uv5) ((sv5) obj).b;
                Intro.setPage(uv5Var2.I);
                Intro.setDate((currentTimeMillis - uv5Var2.K) / 1000.0f);
                Intro.onDrawFrame(0);
                tv5 tv5Var4 = uv5Var2.J;
                if (tv5Var4 != null && tv5Var4.isAlive() && (eGLDisplay = (tv5Var = uv5Var2.J).c) != null && (eGLSurface = tv5Var.f) != null) {
                    try {
                        tv5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 19:
                uv5 uv5Var3 = (uv5) ((nv0) obj).c;
                uv5Var3.presentFragment(new tl6(), true);
                uv5Var3.N = true;
                break;
            case 20:
                ((tv5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 21:
                dw5 dw5Var = (dw5) obj;
                dw5Var.f.e.smoothScrollTo(0, dw5Var.getHeight());
                break;
            case 22:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 23:
                km4 km4Var = (km4) obj;
                p16 p16Var = (p16) km4Var.c;
                if (p16Var != p16.b) {
                    if (p16Var == p16.c) {
                        km4Var.a(p16.d, true);
                        break;
                    }
                } else {
                    km4Var.a(p16.a, true);
                    break;
                }
                break;
            case 24:
                i26 i26Var = ((kh8) obj).U1;
                if (i26Var != null) {
                    i26Var.D0();
                    break;
                }
                break;
            case 25:
                ((k11) obj).b();
                break;
            case 26:
                ((p56) obj).a.B0.setVisibility(8);
                break;
            case 27:
                a66 a66Var = (a66) obj;
                LaunchActivity launchActivity = a66Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    a66Var.requestLayout();
                    break;
                }
                break;
            case 28:
                k86 k86Var = ((c86) obj).c;
                k86Var.n1.presentFragment(p7b.e0(k86Var.Z0(), true));
                break;
            default:
                ba6 ba6Var = (ba6) obj;
                q59 q59Var = ba6Var.d;
                if (q59Var != null) {
                    ba6Var.i0(q59Var.getCurrentLink());
                    break;
                }
                break;
        }
    }
}
