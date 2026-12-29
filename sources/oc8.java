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
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.p;
import org.telegram.ui.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oc8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bxb O0;
        String a0;
        o41 I;
        gd8 gd8Var;
        gd8 gd8Var2;
        qlb qlbVar;
        kmb kmbVar;
        ts1 ts1Var;
        String str = "";
        byte b = 3;
        int i = 0;
        boolean z = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                m mVar = (m) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                mVar.V0(true, false);
                if (tL_error == null) {
                    if (mVar.getParentActivity() != null) {
                        ic8 ic8Var = mVar.h0;
                        if (ic8Var != null) {
                            nm.r(ic8Var);
                            mVar.h0 = null;
                        }
                        mVar.q0();
                        break;
                    }
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    cy3 cy3Var = mVar.W;
                    try {
                        cy3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    nm.F3(2.5f, cy3Var, null);
                    cy3 cy3Var2 = mVar.W;
                    cy3Var2.a.setText("");
                    cy3Var2.setWillNotDraw(true);
                    break;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(tL_error.text).intValue();
                    mVar.T0(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                    break;
                } else {
                    mVar.T0(fj6.M0(R.string.AppName, null), tL_error.text);
                    break;
                }
                break;
            case 1:
                ((m) this.b).D0((gjd) this.c);
                break;
            case 2:
                m mVar2 = (m) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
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
                    c7c c7cVar = mVar2.f1;
                    boolean z2 = c7cVar instanceof q7c;
                    boolean z3 = z2 && (((q7c) c7cVar).purpose instanceof jbc);
                    boolean z4 = z2 && (((q7c) c7cVar).purpose instanceof kbc);
                    if (!z2 && (gd8Var2 = mVar2.d1) != null) {
                        gd8Var2.d(1);
                    }
                    mVar2.q0();
                    if (z2 && (gd8Var = mVar2.d1) != null) {
                        gd8Var.d(mVar2.j1);
                    }
                    long n0 = mVar2.n0();
                    if (n0 > 0) {
                        str = faf.l(mVar2.getMessagesController().b2(Long.valueOf(n0)));
                    } else if (n0 < 0 && (O0 = mVar2.getMessagesController().O0(Long.valueOf(-n0))) != null) {
                        str = O0.title;
                    }
                    long m0 = mVar2.m0();
                    int i2 = z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M0 = z2 ? fj6.M0(z4 ? 2131744512 : z3 ? 2131744520 : 2131744579, null) : null;
                    if (!z2) {
                        a0 = fj6.a0(null, null, 2131746933, mVar2.V0[0], mVar2.u0);
                    } else if (z4) {
                        a0 = fj6.H(',', "StarsGiveawaySentPopupInfo", (int) m0);
                    } else {
                        a0 = fj6.K(z3 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) m0, ',', str);
                    }
                    SpannableStringBuilder X2 = nm.X2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        v41 b0 = v41.b0(T);
                        if (n0 == 0 || M0 == null || z4) {
                            String str2 = M0;
                            I = str2 != null ? b0.I(i2, str2, X2) : b0.Q(i2, 36, X2);
                        } else {
                            I = b0.L(i2, M0, X2, fj6.M0(2131742963, null), new ni6(b, n0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (messageArr[0] != null) {
                            f93 f93Var = new f93(mVar2, I, z3, messageArr, (byte) 4);
                            t31 t31Var = I.e;
                            if (t31Var != null) {
                                t31Var.setOnClickListener(f93Var);
                            }
                        }
                        I.k(z4);
                        break;
                    }
                }
                break;
            case 3:
                m mVar3 = (m) this.b;
                bid bidVar = (bid) this.c;
                ubf ubfVar = mVar3.h1;
                if (ubfVar != null) {
                    ubfVar.a(bidVar);
                }
                mVar3.R0(false);
                mVar3.D0 = true;
                mVar3.V0(true, true);
                ty2 ty2Var = mVar3.r;
                if (ty2Var != null) {
                    ty2Var.setVisibility(0);
                }
                r7 r7Var = mVar3.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    mVar3.n.getContentView().setVisibility(4);
                }
                mVar3.getMessagesController().h4 = new fw2((Object) mVar3, (Object) mVar3.getParentLayout(), (Object) mVar3.getParentActivity(), (byte) 21);
                WebView webView = mVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = mVar3.x;
                    String str3 = bidVar.url;
                    mVar3.y = str3;
                    webView2.loadUrl(str3);
                }
                mVar3.e1 = true;
                mVar3.j1 = 3;
                gd8 gd8Var3 = mVar3.d1;
                if (gd8Var3 != null) {
                    gd8Var3.d(3);
                    break;
                }
                break;
            case 4:
                ne8 ne8Var = (ne8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    mk7 messagesController = ne8Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    ne8Var.getConnectionsManager().sendRequest((zpd) obj2, new re7(messagesController, (byte) 27));
                }
                break;
            case 5:
                tg8 tg8Var = (tg8) this.b;
                an5 an5Var = (an5) this.c;
                tg8Var.removeView(an5Var);
                if (tg8Var.H1 == an5Var) {
                    tg8Var.H1 = null;
                    break;
                }
                break;
            case 6:
                tg8 tg8Var2 = (tg8) this.b;
                rlb D = rlb.D((Activity) this.c, tg8Var2.g2);
                d50 d50Var = tg8Var2.q2;
                long j = (d50Var == null || (kmbVar = (kmb) d50Var.c) == null) ? 0L : kmbVar.currentPosition;
                File f = tg8Var2.s1.f();
                TL_stories.StoryItem storyItem = tg8Var2.s1.a;
                fib fibVar = new fib();
                fibVar.n = true;
                fibVar.t = storyItem.media;
                int i3 = fibVar.a;
                fibVar.q = mk7.w1(i3).C1(storyItem.dialogId);
                fibVar.r = storyItem.id;
                fibVar.s = storyItem.caption;
                fibVar.L = f;
                fibVar.M = false;
                fibVar.k0 = 720;
                fibVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    fibVar.K = false;
                    if (f != null) {
                        fibVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    fibVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < storyItem.media.document.attributes.size()) {
                                u0c u0cVar = storyItem.media.document.attributes.get(i4);
                                if (u0cVar instanceof b1c) {
                                    fibVar.k0 = u0cVar.w;
                                    fibVar.l0 = u0cVar.h;
                                    fibVar.i = u0cVar.duration;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str4 = storyItem.firstFramePath;
                        if (str4 != null) {
                            fibVar.N = str4;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < storyItem.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    fibVar.O = zt5.B(null, photoSize.bytes);
                                } else {
                                    pg4.I(i3);
                                    File M = pg4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        fibVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                fibVar.z();
                fibVar.e(storyItem);
                llb d = nlb.d(tg8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (mk7.w1(i6).B2()) {
                        csg.b(i6);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (qlbVar = D.n) != null && qlbVar.getParent() == null) {
                            nm.x3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = fibVar;
                        gb1.a(i6, fibVar);
                        fib fibVar2 = D.O1;
                        D.S1 = (fibVar2 == null || !fibVar2.K) ? 0 : 1;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            float M2 = nm.M(100.0f);
                            Point point = nm.q;
                            rectF.set(0.0f, M2, point.x, nm.M(100.0f) + point.y);
                            D.K = nm.M(8.0f);
                        }
                        D.r.c();
                        flb flbVar = D.l0;
                        boolean z5 = D.N;
                        flbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        nm.i2(D.b);
                        fib fibVar3 = D.O1;
                        if (fibVar3 != null) {
                            D.g1.setText(fibVar3.C0);
                        }
                        D.K(new bkb(D, (byte) 20), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new bf8(tg8Var2, (byte) 12);
                D.V = new x95(tg8Var2, D, b2);
                break;
            case 7:
                ((cmb) ((og8) this.b).x.u1).h(new dv8(((lmb) this.c).f, 14, false));
                break;
            case 8:
                ((wj8) this.b).s((Bitmap) this.c);
                break;
            case 9:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                y73 y73Var = (y73) this.c;
                Drawable[] drawableArr = PhotoViewer.m9;
                nk5.V0(photoViewer.I, photoViewer.o4, y73Var, null);
                break;
            case 10:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                vl8 vl8Var = (vl8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (vl8Var.getWindow() != null) {
                    vl8Var.s0(true);
                    yv1 yv1Var = photoViewer2.n4;
                    if (yv1Var != null && (ts1Var = yv1Var.e0) != null) {
                        ts1Var.Q0(false);
                        break;
                    }
                }
                break;
            case 11:
                k3f k3fVar = (k3f) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.m9;
                k3fVar.a(bitmap);
                break;
            case 12:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                im8 im8Var = (im8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.m9;
                im8Var.e.h();
                im8Var.c.postRunnable(new ln6(b));
                photoViewer3.i0.removeView(photoViewer3.R1);
                break;
            case 13:
                rn rnVar = (rn) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.m9;
                ArrayList arrayList2 = rnVar.h;
                on onVar = rnVar.n;
                if (onVar != null) {
                    arrayList2.add(onVar);
                }
                on onVar2 = rnVar.r;
                if (onVar2 != null) {
                    arrayList2.add(onVar2);
                }
                on onVar3 = rnVar.s;
                if (onVar3 != null) {
                    arrayList2.add(onVar3);
                }
                rnVar.n = new on(bitmap2);
                rnVar.r = null;
                rnVar.s = null;
                rnVar.t();
                break;
            case 14:
                xl8 xl8Var = (xl8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = xl8Var.c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                an8 an8Var = photoViewer4.I2;
                if (an8Var != null) {
                    an8Var.setOutlineProvider(null);
                    break;
                }
                break;
            case 15:
                em8 em8Var = (em8) this.b;
                yff yffVar = (yff) this.c;
                if (yffVar.U() > 0 && yffVar.S() >= yffVar.U() - 590) {
                    em8Var.a.i0.invalidate();
                    break;
                }
                break;
            case 16:
                p pVar = (p) this.b;
                im8 im8Var2 = (im8) this.c;
                im8Var2.e.h();
                im8Var2.c.postRunnable(new ln6(b));
                try {
                    pVar.b.i0.removeView(im8Var2);
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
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
                gn8 gn8Var = (gn8) this.c;
                sVar2.r.u4 = false;
                if (!gn8Var.s) {
                    gn8Var.a.t0(false, true);
                    break;
                }
                break;
            case 19:
                yl8 yl8Var = (yl8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (yl8Var.b.r4 == runnable) {
                    runnable.run();
                    break;
                }
                break;
            case 20:
                qo8 qo8Var = (qo8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (qo8Var.a == surfaceTexture && qo8Var.getSurfaceTexture() == null) {
                    qo8Var.setSurfaceTexture(surfaceTexture);
                    break;
                }
                break;
            case 21:
                ((wgf) this.b).e((ahf) this.c);
                break;
            case 22:
                ns8 ns8Var = (ns8) this.b;
                nm.g((String) this.c);
                ns8Var.b(true);
                break;
            case 23:
                ns8 ns8Var2 = (ns8) this.b;
                nm.g(dc7.i0(((TLRPC.PollAnswer) this.c).text, false));
                ns8Var2.b(true);
                break;
            case 24:
                ns8 ns8Var3 = (ns8) this.b;
                byte[] bArr = (byte[]) this.c;
                oha B = oha.B(ns8Var3.L.K1);
                dc7 dc7Var = ns8Var3.L;
                if (dc7Var != null && (dc7.r1(dc7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long E0 = dc7.E0(dc7Var.k);
                    int j1 = dc7Var.j1();
                    gzd gzdVar = new gzd();
                    gzdVar.peer = B.getMessagesController().n1(E0);
                    gzdVar.msg_id = j1;
                    gzdVar.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    js3 js3Var = Utilities.d;
                    Objects.requireNonNull(js3Var);
                    connectionsManager.sendRequestTyped(gzdVar, new jg2(js3Var, z ? 1 : 0), new ps8(B, (byte) 22));
                }
                ns8Var3.b(true);
                break;
            case 25:
                nk4 nk4Var = (nk4) this.b;
                xc2 xc2Var = (xc2) this.c;
                nk4Var.getClass();
                xc2Var.run();
                ((HashMap) nk4Var.a).remove(xc2Var);
                break;
            case 26:
                rt8 rt8Var = (rt8) this.b;
                TLObject tLObject = (TLObject) this.c;
                rt8Var.Q = false;
                if (tLObject instanceof dpc) {
                    dpc dpcVar = (dpc) tLObject;
                    rt8Var.d = dpcVar;
                    if (dpcVar.query_is_free) {
                        rt8Var.a(false);
                        break;
                    } else {
                        rt8Var.d();
                        rt8Var.c.j3.O(true);
                        break;
                    }
                }
                break;
            case 27:
                ((ubf) this.b).a((Bitmap) this.c);
                break;
            case 28:
                ((tw8) this.b).k((fib) this.c);
                break;
            default:
                cc7 cc7Var = (cc7) this.b;
                fib fibVar4 = (fib) this.c;
                tw8 tw8Var = (tw8) cc7Var.d;
                Bitmap bitmap3 = tw8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (fibVar4.M0 == tw8Var.a) {
                        fibVar4.M0 = null;
                    }
                    tw8Var.a = null;
                    tw8Var.invalidate();
                    break;
                }
                break;
        }
    }
}
