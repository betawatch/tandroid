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
import org.telegram.tlgen.TLMethod_account_updateColor;
import org.telegram.tlgen.TLMethod_messages_deletePollAnswer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.p;
import org.telegram.ui.s;
import org.telegram.ui.v;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bj8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x06d1  */
    /* JADX WARN: Removed duplicated region for block: B:368:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0673  */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v3 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r8;
        String a0;
        e T;
        w51 I;
        xj8 xj8Var;
        xj8 xj8Var2;
        rvb rvbVar;
        kwb kwbVar;
        lu1 lu1Var;
        ct4 ct4Var;
        ct4 ct4Var2;
        byte b = 21;
        Object obj = null;
        byte b2 = 0;
        int i = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                p pVar = (p) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                String str = "";
                Object parentActivity = pVar.getParentActivity();
                Object obj2 = parentActivity;
                if (parentActivity == null) {
                    obj2 = a.b;
                }
                if (obj2 == null) {
                    obj2 = LaunchActivity.O1;
                }
                if (obj2 == null) {
                    return;
                }
                pVar.e1 = true;
                pVar.j1 = 1;
                TLRPC.InputInvoice inputInvoice = pVar.f1;
                boolean z = inputInvoice instanceof TLRPC.TL_inputInvoiceStars;
                boolean z2 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGift);
                boolean z3 = z && (((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway);
                if (!z && (xj8Var2 = pVar.d1) != null) {
                    xj8Var2.c(1);
                }
                pVar.p0();
                if (z && (xj8Var = pVar.d1) != null) {
                    xj8Var.c(pVar.j1);
                }
                long m0 = pVar.m0();
                if (m0 > 0) {
                    str = uwc.l(pVar.getMessagesController().a2(Long.valueOf(m0)));
                } else if (m0 < 0) {
                    boolean z4 = false;
                    TLRPC.Chat N0 = pVar.getMessagesController().N0(Long.valueOf(-m0));
                    r8 = z4;
                    if (N0 != null) {
                        str = N0.title;
                        r8 = z4;
                    }
                    long l0 = pVar.l0();
                    int i2 = !z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                    String M0 = z ? null : xo6.M0(z3 ? 2131744542 : z2 ? 2131744550 : 2131744609, null);
                    byte b4 = 2;
                    if (z) {
                        String str2 = pVar.V0[r8];
                        String str3 = pVar.u0;
                        Object[] objArr = new Object[2];
                        objArr[r8] = str2;
                        objArr[1] = str3;
                        a0 = xo6.a0(null, null, 2131746963, objArr);
                    } else if (z3) {
                        a0 = xo6.H(',', "StarsGiveawaySentPopupInfo", (int) l0);
                    } else {
                        String str4 = z2 ? "StarsGiftSentPopupInfo" : "StarsAcquiredInfo";
                        Object[] objArr2 = new Object[1];
                        objArr2[r8] = str;
                        a0 = xo6.K(str4, (int) l0, ',', objArr2);
                    }
                    SpannableStringBuilder W2 = cn.W2(a0);
                    T = LaunchActivity.T();
                    if (T == null) {
                        d61 b0 = d61.b0(T);
                        if (m0 == 0 || M0 == null || z3) {
                            String str5 = M0;
                            I = str5 != null ? b0.I(i2, str5, W2) : b0.Q(i2, 36, W2);
                        } else {
                            I = b0.L(i2, M0, W2, xo6.M0(2131742995, null), new dd7(b4, m0));
                        }
                        w51 w51Var = I;
                        w51Var.s = r8;
                        w51Var.j = 5000;
                        if (messageArr[r8] != null) {
                            jc3 jc3Var = new jc3(pVar, w51Var, z2, messageArr, (byte) 4);
                            a51 a51Var = w51Var.e;
                            if (a51Var != null) {
                                a51Var.setOnClickListener(jc3Var);
                            }
                        }
                        w51Var.k(z3);
                        return;
                    }
                    return;
                }
                r8 = 0;
                long l02 = pVar.l0();
                int i22 = !z ? (z2 || z3) ? R.raw.stars_send : R.raw.stars_topup : R.raw.payment_success;
                if (z) {
                }
                byte b42 = 2;
                if (z) {
                }
                SpannableStringBuilder W22 = cn.W2(a0);
                T = LaunchActivity.T();
                if (T == null) {
                }
                break;
            case 1:
                p pVar2 = (p) this.b;
                TLRPC.TL_payments_paymentVerificationNeeded tL_payments_paymentVerificationNeeded = (TLRPC.TL_payments_paymentVerificationNeeded) this.c;
                kyc kycVar = pVar2.h1;
                if (kycVar != null) {
                    kycVar.a(tL_payments_paymentVerificationNeeded);
                }
                pVar2.R0(false);
                pVar2.D0 = true;
                pVar2.V0(true, true);
                u13 u13Var = pVar2.r;
                if (u13Var != null) {
                    u13Var.setVisibility(0);
                }
                t7 t7Var = pVar2.n;
                if (t7Var != null) {
                    t7Var.setEnabled(false);
                    pVar2.n.getContentView().setVisibility(4);
                }
                pVar2.getMessagesController().h4 = new ez2(pVar2, pVar2.getParentLayout(), pVar2.getParentActivity(), b);
                WebView webView = pVar2.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = pVar2.x;
                    String str6 = tL_payments_paymentVerificationNeeded.url;
                    pVar2.y = str6;
                    webView2.loadUrl(str6);
                }
                pVar2.e1 = true;
                pVar2.j1 = 3;
                xj8 xj8Var3 = pVar2.d1;
                if (xj8Var3 != null) {
                    xj8Var3.c(3);
                    return;
                }
                return;
            case 2:
                dl8 dl8Var = (dl8) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (b2 < size) {
                    Object obj3 = arrayList.get(b2);
                    pq7 messagesController = dl8Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    dl8Var.getConnectionsManager().sendRequest((TLMethod_account_updateColor) obj3, new zk7(messagesController, (byte) 27));
                    b2++;
                }
                return;
            case 3:
                jn8 jn8Var = (jn8) this.b;
                ws5 ws5Var = (ws5) this.c;
                jn8Var.removeView(ws5Var);
                if (jn8Var.H1 == ws5Var) {
                    jn8Var.H1 = null;
                    return;
                }
                return;
            case 4:
                jn8 jn8Var2 = (jn8) this.b;
                svb D = svb.D((Activity) this.c, jn8Var2.g2);
                u50 u50Var = jn8Var2.q2;
                long j = (u50Var == null || (kwbVar = (kwb) u50Var.c) == null) ? 0L : kwbVar.currentPosition;
                File f = jn8Var2.s1.f();
                TL_stories.StoryItem storyItem = jn8Var2.s1.a;
                bsb bsbVar = new bsb();
                bsbVar.n = true;
                bsbVar.t = storyItem.media;
                int i3 = bsbVar.a;
                bsbVar.q = pq7.v1(i3).B1(storyItem.dialogId);
                bsbVar.r = storyItem.id;
                bsbVar.s = storyItem.caption;
                bsbVar.L = f;
                bsbVar.M = false;
                bsbVar.k0 = 720;
                bsbVar.l0 = 1280;
                TLRPC.MessageMedia messageMedia = storyItem.media;
                if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
                    bsbVar.K = false;
                    if (f != null) {
                        bsbVar.h(f.getAbsolutePath());
                    }
                } else if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                    bsbVar.K = true;
                    TLRPC.Document document = messageMedia.document;
                    if (document != null && document.attributes != null) {
                        int i4 = 0;
                        while (true) {
                            if (i4 < storyItem.media.document.attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = storyItem.media.document.attributes.get(i4);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                                    bsbVar.k0 = documentAttribute.w;
                                    bsbVar.l0 = documentAttribute.h;
                                    bsbVar.i = documentAttribute.duration;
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
                            bsbVar.N = str7;
                        } else if (document2.thumbs != null) {
                            for (int i5 = 0; i5 < storyItem.media.document.thumbs.size(); i5++) {
                                TLRPC.PhotoSize photoSize = storyItem.media.document.thumbs.get(i5);
                                if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                                    bsbVar.O = wz5.B(null, photoSize.bytes);
                                } else {
                                    ok4.I(i3);
                                    File M = ok4.M(photoSize, null, true, true);
                                    if (M != null && M.exists()) {
                                        bsbVar.N = M.getAbsolutePath();
                                    }
                                }
                            }
                        }
                    }
                }
                bsbVar.z();
                bsbVar.e(storyItem);
                mvb d = ovb.d(jn8Var2.n0);
                RectF rectF = D.L;
                WindowManager.LayoutParams layoutParams = D.h;
                WindowManager windowManager = D.f;
                int i6 = D.c;
                if (!D.d) {
                    if (pq7.v1(i6).A2()) {
                        i5.b(i6);
                    } else {
                        D.y0 = false;
                        D.e = false;
                        D.G2 = false;
                        if (windowManager != null && (rvbVar = D.n) != null && rvbVar.getParent() == null) {
                            cn.w3(windowManager, D.n, layoutParams);
                            windowManager.addView(D.n, layoutParams);
                            D.g0();
                        }
                        D.O1 = bsbVar;
                        ytb.a(i6, bsbVar);
                        bsb bsbVar2 = D.O1;
                        D.S1 = (bsbVar2 == null || !bsbVar2.K) ? 0 : 1;
                        D.w0.g = false;
                        if (d != null) {
                            D.J = d;
                            D.N = d.a;
                            rectF.set(d.c);
                            D.K = d.b;
                            D.J.e();
                        } else {
                            D.N = false;
                            float M2 = cn.M(100.0f);
                            Point point = cn.q;
                            rectF.set(0.0f, M2, point.x, cn.M(100.0f) + point.y);
                            D.K = cn.M(8.0f);
                        }
                        D.r.c();
                        gvb gvbVar = D.l0;
                        boolean z5 = D.N;
                        gvbVar.setBackgroundColor((z5 || !z5) ? 0 : -14737633);
                        D.r.setTranslationX(0.0f);
                        D.r.setTranslationY(0.0f);
                        D.r.b(0.0f);
                        D.r.setScaleX(1.0f);
                        D.r.setScaleY(1.0f);
                        D.O = 0.0f;
                        cn.i2(D.b);
                        bsb bsbVar3 = D.O1;
                        if (bsbVar3 != null) {
                            D.g1.setText(bsbVar3.C0);
                        }
                        D.K(new bub(D, (byte) 20), j);
                        D.f1.b(true, false);
                        D.J(1, false);
                        D.l0(-1, false, false);
                        D.b();
                        D.z0 = 0L;
                        D.A0 = "";
                    }
                }
                D.U = new rl8(jn8Var2, (byte) 12);
                D.V = new he5(jn8Var2, D, b3);
                return;
            case 5:
                ((cwb) ((en8) this.b).x.u1).h(new z19(((lwb) this.c).f, 14, false));
                return;
            case 6:
                ((sq8) this.b).s((Bitmap) this.c);
                return;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                cb3 cb3Var = (cb3) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                iq5.V0(photoViewer.I, photoViewer.o4, cb3Var, null);
                return;
            case 8:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                rs8 rs8Var = (rs8) this.c;
                Drawable[] drawableArr2 = PhotoViewer.i9;
                if (rs8Var.getWindow() != null) {
                    rs8Var.r0(true);
                    yx1 yx1Var = photoViewer2.n4;
                    if (yx1Var == null || (lu1Var = yx1Var.e0) == null) {
                        return;
                    }
                    lu1Var.Q0(false);
                    return;
                }
                return;
            case 9:
                xpc xpcVar = (xpc) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                Drawable[] drawableArr3 = PhotoViewer.i9;
                xpcVar.a(bitmap);
                return;
            case 10:
                PhotoViewer photoViewer3 = (PhotoViewer) this.b;
                et8 et8Var = (et8) this.c;
                Drawable[] drawableArr4 = PhotoViewer.i9;
                et8Var.e.h();
                et8Var.c.postRunnable(new hz6((byte) 0));
                photoViewer3.i0.removeView(photoViewer3.R1);
                return;
            case 11:
                ho hoVar = (ho) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                Drawable[] drawableArr5 = PhotoViewer.i9;
                ArrayList arrayList2 = hoVar.h;
                eo eoVar = hoVar.n;
                if (eoVar != null) {
                    arrayList2.add(eoVar);
                }
                eo eoVar2 = hoVar.r;
                if (eoVar2 != null) {
                    arrayList2.add(eoVar2);
                }
                eo eoVar3 = hoVar.s;
                if (eoVar3 != null) {
                    arrayList2.add(eoVar3);
                }
                hoVar.n = new eo(bitmap2);
                hoVar.r = null;
                hoVar.s = null;
                hoVar.t();
                return;
            case 12:
                ts8 ts8Var = (ts8) this.b;
                ((View) this.c).setOutlineProvider(null);
                PhotoViewer photoViewer4 = ts8Var.c;
                ImageView imageView = photoViewer4.A3;
                if (imageView != null) {
                    imageView.setOutlineProvider(null);
                }
                xt8 xt8Var = photoViewer4.I2;
                if (xt8Var != null) {
                    xt8Var.setOutlineProvider(null);
                    return;
                }
                return;
            case 13:
                at8 at8Var = (at8) this.b;
                m2d m2dVar = (m2d) this.c;
                if (m2dVar.U() <= 0 || m2dVar.S() < m2dVar.U() - 590) {
                    return;
                }
                at8Var.a.i0.invalidate();
                return;
            case 14:
                s sVar = (s) this.b;
                et8 et8Var2 = (et8) this.c;
                et8Var2.e.h();
                et8Var2.c.postRunnable(new hz6((byte) 0));
                try {
                    sVar.b.i0.removeView(et8Var2);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 15:
                v vVar = (v) this.b;
                AnimatorSet animatorSet = (AnimatorSet) this.c;
                vVar.r.u7.d();
                animatorSet.start();
                return;
            case 16:
                v vVar2 = (v) this.b;
                du8 du8Var = (du8) this.c;
                vVar2.r.u4 = false;
                if (du8Var.s) {
                    return;
                }
                du8Var.a.u0(false, true);
                return;
            case 17:
                us8 us8Var = (us8) this.b;
                Runnable runnable = (Runnable) this.c;
                if (us8Var.b.r4 == runnable) {
                    runnable.run();
                    return;
                }
                return;
            case 18:
                mv8 mv8Var = (mv8) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                if (mv8Var.a == surfaceTexture && mv8Var.getSurfaceTexture() == null) {
                    mv8Var.setSurfaceTexture(surfaceTexture);
                    return;
                }
                return;
            case 19:
                ((h3d) this.b).b((l3d) this.c);
                return;
            case 20:
                kz8 kz8Var = (kz8) this.b;
                cn.g((String) this.c);
                kz8Var.b(true);
                return;
            case 21:
                kz8 kz8Var2 = (kz8) this.b;
                cn.g(fi7.i0(((TLRPC.PollAnswer) this.c).text, false));
                kz8Var2.b(true);
                return;
            case 22:
                kz8 kz8Var3 = (kz8) this.b;
                byte[] bArr = (byte[]) this.c;
                eqa B = eqa.B(kz8Var3.L.K1);
                fi7 fi7Var = kz8Var3.L;
                if (fi7Var != null && (fi7.q1(fi7Var) instanceof TLRPC.TL_messageMediaPoll)) {
                    long E0 = fi7.E0(fi7Var.k);
                    int i1 = fi7Var.i1();
                    TLMethod_messages_deletePollAnswer tLMethod_messages_deletePollAnswer = new TLMethod_messages_deletePollAnswer();
                    tLMethod_messages_deletePollAnswer.peer = B.getMessagesController().m1(E0);
                    tLMethod_messages_deletePollAnswer.msg_id = i1;
                    tLMethod_messages_deletePollAnswer.option = bArr;
                    ConnectionsManager connectionsManager = B.getConnectionsManager();
                    pv3 pv3Var = Utilities.d;
                    Objects.requireNonNull(pv3Var);
                    connectionsManager.sendRequestTyped(tLMethod_messages_deletePollAnswer, new dj2(pv3Var, b2), new mz8(B, (byte) 22));
                }
                kz8Var3.b(true);
                return;
            case 23:
                zp8 zp8Var = (zp8) this.b;
                mf2 mf2Var = (mf2) this.c;
                zp8Var.getClass();
                mf2Var.run();
                ((HashMap) zp8Var.b).remove(mf2Var);
                return;
            case 24:
                n09 n09Var = (n09) this.b;
                TLObject tLObject = (TLObject) this.c;
                n09Var.Q = false;
                if (tLObject instanceof TLRPC.SearchPostsFlood) {
                    TLRPC.SearchPostsFlood searchPostsFlood = (TLRPC.SearchPostsFlood) tLObject;
                    n09Var.d = searchPostsFlood;
                    if (searchPostsFlood.query_is_free) {
                        n09Var.a(false);
                        return;
                    } else {
                        n09Var.d();
                        n09Var.c.j3.O(true);
                        return;
                    }
                }
                return;
            case 25:
                ((kyc) this.b).a((Bitmap) this.c);
                return;
            case 26:
                ((s39) this.b).k((bsb) this.c);
                return;
            case 27:
                xh8 xh8Var = (xh8) this.b;
                bsb bsbVar4 = (bsb) this.c;
                s39 s39Var = (s39) xh8Var.d;
                Bitmap bitmap3 = s39Var.a;
                if (bitmap3 != null) {
                    bitmap3.recycle();
                    if (bsbVar4.M0 == s39Var.a) {
                        bsbVar4.M0 = null;
                    }
                    s39Var.a = null;
                    s39Var.invalidate();
                    return;
                }
                return;
            case 28:
                c49 c49Var = (c49) this.b;
                a49 a49Var = (a49) this.c;
                synchronized (c49Var.a) {
                    if (c49Var.f) {
                        return;
                    }
                    ArrayList arrayList3 = (ArrayList) c49Var.d.get(a49Var);
                    if (arrayList3 != null) {
                        int size2 = arrayList3.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj4 = arrayList3.get(i7);
                            i7++;
                            if (((b49) obj4).a != null) {
                                y39 y39Var = (y39) c49Var.c.get(a49Var);
                                if (y39Var != null) {
                                    ct4Var2 = y39Var.a;
                                } else {
                                    if (c49Var.a()) {
                                        try {
                                            of6 d2 = c49Var.h.a.d(a49Var.a, a49Var.b);
                                            d2.b();
                                            ct4Var = new ct4(d2, obj, b);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e2) {
                                            try {
                                                tk4.g(e2, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            ct4Var = new ct4(obj, e2, b);
                                        }
                                        synchronized (c49Var.a) {
                                            if (c49Var.f) {
                                                return;
                                            }
                                            if (y39Var == null && ((Throwable) ct4Var.c) == null) {
                                                c49Var.d(a49Var, ct4Var);
                                            }
                                            ArrayList arrayList4 = (ArrayList) c49Var.d.remove(a49Var);
                                            if (arrayList4 != null) {
                                                int size3 = arrayList4.size();
                                                while (i < size3) {
                                                    Object obj5 = arrayList4.get(i);
                                                    i++;
                                                    b49 b49Var = (b49) obj5;
                                                    try {
                                                        z39 z39Var = b49Var.a;
                                                        b49Var.a = null;
                                                        if (z39Var != null) {
                                                            z39Var.g(ct4Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e3) {
                                                        try {
                                                            tk4.g(e3, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    ct4Var2 = new ct4(obj, c49Var.n, b);
                                }
                                ct4Var = ct4Var2;
                                synchronized (c49Var.a) {
                                }
                            }
                        }
                    }
                    c49Var.d.remove(a49Var);
                    return;
                }
            default:
                ((PrivacyControlActivity) this.b).Q0((TLObject) this.c);
                return;
        }
    }
}
