// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dr1(e eVar, TLRPC.TL_error tL_error, l31 l31Var, ef efVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = tL_error;
        this.b = l31Var;
        this.e = efVar;
    }

    private final void a() {
        o55 o55Var = (o55) this.c;
        ((co1) this.d).N0(o55Var.a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        l31 l31Var = (l31) this.b;
        ef efVar = (ef) this.e;
        if (eVar != null && tL_error != null) {
            d61.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof yx1) && tL_error == null) {
            ((yx1) eVar).Pc();
        }
        l31Var.c(false);
        efVar.dismiss();
    }

    private final void c() {
        c cVar = (c) this.c;
        ye5 ye5Var = (ye5) this.d;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        ye5Var.close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void d() {
        te5 te5Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        b bVar = (b) this.b;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            kyc kycVar = (kyc) cVar.q.remove(wallettransaction);
            if (kycVar != null) {
                kycVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (te5Var = cVar.o) != null) {
                te5Var.i(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.g0();
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        fh5 fh5Var = (fh5) this.c;
        ye5 ye5Var = (ye5) this.d;
        bh5 bh5Var = (bh5) this.e;
        je5 je5Var = (je5) this.b;
        try {
            jSONObject = WalletEngine2.signData(ye5Var, bh5Var.a, bh5Var.h, bh5Var.g, new JSONObject(bh5Var.k), fh5.n(bh5Var.a.manifest.url), fh5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = fh5.h("sign data", e);
            jSONObject = null;
        }
        cn.g3(new gm7((Object) fh5Var, (Object) bh5Var, (Object) ye5Var, (Object) je5Var, (Object) jSONObject, (Object) h, (byte) 16));
    }

    private final void f() {
        ((fh5) this.c).l((TL_wallet.tonConnectSession) this.d, (String) this.e, (ga2) this.b);
    }

    private final void g() {
        byte[] bArr = (byte[]) this.c;
        je5 je5Var = (je5) this.d;
        String str = (String) this.e;
        xg5 xg5Var = (xg5) this.b;
        if (bArr == null) {
            je5Var.a(str);
        } else {
            xg5Var.a(bArr);
        }
    }

    private final void h() {
        fh5 fh5Var = (fh5) this.c;
        ah5 ah5Var = (ah5) this.d;
        lq3 lq3Var = (lq3) this.e;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.b;
        c cVar = fh5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        byte[] bArr = G == null ? null : (byte[]) G.clone();
        je5 je5Var = new je5((Object) ah5Var, (Object) lq3Var, (byte) 5);
        if (A == null || bArr == null) {
            je5Var.a("Wallet is not ready");
        } else {
            cVar.H(true, false, false, new fg5(fh5Var, (Object) je5Var, (TLObject) tonconnectsession, A, bArr, (Object) ah5Var, (byte) 1));
        }
    }

    private final void i() {
        int i;
        sh5 sh5Var = (sh5) this.c;
        f81 f81Var = (f81) this.d;
        int[] iArr = (int[]) this.e;
        f81 f81Var2 = (f81) this.b;
        boolean a = sh5Var.a();
        boolean z = false;
        f81Var.setText(xo6.M0(iArr[0] == 2 ? 2131742347 : 2131742608, null));
        f81Var.setEnabled((a || sh5Var.d || ((i = iArr[0]) != 1 && i != 2)) ? false : true);
        if (!a && !sh5Var.d) {
            z = true;
        }
        f81Var2.setEnabled(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0206, code lost:
    
        if (r5 != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0215, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r24v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, vj] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Throwable th;
        TLRPC.TL_webPage tL_webPage;
        float f;
        float f2;
        g9b g9bVar;
        Dialog dialog;
        g9b g9bVar2;
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup viewGroup;
        qk2 qk2Var;
        String[] strArr;
        pk2 pk2Var;
        ArrayList arrayList;
        int i5;
        int i6;
        long F1;
        int i7;
        String lowerCase;
        boolean z2;
        String K;
        String str;
        String str2;
        String str3;
        ?? r1;
        CountDownLatch countDownLatch;
        byte b = this.a;
        byte b2 = 4;
        int i8 = -1;
        byte b3 = 2;
        int i9 = 0;
        Object obj = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                yx1 yx1Var = (yx1) obj4;
                fi7 fi7Var = (fi7) obj3;
                ef efVar = (ef) obj2;
                boolean[] zArr = (boolean[]) obj;
                try {
                    tL_webPage = bz6.d(fi7Var);
                    th = null;
                    z = true;
                } catch (Throwable th2) {
                    z = true;
                    tk4.g(th2, true);
                    th = th2;
                    tL_webPage = null;
                }
                cn.g3(new zoa(yx1Var, efVar, zArr, (th != null || tL_webPage == null) ? false : z, fi7Var, tL_webPage));
                return;
            case 1:
                ImageView imageView = (ImageView) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj)[0]) {
                    imageView = imageView2;
                }
                g93 g93Var = (g93) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f0(g93Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(m93.f);
                ofFloat.start();
                return;
            case 2:
                ((yx1) obj4).F9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (o) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final g5b g5bVar = (g5b) obj3;
                int[] iArr = (int[]) obj2;
                nqa nqaVar = (nqa) obj;
                float f3 = ChatActivityEnterView.s9;
                int[] iArr2 = chatActivityEnterView.F3;
                if (chatActivityEnterView.u0 != null) {
                    Dialog dialog2 = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(g5bVar, mgf.e(40, 40, 3));
                    dialog2.setContentView(frameLayout);
                    dialog2.getWindow().setLayout(-1, -1);
                    dialog2.getWindow().clearFlags(1024);
                    dialog2.getWindow().clearFlags(67108864);
                    dialog2.getWindow().clearFlags(TLObject.FLAG_27);
                    dialog2.getWindow().addFlags(TLObject.FLAG_31);
                    dialog2.getWindow().addFlags(512);
                    dialog2.getWindow().addFlags(131072);
                    dialog2.getWindow().getAttributes().windowAnimations = 0;
                    dialog2.getWindow().getDecorView().setSystemUiVisibility(1792);
                    dialog2.getWindow().setStatusBarColor(0);
                    dialog2.getWindow().setNavigationBarColor(0);
                    cn.p3(dialog2, l8c.v0(null, l8c.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        cn.m3(dialog2, cn.B(l8c.v0(null, l8c.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.w0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.w0;
                    chatActivityEnterView.t0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    final float f5 = iArr2[1];
                    float M = cn.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.w0 + M + cn.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.x0 + M + 0.0f;
                    g5bVar.setTranslationX(M2);
                    g5bVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.t0.getLayoutParams().width * (chatActivityEnterView.o9 ? chatActivityEnterView.t0.getScaleX() : 1.0f)) / cn.M(40.0f);
                    g5bVar.setPivotX(0.0f);
                    g5bVar.setPivotY(0.0f);
                    g5bVar.setScaleX(0.75f);
                    g5bVar.setScaleY(0.75f);
                    g5bVar.getViewTreeObserver().addOnDrawListener(new n02(g5bVar, nqaVar));
                    dialog2.show();
                    if (chatActivityEnterView.o9) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.t0.setScaleX(1.0f);
                        chatActivityEnterView.t0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.t0.setAlpha(f);
                    m02 m02Var = chatActivityEnterView.u0;
                    boolean z3 = chatActivityEnterView.o9;
                    kz3 kz3Var = g9b.q;
                    if (z3) {
                        g9bVar = null;
                        f2 = 0.5f;
                    } else {
                        g9b g9bVar3 = new g9b(chatActivityEnterView.t0, kz3Var);
                        f2 = 0.5f;
                        g9bVar3.m = ds1.k(0.5f, 750.0f, f);
                        g9bVar = g9bVar3;
                    }
                    boolean z4 = chatActivityEnterView.o9;
                    kz3 kz3Var2 = g9b.r;
                    if (z4) {
                        dialog = dialog2;
                        g9bVar2 = null;
                    } else {
                        dialog = dialog2;
                        g9b g9bVar4 = new g9b(chatActivityEnterView.t0, kz3Var2);
                        g9bVar4.m = ds1.k(f2, 750.0f, f);
                        g9bVar2 = g9bVar4;
                    }
                    g9b g9bVar5 = new g9b(chatActivityEnterView.t0, g9b.v);
                    g9bVar5.m = ds1.k(0.0f, 750.0f, f);
                    final byte b4 = 0;
                    final Dialog dialog3 = dialog;
                    g9bVar5.a(new lz3() { // from class: gz1
                        @Override // lz3
                        public final void a(g9b g9bVar6, boolean z5, float f7, float f8) {
                            byte b5 = b4;
                            float f9 = f5;
                            float f10 = f4;
                            g5b g5bVar2 = g5bVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b5) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        g5bVar2.setTranslationX(f10);
                                        g5bVar2.setTranslationY(f9);
                                        qqa qqaVar = chatActivityEnterView2.t0;
                                        qqaVar.getClass();
                                        qqaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new o02(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        g5bVar2.setTranslationX(f10);
                                        g5bVar2.setTranslationY(f9);
                                        qqa qqaVar2 = chatActivityEnterView2.t0;
                                        qqaVar2.getClass();
                                        qqaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new o02(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    g9b g9bVar6 = new g9b(g5bVar, g9b.o);
                    g9bVar6.b = qhf.a(M2, f4 - cn.M(6.0f), M2);
                    g9bVar6.c = true;
                    g9bVar6.m = ds1.k(f4, 700.0f, 0.75f);
                    g9bVar6.h = f4 - cn.M(6.0f);
                    g9b g9bVar7 = new g9b(g5bVar, g9b.p);
                    g9bVar7.b = qhf.a(f6, f6, cn.M(6.0f) + f5);
                    g9bVar7.c = true;
                    g9bVar7.m = ds1.k(f5, 700.0f, 0.75f);
                    g9bVar7.g = cn.M(6.0f) + f5;
                    g9bVar7.b(new p02(f5, g5bVar));
                    final byte b5 = 1;
                    g9bVar7.a(new lz3() { // from class: gz1
                        @Override // lz3
                        public final void a(g9b g9bVar62, boolean z5, float f7, float f8) {
                            byte b52 = b5;
                            float f9 = f5;
                            float f10 = f4;
                            g5b g5bVar2 = g5bVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b52) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        g5bVar2.setTranslationX(f10);
                                        g5bVar2.setTranslationY(f9);
                                        qqa qqaVar = chatActivityEnterView2.t0;
                                        qqaVar.getClass();
                                        qqaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new o02(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        g5bVar2.setTranslationX(f10);
                                        g5bVar2.setTranslationY(f9);
                                        qqa qqaVar2 = chatActivityEnterView2.t0;
                                        qqaVar2.getClass();
                                        qqaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new o02(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    g9b g9bVar8 = new g9b(g5bVar, kz3Var);
                    g9bVar8.m = ds1.k(scaleX, 1000.0f, 1.0f);
                    g9b g9bVar9 = new g9b(g5bVar, kz3Var2);
                    g9bVar9.m = ds1.k(scaleX, 1000.0f, 1.0f);
                    m02Var.l(g9bVar, g9bVar2, g9bVar5, g9bVar6, g9bVar7, g9bVar8, g9bVar9);
                    return;
                }
                return;
            case 4:
                float f7 = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj4).L1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                z65 z65Var = (z65) obj3;
                vad vadVar = (vad) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.z6 == z65Var) {
                    chatActivityEnterView2.z6 = null;
                }
                vadVar.setLanguagePillAlpha(1.0f);
                vadVar.setLanguageMenuUp(false);
                cn.F2(frameLayout2);
                return;
            case 6:
                va2 va2Var = (va2) obj4;
                Context context = (Context) obj3;
                h8c h8cVar = (h8c) obj;
                long j = va2Var.n0;
                final g31 g31Var = new g31((Object) va2Var, obj2, (byte) 28);
                wd wdVar = new wd((byte) 10);
                if (h8cVar != null) {
                    i = h8cVar.f(l8c.d5);
                    i2 = h8cVar.f(l8c.b5);
                    h8cVar.f(l8c.sj);
                    h8cVar.f(l8c.wj);
                    h8cVar.f(l8c.y8);
                    h8cVar.f(l8c.A8);
                    h8cVar.f(l8c.c6);
                    i3 = h8cVar.f(l8c.Bi);
                    i4 = h8cVar.f(l8c.xi);
                    h8cVar.f(l8c.zi);
                } else {
                    int v0 = l8c.v0(null, l8c.d5, false);
                    int v02 = l8c.v0(null, l8c.b5, false);
                    l8c.v0(null, l8c.sj, false);
                    l8c.v0(null, l8c.wj, false);
                    l8c.v0(null, l8c.y8, false);
                    l8c.v0(null, l8c.A8, false);
                    l8c.v0(null, l8c.c6, false);
                    int v03 = l8c.v0(null, l8c.Bi, false);
                    int v04 = l8c.v0(null, l8c.xi, false);
                    l8c.v0(null, l8c.zi, false);
                    i = v0;
                    i2 = v02;
                    i3 = v03;
                    i4 = v04;
                }
                Pattern pattern = el.a;
                if (context != null) {
                    final int g = (int) pq7.v1(hwc.w0).r4.W.g(TimeUnit.SECONDS);
                    final fxd fxdVar = new fxd(context, h8cVar);
                    Object obj5 = fxdVar.b;
                    ((i01) obj5).x0 = false;
                    final h68 h68Var = new h68(context, h8cVar);
                    h68Var.setTextColor(i);
                    h68Var.setTextOffset(cn.M(10.0f));
                    h68Var.setItemCount(5);
                    final gk gkVar = new gk(context, h8cVar);
                    gkVar.setWrapSelectorWheel(true);
                    gkVar.setAllItemsCount(24);
                    gkVar.setItemCount(5);
                    gkVar.setTextColor(i);
                    gkVar.setTextOffset(-cn.M(10.0f));
                    hk hkVar = new hk(context, h8cVar);
                    hkVar.setWrapSelectorWheel(true);
                    hkVar.setAllItemsCount(60);
                    hkVar.setItemCount(5);
                    hkVar.setTextColor(i);
                    hkVar.setTextOffset(-cn.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? vjVar = new vj(context, h68Var, gkVar, hkVar, (byte) 3);
                    vjVar.setOrientation(1);
                    frameLayout3.addView(vjVar, mgf.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    vjVar.addView(frameLayout4, mgf.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(xo6.M0(2131744277, null));
                    textView.setTextColor(i);
                    ax2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, mgf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    vjVar.addView(linearLayout, mgf.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    n9c.X(textView2, l8c.k5, h8cVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 3);
                    acVar.setText(xo6.M0(2131744278, null));
                    anf.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(h68Var, mgf.l(0.5f, 0, j38.s4));
                    h68Var.setMinValue(0);
                    h68Var.setMaxValue(365);
                    h68Var.setWrapSelectorWheel(false);
                    h68Var.setFormatter(new wh((byte) 2));
                    zh zhVar = new zh(g, h68Var, gkVar, hkVar, textView2);
                    hk hkVar2 = hkVar;
                    h68Var.setOnValueChangedListener(zhVar);
                    gkVar.setMinValue(0);
                    gkVar.setMaxValue(23);
                    int i10 = i2;
                    linearLayout.addView(gkVar, mgf.l(0.2f, 0, j38.s4));
                    gkVar.setFormatter(new wh((byte) 3));
                    gkVar.setOnValueChangedListener(zhVar);
                    hkVar2.setMinValue(0);
                    hkVar2.setMaxValue(59);
                    hkVar2.setValue(0);
                    hkVar2.setFormatter(new wh((byte) 4));
                    linearLayout.addView(hkVar2, mgf.l(0.3f, 0, j38.s4));
                    hkVar2.setOnValueChangedListener(zhVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = frameLayout3;
                    } else {
                        long j2 = 1000 * j;
                        viewGroup = frameLayout3;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            hkVar2 = hkVar2;
                            hkVar2.setValue(calendar.get(12));
                            gkVar.setValue(calendar.get(11));
                            h68Var.setValue(timeInMillis);
                        } else {
                            hkVar2 = hkVar2;
                        }
                    }
                    final boolean[] zArr2 = {true};
                    el.g(null, null, 0L, g, 3, h68Var, gkVar, hkVar2);
                    el.e(textView2, h68Var, gkVar, hkVar2);
                    acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(i3);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(cn.o());
                    acVar.setBackground(d8c.e(i4, 24.0f));
                    vjVar.addView(acVar, mgf.t(-1, 48, 83, 14, 15, 14, 16));
                    final hk hkVar3 = hkVar2;
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: ai
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr2[0] = false;
                            long j3 = g;
                            h68 h68Var2 = h68Var;
                            gk gkVar2 = gkVar;
                            hk hkVar4 = hkVar3;
                            boolean g2 = el.g(null, null, 0L, j3, 3, h68Var2, gkVar2, hkVar4);
                            el.e(textView2, h68Var2, gkVar2, hkVar4);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, h68Var2.getValue());
                            calendar2.set(11, gkVar2.getValue());
                            calendar2.set(12, hkVar4.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            g31Var.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((i01) fxdVar.b).z0.run();
                        }
                    });
                    vjVar.addView(textView2, mgf.t(-1, -2, 83, 14, 0, 14, 16));
                    i01 i01Var = (i01) obj5;
                    i01Var.Q = viewGroup;
                    i01Var.show();
                    i01Var.setOnDismissListener(new h5(wdVar, zArr2, (byte) 3));
                    i01Var.o0(i10);
                    i01Var.F(i10);
                    return;
                }
                return;
            case 7:
                ((qb2) obj4).N.g5((nn0) obj3, (TL_iv.PageBlock) obj2);
                ((g76) obj).v();
                return;
            case 8:
                ((te2) obj4).i0((ef[]) obj3, (TLRPC.Chat) obj2, (jp5) obj);
                return;
            case 9:
                di2 di2Var = (di2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                di2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    di2Var.m0(twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                qk2 qk2Var2 = (qk2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                hg hgVar = (hg) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    hgVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qk2Var2.getParentActivity());
                String M0 = xo6.M0(R.string.AppName, "AppName");
                ef efVar2 = alertDialog$Builder.a;
                efVar2.V = M0;
                efVar2.X = xo6.a0(null, null, 2131754343, uwc.r(user));
                alertDialog$Builder.j(xo6.M0(2131747393, "OK"), new af1((Object) hgVar, (byte) 27));
                alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
                qk2Var2.showDialog(efVar2);
                return;
            case 11:
                pk2 pk2Var2 = (pk2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                qk2 qk2Var3 = pk2Var2.H;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    cn.g3(new fo7((Object) pk2Var2, (Object) new ArrayList(), (Object) new mv6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = xo6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i11 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i11];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                String[] strArr3 = strArr2;
                ArrayList arrayList4 = new ArrayList();
                mv6 mv6Var = new mv6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i12);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            qk2Var = qk2Var3;
                            strArr = strArr3;
                            F1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            qk2Var = qk2Var3;
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                F1 = fi7.F1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                pk2Var = pk2Var2;
                                arrayList = arrayList2;
                                i5 = size;
                                i6 = i12;
                                i12 = i6 + 1;
                                strArr3 = strArr;
                                qk2Var3 = qk2Var;
                                pk2Var2 = pk2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            }
                        }
                        if (F1 > 0) {
                            TLRPC.User a2 = qk2Var.getMessagesController().a2(Long.valueOf(F1));
                            i7 = size;
                            i6 = i12;
                            if (a2.id == qk2Var.getUserConfig().e()) {
                                pk2Var = pk2Var2;
                                arrayList = arrayList2;
                                i5 = i7;
                                i12 = i6 + 1;
                                strArr3 = strArr;
                                qk2Var3 = qk2Var;
                                pk2Var2 = pk2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            } else {
                                lowerCase = uwc.r(a2).toLowerCase();
                                String p = uwc.p(a2);
                                String str4 = a2.first_name;
                                pk2Var = pk2Var2;
                                str2 = a2.last_name;
                                str = str4;
                                K = p;
                                z2 = false;
                            }
                        } else {
                            i7 = size;
                            i6 = i12;
                            TLRPC.Chat N0 = qk2Var.getMessagesController().N0(Long.valueOf(-F1));
                            lowerCase = N0.title.toLowerCase();
                            z2 = false;
                            K = hh2.K(N0, false);
                            str = N0.title;
                            pk2Var = pk2Var2;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i5 = i7;
                        String S02 = xo6.D0().S0(lowerCase, true, z2);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z5 = false;
                        int i13 = 0;
                        while (true) {
                            if (i13 < i11) {
                                boolean z6 = z5;
                                String str5 = strArr[i13];
                                if (lowerCase.startsWith(str5) || dg9.t(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || dg9.t(" ", str5, S02)))) {
                                    str3 = lowerCase;
                                    r1 = 1;
                                } else if (K == null || !K.startsWith(str5)) {
                                    str3 = lowerCase;
                                    r1 = z6;
                                } else {
                                    str3 = lowerCase;
                                    r1 = 2;
                                }
                                if (r1 != 0) {
                                    if (r1 == 1) {
                                        arrayList5.add(cn.s0(str, str2, str5));
                                    } else {
                                        arrayList5.add(cn.s0(y50.i("@", K), null, "@" + str5));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i13++;
                                    z5 = r1;
                                    lowerCase = str3;
                                }
                            }
                        }
                        i12 = i6 + 1;
                        strArr3 = strArr;
                        qk2Var3 = qk2Var;
                        pk2Var2 = pk2Var;
                        arrayList2 = arrayList;
                        size = i5;
                    }
                }
                qk2 qk2Var4 = qk2Var3;
                String[] strArr4 = strArr3;
                pk2 pk2Var3 = pk2Var2;
                if (arrayList3 != null) {
                    for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                        TLRPC.User a22 = qk2Var4.getMessagesController().a2(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i14)).user_id));
                        if (a22.id != qk2Var4.getUserConfig().e()) {
                            String lowerCase3 = uwc.r(a22).toLowerCase();
                            String S03 = xo6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i11) {
                                    String str6 = strArr4[i15];
                                    if (lowerCase3.startsWith(str6) || dg9.t(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || dg9.t(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = uwc.p(a22);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(cn.s0(a22.first_name, a22.last_name, str6));
                                        } else {
                                            arrayList5.add(cn.s0("@" + uwc.p(a22), null, "@" + str6));
                                        }
                                        arrayList4.add(a22);
                                        mv6Var.k(a22.id, a22);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                cn.g3(new fo7((Object) pk2Var3, (Object) arrayList4, (Object) mv6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                ni3 ni3Var = (ni3) obj4;
                nd0 nd0Var = (nd0) obj3;
                String str7 = nd0Var.a;
                pqc pqcVar = (pqc) obj2;
                lc0 lc0Var = (lc0) obj;
                ni3Var.getClass();
                Logger logger = ni3.f;
                try {
                    kqc a = ni3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        pqcVar.c(new IllegalArgumentException(str8));
                    } else {
                        ni3Var.e.i(new ez2(ni3Var, nd0Var, ((xg1) a).a(lc0Var), b2));
                        pqcVar.c(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    pqcVar.c(e);
                    return;
                }
            case 13:
                m84 m84Var = (m84) obj4;
                ef[] efVarArr = (ef[]) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                fxd fxdVar2 = (fxd) obj;
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    m31.u(((p84) m84Var.c.b).J.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((i01) fxdVar2.b).z0.run();
                    return;
                }
                return;
            case 14:
                j94 j94Var = (j94) obj4;
                TLMethod_messages_getStickers tLMethod_messages_getStickers = (TLMethod_messages_getStickers) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = j94Var.s;
                k94 k94Var = j94Var.x;
                if (k94Var.Q == j94Var.b) {
                    k94Var.P = 0;
                    if (tLMethod_messages_getStickers.emoticon.equals(j94Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        while (i9 < size3) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i9);
                            if (j94Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                            i9++;
                        }
                        if (size2 != arrayList7.size()) {
                            j94Var.f.put(arrayList7, k94Var.R);
                            if (size2 == 0) {
                                j94Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 15:
                bl4 bl4Var = (bl4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                bl4Var.getClass();
                ThreadLocal threadLocal = bl4.k;
                long currentTimeMillis = System.currentTimeMillis();
                bl4Var.c();
                boolean z7 = arrayList8.size() > 1;
                if (z7) {
                    threadLocal.set(new HashSet());
                }
                for (int i16 = 0; i16 < arrayList8.size(); i16++) {
                    try {
                        ((fi7) arrayList8.get(i16)).L(false);
                    } catch (Throwable th3) {
                        try {
                            tk4.g(th3, true);
                            break;
                        } finally {
                            if (z7) {
                                threadLocal.remove();
                            }
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                break;
            case 16:
                bl4 bl4Var2 = (bl4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                bl4Var2.getClass();
                try {
                    bl4Var2.c();
                    al4 al4Var = new al4();
                    for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                        al4 f8 = bl4Var2.f(((y81) arrayList9.get(i17)).a, al4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList10);
                                }
                                ((y81) arrayList9.get(i17)).d = f8.c == 23;
                                arrayList10.add((y81) arrayList9.get(i17));
                            }
                        }
                    }
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            case 17:
                ((ql4) obj4).s((String) obj3, (String) obj2, (epb) obj, null, true, false);
                return;
            case 18:
                nw4 nw4Var = (nw4) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                kyc kycVar = (kyc) obj;
                nw4Var.t2 = -1;
                e eVar = nw4Var.q1;
                go4.F0((TLRPC.TL_error) obj3, eVar, d61.b0(eVar));
                if (tLObject6 == null) {
                    nw4Var.f2.a(false);
                    return;
                }
                if (tLObject6 instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject6;
                    ArrayList<TLRPC.Update> arrayList11 = updates.updates;
                    if (arrayList11.isEmpty()) {
                        TLRPC.Update update = updates.update;
                        if (update instanceof TL_update.TL_updateDialogFilter) {
                            i8 = ((TL_update.TL_updateDialogFilter) update).id;
                        }
                    } else {
                        while (true) {
                            if (i9 < arrayList11.size()) {
                                if (arrayList11.get(i9) instanceof TL_update.TL_updateDialogFilter) {
                                    i8 = ((TL_update.TL_updateDialogFilter) arrayList11.get(i9)).id;
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                }
                if (nw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                    eVar.getMessagesController().o3(true, new l91(nw4Var, kycVar, i8, b3));
                    return;
                }
                if (nw4Var.U1 != null) {
                    eVar.getMessagesController().F(nw4Var.S1, true);
                }
                nw4Var.u2 = true;
                nw4Var.dismiss();
                kycVar.a(Integer.valueOf(i8));
                return;
            case 19:
                ((gq3) obj4).Y4(((Integer) obj3).intValue());
                cn.h3(new ln4((ww1) obj2, (e) obj, (byte) 18), 200L);
                return;
            case 20:
                a();
                return;
            case 21:
                b();
                return;
            case 22:
                c();
                return;
            case 23:
                d();
                return;
            case 24:
                e();
                return;
            case 25:
                f();
                return;
            case 26:
                h();
                return;
            case 27:
                g();
                return;
            case 28:
                i();
                return;
            default:
                yl5 yl5Var = (yl5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) obj;
                k5 k5Var = yl5Var.m1;
                fh2 fh2Var = new fh2();
                yl5Var.S2 = fh2Var;
                fh2Var.b = new TLRPC.TL_groupCall();
                fh2 fh2Var2 = yl5Var.S2;
                TLRPC.GroupCall groupCall = fh2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                fh2Var2.c = chat == null ? 0L : chat.id;
                groupCall.schedule_date = yl5Var.b4;
                groupCall.flags |= 128;
                fh2Var2.C = k5Var;
                fh2Var2.y(inputPeer);
                fh2 fh2Var3 = yl5Var.S2;
                TLRPC.GroupCall groupCall2 = fh2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                fh2Var3.f();
                em5 em5Var = yl5Var.g4;
                fh2 fh2Var4 = yl5Var.S2;
                em5Var.c = fh2Var4;
                yl5Var.S3.setGroupCall(fh2Var4);
                fo5 fo5Var = yl5Var.f4;
                fh2 fh2Var5 = yl5Var.S2;
                fo5Var.c = fh2Var5;
                yl5Var.U1.J0(k5Var.a, fh2Var5.h(false));
                pq7 v1 = pq7.v1(k5Var.a);
                fh2 fh2Var6 = yl5Var.S2;
                v1.m4(fh2Var6.c, fh2Var6);
                return;
        }
    }

    public /* synthetic */ dr1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public /* synthetic */ dr1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
