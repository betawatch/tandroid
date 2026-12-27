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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hfe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hfe(byte b, Object obj, String str) {
        this.a = b;
        this.c = obj;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        float[] fArr;
        byte b = 18;
        byte b2 = 2;
        ArrayList arrayList = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                w50.w(oo6.a0(null, null, 2131750422, (String) this.b, (String) this.c), gfe.k(), R.raw.contact_check, 36);
                return;
            case 1:
                wsa wsaVar = (wsa) this.b;
                vk6 vk6Var = (vk6) this.c;
                if (wsaVar.a instanceof h2) {
                    vk6Var.cancel(false);
                    return;
                }
                return;
            case 2:
                ((VideoAds) this.b).lambda$showPremium$19((w09) this.c);
                return;
            case 3:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 4:
                ((VideoAds) this.b).lambda$show$16((ege) this.c);
                return;
            case 5:
                xp5.V0((Context) this.b, null, (sa3) this.c, null);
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
                qie qieVar = (qie) this.b;
                pie pieVar = (pie) this.c;
                qieVar.getClass();
                try {
                    pieVar.run();
                    return;
                } catch (Exception e) {
                    qieVar.b(e);
                    return;
                }
            case 10:
                cke ckeVar = (cke) this.b;
                bd4 bd4Var = (bd4) this.c;
                Throwable cause = bd4Var.getCause();
                if ((cause instanceof rz6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    lk4.g(bd4Var, true);
                    lk4.d("av1 codec failed, we think this codec is not supported");
                    wp7.g1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = cke.u0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList2 = ckeVar.S;
                    if (arrayList2 != null) {
                        int i2 = 0;
                        while (i2 < arrayList2.size()) {
                            zje zjeVar = (zje) arrayList2.get(i2);
                            int i3 = 0;
                            while (true) {
                                ArrayList arrayList3 = zjeVar.d;
                                if (i3 < arrayList3.size()) {
                                    bke bkeVar = (bke) arrayList3.get(i3);
                                    if (!TextUtils.isEmpty(bkeVar.m) && !cke.D0(bkeVar.m)) {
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
                    ckeVar.S = arrayList;
                    if (arrayList != null) {
                        ckeVar.j0(arrayList, ckeVar.T);
                        return;
                    }
                    return;
                }
                TextureView textureView = ckeVar.n;
                if (textureView == null || ((ckeVar.I || !(cause instanceof tz6)) && !(cause instanceof syb))) {
                    ckeVar.N.onError(ckeVar, bd4Var);
                    return;
                }
                ckeVar.I = true;
                if (ckeVar.d != null) {
                    ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                    if (viewGroup != null) {
                        int indexOfChild = viewGroup.indexOfChild(ckeVar.n);
                        viewGroup.removeView(ckeVar.n);
                        viewGroup.addView(ckeVar.n, indexOfChild);
                    }
                    jv3 jv3Var = ckeVar.b;
                    if (jv3Var != null) {
                        jv3Var.postRunnable(new u6e(ckeVar, b));
                        return;
                    }
                    ckeVar.d.T0(ckeVar.n);
                    ckeVar.d.v1(ckeVar.n);
                    ArrayList arrayList4 = ckeVar.S;
                    if (arrayList4 != null) {
                        ckeVar.j0(arrayList4, ckeVar.T);
                    } else {
                        boolean z = ckeVar.a0;
                        Uri uri = ckeVar.W;
                        String str = ckeVar.Y;
                        if (z) {
                            ckeVar.k0(uri, str, ckeVar.X, ckeVar.Z);
                        } else {
                            ckeVar.i0(uri, str);
                        }
                    }
                    ckeVar.g0();
                    return;
                }
                return;
            case 11:
                ((cke) ((r2a) this.b).f).O.m(true, (float[]) this.c);
                return;
            case 12:
                eke ekeVar = (eke) this.b;
                if (ekeVar.b == ((kqb) this.c) && ekeVar.d) {
                    ekeVar.j();
                    return;
                }
                return;
            case 13:
                m7b m7bVar = (m7b) this.b;
                xo2 xo2Var = (xo2) this.c;
                oke okeVar = (oke) m7bVar.c;
                String str2 = ufe.a;
                ((md4) okeVar).a.G.Y(xo2Var);
                return;
            case 14:
                m7b m7bVar2 = (m7b) this.b;
                cle cleVar = (cle) this.c;
                oke okeVar2 = (oke) m7bVar2.c;
                String str3 = ufe.a;
                sd4 sd4Var = ((md4) okeVar2).a;
                sd4Var.k0 = cleVar;
                sd4Var.m.e(25, new cf3(cleVar));
                return;
            case 15:
                m7b m7bVar3 = (m7b) this.b;
                Exception exc = (Exception) this.c;
                oke okeVar3 = (oke) m7bVar3.c;
                String str4 = ufe.a;
                ef3 ef3Var = ((md4) okeVar3).a.s;
                nl U = ef3Var.U();
                ef3Var.V(U, 1030, new xr2(U, exc, (byte) 22));
                return;
            case 16:
                m7b m7bVar4 = (m7b) this.c;
                String str5 = (String) this.b;
                oke okeVar4 = (oke) m7bVar4.c;
                String str6 = ufe.a;
                ef3 ef3Var2 = ((md4) okeVar4).a.s;
                nl U2 = ef3Var2.U();
                ef3Var2.V(U2, 1019, new xr2(U2, str5, (byte) 29));
                return;
            case 17:
                tke tkeVar = (tke) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                gk4.I(tkeVar.H);
                an.h3(new hfe(tkeVar, gk4.L(document), b));
                return;
            case 18:
                tke tkeVar2 = (tke) this.b;
                tkeVar2.r = (File) this.c;
                tkeVar2.b();
                return;
            case 19:
                xke xkeVar = (xke) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (xkeVar.x != null) {
                        Bitmap bitmap2 = xkeVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        xkeVar.w = xkeVar.x;
                    }
                    xkeVar.x = bitmap;
                    Bitmap bitmap3 = xkeVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    xkeVar.K = bitmapShader;
                    bitmapShader.setLocalMatrix(xkeVar.P);
                    xkeVar.N.setShader(xkeVar.K);
                    xkeVar.invalidate();
                    int M = an.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = xkeVar.getLayoutParams();
                    if (xkeVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        xkeVar.setVisibility(0);
                        xkeVar.requestLayout();
                    }
                }
                xkeVar.f = null;
                return;
            case 20:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 21:
                moe moeVar = (moe) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                moeVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                lpe lpeVar = moeVar.w;
                if (lpeVar != null) {
                    lpeVar.d();
                    moeVar.w = null;
                }
                ore oreVar = moeVar.s;
                nre nreVar = oreVar.d;
                nreVar.a = null;
                int[] iArr = nreVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    nreVar.b = null;
                }
                oreVar.e = null;
                moeVar.M.release();
                if (moeVar.r != null) {
                    moeVar.c("eglBase detach and release.");
                    moeVar.r.detachCurrent();
                    moeVar.r.release();
                    moeVar.r = null;
                }
                moeVar.e.clear();
                countDownLatch.countDown();
                return;
            case 22:
                moe moeVar2 = (moe) this.b;
                Looper looper = (Looper) this.c;
                moeVar2.c("Quitting render thread.");
                looper.quit();
                return;
            case 23:
                moe moeVar3 = (moe) this.b;
                s55 s55Var = (s55) this.c;
                ore oreVar2 = moeVar3.s;
                lpe lpeVar2 = moeVar3.w;
                if (!g09.B(lpeVar2) || lpeVar2.g == null || (fArr = lpeVar2.k) == null) {
                    return;
                }
                double asin = Math.asin(fArr[2]);
                if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                    float[] fArr2 = lpeVar2.k;
                    float f = fArr2[1];
                    float f2 = fArr2[0];
                }
                float f3 = lpeVar2.i[0];
                float f4 = lpeVar2.l;
                int i4 = (int) (f3 / f4);
                int i5 = (int) (lpeVar2.j[0] / f4);
                GLES20.glBindFramebuffer(36160, lpeVar2.g[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, lpeVar2.f[0], 0);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i4 * i5) << 2);
                GLES20.glReadPixels(0, 0, i4, i5, 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                nm5 nm5Var = (nm5) s55Var.b;
                if (createBitmap == null || createBitmap.getPixel(0, 0) == 0) {
                    return;
                }
                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / q28.J2));
                an.h3(new xe5(nm5Var, createBitmap, (byte) 6));
                return;
            case 24:
                jpe jpeVar = (jpe) this.b;
                jpeVar.Y.a(new soe(jpeVar, (VoIPService) this.c, b3), true);
                return;
            case 25:
                jpe jpeVar2 = (jpe) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                dqe.W = false;
                dqe.b();
                ViewPropertyAnimator duration = jpeVar2.O.animate().setDuration(150L);
                c93 c93Var = c93.f;
                duration.setInterpolator(c93Var).start();
                jpeVar2.L.animate().alpha(1.0f).setDuration(150L).setInterpolator(c93Var).start();
                jpeVar2.M.animate().alpha(1.0f).setDuration(150L).setInterpolator(c93Var).start();
                jpeVar2.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(c93Var).start();
                jpeVar2.b0.animate().alpha(1.0f).setDuration(150L).setInterpolator(c93Var).start();
                jpeVar2.m0.animate().alpha(1.0f).setDuration(150L).setInterpolator(c93Var).start();
                jpeVar2.k0.animate().alpha(1.0f).setDuration(350L).setInterpolator(c93Var).start();
                jpeVar2.l0.animate().alpha(1.0f).setDuration(350L).setInterpolator(c93Var).start();
                jpeVar2.P0.animate().alpha(1.0f).setDuration(350L).setInterpolator(c93Var).start();
                valueAnimator.addListener(new zoe(jpeVar2, b2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(c93Var);
                valueAnimator.start();
                return;
            case 26:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
            case 27:
                ((VoIPService) this.b).lambda$startGroupCall$24((xac) this.c);
                return;
            case 28:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$59((ev1) this.c);
                return;
            default:
                xse xseVar = (xse) this.c;
                String str7 = (String) this.b;
                xseVar.q0 = false;
                if (xseVar.c == 0) {
                    mse mseVar = xseVar.R;
                    if (mseVar != null) {
                        mseVar.setBusy(false);
                        return;
                    }
                    return;
                }
                if (str7 == null || str7.trim().isEmpty()) {
                    lk4.b("VoiceLive: field: style failed");
                    mse mseVar2 = xseVar.R;
                    if (mseVar2 != null) {
                        mseVar2.setBusy(false);
                        return;
                    }
                    return;
                }
                xseVar.m0 = str7.trim();
                xseVar.n0 = xseVar.a().size();
                mse mseVar3 = xseVar.R;
                if (mseVar3 != null) {
                    mseVar3.setRevertShown(true);
                    xseVar.R.setRebuildNext(true);
                }
                xseVar.r();
                mse mseVar4 = xseVar.R;
                if (mseVar4 != null) {
                    mseVar4.setRebuildNext(false);
                    xseVar.R.setBusy(false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ hfe(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
