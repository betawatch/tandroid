// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Dictation.DictationAsr;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gyc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        hsa hsaVar = (hsa) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (hsaVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) hsaVar.c) != null) {
                wakeLock.release();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ppb ppbVar;
        re3 re3Var;
        int i;
        float[] fArr;
        byte b = 2;
        ArrayList arrayList = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((VideoFileRenderer) this.b).lambda$release$2((CountDownLatch) this.c);
                return;
            case 1:
                pyc pycVar = (pyc) this.b;
                oyc oycVar = (oyc) this.c;
                pycVar.getClass();
                try {
                    oycVar.run();
                    return;
                } catch (Exception e) {
                    pycVar.b(e);
                    return;
                }
            case 2:
                b0d b0dVar = (b0d) this.b;
                dc4 dc4Var = (dc4) this.c;
                Throwable cause = dc4Var.getCause();
                if ((cause instanceof cz6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    pj4.g(dc4Var, true);
                    pj4.d("av1 codec failed, we think this codec is not supported");
                    ep7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = b0d.t0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList2 = b0dVar.R;
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (i2 < arrayList2.size()) {
                            yzc yzcVar = (yzc) arrayList2.get(i2);
                            int i3 = 0;
                            while (true) {
                                ArrayList arrayList3 = yzcVar.d;
                                if (i3 < arrayList3.size()) {
                                    a0d a0dVar = (a0d) arrayList3.get(i3);
                                    if (!TextUtils.isEmpty(a0dVar.m) && !b0d.D0(a0dVar.m)) {
                                        arrayList3.remove(i3);
                                        i3--;
                                    }
                                    i3++;
                                } else {
                                    if (arrayList3.isEmpty()) {
                                        arrayList2.remove(i2);
                                        i2--;
                                    }
                                    i2++;
                                }
                            }
                        }
                        arrayList = arrayList2;
                    }
                    b0dVar.R = arrayList;
                    if (arrayList != null) {
                        b0dVar.j0(arrayList, b0dVar.S);
                        return;
                    }
                    return;
                }
                TextureView textureView = b0dVar.n;
                if (textureView == null || ((b0dVar.I || !(cause instanceof ez6)) && !(cause instanceof eyb))) {
                    b0dVar.N.onError(b0dVar, dc4Var);
                    return;
                }
                b0dVar.I = true;
                if (b0dVar.d != null) {
                    ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                    if (viewGroup != null) {
                        int indexOfChild = viewGroup.indexOfChild(b0dVar.n);
                        viewGroup.removeView(b0dVar.n);
                        viewGroup.addView(b0dVar.n, indexOfChild);
                    }
                    ju3 ju3Var = b0dVar.b;
                    if (ju3Var != null) {
                        ju3Var.postRunnable(new noc(b0dVar, (byte) 16));
                        return;
                    }
                    b0dVar.d.T0(b0dVar.n);
                    b0dVar.d.v1(b0dVar.n);
                    ArrayList arrayList4 = b0dVar.R;
                    if (arrayList4 != null) {
                        b0dVar.j0(arrayList4, b0dVar.S);
                    } else {
                        boolean z = b0dVar.Z;
                        Uri uri = b0dVar.V;
                        String str = b0dVar.X;
                        if (z) {
                            b0dVar.k0(uri, str, b0dVar.W, b0dVar.Y);
                        } else {
                            b0dVar.i0(uri, str);
                        }
                    }
                    b0dVar.g0();
                    return;
                }
                return;
            case 3:
                ((b0d) ((h2a) this.b).f).O.B(true, (float[]) this.c);
                return;
            case 4:
                d0d d0dVar = (d0d) this.b;
                if (d0dVar.b == ((ppb[]) this.c)[0]) {
                    if (ep7.e1().getBoolean("asr_video_captions", false) && (re3Var = (ppbVar = d0dVar.b).f) != null && (DictationAsr.I((yr3) re3Var.b) || DictationAsr.D((yr3) ppbVar.f.b))) {
                        d0dVar.c();
                    }
                    d0dVar.a.a();
                    return;
                }
                return;
            case 5:
                d0d d0dVar2 = (d0d) this.b;
                if (d0dVar2.b == ((ppb) this.c) && d0dVar2.d) {
                    d0dVar2.e();
                    return;
                }
                return;
            case 6:
                iga igaVar = (iga) this.b;
                eo2 eo2Var = (eo2) this.c;
                n0d n0dVar = (n0d) igaVar.c;
                String str2 = ovc.a;
                ((pc4) n0dVar).a.G.J(eo2Var);
                return;
            case 7:
                iga igaVar2 = (iga) this.b;
                b1d b1dVar = (b1d) this.c;
                n0d n0dVar2 = (n0d) igaVar2.c;
                String str3 = ovc.a;
                vc4 vc4Var = ((pc4) n0dVar2).a;
                vc4Var.k0 = b1dVar;
                vc4Var.m.e(25, new he3(b1dVar));
                return;
            case 8:
                iga igaVar3 = (iga) this.b;
                Exception exc = (Exception) this.c;
                n0d n0dVar3 = (n0d) igaVar3.c;
                String str4 = ovc.a;
                je3 je3Var = ((pc4) n0dVar3).a.s;
                pk U = je3Var.U();
                je3Var.V(U, 1030, new dr2(U, exc, (byte) 22));
                return;
            case 9:
                iga igaVar4 = (iga) this.b;
                String str5 = (String) this.c;
                n0d n0dVar4 = (n0d) igaVar4.c;
                String str6 = ovc.a;
                je3 je3Var2 = ((pc4) n0dVar4).a.s;
                pk U2 = je3Var2.U();
                je3Var2.V(U2, 1019, new dr2(U2, str5, (byte) 29));
                return;
            case 10:
                s0d s0dVar = (s0d) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                kj4.H(s0dVar.s);
                cm.f3(new gyc(s0dVar, kj4.K(document), (byte) 11));
                return;
            case 11:
                s0d s0dVar2 = (s0d) this.b;
                s0dVar2.e = (File) this.c;
                s0dVar2.a();
                return;
            case 12:
                w0d w0dVar = (w0d) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (w0dVar.x != null) {
                        Bitmap bitmap2 = w0dVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        w0dVar.w = w0dVar.x;
                    }
                    w0dVar.x = bitmap;
                    Bitmap bitmap3 = w0dVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    w0dVar.K = bitmapShader;
                    bitmapShader.setLocalMatrix(w0dVar.P);
                    w0dVar.N.setShader(w0dVar.K);
                    w0dVar.invalidate();
                    int M = cm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = w0dVar.getLayoutParams();
                    if (w0dVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        w0dVar.setVisibility(0);
                        w0dVar.requestLayout();
                    }
                }
                w0dVar.f = null;
                return;
            case 13:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 14:
                m4d m4dVar = (m4d) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                m4dVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                k5d k5dVar = m4dVar.w;
                if (k5dVar != null) {
                    k5dVar.d();
                    m4dVar.w = null;
                }
                k7d k7dVar = m4dVar.s;
                j7d j7dVar = k7dVar.d;
                j7dVar.a = null;
                int[] iArr = j7dVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    j7dVar.b = null;
                }
                k7dVar.e = null;
                m4dVar.M.release();
                if (m4dVar.r != null) {
                    m4dVar.c("eglBase detach and release.");
                    m4dVar.r.detachCurrent();
                    m4dVar.r.release();
                    m4dVar.r = null;
                }
                m4dVar.e.clear();
                countDownLatch.countDown();
                return;
            case 15:
                m4d m4dVar2 = (m4d) this.b;
                Looper looper = (Looper) this.c;
                m4dVar2.c("Quitting render thread.");
                looper.quit();
                return;
            case 16:
                m4d m4dVar3 = (m4d) this.b;
                qa5 qa5Var = (qa5) this.c;
                k7d k7dVar2 = m4dVar3.s;
                k5d k5dVar2 = m4dVar3.w;
                if (!wz8.B(k5dVar2) || k5dVar2.g == null || (fArr = k5dVar2.k) == null) {
                    return;
                }
                double asin = Math.asin(fArr[2]);
                if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                    float[] fArr2 = k5dVar2.k;
                    float f = fArr2[1];
                    float f2 = fArr2[0];
                }
                float f3 = k5dVar2.i[0];
                float f4 = k5dVar2.l;
                int i4 = (int) (f3 / f4);
                int i5 = (int) (k5dVar2.j[0] / f4);
                GLES20.glBindFramebuffer(36160, k5dVar2.g[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, k5dVar2.f[0], 0);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i5) << 2);
                GLES20.glReadPixels(0, 0, i4, i5, 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                rl5 rl5Var = (rl5) qa5Var.b;
                if (createBitmap == null || createBitmap.getPixel(0, 0) == 0) {
                    return;
                }
                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / v18.J2));
                cm.f3(new dg5(rl5Var, createBitmap, (byte) 4));
                return;
            case 17:
                i5d i5dVar = (i5d) this.b;
                i5dVar.Y.a(new r4d(i5dVar, (VoIPService) this.c, b2), true);
                return;
            case 18:
                i5d i5dVar2 = (i5d) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                a6d.W = false;
                a6d.b();
                ViewPropertyAnimator duration = i5dVar2.O.animate().setDuration(150L);
                i83 i83Var = i83.f;
                duration.setInterpolator(i83Var).start();
                i5dVar2.L.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83Var).start();
                i5dVar2.M.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83Var).start();
                i5dVar2.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83Var).start();
                i5dVar2.b0.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83Var).start();
                i5dVar2.m0.animate().alpha(1.0f).setDuration(150L).setInterpolator(i83Var).start();
                i5dVar2.k0.animate().alpha(1.0f).setDuration(350L).setInterpolator(i83Var).start();
                i5dVar2.l0.animate().alpha(1.0f).setDuration(350L).setInterpolator(i83Var).start();
                i5dVar2.P0.animate().alpha(1.0f).setDuration(350L).setInterpolator(i83Var).start();
                valueAnimator.addListener(new y4d(i5dVar2, b));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(i83Var);
                valueAnimator.start();
                return;
            case 19:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 20:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 21:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((ou1) this.c);
                return;
            case 22:
                s8d s8dVar = (s8d) this.b;
                String str7 = (String) this.c;
                s8dVar.q0 = false;
                if (s8dVar.c == 0) {
                    j8d j8dVar = s8dVar.R;
                    if (j8dVar != null) {
                        j8dVar.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str7 == null || str7.trim().isEmpty()) {
                    pj4.b("VoiceLive: field: style failed");
                    j8d j8dVar2 = s8dVar.R;
                    if (j8dVar2 != null) {
                        j8dVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                s8dVar.m0 = str7.trim();
                s8dVar.n0 = s8dVar.a().size();
                j8d j8dVar3 = s8dVar.R;
                if (j8dVar3 != null) {
                    j8dVar3.setRevertShown(true);
                    s8dVar.R.setRebuildNext(true);
                }
                s8dVar.r();
                j8d j8dVar4 = s8dVar.R;
                if (j8dVar4 != null) {
                    j8dVar4.setRebuildNext(false);
                    s8dVar.R.setBusy(false);
                    return;
                }
                return;
            case 23:
                s8d s8dVar2 = (s8d) this.b;
                j8d j8dVar5 = (j8d) this.c;
                if (s8dVar2.c == 0 && s8dVar2.R == j8dVar5 && j8dVar5.T) {
                    j8dVar5.T = false;
                    j8dVar5.h0 = -1;
                    j8dVar5.invalidate();
                    return;
                }
                return;
            case 24:
                s8d s8dVar3 = (s8d) this.b;
                n7 n7Var = (n7) this.c;
                if (s8dVar3.e0 == n7Var) {
                    cm.H3(n7Var);
                    return;
                }
                return;
            case 25:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 26:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((rvc) this.c);
                return;
            case 27:
                q9d q9dVar = (q9d) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                hsa hsaVar = (hsa) q9dVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new gyc(hsaVar, atomicBoolean, (byte) 28), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 28:
                a();
                return;
            default:
                rvc rvcVar = (rvc) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                rvcVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
        }
    }
}
