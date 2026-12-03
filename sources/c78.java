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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c78(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0690  */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0633  */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        String G;
        ?? r12;
        String a0;
        e S;
        t31 I;
        z78 z78Var;
        z78 z78Var2;
        mhb mhbVar;
        fib fibVar;
        ns1 ns1Var;
        sp4 sp4Var;
        sp4 sp4Var2;
        byte b = 21;
        byte b2 = 2;
        Object obj = null;
        int i = 0;
        boolean z = false;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                pVar.N0(true, false);
                if (tL_error == null) {
                    if (pVar.getParentActivity() != null) {
                        w68 w68Var = pVar.e0;
                        if (w68Var != null) {
                            ol.r(w68Var);
                            pVar.e0 = null;
                        }
                        pVar.i0();
                        return;
                    }
                    return;
                }
                if (tL_error.text.startsWith("CODE_INVALID")) {
                    pw3 pw3Var = pVar.T;
                    try {
                        pw3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ol.B3(2.5f, pw3Var, null);
                    pw3 pw3Var2 = pVar.T;
                    pw3Var2.a.setText("");
                    pw3Var2.setWillNotDraw(true);
                    return;
                }
                if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                    pVar.L0(of6.M0(R.string.AppName, null), tL_error.text);
                    return;
                }
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    c = 0;
                    G = of6.G(intValue, "Seconds", new Object[0]);
                } else {
                    c = 0;
                    G = of6.G(intValue / 60, "Minutes", new Object[0]);
                }
                String M0 = of6.M0(R.string.AppName, null);
                Object[] objArr = new Object[1];
                objArr[c] = G;
                pVar.L0(M0, of6.a0("FloodWaitTime", null, 2131750638, objArr));
                return;
            case 1:
                ((p) this.b).v0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
            case 2:
                p pVar2 = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                String str = "";
                Object parentActivity = pVar2.getParentActivity();
                Object obj2 = parentActivity;
                if (parentActivity == null) {
                    obj2 = a.b;
                }
                if (obj2 == null) {
                    obj2 = LaunchActivity.H1;
                }
                if (obj2 == null) {
                    return;
                }
                pVar2.b1 = true;
                pVar2.g1 = 1;
                TLRPC.InputInvoice inputInvoice = pVar2.c1;
                boolean z2 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                boolean z3 = z2 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                boolean z4 = z2 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                if (!z2 && (z78Var2 = pVar2.a1) != null) {
                    z78Var2.c(1);
                }
                pVar2.i0();
                if (z2 && (z78Var = pVar2.a1) != null) {
                    z78Var.c(pVar2.g1);
                }
                long f0 = pVar2.f0();
                if (f0 > 0) {
                    str = lhc.l(pVar2.getMessagesController().X1(Long.valueOf(f0)));
                } else if (f0 < 0) {
                    char c2 = 0;
                    TLRPC.Chat M02 = pVar2.getMessagesController().M0(Long.valueOf(-f0));
                    r12 = c2;
                    if (M02 != null) {
                        str = M02.title;
                        r12 = c2;
                    }
                    long e0 = pVar2.e0();
                    int i2 = !z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M03 = z2 ? null : of6.M0(z4 ? 2131744735 : z3 ? 2131744743 : 2131744802, null);
                    if (z2) {
                        String str2 = pVar2.S0[r12];
                        String str3 = pVar2.r0;
                        Object[] objArr2 = new Object[2];
                        objArr2[r12] = str2;
                        objArr2[1] = str3;
                        a0 = of6.a0(null, null, 2131747115, objArr2);
                    } else if (z4) {
                        a0 = of6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                    } else {
                        String str4 = z3 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo";
                        Object[] objArr3 = new Object[1];
                        objArr3[r12] = str;
                        a0 = of6.K(str4, (int) e0, ',', objArr3);
                    }
                    SpannableStringBuilder T2 = ol.T2(a0);
                    S = LaunchActivity.S();
                    if (S == null) {
                        b41 b0 = b41.b0(S);
                        if (f0 == 0 || M03 == null || z4) {
                            String str5 = M03;
                            I = str5 != null ? b0.I(i2, str5, T2) : b0.Q(i2, 36, T2);
                        } else {
                            I = b0.L(i2, M03, T2, of6.M0(2131743190, null), new p37(b2, f0));
                        }
                        boolean z5 = r12;
                        t31 t31Var = I;
                        t31Var.s = z5;
                        t31Var.j = 5000;
                        if (messageArr[z5 ? 1 : 0] != null) {
                            d93 d93Var = new d93(pVar2, t31Var, z3, messageArr, (byte) 3);
                            x21 x21Var = t31Var.e;
                            if (x21Var != null) {
                                x21Var.setOnClickListener(d93Var);
                            }
                        }
                        t31Var.k(z4);
                        return;
                    }
                    return;
                }
                r12 = 0;
                long e02 = pVar2.e0();
                int i22 = !z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z2) {
                }
                if (z2) {
                }
                SpannableStringBuilder T22 = ol.T2(a0);
                S = LaunchActivity.S();
                if (S == null) {
                }
                break;
            case 3:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                pic picVar = pVar3.e1;
                if (picVar != null) {
                    picVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.J0(false);
                pVar3.A0 = true;
                pVar3.N0(true, true);
                ty2 ty2Var = pVar3.r;
                if (ty2Var != null) {
                    ty2Var.setVisibility(0);
                }
                r7 r7Var = pVar3.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().c4 = new bw2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), b);
                WebView webView = pVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar3.x;
                    String str6 = tL_payments_paymentVerificationNeeded.url;
                    pVar3.y = str6;
                    webView2.loadUrl(str6);
                }
                pVar3.b1 = true;
                pVar3.g1 = 3;
                z78 z78Var3 = pVar3.a1;
                if (z78Var3 != null) {
                    z78Var3.c(3);
                    return;
                }
                return;
            case 4:
                nb8 nb8Var = (nb8) this.b;
                ek5 ek5Var = (ek5) this.c;
                nb8Var.removeView(ek5Var);
                if (nb8Var.X1 == ek5Var) {
                    nb8Var.X1 = null;
                    return;
                }
                return;
            case 5:
                nb8 nb8Var2 = (nb8) this.b;
                nhb D = nhb.D((Activity) this.c, nb8Var2.w2);
                z30 z30Var = nb8Var2.G2;
                long j = (z30Var == null || (fibVar = (fib) z30Var.c) == null) ? 0L : fibVar.currentPosition;
                File f = nb8Var2.I1.f();
                TL_stories.StoryItem storyItem = nb8Var2.I1.a;
                vdb vdbVar = new vdb();
                vdbVar.n = true;
                vdbVar.t = storyItem.media;
                int i3 = vdbVar.a;
                vdbVar.q = yg7.s1(i3).y1(storyItem.dialogId);
                vdbVar.r = storyItem.id;
                vdbVar.s = storyItem.caption;
                vdbVar.L = f;
                vdbVar.M = false;
                vdbVar.k0 = 720;
                vdbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    vdbVar.K = false;
                    if (f != null) {
                        vdbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    vdbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i4);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    vdbVar.k0 = documentAttribute.w;
                                    vdbVar.l0 = documentAttribute.h;
                                    vdbVar.i = documentAttribute.duration;
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                    TLRPC.Document document2 = storyItem.media.document;
                    if (document2 != null) {
                        String str7 = storyItem.firstFramePath;
                        if (str7 != null) {
                            vdbVar.N = str7;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < storyItem.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    vdbVar.O = br5.B(null, photoSize.bytes);
                                } else {
                                    pe4.H(i3);
                                    File L = pe4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        vdbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                vdbVar.z();
                vdbVar.e(storyItem);
                ghb d = ihb.d(nb8Var2.D0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (yg7.s1(i6).w2()) {
                        i5.b(i6);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (mhbVar = D.n) != null && mhbVar.getParent() == null) {
                            ol.t3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = vdbVar;
                        tfb.a(i6, vdbVar);
                        vdb vdbVar2 = D.L1;
                        D.P1 = (vdbVar2 == null || !vdbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M = ol.M(100.0f);
                            Point point = ol.q;
                            rectF.set(0.0f, M, point.x, ol.M(100.0f) + point.y);
                            D.H = ol.M(8.0f);
                        }
                        D.r.c();
                        ahb ahbVar = D.i0;
                        boolean z6 = D.K;
                        ahbVar.setBackgroundColor((z6 || !z6) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        ol.f2(D.b);
                        vdb vdbVar3 = D.L1;
                        if (vdbVar3 != null) {
                            D.d1.setText(vdbVar3.C0);
                        }
                        D.K(new wfb(D, (byte) 20), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new t98(nb8Var2, (byte) 12);
                D.S = new v55(nb8Var2, D, b3);
                return;
            case 6:
                ((xhb) ((hb8) this.b).x.K1).h(new cq8(((gib) this.c).f, 14, false));
                return;
            case 7:
                ((ve8) this.b).s((Bitmap) this.c);
                return;
            case 8:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                w73 w73Var = (w73) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                qh5.U0(photoViewer.F, photoViewer.l4, w73Var, null);
                return;
            case 9:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                vg8 vg8Var = (vg8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (vg8Var.getWindow() != null) {
                    vg8Var.r0(true);
                    bw1 bw1Var = photoViewer2.k4;
                    if (bw1Var == null || (ns1Var = bw1Var.a0) == null) {
                        return;
                    }
                    ns1Var.N0(false);
                    return;
                }
                return;
            case 10:
                pac pacVar = (pac) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                pacVar.a(bitmap);
                return;
            case 11:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                ih8 ih8Var = (ih8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                ih8Var.e.h();
                ih8Var.c.postRunnable(new qk6(b3));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 12:
                sm smVar = (sm) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                ArrayList arrayList = smVar.h;
                pm pmVar = smVar.n;
                if (pmVar != null) {
                    arrayList.add(pmVar);
                }
                pm pmVar2 = smVar.r;
                if (pmVar2 != null) {
                    arrayList.add(pmVar2);
                }
                pm pmVar3 = smVar.s;
                if (pmVar3 != null) {
                    arrayList.add(pmVar3);
                }
                smVar.n = new pm(bitmap2);
                smVar.r = null;
                smVar.s = null;
                smVar.t();
                return;
            case 13:
                xg8 xg8Var = (xg8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = xg8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                bi8 bi8Var = photoViewer4.F2;
                if (bi8Var != null) {
                    bi8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 14:
                eh8 eh8Var = (eh8) this.b;
                llc llcVar = (llc) this.c;
                if (llcVar.U() <= 0 || llcVar.S() < llcVar.U() - 590) {
                    return;
                }
                eh8Var.a.f0.invalidate();
                return;
            case 15:
                s sVar = (s) this.b;
                ih8 ih8Var2 = (ih8) this.c;
                ih8Var2.e.h();
                ih8Var2.c.postRunnable(new qk6(b3));
                try {
                    sVar.b.f0.removeView(ih8Var2);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 16:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.r7.d();
                animatorSet.start();
                return;
            case 17:
                v vVar2 = (v) this.b;
                hi8 hi8Var = (hi8) this.c;
                vVar2.r.r4 = false;
                if (hi8Var.s) {
                    return;
                }
                hi8Var.a.v0(false, true);
                return;
            case 18:
                yg8 yg8Var = (yg8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (yg8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                sj8 sj8Var = (sj8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (sj8Var.a == surfaceTexture && sj8Var.getSurfaceTexture() == null) {
                    sj8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 20:
                on8 on8Var = (on8) this.b;
                ol.g((String) this.c);
                on8Var.b(true);
                return;
            case 21:
                on8 on8Var2 = (on8) this.b;
                ol.g(s87.h0(((TLRPC.PollAnswer) this.c).text, false));
                on8Var2.b(true);
                return;
            case 22:
                on8 on8Var3 = (on8) this.b;
                byte[] bArr = (byte[]) this.c;
                cda B = cda.B(on8Var3.I.K1);
                s87 s87Var = on8Var3.I;
                if (s87Var != null && (s87.m1(s87Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = s87.B0(s87Var.k);
                    int e1 = s87Var.e1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = e1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    uq3 uq3Var = Utilities.d;
                    Objects.requireNonNull(uq3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new fg2(uq3Var, z ? 1 : 0), new qn8(B, b));
                }
                on8Var3.b(true);
                return;
            case 23:
                fm2 fm2Var = (fm2) this.b;
                vc2 vc2Var = (vc2) this.c;
                fm2Var.getClass();
                vc2Var.run();
                fm2Var.a.remove(vc2Var);
                return;
            case 24:
                ro8 ro8Var = (ro8) this.b;
                TLObject tLObject = (TLObject) this.c;
                ro8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    ro8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        ro8Var.a(false);
                        return;
                    } else {
                        ro8Var.d();
                        ro8Var.c.g3.O(true);
                        return;
                    }
                }
                return;
            case 25:
                ((pic) this.b).a((Bitmap) this.c);
                return;
            case 26:
                ((sr8) this.b).k((vdb) this.c);
                return;
            case 27:
                no3 no3Var = (no3) this.b;
                vdb vdbVar4 = (vdb) this.c;
                sr8 sr8Var = (sr8) no3Var.d;
                Bitmap bitmap3 = sr8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (vdbVar4.M0 == sr8Var.a) {
                        vdbVar4.M0 = null;
                    }
                    sr8Var.a = null;
                    sr8Var.invalidate();
                    return;
                }
                return;
            case 28:
                cs8 cs8Var = (cs8) this.b;
                as8 as8Var = (as8) this.c;
                synchronized (cs8Var.a) {
                    if (cs8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) cs8Var.d.get(as8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList2.get(i7);
                            i7++;
                            if (((bs8) obj3).a != null) {
                                yr8 yr8Var = (yr8) cs8Var.c.get(as8Var);
                                if (yr8Var != null) {
                                    sp4Var2 = yr8Var.a;
                                } else {
                                    byte b4 = 19;
                                    if (cs8Var.a()) {
                                        try {
                                            f66 c3 = cs8Var.h.a.c(as8Var.a, as8Var.b);
                                            c3.b();
                                            sp4Var = new sp4(c3, obj, b4);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                ue4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused2) {
                                            }
                                            sp4Var = new sp4(obj, e2, b4);
                                        }
                                        synchronized (cs8Var.a) {
                                            if (cs8Var.f) {
                                                return;
                                            }
                                            if (yr8Var == null && ((Throwable) sp4Var.c) == null) {
                                                cs8Var.c(as8Var, sp4Var);
                                            }
                                            ArrayList arrayList3 = (ArrayList) cs8Var.d.remove(as8Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i < size2) {
                                                    Object obj4 = arrayList3.get(i);
                                                    i++;
                                                    bs8 bs8Var = (bs8) obj4;
                                                    try {
                                                        zr8 zr8Var = bs8Var.a;
                                                        bs8Var.a = null;
                                                        if (zr8Var != null) {
                                                            zr8Var.a(sp4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            ue4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused3) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    sp4Var2 = new sp4(obj, cs8Var.n, b4);
                                }
                                sp4Var = sp4Var2;
                                synchronized (cs8Var.a) {
                                }
                            }
                        }
                    }
                    cs8Var.d.remove(as8Var);
                    return;
                }
            default:
                ((PrivacyControlActivity) this.b).I0((TLObject) this.c);
                return;
        }
    }
}
