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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d78(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Chat M0;
        String a0;
        u31 I;
        a88 a88Var;
        a88 a88Var2;
        nhb nhbVar;
        gib gibVar;
        os1 os1Var;
        up4 up4Var;
        up4 up4Var2;
        byte b = 21;
        byte b2 = 2;
        byte b3 = 19;
        Object obj = null;
        int i = 0;
        boolean z = false;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                pVar.N0(true, false);
                if (tL_error == null) {
                    if (pVar.getParentActivity() != null) {
                        x68 x68Var = pVar.e0;
                        if (x68Var != null) {
                            pl.r(x68Var);
                            pVar.e0 = null;
                        }
                        pVar.i0();
                        return;
                    }
                    return;
                }
                if (!tL_error.text.startsWith("CODE_INVALID")) {
                    if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                        pVar.L0(qf6.M0(R.string.AppName, null), tL_error.text);
                        return;
                    } else {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        pVar.L0(qf6.M0(R.string.AppName, null), qf6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? qf6.G(intValue, "Seconds", new Object[0]) : qf6.G(intValue / 60, "Minutes", new Object[0])));
                        return;
                    }
                }
                qw3 qw3Var = pVar.T;
                try {
                    qw3Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                pl.C3(2.5f, qw3Var, null);
                qw3 qw3Var2 = pVar.T;
                qw3Var2.a.setText("");
                qw3Var2.setWillNotDraw(true);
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
                if (obj2 != null) {
                    pVar2.b1 = true;
                    pVar2.g1 = 1;
                    TLRPC.InputInvoice inputInvoice = pVar2.c1;
                    boolean z2 = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                    boolean z3 = z2 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                    boolean z4 = z2 && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                    if (!z2 && (a88Var2 = pVar2.a1) != null) {
                        a88Var2.c(1);
                    }
                    pVar2.i0();
                    if (z2 && (a88Var = pVar2.a1) != null) {
                        a88Var.c(pVar2.g1);
                    }
                    long f0 = pVar2.f0();
                    if (f0 > 0) {
                        str = mhc.l(pVar2.getMessagesController().X1(Long.valueOf(f0)));
                    } else if (f0 < 0 && (M0 = pVar2.getMessagesController().M0(Long.valueOf(-f0))) != null) {
                        str = M0.title;
                    }
                    long e0 = pVar2.e0();
                    int i2 = z2 ? (z3 || z4) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M02 = z2 ? qf6.M0(z4 ? 2131744733 : z3 ? 2131744741 : 2131744800, null) : null;
                    if (!z2) {
                        a0 = qf6.a0(null, null, 2131747115, pVar2.S0[0], pVar2.r0);
                    } else if (z4) {
                        a0 = qf6.H(',', "StarsGiveawaySentPopupInfo", (int) e0);
                    } else {
                        a0 = qf6.K(z3 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo", (int) e0, ',', str);
                    }
                    SpannableStringBuilder U2 = pl.U2(a0);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        c41 b0 = c41.b0(S);
                        if (f0 == 0 || M02 == null || z4) {
                            String str2 = M02;
                            I = str2 != null ? b0.I(i2, str2, U2) : b0.Q(i2, 36, U2);
                        } else {
                            I = b0.L(i2, M02, U2, qf6.M0(2131743188, null), new r37(b2, f0));
                        }
                        I.s = false;
                        I.j = 5000;
                        if (messageArr[0] != null) {
                            e93 e93Var = new e93(pVar2, I, z3, messageArr, (byte) 3);
                            y21 y21Var = I.e;
                            if (y21Var != null) {
                                y21Var.setOnClickListener(e93Var);
                            }
                        }
                        I.k(z4);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                p pVar3 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                qic qicVar = pVar3.e1;
                if (qicVar != null) {
                    qicVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar3.J0(false);
                pVar3.A0 = true;
                pVar3.N0(true, true);
                uy2 uy2Var = pVar3.r;
                if (uy2Var != null) {
                    uy2Var.setVisibility(0);
                }
                r7 r7Var = pVar3.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    pVar3.n.getContentView().setVisibility(4);
                }
                pVar3.getMessagesController().e4 = new cw2(pVar3, pVar3.getParentLayout(), pVar3.getParentActivity(), b);
                WebView webView = pVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar3.x;
                    String str3 = tL_payments_paymentVerificationNeeded.url;
                    pVar3.y = str3;
                    webView2.loadUrl(str3);
                }
                pVar3.b1 = true;
                pVar3.g1 = 3;
                a88 a88Var3 = pVar3.a1;
                if (a88Var3 != null) {
                    a88Var3.c(3);
                    return;
                }
                return;
            case 4:
                ob8 ob8Var = (ob8) this.b;
                gk5 gk5Var = (gk5) this.c;
                ob8Var.removeView(gk5Var);
                if (ob8Var.X1 == gk5Var) {
                    ob8Var.X1 = null;
                    return;
                }
                return;
            case 5:
                ob8 ob8Var2 = (ob8) this.b;
                ohb D = ohb.D((Activity) this.c, ob8Var2.w2);
                a40 a40Var = ob8Var2.G2;
                long j = (a40Var == null || (gibVar = (gib) a40Var.c) == null) ? 0L : gibVar.currentPosition;
                File f = ob8Var2.I1.f();
                TL_stories.StoryItem storyItem = ob8Var2.I1.a;
                wdb wdbVar = new wdb();
                wdbVar.n = true;
                wdbVar.t = storyItem.media;
                int i3 = wdbVar.a;
                wdbVar.q = ah7.s1(i3).y1(storyItem.dialogId);
                wdbVar.r = storyItem.id;
                wdbVar.s = storyItem.caption;
                wdbVar.L = f;
                wdbVar.M = false;
                wdbVar.k0 = 720;
                wdbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    wdbVar.K = false;
                    if (f != null) {
                        wdbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    wdbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i4);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    wdbVar.k0 = documentAttribute.w;
                                    wdbVar.l0 = documentAttribute.h;
                                    wdbVar.i = documentAttribute.duration;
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
                            wdbVar.N = str4;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < storyItem.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    wdbVar.O = dr5.B(null, photoSize.bytes);
                                } else {
                                    qe4.H(i3);
                                    File L = qe4.L(photoSize, null, true, true);
                                    if (L != null && L.exists()) {
                                        wdbVar.N = L.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                wdbVar.z();
                wdbVar.e(storyItem);
                hhb d = jhb.d(ob8Var2.D0);
                RectF rectF = D.I;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (ah7.s1(i6).x2()) {
                        i5.b(i6);
                    } else {
                        D.v0 = false;
                        D.e = false;
                        D.D2 = false;
                        if (windowManager != null && (nhbVar = D.n) != null && nhbVar.getParent() == null) {
                            pl.u3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.L1 = wdbVar;
                        ufb.a(i6, wdbVar);
                        wdb wdbVar2 = D.L1;
                        D.P1 = (wdbVar2 == null || !wdbVar2.K) ? 0 : 1;
                        D.t0.g = false;
                        if (d != null) {
                            D.G = d;
                            D.K = d.a;
                            rectF.set(d.c);
                            D.H = d.b;
                            D.G.e();
                        } else {
                            D.K = false;
                            float M = pl.M(100.0f);
                            Point point = pl.q;
                            rectF.set(0.0f, M, point.x, pl.M(100.0f) + point.y);
                            D.H = pl.M(8.0f);
                        }
                        D.r.c();
                        bhb bhbVar = D.i0;
                        boolean z5 = D.K;
                        bhbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.L = 0.0f;
                        pl.g2(D.b);
                        wdb wdbVar3 = D.L1;
                        if (wdbVar3 != null) {
                            D.d1.setText(wdbVar3.C0);
                        }
                        D.K(new xfb(D, b3), j);
                        D.c1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.w0 = 0L;
                        D.x0 = "";
                    }
                }
                D.R = new u98(ob8Var2, (byte) 12);
                D.S = new x55(ob8Var2, D, b4);
                return;
            case 6:
                ((yhb) ((ib8) this.b).x.K1).h(new dq8(((hib) this.c).f, 14, false));
                return;
            case 7:
                ((we8) this.b).s((Bitmap) this.c);
                return;
            case 8:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                x73 x73Var = (x73) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                sh5.U0(photoViewer.F, photoViewer.l4, x73Var, null);
                return;
            case 9:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                wg8 wg8Var = (wg8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (wg8Var.getWindow() != null) {
                    wg8Var.r0(true);
                    cw1 cw1Var = photoViewer2.k4;
                    if (cw1Var == null || (os1Var = cw1Var.a0) == null) {
                        return;
                    }
                    os1Var.M0(false);
                    return;
                }
                return;
            case 10:
                qac qacVar = (qac) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.e9;
                qacVar.a(bitmap);
                return;
            case 11:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                jh8 jh8Var = (jh8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.e9;
                jh8Var.e.h();
                jh8Var.c.postRunnable(new sk6(b4));
                photoViewer3.f0.removeView(photoViewer3.O1);
                return;
            case 12:
                tm tmVar = (tm) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.e9;
                ArrayList arrayList = tmVar.h;
                qm qmVar = tmVar.n;
                if (qmVar != null) {
                    arrayList.add(qmVar);
                }
                qm qmVar2 = tmVar.r;
                if (qmVar2 != null) {
                    arrayList.add(qmVar2);
                }
                qm qmVar3 = tmVar.s;
                if (qmVar3 != null) {
                    arrayList.add(qmVar3);
                }
                tmVar.n = new qm(bitmap2);
                tmVar.r = null;
                tmVar.s = null;
                tmVar.t();
                return;
            case 13:
                yg8 yg8Var = (yg8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = yg8Var.c;
                ImageView imageView = photoViewer4.x3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                ci8 ci8Var = photoViewer4.F2;
                if (ci8Var != null) {
                    ci8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 14:
                fh8 fh8Var = (fh8) this.b;
                mlc mlcVar = (mlc) this.c;
                if (mlcVar.U() <= 0 || mlcVar.S() < mlcVar.U() - 590) {
                    return;
                }
                fh8Var.a.f0.invalidate();
                return;
            case 15:
                s sVar = (s) this.b;
                jh8 jh8Var2 = (jh8) this.c;
                jh8Var2.e.h();
                jh8Var2.c.postRunnable(new sk6(b4));
                try {
                    sVar.b.f0.removeView(jh8Var2);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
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
                ii8 ii8Var = (ii8) this.c;
                vVar2.r.r4 = false;
                if (ii8Var.s) {
                    return;
                }
                ii8Var.a.v0(false, true);
                return;
            case 18:
                zg8 zg8Var = (zg8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (zg8Var.b.o4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 19:
                tj8 tj8Var = (tj8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (tj8Var.a == surfaceTexture && tj8Var.getSurfaceTexture() == null) {
                    tj8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 20:
                pn8 pn8Var = (pn8) this.b;
                pl.g((String) this.c);
                pn8Var.b(true);
                return;
            case 21:
                pn8 pn8Var2 = (pn8) this.b;
                pl.g(u87.h0(((TLRPC.PollAnswer) this.c).text, false));
                pn8Var2.b(true);
                return;
            case 22:
                pn8 pn8Var3 = (pn8) this.b;
                byte[] bArr = (byte[]) this.c;
                dda B = dda.B(pn8Var3.I.K1);
                u87 u87Var = pn8Var3.I;
                if (u87Var != null && (u87.n1(u87Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long B0 = u87.B0(u87Var.k);
                    int f1 = u87Var.f1();
                    TLRPC.TL_messages_deletePollAnswer tL_messages_deletePollAnswer = new TLRPC.TL_messages_deletePollAnswer();
                    tL_messages_deletePollAnswer.peer = B.getMessagesController().j1(B0);
                    tL_messages_deletePollAnswer.msg_id = f1;
                    tL_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    vq3 vq3Var = Utilities.d;
                    Objects.requireNonNull(vq3Var);
                    connectionsManager.sendRequestTyped(tL_messages_deletePollAnswer, new gg2(vq3Var, z ? 1 : 0), new rn8(B, b));
                }
                pn8Var3.b(true);
                return;
            case 23:
                gm2 gm2Var = (gm2) this.b;
                wc2 wc2Var = (wc2) this.c;
                gm2Var.getClass();
                wc2Var.run();
                gm2Var.a.remove(wc2Var);
                return;
            case 24:
                so8 so8Var = (so8) this.b;
                TLObject tLObject = (TLObject) this.c;
                so8Var.N = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    so8Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        so8Var.a(false);
                        return;
                    } else {
                        so8Var.d();
                        so8Var.c.g3.O(true);
                        return;
                    }
                }
                return;
            case 25:
                ((qic) this.b).a((Bitmap) this.c);
                return;
            case 26:
                ((tr8) this.b).k((wdb) this.c);
                return;
            case 27:
                oo3 oo3Var = (oo3) this.b;
                wdb wdbVar4 = (wdb) this.c;
                tr8 tr8Var = (tr8) oo3Var.d;
                Bitmap bitmap3 = tr8Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (wdbVar4.M0 == tr8Var.a) {
                        wdbVar4.M0 = null;
                    }
                    tr8Var.a = null;
                    tr8Var.invalidate();
                    return;
                }
                return;
            case 28:
                ds8 ds8Var = (ds8) this.b;
                bs8 bs8Var = (bs8) this.c;
                synchronized (ds8Var.a) {
                    if (ds8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) ds8Var.d.get(bs8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList2.get(i7);
                            i7++;
                            if (((cs8) obj3).a != null) {
                                zr8 zr8Var = (zr8) ds8Var.c.get(bs8Var);
                                if (zr8Var != null) {
                                    up4Var2 = zr8Var.a;
                                } else {
                                    if (ds8Var.a()) {
                                        try {
                                            h66 c = ds8Var.h.a.c(bs8Var.a, bs8Var.b);
                                            c.b();
                                            up4Var = new up4(c, obj, b3);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                ve4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused2) {
                                            }
                                            up4Var = new up4(obj, e2, b3);
                                        }
                                        synchronized (ds8Var.a) {
                                            if (ds8Var.f) {
                                                return;
                                            }
                                            if (zr8Var == null && ((Throwable) up4Var.c) == null) {
                                                ds8Var.c(bs8Var, up4Var);
                                            }
                                            ArrayList arrayList3 = (ArrayList) ds8Var.d.remove(bs8Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                while (i < size2) {
                                                    Object obj4 = arrayList3.get(i);
                                                    i++;
                                                    cs8 cs8Var = (cs8) obj4;
                                                    try {
                                                        as8 as8Var = cs8Var.a;
                                                        cs8Var.a = null;
                                                        if (as8Var != null) {
                                                            as8Var.a(up4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            ve4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused3) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    up4Var2 = new up4(obj, ds8Var.n, b3);
                                }
                                up4Var = up4Var2;
                                synchronized (ds8Var.a) {
                                }
                            }
                        }
                    }
                    ds8Var.d.remove(bs8Var);
                    return;
                }
            default:
                ((PrivacyControlActivity) this.b).I0((TLObject) this.c);
                return;
        }
    }
}
