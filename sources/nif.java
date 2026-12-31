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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nif implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nif(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject f2;
        TLObject f22;
        uif uifVar;
        int i;
        byte b = 2;
        byte b2 = 25;
        ArrayList arrayList = null;
        byte b3 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                qif qifVar = (qif) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = qifVar.d2;
                arrayList2.clear();
                qifVar.p2 = -1;
                if (tLObject instanceof fid) {
                    fid fidVar = (fid) tLObject;
                    gg7 w1 = gg7.w1(qifVar.a);
                    w1.o4(fidVar.users, false);
                    w1.h4(fidVar.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<bnc> arrayList3 = fidVar.my_results;
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        bnc bncVar = arrayList3.get(i3);
                        i3++;
                        long n = nth.n(bncVar);
                        if (!hashSet.contains(Long.valueOf(n)) && (f22 = w1.f2(n)) != null) {
                            arrayList2.add(f22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<bnc> arrayList4 = fidVar.results;
                    int size2 = arrayList4.size();
                    while (i2 < size2) {
                        bnc bncVar2 = arrayList4.get(i2);
                        i2++;
                        long n2 = nth.n(bncVar2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (f2 = w1.f2(n2)) != null) {
                            arrayList2.add(f2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                qifVar.c1(true, true);
                return;
            case 1:
                zif zifVar = (zif) this.b;
                zifVar.a((sca) this.c);
                if (!zifVar.l || (uifVar = zifVar.m) == null) {
                    return;
                }
                uifVar.run();
                return;
            case 2:
                zif zifVar2 = (zif) this.b;
                ajf ajfVar = (ajf) this.c;
                zifVar2.l = false;
                ajfVar.dismiss();
                return;
            case 3:
                zif zifVar3 = (zif) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                StringBuilder sb = new StringBuilder("@");
                String str = zifVar3.d;
                sb.append(str);
                String sb2 = sb.toString();
                boolean v = iif.v(tLObject2 instanceof s8d ? (s8d) tLObject2 : null);
                bf bfVar = new bf(3, zifVar3.f, zifVar3.a);
                boolean[] zArr = new boolean[1];
                int i4 = zifVar3.b;
                r95 r95Var = new r95(zArr, bfVar, v, zifVar3, tLObject2, sb2);
                n6e n6eVar = new n6e();
                n6eVar.username = str;
                n6eVar.peer = gg7.r1(tLObject2);
                bfVar.setOnCancelListener(new xg(zArr, zifVar3, ConnectionsManager.getInstance(i4).sendRequest(n6eVar, new h65(r95Var, b3), 1024)));
                bfVar.r(300L);
                return;
            case 4:
                zif zifVar4 = (zif) this.b;
                fjd fjdVar = (fjd) this.c;
                c F = c.F(zifVar4.b);
                String str2 = "@" + zifVar4.d;
                long C = F.C();
                long j = fjdVar.amount;
                if (C < j) {
                    bjf.k().t(rf6.a0(null, null, 2131749476, c.t(fjdVar.amount, false)), null).j();
                    return;
                }
                t75 t75Var = new t75(fjdVar.nft_address, j, fjdVar.payload, null, 3);
                bf bfVar2 = new bf(3, zifVar4.f, zifVar4.a);
                F.w0(t75Var, new ge(bfVar2, b), new qv0(bfVar2, zifVar4, t75Var, str2, false, (byte) 24), new nif(bfVar2, str2, (byte) 5));
                return;
            case 5:
                bf bfVar3 = (bf) this.b;
                String str3 = (String) this.c;
                bfVar3.dismiss();
                c50.w(rf6.a0(null, null, 2131750406, str3), bjf.k(), R.raw.contact_check, 36);
                return;
            case 6:
                c50.w(rf6.a0(null, null, 2131750422, (String) this.b, (String) this.c), bjf.k(), R.raw.contact_check, 36);
                return;
            case 7:
                wea weaVar = (wea) this.b;
                ib6 ib6Var = (ib6) this.c;
                if (weaVar.a instanceof h2) {
                    ib6Var.cancel(false);
                    return;
                }
                return;
            case 8:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 9:
                ((VideoAds) this.b).lambda$show$16((yjf) this.c);
                return;
            case 10:
                ((VideoAds) this.b).lambda$showPremium$19((gq8) this.c);
                return;
            case 11:
                lh5.V0((Context) this.b, null, (i63) this.c, null);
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
                pmf pmfVar = (pmf) this.b;
                omf omfVar = (omf) this.c;
                pmfVar.getClass();
                try {
                    omfVar.run();
                    return;
                } catch (Exception e) {
                    pmfVar.b(e);
                    return;
                }
            case 16:
                bof bofVar = (bof) this.b;
                n74 n74Var = (n74) this.c;
                Throwable cause = n74Var.getCause();
                if ((cause instanceof rq6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    qe4.g(n74Var, true);
                    qe4.d("av1 codec failed, we think this codec is not supported");
                    gg7.g1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = bof.u0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList5 = bofVar.S;
                    if (arrayList5 != null) {
                        int i5 = 0;
                        while (i5 < arrayList5.size()) {
                            ynf ynfVar = (ynf) arrayList5.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList6 = ynfVar.d;
                                if (i6 < arrayList6.size()) {
                                    aof aofVar = (aof) arrayList6.get(i6);
                                    if (!TextUtils.isEmpty(aofVar.m) && !bof.D0(aofVar.m)) {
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
                    bofVar.S = arrayList;
                    if (arrayList != null) {
                        bofVar.j0(arrayList, bofVar.T);
                        return;
                    }
                    return;
                }
                TextureView textureView = bofVar.n;
                if (textureView == null || ((bofVar.I || !(cause instanceof tq6)) && !(cause instanceof yib))) {
                    bofVar.N.onError(bofVar, n74Var);
                    return;
                }
                bofVar.I = true;
                if (bofVar.d != null) {
                    ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                    if (viewGroup != null) {
                        int indexOfChild = viewGroup.indexOfChild(bofVar.n);
                        viewGroup.removeView(bofVar.n);
                        viewGroup.addView(bofVar.n, indexOfChild);
                    }
                    uq3 uq3Var = bofVar.b;
                    if (uq3Var != null) {
                        uq3Var.postRunnable(new u8f(bofVar, b2));
                        return;
                    }
                    bofVar.d.T0(bofVar.n);
                    bofVar.d.v1(bofVar.n);
                    ArrayList arrayList7 = bofVar.S;
                    if (arrayList7 != null) {
                        bofVar.j0(arrayList7, bofVar.T);
                    } else {
                        boolean z = bofVar.a0;
                        Uri uri = bofVar.W;
                        String str4 = bofVar.Y;
                        if (z) {
                            bofVar.k0(uri, str4, bofVar.X, bofVar.Z);
                        } else {
                            bofVar.i0(uri, str4);
                        }
                    }
                    bofVar.g0();
                    return;
                }
                return;
            case 17:
                ((bof) ((dq9) this.b).f).O.t0(true, (float[]) this.c);
                return;
            case 18:
                dof dofVar = (dof) this.b;
                String[] strArr = (String[]) this.c;
                if (dofVar.j == null || dofVar.i != strArr) {
                    return;
                }
                long[] p = cf6.p(strArr);
                dofVar.j.f(p[0], p[1], true);
                return;
            case 19:
                dof dofVar2 = (dof) this.b;
                if (dofVar2.b == ((qab) this.c) && dofVar2.d) {
                    dofVar2.n();
                    return;
                }
                return;
            case 20:
                xc9 xc9Var = (xc9) this.b;
                xk2 xk2Var = (xk2) this.c;
                nof nofVar = (nof) xc9Var.c;
                String str5 = pjf.a;
                ((y74) nofVar).a.G.Y(xk2Var);
                return;
            case 21:
                xc9 xc9Var2 = (xc9) this.b;
                dpf dpfVar = (dpf) this.c;
                nof nofVar2 = (nof) xc9Var2.c;
                String str6 = pjf.a;
                e84 e84Var = ((y74) nofVar2).a;
                e84Var.k0 = dpfVar;
                e84Var.m.e(25, new sa3(dpfVar));
                return;
            case 22:
                xc9 xc9Var3 = (xc9) this.b;
                Exception exc = (Exception) this.c;
                nof nofVar3 = (nof) xc9Var3.c;
                String str7 = pjf.a;
                ua3 ua3Var = ((y74) nofVar3).a.s;
                cl U = ua3Var.U();
                ua3Var.V(U, 1030, new wn2(U, exc, (byte) 22));
                return;
            case 23:
                xc9 xc9Var4 = (xc9) this.b;
                String str8 = (String) this.c;
                nof nofVar4 = (nof) xc9Var4.c;
                String str9 = pjf.a;
                ua3 ua3Var2 = ((y74) nofVar4).a.s;
                cl U2 = ua3Var2.U();
                ua3Var2.V(U2, 1019, new wn2(U2, str8, (byte) 29));
                return;
            case 24:
                sof sofVar = (sof) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                le4.I(sofVar.H);
                pm.h3(new nif(sofVar, le4.L(document), b2));
                return;
            case 25:
                sof sofVar2 = (sof) this.b;
                sofVar2.r = (File) this.c;
                sofVar2.b();
                return;
            case 26:
                xof xofVar = (xof) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (xofVar.x != null) {
                        Bitmap bitmap2 = xofVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        xofVar.w = xofVar.x;
                    }
                    xofVar.x = bitmap;
                    Bitmap bitmap3 = xofVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    xofVar.K = bitmapShader;
                    bitmapShader.setLocalMatrix(xofVar.P);
                    xofVar.N.setShader(xofVar.K);
                    xofVar.invalidate();
                    int M = pm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = xofVar.getLayoutParams();
                    if (xofVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        xofVar.setVisibility(0);
                        xofVar.requestLayout();
                    }
                }
                xofVar.f = null;
                return;
            case 27:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 28:
                ssf ssfVar = (ssf) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                ssfVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                otf otfVar = ssfVar.w;
                if (otfVar != null) {
                    otfVar.d();
                    ssfVar.w = null;
                }
                nvf nvfVar = ssfVar.s;
                mvf mvfVar = nvfVar.d;
                mvfVar.a = null;
                int[] iArr = mvfVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    mvfVar.b = null;
                }
                nvfVar.e = null;
                ssfVar.M.release();
                if (ssfVar.r != null) {
                    ssfVar.c("eglBase detach and release.");
                    ssfVar.r.detachCurrent();
                    ssfVar.r.release();
                    ssfVar.r = null;
                }
                ssfVar.e.clear();
                countDownLatch.countDown();
                return;
            default:
                ssf ssfVar2 = (ssf) this.b;
                Looper looper = (Looper) this.c;
                ssfVar2.c("Quitting render thread.");
                looper.quit();
                return;
        }
    }
}
