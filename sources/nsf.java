// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class nsf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nsf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float[] fArr;
        PowerManager.WakeLock wakeLock;
        byte b = 2;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                qsf qsfVar = (qsf) this.b;
                ix4 ix4Var = (ix4) this.c;
                lvf lvfVar = qsfVar.s;
                mtf mtfVar = qsfVar.w;
                if (!qm8.B(mtfVar) || mtfVar.g == null || (fArr = mtfVar.k) == null) {
                    return;
                }
                double asin = Math.asin(fArr[2]);
                if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                    float[] fArr2 = mtfVar.k;
                    float f = fArr2[1];
                    float f2 = fArr2[0];
                }
                float f3 = mtfVar.i[0];
                float f4 = mtfVar.l;
                int i = (int) (f3 / f4);
                int i2 = (int) (mtfVar.j[0] / f4);
                GLES20.glBindFramebuffer(36160, mtfVar.g[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, mtfVar.f[0], 0);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                uc5 uc5Var = (uc5) ix4Var.b;
                if (createBitmap == null || createBitmap.getPixel(0, 0) == 0) {
                    return;
                }
                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / jq7.J2));
                pm.h3(new f65(uc5Var, createBitmap, (byte) 6));
                return;
            case 1:
                ktf ktfVar = (ktf) this.b;
                ktfVar.Y.a(new vsf(ktfVar, (VoIPService) this.c, b2), true);
                return;
            case 2:
                ktf ktfVar2 = (ktf) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                buf.W = false;
                buf.b();
                ViewPropertyAnimator duration = ktfVar2.O.animate().setDuration(150L);
                q33 q33Var = q33.f;
                duration.setInterpolator(q33Var).start();
                ktfVar2.L.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33Var).start();
                ktfVar2.M.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33Var).start();
                ktfVar2.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33Var).start();
                ktfVar2.b0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33Var).start();
                ktfVar2.m0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q33Var).start();
                ktfVar2.k0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q33Var).start();
                ktfVar2.l0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q33Var).start();
                ktfVar2.P0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q33Var).start();
                valueAnimator.addListener(new ctf(ktfVar2, b));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(q33Var);
                valueAnimator.start();
                return;
            case 3:
                ((VoIPService) this.b).lambda$startScreenCapture$61((k8d) this.c);
                return;
            case 4:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((ms1) this.c);
                return;
            case 5:
                ((VoIPService) this.b).lambda$startGroupCall$24((m4d) this.c);
                return;
            case 6:
                twf twfVar = (twf) this.b;
                String str = (String) this.c;
                twfVar.q0 = false;
                if (twfVar.c == 0) {
                    jwf jwfVar = twfVar.R;
                    if (jwfVar != null) {
                        jwfVar.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str == null || str.trim().isEmpty()) {
                    xc4.b("VoiceLive: field: style failed");
                    jwf jwfVar2 = twfVar.R;
                    if (jwfVar2 != null) {
                        jwfVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                twfVar.m0 = str.trim();
                twfVar.n0 = twfVar.a().size();
                jwf jwfVar3 = twfVar.R;
                if (jwfVar3 != null) {
                    jwfVar3.setRevertShown(true);
                    twfVar.R.setRebuildNext(true);
                }
                twfVar.r();
                jwf jwfVar4 = twfVar.R;
                if (jwfVar4 != null) {
                    jwfVar4.setRebuildNext(false);
                    twfVar.R.setBusy(false);
                    return;
                }
                return;
            case 7:
                twf twfVar2 = (twf) this.b;
                jwf jwfVar5 = (jwf) this.c;
                if (twfVar2.c == 0 && twfVar2.R == jwfVar5 && jwfVar5.T) {
                    jwfVar5.T = false;
                    jwfVar5.h0 = -1;
                    jwfVar5.invalidate();
                    return;
                }
                return;
            case 8:
                twf twfVar3 = (twf) this.b;
                n7 n7Var = (n7) this.c;
                if (twfVar3.e0 == n7Var) {
                    pm.J3(n7Var);
                    return;
                }
                return;
            case 9:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 10:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((qjf) this.c);
                return;
            case 11:
                rxf rxfVar = (rxf) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                u38 u38Var = (u38) rxfVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new nsf(u38Var, atomicBoolean, (byte) 12), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 12:
                u38 u38Var2 = (u38) this.b;
                AtomicBoolean atomicBoolean2 = (AtomicBoolean) this.c;
                synchronized (u38Var2) {
                    if (atomicBoolean2.get() && (wakeLock = (PowerManager.WakeLock) u38Var2.c) != null) {
                        wakeLock.release();
                    }
                }
                return;
            case 13:
                qjf qjfVar = (qjf) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                qjfVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 14:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(md6.M0(2131748415, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new hc6(pm.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 15:
                ((rh5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 16:
                szf szfVar = (szf) this.b;
                bvd bvdVar = (bvd) this.c;
                j3g j3gVar = new j3g();
                j3gVar.v0(bvdVar);
                szfVar.presentFragment(j3gVar);
                return;
            case 17:
                qm7[] qm7VarArr = (qm7[]) this.b;
                qm7VarArr[0].setOnDismissListener(new vc8((hcd) this.c, (byte) 20));
                qm7VarArr[0].dismiss();
                return;
            case 18:
                qm7[] qm7VarArr2 = (qm7[]) this.b;
                qm7VarArr2[0].setOnDismissListener(new vc8((w8d) this.c, (byte) 18));
                qm7VarArr2[0].dismiss();
                return;
            case 19:
                qm7[] qm7VarArr3 = (qm7[]) this.b;
                qm7VarArr3[0].setOnDismissListener(new vc8((jcd) this.c, (byte) 19));
                qm7VarArr3[0].dismiss();
                return;
            case 20:
                ((fy0) this.b).a((Canvas) this.c);
                return;
            case 21:
                ((b0g) this.b).e((Canvas) this.c);
                return;
            case 22:
                ((b0g) this.b).f((Canvas) this.c);
                return;
            case 23:
                ((ViewGroup) this.c).removeView(((m0g) this.b).h);
                return;
            case 24:
                o0g o0gVar = (o0g) this.b;
                q0g q0gVar = (q0g) this.c;
                o0gVar.getClass();
                try {
                    EGLDisplay eGLDisplay = o0gVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = o0gVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, o0gVar.j);
                        EGLSurface eGLSurface2 = q0gVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(o0gVar.i, eGLSurface2);
                        }
                        q0gVar.h = EGL14.EGL_NO_SURFACE;
                        if (o0gVar.f.length == 0) {
                            o0gVar.b();
                        }
                    }
                    return;
                } finally {
                    q0gVar.b.release();
                }
            case 25:
                ((xjf) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 26:
                u1g u1gVar = (u1g) this.b;
                x8d x8dVar = (x8d) this.c;
                if (u1gVar.e1 || x8dVar == null) {
                    return;
                }
                u1gVar.G1 = SystemClock.elapsedRealtime();
                tud tudVar = x8dVar.wallet_card;
                if (tudVar == null) {
                    tudVar = new vud();
                }
                u1gVar.d(tudVar);
                return;
            case 27:
                y1g y1gVar = (y1g) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof szf) {
                    y1gVar.getClass();
                    if (d41.a(eVar)) {
                        d41.b0(eVar).I(R.raw.contact_check, md6.M0(2131742432, null), md6.M0(2131742431, null)).j();
                    }
                }
                y1gVar.finishFragment();
                return;
            case 28:
                f2g f2gVar = (f2g) this.b;
                p65 p65Var = (p65) this.c;
                f2gVar.getClass();
                p65Var.C();
                f2gVar.a.j3.O(true);
                return;
            default:
                f2g f2gVar2 = (f2g) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f2gVar2.getResourceProvider(), f2gVar2.getParentActivity());
                alertDialog$Builder.a.V = md6.M0(2131742475, null);
                alertDialog$Builder.a.X = md6.M0(2131742477, null);
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.j(md6.M0(2131742480, null), new ttf(f2gVar2, cVar, (byte) 3));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
        }
    }
}
