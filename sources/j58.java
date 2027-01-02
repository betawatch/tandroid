// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.p;
import org.telegram.ui.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class j58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j58(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jlb O0;
        String a0;
        w31 I;
        b68 b68Var;
        b68 b68Var2;
        d9b d9bVar;
        u9b u9bVar;
        pr1 pr1Var;
        String str = "";
        byte b = 3;
        int i = 0;
        boolean z = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                bvb bvbVar = (bvb) this.c;
                mVar.V0(true, false);
                if (bvbVar == null) {
                    if (mVar.getParentActivity() != null) {
                        c58 c58Var = mVar.h0;
                        if (c58Var != null) {
                            pm.r(c58Var);
                            mVar.h0 = null;
                        }
                        mVar.p0();
                        break;
                    }
                } else if (bvbVar.text.startsWith("CODE_INVALID")) {
                    bv3 bv3Var = mVar.W;
                    try {
                        bv3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    pm.F3(2.5f, bv3Var, null);
                    bv3 bv3Var2 = mVar.W;
                    bv3Var2.a.setText("");
                    bv3Var2.setWillNotDraw(true);
                    break;
                } else if (bvbVar.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(bvbVar.text).intValue();
                    mVar.T0(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    mVar.T0(md6.M0(R.string.AppName, null), bvbVar.text);
                    break;
                }
                break;
            case 1:
                ((m) this.b).D0((fsd) this.c);
                break;
            case 2:
                m mVar2 = (m) this.b;
                a9c[] a9cVarArr = (a9c[]) this.c;
                Object parentActivity = mVar2.getParentActivity();
                Object obj = parentActivity;
                if (parentActivity == null) {
                    obj = a.b;
                }
                if (obj == null) {
                    obj = LaunchActivity.N1;
                }
                if (obj != null) {
                    mVar2.e1 = true;
                    mVar2.j1 = 1;
                    n0c n0cVar = mVar2.f1;
                    boolean z2 = n0cVar instanceof b1c;
                    boolean z3 = z2 && (((b1c) n0cVar).purpose instanceof x5c);
                    boolean z4 = z2 && (((b1c) n0cVar).purpose instanceof y5c);
                    if (!z2 && (b68Var2 = mVar2.d1) != null) {
                        b68Var2.c(1);
                    }
                    mVar2.p0();
                    if (z2 && (b68Var = mVar2.d1) != null) {
                        b68Var.c(mVar2.j1);
                    }
                    long l0 = mVar2.l0();
                    if (l0 > 0) {
                        str = hif.l(mVar2.getMessagesController().b2(Long.valueOf(l0)));
                    } else if (l0 < 0 && (O0 = mVar2.getMessagesController().O0(Long.valueOf(-l0))) != null) {
                        str = O0.title;
                    }
                    long k0 = mVar2.k0();
                    int i2 = z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M0 = z2 ? md6.M0(z4 ? 2131744509 : z3 ? 2131744517 : 2131744576, null) : null;
                    if (!z2) {
                        a0 = md6.a0(null, null, 2131746933, mVar2.V0[0], mVar2.u0);
                    } else if (z4) {
                        a0 = md6.H(',', "StarsGiveawaySentPopupInfo", (int) k0);
                    } else {
                        a0 = md6.K(z3 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) k0, ',', str);
                    }
                    SpannableStringBuilder X2 = pm.X2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        d41 b0 = d41.b0(T);
                        if (l0 == 0 || M0 == null || z4) {
                            String str2 = M0;
                            I = str2 != null ? b0.I(i2, str2, X2) : b0.Q(i2, 36, X2);
                        } else {
                            I = b0.L(i2, M0, X2, md6.M0(2131742899, null), new uc6(b, l0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (a9cVarArr[0] != null) {
                            m63 m63Var = new m63(mVar2, I, z3, a9cVarArr, (byte) 4);
                            c31 c31Var = I.e;
                            if (c31Var != null) {
                                c31Var.setOnClickListener(m63Var);
                            }
                        }
                        I.k(z4);
                        break;
                    }
                }
                break;
            case 3:
                m mVar3 = (m) this.b;
                vqd vqdVar = (vqd) this.c;
                xjf xjfVar = mVar3.h1;
                if (xjfVar != null) {
                    xjfVar.a(vqdVar);
                }
                mVar3.R0(false);
                mVar3.D0 = true;
                mVar3.V0(true, true);
                fw2 fw2Var = mVar3.r;
                if (fw2Var != null) {
                    fw2Var.setVisibility(0);
                }
                t7 t7Var = mVar3.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    mVar3.n.getContentView().setVisibility(4);
                }
                mVar3.getMessagesController().h4 = new st2((Object) mVar3, (Object) mVar3.getParentLayout(), (Object) mVar3.getParentActivity(), (byte) 21);
                WebView webView = mVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = mVar3.x;
                    String str3 = vqdVar.url;
                    mVar3.y = str3;
                    webView2.loadUrl(str3);
                }
                mVar3.e1 = true;
                mVar3.j1 = 3;
                b68 b68Var3 = mVar3.d1;
                if (b68Var3 != null) {
                    b68Var3.c(3);
                    break;
                }
                break;
            case 4:
                d78 d78Var = (d78) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    rd7 messagesController = d78Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    d78Var.getConnectionsManager().sendRequest((gzd) obj2, new w77(messagesController, (byte) 27));
                }
                break;
            case 5:
                f98 f98Var = (f98) this.b;
                yh5 yh5Var = (yh5) this.c;
                f98Var.removeView(yh5Var);
                if (f98Var.H1 == yh5Var) {
                    f98Var.H1 = null;
                    break;
                }
                break;
            case 6:
                f98 f98Var2 = (f98) this.b;
                e9b D = e9b.D((Activity) this.c, f98Var2.g2);
                x40 x40Var = f98Var2.q2;
                long j = (x40Var == null || (u9bVar = (u9b) x40Var.c) == null) ? 0L : u9bVar.currentPosition;
                File f = f98Var2.s1.f();
                i0d i0dVar = f98Var2.s1.a;
                s5b s5bVar = new s5b();
                s5bVar.n = true;
                s5bVar.t = kdi.a(i0dVar);
                int i3 = s5bVar.a;
                s5bVar.q = rd7.w1(i3).C1(i0dVar.dialogId);
                s5bVar.r = i0dVar.id;
                s5bVar.s = i0dVar.caption;
                s5bVar.L = f;
                s5bVar.M = false;
                s5bVar.k0 = 720;
                s5bVar.l0 = 1280;
                if (kdi.a(i0dVar) instanceof zec) {
                    s5bVar.K = false;
                    if (f != null) {
                        s5bVar.h(f.getAbsolutePath());
                    }
                } else if (kdi.a(i0dVar) instanceof kec) {
                    s5bVar.K = true;
                    if (kdi.a(i0dVar).document != null && kdi.a(i0dVar).document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < kdi.a(i0dVar).document.attributes.size()) {
                                esb esbVar = kdi.a(i0dVar).document.attributes.get(i4);
                                if (esbVar instanceof psb) {
                                    s5bVar.k0 = esbVar.w;
                                    s5bVar.l0 = esbVar.h;
                                    s5bVar.i = esbVar.duration;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                    if (kdi.a(i0dVar).document != null) {
                        String str4 = i0dVar.firstFramePath;
                        if (str4 != null) {
                            s5bVar.N = str4;
                        } else if (kdi.a(i0dVar).document.thumbs != null) {
                            for (int i5 = 0; i5 < kdi.a(i0dVar).document.thumbs.size(); i5++) {
                                qnc qncVar = kdi.a(i0dVar).document.thumbs.get(i5);
                                if (qncVar instanceof znc) {
                                    s5bVar.O = uo5.B(null, qncVar.bytes);
                                } else {
                                    sc4.I(i3);
                                    File M = sc4.M(qncVar, null, true, true);
                                    if (M != null && M.exists()) {
                                        s5bVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                s5bVar.z();
                s5bVar.e(i0dVar);
                y8b d = a9b.d(f98Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (rd7.w1(i6).B2()) {
                        kzg.b(i6);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (d9bVar = D.n) != null && d9bVar.getParent() == null) {
                            pm.x3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = s5bVar;
                        la1.a(i6, s5bVar);
                        s5b s5bVar2 = D.O1;
                        D.S1 = (s5bVar2 == null || !s5bVar2.K) ? 0 : 1;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            float M2 = pm.M(100.0f);
                            Point point = pm.q;
                            rectF.set(0.0f, M2, point.x, pm.M(100.0f) + point.y);
                            D.K = pm.M(8.0f);
                        }
                        D.r.c();
                        s8b s8bVar = D.l0;
                        boolean z5 = D.N;
                        s8bVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        pm.i2(D.b);
                        s5b s5bVar3 = D.O1;
                        if (s5bVar3 != null) {
                            D.g1.setText(s5bVar3.C0);
                        }
                        D.K(new n7b(D, (byte) 19), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new r78(f98Var2, (byte) 12);
                D.V = new f55(f98Var2, D, b2);
                break;
            case 7:
                ((n9b) ((a98) this.b).x.u1).h(new gn8(((v9b) this.c).f, 14, false));
                break;
            case 8:
                ((ic8) this.b).s((Bitmap) this.c);
                break;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                e53 e53Var = (e53) this.c;
                Drawable[] drawableArr = PhotoViewer.m9;
                pf5.V0(photoViewer.I, photoViewer.o4, e53Var, null);
                break;
            case 10:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                ge8 ge8Var = (ge8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (ge8Var.getWindow() != null) {
                    ge8Var.s0(true);
                    ku1 ku1Var = photoViewer2.n4;
                    if (ku1Var != null && (pr1Var = ku1Var.e0) != null) {
                        pr1Var.R0(false);
                        break;
                    }
                }
                break;
            case 11:
                tbf tbfVar = (tbf) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.m9;
                tbfVar.a(bitmap);
                break;
            case 12:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                te8 te8Var = (te8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                te8Var.e.h();
                te8Var.c.postRunnable(new ph6(b));
                photoViewer3.i0.removeView(photoViewer3.R1);
                break;
            case 13:
                tn tnVar = (tn) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                ArrayList arrayList2 = tnVar.h;
                qn qnVar = tnVar.n;
                if (qnVar != null) {
                    arrayList2.add(qnVar);
                }
                qn qnVar2 = tnVar.r;
                if (qnVar2 != null) {
                    arrayList2.add(qnVar2);
                }
                qn qnVar3 = tnVar.s;
                if (qnVar3 != null) {
                    arrayList2.add(qnVar3);
                }
                tnVar.n = new qn(bitmap2);
                tnVar.r = null;
                tnVar.s = null;
                tnVar.t();
                break;
            case 14:
                ie8 ie8Var = (ie8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ie8Var.c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                lf8 lf8Var = photoViewer4.I2;
                if (lf8Var != null) {
                    lf8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 15:
                pe8 pe8Var = (pe8) this.b;
                aof aofVar = (aof) this.c;
                if (aofVar.U() > 0 && aofVar.S() >= aofVar.U() - 590) {
                    pe8Var.a.i0.invalidate();
                    break;
                }
                break;
            case 16:
                p pVar = (p) this.b;
                te8 te8Var2 = (te8) this.c;
                te8Var2.e.h();
                te8Var2.c.postRunnable(new ph6(b));
                try {
                    pVar.b.i0.removeView(te8Var2);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 17:
                s sVar = (s) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                sVar.r.y7.d();
                animatorSet.start();
                break;
            case 18:
                s sVar2 = (s) this.b;
                rf8 rf8Var = (rf8) this.c;
                sVar2.r.u4 = false;
                if (!rf8Var.s) {
                    rf8Var.a.t0(false, true);
                    break;
                }
                break;
            case 19:
                je8 je8Var = (je8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (je8Var.b.r4 == runnable) {
                    runnable.run();
                    break;
                }
                break;
            case 20:
                ch8 ch8Var = (ch8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (ch8Var.a == surfaceTexture && ch8Var.getSurfaceTexture() == null) {
                    ch8Var.setSurfaceTexture(surfaceTexture);
                    break;
                }
                break;
            case 21:
                ((xof) this.b).h((bpf) this.c);
                break;
            case 22:
                tk8 tk8Var = (tk8) this.b;
                pm.g((String) this.c);
                tk8Var.b(true);
                break;
            case 23:
                tk8 tk8Var2 = (tk8) this.b;
                pm.g(n57.i0(((boc) this.c).text, false));
                tk8Var2.b(true);
                break;
            case 24:
                tk8 tk8Var3 = (tk8) this.b;
                byte[] bArr = (byte[]) this.c;
                u6a B = u6a.B(tk8Var3.L.K1);
                n57 n57Var = tk8Var3.L;
                if (n57Var != null && (n57.r1(n57Var) instanceof bfc)) {
                    long E0 = n57.E0(n57Var.k);
                    int j1 = n57Var.j1();
                    m8e m8eVar = new m8e();
                    m8eVar.peer = B.getMessagesController().n1(E0);
                    m8eVar.msg_id = j1;
                    m8eVar.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    kp3 kp3Var = Utilities.d;
                    Objects.requireNonNull(kp3Var);
                    connectionsManager.sendRequestTyped(m8eVar, new ce2(kp3Var, z ? 1 : 0), new uk8(B, (byte) 22));
                }
                tk8Var3.b(true);
                break;
            case 25:
                sa9 sa9Var = (sa9) this.b;
                va2 va2Var = (va2) this.c;
                sa9Var.getClass();
                va2Var.run();
                sa9Var.a.remove(va2Var);
                break;
            case 26:
                ul8 ul8Var = (ul8) this.b;
                TLObject tLObject = (TLObject) this.c;
                ul8Var.Q = false;
                if (tLObject instanceof etc) {
                    etc etcVar = (etc) tLObject;
                    ul8Var.d = etcVar;
                    if (etcVar.query_is_free) {
                        ul8Var.a(false);
                        break;
                    } else {
                        ul8Var.d();
                        ul8Var.c.j3.O(true);
                        break;
                    }
                }
                break;
            case 27:
                ((xjf) this.b).a((Bitmap) this.c);
                break;
            case 28:
                ((ro8) this.b).k((s5b) this.c);
                break;
            default:
                lu6 lu6Var = (lu6) this.b;
                s5b s5bVar4 = (s5b) this.c;
                ro8 ro8Var = (ro8) lu6Var.d;
                Bitmap bitmap3 = ro8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (s5bVar4.M0 == ro8Var.a) {
                        s5bVar4.M0 = null;
                    }
                    ro8Var.a = null;
                    ro8Var.invalidate();
                    break;
                }
                break;
        }
    }
}
