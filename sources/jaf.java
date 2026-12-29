// default package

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
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jaf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jaf(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject f2;
        TLObject f22;
        raf rafVar;
        int i;
        byte b = 2;
        byte b2 = 25;
        ArrayList arrayList = null;
        byte b3 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                naf nafVar = (naf) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = nafVar.d2;
                arrayList2.clear();
                nafVar.p2 = -1;
                if (tLObject instanceof dad) {
                    dad dadVar = (dad) tLObject;
                    mk7 w1 = mk7.w1(nafVar.a);
                    w1.o4(dadVar.users, false);
                    w1.h4(dadVar.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<ukc> arrayList3 = dadVar.my_results;
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        ukc ukcVar = arrayList3.get(i3);
                        i3++;
                        long n = gj3.n(ukcVar);
                        if (!hashSet.contains(Long.valueOf(n)) && (f22 = w1.f2(n)) != null) {
                            arrayList2.add(f22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<ukc> arrayList4 = dadVar.results;
                    int size2 = arrayList4.size();
                    while (i2 < size2) {
                        ukc ukcVar2 = arrayList4.get(i2);
                        i2++;
                        long n2 = gj3.n(ukcVar2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (f2 = w1.f2(n2)) != null) {
                            arrayList2.add(f2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                nafVar.c1(true, true);
                return;
            case 1:
                waf wafVar = (waf) this.b;
                wafVar.a((zzf) this.c);
                if (!wafVar.l || (rafVar = wafVar.m) == null) {
                    return;
                }
                rafVar.run();
                return;
            case 2:
                waf wafVar2 = (waf) this.b;
                xaf xafVar = (xaf) this.c;
                wafVar2.l = false;
                xafVar.dismiss();
                return;
            case 3:
                waf wafVar3 = (waf) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                StringBuilder sb = new StringBuilder("@");
                String str = wafVar3.d;
                sb.append(str);
                String sb2 = sb.toString();
                boolean v = faf.v(tLObject2 instanceof k2d ? (k2d) tLObject2 : null);
                ze zeVar = new ze(3, wafVar3.f, wafVar3.a);
                boolean[] zArr = new boolean[1];
                int i4 = wafVar3.b;
                lc5 lc5Var = new lc5(zArr, zeVar, v, wafVar3, tLObject2, sb2);
                lxd lxdVar = new lxd();
                lxdVar.username = str;
                lxdVar.peer = mk7.r1(tLObject2);
                zeVar.setOnCancelListener(new wg(zArr, wafVar3, ConnectionsManager.getInstance(i4).sendRequest(lxdVar, new c95(lc5Var, b3), 1024)));
                zeVar.r(300L);
                return;
            case 4:
                waf wafVar4 = (waf) this.b;
                cbd cbdVar = (cbd) this.c;
                c F = c.F(wafVar4.b);
                String str2 = "@" + wafVar4.d;
                long C = F.C();
                long j = cbdVar.amount;
                if (C < j) {
                    yaf.k().t(fj6.a0(null, null, 2131749476, c.t(cbdVar.amount, false)), null).j();
                    return;
                }
                na5 na5Var = new na5(cbdVar.nft_address, j, cbdVar.payload, null, 3);
                ze zeVar2 = new ze(3, wafVar4.f, wafVar4.a);
                F.w0(na5Var, new ee(zeVar2, b), new bw0(zeVar2, wafVar4, na5Var, str2, false, (byte) 24), new jaf(zeVar2, str2, (byte) 5));
                return;
            case 5:
                ze zeVar3 = (ze) this.b;
                String str3 = (String) this.c;
                zeVar3.dismiss();
                h50.w(fj6.a0(null, null, 2131750406, str3), yaf.k(), R.raw.contact_check, 36);
                return;
            case 6:
                h50.w(fj6.a0(null, null, 2131750422, (String) this.b, (String) this.c), yaf.k(), R.raw.contact_check, 36);
                return;
            case 7:
                hla hlaVar = (hla) this.b;
                we6 we6Var = (we6) this.c;
                if (hlaVar.a instanceof h2) {
                    we6Var.cancel(false);
                    return;
                }
                return;
            case 8:
                ((VideoAds) this.b).lambda$showPremium$19((dv8) this.c);
                return;
            case 9:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 10:
                ((VideoAds) this.b).lambda$show$16((ubf) this.c);
                return;
            case 11:
                nk5.V0((Context) this.b, null, (x73) this.c, null);
                return;
            case 12:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 13:
                ((VideoFileRenderer) this.b).lambda$onFrame$0((VideoFrame) this.c);
                return;
            case 14:
                ((VideoFileRenderer) this.b).lambda$release$2((CountDownLatch) this.c);
                return;
            case 15:
                mef mefVar = (mef) this.b;
                lef lefVar = (lef) this.c;
                mefVar.getClass();
                try {
                    lefVar.run();
                    return;
                } catch (Exception e) {
                    mefVar.b(e);
                    return;
                }
            case 16:
                yff yffVar = (yff) this.b;
                o94 o94Var = (o94) this.c;
                Throwable cause = o94Var.getCause();
                if ((cause instanceof ou6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    ug4.g(o94Var, true);
                    ug4.d("av1 codec failed, we think this codec is not supported");
                    mk7.g1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = yff.u0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList5 = yffVar.S;
                    if (arrayList5 != null) {
                        int i5 = 0;
                        while (i5 < arrayList5.size()) {
                            vff vffVar = (vff) arrayList5.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList6 = vffVar.d;
                                if (i6 < arrayList6.size()) {
                                    xff xffVar = (xff) arrayList6.get(i6);
                                    if (!TextUtils.isEmpty(xffVar.m) && !yff.D0(xffVar.m)) {
                                        arrayList6.remove(i6);
                                        i6--;
                                    }
                                    i6++;
                                } else {
                                    if (arrayList6.isEmpty()) {
                                        arrayList5.remove(i5);
                                        i5--;
                                    }
                                    i5++;
                                }
                            }
                        }
                        arrayList = arrayList5;
                    }
                    yffVar.S = arrayList;
                    if (arrayList != null) {
                        yffVar.j0(arrayList, yffVar.T);
                        return;
                    }
                    return;
                }
                TextureView textureView = yffVar.n;
                if (textureView == null || ((yffVar.I || !(cause instanceof qu6)) && !(cause instanceof jqb))) {
                    yffVar.N.onError(yffVar, o94Var);
                    return;
                }
                yffVar.I = true;
                if (yffVar.d != null) {
                    ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                    if (viewGroup != null) {
                        int indexOfChild = viewGroup.indexOfChild(yffVar.n);
                        viewGroup.removeView(yffVar.n);
                        viewGroup.addView(yffVar.n, indexOfChild);
                    }
                    ks3 ks3Var = yffVar.b;
                    if (ks3Var != null) {
                        ks3Var.postRunnable(new axe(yffVar, (byte) 28));
                        return;
                    }
                    yffVar.d.T0(yffVar.n);
                    yffVar.d.v1(yffVar.n);
                    ArrayList arrayList7 = yffVar.S;
                    if (arrayList7 != null) {
                        yffVar.j0(arrayList7, yffVar.T);
                    } else {
                        boolean z = yffVar.a0;
                        Uri uri = yffVar.W;
                        String str4 = yffVar.Y;
                        if (z) {
                            yffVar.k0(uri, str4, yffVar.X, yffVar.Z);
                        } else {
                            yffVar.i0(uri, str4);
                        }
                    }
                    yffVar.g0();
                    return;
                }
                return;
            case 17:
                ((yff) ((cw9) this.b).f).O.M0(true, (float[]) this.c);
                return;
            case 18:
                bgf bgfVar = (bgf) this.b;
                String[] strArr = (String[]) this.c;
                if (bgfVar.j == null || bgfVar.i != strArr) {
                    return;
                }
                long[] p = qi6.p(strArr);
                bgfVar.j.f(p[0], p[1], true);
                return;
            case 19:
                bgf bgfVar2 = (bgf) this.b;
                if (bgfVar2.b == ((uhb) this.c) && bgfVar2.d) {
                    bgfVar2.n();
                    return;
                }
                return;
            case 20:
                uk9 uk9Var = (uk9) this.b;
                km2 km2Var = (km2) this.c;
                lgf lgfVar = (lgf) uk9Var.c;
                String str5 = lbf.a;
                ((z94) lgfVar).a.G.D(km2Var);
                return;
            case 21:
                uk9 uk9Var2 = (uk9) this.b;
                ahf ahfVar = (ahf) this.c;
                lgf lgfVar2 = (lgf) uk9Var2.c;
                String str6 = lbf.a;
                fa4 fa4Var = ((z94) lgfVar2).a;
                fa4Var.k0 = ahfVar;
                fa4Var.m.e(25, new hc3(ahfVar));
                return;
            case 22:
                uk9 uk9Var3 = (uk9) this.b;
                Exception exc = (Exception) this.c;
                lgf lgfVar3 = (lgf) uk9Var3.c;
                String str7 = lbf.a;
                jc3 jc3Var = ((z94) lgfVar3).a.s;
                al U = jc3Var.U();
                jc3Var.V(U, 1030, new kp2(U, exc, (byte) 22));
                return;
            case 23:
                uk9 uk9Var4 = (uk9) this.b;
                String str8 = (String) this.c;
                lgf lgfVar4 = (lgf) uk9Var4.c;
                String str9 = lbf.a;
                jc3 jc3Var2 = ((z94) lgfVar4).a.s;
                al U2 = jc3Var2.U();
                jc3Var2.V(U2, 1019, new kp2(U2, str8, (byte) 29));
                return;
            case 24:
                qgf qgfVar = (qgf) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                pg4.I(qgfVar.H);
                nm.h3(new jaf(qgfVar, pg4.L(document), b2));
                return;
            case 25:
                qgf qgfVar2 = (qgf) this.b;
                qgfVar2.r = (File) this.c;
                qgfVar2.b();
                return;
            case 26:
                ugf ugfVar = (ugf) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (ugfVar.x != null) {
                        Bitmap bitmap2 = ugfVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ugfVar.w = ugfVar.x;
                    }
                    ugfVar.x = bitmap;
                    Bitmap bitmap3 = ugfVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    ugfVar.K = bitmapShader;
                    bitmapShader.setLocalMatrix(ugfVar.P);
                    ugfVar.N.setShader(ugfVar.K);
                    ugfVar.invalidate();
                    int M = nm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = ugfVar.getLayoutParams();
                    if (ugfVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        ugfVar.setVisibility(0);
                        ugfVar.requestLayout();
                    }
                }
                ugfVar.f = null;
                return;
            case 27:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 28:
                okf okfVar = (okf) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                okfVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                llf llfVar = okfVar.w;
                if (llfVar != null) {
                    llfVar.d();
                    okfVar.w = null;
                }
                knf knfVar = okfVar.s;
                jnf jnfVar = knfVar.d;
                jnfVar.a = null;
                int[] iArr = jnfVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    jnfVar.b = null;
                }
                knfVar.e = null;
                okfVar.M.release();
                if (okfVar.r != null) {
                    okfVar.c("eglBase detach and release.");
                    okfVar.r.detachCurrent();
                    okfVar.r.release();
                    okfVar.r = null;
                }
                okfVar.e.clear();
                countDownLatch.countDown();
                return;
            default:
                okf okfVar2 = (okf) this.b;
                Looper looper = (Looper) this.c;
                okfVar2.c("Quitting render thread.");
                looper.quit();
                return;
        }
    }
}
