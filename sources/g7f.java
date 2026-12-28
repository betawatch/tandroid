// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Shader;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Looper;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class g7f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g7f(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        float[] fArr;
        byte b = 2;
        ArrayList arrayList = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                h50.w(ki6.a0(null, null, 2131750422, (String) this.b, (String) this.c), f7f.k(), R.raw.contact_check, 36);
                return;
            case 1:
                mja mjaVar = (mja) this.b;
                se6 se6Var = (se6) this.c;
                if (mjaVar.a instanceof h2) {
                    se6Var.cancel(false);
                    return;
                }
                return;
            case 2:
                ((VideoAds) this.b).lambda$showPremium$19((lt8) this.c);
                return;
            case 3:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 4:
                ((VideoAds) this.b).lambda$show$16((d8f) this.c);
                return;
            case 5:
                lk5.V0((Context) this.b, null, (w73) this.c, null);
                return;
            case 6:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 7:
                ((VideoFileRenderer) this.b).lambda$onFrame$0((VideoFrame) this.c);
                return;
            case 8:
                ((VideoFileRenderer) this.b).lambda$release$2((CountDownLatch) this.c);
                return;
            case 9:
                qaf qafVar = (qaf) this.b;
                paf pafVar = (paf) this.c;
                qafVar.getClass();
                try {
                    pafVar.run();
                    return;
                } catch (Exception e) {
                    qafVar.b(e);
                    return;
                }
            case 10:
                ccf ccfVar = (ccf) this.b;
                n94 n94Var = (n94) this.c;
                Throwable cause = n94Var.getCause();
                if ((cause instanceof ht6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    tg4.g(n94Var, true);
                    tg4.d("av1 codec failed, we think this codec is not supported");
                    gj7.g1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = ccf.u0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList2 = ccfVar.S;
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (i2 < arrayList2.size()) {
                            zbf zbfVar = (zbf) arrayList2.get(i2);
                            int i3 = 0;
                            while (true) {
                                ArrayList arrayList3 = zbfVar.d;
                                if (i3 < arrayList3.size()) {
                                    bcf bcfVar = (bcf) arrayList3.get(i3);
                                    if (!TextUtils.isEmpty(bcfVar.m) && !ccf.D0(bcfVar.m)) {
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
                    ccfVar.S = arrayList;
                    if (arrayList != null) {
                        ccfVar.j0(arrayList, ccfVar.T);
                        return;
                    }
                    return;
                }
                TextureView textureView = ccfVar.n;
                if (textureView == null || ((ccfVar.I || !(cause instanceof jt6)) && !(cause instanceof bob))) {
                    ccfVar.N.onError(ccfVar, n94Var);
                    return;
                }
                ccfVar.I = true;
                if (ccfVar.d != null) {
                    ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                    if (viewGroup != null) {
                        int indexOfChild = viewGroup.indexOfChild(ccfVar.n);
                        viewGroup.removeView(ccfVar.n);
                        viewGroup.addView(ccfVar.n, indexOfChild);
                    }
                    js3 js3Var = ccfVar.b;
                    if (js3Var != null) {
                        js3Var.postRunnable(new dwe(ccfVar, (byte) 21));
                        return;
                    }
                    ccfVar.d.T0(ccfVar.n);
                    ccfVar.d.v1(ccfVar.n);
                    ArrayList arrayList4 = ccfVar.S;
                    if (arrayList4 != null) {
                        ccfVar.j0(arrayList4, ccfVar.T);
                    } else {
                        boolean z = ccfVar.a0;
                        Uri uri = ccfVar.W;
                        String str = ccfVar.Y;
                        if (z) {
                            ccfVar.k0(uri, str, ccfVar.X, ccfVar.Z);
                        } else {
                            ccfVar.i0(uri, str);
                        }
                    }
                    ccfVar.g0();
                    return;
                }
                return;
            case 11:
                ((ccf) ((iu9) this.b).f).O.M0(true, (float[]) this.c);
                return;
            case 12:
                ecf ecfVar = (ecf) this.b;
                if (ecfVar.b == ((zfb) this.c) && ecfVar.d) {
                    ecfVar.j();
                    return;
                }
                return;
            case 13:
                cj9 cj9Var = (cj9) this.b;
                jm2 jm2Var = (jm2) this.c;
                pcf pcfVar = (pcf) cj9Var.c;
                String str2 = t7f.a;
                ((y94) pcfVar).a.G.D(jm2Var);
                return;
            case 14:
                cj9 cj9Var2 = (cj9) this.b;
                edf edfVar = (edf) this.c;
                pcf pcfVar2 = (pcf) cj9Var2.c;
                String str3 = t7f.a;
                ea4 ea4Var = ((y94) pcfVar2).a;
                ea4Var.k0 = edfVar;
                ea4Var.m.e(25, new gc3(edfVar));
                return;
            case 15:
                cj9 cj9Var3 = (cj9) this.b;
                Exception exc = (Exception) this.c;
                pcf pcfVar3 = (pcf) cj9Var3.c;
                String str4 = t7f.a;
                ic3 ic3Var = ((y94) pcfVar3).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1030, new jp2(U, exc, (byte) 22));
                return;
            case 16:
                cj9 cj9Var4 = (cj9) this.c;
                String str5 = (String) this.b;
                pcf pcfVar4 = (pcf) cj9Var4.c;
                String str6 = t7f.a;
                ic3 ic3Var2 = ((y94) pcfVar4).a.s;
                al U2 = ic3Var2.U();
                ic3Var2.V(U2, 1019, new jp2(U2, str5, (byte) 29));
                return;
            case 17:
                ucf ucfVar = (ucf) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                og4.I(ucfVar.H);
                nm.h3(new g7f((Object) ucfVar, (Object) og4.L(document), (byte) 18));
                return;
            case 18:
                ucf ucfVar2 = (ucf) this.b;
                ucfVar2.r = (File) this.c;
                ucfVar2.b();
                return;
            case 19:
                ycf ycfVar = (ycf) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (ycfVar.x != null) {
                        Bitmap bitmap2 = ycfVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ycfVar.w = ycfVar.x;
                    }
                    ycfVar.x = bitmap;
                    Bitmap bitmap3 = ycfVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    ycfVar.K = bitmapShader;
                    bitmapShader.setLocalMatrix(ycfVar.P);
                    ycfVar.N.setShader(ycfVar.K);
                    ycfVar.invalidate();
                    int M = nm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = ycfVar.getLayoutParams();
                    if (ycfVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        ycfVar.setVisibility(0);
                        ycfVar.requestLayout();
                    }
                }
                ycfVar.f = null;
                return;
            case 20:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 21:
                qgf qgfVar = (qgf) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                qgfVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                nhf nhfVar = qgfVar.w;
                if (nhfVar != null) {
                    nhfVar.d();
                    qgfVar.w = null;
                }
                pjf pjfVar = qgfVar.s;
                ojf ojfVar = pjfVar.d;
                ojfVar.a = null;
                int[] iArr = ojfVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    ojfVar.b = null;
                }
                pjfVar.e = null;
                qgfVar.M.release();
                if (qgfVar.r != null) {
                    qgfVar.c("eglBase detach and release.");
                    qgfVar.r.detachCurrent();
                    qgfVar.r.release();
                    qgfVar.r = null;
                }
                qgfVar.e.clear();
                countDownLatch.countDown();
                return;
            case 22:
                qgf qgfVar2 = (qgf) this.b;
                Looper looper = (Looper) this.c;
                qgfVar2.c("Quitting render thread.");
                looper.quit();
                return;
            case 23:
                qgf qgfVar3 = (qgf) this.b;
                s15 s15Var = (s15) this.c;
                pjf pjfVar2 = qgfVar3.s;
                nhf nhfVar2 = qgfVar3.w;
                if (!vs8.B(nhfVar2) || nhfVar2.g == null || (fArr = nhfVar2.k) == null) {
                    return;
                }
                double asin = Math.asin(fArr[2]);
                if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                    float[] fArr2 = nhfVar2.k;
                    float f = fArr2[1];
                    float f2 = fArr2[0];
                }
                float f3 = nhfVar2.i[0];
                float f4 = nhfVar2.l;
                int i4 = (int) (f3 / f4);
                int i5 = (int) (nhfVar2.j[0] / f4);
                GLES20.glBindFramebuffer(36160, nhfVar2.g[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, nhfVar2.f[0], 0);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i5) << 2);
                GLES20.glReadPixels(0, 0, i4, i5, 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                lh5 lh5Var = (lh5) s15Var.b;
                if (createBitmap == null || createBitmap.getPixel(0, 0) == 0) {
                    return;
                }
                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / yv7.J2));
                nm.h3(new va5(lh5Var, createBitmap, (byte) 6));
                return;
            case 24:
                lhf lhfVar = (lhf) this.b;
                lhfVar.Y.a(new vgf(lhfVar, (VoIPService) this.c, b2), true);
                return;
            case 25:
                lhf lhfVar2 = (lhf) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                eif.W = false;
                eif.b();
                ViewPropertyAnimator duration = lhfVar2.O.animate().setDuration(150L);
                h63 h63Var = h63.f;
                duration.setInterpolator(h63Var).start();
                lhfVar2.L.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63Var).start();
                lhfVar2.M.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63Var).start();
                lhfVar2.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63Var).start();
                lhfVar2.b0.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63Var).start();
                lhfVar2.m0.animate().alpha(1.0f).setDuration(150L).setInterpolator(h63Var).start();
                lhfVar2.k0.animate().alpha(1.0f).setDuration(350L).setInterpolator(h63Var).start();
                lhfVar2.l0.animate().alpha(1.0f).setDuration(350L).setInterpolator(h63Var).start();
                lhfVar2.P0.animate().alpha(1.0f).setDuration(350L).setInterpolator(h63Var).start();
                valueAnimator.addListener(new chf(lhfVar2, b));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(h63Var);
                valueAnimator.start();
                return;
            case 26:
                ((VoIPService) this.b).lambda$startScreenCapture$61((ezc) this.c);
                return;
            case 27:
                ((VoIPService) this.b).lambda$startGroupCall$24((hvc) this.c);
                return;
            case 28:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((rt1) this.c);
                return;
            default:
                ykf ykfVar = (ykf) this.c;
                String str7 = (String) this.b;
                ykfVar.q0 = false;
                if (ykfVar.c == 0) {
                    nkf nkfVar = ykfVar.R;
                    if (nkfVar != null) {
                        nkfVar.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str7 == null || str7.trim().isEmpty()) {
                    tg4.b("VoiceLive: field: style failed");
                    nkf nkfVar2 = ykfVar.R;
                    if (nkfVar2 != null) {
                        nkfVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                ykfVar.m0 = str7.trim();
                ykfVar.n0 = ykfVar.a().size();
                nkf nkfVar3 = ykfVar.R;
                if (nkfVar3 != null) {
                    nkfVar3.setRevertShown(true);
                    ykfVar.R.setRebuildNext(true);
                }
                ykfVar.p();
                nkf nkfVar4 = ykfVar.R;
                if (nkfVar4 != null) {
                    nkfVar4.setRebuildNext(false);
                    ykfVar.R.setBusy(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ g7f(Object obj, String str, byte b) {
        this.a = b;
        this.c = obj;
        this.b = str;
    }
}
