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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tlgen.TLMethod_fragment_assignUsername;
import org.telegram.ui.Wallet.c;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fxc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hxc hxcVar;
        int i;
        float[] fArr;
        byte b = 17;
        byte b2 = 22;
        byte b3 = 2;
        ArrayList arrayList = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                lxc lxcVar = (lxc) this.b;
                lxcVar.a((ixc) this.c);
                if (!lxcVar.l || (hxcVar = lxcVar.m) == null) {
                    return;
                }
                hxcVar.run();
                return;
            case 1:
                lxc lxcVar2 = (lxc) this.b;
                TLObject tLObject = (TLObject) this.c;
                StringBuilder sb = new StringBuilder("@");
                String str = lxcVar2.d;
                sb.append(str);
                String sb2 = sb.toString();
                boolean v = uwc.v(tLObject instanceof TLRPC.User ? (TLRPC.User) tLObject : null);
                if (lxcVar2.p) {
                    return;
                }
                lxcVar2.p = true;
                int i2 = lxcVar2.b;
                ke5 ke5Var = new ke5(lxcVar2, v, tLObject, sb2);
                TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
                tLMethod_fragment_assignUsername.username = str;
                tLMethod_fragment_assignUsername.peer = pq7.n1(tLObject);
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_fragment_assignUsername, new kd5(ke5Var, b3), 1024);
                return;
            case 2:
                lxc lxcVar3 = (lxc) this.b;
                mxc mxcVar = (mxc) this.c;
                lxcVar3.l = false;
                mxcVar.dismiss();
                return;
            case 3:
                lxc lxcVar4 = (lxc) this.b;
                TL_fragment.TL_assignUsernameResultWallet tL_assignUsernameResultWallet = (TL_fragment.TL_assignUsernameResultWallet) this.c;
                c F = c.F(lxcVar4.b);
                String str2 = "@" + lxcVar4.d;
                long C = F.C();
                long j = tL_assignUsernameResultWallet.amount;
                if (C < j) {
                    lxcVar4.o.t(xo6.a0(null, null, 2131749473, c.t(j, false)), null).j();
                    return;
                } else {
                    we5 we5Var = new we5(tL_assignUsernameResultWallet.nft_address, j, tL_assignUsernameResultWallet.payload, null, 3);
                    F.w0(we5Var, new fz9(lxcVar4, (byte) 28), new n18(lxcVar4, we5Var, str2, b), new fxc(lxcVar4, str2, (byte) 4));
                    return;
                }
            case 4:
                lxc lxcVar5 = (lxc) this.b;
                String str3 = (String) this.c;
                fxc fxcVar = lxcVar5.n;
                if (fxcVar != null) {
                    fxcVar.run();
                }
                y50.w(xo6.a0(null, null, 2131750407, str3), nxc.k(), R.raw.contact_check, 36);
                return;
            case 5:
                dua duaVar = (dua) this.b;
                dl6 dl6Var = (dl6) this.c;
                if (duaVar.a instanceof h2) {
                    dl6Var.cancel(false);
                    return;
                }
                return;
            case 6:
                ((VideoAds) this.b).lambda$showPremium$19((z19) this.c);
                return;
            case 7:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 8:
                ((VideoAds) this.b).lambda$show$16((kyc) this.c);
                return;
            case 9:
                iq5.V0((Context) this.b, null, (bb3) this.c, null);
                return;
            case 10:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 11:
                ((VideoFileRenderer) this.b).lambda$onFrame$0((VideoFrame) this.c);
                return;
            case 12:
                ((VideoFileRenderer) this.b).lambda$release$2((CountDownLatch) this.c);
                return;
            case 13:
                a1d a1dVar = (a1d) this.b;
                z0d z0dVar = (z0d) this.c;
                a1dVar.getClass();
                try {
                    z0dVar.run();
                    return;
                } catch (Exception e) {
                    a1dVar.b(e);
                    return;
                }
            case 14:
                m2d m2dVar = (m2d) this.b;
                jd4 jd4Var = (jd4) this.c;
                Throwable cause = jd4Var.getCause();
                if ((cause instanceof n07) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    tk4.g(jd4Var, true);
                    tk4.d("av1 codec failed, we think this codec is not supported");
                    pq7.f1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = m2d.u0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList2 = m2dVar.S;
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (i3 < arrayList2.size()) {
                            j2d j2dVar = (j2d) arrayList2.get(i3);
                            int i4 = 0;
                            while (true) {
                                ArrayList arrayList3 = j2dVar.d;
                                if (i4 < arrayList3.size()) {
                                    l2d l2dVar = (l2d) arrayList3.get(i4);
                                    if (!TextUtils.isEmpty(l2dVar.m) && !m2d.D0(l2dVar.m)) {
                                        arrayList3.remove(i4);
                                        i4--;
                                    }
                                    i4++;
                                } else {
                                    if (arrayList3.isEmpty()) {
                                        arrayList2.remove(i3);
                                        i3--;
                                    }
                                    i3++;
                                }
                            }
                        }
                        arrayList = arrayList2;
                    }
                    m2dVar.S = arrayList;
                    if (arrayList != null) {
                        m2dVar.j0(arrayList, m2dVar.T);
                        return;
                    }
                    return;
                }
                TextureView textureView = m2dVar.n;
                if (textureView == null || ((m2dVar.I || !(cause instanceof p07)) && !(cause instanceof g0c))) {
                    m2dVar.N.onError(m2dVar, jd4Var);
                    return;
                }
                m2dVar.I = true;
                if (m2dVar.d != null) {
                    ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                    if (viewGroup != null) {
                        int indexOfChild = viewGroup.indexOfChild(m2dVar.n);
                        viewGroup.removeView(m2dVar.n);
                        viewGroup.addView(m2dVar.n, indexOfChild);
                    }
                    qv3 qv3Var = m2dVar.b;
                    if (qv3Var != null) {
                        qv3Var.postRunnable(new bpc(m2dVar, b));
                        return;
                    }
                    m2dVar.d.T0(m2dVar.n);
                    m2dVar.d.v1(m2dVar.n);
                    ArrayList arrayList4 = m2dVar.S;
                    if (arrayList4 != null) {
                        m2dVar.j0(arrayList4, m2dVar.T);
                    } else {
                        boolean z = m2dVar.a0;
                        Uri uri = m2dVar.W;
                        String str4 = m2dVar.Y;
                        if (z) {
                            m2dVar.k0(uri, str4, m2dVar.X, m2dVar.Z);
                        } else {
                            m2dVar.i0(uri, str4);
                        }
                    }
                    m2dVar.g0();
                    return;
                }
                return;
            case 15:
                ((m2d) ((x3a) this.b).f).O.M(true, (float[]) this.c);
                return;
            case 16:
                o2d o2dVar = (o2d) this.b;
                if (o2dVar.b == ((qrb) this.c) && o2dVar.d) {
                    o2dVar.j();
                    return;
                }
                return;
            case 17:
                s8b s8bVar = (s8b) this.b;
                gp2 gp2Var = (gp2) this.c;
                x2d x2dVar = (x2d) s8bVar.c;
                String str5 = ayc.a;
                ((ud4) x2dVar).a.G.X(gp2Var);
                return;
            case 18:
                s8b s8bVar2 = (s8b) this.b;
                l3d l3dVar = (l3d) this.c;
                x2d x2dVar2 = (x2d) s8bVar2.c;
                String str6 = ayc.a;
                ae4 ae4Var = ((ud4) x2dVar2).a;
                ae4Var.k0 = l3dVar;
                ae4Var.m.e(25, new lf3(l3dVar));
                return;
            case 19:
                s8b s8bVar3 = (s8b) this.b;
                Exception exc = (Exception) this.c;
                x2d x2dVar3 = (x2d) s8bVar3.c;
                String str7 = ayc.a;
                nf3 nf3Var = ((ud4) x2dVar3).a.s;
                pl U = nf3Var.U();
                nf3Var.V(U, 1030, new gs2(U, exc, (byte) 22));
                return;
            case 20:
                s8b s8bVar4 = (s8b) this.b;
                String str8 = (String) this.c;
                x2d x2dVar4 = (x2d) s8bVar4.c;
                String str9 = ayc.a;
                nf3 nf3Var2 = ((ud4) x2dVar4).a.s;
                pl U2 = nf3Var2.U();
                nf3Var2.V(U2, 1019, new gs2(U2, str8, (byte) 29));
                return;
            case 21:
                c3d c3dVar = (c3d) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                ok4.I(c3dVar.H);
                cn.g3(new fxc(c3dVar, ok4.L(document), b2));
                return;
            case 22:
                c3d c3dVar2 = (c3d) this.b;
                c3dVar2.r = (File) this.c;
                c3dVar2.b();
                return;
            case 23:
                g3d g3dVar = (g3d) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (g3dVar.x != null) {
                        Bitmap bitmap2 = g3dVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        g3dVar.w = g3dVar.x;
                    }
                    g3dVar.x = bitmap;
                    Bitmap bitmap3 = g3dVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    g3dVar.K = bitmapShader;
                    bitmapShader.setLocalMatrix(g3dVar.P);
                    g3dVar.N.setShader(g3dVar.K);
                    g3dVar.invalidate();
                    int M = cn.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = g3dVar.getLayoutParams();
                    if (g3dVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        g3dVar.setVisibility(0);
                        g3dVar.requestLayout();
                    }
                }
                g3dVar.f = null;
                return;
            case 24:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 25:
                v6d v6dVar = (v6d) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                v6dVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                t7d t7dVar = v6dVar.w;
                if (t7dVar != null) {
                    t7dVar.d();
                    v6dVar.w = null;
                }
                x9d x9dVar = v6dVar.s;
                w9d w9dVar = x9dVar.d;
                w9dVar.a = null;
                int[] iArr = w9dVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    w9dVar.b = null;
                }
                x9dVar.e = null;
                v6dVar.M.release();
                if (v6dVar.r != null) {
                    v6dVar.c("eglBase detach and release.");
                    v6dVar.r.detachCurrent();
                    v6dVar.r.release();
                    v6dVar.r = null;
                }
                v6dVar.e.clear();
                countDownLatch.countDown();
                return;
            case 26:
                v6d v6dVar2 = (v6d) this.b;
                Looper looper = (Looper) this.c;
                v6dVar2.c("Quitting render thread.");
                looper.quit();
                return;
            case 27:
                v6d v6dVar3 = (v6d) this.b;
                g75 g75Var = (g75) this.c;
                x9d x9dVar2 = v6dVar3.s;
                t7d t7dVar2 = v6dVar3.w;
                if (!j19.B(t7dVar2) || t7dVar2.g == null || (fArr = t7dVar2.k) == null) {
                    return;
                }
                double asin = Math.asin(fArr[2]);
                if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                    float[] fArr2 = t7dVar2.k;
                    float f = fArr2[1];
                    float f2 = fArr2[0];
                }
                float f3 = t7dVar2.i[0];
                float f4 = t7dVar2.l;
                int i5 = (int) (f3 / f4);
                int i6 = (int) (t7dVar2.j[0] / f4);
                GLES20.glBindFramebuffer(36160, t7dVar2.g[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, t7dVar2.f[0], 0);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i6) << 2);
                GLES20.glReadPixels(0, 0, i5, i6, 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                ym5 ym5Var = (ym5) g75Var.b;
                if (createBitmap == null || createBitmap.getPixel(0, 0) == 0) {
                    return;
                }
                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / j38.J2));
                cn.g3(new ef5(ym5Var, createBitmap, (byte) 6));
                return;
            case 28:
                r7d r7dVar = (r7d) this.b;
                r7dVar.Y.a(new a7d(r7dVar, (VoIPService) this.c, b4), true);
                return;
            default:
                r7d r7dVar2 = (r7d) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                k8d.W = false;
                k8d.b();
                ViewPropertyAnimator duration = r7dVar2.O.animate().setDuration(150L);
                m93 m93Var = m93.f;
                duration.setInterpolator(m93Var).start();
                r7dVar2.L.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
                r7dVar2.M.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
                r7dVar2.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
                r7dVar2.b0.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
                r7dVar2.m0.animate().alpha(1.0f).setDuration(150L).setInterpolator(m93Var).start();
                r7dVar2.k0.animate().alpha(1.0f).setDuration(350L).setInterpolator(m93Var).start();
                r7dVar2.l0.animate().alpha(1.0f).setDuration(350L).setInterpolator(m93Var).start();
                r7dVar2.P0.animate().alpha(1.0f).setDuration(350L).setInterpolator(m93Var).start();
                valueAnimator.addListener(new h7d(r7dVar2, b3));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(m93Var);
                valueAnimator.start();
                return;
        }
    }
}
