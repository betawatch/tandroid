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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;
import org.telegram.ui.v;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l68(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Chat M0;
        String a0;
        h31 I;
        j78 j78Var;
        j78 j78Var2;
        tgb tgbVar;
        mhb mhbVar;
        as1 as1Var;
        ap4 ap4Var;
        ap4 ap4Var2;
        byte b = 21;
        byte b2 = 19;
        Object obj = null;
        int i = 0;
        boolean z = false;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ((p) this.b).u0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 1:
                p pVar = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                String str = "";
                Object parentActivity = pVar.getParentActivity();
                Object obj2 = parentActivity;
                if (parentActivity == null) {
                    obj2 = a.b;
                }
                if (obj2 == null) {
                    obj2 = LaunchActivity.H1;
                }
                if (obj2 != null) {
                    pVar.b1 = true;
                    pVar.g1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar.c1;
                    boolean z2 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    boolean z3 = z2 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                    boolean z4 = z2 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                    if (!z2 && (j78Var2 = pVar.a1) != null) {
                        j78Var2.c(1);
                    }
                    pVar.h0();
                    if (z2 && (j78Var = pVar.a1) != null) {
                        j78Var.c(pVar.g1);
                    }
                    long e0 = pVar.e0();
                    if (e0 > 0) {
                        str = ogc.l(pVar.getMessagesController().X1(Long.valueOf(e0)));
                    } else if (e0 < 0 && (M0 = pVar.getMessagesController().M0(Long.valueOf(-e0))) != null) {
                        str = M0.title;
                    }
                    long d0 = pVar.d0();
                    int i2 = z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z2 ? ve6.M0(z4 ? 2131744741 : z3 ? 2131744749 : 2131744808, null) : null;
                    byte b4 = 2;
                    if (!z2) {
                        a0 = ve6.a0(null, null, 2131747120, pVar.S0[0], pVar.r0);
                    } else if (z4) {
                        a0 = ve6.H(',', "StarsGiveawaySentPopupInfo", (int) d0);
                    } else {
                        a0 = ve6.K(z3 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) d0, ',', str);
                    }
                    SpannableStringBuilder T2 = gl.T2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        p31 b0 = p31.b0(S);
                        if (e0 == 0 || M02 == null || z4) {
                            String str2 = M02;
                            I = str2 != null ? b0.I(i2, str2, T2) : b0.Q(i2, 36, T2);
                        } else {
                            I = b0.L(i2, M02, T2, ve6.M0(2131743196, null), new x27(b4, e0));
                        }
                        h31 h31Var = I;
                        h31Var.s = false;
                        h31Var.j = 5000;
                        if (messageArr[0] != null) {
                            k83 k83Var = new k83(pVar, h31Var, z3, messageArr, (byte) 3);
                            l21 l21Var = h31Var.e;
                            if (l21Var != null) {
                                l21Var.setOnClickListener(k83Var);
                            }
                        }
                        h31Var.k(z4);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                p pVar2 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                shc shcVar = pVar2.e1;
                if (shcVar != null) {
                    shcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar2.I0(false);
                pVar2.A0 = true;
                pVar2.M0(true, true);
                ay2 ay2Var = pVar2.r;
                if (ay2Var != null) {
                    ay2Var.setVisibility(0);
                }
                r7 r7Var = pVar2.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    pVar2.n.getContentView().setVisibility(4);
                }
                pVar2.getMessagesController().c4 = new iv2(pVar2, pVar2.getParentLayout(), pVar2.getParentActivity(), b);
                WebView webView = pVar2.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar2.x;
                    String str3 = tL_payments_paymentVerificationNeeded.url;
                    pVar2.y = str3;
                    webView2.loadUrl(str3);
                }
                pVar2.b1 = true;
                pVar2.g1 = 3;
                j78 j78Var3 = pVar2.a1;
                if (j78Var3 != null) {
                    j78Var3.c(3);
                    return;
                }
                return;
            case 3:
                xa8 xa8Var = (xa8) this.b;
                lj5 lj5Var = (lj5) this.c;
                xa8Var.removeView(lj5Var);
                if (xa8Var.T1 == lj5Var) {
                    xa8Var.T1 = null;
                    return;
                }
                return;
            case 4:
                xa8 xa8Var2 = (xa8) this.b;
                ugb D = ugb.D((Activity) this.c, xa8Var2.s2);
                m30 m30Var = xa8Var2.C2;
                long j = (m30Var == null || (mhbVar = (mhb) m30Var.c) == null) ? 0L : mhbVar.currentPosition;
                File f = xa8Var2.E1.f();
                TL_stories.StoryItem storyItem = xa8Var2.E1.a;
                cdb cdbVar = new cdb();
                cdbVar.n = true;
                cdbVar.t = storyItem.media;
                int i3 = cdbVar.a;
                cdbVar.q = fg7.s1(i3).y1(storyItem.dialogId);
                cdbVar.r = storyItem.id;
                cdbVar.s = storyItem.caption;
                cdbVar.L = f;
                cdbVar.M = false;
                cdbVar.k0 = 720;
                cdbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    cdbVar.K = false;
                    if (f != null) {
                        cdbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    cdbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i4);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    cdbVar.k0 = documentAttribute.w;
                                    cdbVar.l0 = documentAttribute.h;
                                    cdbVar.i = documentAttribute.duration;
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
                            cdbVar.N = str4;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < storyItem.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    cdbVar.O = iq5.B(null, photoSize.bytes);
                                } else {
                                    vd4.H(i3);
                                    File L = vd4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        cdbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                cdbVar.z();
                cdbVar.e(storyItem);
                ngb d = pgb.d(xa8Var2.z0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (fg7.s1(i6).x2()) {
                        i5.b(i6);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (tgbVar = D.n) != null && tgbVar.getParent() == null) {
                            gl.t3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = cdbVar;
                        afb.a(i6, cdbVar);
                        cdb cdbVar2 = D.L1;
                        D.P1 = (cdbVar2 == null || !cdbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M = gl.M(100.0f);
                            Point point = gl.q;
                            rectF.set(0.0f, M, point.x, gl.M(100.0f) + point.y);
                            D.H = gl.M(8.0f);
                        }
                        D.r.c();
                        hgb hgbVar = D.i0;
                        boolean z5 = D.K;
                        hgbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        gl.f2(D.b);
                        cdb cdbVar3 = D.L1;
                        if (cdbVar3 != null) {
                            D.d1.setText(cdbVar3.C0);
                        }
                        D.K(new dfb(D, b2), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new d98(xa8Var2, (byte) 12);
                D.S = new c55(xa8Var2, D, b3);
                return;
            case 5:
                ((ehb) ((ra8) this.b).x.G1).h(new np8(((nhb) this.c).f, 14, false));
                return;
            case 6:
                ((fe8) this.b).s((Bitmap) this.c);
                return;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                d73 d73Var = (d73) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                xg5.U0(photoViewer.F, photoViewer.l4, d73Var, null);
                return;
            case 8:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                fg8 fg8Var = (fg8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (fg8Var.getWindow() != null) {
                    fg8Var.r0(true);
                    ov1 ov1Var = photoViewer2.k4;
                    if (ov1Var == null || (as1Var = ov1Var.a0) == null) {
                        return;
                    }
                    as1Var.N0(false);
                    return;
                }
                return;
            case 9:
                u9c u9cVar = (u9c) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                u9cVar.a(bitmap);
                return;
            case 10:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                sg8 sg8Var = (sg8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                sg8Var.e.h();
                sg8Var.c.postRunnable(new xj6(b3));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 11:
                km kmVar = (km) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                ArrayList arrayList = kmVar.h;
                hm hmVar = kmVar.n;
                if (hmVar != null) {
                    arrayList.add(hmVar);
                }
                hm hmVar2 = kmVar.r;
                if (hmVar2 != null) {
                    arrayList.add(hmVar2);
                }
                hm hmVar3 = kmVar.s;
                if (hmVar3 != null) {
                    arrayList.add(hmVar3);
                }
                kmVar.n = new hm(bitmap2);
                kmVar.r = null;
                kmVar.s = null;
                kmVar.t();
                return;
            case 12:
                hg8 hg8Var = (hg8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = hg8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                lh8 lh8Var = photoViewer4.F2;
                if (lh8Var != null) {
                    lh8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 13:
                og8 og8Var = (og8) this.b;
                okc okcVar = (okc) this.c;
                if (okcVar.U() <= 0 || okcVar.S() < okcVar.U() - 590) {
                    return;
                }
                og8Var.a.f0.invalidate();
                return;
            case 14:
                s sVar = (s) this.b;
                sg8 sg8Var2 = (sg8) this.c;
                sg8Var2.e.h();
                sg8Var2.c.postRunnable(new xj6(b3));
                try {
                    sVar.b.f0.removeView(sg8Var2);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 15:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.r7.d();
                animatorSet.start();
                return;
            case 16:
                v vVar2 = (v) this.b;
                rh8 rh8Var = (rh8) this.c;
                vVar2.r.r4 = false;
                if (rh8Var.s) {
                    return;
                }
                rh8Var.a.v0(false, true);
                return;
            case 17:
                ig8 ig8Var = (ig8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (ig8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                bj8 bj8Var = (bj8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (bj8Var.a == surfaceTexture && bj8Var.getSurfaceTexture() == null) {
                    bj8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 19:
                zm8 zm8Var = (zm8) this.b;
                gl.g((String) this.c);
                zm8Var.b(true);
                return;
            case 20:
                zm8 zm8Var2 = (zm8) this.b;
                gl.g(a87.h0(((TLRPC.PollAnswer) this.c).text, false));
                zm8Var2.b(true);
                return;
            case 21:
                zm8 zm8Var3 = (zm8) this.b;
                byte[] bArr = (byte[]) this.c;
                nca B = nca.B(zm8Var3.I.K1);
                a87 a87Var = zm8Var3.I;
                if (a87Var != null && (a87.m1(a87Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = a87.B0(a87Var.k);
                    int e1 = a87Var.e1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = e1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    aq3 aq3Var = Utilities.d;
                    Objects.requireNonNull(aq3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new sf2(aq3Var, z ? 1 : 0), new bn8(B, b));
                }
                zm8Var3.b(true);
                return;
            case 22:
                re9 re9Var = (re9) this.b;
                jc2 jc2Var = (jc2) this.c;
                re9Var.getClass();
                jc2Var.run();
                re9Var.a.remove(jc2Var);
                return;
            case 23:
                co8 co8Var = (co8) this.b;
                TLObject tLObject = (TLObject) this.c;
                co8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    co8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        co8Var.a(false);
                        return;
                    } else {
                        co8Var.d();
                        co8Var.c.g3.O(true);
                        return;
                    }
                }
                return;
            case 24:
                ((shc) this.b).a((Bitmap) this.c);
                return;
            case 25:
                ((dr8) this.b).k((cdb) this.c);
                return;
            case 26:
                vn3 vn3Var = (vn3) this.b;
                cdb cdbVar4 = (cdb) this.c;
                dr8 dr8Var = (dr8) vn3Var.d;
                Bitmap bitmap3 = dr8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (cdbVar4.M0 == dr8Var.a) {
                        cdbVar4.M0 = null;
                    }
                    dr8Var.a = null;
                    dr8Var.invalidate();
                    return;
                }
                return;
            case 27:
                nr8 nr8Var = (nr8) this.b;
                lr8 lr8Var = (lr8) this.c;
                synchronized (nr8Var.a) {
                    if (nr8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) nr8Var.d.get(lr8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList2.get(i7);
                            i7++;
                            if (((mr8) obj3).a != null) {
                                jr8 jr8Var = (jr8) nr8Var.c.get(lr8Var);
                                if (jr8Var != null) {
                                    ap4Var2 = jr8Var.a;
                                } else {
                                    if (nr8Var.a()) {
                                        try {
                                            m56 c = nr8Var.h.a.c(lr8Var.a, lr8Var.b);
                                            c.b();
                                            ap4Var = new ap4(c, obj, b2);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                ae4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            ap4Var = new ap4(obj, e2, b2);
                                        }
                                        synchronized (nr8Var.a) {
                                            if (nr8Var.f) {
                                                return;
                                            }
                                            if (jr8Var == null && ((Throwable) ap4Var.c) == null) {
                                                nr8Var.c(lr8Var, ap4Var);
                                            }
                                            ArrayList arrayList3 = (ArrayList) nr8Var.d.remove(lr8Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i < size2) {
                                                    Object obj4 = arrayList3.get(i);
                                                    i++;
                                                    mr8 mr8Var = (mr8) obj4;
                                                    try {
                                                        kr8 kr8Var = mr8Var.a;
                                                        mr8Var.a = null;
                                                        if (kr8Var != null) {
                                                            kr8Var.a(ap4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            ae4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    ap4Var2 = new ap4(obj, nr8Var.n, b2);
                                }
                                ap4Var = ap4Var2;
                                synchronized (nr8Var.a) {
                                }
                            }
                        }
                    }
                    nr8Var.d.remove(lr8Var);
                    return;
                }
            case 28:
                ((PrivacyControlActivity) this.b).H0((TLObject) this.c);
                return;
            default:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.A0();
                    return;
                }
                return;
        }
    }
}
