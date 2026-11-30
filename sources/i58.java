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
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;
import org.telegram.ui.v;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i58(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:331:0x062a  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0638  */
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
        w21 I;
        g68 g68Var;
        g68 g68Var2;
        pfb pfbVar;
        igb igbVar;
        pr1 pr1Var;
        wn4 wn4Var;
        wn4 wn4Var2;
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
                pVar.M0(true, false);
                if (tL_error == null) {
                    if (pVar.getParentActivity() != null) {
                        c58 c58Var = pVar.e0;
                        if (c58Var != null) {
                            hl.r(c58Var);
                            pVar.e0 = null;
                        }
                        pVar.h0();
                        return;
                    }
                    return;
                }
                if (tL_error.text.startsWith("CODE_INVALID")) {
                    xu3 xu3Var = pVar.T;
                    try {
                        xu3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    hl.B3(2.5f, xu3Var, null);
                    xu3 xu3Var2 = pVar.T;
                    xu3Var2.a.setText("");
                    xu3Var2.setWillNotDraw(true);
                    return;
                }
                if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                    pVar.K0(xd6.M0(R.string.AppName, null), tL_error.text);
                    return;
                }
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    c = 0;
                    G = xd6.G(intValue, "Seconds", new Object[0]);
                } else {
                    c = 0;
                    G = xd6.G(intValue / 60, "Minutes", new Object[0]);
                }
                String M0 = xd6.M0(R.string.AppName, null);
                Object[] objArr = new Object[1];
                objArr[c] = G;
                pVar.K0(M0, xd6.a0("FloodWaitTime", null, 2131750638, objArr));
                return;
            case 1:
                ((p) this.b).u0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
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
                if (!z2 && (g68Var2 = pVar2.a1) != null) {
                    g68Var2.c(1);
                }
                pVar2.h0();
                if (z2 && (g68Var = pVar2.a1) != null) {
                    g68Var.c(pVar2.g1);
                }
                long e0 = pVar2.e0();
                if (e0 > 0) {
                    str = jfc.l(pVar2.getMessagesController().X1(Long.valueOf(e0)));
                } else if (e0 < 0) {
                    char c2 = 0;
                    TLRPC.Chat M02 = pVar2.getMessagesController().M0(Long.valueOf(-e0));
                    r12 = c2;
                    if (M02 != null) {
                        str = M02.title;
                        r12 = c2;
                    }
                    long d0 = pVar2.d0();
                    int i2 = !z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M03 = z2 ? null : xd6.M0(z4 ? 2131744741 : z3 ? 2131744749 : 2131744808, null);
                    if (z2) {
                        String str2 = pVar2.S0[r12];
                        String str3 = pVar2.r0;
                        Object[] objArr2 = new Object[2];
                        objArr2[r12] = str2;
                        objArr2[1] = str3;
                        a0 = xd6.a0(null, null, 2131747120, objArr2);
                    } else if (z4) {
                        a0 = xd6.H(',', "StarsGiveawaySentPopupInfo", (int) d0);
                    } else {
                        String str4 = z3 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo";
                        Object[] objArr3 = new Object[1];
                        objArr3[r12] = str;
                        a0 = xd6.K(str4, (int) d0, ',', objArr3);
                    }
                    SpannableStringBuilder T2 = hl.T2(a0);
                    S = LaunchActivity.S();
                    if (S == null) {
                        e31 b0 = e31.b0(S);
                        if (e0 == 0 || M03 == null || z4) {
                            String str5 = M03;
                            I = str5 != null ? b0.I(i2, str5, T2) : b0.Q(i2, 36, T2);
                        } else {
                            I = b0.L(i2, M03, T2, xd6.M0(2131743196, null), new y17(b2, e0));
                        }
                        boolean z5 = r12;
                        w21 w21Var = I;
                        w21Var.s = z5;
                        w21Var.j = 5000;
                        if (messageArr[z5 ? 1 : 0] != null) {
                            q73 q73Var = new q73(pVar2, w21Var, z3, messageArr, (byte) 3);
                            a21 a21Var = w21Var.e;
                            if (a21Var != null) {
                                a21Var.setOnClickListener(q73Var);
                            }
                        }
                        w21Var.k(z4);
                        return;
                    }
                    return;
                }
                r12 = 0;
                long d02 = pVar2.d0();
                int i22 = !z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z2) {
                }
                if (z2) {
                }
                SpannableStringBuilder T22 = hl.T2(a0);
                S = LaunchActivity.S();
                if (S == null) {
                }
                break;
            case 3:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                ngc ngcVar = pVar3.e1;
                if (ngcVar != null) {
                    ngcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.I0(false);
                pVar3.A0 = true;
                pVar3.M0(true, true);
                hx2 hx2Var = pVar3.r;
                if (hx2Var != null) {
                    hx2Var.setVisibility(0);
                }
                r7 r7Var = pVar3.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().c4 = new pu2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), b);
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
                g68 g68Var3 = pVar3.a1;
                if (g68Var3 != null) {
                    g68Var3.c(3);
                    return;
                }
                return;
            case 4:
                t98 t98Var = (t98) this.b;
                ni5 ni5Var = (ni5) this.c;
                t98Var.removeView(ni5Var);
                if (t98Var.T1 == ni5Var) {
                    t98Var.T1 = null;
                    return;
                }
                return;
            case 5:
                t98 t98Var2 = (t98) this.b;
                qfb D = qfb.D((Activity) this.c, t98Var2.s2);
                c30 c30Var = t98Var2.C2;
                long j = (c30Var == null || (igbVar = (igb) c30Var.c) == null) ? 0L : igbVar.currentPosition;
                File f = t98Var2.E1.f();
                TL_stories.StoryItem storyItem = t98Var2.E1.a;
                zbb zbbVar = new zbb();
                zbbVar.n = true;
                zbbVar.t = storyItem.media;
                int i3 = zbbVar.a;
                zbbVar.q = ef7.s1(i3).y1(storyItem.dialogId);
                zbbVar.r = storyItem.id;
                zbbVar.s = storyItem.caption;
                zbbVar.L = f;
                zbbVar.M = false;
                zbbVar.k0 = 720;
                zbbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    zbbVar.K = false;
                    if (f != null) {
                        zbbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    zbbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i4);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    zbbVar.k0 = documentAttribute.w;
                                    zbbVar.l0 = documentAttribute.h;
                                    zbbVar.i = documentAttribute.duration;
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
                            zbbVar.N = str7;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < storyItem.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    zbbVar.O = lp5.B(null, photoSize.bytes);
                                } else {
                                    zc4.H(i3);
                                    File K = zc4.K(photoSize, null, true, true);
                                    if (K != null && K.exists()) {
                                        zbbVar.N = K.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                zbbVar.z();
                zbbVar.e(storyItem);
                jfb d = lfb.d(t98Var2.z0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (ef7.s1(i6).x2()) {
                        i5.b(i6);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (pfbVar = D.n) != null && pfbVar.getParent() == null) {
                            hl.t3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = zbbVar;
                        wdb.a(i6, zbbVar);
                        zbb zbbVar2 = D.L1;
                        D.P1 = (zbbVar2 == null || !zbbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M = hl.M(100.0f);
                            Point point = hl.q;
                            rectF.set(0.0f, M, point.x, hl.M(100.0f) + point.y);
                            D.H = hl.M(8.0f);
                        }
                        D.r.c();
                        dfb dfbVar = D.i0;
                        boolean z6 = D.K;
                        dfbVar.setBackgroundColor((z6 || !z6) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        hl.f2(D.b);
                        zbb zbbVar3 = D.L1;
                        if (zbbVar3 != null) {
                            D.d1.setText(zbbVar3.C0);
                        }
                        D.K(new zdb(D, (byte) 19), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new a88(t98Var2, (byte) 12);
                D.S = new e45(t98Var2, D, b3);
                return;
            case 6:
                ((agb) ((o98) this.b).x.G1).h(new io8(((jgb) this.c).f, 14, false));
                return;
            case 7:
                ((cd8) this.b).s((Bitmap) this.c);
                return;
            case 8:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                j63 j63Var = (j63) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                zf5.a1(photoViewer.F, photoViewer.l4, j63Var, null);
                return;
            case 9:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                bf8 bf8Var = (bf8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (bf8Var.getWindow() != null) {
                    bf8Var.w0(true);
                    cv1 cv1Var = photoViewer2.k4;
                    if (cv1Var == null || (pr1Var = cv1Var.a0) == null) {
                        return;
                    }
                    pr1Var.N0(false);
                    return;
                }
                return;
            case 10:
                p8c p8cVar = (p8c) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                p8cVar.a(bitmap);
                return;
            case 11:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                of8 of8Var = (of8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                of8Var.e.h();
                of8Var.c.postRunnable(new zi6(b3));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 12:
                lm lmVar = (lm) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                ArrayList arrayList = lmVar.h;
                im imVar = lmVar.n;
                if (imVar != null) {
                    arrayList.add(imVar);
                }
                im imVar2 = lmVar.r;
                if (imVar2 != null) {
                    arrayList.add(imVar2);
                }
                im imVar3 = lmVar.s;
                if (imVar3 != null) {
                    arrayList.add(imVar3);
                }
                lmVar.n = new im(bitmap2);
                lmVar.r = null;
                lmVar.s = null;
                lmVar.t();
                return;
            case 13:
                df8 df8Var = (df8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = df8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                hg8 hg8Var = photoViewer4.F2;
                if (hg8Var != null) {
                    hg8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 14:
                kf8 kf8Var = (kf8) this.b;
                jjc jjcVar = (jjc) this.c;
                if (jjcVar.U() <= 0 || jjcVar.S() < jjcVar.U() - 590) {
                    return;
                }
                kf8Var.a.f0.invalidate();
                return;
            case 15:
                s sVar = (s) this.b;
                of8 of8Var2 = (of8) this.c;
                of8Var2.e.h();
                of8Var2.c.postRunnable(new zi6(b3));
                try {
                    sVar.b.f0.removeView(of8Var2);
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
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
                ng8 ng8Var = (ng8) this.c;
                vVar2.r.r4 = false;
                if (ng8Var.s) {
                    return;
                }
                ng8Var.a.v0(false, true);
                return;
            case 18:
                xh8 xh8Var = (xh8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (xh8Var.a == surfaceTexture && xh8Var.getSurfaceTexture() == null) {
                    xh8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 19:
                ul8 ul8Var = (ul8) this.b;
                hl.g((String) this.c);
                ul8Var.b(true);
                return;
            case 20:
                ul8 ul8Var2 = (ul8) this.b;
                hl.g(a77.h0(((TLRPC.PollAnswer) this.c).text, false));
                ul8Var2.b(true);
                return;
            case 21:
                ul8 ul8Var3 = (ul8) this.b;
                byte[] bArr = (byte[]) this.c;
                kba B = kba.B(ul8Var3.I.K1);
                a77 a77Var = ul8Var3.I;
                if (a77Var != null && (a77.m1(a77Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = a77.B0(a77Var.k);
                    int e1 = a77Var.e1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = e1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    gp3 gp3Var = Utilities.d;
                    Objects.requireNonNull(gp3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new ze2(gp3Var, z ? 1 : 0), new wl8(B, b));
                }
                ul8Var3.b(true);
                return;
            case 22:
                yj3 yj3Var = (yj3) this.b;
                qb2 qb2Var = (qb2) this.c;
                yj3Var.getClass();
                qb2Var.run();
                ((HashMap) yj3Var.b).remove(qb2Var);
                return;
            case 23:
                xm8 xm8Var = (xm8) this.b;
                TLObject tLObject = (TLObject) this.c;
                xm8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    xm8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        xm8Var.a(false);
                        return;
                    } else {
                        xm8Var.d();
                        xm8Var.c.g3.O(true);
                        return;
                    }
                }
                return;
            case 24:
                ((ngc) this.b).a((Bitmap) this.c);
                return;
            case 25:
                ((zp8) this.b).k((zbb) this.c);
                return;
            case 26:
                cn3 cn3Var = (cn3) this.b;
                zbb zbbVar4 = (zbb) this.c;
                zp8 zp8Var = (zp8) cn3Var.d;
                Bitmap bitmap3 = zp8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (zbbVar4.M0 == zp8Var.a) {
                        zbbVar4.M0 = null;
                    }
                    zp8Var.a = null;
                    zp8Var.invalidate();
                    return;
                }
                return;
            case 27:
                jq8 jq8Var = (jq8) this.b;
                hq8 hq8Var = (hq8) this.c;
                synchronized (jq8Var.a) {
                    if (jq8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) jq8Var.d.get(hq8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList2.get(i7);
                            i7++;
                            if (((iq8) obj3).a != null) {
                                fq8 fq8Var = (fq8) jq8Var.c.get(hq8Var);
                                if (fq8Var != null) {
                                    wn4Var2 = fq8Var.a;
                                } else {
                                    byte b4 = 20;
                                    if (jq8Var.a()) {
                                        try {
                                            o46 c3 = jq8Var.h.a.c(hq8Var.a, hq8Var.b);
                                            c3.b();
                                            wn4Var = new wn4(c3, obj, b4);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                ed4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused2) {
                                            }
                                            wn4Var = new wn4(obj, e2, b4);
                                        }
                                        synchronized (jq8Var.a) {
                                            if (jq8Var.f) {
                                                return;
                                            }
                                            if (fq8Var == null && ((Throwable) wn4Var.c) == null) {
                                                jq8Var.c(hq8Var, wn4Var);
                                            }
                                            ArrayList arrayList3 = (ArrayList) jq8Var.d.remove(hq8Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i < size2) {
                                                    Object obj4 = arrayList3.get(i);
                                                    i++;
                                                    iq8 iq8Var = (iq8) obj4;
                                                    try {
                                                        gq8 gq8Var = iq8Var.a;
                                                        iq8Var.a = null;
                                                        if (gq8Var != null) {
                                                            gq8Var.f(wn4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            ed4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused3) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    wn4Var2 = new wn4(obj, jq8Var.n, b4);
                                }
                                wn4Var = wn4Var2;
                                synchronized (jq8Var.a) {
                                }
                            }
                        }
                    }
                    jq8Var.d.remove(hq8Var);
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
