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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mp1(e eVar, TLRPC.TL_error tL_error, d21 d21Var, ze zeVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = tL_error;
        this.b = d21Var;
        this.e = zeVar;
    }

    private final void a() {
        i15 i15Var = (i15) this.c;
        ((lm1) this.d).J0(i15Var.a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        d21 d21Var = (d21) this.b;
        ze zeVar = (ze) this.e;
        if (eVar != null && tL_error != null) {
            u41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof yv1) && tL_error == null) {
            ((yv1) eVar).Tc();
        }
        d21Var.c(false);
        zeVar.dismiss();
    }

    private final void c() {
        c cVar = (c) this.c;
        oa5 oa5Var = (oa5) this.d;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        oa5Var.close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void d() {
        ja5 ja5Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        b bVar = (b) this.b;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            d8f d8fVar = (d8f) cVar.q.remove(wallettransaction);
            if (d8fVar != null) {
                d8fVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (ja5Var = cVar.o) != null) {
                ja5Var.i(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.g0();
        }
    }

    private final void e() {
        byte[] bArr = (byte[]) this.c;
        aa5 aa5Var = (aa5) this.d;
        String str = (String) this.e;
        kc5 kc5Var = (kc5) this.b;
        if (bArr == null) {
            aa5Var.a(str);
        } else {
            kc5Var.a(bArr);
        }
    }

    private final void f() {
        String h;
        JSONObject jSONObject;
        sc5 sc5Var = (sc5) this.c;
        oa5 oa5Var = (oa5) this.d;
        pc5 pc5Var = (pc5) this.e;
        aa5 aa5Var = (aa5) this.b;
        try {
            jSONObject = WalletEngine2.signData(oa5Var, pc5Var.a, pc5Var.h, pc5Var.g, twh.c(pc5Var.k), sc5.n(pc5Var.a.manifest.url), sc5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = sc5.h("sign data", e);
            jSONObject = null;
        }
        nm.h3(new jf7((Object) sc5Var, (Object) pc5Var, (Object) oa5Var, (Object) aa5Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void g() {
        ((sc5) this.c).l((ssc) this.d, (String) this.e, (z72) this.b);
    }

    private final void h() {
        sc5 sc5Var = (sc5) this.c;
        oc5 oc5Var = (oc5) this.d;
        en3 en3Var = (en3) this.e;
        ssc sscVar = (ssc) this.b;
        c cVar = sc5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        byte[] bArr = G == null ? null : (byte[]) G.clone();
        aa5 aa5Var = new aa5((Object) oc5Var, (Object) en3Var, (byte) 4);
        if (A == null || bArr == null) {
            aa5Var.a("Wallet is not ready");
        } else {
            cVar.H(true, false, false, new pb5(sc5Var, aa5Var, sscVar, A, bArr, oc5Var, (byte) 0));
        }
    }

    private final void i() {
        int i;
        fd5 fd5Var = (fd5) this.c;
        v61 v61Var = (v61) this.d;
        int[] iArr = (int[]) this.e;
        v61 v61Var2 = (v61) this.b;
        boolean a = fd5Var.a();
        boolean z = false;
        v61Var.setText(ki6.M0(iArr[0] == 2 ? 2131742350 : 2131742611, null));
        v61Var.setEnabled((a || fd5Var.d || ((i = iArr[0]) != 1 && i != 2)) ? false : true);
        if (!a && !fd5Var.d) {
            z = true;
        }
        v61Var2.setEnabled(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0205, code lost:
    
        if (r3 != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0214, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, lj] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r6v45, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        Throwable th;
        k2d k2dVar;
        float f;
        float f2;
        xxa xxaVar;
        float f3;
        xxa xxaVar2;
        int v0;
        int v02;
        int i;
        int i2;
        ViewGroup viewGroup;
        int i3;
        int i4;
        int i5;
        th2 th2Var;
        uh2 uh2Var;
        String[] strArr;
        ArrayList arrayList;
        xo6 xo6Var;
        int i6;
        long G1;
        String lowerCase;
        boolean z2;
        String K;
        String str;
        String str2;
        String str3;
        ?? r3;
        CountDownLatch countDownLatch;
        byte b = this.a;
        byte b2 = 4;
        int i7 = -1;
        byte b3 = 2;
        int i8 = 0;
        Object obj = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj4;
                xa7 xa7Var = (xa7) obj3;
                ze zeVar = (ze) obj2;
                boolean[] zArr = (boolean[]) obj;
                try {
                    k2dVar = wr6.d(xa7Var);
                    z = true;
                    th = null;
                } catch (Throwable th2) {
                    z = true;
                    tg4.g(th2, true);
                    th = th2;
                    k2dVar = null;
                }
                nm.h3(new qea(yv1Var, zeVar, zArr, (th != null || k2dVar == null) ? false : z, xa7Var, k2dVar));
                return;
            case 1:
                ImageView imageView = (ImageView) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj)[0]) {
                    imageView = imageView2;
                }
                b63 b63Var = (b63) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f0(b63Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(h63.f);
                ofFloat.start();
                return;
            case 2:
                ((yv1) obj4).J9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final xta xtaVar = (xta) obj3;
                int[] iArr = (int[]) obj2;
                cga cgaVar = (cga) obj;
                float f4 = ChatActivityEnterView.s9;
                int[] iArr2 = chatActivityEnterView.F3;
                if (chatActivityEnterView.u0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(xtaVar, nqh.e(40, 40, 3));
                    dialog.setContentView(frameLayout);
                    dialog.getWindow().setLayout(-1, -1);
                    dialog.getWindow().clearFlags(1024);
                    dialog.getWindow().clearFlags(67108864);
                    dialog.getWindow().clearFlags(TLObject.FLAG_27);
                    dialog.getWindow().addFlags(TLObject.FLAG_31);
                    dialog.getWindow().addFlags(512);
                    dialog.getWindow().addFlags(131072);
                    dialog.getWindow().getAttributes().windowAnimations = 0;
                    dialog.getWindow().getDecorView().setSystemUiVisibility(1792);
                    dialog.getWindow().setStatusBarColor(0);
                    dialog.getWindow().setNavigationBarColor(0);
                    nm.q3(dialog, aje.v0(null, aje.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        nm.n3(dialog, nm.B(aje.v0(null, aje.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.w0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.w0;
                    chatActivityEnterView.t0.getLocationInWindow(iArr2);
                    final float f5 = iArr2[0];
                    float f6 = iArr2[1];
                    float M = nm.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.w0 + M + nm.M(4.0f) + 0.0f;
                    float f7 = iArr[1] + chatActivityEnterView.x0 + M + 0.0f;
                    xtaVar.setTranslationX(M2);
                    xtaVar.setTranslationY(f7);
                    float scaleX = (chatActivityEnterView.t0.getLayoutParams().width * (chatActivityEnterView.o9 ? chatActivityEnterView.t0.getScaleX() : 1.0f)) / nm.M(40.0f);
                    xtaVar.setPivotX(0.0f);
                    xtaVar.setPivotY(0.0f);
                    xtaVar.setScaleX(0.75f);
                    xtaVar.setScaleY(0.75f);
                    xtaVar.getViewTreeObserver().addOnDrawListener(new ly1(xtaVar, cgaVar));
                    dialog.show();
                    if (chatActivityEnterView.o9) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.t0.setScaleX(1.0f);
                        chatActivityEnterView.t0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.t0.setAlpha(f);
                    ky1 ky1Var = chatActivityEnterView.u0;
                    boolean z3 = chatActivityEnterView.o9;
                    dw3 dw3Var = xxa.q;
                    if (z3) {
                        f2 = 0.5f;
                        xxaVar = null;
                    } else {
                        xxa xxaVar3 = new xxa(chatActivityEnterView.t0, dw3Var);
                        f2 = 0.5f;
                        xxaVar3.m = mq1.k(0.5f, 750.0f, f);
                        xxaVar = xxaVar3;
                    }
                    boolean z4 = chatActivityEnterView.o9;
                    dw3 dw3Var2 = xxa.r;
                    if (z4) {
                        f3 = f6;
                        xxaVar2 = null;
                    } else {
                        f3 = f6;
                        xxa xxaVar4 = new xxa(chatActivityEnterView.t0, dw3Var2);
                        xxaVar4.m = mq1.k(f2, 750.0f, f);
                        xxaVar2 = xxaVar4;
                    }
                    xxa xxaVar5 = new xxa(chatActivityEnterView.t0, xxa.v);
                    xxaVar5.m = mq1.k(0.0f, 750.0f, f);
                    final byte b4 = 0;
                    final float f8 = f3;
                    xxaVar5.a(new ew3() { // from class: fx1
                        @Override // ew3
                        public final void a(xxa xxaVar6, boolean z5, float f9, float f10) {
                            byte b5 = b4;
                            float f11 = f8;
                            float f12 = f5;
                            xta xtaVar2 = xtaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b5) {
                                case 0:
                                    float f13 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        xtaVar2.setTranslationX(f12);
                                        xtaVar2.setTranslationY(f11);
                                        fga fgaVar = chatActivityEnterView2.t0;
                                        fgaVar.getClass();
                                        fgaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f14 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        xtaVar2.setTranslationX(f12);
                                        xtaVar2.setTranslationY(f11);
                                        fga fgaVar2 = chatActivityEnterView2.t0;
                                        fgaVar2.getClass();
                                        fgaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    xxa xxaVar6 = new xxa(xtaVar, xxa.o);
                    xxaVar6.b = trh.a(M2, f5 - nm.M(6.0f), M2);
                    xxaVar6.c = true;
                    xxaVar6.m = mq1.k(f5, 700.0f, 0.75f);
                    xxaVar6.h = f5 - nm.M(6.0f);
                    xxa xxaVar7 = new xxa(xtaVar, xxa.p);
                    xxaVar7.b = trh.a(f7, f7, nm.M(6.0f) + f8);
                    xxaVar7.c = true;
                    xxaVar7.m = mq1.k(f8, 700.0f, 0.75f);
                    xxaVar7.g = nm.M(6.0f) + f8;
                    xxaVar7.b(new ny1(f8, xtaVar));
                    final byte b5 = 1;
                    xxaVar7.a(new ew3() { // from class: fx1
                        @Override // ew3
                        public final void a(xxa xxaVar62, boolean z5, float f9, float f10) {
                            byte b52 = b5;
                            float f11 = f8;
                            float f12 = f5;
                            xta xtaVar2 = xtaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b52) {
                                case 0:
                                    float f13 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        xtaVar2.setTranslationX(f12);
                                        xtaVar2.setTranslationY(f11);
                                        fga fgaVar = chatActivityEnterView2.t0;
                                        fgaVar.getClass();
                                        fgaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f14 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        xtaVar2.setTranslationX(f12);
                                        xtaVar2.setTranslationY(f11);
                                        fga fgaVar2 = chatActivityEnterView2.t0;
                                        fgaVar2.getClass();
                                        fgaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    xxa xxaVar8 = new xxa(xtaVar, dw3Var);
                    xxaVar8.m = mq1.k(scaleX, 1000.0f, 1.0f);
                    xxa xxaVar9 = new xxa(xtaVar, dw3Var2);
                    xxaVar9.m = mq1.k(scaleX, 1000.0f, 1.0f);
                    ky1Var.l(xxaVar, xxaVar2, xxaVar5, xxaVar6, xxaVar7, xxaVar8, xxaVar9);
                    return;
                }
                return;
            case 4:
                float f9 = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj4).L1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                s25 s25Var = (s25) obj3;
                nkf nkfVar = (nkf) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.z6 == s25Var) {
                    chatActivityEnterView2.z6 = null;
                }
                nkfVar.setLanguagePillAlpha(1.0f);
                nkfVar.setLanguageMenuUp(false);
                nm.F2(frameLayout2);
                return;
            case 6:
                o82 o82Var = (o82) obj4;
                Context context = (Context) obj3;
                wie wieVar = (wie) obj;
                long j = o82Var.n0;
                final y11 y11Var = new y11((Object) o82Var, obj2, (byte) 28);
                sd sdVar = new sd((byte) 10);
                if (wieVar != null) {
                    i2 = wieVar.f(aje.d5);
                    v0 = wieVar.f(aje.b5);
                    wieVar.f(aje.sj);
                    wieVar.f(aje.wj);
                    wieVar.f(aje.y8);
                    wieVar.f(aje.A8);
                    wieVar.f(aje.c6);
                    v02 = wieVar.f(aje.Bi);
                    i = wieVar.f(aje.xi);
                    wieVar.f(aje.zi);
                } else {
                    int v03 = aje.v0(null, aje.d5, false);
                    v0 = aje.v0(null, aje.b5, false);
                    aje.v0(null, aje.sj, false);
                    aje.v0(null, aje.wj, false);
                    aje.v0(null, aje.y8, false);
                    aje.v0(null, aje.A8, false);
                    aje.v0(null, aje.c6, false);
                    v02 = aje.v0(null, aje.Bi, false);
                    int v04 = aje.v0(null, aje.xi, false);
                    aje.v0(null, aje.zi, false);
                    i = v04;
                    i2 = v03;
                }
                Pattern pattern = qk.a;
                if (context != null) {
                    final int g = (int) gj7.w1(b6f.w0).r4.V.g(TimeUnit.SECONDS);
                    final i75 i75Var = new i75(context, wieVar);
                    ((dz0) i75Var.b).x0 = false;
                    final wy7 wy7Var = new wy7(context, wieVar);
                    wy7Var.setTextColor(i2);
                    wy7Var.setTextOffset(nm.M(10.0f));
                    wy7Var.setItemCount(5);
                    final vj vjVar = new vj(context, wieVar);
                    vjVar.setWrapSelectorWheel(true);
                    vjVar.setAllItemsCount(24);
                    vjVar.setItemCount(5);
                    vjVar.setTextColor(i2);
                    vjVar.setTextOffset(-nm.M(10.0f));
                    final wj wjVar = new wj(context, wieVar);
                    wjVar.setWrapSelectorWheel(true);
                    wjVar.setAllItemsCount(60);
                    wjVar.setItemCount(5);
                    wjVar.setTextColor(i2);
                    wjVar.setTextOffset(-nm.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? ljVar = new lj(context, wy7Var, vjVar, wjVar, (byte) 3);
                    ljVar.setOrientation(1);
                    frameLayout3.addView(ljVar, nqh.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), nqh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    ljVar.addView(frameLayout4, nqh.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(ki6.M0(2131744280, null));
                    textView.setTextColor(i2);
                    du2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, nqh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new q8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ljVar.addView(linearLayout, nqh.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    cke.X(textView2, aje.k5, wieVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    yb ybVar = new yb(context, (byte) 7);
                    ybVar.setText(ki6.M0(2131744281, null));
                    cxh.b(ybVar, 0.02f, 1.2f);
                    linearLayout.addView(wy7Var, nqh.l(0.5f, 0, yv7.s4));
                    wy7Var.setMinValue(0);
                    wy7Var.setMaxValue(365);
                    wy7Var.setWrapSelectorWheel(false);
                    wy7Var.setFormatter(new sh((byte) 2));
                    wh whVar = new wh(g, wy7Var, vjVar, wjVar, textView2);
                    wy7Var.setOnValueChangedListener(whVar);
                    vjVar.setMinValue(0);
                    vjVar.setMaxValue(23);
                    int i9 = v0;
                    linearLayout.addView(vjVar, nqh.l(0.2f, 0, yv7.s4));
                    vjVar.setFormatter(new sh((byte) 3));
                    vjVar.setOnValueChangedListener(whVar);
                    wjVar.setMinValue(0);
                    wjVar.setMaxValue(59);
                    wjVar.setValue(0);
                    wjVar.setFormatter(new sh((byte) 4));
                    linearLayout.addView(wjVar, nqh.l(0.3f, 0, yv7.s4));
                    wjVar.setOnValueChangedListener(whVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = frameLayout3;
                        i3 = i;
                        i4 = v02;
                    } else {
                        long j2 = 1000 * j;
                        viewGroup = frameLayout3;
                        i3 = i;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        i4 = v02;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            wjVar.setValue(calendar.get(12));
                            vjVar.setValue(calendar.get(11));
                            wy7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr2 = {true};
                    qk.g(null, null, 0L, g, 3, wy7Var, vjVar, wjVar);
                    qk.e(textView2, wy7Var, vjVar, wjVar);
                    ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    ybVar.setGravity(17);
                    ybVar.setTextColor(i4);
                    ybVar.setTextSize(1, 14.0f);
                    ybVar.setTypeface(nm.o());
                    ybVar.setBackground(sie.e(i3, 24.0f));
                    ljVar.addView(ybVar, nqh.t(-1, 48, 83, 14, 15, 14, 16));
                    ybVar.setOnClickListener(new View.OnClickListener() { // from class: xh
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr2[0] = false;
                            long j3 = g;
                            wy7 wy7Var2 = wy7Var;
                            vj vjVar2 = vjVar;
                            wj wjVar2 = wjVar;
                            boolean g2 = qk.g(null, null, 0L, j3, 3, wy7Var2, vjVar2, wjVar2);
                            qk.e(textView2, wy7Var2, vjVar2, wjVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, wy7Var2.getValue());
                            calendar2.set(11, vjVar2.getValue());
                            calendar2.set(12, wjVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            y11Var.C((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((dz0) i75Var.b).z0.run();
                        }
                    });
                    ljVar.addView(textView2, nqh.t(-1, -2, 83, 14, 0, 14, 16));
                    dz0 dz0Var = (dz0) i75Var.b;
                    dz0Var.Q = viewGroup;
                    dz0Var.show();
                    dz0Var.setOnDismissListener(new h5(sdVar, zArr2, (byte) 3));
                    dz0Var.p0(i9);
                    dz0Var.E(i9);
                    return;
                }
                return;
            case 7:
                ((h92) obj4).N.h5((nm0) obj3, (TL_iv.PageBlock) obj2);
                ((g16) obj).v();
                return;
            case 8:
                ((dc2) obj4).j0((ze[]) obj3, (tub) obj2, (nj5) obj);
                return;
            case 9:
                lf2 lf2Var = (lf2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                lf2Var.getClass();
                if (tL_error == null) {
                    p3d p3dVar = (p3d) tLObject;
                    twoStepVerificationActivity.H = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    lf2Var.n0(twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                uh2 uh2Var2 = (uh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                qzc qzcVar = (qzc) obj2;
                uf ufVar = (uf) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ufVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uh2Var2.getParentActivity());
                String M0 = ki6.M0(R.string.AppName, "AppName");
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M0;
                zeVar2.X = ki6.a0(null, null, 2131754343, n6f.r(qzcVar));
                alertDialog$Builder.j(ki6.M0(2131747396, "OK"), new ld1((Object) ufVar, (byte) 27));
                alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
                uh2Var2.showDialog(zeVar2);
                return;
            case 11:
                th2 th2Var2 = (th2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                uh2 uh2Var3 = th2Var2.H;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    nm.h3(new sg7((Object) th2Var2, (Object) new ArrayList(), (Object) new xo6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i10 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i10];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList4 = new ArrayList();
                xo6 xo6Var2 = new xo6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i11);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            i5 = size;
                            th2Var = th2Var2;
                            G1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            i5 = size;
                            th2Var = th2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                G1 = xa7.G1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                uh2Var = uh2Var3;
                                strArr = strArr2;
                                arrayList = arrayList2;
                                xo6Var = xo6Var2;
                                i6 = i11;
                                i11 = i6 + 1;
                                xo6Var2 = xo6Var;
                                th2Var2 = th2Var;
                                size = i5;
                                uh2Var3 = uh2Var;
                                strArr2 = strArr;
                                arrayList2 = arrayList;
                            }
                        }
                        if (G1 > 0) {
                            qzc b22 = uh2Var3.getMessagesController().b2(Long.valueOf(G1));
                            xo6Var = xo6Var2;
                            i6 = i11;
                            if (b22.id == uh2Var3.getUserConfig().e()) {
                                uh2Var = uh2Var3;
                                strArr = strArr2;
                                arrayList = arrayList2;
                                i11 = i6 + 1;
                                xo6Var2 = xo6Var;
                                th2Var2 = th2Var;
                                size = i5;
                                uh2Var3 = uh2Var;
                                strArr2 = strArr;
                                arrayList2 = arrayList;
                            } else {
                                lowerCase = n6f.r(b22).toLowerCase();
                                String p = n6f.p(b22);
                                String str4 = b22.first_name;
                                uh2Var = uh2Var3;
                                str2 = b22.last_name;
                                str = str4;
                                K = p;
                                z2 = false;
                            }
                        } else {
                            xo6Var = xo6Var2;
                            i6 = i11;
                            tub O0 = uh2Var3.getMessagesController().O0(Long.valueOf(-G1));
                            lowerCase = O0.title.toLowerCase();
                            z2 = false;
                            K = pe2.K(O0, false);
                            str = O0.title;
                            uh2Var = uh2Var3;
                            str2 = null;
                        }
                        strArr = strArr2;
                        arrayList = arrayList2;
                        String S02 = ki6.D0().S0(lowerCase, true, z2);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z5 = false;
                        int i12 = 0;
                        while (true) {
                            if (i12 < i10) {
                                boolean z6 = z5;
                                String str5 = strArr[i12];
                                if (lowerCase.startsWith(str5) || g59.s(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || g59.s(" ", str5, S02)))) {
                                    str3 = lowerCase;
                                    r3 = 1;
                                } else if (K == null || !K.startsWith(str5)) {
                                    str3 = lowerCase;
                                    r3 = z6;
                                } else {
                                    str3 = lowerCase;
                                    r3 = 2;
                                }
                                if (r3 != 0) {
                                    if (r3 == 1) {
                                        arrayList5.add(nm.s0(str, str2, str5));
                                    } else {
                                        arrayList5.add(nm.s0(h50.i("@", K), null, "@" + str5));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i12++;
                                    z5 = r3;
                                    lowerCase = str3;
                                }
                            }
                        }
                        i11 = i6 + 1;
                        xo6Var2 = xo6Var;
                        th2Var2 = th2Var;
                        size = i5;
                        uh2Var3 = uh2Var;
                        strArr2 = strArr;
                        arrayList2 = arrayList;
                    }
                }
                uh2 uh2Var4 = uh2Var3;
                th2 th2Var3 = th2Var2;
                String[] strArr3 = strArr2;
                xo6 xo6Var3 = xo6Var2;
                if (arrayList3 != null) {
                    for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                        qzc b23 = uh2Var4.getMessagesController().b2(Long.valueOf(((rxb) arrayList3.get(i13)).user_id));
                        if (b23.id != uh2Var4.getUserConfig().e()) {
                            String lowerCase3 = n6f.r(b23).toLowerCase();
                            String S03 = ki6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 < i10) {
                                    String str6 = strArr3[i14];
                                    if (lowerCase3.startsWith(str6) || g59.s(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || g59.s(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = n6f.p(b23);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(nm.s0(b23.first_name, b23.last_name, str6));
                                        } else {
                                            arrayList5.add(nm.s0("@" + n6f.p(b23), null, "@" + str6));
                                        }
                                        arrayList4.add(b23);
                                        xo6Var3.k(b23.id, b23);
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                        }
                    }
                }
                nm.h3(new sg7((Object) th2Var3, (Object) arrayList4, (Object) xo6Var3, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                kf3 kf3Var = (kf3) obj4;
                vc0 vc0Var = (vc0) obj3;
                String str7 = vc0Var.a;
                q0f q0fVar = (q0f) obj2;
                tb0 tb0Var = (tb0) obj;
                kf3Var.getClass();
                Logger logger = kf3.f;
                try {
                    l0f a = kf3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        q0fVar.c(new IllegalArgumentException(str8));
                    } else {
                        kf3Var.e.i(new ew2(kf3Var, vc0Var, ((if1) a).a(tb0Var), b2));
                        q0fVar.c(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    q0fVar.c(e);
                    return;
                }
            case 13:
                r44 r44Var = (r44) obj4;
                ze[] zeVarArr = (ze[]) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                i75 i75Var2 = (i75) obj;
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                if (tLObject4 instanceof lzb) {
                    e21.u(((u44) r44Var.c.b).J.getContext(), ((lzb) tLObject4).url);
                    ((dz0) i75Var2.b).z0.run();
                    return;
                }
                return;
            case 14:
                n54 n54Var = (n54) obj4;
                i0e i0eVar = (i0e) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = n54Var.s;
                o54 o54Var = n54Var.x;
                if (o54Var.Q == n54Var.b) {
                    o54Var.P = 0;
                    if (i0eVar.emoticon.equals(n54Var.a)) {
                        if (!(tLObject5 instanceof eed)) {
                            runnable.run();
                            return;
                        }
                        eed eedVar = (eed) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = eedVar.stickers.size();
                        while (i8 < size3) {
                            TLRPC.Document document = eedVar.stickers.get(i8);
                            if (n54Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                            i8++;
                        }
                        if (size2 != arrayList7.size()) {
                            n54Var.f.put(arrayList7, o54Var.R);
                            if (size2 == 0) {
                                n54Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 15:
                bh4 bh4Var = (bh4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                bh4Var.getClass();
                ThreadLocal threadLocal = bh4.k;
                long currentTimeMillis = System.currentTimeMillis();
                bh4Var.c();
                boolean z7 = arrayList8.size() > 1;
                if (z7) {
                    threadLocal.set(new HashSet());
                }
                for (int i15 = 0; i15 < arrayList8.size(); i15++) {
                    try {
                        ((xa7) arrayList8.get(i15)).L(false);
                    } catch (Throwable th3) {
                        try {
                            tg4.g(th3, true);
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
                bh4 bh4Var2 = (bh4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                bh4Var2.getClass();
                try {
                    bh4Var2.c();
                    ah4 ah4Var = new ah4();
                    for (int i16 = 0; i16 < arrayList9.size(); i16++) {
                        ah4 f10 = bh4Var2.f(((o71) arrayList9.get(i16)).a, ah4Var);
                        if (f10 != null) {
                            long j3 = f10.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f10.a, arrayList10);
                                }
                                ((o71) arrayList9.get(i16)).d = f10.c == 23;
                                arrayList10.add((o71) arrayList9.get(i16));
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
                ((qh4) obj4).s((String) obj3, (String) obj2, (odb) obj, null, true, false);
                return;
            case 18:
                is4 is4Var = (is4) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                d8f d8fVar = (d8f) obj;
                is4Var.t2 = -1;
                e eVar = is4Var.q1;
                hk4.F0((TLRPC.TL_error) obj3, eVar, u41.b0(eVar));
                if (tLObject6 == null) {
                    is4Var.f2.a(false);
                    return;
                }
                if (tLObject6 instanceof ezc) {
                    ezc ezcVar = (ezc) tLObject6;
                    ArrayList<zsc> arrayList11 = ezcVar.updates;
                    if (arrayList11.isEmpty()) {
                        zsc zscVar = ezcVar.update;
                        if (zscVar instanceof ouc) {
                            i7 = ((ouc) zscVar).id;
                        }
                    } else {
                        while (true) {
                            if (i8 < arrayList11.size()) {
                                if (arrayList11.get(i8) instanceof ouc) {
                                    i7 = ((ouc) arrayList11.get(i8)).id;
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                }
                if (is4Var.T1 instanceof u6d) {
                    eVar.getMessagesController().p3(true, new a81(is4Var, d8fVar, i7, b3));
                    return;
                }
                if (is4Var.U1 != null) {
                    eVar.getMessagesController().F(is4Var.S1, true);
                }
                is4Var.u2 = true;
                is4Var.dismiss();
                d8fVar.a(Integer.valueOf(i7));
                return;
            case 19:
                ((zm3) obj4).Y4(((Integer) obj3).intValue());
                nm.i3(new mj4((av1) obj2, (e) obj, (byte) 18), 200L);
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
                g();
                return;
            case 27:
                h();
                return;
            case 28:
                i();
                return;
            default:
                mg5 mg5Var = (mg5) obj4;
                tub tubVar = (tub) obj3;
                p5c p5cVar = (p5c) obj2;
                hvc hvcVar = (hvc) obj;
                j5 j5Var = mg5Var.m1;
                ne2 ne2Var = new ne2();
                mg5Var.S2 = ne2Var;
                ne2Var.b = new j1c();
                ne2 ne2Var2 = mg5Var.S2;
                a1c a1cVar = ne2Var2.b;
                a1cVar.participants_count = 0;
                a1cVar.version = 1;
                a1cVar.can_start_video = true;
                a1cVar.can_change_join_muted = true;
                ne2Var2.c = tubVar == null ? 0L : tubVar.id;
                a1cVar.schedule_date = mg5Var.b4;
                a1cVar.flags |= 128;
                ne2Var2.C = j5Var;
                ne2Var2.y(p5cVar);
                ne2 ne2Var3 = mg5Var.S2;
                a1c a1cVar2 = ne2Var3.b;
                a1c a1cVar3 = hvcVar.call;
                a1cVar2.access_hash = a1cVar3.access_hash;
                a1cVar2.id = a1cVar3.id;
                ne2Var3.f();
                rg5 rg5Var = mg5Var.g4;
                ne2 ne2Var4 = mg5Var.S2;
                rg5Var.c = ne2Var4;
                mg5Var.S3.setGroupCall(ne2Var4);
                li5 li5Var = mg5Var.f4;
                ne2 ne2Var5 = mg5Var.S2;
                li5Var.c = ne2Var5;
                mg5Var.U1.J0(j5Var.a, ne2Var5.h(false));
                gj7 w1 = gj7.w1(j5Var.a);
                ne2 ne2Var6 = mg5Var.S2;
                w1.o4(ne2Var6.c, ne2Var6);
                return;
        }
    }

    public /* synthetic */ mp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public /* synthetic */ mp1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
