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
import org.telegram.ui.Wallet.c;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mif implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mif(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLObject f2;
        TLObject f22;
        tif tifVar;
        int i;
        byte b = 2;
        byte b2 = 25;
        ArrayList arrayList = null;
        byte b3 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                pif pifVar = (pif) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList2 = pifVar.d2;
                arrayList2.clear();
                pifVar.p2 = -1;
                if (tLObject instanceof jid) {
                    jid jidVar = (jid) tLObject;
                    rd7 w1 = rd7.w1(pifVar.a);
                    w1.o4(jidVar.users, false);
                    w1.h4(jidVar.chats, false);
                    HashSet hashSet = new HashSet();
                    ArrayList<ylc> arrayList3 = jidVar.my_results;
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        ylc ylcVar = arrayList3.get(i3);
                        i3++;
                        long n = pth.n(ylcVar);
                        if (!hashSet.contains(Long.valueOf(n)) && (f22 = w1.f2(n)) != null) {
                            arrayList2.add(f22);
                            hashSet.add(Long.valueOf(n));
                        }
                    }
                    ArrayList<ylc> arrayList4 = jidVar.results;
                    int size2 = arrayList4.size();
                    while (i2 < size2) {
                        ylc ylcVar2 = arrayList4.get(i2);
                        i2++;
                        long n2 = pth.n(ylcVar2);
                        if (!hashSet.contains(Long.valueOf(n2)) && (f2 = w1.f2(n2)) != null) {
                            arrayList2.add(f2);
                            hashSet.add(Long.valueOf(n2));
                        }
                    }
                }
                pifVar.c1(true, true);
                return;
            case 1:
                yif yifVar = (yif) this.b;
                yifVar.a((m7g) this.c);
                if (!yifVar.l || (tifVar = yifVar.m) == null) {
                    return;
                }
                tifVar.run();
                return;
            case 2:
                yif yifVar2 = (yif) this.b;
                zif zifVar = (zif) this.c;
                yifVar2.l = false;
                zifVar.dismiss();
                return;
            case 3:
                yif yifVar3 = (yif) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                StringBuilder sb = new StringBuilder("@");
                String str = yifVar3.d;
                sb.append(str);
                String sb2 = sb.toString();
                boolean v = hif.v(tLObject2 instanceof w8d ? (w8d) tLObject2 : null);
                bf bfVar = new bf(3, yifVar3.f, yifVar3.a);
                boolean[] zArr = new boolean[1];
                int i4 = yifVar3.b;
                v75 v75Var = new v75(zArr, bfVar, v, yifVar3, tLObject2, sb2);
                s6e s6eVar = new s6e();
                s6eVar.username = str;
                s6eVar.peer = rd7.r1(tLObject2);
                bfVar.setOnCancelListener(new ah(zArr, yifVar3, ConnectionsManager.getInstance(i4).sendRequest(s6eVar, new l45(v75Var, b3), 1024)));
                bfVar.r(300L);
                return;
            case 4:
                yif yifVar4 = (yif) this.b;
                jjd jjdVar = (jjd) this.c;
                c F = c.F(yifVar4.b);
                String str2 = "@" + yifVar4.d;
                long C = F.C();
                long j = jjdVar.amount;
                if (C < j) {
                    ajf.k().t(md6.a0(null, null, 2131749476, c.t(jjdVar.amount, false)), null).j();
                    return;
                }
                x55 x55Var = new x55(jjdVar.nft_address, j, jjdVar.payload, null, 3);
                bf bfVar2 = new bf(3, yifVar4.f, yifVar4.a);
                F.w0(x55Var, new ge(bfVar2, b), new mv0(bfVar2, yifVar4, x55Var, str2, false, (byte) 24), new mif(bfVar2, str2, (byte) 5));
                return;
            case 5:
                bf bfVar3 = (bf) this.b;
                String str3 = (String) this.c;
                bfVar3.dismiss();
                b50.w(md6.a0(null, null, 2131750406, str3), ajf.k(), R.raw.contact_check, 36);
                return;
            case 6:
                b50.w(md6.a0(null, null, 2131750422, (String) this.b, (String) this.c), ajf.k(), R.raw.contact_check, 36);
                return;
            case 7:
                kaa kaaVar = (kaa) this.b;
                f96 f96Var = (f96) this.c;
                if (kaaVar.a instanceof h2) {
                    f96Var.cancel(false);
                    return;
                }
                return;
            case 8:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 9:
                ((VideoAds) this.b).lambda$show$16((xjf) this.c);
                return;
            case 10:
                ((VideoAds) this.b).lambda$showPremium$19((gn8) this.c);
                return;
            case 11:
                pf5.V0((Context) this.b, null, (d53) this.c, null);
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
                aof aofVar = (aof) this.b;
                v54 v54Var = (v54) this.c;
                Throwable cause = v54Var.getCause();
                if ((cause instanceof lo6) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    xc4.g(v54Var, true);
                    xc4.d("av1 codec failed, we think this codec is not supported");
                    rd7.g1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = aof.u0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList5 = aofVar.S;
                    if (arrayList5 != null) {
                        int i5 = 0;
                        while (i5 < arrayList5.size()) {
                            xnf xnfVar = (xnf) arrayList5.get(i5);
                            int i6 = 0;
                            while (true) {
                                ArrayList arrayList6 = xnfVar.d;
                                if (i6 < arrayList6.size()) {
                                    znf znfVar = (znf) arrayList6.get(i6);
                                    if (!TextUtils.isEmpty(znfVar.m) && !aof.D0(znfVar.m)) {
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
                    aofVar.S = arrayList;
                    if (arrayList != null) {
                        aofVar.j0(arrayList, aofVar.T);
                        return;
                    }
                    return;
                }
                TextureView textureView = aofVar.n;
                if (textureView == null || ((aofVar.I || !(cause instanceof no6)) && !(cause instanceof qdb))) {
                    aofVar.N.onError(aofVar, v54Var);
                    return;
                }
                aofVar.I = true;
                if (aofVar.d != null) {
                    ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                    if (viewGroup != null) {
                        int indexOfChild = viewGroup.indexOfChild(aofVar.n);
                        viewGroup.removeView(aofVar.n);
                        viewGroup.addView(aofVar.n, indexOfChild);
                    }
                    lp3 lp3Var = aofVar.b;
                    if (lp3Var != null) {
                        lp3Var.postRunnable(new t9f(aofVar, (byte) 24));
                        return;
                    }
                    aofVar.d.T0(aofVar.n);
                    aofVar.d.v1(aofVar.n);
                    ArrayList arrayList7 = aofVar.S;
                    if (arrayList7 != null) {
                        aofVar.j0(arrayList7, aofVar.T);
                    } else {
                        boolean z = aofVar.a0;
                        Uri uri = aofVar.W;
                        String str4 = aofVar.Y;
                        if (z) {
                            aofVar.k0(uri, str4, aofVar.X, aofVar.Z);
                        } else {
                            aofVar.i0(uri, str4);
                        }
                    }
                    aofVar.g0();
                    return;
                }
                return;
            case 17:
                ((aof) ((xl9) this.b).f).O.t0(true, (float[]) this.c);
                return;
            case 18:
                cof cofVar = (cof) this.b;
                String[] strArr = (String[]) this.c;
                if (cofVar.j == null || cofVar.i != strArr) {
                    return;
                }
                long[] p = xc6.p(strArr);
                cofVar.j.f(p[0], p[1], true);
                return;
            case 19:
                cof cofVar2 = (cof) this.b;
                if (cofVar2.b == ((j5b) this.c) && cofVar2.d) {
                    cofVar2.n();
                    return;
                }
                return;
            case 20:
                lq8 lq8Var = (lq8) this.b;
                bk2 bk2Var = (bk2) this.c;
                mof mofVar = (mof) lq8Var.c;
                String str5 = ojf.a;
                ((g64) mofVar).a.G.X(bk2Var);
                return;
            case 21:
                lq8 lq8Var2 = (lq8) this.b;
                bpf bpfVar = (bpf) this.c;
                mof mofVar2 = (mof) lq8Var2.c;
                String str6 = ojf.a;
                m64 m64Var = ((g64) mofVar2).a;
                m64Var.k0 = bpfVar;
                m64Var.m.e(25, new n93(bpfVar));
                return;
            case 22:
                lq8 lq8Var3 = (lq8) this.b;
                Exception exc = (Exception) this.c;
                mof mofVar3 = (mof) lq8Var3.c;
                String str7 = ojf.a;
                p93 p93Var = ((g64) mofVar3).a.s;
                cl U = p93Var.U();
                p93Var.V(U, 1030, new an2(U, exc, (byte) 22));
                return;
            case 23:
                lq8 lq8Var4 = (lq8) this.b;
                String str8 = (String) this.c;
                mof mofVar4 = (mof) lq8Var4.c;
                String str9 = ojf.a;
                p93 p93Var2 = ((g64) mofVar4).a.s;
                cl U2 = p93Var2.U();
                p93Var2.V(U2, 1019, new an2(U2, str8, (byte) 29));
                return;
            case 24:
                rof rofVar = (rof) this.b;
                dsb dsbVar = (dsb) this.c;
                sc4.I(rofVar.H);
                pm.h3(new mif(rofVar, sc4.L(dsbVar), b2));
                return;
            case 25:
                rof rofVar2 = (rof) this.b;
                rofVar2.r = (File) this.c;
                rofVar2.b();
                return;
            case 26:
                vof vofVar = (vof) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (vofVar.x != null) {
                        Bitmap bitmap2 = vofVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        vofVar.w = vofVar.x;
                    }
                    vofVar.x = bitmap;
                    Bitmap bitmap3 = vofVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    vofVar.K = bitmapShader;
                    bitmapShader.setLocalMatrix(vofVar.P);
                    vofVar.N.setShader(vofVar.K);
                    vofVar.invalidate();
                    int M = pm.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = vofVar.getLayoutParams();
                    if (vofVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        vofVar.setVisibility(0);
                        vofVar.requestLayout();
                    }
                }
                vofVar.f = null;
                return;
            case 27:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 28:
                qsf qsfVar = (qsf) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                qsfVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                mtf mtfVar = qsfVar.w;
                if (mtfVar != null) {
                    mtfVar.d();
                    qsfVar.w = null;
                }
                lvf lvfVar = qsfVar.s;
                kvf kvfVar = lvfVar.d;
                kvfVar.a = null;
                int[] iArr = kvfVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    kvfVar.b = null;
                }
                lvfVar.e = null;
                qsfVar.M.release();
                if (qsfVar.r != null) {
                    qsfVar.c("eglBase detach and release.");
                    qsfVar.r.detachCurrent();
                    qsfVar.r.release();
                    qsfVar.r = null;
                }
                qsfVar.e.clear();
                countDownLatch.countDown();
                return;
            default:
                qsf qsfVar2 = (qsf) this.b;
                Looper looper = (Looper) this.c;
                qsfVar2.c("Quitting render thread.");
                looper.quit();
                return;
        }
    }
}
