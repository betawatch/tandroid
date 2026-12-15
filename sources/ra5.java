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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ra5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ky5 ky5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jr7) obj).dismiss();
                break;
            case 1:
                ac5 ac5Var = (ac5) obj;
                ac5Var.b.h3.O(true);
                ac5Var.a0(true);
                break;
            case 2:
                ic5 ic5Var = (ic5) obj;
                ic5Var.p = false;
                if (ic5Var.e != 0) {
                    ic5Var.j();
                    if (!ic5Var.q) {
                        if (ic5Var.e == 3) {
                            ic5Var.d();
                        } else {
                            ic5Var.c();
                        }
                        ic5Var.a.invalidate();
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) ic5Var.b.a;
                        boolean z = ChatAttachAlertPhotoLayout.W1;
                        chatAttachAlertPhotoLayout.X0();
                        chatAttachAlertPhotoLayout.o();
                        break;
                    } else {
                        ic5Var.q = false;
                        ic5Var.b();
                        break;
                    }
                }
                break;
            case 3:
                if5 if5Var = (if5) obj;
                xf5 xf5Var = if5Var.f;
                vd5 vd5Var = xf5Var.h1;
                vt5 vt5Var = if5Var.d;
                if (vt5Var != null) {
                    vd5Var.L0 = vt5Var;
                    vd5Var.r1 = null;
                    vd5Var.s1 = null;
                    if5Var.d = null;
                }
                TLRPC.Chat M0 = oj7.s1(xf5Var.j1.a).M0(Long.valueOf(-if5Var.e));
                vt5 a = vt5.a(0, M0);
                vt5 a2 = vt5.a(1, M0);
                if (vt5.e(if5Var.b) == null) {
                    a2 = vt5.e(if5Var.c);
                }
                vd5Var.setCreateThumbFromParent(false);
                vd5Var.H(null, a, a2, true);
                if5Var.c = null;
                if5Var.b = null;
                bm.Y3(xf5Var.F1);
                if5Var.a(1.0f);
                break;
            case 4:
                wb wbVar = ((lf5) obj).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    break;
                }
                break;
            case 5:
                ((zf5) obj).invalidate();
                break;
            case 6:
                jg5 jg5Var = (jg5) obj;
                GroupCallMessage groupCallMessage = jg5Var.I;
                if (groupCallMessage != null) {
                    jg5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    jg5Var.b.a(jg5Var.I.isSendError(), true);
                    break;
                }
                break;
            case 7:
                ((yg5) obj).requestLayout();
                break;
            case 8:
                ((fh5) obj).h(true);
                break;
            case 9:
                oh5 oh5Var = (oh5) obj;
                int i = oh5.W;
                ph5 ph5Var = oh5Var.V;
                mh5 mh5Var = ph5Var.b;
                if (mh5Var != null) {
                    if (mh5Var.a.contains(oh5Var) || ph5Var.b.c.contains(oh5Var)) {
                        ph5Var.b.i(false);
                        break;
                    }
                }
                break;
            case 10:
                zh5 zh5Var = (zh5) obj;
                zh5Var.Q0 = null;
                zh5Var.setVisibleParticipant(true);
                break;
            case 11:
                jj5 jj5Var = (jj5) obj;
                jj5Var.x = null;
                jj5Var.y = null;
                jj5Var.E = null;
                jj5Var.F = null;
                jj5Var.H = null;
                jj5Var.G = null;
                jj5Var.I = 0.0d;
                jj5Var.f0(false, true);
                jj5Var.d.n(null, null, jj5Var.r, null);
                jj5Var.f.setAnimation(jj5Var.Q);
                jj5Var.Q.I(0);
                break;
            case 12:
                zu2.u(null, 2131749099, m41.b0(((tj5) obj).c), R.raw.done, 36);
                break;
            case 13:
                vl3 vl3Var = ((d6a) ((ql5) obj)).f0;
                if (!vl3Var.x0.canScrollVertically(-1)) {
                    vl3Var.w0.g1(0, 0);
                    break;
                }
                break;
            case 14:
                ((um5) obj).b.a();
                break;
            case 15:
                ln0 ln0Var = (ln0) obj;
                Utilities.g.b(new pj4((Object) ln0Var, (Object) new ArrayList(((an5) ln0Var.c).f), (Object) ((an5) ln0Var.c).r, (byte) 22));
                break;
            case 16:
                ((xl4) obj).w();
                break;
            case 17:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                break;
            case 18:
                ((d83) obj).requestLayout();
                break;
            case 19:
                ((ut5) ((uk) obj).b).e(null);
                break;
            case 20:
                ((ImageReceiver) obj).invalidate();
                break;
            case 21:
                qv5 qv5Var = (qv5) obj;
                jb9 jb9Var = qv5Var.l1;
                if (qv5Var.n1) {
                    jb9Var.getAnimatedDrawable().G(0);
                    jb9Var.setAnimation(qv5Var.o1);
                    jb9Var.d();
                    break;
                }
                break;
            case 22:
                ly5 ly5Var = (ly5) obj;
                ky5 ky5Var2 = ly5Var.J;
                int i2 = gyb.X5;
                int v0 = gyb.v0(null, i2, false);
                int i3 = ky5.E;
                ky5Var2.a(R.drawable.intro_powerful_mask, 17, v0, true);
                ly5Var.J.c();
                ky5 ky5Var3 = ly5Var.J;
                ky5Var3.b(ky5Var3.w, 23, true);
                ly5Var.J.d();
                Intro.a(gyb.v0(null, i2, false));
                break;
            case 23:
                long currentTimeMillis = System.currentTimeMillis();
                ly5 ly5Var2 = (ly5) ((jy5) obj).b;
                Intro.setPage(ly5Var2.I);
                Intro.setDate((currentTimeMillis - ly5Var2.K) / 1000.0f);
                Intro.onDrawFrame(0);
                ky5 ky5Var4 = ly5Var2.J;
                if (ky5Var4 != null && ky5Var4.isAlive() && (eGLDisplay = (ky5Var = ly5Var2.J).c) != null && (eGLSurface = ky5Var.f) != null) {
                    try {
                        ky5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 24:
                ly5 ly5Var3 = (ly5) ((xv0) obj).c;
                ly5Var3.presentFragment(new no6(), true);
                ly5Var3.N = true;
                break;
            case 25:
                ((ky5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 26:
                uy5 uy5Var = (uy5) obj;
                uy5Var.f.e.smoothScrollTo(0, uy5Var.getHeight());
                break;
            case 27:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 28:
                pn4 pn4Var = (pn4) obj;
                h46 h46Var = (h46) pn4Var.c;
                if (h46Var != h46.b) {
                    if (h46Var == h46.c) {
                        pn4Var.a(h46.d, true);
                        break;
                    }
                } else {
                    pn4Var.a(h46.a, true);
                    break;
                }
                break;
            default:
                a56 a56Var = ((bl8) obj).B1;
                if (a56Var != null) {
                    a56Var.D0();
                    break;
                }
                break;
        }
    }
}
