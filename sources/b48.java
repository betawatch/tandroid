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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;
import org.telegram.ui.v;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b48(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:333:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0642  */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r8;
        String a0;
        e S;
        w21 I;
        y48 y48Var;
        y48 y48Var2;
        ieb iebVar;
        bfb bfbVar;
        pr1 pr1Var;
        rn4 rn4Var;
        rn4 rn4Var2;
        byte b = 20;
        Object obj = null;
        int i = 0;
        boolean z = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((p) this.b).t0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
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
                if (obj2 == null) {
                    return;
                }
                pVar.b1 = true;
                pVar.g1 = 1;
                TLRPC.InputInvoice inputInvoice = pVar.c1;
                boolean z2 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                boolean z3 = z2 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                boolean z4 = z2 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                if (!z2 && (y48Var2 = pVar.a1) != null) {
                    y48Var2.c(1);
                }
                pVar.g0();
                if (z2 && (y48Var = pVar.a1) != null) {
                    y48Var.c(pVar.g1);
                }
                long d0 = pVar.d0();
                if (d0 > 0) {
                    str = cec.l(pVar.getMessagesController().X1(Long.valueOf(d0)));
                } else if (d0 < 0) {
                    boolean z5 = false;
                    TLRPC.Chat M0 = pVar.getMessagesController().M0(Long.valueOf(-d0));
                    r8 = z5;
                    if (M0 != null) {
                        str = M0.title;
                        r8 = z5;
                    }
                    long c0 = pVar.c0();
                    int i2 = !z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z2 ? null : sc6.M0(z4 ? 2131744741 : z3 ? 2131744749 : 2131744808, null);
                    byte b3 = 2;
                    if (z2) {
                        String str2 = pVar.S0[r8];
                        String str3 = pVar.r0;
                        Object[] objArr = new Object[2];
                        objArr[r8] = str2;
                        objArr[1] = str3;
                        a0 = sc6.a0(null, null, 2131747120, objArr);
                    } else if (z4) {
                        a0 = sc6.H(',', "StarsGiveawaySentPopupInfo", (int) c0);
                    } else {
                        String str4 = z3 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo";
                        Object[] objArr2 = new Object[1];
                        objArr2[r8] = str;
                        a0 = sc6.K(str4, (int) c0, ',', objArr2);
                    }
                    SpannableStringBuilder T2 = gl.T2(a0);
                    S = LaunchActivity.S();
                    if (S == null) {
                        e31 b0 = e31.b0(S);
                        if (d0 == 0 || M02 == null || z4) {
                            String str5 = M02;
                            I = str5 != null ? b0.I(i2, str5, T2) : b0.Q(i2, 36, T2);
                        } else {
                            I = b0.L(i2, M02, T2, sc6.M0(2131743196, null), new x07(b3, d0));
                        }
                        w21 w21Var = I;
                        w21Var.s = r8;
                        w21Var.j = 5000;
                        if (messageArr[r8] != null) {
                            n73 n73Var = new n73(pVar, w21Var, z3, messageArr, (byte) 3);
                            a21 a21Var = w21Var.e;
                            if (a21Var != null) {
                                a21Var.setOnClickListener(n73Var);
                            }
                        }
                        w21Var.k(z4);
                        return;
                    }
                    return;
                }
                r8 = 0;
                long c02 = pVar.c0();
                int i22 = !z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z2) {
                }
                byte b32 = 2;
                if (z2) {
                }
                SpannableStringBuilder T22 = gl.T2(a0);
                S = LaunchActivity.S();
                if (S == null) {
                }
                break;
            case 2:
                p pVar2 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                gfc gfcVar = pVar2.e1;
                if (gfcVar != null) {
                    gfcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar2.I0(false);
                pVar2.A0 = true;
                pVar2.M0(true, true);
                fx2 fx2Var = pVar2.r;
                if (fx2Var != null) {
                    fx2Var.setVisibility(0);
                }
                r7 r7Var = pVar2.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    pVar2.n.getContentView().setVisibility(4);
                }
                pVar2.getMessagesController().c4 = new ou2((Object) pVar2, (Object) pVar2.getParentLayout(), (Object) pVar2.getParentActivity(), (byte) 21);
                WebView webView = pVar2.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar2.x;
                    String str6 = tL_payments_paymentVerificationNeeded.url;
                    pVar2.y = str6;
                    webView2.loadUrl(str6);
                }
                pVar2.b1 = true;
                pVar2.g1 = 3;
                y48 y48Var3 = pVar2.a1;
                if (y48Var3 != null) {
                    y48Var3.c(3);
                    return;
                }
                return;
            case 3:
                m88 m88Var = (m88) this.b;
                jh5 jh5Var = (jh5) this.c;
                m88Var.removeView(jh5Var);
                if (m88Var.N1 == jh5Var) {
                    m88Var.N1 = null;
                    return;
                }
                return;
            case 4:
                m88 m88Var2 = (m88) this.b;
                jeb D = jeb.D((Activity) this.c, m88Var2.m2);
                c30 c30Var = m88Var2.w2;
                long j = (c30Var == null || (bfbVar = (bfb) c30Var.c) == null) ? 0L : bfbVar.currentPosition;
                File f = m88Var2.y1.f();
                TL_stories.StoryItem storyItem = m88Var2.y1.a;
                rab rabVar = new rab();
                rabVar.n = true;
                rabVar.t = storyItem.media;
                int i3 = rabVar.a;
                rabVar.q = ce7.s1(i3).y1(storyItem.dialogId);
                rabVar.r = storyItem.id;
                rabVar.s = storyItem.caption;
                rabVar.L = f;
                rabVar.M = false;
                rabVar.k0 = 720;
                rabVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    rabVar.K = false;
                    if (f != null) {
                        rabVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    rabVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i4);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    rabVar.k0 = documentAttribute.w;
                                    rabVar.l0 = documentAttribute.h;
                                    rabVar.i = documentAttribute.duration;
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
                            rabVar.N = str7;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < storyItem.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    rabVar.O = ho5.B(null, photoSize.bytes);
                                } else {
                                    tc4.H(i3);
                                    File K = tc4.K(photoSize, null, true, true);
                                    if (K != null && K.exists()) {
                                        rabVar.N = K.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                rabVar.z();
                rabVar.e(storyItem);
                ceb d = eeb.d(m88Var2.t0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (ce7.s1(i6).x2()) {
                        i5.b(i6);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.C2 = false;
                        if (windowManager != null && (iebVar = D.n) != null && iebVar.getParent() == null) {
                            gl.t3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = rabVar;
                        qcb.a(i6, rabVar);
                        rab rabVar2 = D.L1;
                        D.P1 = (rabVar2 == null || !rabVar2.K) ? 0 : 1;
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
                        wdb wdbVar = D.i0;
                        boolean z6 = D.K;
                        wdbVar.setBackgroundColor((z6 || !z6) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        gl.f2(D.b);
                        rab rabVar3 = D.L1;
                        if (rabVar3 != null) {
                            D.d1.setText(rabVar3.C0);
                        }
                        D.K(new tcb(D, (byte) 18), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new t68(m88Var2, (byte) 12);
                D.S = new h35(m88Var2, D, b2);
                return;
            case 5:
                ((teb) ((h88) this.b).x.A1).h(new an8(((cfb) this.c).f, 14, false));
                return;
            case 6:
                ((vb8) this.b).s((Bitmap) this.c);
                return;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                g63 g63Var = (g63) this.c;
                Drawable[] drawableArr = PhotoViewer.d9;
                ve5.a1(photoViewer.F, photoViewer.l4, g63Var, null);
                return;
            case 8:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                td8 td8Var = (td8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.d9;
                if (td8Var.getWindow() != null) {
                    td8Var.w0(true);
                    cv1 cv1Var = photoViewer2.k4;
                    if (cv1Var == null || (pr1Var = cv1Var.a0) == null) {
                        return;
                    }
                    pr1Var.N0(false);
                    return;
                }
                return;
            case 9:
                i7c i7cVar = (i7c) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.d9;
                i7cVar.a(bitmap);
                return;
            case 10:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                ge8 ge8Var = (ge8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.d9;
                ge8Var.e.h();
                ge8Var.c.postRunnable(new uh6(b2));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 11:
                km kmVar = (km) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.d9;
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
                vd8 vd8Var = (vd8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = vd8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                ze8 ze8Var = photoViewer4.F2;
                if (ze8Var != null) {
                    ze8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 13:
                ce8 ce8Var = (ce8) this.b;
                bic bicVar = (bic) this.c;
                if (bicVar.U() <= 0 || bicVar.S() < bicVar.U() - 590) {
                    return;
                }
                ce8Var.a.f0.invalidate();
                return;
            case 14:
                s sVar = (s) this.b;
                ge8 ge8Var2 = (ge8) this.c;
                ge8Var2.e.h();
                ge8Var2.c.postRunnable(new uh6(b2));
                try {
                    sVar.b.f0.removeView(ge8Var2);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 15:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.q7.d();
                animatorSet.start();
                return;
            case 16:
                v vVar2 = (v) this.b;
                ff8 ff8Var = (ff8) this.c;
                vVar2.r.r4 = false;
                if (ff8Var.s) {
                    return;
                }
                ff8Var.a.v0(false, true);
                return;
            case 17:
                pg8 pg8Var = (pg8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (pg8Var.a == surfaceTexture && pg8Var.getSurfaceTexture() == null) {
                    pg8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 18:
                lk8 lk8Var = (lk8) this.b;
                gl.g((String) this.c);
                lk8Var.b(true);
                return;
            case 19:
                lk8 lk8Var2 = (lk8) this.b;
                gl.g(y57.h0(((TLRPC.PollAnswer) this.c).text, false));
                lk8Var2.b(true);
                return;
            case 20:
                lk8 lk8Var3 = (lk8) this.b;
                byte[] bArr = (byte[]) this.c;
                eaa B = eaa.B(lk8Var3.I.K1);
                y57 y57Var = lk8Var3.I;
                if (y57Var != null && (y57.m1(y57Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = y57.B0(y57Var.k);
                    int e1 = y57Var.e1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = e1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    dp3 dp3Var = Utilities.d;
                    Objects.requireNonNull(dp3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new ye2(dp3Var, z ? 1 : 0), new jl8(B, b));
                }
                lk8Var3.b(true);
                return;
            case 21:
                gc9 gc9Var = (gc9) this.b;
                pb2 pb2Var = (pb2) this.c;
                gc9Var.getClass();
                pb2Var.run();
                gc9Var.a.remove(pb2Var);
                return;
            case 22:
                ol8 ol8Var = (ol8) this.b;
                TLObject tLObject = (TLObject) this.c;
                ol8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    ol8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        ol8Var.a(false);
                        return;
                    } else {
                        ol8Var.d();
                        ol8Var.c.g3.O(true);
                        return;
                    }
                }
                return;
            case 23:
                ((gfc) this.b).a((Bitmap) this.c);
                return;
            case 24:
                ((ro8) this.b).k((rab) this.c);
                return;
            case 25:
                zm3 zm3Var = (zm3) this.b;
                rab rabVar4 = (rab) this.c;
                ro8 ro8Var = (ro8) zm3Var.d;
                Bitmap bitmap3 = ro8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (rabVar4.M0 == ro8Var.a) {
                        rabVar4.M0 = null;
                    }
                    ro8Var.a = null;
                    ro8Var.invalidate();
                    return;
                }
                return;
            case 26:
                bp8 bp8Var = (bp8) this.b;
                zo8 zo8Var = (zo8) this.c;
                synchronized (bp8Var.a) {
                    if (bp8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) bp8Var.d.get(zo8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList2.get(i7);
                            i7++;
                            if (((ap8) obj3).a != null) {
                                xo8 xo8Var = (xo8) bp8Var.c.get(zo8Var);
                                if (xo8Var != null) {
                                    rn4Var2 = xo8Var.a;
                                } else {
                                    if (bp8Var.a()) {
                                        try {
                                            l36 c = bp8Var.h.a.c(zo8Var.a, zo8Var.b);
                                            c.b();
                                            rn4Var = new rn4(c, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                yc4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            rn4Var = new rn4(obj, e2, b);
                                        }
                                        synchronized (bp8Var.a) {
                                            if (bp8Var.f) {
                                                return;
                                            }
                                            if (xo8Var == null && ((Throwable) rn4Var.c) == null) {
                                                bp8Var.c(zo8Var, rn4Var);
                                            }
                                            ArrayList arrayList3 = (ArrayList) bp8Var.d.remove(zo8Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i < size2) {
                                                    Object obj4 = arrayList3.get(i);
                                                    i++;
                                                    ap8 ap8Var = (ap8) obj4;
                                                    try {
                                                        yo8 yo8Var = ap8Var.a;
                                                        ap8Var.a = null;
                                                        if (yo8Var != null) {
                                                            yo8Var.g(rn4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            yc4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    rn4Var2 = new rn4(obj, bp8Var.n, b);
                                }
                                rn4Var = rn4Var2;
                                synchronized (bp8Var.a) {
                                }
                            }
                        }
                    }
                    bp8Var.d.remove(zo8Var);
                    return;
                }
            case 27:
                ((PrivacyControlActivity) this.b).H0((TLObject) this.c);
                return;
            case 28:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.A0();
                    return;
                }
                return;
            default:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.d = (TL_account.Password) this.c;
                privacySettingsActivity.A0();
                return;
        }
    }
}
