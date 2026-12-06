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
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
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
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bnc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bnc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        PowerManager.WakeLock wakeLock;
        cxa cxaVar = (cxa) this.b;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        synchronized (cxaVar) {
            if (atomicBoolean.get() && (wakeLock = (PowerManager.WakeLock) cxaVar.c) != null) {
                wakeLock.release();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        jfb jfbVar;
        uo3 uo3Var;
        int i;
        float[] fArr;
        byte b = 2;
        byte b2 = 25;
        ArrayList arrayList = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                inc incVar = (inc) this.b;
                j84 j84Var = (j84) this.c;
                Throwable cause = j84Var.getCause();
                if ((cause instanceof dr6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    if4.g(j84Var, true);
                    if4.d("av1 codec failed, we think this codec is not supported");
                    qh7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = inc.n0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList2 = incVar.O;
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (i2 < arrayList2.size()) {
                            fnc fncVar = (fnc) arrayList2.get(i2);
                            int i3 = 0;
                            while (true) {
                                ArrayList arrayList3 = fncVar.d;
                                if (i3 < arrayList3.size()) {
                                    hnc hncVar = (hnc) arrayList3.get(i3);
                                    if (!TextUtils.isEmpty(hncVar.m) && !inc.C0(hncVar.m)) {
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
                    incVar.O = arrayList;
                    if (arrayList != null) {
                        incVar.j0(arrayList, incVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = incVar.n;
                if (textureView == null || ((incVar.F || !(cause instanceof fr6)) && !(cause instanceof nnb))) {
                    incVar.K.onError(incVar, j84Var);
                    return;
                }
                incVar.F = true;
                if (incVar.d != null) {
                    ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                    if (viewGroup != null) {
                        int indexOfChild = viewGroup.indexOfChild(incVar.n);
                        viewGroup.removeView(incVar.n);
                        viewGroup.addView(incVar.n, indexOfChild);
                    }
                    br3 br3Var = incVar.b;
                    if (br3Var != null) {
                        br3Var.postRunnable(new wub(incVar, (byte) 27));
                        return;
                    }
                    x84 x84Var = incVar.d;
                    TextureView textureView2 = incVar.n;
                    x84Var.y1();
                    if (textureView2 != null && textureView2 == x84Var.X) {
                        x84Var.y1();
                        x84Var.i1();
                        x84Var.q1(null);
                        x84Var.f1(0, 0);
                    }
                    incVar.d.s1(incVar.n);
                    ArrayList arrayList4 = incVar.O;
                    if (arrayList4 != null) {
                        incVar.j0(arrayList4, incVar.P);
                    } else {
                        boolean z = incVar.W;
                        Uri uri = incVar.S;
                        String str = incVar.U;
                        if (z) {
                            incVar.k0(uri, str, incVar.T, incVar.V);
                        } else {
                            incVar.i0(uri, str);
                        }
                    }
                    incVar.g0();
                    return;
                }
                return;
            case 1:
                ((inc) ((lt9) this.b).f).L.s(true, (float[]) this.c);
                return;
            case 2:
                jnc jncVar = (jnc) this.b;
                if (jncVar.b == ((jfb[]) this.c)[0]) {
                    if (qh7.e1().getBoolean("asr_video_captions", false) && (uo3Var = (jfbVar = jncVar.b).f) != null && (DictationAsr.F((so3) uo3Var.b) || DictationAsr.B((so3) jfbVar.f.b))) {
                        jncVar.b();
                    }
                    jncVar.a.a();
                    return;
                }
                return;
            case 3:
                jnc jncVar2 = (jnc) this.b;
                if (jncVar2.b == ((jfb) this.c) && jncVar2.d) {
                    jncVar2.d();
                    return;
                }
                return;
            case 4:
                bec becVar = (bec) this.b;
                km2 km2Var = (km2) this.c;
                tnc tncVar = (tnc) becVar.c;
                String str2 = dkc.a;
                ((s84) tncVar).a.G.I(km2Var);
                return;
            case 5:
                bec becVar2 = (bec) this.b;
                foc focVar = (foc) this.c;
                tnc tncVar2 = (tnc) becVar2.c;
                String str3 = dkc.a;
                x84 x84Var2 = ((s84) tncVar2).a;
                x84Var2.k0 = focVar;
                x84Var2.m.e(25, new gc3(focVar));
                return;
            case 6:
                bec becVar3 = (bec) this.b;
                Exception exc = (Exception) this.c;
                tnc tncVar3 = (tnc) becVar3.c;
                String str4 = dkc.a;
                ic3 ic3Var = ((s84) tncVar3).a.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 1030, new iw2(U, exc, (byte) 18));
                return;
            case 7:
                bec becVar4 = (bec) this.b;
                String str5 = (String) this.c;
                tnc tncVar4 = (tnc) becVar4.c;
                String str6 = dkc.a;
                ic3 ic3Var2 = ((s84) tncVar4).a.s;
                ik U2 = ic3Var2.U();
                ic3Var2.V(U2, 1019, new iw2(U2, str5, (byte) 25));
                return;
            case 8:
                xnc xncVar = (xnc) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                df4.H(xncVar.s);
                ul.e3(new bnc(xncVar, df4.K(document), (byte) 9));
                return;
            case 9:
                xnc xncVar2 = (xnc) this.b;
                xncVar2.e = (File) this.c;
                xncVar2.a();
                return;
            case 10:
                boc bocVar = (boc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (bocVar.x != null) {
                        Bitmap bitmap2 = bocVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        bocVar.w = bocVar.x;
                    }
                    bocVar.x = bitmap;
                    Bitmap bitmap3 = bocVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    bocVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(bocVar.M);
                    bocVar.K.setShader(bocVar.H);
                    bocVar.invalidate();
                    int M = ul.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = bocVar.getLayoutParams();
                    if (bocVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        bocVar.setVisibility(0);
                        bocVar.requestLayout();
                    }
                }
                bocVar.f = null;
                return;
            case 11:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 12:
                qrc qrcVar = (qrc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                qrcVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                nsc nscVar = qrcVar.w;
                if (nscVar != null) {
                    nscVar.d();
                    qrcVar.w = null;
                }
                muc mucVar = qrcVar.s;
                luc lucVar = mucVar.d;
                lucVar.a = null;
                int[] iArr = lucVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    lucVar.b = null;
                }
                mucVar.e = null;
                qrcVar.J.release();
                if (qrcVar.r != null) {
                    qrcVar.c("eglBase detach and release.");
                    qrcVar.r.detachCurrent();
                    qrcVar.r.release();
                    qrcVar.r = null;
                }
                qrcVar.e.clear();
                countDownLatch.countDown();
                return;
            case 13:
                qrc qrcVar2 = (qrc) this.b;
                Looper looper = (Looper) this.c;
                qrcVar2.c("Quitting render thread.");
                looper.quit();
                return;
            case 14:
                qrc qrcVar3 = (qrc) this.b;
                d45 d45Var = (d45) this.c;
                muc mucVar2 = qrcVar3.s;
                nsc nscVar2 = qrcVar3.w;
                if (!er8.A(nscVar2) || nscVar2.g == null || (fArr = nscVar2.k) == null) {
                    return;
                }
                double asin = Math.asin(fArr[2]);
                if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                    float[] fArr2 = nscVar2.k;
                    float f = fArr2[1];
                    float f2 = fArr2[0];
                }
                float f3 = nscVar2.i[0];
                float f4 = nscVar2.l;
                int i4 = (int) (f3 / f4);
                int i5 = (int) (nscVar2.j[0] / f4);
                GLES20.glBindFramebuffer(36160, nscVar2.g[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, nscVar2.f[0], 0);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i5) << 2);
                GLES20.glReadPixels(0, 0, i4, i5, 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                te5 te5Var = (te5) d45Var.b;
                if (createBitmap == null || createBitmap.getPixel(0, 0) == 0) {
                    return;
                }
                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / yt7.J2));
                ul.e3(new zh4(te5Var, createBitmap, b2));
                return;
            case 15:
                msc mscVar = (msc) this.b;
                mscVar.V.a(new vrc(mscVar, (VoIPService) this.c, b3), true);
                return;
            case 16:
                msc mscVar2 = (msc) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                dtc.T = false;
                dtc.b();
                ViewPropertyAnimator duration = mscVar2.L.animate().setDuration(150L);
                n63 n63Var = n63.f;
                duration.setInterpolator(n63Var).start();
                mscVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(n63Var).start();
                mscVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(n63Var).start();
                mscVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(n63Var).start();
                mscVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(n63Var).start();
                mscVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(n63Var).start();
                mscVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(n63Var).start();
                mscVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(n63Var).start();
                mscVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(n63Var).start();
                valueAnimator.addListener(new csc(mscVar2, b));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(n63Var);
                valueAnimator.start();
                return;
            case 17:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 18:
                ((VoIPService) this.b).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.c);
                return;
            case 19:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((vt1) this.c);
                return;
            case 20:
                svc svcVar = (svc) this.b;
                kvc kvcVar = (kvc) this.c;
                if (svcVar.c == 0 && svcVar.L == kvcVar && kvcVar.R) {
                    kvcVar.R = false;
                    kvcVar.f0 = -1;
                    kvcVar.invalidate();
                    return;
                }
                return;
            case 21:
                svc svcVar2 = (svc) this.b;
                n7 n7Var = (n7) this.c;
                if (svcVar2.Y == n7Var) {
                    ul.G3(n7Var);
                    return;
                }
                return;
            case 22:
                svc svcVar3 = (svc) this.b;
                String str7 = (String) this.c;
                svcVar3.k0 = false;
                if (svcVar3.c == 0) {
                    kvc kvcVar2 = svcVar3.L;
                    if (kvcVar2 != null) {
                        kvcVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str7 == null || str7.trim().isEmpty()) {
                    if4.b("VoiceLive: field: style failed");
                    kvc kvcVar3 = svcVar3.L;
                    if (kvcVar3 != null) {
                        kvcVar3.setBusy(false);
                        return;
                    }
                    return;
                }
                svcVar3.g0 = str7.trim();
                svcVar3.h0 = svcVar3.b().size();
                kvc kvcVar4 = svcVar3.L;
                if (kvcVar4 != null) {
                    kvcVar4.setRevertShown(true);
                    svcVar3.L.setRebuildNext(true);
                }
                svcVar3.p();
                kvc kvcVar5 = svcVar3.L;
                if (kvcVar5 != null) {
                    kvcVar5.setRebuildNext(false);
                    svcVar3.L.setBusy(false);
                    return;
                }
                return;
            case 23:
                ((AudioManager) this.b).setCommunicationDevice((AudioDeviceInfo) this.c);
                return;
            case 24:
                ((VoipAudioManager) this.b).lambda$isBluetoothAndSpeakerOnAsync$4((fkc) this.c);
                return;
            case 25:
                qwc qwcVar = (qwc) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                cxa cxaVar = (cxa) qwcVar.c;
                if (atomicBoolean.get()) {
                    new Thread(new bnc(cxaVar, atomicBoolean, (byte) 26), "ExoPlayer:WakeLockManager").start();
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                fkc fkcVar = (fkc) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
                fkcVar.a(wallettransaction.comment, Boolean.valueOf(wallettransaction.comment_encrypted));
                return;
            case 28:
                TextView[] textViewArr = (TextView[]) this.b;
                SpannableString[] spannableStringArr = (SpannableString[]) this.c;
                if (textViewArr[0] != null) {
                    if (spannableStringArr[0] == null) {
                        SpannableString spannableString = new SpannableString(fg6.M0(2131748523, null));
                        spannableStringArr[0] = spannableString;
                        spannableString.setSpan(new of6(ul.M(150.0f), textViewArr[0]), 0, spannableStringArr[0].length(), 33);
                    }
                    textViewArr[0].setText(spannableStringArr[0]);
                    return;
                }
                return;
            default:
                ((lk5) this.b).a(((TL_wallet.walletTransaction[]) this.c)[0]);
                return;
        }
    }
}
