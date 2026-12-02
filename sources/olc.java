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
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
import org.webrtc.EglBase;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class olc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ olc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        qob qobVar = (qob) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (qobVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) qobVar.c) != null) {
                wakeLock.release();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        float[] fArr;
        byte b = 2;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 1:
                yoc yocVar = (yoc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                yocVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                wpc wpcVar = yocVar.w;
                if (wpcVar != null) {
                    wpcVar.d();
                    yocVar.w = null;
                }
                vrc vrcVar = yocVar.s;
                urc urcVar = vrcVar.d;
                urcVar.a = null;
                int[] iArr = urcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    urcVar.b = null;
                }
                vrcVar.e = null;
                yocVar.J.release();
                if (yocVar.r != null) {
                    yocVar.c("eglBase detach and release.");
                    yocVar.r.detachCurrent();
                    yocVar.r.release();
                    yocVar.r = null;
                }
                yocVar.e.clear();
                countDownLatch.countDown();
                return;
            case 2:
                yoc yocVar2 = (yoc) this.b;
                Looper looper = (Looper) this.c;
                yocVar2.c("Quitting render thread.");
                looper.quit();
                return;
            case 3:
                yoc yocVar3 = (yoc) this.b;
                t25 t25Var = (t25) this.c;
                vrc vrcVar2 = yocVar3.s;
                wpc wpcVar2 = yocVar3.w;
                if (!zo8.A(wpcVar2) || wpcVar2.g == null || (fArr = wpcVar2.k) == null) {
                    return;
                }
                double asin = Math.asin(fArr[2]);
                if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                    float[] fArr2 = wpcVar2.k;
                    float f = fArr2[1];
                    float f2 = fArr2[0];
                }
                float f3 = wpcVar2.i[0];
                float f4 = wpcVar2.l;
                int i = (int) (f3 / f4);
                int i2 = (int) (wpcVar2.j[0] / f4);
                GLES20.glBindFramebuffer(36160, wpcVar2.g[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, wpcVar2.f[0], 0);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i * i2) << 2);
                GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                kd5 kd5Var = (kd5) t25Var.b;
                if (createBitmap == null || createBitmap.getPixel(0, 0) == 0) {
                    return;
                }
                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / or7.J2));
                gl.d3(new nh4(kd5Var, createBitmap, (byte) 23));
                return;
            case 4:
                vpc vpcVar = (vpc) this.b;
                vpcVar.V.a(new dpc(vpcVar, (VoIPService) this.c, b2), true);
                return;
            case 5:
                vpc vpcVar2 = (vpc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                mqc.T = false;
                mqc.b();
                ViewPropertyAnimator duration = vpcVar2.L.animate().setDuration(150L);
                q53 q53Var = q53.f;
                duration.setInterpolator(q53Var).start();
                vpcVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(q53Var).start();
                vpcVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                vpcVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                vpcVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(q53Var).start();
                valueAnimator.addListener(new kpc(vpcVar2, b));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(q53Var);
                valueAnimator.start();
                return;
            case 6:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 7:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 8:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((dt1) this.c);
                return;
            case 9:
                btc btcVar = (btc) this.b;
                tsc tscVar = (tsc) this.c;
                if (btcVar.c == 0 && btcVar.L == tscVar && tscVar.R) {
                    tscVar.R = false;
                    tscVar.f0 = -1;
                    tscVar.invalidate();
                    return;
                }
                return;
            case 10:
                btc btcVar2 = (btc) this.b;
                l7 l7Var = (l7) this.c;
                if (btcVar2.Y == l7Var) {
                    gl.F3(l7Var);
                    return;
                }
                return;
            case 11:
                btc btcVar3 = (btc) this.b;
                String str = (String) this.c;
                btcVar3.k0 = false;
                if (btcVar3.c == 0) {
                    tsc tscVar2 = btcVar3.L;
                    if (tscVar2 != null) {
                        tscVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str == null || str.trim().isEmpty()) {
                    Log.d("VoiceLive", "field: style failed");
                    tsc tscVar3 = btcVar3.L;
                    if (tscVar3 != null) {
                        tscVar3.setBusy(false);
                        return;
                    }
                    return;
                }
                btcVar3.g0 = str.trim();
                btcVar3.h0 = btcVar3.b().size();
                tsc tscVar4 = btcVar3.L;
                if (tscVar4 != null) {
                    tscVar4.setRevertShown(true);
                    btcVar3.L.setRebuildNext(true);
                }
                btcVar3.q();
                tsc tscVar5 = btcVar3.L;
                if (tscVar5 != null) {
                    tscVar5.setRebuildNext(false);
                    btcVar3.L.setBusy(false);
                    return;
                }
                return;
            case 12:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 13:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((ohc) this.c);
                return;
            case 14:
                ztc ztcVar = (ztc) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                qob qobVar = (qob) ztcVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new olc(qobVar, atomicBoolean, (byte) 15), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 15:
                a();
                return;
            case 16:
                ohc ohcVar = (ohc) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                ohcVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 17:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(ue6.M0(2131748522, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new de6(gl.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            case 18:
                ((bj5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
            case 19:
                wo7[] wo7VarArr = (wo7[]) this.b;
                wo7VarArr[0].setOnDismissListener(new te8((TLRPC.User) this.c, (byte) 17));
                wo7VarArr[0].dismiss();
                return;
            case 20:
                ((qx0) this.b).a((Canvas) this.c);
                return;
            case 21:
                ((mwc) this.b).e((Canvas) this.c);
                return;
            case 22:
                ((mwc) this.b).f((Canvas) this.c);
                return;
            case 23:
                ((ViewGroup) this.c).removeView(((xwc) this.b).h);
                return;
            case 24:
                zwc zwcVar = (zwc) this.b;
                bxc bxcVar = (bxc) this.c;
                zwcVar.getClass();
                try {
                    EGLDisplay eGLDisplay = zwcVar.i;
                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                        EGLSurface eGLSurface = zwcVar.k;
                        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, zwcVar.j);
                        EGLSurface eGLSurface2 = bxcVar.h;
                        if (eGLSurface2 != EGL14.EGL_NO_SURFACE) {
                            EGL14.eglDestroySurface(zwcVar.i, eGLSurface2);
                        }
                        bxcVar.h = EGL14.EGL_NO_SURFACE;
                        if (zwcVar.f.length == 0) {
                            zwcVar.b();
                        }
                    }
                    return;
                } finally {
                    bxcVar.b.release();
                }
            case 25:
                ((vhc) this.b).a((TL_wallet.walletTransaction) this.c);
                return;
            case 26:
                iyc iycVar = (iyc) this.b;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                if (iycVar.b1 || userFull == null) {
                    return;
                }
                iycVar.D1 = SystemClock.elapsedRealtime();
                TL_wallet.card cardVar = userFull.wallet_card;
                if (cardVar == null) {
                    cardVar = new TL_wallet.card();
                }
                iycVar.d(cardVar);
                return;
            case 27:
                myc mycVar = (myc) this.b;
                e eVar = (e) this.c;
                if (eVar instanceof dwc) {
                    mycVar.getClass();
                    if (p31.a(eVar)) {
                        p31.b0(eVar).I(R.raw.contact_check, ue6.M0(2131742726, null), ue6.M0(2131742725, null)).j();
                    }
                }
                mycVar.finishFragment();
                return;
            case 28:
                syc sycVar = (syc) this.b;
                i65 i65Var = (i65) this.c;
                sycVar.getClass();
                i65Var.C();
                sycVar.a.g3.O(true);
                return;
            default:
                syc sycVar2 = (syc) this.b;
                c cVar = (c) this.c;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sycVar2.getResourceProvider(), sycVar2.getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131742769, null);
                alertDialog$Builder.a.U = ue6.M0(2131742771, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131742774, null), new u1a(sycVar2, cVar, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
        }
    }
}
