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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class br1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ br1(e eVar, TLRPC.TL_error tL_error, j31 j31Var, ef efVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = tL_error;
        this.b = j31Var;
        this.e = efVar;
    }

    private final void a() {
        m55 m55Var = (m55) this.c;
        ((ao1) this.d).M0(m55Var.a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        j31 j31Var = (j31) this.b;
        ef efVar = (ef) this.e;
        if (eVar != null && tL_error != null) {
            b61.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof wx1) && tL_error == null) {
            ((wx1) eVar).Qc();
        }
        j31Var.c(false);
        efVar.dismiss();
    }

    private final void c() {
        c cVar = (c) this.c;
        ue5 ue5Var = (ue5) this.d;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        ue5Var.close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void d() {
        pe5 pe5Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        b bVar = (b) this.b;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            cxc cxcVar = (cxc) cVar.q.remove(wallettransaction);
            if (cxcVar != null) {
                cxcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (pe5Var = cVar.o) != null) {
                pe5Var.i(wallettransaction);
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
        bh5 bh5Var = (bh5) this.c;
        ue5 ue5Var = (ue5) this.d;
        xg5 xg5Var = (xg5) this.e;
        fe5 fe5Var = (fe5) this.b;
        try {
            jSONObject = WalletEngine2.signData(ue5Var, xg5Var.a, xg5Var.h, xg5Var.g, new JSONObject(xg5Var.k), bh5.n(xg5Var.a.manifest.url), bh5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = bh5.h("sign data", e);
            jSONObject = null;
        }
        cn.g3(new ol7((Object) bh5Var, (Object) xg5Var, (Object) ue5Var, (Object) fe5Var, (Object) jSONObject, (Object) h, (byte) 16));
    }

    private final void f() {
        ((bh5) this.c).l((TL_wallet.tonConnectSession) this.d, (String) this.e, (ea2) this.b);
    }

    private final void g() {
        byte[] bArr = (byte[]) this.c;
        fe5 fe5Var = (fe5) this.d;
        String str = (String) this.e;
        tg5 tg5Var = (tg5) this.b;
        if (bArr == null) {
            fe5Var.a(str);
        } else {
            tg5Var.a(bArr);
        }
    }

    private final void h() {
        bh5 bh5Var = (bh5) this.c;
        wg5 wg5Var = (wg5) this.d;
        jq3 jq3Var = (jq3) this.e;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.b;
        c cVar = bh5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        byte[] bArr = G == null ? null : (byte[]) G.clone();
        fe5 fe5Var = new fe5((Object) wg5Var, (Object) jq3Var, (byte) 5);
        if (A == null || bArr == null) {
            fe5Var.a("Wallet is not ready");
        } else {
            cVar.H(true, false, false, new bg5(bh5Var, (Object) fe5Var, (TLObject) tonconnectsession, A, bArr, (Object) wg5Var, (byte) 1));
        }
    }

    private final void i() {
        int i;
        oh5 oh5Var = (oh5) this.c;
        d81 d81Var = (d81) this.d;
        int[] iArr = (int[]) this.e;
        d81 d81Var2 = (d81) this.b;
        boolean a = oh5Var.a();
        boolean z = false;
        d81Var.setText(uo6.M0(iArr[0] == 2 ? 2131742350 : 2131742611, null));
        d81Var.setEnabled((a || oh5Var.d || ((i = iArr[0]) != 1 && i != 2)) ? false : true);
        if (!a && !oh5Var.d) {
            z = true;
        }
        d81Var2.setEnabled(z);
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
        h8b h8bVar;
        Dialog dialog;
        h8b h8bVar2;
        int i;
        int i2;
        int i3;
        int i4;
        ViewGroup viewGroup;
        ok2 ok2Var;
        String[] strArr;
        nk2 nk2Var;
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
                wx1 wx1Var = (wx1) obj4;
                qh7 qh7Var = (qh7) obj3;
                ef efVar = (ef) obj2;
                boolean[] zArr = (boolean[]) obj;
                try {
                    tL_webPage = my6.d(qh7Var);
                    th = null;
                    z = true;
                } catch (Throwable th2) {
                    z = true;
                    rk4.g(th2, true);
                    th = th2;
                    tL_webPage = null;
                }
                cn.g3(new zna(wx1Var, efVar, zArr, (th != null || tL_webPage == null) ? false : z, qh7Var, tL_webPage));
                return;
            case 1:
                ImageView imageView = (ImageView) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj)[0]) {
                    imageView = imageView2;
                }
                e93 e93Var = (e93) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f0(e93Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(k93.f);
                ofFloat.start();
                return;
            case 2:
                ((wx1) obj4).G9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (o) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final g4b g4bVar = (g4b) obj3;
                int[] iArr = (int[]) obj2;
                npa npaVar = (npa) obj;
                float f3 = ChatActivityEnterView.s9;
                int[] iArr2 = chatActivityEnterView.F3;
                if (chatActivityEnterView.u0 != null) {
                    Dialog dialog2 = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(g4bVar, eff.e(40, 40, 3));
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
                    cn.p3(dialog2, d7c.v0(null, d7c.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        cn.m3(dialog2, cn.B(d7c.v0(null, d7c.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.w0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.w0;
                    chatActivityEnterView.t0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    final float f5 = iArr2[1];
                    float M = cn.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.w0 + M + cn.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.x0 + M + 0.0f;
                    g4bVar.setTranslationX(M2);
                    g4bVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.t0.getLayoutParams().width * (chatActivityEnterView.o9 ? chatActivityEnterView.t0.getScaleX() : 1.0f)) / cn.M(40.0f);
                    g4bVar.setPivotX(0.0f);
                    g4bVar.setPivotY(0.0f);
                    g4bVar.setScaleX(0.75f);
                    g4bVar.setScaleY(0.75f);
                    g4bVar.getViewTreeObserver().addOnDrawListener(new l02(g4bVar, npaVar));
                    dialog2.show();
                    if (chatActivityEnterView.o9) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.t0.setScaleX(1.0f);
                        chatActivityEnterView.t0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.t0.setAlpha(f);
                    k02 k02Var = chatActivityEnterView.u0;
                    boolean z3 = chatActivityEnterView.o9;
                    iz3 iz3Var = h8b.q;
                    if (z3) {
                        h8bVar = null;
                        f2 = 0.5f;
                    } else {
                        h8b h8bVar3 = new h8b(chatActivityEnterView.t0, iz3Var);
                        f2 = 0.5f;
                        h8bVar3.m = bs1.k(0.5f, 750.0f, f);
                        h8bVar = h8bVar3;
                    }
                    boolean z4 = chatActivityEnterView.o9;
                    iz3 iz3Var2 = h8b.r;
                    if (z4) {
                        dialog = dialog2;
                        h8bVar2 = null;
                    } else {
                        dialog = dialog2;
                        h8b h8bVar4 = new h8b(chatActivityEnterView.t0, iz3Var2);
                        h8bVar4.m = bs1.k(f2, 750.0f, f);
                        h8bVar2 = h8bVar4;
                    }
                    h8b h8bVar5 = new h8b(chatActivityEnterView.t0, h8b.v);
                    h8bVar5.m = bs1.k(0.0f, 750.0f, f);
                    final byte b4 = 0;
                    final Dialog dialog3 = dialog;
                    h8bVar5.a(new jz3() { // from class: ez1
                        @Override // jz3
                        public final void a(h8b h8bVar6, boolean z5, float f7, float f8) {
                            byte b5 = b4;
                            float f9 = f5;
                            float f10 = f4;
                            g4b g4bVar2 = g4bVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b5) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        g4bVar2.setTranslationX(f10);
                                        g4bVar2.setTranslationY(f9);
                                        qpa qpaVar = chatActivityEnterView2.t0;
                                        qpaVar.getClass();
                                        qpaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new m02(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        g4bVar2.setTranslationX(f10);
                                        g4bVar2.setTranslationY(f9);
                                        qpa qpaVar2 = chatActivityEnterView2.t0;
                                        qpaVar2.getClass();
                                        qpaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new m02(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    h8b h8bVar6 = new h8b(g4bVar, h8b.o);
                    h8bVar6.b = igf.a(M2, f4 - cn.M(6.0f), M2);
                    h8bVar6.c = true;
                    h8bVar6.m = bs1.k(f4, 700.0f, 0.75f);
                    h8bVar6.h = f4 - cn.M(6.0f);
                    h8b h8bVar7 = new h8b(g4bVar, h8b.p);
                    h8bVar7.b = igf.a(f6, f6, cn.M(6.0f) + f5);
                    h8bVar7.c = true;
                    h8bVar7.m = bs1.k(f5, 700.0f, 0.75f);
                    h8bVar7.g = cn.M(6.0f) + f5;
                    h8bVar7.b(new n02(f5, g4bVar));
                    final byte b5 = 1;
                    h8bVar7.a(new jz3() { // from class: ez1
                        @Override // jz3
                        public final void a(h8b h8bVar62, boolean z5, float f7, float f8) {
                            byte b52 = b5;
                            float f9 = f5;
                            float f10 = f4;
                            g4b g4bVar2 = g4bVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b52) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        g4bVar2.setTranslationX(f10);
                                        g4bVar2.setTranslationY(f9);
                                        qpa qpaVar = chatActivityEnterView2.t0;
                                        qpaVar.getClass();
                                        qpaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new m02(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        g4bVar2.setTranslationX(f10);
                                        g4bVar2.setTranslationY(f9);
                                        qpa qpaVar2 = chatActivityEnterView2.t0;
                                        qpaVar2.getClass();
                                        qpaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new m02(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    h8b h8bVar8 = new h8b(g4bVar, iz3Var);
                    h8bVar8.m = bs1.k(scaleX, 1000.0f, 1.0f);
                    h8b h8bVar9 = new h8b(g4bVar, iz3Var2);
                    h8bVar9.m = bs1.k(scaleX, 1000.0f, 1.0f);
                    k02Var.l(h8bVar, h8bVar2, h8bVar5, h8bVar6, h8bVar7, h8bVar8, h8bVar9);
                    return;
                }
                return;
            case 4:
                float f7 = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj4).L1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                w65 w65Var = (w65) obj3;
                j9d j9dVar = (j9d) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.z6 == w65Var) {
                    chatActivityEnterView2.z6 = null;
                }
                j9dVar.setLanguagePillAlpha(1.0f);
                j9dVar.setLanguageMenuUp(false);
                cn.F2(frameLayout2);
                return;
            case 6:
                ta2 ta2Var = (ta2) obj4;
                Context context = (Context) obj3;
                z6c z6cVar = (z6c) obj;
                long j = ta2Var.n0;
                final e31 e31Var = new e31((Object) ta2Var, obj2, (byte) 28);
                wd wdVar = new wd((byte) 10);
                if (z6cVar != null) {
                    i = z6cVar.f(d7c.d5);
                    i2 = z6cVar.f(d7c.b5);
                    z6cVar.f(d7c.sj);
                    z6cVar.f(d7c.wj);
                    z6cVar.f(d7c.y8);
                    z6cVar.f(d7c.A8);
                    z6cVar.f(d7c.c6);
                    i3 = z6cVar.f(d7c.Bi);
                    i4 = z6cVar.f(d7c.xi);
                    z6cVar.f(d7c.zi);
                } else {
                    int v0 = d7c.v0(null, d7c.d5, false);
                    int v02 = d7c.v0(null, d7c.b5, false);
                    d7c.v0(null, d7c.sj, false);
                    d7c.v0(null, d7c.wj, false);
                    d7c.v0(null, d7c.y8, false);
                    d7c.v0(null, d7c.A8, false);
                    d7c.v0(null, d7c.c6, false);
                    int v03 = d7c.v0(null, d7c.Bi, false);
                    int v04 = d7c.v0(null, d7c.xi, false);
                    d7c.v0(null, d7c.zi, false);
                    i = v0;
                    i2 = v02;
                    i3 = v03;
                    i4 = v04;
                }
                Pattern pattern = el.a;
                if (context != null) {
                    final int g = (int) cq7.w1(yuc.w0).r4.W.g(TimeUnit.SECONDS);
                    final wvd wvdVar = new wvd(context, z6cVar);
                    Object obj5 = wvdVar.b;
                    ((h01) obj5).x0 = false;
                    final t58 t58Var = new t58(context, z6cVar);
                    t58Var.setTextColor(i);
                    t58Var.setTextOffset(cn.M(10.0f));
                    t58Var.setItemCount(5);
                    final gk gkVar = new gk(context, z6cVar);
                    gkVar.setWrapSelectorWheel(true);
                    gkVar.setAllItemsCount(24);
                    gkVar.setItemCount(5);
                    gkVar.setTextColor(i);
                    gkVar.setTextOffset(-cn.M(10.0f));
                    hk hkVar = new hk(context, z6cVar);
                    hkVar.setWrapSelectorWheel(true);
                    hkVar.setAllItemsCount(60);
                    hkVar.setItemCount(5);
                    hkVar.setTextColor(i);
                    hkVar.setTextOffset(-cn.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? vjVar = new vj(context, t58Var, gkVar, hkVar, (byte) 3);
                    vjVar.setOrientation(1);
                    frameLayout3.addView(vjVar, eff.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    vjVar.addView(frameLayout4, eff.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(uo6.M0(2131744280, null));
                    textView.setTextColor(i);
                    yw2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    f8c.X(textView2, d7c.k5, z6cVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 3);
                    acVar.setText(uo6.M0(2131744281, null));
                    slf.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(t58Var, eff.l(0.5f, 0, v28.s4));
                    t58Var.setMinValue(0);
                    t58Var.setMaxValue(365);
                    t58Var.setWrapSelectorWheel(false);
                    t58Var.setFormatter(new wh((byte) 2));
                    zh zhVar = new zh(g, t58Var, gkVar, hkVar, textView2);
                    hk hkVar2 = hkVar;
                    t58Var.setOnValueChangedListener(zhVar);
                    gkVar.setMinValue(0);
                    gkVar.setMaxValue(23);
                    int i10 = i2;
                    linearLayout.addView(gkVar, eff.l(0.2f, 0, v28.s4));
                    gkVar.setFormatter(new wh((byte) 3));
                    gkVar.setOnValueChangedListener(zhVar);
                    hkVar2.setMinValue(0);
                    hkVar2.setMaxValue(59);
                    hkVar2.setValue(0);
                    hkVar2.setFormatter(new wh((byte) 4));
                    linearLayout.addView(hkVar2, eff.l(0.3f, 0, v28.s4));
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
                            t58Var.setValue(timeInMillis);
                        } else {
                            hkVar2 = hkVar2;
                        }
                    }
                    final boolean[] zArr2 = {true};
                    el.g(null, null, 0L, g, 3, t58Var, gkVar, hkVar2);
                    el.e(textView2, t58Var, gkVar, hkVar2);
                    acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(i3);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(cn.o());
                    acVar.setBackground(v6c.e(i4, 24.0f));
                    vjVar.addView(acVar, eff.t(-1, 48, 83, 14, 15, 14, 16));
                    final hk hkVar3 = hkVar2;
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: ai
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr2[0] = false;
                            long j3 = g;
                            t58 t58Var2 = t58Var;
                            gk gkVar2 = gkVar;
                            hk hkVar4 = hkVar3;
                            boolean g2 = el.g(null, null, 0L, j3, 3, t58Var2, gkVar2, hkVar4);
                            el.e(textView2, t58Var2, gkVar2, hkVar4);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, t58Var2.getValue());
                            calendar2.set(11, gkVar2.getValue());
                            calendar2.set(12, hkVar4.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            e31Var.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((h01) wvdVar.b).z0.run();
                        }
                    });
                    vjVar.addView(textView2, eff.t(-1, -2, 83, 14, 0, 14, 16));
                    h01 h01Var = (h01) obj5;
                    h01Var.Q = viewGroup;
                    h01Var.show();
                    h01Var.setOnDismissListener(new h5(wdVar, zArr2, (byte) 3));
                    h01Var.o0(i10);
                    h01Var.F(i10);
                    return;
                }
                return;
            case 7:
                ((ob2) obj4).N.h5((mn0) obj3, (TL_iv.PageBlock) obj2);
                ((d76) obj).v();
                return;
            case 8:
                ((se2) obj4).i0((ef[]) obj3, (TLRPC.Chat) obj2, (fp5) obj);
                return;
            case 9:
                bi2 bi2Var = (bi2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                bi2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    bi2Var.m0(twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                ok2 ok2Var2 = (ok2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                hg hgVar = (hg) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    hgVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ok2Var2.getParentActivity());
                String M0 = uo6.M0(R.string.AppName, "AppName");
                ef efVar2 = alertDialog$Builder.a;
                efVar2.V = M0;
                efVar2.X = uo6.a0(null, null, 2131754343, lvc.r(user));
                alertDialog$Builder.j(uo6.M0(2131747396, "OK"), new ye1((Object) hgVar, (byte) 27));
                alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                ok2Var2.showDialog(efVar2);
                return;
            case 11:
                nk2 nk2Var2 = (nk2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ok2 ok2Var3 = nk2Var2.H;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    cn.g3(new rn7((Object) nk2Var2, (Object) new ArrayList(), (Object) new jv6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = uo6.D0().S0(lowerCase2, true, false);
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
                jv6 jv6Var = new jv6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i12);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            ok2Var = ok2Var3;
                            strArr = strArr3;
                            F1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            ok2Var = ok2Var3;
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                F1 = qh7.F1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                nk2Var = nk2Var2;
                                arrayList = arrayList2;
                                i5 = size;
                                i6 = i12;
                                i12 = i6 + 1;
                                strArr3 = strArr;
                                ok2Var3 = ok2Var;
                                nk2Var2 = nk2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            }
                        }
                        if (F1 > 0) {
                            TLRPC.User b22 = ok2Var.getMessagesController().b2(Long.valueOf(F1));
                            i7 = size;
                            i6 = i12;
                            if (b22.id == ok2Var.getUserConfig().e()) {
                                nk2Var = nk2Var2;
                                arrayList = arrayList2;
                                i5 = i7;
                                i12 = i6 + 1;
                                strArr3 = strArr;
                                ok2Var3 = ok2Var;
                                nk2Var2 = nk2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            } else {
                                lowerCase = lvc.r(b22).toLowerCase();
                                String p = lvc.p(b22);
                                String str4 = b22.first_name;
                                nk2Var = nk2Var2;
                                str2 = b22.last_name;
                                str = str4;
                                K = p;
                                z2 = false;
                            }
                        } else {
                            i7 = size;
                            i6 = i12;
                            TLRPC.Chat O0 = ok2Var.getMessagesController().O0(Long.valueOf(-F1));
                            lowerCase = O0.title.toLowerCase();
                            z2 = false;
                            K = fh2.K(O0, false);
                            str = O0.title;
                            nk2Var = nk2Var2;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i5 = i7;
                        String S02 = uo6.D0().S0(lowerCase, true, z2);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z5 = false;
                        int i13 = 0;
                        while (true) {
                            if (i13 < i11) {
                                boolean z6 = z5;
                                String str5 = strArr[i13];
                                if (lowerCase.startsWith(str5) || hd9.s(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || hd9.s(" ", str5, S02)))) {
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
                        ok2Var3 = ok2Var;
                        nk2Var2 = nk2Var;
                        arrayList2 = arrayList;
                        size = i5;
                    }
                }
                ok2 ok2Var4 = ok2Var3;
                String[] strArr4 = strArr3;
                nk2 nk2Var3 = nk2Var2;
                if (arrayList3 != null) {
                    for (int i14 = 0; i14 < arrayList3.size(); i14++) {
                        TLRPC.User b23 = ok2Var4.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i14)).user_id));
                        if (b23.id != ok2Var4.getUserConfig().e()) {
                            String lowerCase3 = lvc.r(b23).toLowerCase();
                            String S03 = uo6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i11) {
                                    String str6 = strArr4[i15];
                                    if (lowerCase3.startsWith(str6) || hd9.s(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || hd9.s(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = lvc.p(b23);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(cn.s0(b23.first_name, b23.last_name, str6));
                                        } else {
                                            arrayList5.add(cn.s0("@" + lvc.p(b23), null, "@" + str6));
                                        }
                                        arrayList4.add(b23);
                                        jv6Var.k(b23.id, b23);
                                    } else {
                                        i15++;
                                    }
                                }
                            }
                        }
                    }
                }
                cn.g3(new rn7((Object) nk2Var3, (Object) arrayList4, (Object) jv6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                li3 li3Var = (li3) obj4;
                nd0 nd0Var = (nd0) obj3;
                String str7 = nd0Var.a;
                gpc gpcVar = (gpc) obj2;
                lc0 lc0Var = (lc0) obj;
                li3Var.getClass();
                Logger logger = li3.f;
                try {
                    bpc a = li3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        gpcVar.c(new IllegalArgumentException(str8));
                    } else {
                        li3Var.e.i(new cz2(li3Var, nd0Var, ((vg1) a).a(lc0Var), b2));
                        gpcVar.c(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    gpcVar.c(e);
                    return;
                }
            case 13:
                k84 k84Var = (k84) obj4;
                ef[] efVarArr = (ef[]) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                wvd wvdVar2 = (wvd) obj;
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    k31.u(((n84) k84Var.c.b).J.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((h01) wvdVar2.b).z0.run();
                    return;
                }
                return;
            case 14:
                h94 h94Var = (h94) obj4;
                TLMethod_messages_getStickers tLMethod_messages_getStickers = (TLMethod_messages_getStickers) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = h94Var.s;
                i94 i94Var = h94Var.x;
                if (i94Var.Q == h94Var.b) {
                    i94Var.P = 0;
                    if (tLMethod_messages_getStickers.emoticon.equals(h94Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        while (i9 < size3) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i9);
                            if (h94Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                            i9++;
                        }
                        if (size2 != arrayList7.size()) {
                            h94Var.f.put(arrayList7, i94Var.R);
                            if (size2 == 0) {
                                h94Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 15:
                zk4 zk4Var = (zk4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                zk4Var.getClass();
                ThreadLocal threadLocal = zk4.k;
                long currentTimeMillis = System.currentTimeMillis();
                zk4Var.c();
                boolean z7 = arrayList8.size() > 1;
                if (z7) {
                    threadLocal.set(new HashSet());
                }
                for (int i16 = 0; i16 < arrayList8.size(); i16++) {
                    try {
                        ((qh7) arrayList8.get(i16)).L(false);
                    } catch (Throwable th3) {
                        try {
                            rk4.g(th3, true);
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
                zk4 zk4Var2 = (zk4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                zk4Var2.getClass();
                try {
                    zk4Var2.c();
                    yk4 yk4Var = new yk4();
                    for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                        yk4 f8 = zk4Var2.f(((w81) arrayList9.get(i17)).a, yk4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList10);
                                }
                                ((w81) arrayList9.get(i17)).d = f8.c == 23;
                                arrayList10.add((w81) arrayList9.get(i17));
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
                ((ol4) obj4).s((String) obj3, (String) obj2, (fob) obj, null, true, false);
                return;
            case 18:
                lw4 lw4Var = (lw4) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                cxc cxcVar = (cxc) obj;
                lw4Var.t2 = -1;
                e eVar = lw4Var.q1;
                eo4.F0((TLRPC.TL_error) obj3, eVar, b61.b0(eVar));
                if (tLObject6 == null) {
                    lw4Var.f2.a(false);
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
                if (lw4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                    eVar.getMessagesController().p3(true, new j91(lw4Var, cxcVar, i8, b3));
                    return;
                }
                if (lw4Var.U1 != null) {
                    eVar.getMessagesController().F(lw4Var.S1, true);
                }
                lw4Var.u2 = true;
                lw4Var.dismiss();
                cxcVar.a(Integer.valueOf(i8));
                return;
            case 19:
                ((eq3) obj4).Y4(((Integer) obj3).intValue());
                cn.h3(new jn4((uw1) obj2, (e) obj, (byte) 18), 200L);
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
                ul5 ul5Var = (ul5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) obj;
                k5 k5Var = ul5Var.m1;
                dh2 dh2Var = new dh2();
                ul5Var.S2 = dh2Var;
                dh2Var.b = new TLRPC.TL_groupCall();
                dh2 dh2Var2 = ul5Var.S2;
                TLRPC.GroupCall groupCall = dh2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                dh2Var2.c = chat == null ? 0L : chat.id;
                groupCall.schedule_date = ul5Var.b4;
                groupCall.flags |= 128;
                dh2Var2.C = k5Var;
                dh2Var2.y(inputPeer);
                dh2 dh2Var3 = ul5Var.S2;
                TLRPC.GroupCall groupCall2 = dh2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                dh2Var3.f();
                am5 am5Var = ul5Var.g4;
                dh2 dh2Var4 = ul5Var.S2;
                am5Var.c = dh2Var4;
                ul5Var.S3.setGroupCall(dh2Var4);
                bo5 bo5Var = ul5Var.f4;
                dh2 dh2Var5 = ul5Var.S2;
                bo5Var.c = dh2Var5;
                ul5Var.U1.J0(k5Var.a, dh2Var5.h(false));
                cq7 w1 = cq7.w1(k5Var.a);
                dh2 dh2Var6 = ul5Var.S2;
                w1.n4(dh2Var6.c, dh2Var6);
                return;
        }
    }

    public /* synthetic */ br1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public /* synthetic */ br1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
