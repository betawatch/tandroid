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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n68(Object obj, Object obj2, byte b) {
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
        h31 I;
        k78 k78Var;
        k78 k78Var2;
        ugb ugbVar;
        nhb nhbVar;
        as1 as1Var;
        zo4 zo4Var;
        zo4 zo4Var2;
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
                        h68 h68Var = pVar.e0;
                        if (h68Var != null) {
                            gl.r(h68Var);
                            pVar.e0 = null;
                        }
                        pVar.i0();
                        return;
                    }
                    return;
                }
                if (tL_error.text.startsWith("CODE_INVALID")) {
                    vv3 vv3Var = pVar.T;
                    try {
                        vv3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    gl.B3(2.5f, vv3Var, null);
                    vv3 vv3Var2 = pVar.T;
                    vv3Var2.a.setText("");
                    vv3Var2.setWillNotDraw(true);
                    return;
                }
                if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                    pVar.L0(ue6.M0(R.string.AppName, null), tL_error.text);
                    return;
                }
                int intValue = Utilities.z(tL_error.text).intValue();
                if (intValue < 60) {
                    c = 0;
                    G = ue6.G(intValue, "Seconds", new Object[0]);
                } else {
                    c = 0;
                    G = ue6.G(intValue / 60, "Minutes", new Object[0]);
                }
                String M0 = ue6.M0(R.string.AppName, null);
                Object[] objArr = new Object[1];
                objArr[c] = G;
                pVar.L0(M0, ue6.a0("FloodWaitTime", null, 2131750638, objArr));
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
                if (!z2 && (k78Var2 = pVar2.a1) != null) {
                    k78Var2.c(1);
                }
                pVar2.i0();
                if (z2 && (k78Var = pVar2.a1) != null) {
                    k78Var.c(pVar2.g1);
                }
                long f0 = pVar2.f0();
                if (f0 > 0) {
                    str = rgc.l(pVar2.getMessagesController().X1(Long.valueOf(f0)));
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
                    String M03 = z2 ? null : ue6.M0(z4 ? 2131744736 : z3 ? 2131744744 : 2131744803, null);
                    if (z2) {
                        String str2 = pVar2.S0[r12];
                        String str3 = pVar2.r0;
                        Object[] objArr2 = new Object[2];
                        objArr2[r12] = str2;
                        objArr2[1] = str3;
                        a0 = ue6.a0(null, null, 2131747115, objArr2);
                    } else if (z4) {
                        a0 = ue6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                    } else {
                        String str4 = z3 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo";
                        Object[] objArr3 = new Object[1];
                        objArr3[r12] = str;
                        a0 = ue6.K(str4, (int) e0, ',', objArr3);
                    }
                    SpannableStringBuilder T2 = gl.T2(a0);
                    S = LaunchActivity.S();
                    if (S == null) {
                        p31 b0 = p31.b0(S);
                        if (f0 == 0 || M03 == null || z4) {
                            String str5 = M03;
                            I = str5 != null ? b0.I(i2, str5, T2) : b0.Q(i2, 36, T2);
                        } else {
                            I = b0.L(i2, M03, T2, ue6.M0(2131743191, null), new w27(b2, f0));
                        }
                        boolean z5 = r12;
                        h31 h31Var = I;
                        h31Var.s = z5;
                        h31Var.j = 5000;
                        if (messageArr[z5 ? 1 : 0] != null) {
                            k83 k83Var = new k83(pVar2, h31Var, z3, messageArr, (byte) 3);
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
                r12 = 0;
                long e02 = pVar2.e0();
                int i22 = !z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z2) {
                }
                if (z2) {
                }
                SpannableStringBuilder T22 = gl.T2(a0);
                S = LaunchActivity.S();
                if (S == null) {
                }
                break;
            case 3:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                vhc vhcVar = pVar3.e1;
                if (vhcVar != null) {
                    vhcVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.J0(false);
                pVar3.A0 = true;
                pVar3.N0(true, true);
                ay2 ay2Var = pVar3.r;
                if (ay2Var != null) {
                    ay2Var.setVisibility(0);
                }
                r7 r7Var = pVar3.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().c4 = new iv2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), b);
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
                k78 k78Var3 = pVar3.a1;
                if (k78Var3 != null) {
                    k78Var3.c(3);
                    return;
                }
                return;
            case 4:
                ya8 ya8Var = (ya8) this.b;
                kj5 kj5Var = (kj5) this.c;
                ya8Var.removeView(kj5Var);
                if (ya8Var.T1 == kj5Var) {
                    ya8Var.T1 = null;
                    return;
                }
                return;
            case 5:
                ya8 ya8Var2 = (ya8) this.b;
                vgb D = vgb.D((Activity) this.c, ya8Var2.s2);
                m30 m30Var = ya8Var2.C2;
                long j = (m30Var == null || (nhbVar = (nhb) m30Var.c) == null) ? 0L : nhbVar.currentPosition;
                File f = ya8Var2.E1.f();
                TL_stories.StoryItem storyItem = ya8Var2.E1.a;
                ddb ddbVar = new ddb();
                ddbVar.n = true;
                ddbVar.t = storyItem.media;
                int i3 = ddbVar.a;
                ddbVar.q = fg7.s1(i3).y1(storyItem.dialogId);
                ddbVar.r = storyItem.id;
                ddbVar.s = storyItem.caption;
                ddbVar.L = f;
                ddbVar.M = false;
                ddbVar.k0 = 720;
                ddbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    ddbVar.K = false;
                    if (f != null) {
                        ddbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    ddbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i4);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    ddbVar.k0 = documentAttribute.w;
                                    ddbVar.l0 = documentAttribute.h;
                                    ddbVar.i = documentAttribute.duration;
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
                            ddbVar.N = str7;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < storyItem.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    ddbVar.O = hq5.B(null, photoSize.bytes);
                                } else {
                                    ud4.H(i3);
                                    File L = ud4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        ddbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                ddbVar.z();
                ddbVar.e(storyItem);
                ogb d = qgb.d(ya8Var2.z0);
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
                        if (windowManager != null && (ugbVar = D.n) != null && ugbVar.getParent() == null) {
                            gl.t3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = ddbVar;
                        bfb.a(i6, ddbVar);
                        ddb ddbVar2 = D.L1;
                        D.P1 = (ddbVar2 == null || !ddbVar2.K) ? 0 : 1;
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
                        igb igbVar = D.i0;
                        boolean z6 = D.K;
                        igbVar.setBackgroundColor((z6 || !z6) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        gl.f2(D.b);
                        ddb ddbVar3 = D.L1;
                        if (ddbVar3 != null) {
                            D.d1.setText(ddbVar3.C0);
                        }
                        D.K(new efb(D, (byte) 20), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new e98(ya8Var2, (byte) 12);
                D.S = new b55(ya8Var2, D, b3);
                return;
            case 6:
                ((fhb) ((sa8) this.b).x.G1).h(new op8(((ohb) this.c).f, 14, false));
                return;
            case 7:
                ((ge8) this.b).s((Bitmap) this.c);
                return;
            case 8:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                d73 d73Var = (d73) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                wg5.U0(photoViewer.F, photoViewer.l4, d73Var, null);
                return;
            case 9:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                gg8 gg8Var = (gg8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (gg8Var.getWindow() != null) {
                    gg8Var.r0(true);
                    ov1 ov1Var = photoViewer2.k4;
                    if (ov1Var == null || (as1Var = ov1Var.a0) == null) {
                        return;
                    }
                    as1Var.N0(false);
                    return;
                }
                return;
            case 10:
                x9c x9cVar = (x9c) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                x9cVar.a(bitmap);
                return;
            case 11:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                tg8 tg8Var = (tg8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                tg8Var.e.h();
                tg8Var.c.postRunnable(new wj6(b3));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 12:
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
            case 13:
                ig8 ig8Var = (ig8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ig8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                mh8 mh8Var = photoViewer4.F2;
                if (mh8Var != null) {
                    mh8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 14:
                pg8 pg8Var = (pg8) this.b;
                rkc rkcVar = (rkc) this.c;
                if (rkcVar.U() <= 0 || rkcVar.S() < rkcVar.U() - 590) {
                    return;
                }
                pg8Var.a.f0.invalidate();
                return;
            case 15:
                s sVar = (s) this.b;
                tg8 tg8Var2 = (tg8) this.c;
                tg8Var2.e.h();
                tg8Var2.c.postRunnable(new wj6(b3));
                try {
                    sVar.b.f0.removeView(tg8Var2);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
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
                sh8 sh8Var = (sh8) this.c;
                vVar2.r.r4 = false;
                if (sh8Var.s) {
                    return;
                }
                sh8Var.a.v0(false, true);
                return;
            case 18:
                jg8 jg8Var = (jg8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (jg8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                dj8 dj8Var = (dj8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (dj8Var.a == surfaceTexture && dj8Var.getSurfaceTexture() == null) {
                    dj8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 20:
                an8 an8Var = (an8) this.b;
                gl.g((String) this.c);
                an8Var.b(true);
                return;
            case 21:
                an8 an8Var2 = (an8) this.b;
                gl.g(z77.h0(((TLRPC.PollAnswer) this.c).text, false));
                an8Var2.b(true);
                return;
            case 22:
                an8 an8Var3 = (an8) this.b;
                byte[] bArr = (byte[]) this.c;
                oca B = oca.B(an8Var3.I.K1);
                z77 z77Var = an8Var3.I;
                if (z77Var != null && (z77.m1(z77Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = z77.B0(z77Var.k);
                    int e1 = z77Var.e1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = e1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    zp3 zp3Var = Utilities.d;
                    Objects.requireNonNull(zp3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new sf2(zp3Var, z ? 1 : 0), new cn8(B, b));
                }
                an8Var3.b(true);
                return;
            case 23:
                se9 se9Var = (se9) this.b;
                jc2 jc2Var = (jc2) this.c;
                se9Var.getClass();
                jc2Var.run();
                se9Var.a.remove(jc2Var);
                return;
            case 24:
                do8 do8Var = (do8) this.b;
                TLObject tLObject = (TLObject) this.c;
                do8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    do8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        do8Var.a(false);
                        return;
                    } else {
                        do8Var.d();
                        do8Var.c.g3.O(true);
                        return;
                    }
                }
                return;
            case 25:
                ((vhc) this.b).a((Bitmap) this.c);
                return;
            case 26:
                ((er8) this.b).k((ddb) this.c);
                return;
            case 27:
                un3 un3Var = (un3) this.b;
                ddb ddbVar4 = (ddb) this.c;
                er8 er8Var = (er8) un3Var.d;
                Bitmap bitmap3 = er8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (ddbVar4.M0 == er8Var.a) {
                        ddbVar4.M0 = null;
                    }
                    er8Var.a = null;
                    er8Var.invalidate();
                    return;
                }
                return;
            case 28:
                or8 or8Var = (or8) this.b;
                mr8 mr8Var = (mr8) this.c;
                synchronized (or8Var.a) {
                    if (or8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) or8Var.d.get(mr8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList2.get(i7);
                            i7++;
                            if (((nr8) obj3).a != null) {
                                kr8 kr8Var = (kr8) or8Var.c.get(mr8Var);
                                if (kr8Var != null) {
                                    zo4Var2 = kr8Var.a;
                                } else {
                                    byte b4 = 19;
                                    if (or8Var.a()) {
                                        try {
                                            l56 c3 = or8Var.h.a.c(mr8Var.a, mr8Var.b);
                                            c3.b();
                                            zo4Var = new zo4(c3, obj, b4);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                zd4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused2) {
                                            }
                                            zo4Var = new zo4(obj, e2, b4);
                                        }
                                        synchronized (or8Var.a) {
                                            if (or8Var.f) {
                                                return;
                                            }
                                            if (kr8Var == null && ((Throwable) zo4Var.c) == null) {
                                                or8Var.c(mr8Var, zo4Var);
                                            }
                                            ArrayList arrayList3 = (ArrayList) or8Var.d.remove(mr8Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i < size2) {
                                                    Object obj4 = arrayList3.get(i);
                                                    i++;
                                                    nr8 nr8Var = (nr8) obj4;
                                                    try {
                                                        lr8 lr8Var = nr8Var.a;
                                                        nr8Var.a = null;
                                                        if (lr8Var != null) {
                                                            lr8Var.a(zo4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            zd4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused3) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    zo4Var2 = new zo4(obj, or8Var.n, b4);
                                }
                                zo4Var = zo4Var2;
                                synchronized (or8Var.a) {
                                }
                            }
                        }
                    }
                    or8Var.d.remove(mr8Var);
                    return;
                }
            default:
                ((PrivacyControlActivity) this.b).I0((TLObject) this.c);
                return;
        }
    }
}
