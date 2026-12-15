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
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.Dictation.DictationAsr;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class hlc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hlc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject b2;
        TLObject b22;
        xhb xhbVar;
        lp3 lp3Var;
        int i;
        float[] fArr;
        byte b = 2;
        ArrayList arrayList = null;
        byte b3 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ilc ilcVar = (ilc) this.c;
                TLObject tLObject = (TLObject) this.b;
                ilcVar.getClass();
                if (tLObject != null) {
                    ilcVar.q0 = ((TLRPC.TL_defaultHistoryTTL) tLObject).period / 60;
                    ilcVar.getNotificationCenter().k(uv7.x5, new Object[0]);
                    ilcVar.r0 = false;
                    ilcVar.s0 = System.currentTimeMillis();
                    return;
                }
                return;
            case 1:
                mlc mlcVar = (mlc) this.c;
                TLObject tLObject2 = (TLObject) this.b;
                ArrayList arrayList2 = mlcVar.e;
                ArrayList arrayList3 = mlcVar.d;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    arrayList3.clear();
                    arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                }
                oj7.s1(mlcVar.a).d4(arrayList3, false);
                mlcVar.c = false;
                mlcVar.b = true;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                arrayList2.clear();
                return;
            case 2:
                dmc dmcVar = (dmc) this.c;
                TLObject tLObject3 = (TLObject) this.b;
                ArrayList arrayList4 = dmcVar.a2;
                arrayList4.clear();
                dmcVar.m2 = -1;
                if (tLObject3 instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject3;
                    oj7 s1 = oj7.s1(dmcVar.a);
                    s1.k4(tL_contacts_found.users, false);
                    s1.d4(tL_contacts_found.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<TLRPC.Peer> arrayList5 = tL_contacts_found.my_results;
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        TLRPC.Peer peer = arrayList5.get(i3);
                        i3++;
                        long n = si3.n(peer);
                        if (!hashSet.contains(Long.valueOf(n)) && (b22 = s1.b2(n)) != null) {
                            arrayList4.add(b22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<TLRPC.Peer> arrayList6 = tL_contacts_found.results;
                    int size3 = arrayList6.size();
                    while (i2 < size3) {
                        TLRPC.Peer peer2 = arrayList6.get(i2);
                        i2++;
                        long n2 = si3.n(peer2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (b2 = s1.b2(n2)) != null) {
                            arrayList4.add(b2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                dmcVar.b1(true, true);
                return;
            case 3:
                pka pkaVar = (pka) this.c;
                qe6 qe6Var = (qe6) this.b;
                if (pkaVar.a instanceof i2) {
                    qe6Var.cancel(false);
                    return;
                }
                return;
            case 4:
                ((VideoAds) this.c).lambda$showPremium$19((ut8) this.b);
                return;
            case 5:
                ((VideoAds) this.c).lambda$load$0((TLObject) this.b);
                return;
            case 6:
                ((VideoAds) this.c).lambda$show$16((cnc) this.b);
                return;
            case 7:
                jk5.U0((Context) this.c, null, (r83) this.b, null);
                return;
            case 8:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.c, (Point) this.b);
                return;
            case 9:
                ((VideoFileRenderer) this.c).lambda$onFrame$0((VideoFrame) this.b);
                return;
            case 10:
                ((VideoFileRenderer) this.c).lambda$release$2((CountDownLatch) this.b);
                return;
            case 11:
                xpc xpcVar = (xpc) this.c;
                d94 d94Var = (d94) this.b;
                Throwable cause = d94Var.getCause();
                if ((cause instanceof ht6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    cg4.g(d94Var, true);
                    cg4.d("av1 codec failed, we think this codec is not supported");
                    oj7.e1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = xpc.o0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList7 = xpcVar.O;
                    if (arrayList7 != null) {
                        int i4 = 0;
                        while (i4 < arrayList7.size()) {
                            upc upcVar = (upc) arrayList7.get(i4);
                            int i5 = 0;
                            while (true) {
                                ArrayList arrayList8 = upcVar.d;
                                if (i5 < arrayList8.size()) {
                                    wpc wpcVar = (wpc) arrayList8.get(i5);
                                    if (!TextUtils.isEmpty(wpcVar.m) && !xpc.C0(wpcVar.m)) {
                                        arrayList8.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                } else {
                                    if (arrayList8.isEmpty()) {
                                        arrayList7.remove(i4);
                                        i4--;
                                    }
                                    i4++;
                                }
                            }
                        }
                        arrayList = arrayList7;
                    }
                    xpcVar.O = arrayList;
                    if (arrayList != null) {
                        xpcVar.j0(arrayList, xpcVar.P);
                        return;
                    }
                    return;
                }
                TextureView textureView = xpcVar.n;
                if (textureView == null || ((xpcVar.F || !(cause instanceof kt6)) && !(cause instanceof dqb))) {
                    xpcVar.K.onError(xpcVar, d94Var);
                    return;
                }
                xpcVar.F = true;
                if (xpcVar.d != null) {
                    ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                    if (viewGroup != null) {
                        int indexOfChild = viewGroup.indexOfChild(xpcVar.n);
                        viewGroup.removeView(xpcVar.n);
                        viewGroup.addView(xpcVar.n, indexOfChild);
                    }
                    ur3 ur3Var = xpcVar.b;
                    if (ur3Var != null) {
                        ur3Var.postRunnable(new tlc(xpcVar, (byte) 5));
                        return;
                    }
                    r94 r94Var = xpcVar.d;
                    TextureView textureView2 = xpcVar.n;
                    r94Var.y1();
                    if (textureView2 != null && textureView2 == r94Var.X) {
                        r94Var.y1();
                        r94Var.i1();
                        r94Var.q1(null);
                        r94Var.f1(0, 0);
                    }
                    xpcVar.d.s1(xpcVar.n);
                    ArrayList arrayList9 = xpcVar.O;
                    if (arrayList9 != null) {
                        xpcVar.j0(arrayList9, xpcVar.P);
                    } else {
                        boolean z = xpcVar.W;
                        Uri uri = xpcVar.S;
                        String str = xpcVar.U;
                        if (z) {
                            xpcVar.k0(uri, str, xpcVar.T, xpcVar.V);
                        } else {
                            xpcVar.i0(uri, str);
                        }
                    }
                    xpcVar.g0();
                    return;
                }
                return;
            case 12:
                ((xpc) ((kv9) this.c).f).L.v(true, (float[]) this.b);
                return;
            case 13:
                zpc zpcVar = (zpc) this.c;
                if (zpcVar.b == ((xhb[]) this.b)[0]) {
                    if (oj7.e1().getBoolean("asr_video_captions", false) && (lp3Var = (xhbVar = zpcVar.b).f) != null && (DictationAsr.I((jp3) lp3Var.b) || DictationAsr.D((jp3) xhbVar.f.b))) {
                        zpcVar.c();
                    }
                    zpcVar.a.a();
                    return;
                }
                return;
            case 14:
                zpc zpcVar2 = (zpc) this.c;
                if (zpcVar2.b == ((xhb) this.b) && zpcVar2.d) {
                    zpcVar2.e();
                    return;
                }
                return;
            case 15:
                ugc ugcVar = (ugc) this.c;
                bn2 bn2Var = (bn2) this.b;
                jqc jqcVar = (jqc) ugcVar.c;
                String str2 = smc.a;
                ((m94) jqcVar).a.G.J(bn2Var);
                return;
            case 16:
                ugc ugcVar2 = (ugc) this.c;
                uqc uqcVar = (uqc) this.b;
                jqc jqcVar2 = (jqc) ugcVar2.c;
                String str3 = smc.a;
                r94 r94Var2 = ((m94) jqcVar2).a;
                r94Var2.k0 = uqcVar;
                r94Var2.m.e(25, new xc3(uqcVar));
                return;
            case 17:
                ugc ugcVar3 = (ugc) this.c;
                Exception exc = (Exception) this.b;
                jqc jqcVar3 = (jqc) ugcVar3.c;
                String str4 = smc.a;
                zc3 zc3Var = ((m94) jqcVar3).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1030, new yw2(U, exc, (byte) 18));
                return;
            case 18:
                ugc ugcVar4 = (ugc) this.c;
                String str5 = (String) this.b;
                jqc jqcVar4 = (jqc) ugcVar4.c;
                String str6 = smc.a;
                zc3 zc3Var2 = ((m94) jqcVar4).a.s;
                ok U2 = zc3Var2.U();
                zc3Var2.V(U2, 1019, new yw2(U2, str5, (byte) 25));
                return;
            case 19:
                mqc mqcVar = (mqc) this.c;
                TLRPC.Document document = (TLRPC.Document) this.b;
                xf4.H(mqcVar.s);
                bm.f3(new hlc(mqcVar, xf4.K(document), (byte) 20));
                return;
            case 20:
                mqc mqcVar2 = (mqc) this.c;
                mqcVar2.e = (File) this.b;
                mqcVar2.a();
                return;
            case 21:
                qqc qqcVar = (qqc) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                if (bitmap != null) {
                    if (qqcVar.x != null) {
                        Bitmap bitmap2 = qqcVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        qqcVar.w = qqcVar.x;
                    }
                    qqcVar.x = bitmap;
                    Bitmap bitmap3 = qqcVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    qqcVar.H = bitmapShader;
                    bitmapShader.setLocalMatrix(qqcVar.M);
                    qqcVar.K.setShader(qqcVar.H);
                    qqcVar.invalidate();
                    int M = bm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = qqcVar.getLayoutParams();
                    if (qqcVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        qqcVar.setVisibility(0);
                        qqcVar.requestLayout();
                    }
                }
                qqcVar.f = null;
                return;
            case 22:
                ((VideoSource) this.c).lambda$setVideoProcessor$2((VideoFrame) this.b);
                return;
            case 23:
                euc eucVar = (euc) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                eucVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                bvc bvcVar = eucVar.w;
                if (bvcVar != null) {
                    bvcVar.d();
                    eucVar.w = null;
                }
                bxc bxcVar = eucVar.s;
                axc axcVar = bxcVar.d;
                axcVar.a = null;
                int[] iArr = axcVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    axcVar.b = null;
                }
                bxcVar.e = null;
                eucVar.J.release();
                if (eucVar.r != null) {
                    eucVar.c("eglBase detach and release.");
                    eucVar.r.detachCurrent();
                    eucVar.r.release();
                    eucVar.r = null;
                }
                eucVar.e.clear();
                countDownLatch.countDown();
                return;
            case 24:
                euc eucVar2 = (euc) this.c;
                Looper looper = (Looper) this.b;
                eucVar2.c("Quitting render thread.");
                looper.quit();
                return;
            case 25:
                euc eucVar3 = (euc) this.c;
                c65 c65Var = (c65) this.b;
                bxc bxcVar2 = eucVar3.s;
                bvc bvcVar2 = eucVar3.w;
                if (!ft8.B(bvcVar2) || bvcVar2.g == null || (fArr = bvcVar2.k) == null) {
                    return;
                }
                double asin = Math.asin(fArr[2]);
                if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                    float[] fArr2 = bvcVar2.k;
                    float f = fArr2[1];
                    float f2 = fArr2[0];
                }
                float f3 = bvcVar2.i[0];
                float f4 = bvcVar2.l;
                int i6 = (int) (f3 / f4);
                int i7 = (int) (bvcVar2.j[0] / f4);
                GLES20.glBindFramebuffer(36160, bvcVar2.g[0]);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, bvcVar2.f[0], 0);
                ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i6 * i7) << 2);
                GLES20.glReadPixels(0, 0, i6, i7, 6408, 5121, allocateDirect);
                Bitmap createBitmap = Bitmap.createBitmap(i6, i7, Bitmap.Config.ARGB_8888);
                createBitmap.copyPixelsFromBuffer(allocateDirect);
                GLES20.glBindFramebuffer(36160, 0);
                yg5 yg5Var = (yg5) c65Var.b;
                if (createBitmap == null || createBitmap.getPixel(0, 0) == 0) {
                    return;
                }
                Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / uv7.J2));
                bm.f3(new si4(yg5Var, createBitmap, (byte) 27));
                return;
            case 26:
                avc avcVar = (avc) this.c;
                avcVar.V.a(new juc(avcVar, (VoIPService) this.b, b3), true);
                return;
            case 27:
                avc avcVar2 = (avc) this.c;
                ValueAnimator valueAnimator = (ValueAnimator) this.b;
                rvc.T = false;
                rvc.b();
                ViewPropertyAnimator duration = avcVar2.L.animate().setDuration(150L);
                f73 f73Var = f73.f;
                duration.setInterpolator(f73Var).start();
                avcVar2.I.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                avcVar2.J.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                avcVar2.O.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                avcVar2.Y.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                avcVar2.j0.animate().alpha(1.0f).setDuration(150L).setInterpolator(f73Var).start();
                avcVar2.h0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                avcVar2.i0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                avcVar2.M0.animate().alpha(1.0f).setDuration(350L).setInterpolator(f73Var).start();
                valueAnimator.addListener(new quc(avcVar2, b));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(f73Var);
                valueAnimator.start();
                return;
            case 28:
                ((VoIPService) this.c).lambda$startScreenCapture$61((TLRPC.Updates) this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$startGroupCall$24((TL_update.TL_updateGroupCall) this.b);
                return;
        }
    }
}
