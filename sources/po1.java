// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ po1(e eVar, bvb bvbVar, o11 o11Var, bf bfVar) {
        this.a = (byte) 21;
        this.c = eVar;
        this.d = bvbVar;
        this.b = o11Var;
        this.e = bfVar;
    }

    private final void a() {
        zw4 zw4Var = (zw4) this.c;
        ((ml1) this.d).f0(zw4Var.a, (TLRPC.TL_premiumGiftOption) this.e, (String) this.b);
    }

    private final void b() {
        e eVar = (e) this.c;
        bvb bvbVar = (bvb) this.d;
        o11 o11Var = (o11) this.b;
        bf bfVar = (bf) this.e;
        if (eVar != null && bvbVar != null) {
            d41.b0(eVar).f0(bvbVar, false);
        }
        if ((eVar instanceof ku1) && bvbVar == null) {
            ((ku1) eVar).Vc();
        }
        o11Var.c(false);
        bfVar.dismiss();
    }

    private final void c() {
        c cVar = (c) this.c;
        z55 z55Var = (z55) this.d;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        z55Var.close();
        c.V("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.g0();
    }

    private final void d() {
        u55 u55Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        bvd bvdVar = (bvd) this.e;
        b bVar = (b) this.b;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            xjf xjfVar = (xjf) cVar.q.remove(wallettransaction);
            if (xjfVar != null) {
                xjfVar.a(Boolean.FALSE);
            }
            if (bvdVar != null && (u55Var = cVar.o) != null) {
                u55Var.i(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.g0();
        }
    }

    private final void e() {
        byte[] bArr = (byte[]) this.c;
        m55 m55Var = (m55) this.d;
        String str = (String) this.e;
        w75 w75Var = (w75) this.b;
        if (bArr == null) {
            m55Var.a(str);
        } else {
            w75Var.a(bArr);
        }
    }

    private final void f() {
        String h;
        JSONObject jSONObject;
        e85 e85Var = (e85) this.c;
        z55 z55Var = (z55) this.d;
        b85 b85Var = (b85) this.e;
        m55 m55Var = (m55) this.b;
        try {
            jSONObject = WalletEngine2.signData(z55Var, b85Var.a, b85Var.h, b85Var.g, y8i.c(b85Var.k), e85.n(b85Var.a.manifest.url), e85Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = e85.h("sign data", e);
            jSONObject = null;
        }
        pm.h3(new h97((Object) e85Var, (Object) b85Var, (Object) z55Var, (Object) m55Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void g() {
        ((e85) this.c).l((y1d) this.d, (String) this.e, (h62) this.b);
    }

    private final void h() {
        e85 e85Var = (e85) this.c;
        a85 a85Var = (a85) this.d;
        ik3 ik3Var = (ik3) this.e;
        y1d y1dVar = (y1d) this.b;
        c cVar = e85Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        byte[] bArr = G == null ? null : (byte[]) G.clone();
        m55 m55Var = new m55((Object) a85Var, (Object) ik3Var, (byte) 4);
        if (A == null || bArr == null) {
            m55Var.a("Wallet is not ready");
        } else {
            cVar.H(true, false, false, new e75(e85Var, m55Var, y1dVar, A, bArr, a85Var, (byte) 0));
        }
    }

    private final void i() {
        int i;
        r85 r85Var = (r85) this.c;
        e61 e61Var = (e61) this.d;
        int[] iArr = (int[]) this.e;
        e61 e61Var2 = (e61) this.b;
        boolean a = r85Var.a();
        boolean z = false;
        e61Var.setText(md6.M0(iArr[0] == 2 ? 2131742251 : 2131742512, null));
        e61Var.setEnabled((a || r85Var.d || ((i = iArr[0]) != 1 && i != 2)) ? false : true);
        if (!a && !r85Var.d) {
            z = true;
        }
        e61Var2.setEnabled(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x020a, code lost:
    
        if (r6 != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0219, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r26v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, nj] */
    /* JADX WARN: Type inference failed for: r5v34, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        hdd hddVar;
        float f;
        eoa eoaVar;
        float f2;
        final float f3;
        eoa eoaVar2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        nf2 nf2Var;
        String[] strArr;
        ArrayList arrayList;
        mf2 mf2Var;
        long G1;
        int i7;
        int i8;
        String lowerCase;
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        ?? r1;
        CountDownLatch countDownLatch;
        byte b = this.a;
        byte b2 = 17;
        byte b3 = 4;
        int i9 = -1;
        byte b4 = 2;
        int i10 = 0;
        Object obj = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ku1 ku1Var = (ku1) obj4;
                n57 n57Var = (n57) obj3;
                bf bfVar = (bf) obj2;
                boolean[] zArr = (boolean[]) obj;
                try {
                    hddVar = cn6.d(n57Var);
                    th = null;
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    xc4.g(th, true);
                    hddVar = null;
                }
                pm.h3(new d6a(ku1Var, bfVar, zArr, (th != null || hddVar == null) ? false : z, n57Var, hddVar));
                return;
            case 1:
                ImageView imageView = (ImageView) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj)[0]) {
                    imageView = imageView2;
                }
                k33 k33Var = (k33) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f0(k33Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(q33.f);
                ofFloat.start();
                return;
            case 2:
                ((ku1) obj4).J9((ifc) obj3, (ddd) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final dka dkaVar = (dka) obj3;
                int[] iArr = (int[]) obj2;
                b7a b7aVar = (b7a) obj;
                float f4 = ChatActivityEnterView.s9;
                int[] iArr2 = chatActivityEnterView.F3;
                if (chatActivityEnterView.u0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(dkaVar, f2i.e(40, 40, 3));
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
                    pm.q3(dialog, eve.v0(null, eve.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        pm.n3(dialog, pm.B(eve.v0(null, eve.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.w0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.w0;
                    chatActivityEnterView.t0.getLocationInWindow(iArr2);
                    final float f5 = iArr2[0];
                    float f6 = iArr2[1];
                    float M = pm.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.w0 + M + pm.M(4.0f) + 0.0f;
                    float f7 = iArr[1] + chatActivityEnterView.x0 + M + 0.0f;
                    dkaVar.setTranslationX(M2);
                    dkaVar.setTranslationY(f7);
                    float scaleX = (chatActivityEnterView.t0.getLayoutParams().width * (chatActivityEnterView.o9 ? chatActivityEnterView.t0.getScaleX() : 1.0f)) / pm.M(40.0f);
                    dkaVar.setPivotX(0.0f);
                    dkaVar.setPivotY(0.0f);
                    dkaVar.setScaleX(0.75f);
                    dkaVar.setScaleY(0.75f);
                    dkaVar.getViewTreeObserver().addOnDrawListener(new zw1(dkaVar, b7aVar));
                    dialog.show();
                    if (chatActivityEnterView.o9) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.t0.setScaleX(1.0f);
                        chatActivityEnterView.t0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.t0.setAlpha(f);
                    yw1 yw1Var = chatActivityEnterView.u0;
                    boolean z3 = chatActivityEnterView.o9;
                    et3 et3Var = eoa.q;
                    if (z3) {
                        eoaVar = null;
                        f2 = 0.5f;
                    } else {
                        eoaVar = new eoa(chatActivityEnterView.t0, et3Var);
                        f2 = 0.5f;
                        eoaVar.m = op1.k(0.5f, 750.0f, f);
                    }
                    boolean z4 = chatActivityEnterView.o9;
                    et3 et3Var2 = eoa.r;
                    if (z4) {
                        f3 = f6;
                        eoaVar2 = null;
                    } else {
                        f3 = f6;
                        eoa eoaVar3 = new eoa(chatActivityEnterView.t0, et3Var2);
                        eoaVar3.m = op1.k(f2, 750.0f, f);
                        eoaVar2 = eoaVar3;
                    }
                    eoa eoaVar4 = new eoa(chatActivityEnterView.t0, eoa.v);
                    eoaVar4.m = op1.k(0.0f, 750.0f, f);
                    final byte b5 = 0;
                    ft3 ft3Var = new ft3() { // from class: rv1
                        @Override // ft3
                        public final void a(eoa eoaVar5, boolean z5, float f8, float f9) {
                            byte b6 = b5;
                            float f10 = f3;
                            float f11 = f5;
                            dka dkaVar2 = dkaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b6) {
                                case 0:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        dkaVar2.setTranslationX(f11);
                                        dkaVar2.setTranslationY(f10);
                                        f7a f7aVar = chatActivityEnterView2.t0;
                                        f7aVar.getClass();
                                        f7aVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new ax1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f13 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        dkaVar2.setTranslationX(f11);
                                        dkaVar2.setTranslationY(f10);
                                        f7a f7aVar2 = chatActivityEnterView2.t0;
                                        f7aVar2.getClass();
                                        f7aVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new ax1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    float f8 = f3;
                    eoaVar4.a(ft3Var);
                    eoa eoaVar5 = new eoa(dkaVar, eoa.o);
                    eoaVar5.b = s3i.a(M2, f5 - pm.M(6.0f), M2);
                    eoaVar5.c = true;
                    eoaVar5.m = op1.k(f5, 700.0f, 0.75f);
                    eoaVar5.h = f5 - pm.M(6.0f);
                    eoa eoaVar6 = new eoa(dkaVar, eoa.p);
                    eoaVar6.b = s3i.a(f7, f7, pm.M(6.0f) + f8);
                    eoaVar6.c = true;
                    eoaVar6.m = op1.k(f8, 700.0f, 0.75f);
                    eoaVar6.g = pm.M(6.0f) + f8;
                    eoaVar6.b(new bx1(f8, dkaVar));
                    final byte b6 = 1;
                    eoaVar6.a(new ft3() { // from class: rv1
                        @Override // ft3
                        public final void a(eoa eoaVar52, boolean z5, float f82, float f9) {
                            byte b62 = b6;
                            float f10 = f3;
                            float f11 = f5;
                            dka dkaVar2 = dkaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b62) {
                                case 0:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        dkaVar2.setTranslationX(f11);
                                        dkaVar2.setTranslationY(f10);
                                        f7a f7aVar = chatActivityEnterView2.t0;
                                        f7aVar.getClass();
                                        f7aVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new ax1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f13 = ChatActivityEnterView.s9;
                                    if (dialog2.isShowing()) {
                                        dkaVar2.setTranslationX(f11);
                                        dkaVar2.setTranslationY(f10);
                                        f7a f7aVar2 = chatActivityEnterView2.t0;
                                        f7aVar2.getClass();
                                        f7aVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new ax1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    eoa eoaVar7 = new eoa(dkaVar, et3Var);
                    eoaVar7.m = op1.k(scaleX, 1000.0f, 1.0f);
                    eoa eoaVar8 = new eoa(dkaVar, et3Var2);
                    eoaVar8.m = op1.k(scaleX, 1000.0f, 1.0f);
                    yw1Var.l(eoaVar, eoaVar2, eoaVar4, eoaVar5, eoaVar6, eoaVar7, eoaVar8);
                    return;
                }
                return;
            case 4:
                float f9 = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj4).M1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                iy4 iy4Var = (iy4) obj3;
                jwf jwfVar = (jwf) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.z6 == iy4Var) {
                    chatActivityEnterView2.z6 = null;
                }
                jwfVar.setLanguagePillAlpha(1.0f);
                jwfVar.setLanguageMenuUp(false);
                pm.F2(frameLayout2);
                return;
            case 6:
                s62 s62Var = (s62) obj4;
                Context context = (Context) obj3;
                ave aveVar = (ave) obj;
                long j = s62Var.n0;
                final j11 j11Var = new j11((Object) s62Var, obj2, (byte) 28);
                ud udVar = new ud((byte) 10);
                if (aveVar != null) {
                    i = aveVar.f(eve.d5);
                    i2 = aveVar.f(eve.b5);
                    aveVar.f(eve.sj);
                    aveVar.f(eve.wj);
                    aveVar.f(eve.y8);
                    aveVar.f(eve.A8);
                    aveVar.f(eve.c6);
                    i3 = aveVar.f(eve.Bi);
                    i4 = aveVar.f(eve.xi);
                    aveVar.f(eve.zi);
                } else {
                    int v0 = eve.v0(null, eve.d5, false);
                    int v02 = eve.v0(null, eve.b5, false);
                    eve.v0(null, eve.sj, false);
                    eve.v0(null, eve.wj, false);
                    eve.v0(null, eve.y8, false);
                    eve.v0(null, eve.A8, false);
                    eve.v0(null, eve.c6, false);
                    int v03 = eve.v0(null, eve.Bi, false);
                    int v04 = eve.v0(null, eve.xi, false);
                    eve.v0(null, eve.zi, false);
                    i = v0;
                    i2 = v02;
                    i3 = v03;
                    i4 = v04;
                }
                Pattern pattern = sk.a;
                if (context != null) {
                    final int g = (int) rd7.w1(yhf.w0).r4.W.g(TimeUnit.SECONDS);
                    final t25 t25Var = new t25(context, aveVar);
                    ((ny0) t25Var.a).x0 = false;
                    final gt7 gt7Var = new gt7(context, aveVar);
                    gt7Var.setTextColor(i);
                    gt7Var.setTextOffset(pm.M(10.0f));
                    gt7Var.setItemCount(5);
                    final xj xjVar = new xj(context, aveVar);
                    xjVar.setWrapSelectorWheel(true);
                    xjVar.setAllItemsCount(24);
                    xjVar.setItemCount(5);
                    xjVar.setTextColor(i);
                    xjVar.setTextOffset(-pm.M(10.0f));
                    final yj yjVar = new yj(context, aveVar);
                    yjVar.setWrapSelectorWheel(true);
                    yjVar.setAllItemsCount(60);
                    yjVar.setItemCount(5);
                    yjVar.setTextColor(i);
                    yjVar.setTextOffset(-pm.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? njVar = new nj(context, gt7Var, xjVar, yjVar, (byte) 3);
                    njVar.setOrientation(1);
                    frameLayout3.addView(njVar, f2i.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), f2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    njVar.addView(frameLayout4, f2i.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(md6.M0(2131744210, null));
                    textView.setTextColor(i);
                    sr2.s(textView, 1, 20.0f);
                    frameLayout4.addView(textView, f2i.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    njVar.addView(linearLayout, f2i.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    fwe.X(textView2, eve.k5, aveVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 7);
                    acVar.setText(md6.M0(2131744211, null));
                    bai.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(gt7Var, f2i.l(0.5f, 0, jq7.s4));
                    gt7Var.setMinValue(0);
                    gt7Var.setMaxValue(365);
                    gt7Var.setWrapSelectorWheel(false);
                    gt7Var.setFormatter(new wh((byte) 2));
                    zh zhVar = new zh(g, gt7Var, xjVar, yjVar, textView2);
                    gt7Var.setOnValueChangedListener(zhVar);
                    xjVar.setMinValue(0);
                    xjVar.setMaxValue(23);
                    int i11 = i2;
                    linearLayout.addView(xjVar, f2i.l(0.2f, 0, jq7.s4));
                    xjVar.setFormatter(new wh((byte) 3));
                    xjVar.setOnValueChangedListener(zhVar);
                    yjVar.setMinValue(0);
                    yjVar.setMaxValue(59);
                    yjVar.setValue(0);
                    yjVar.setFormatter(new wh((byte) 4));
                    linearLayout.addView(yjVar, f2i.l(0.3f, 0, jq7.s4));
                    yjVar.setOnValueChangedListener(zhVar);
                    if (j <= 0 || j == 2147483646) {
                        i5 = i3;
                        i6 = i4;
                    } else {
                        long j2 = 1000 * j;
                        i5 = i3;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        i6 = i4;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            yjVar.setValue(calendar.get(12));
                            xjVar.setValue(calendar.get(11));
                            gt7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr2 = {true};
                    sk.g(null, null, 0L, g, 3, gt7Var, xjVar, yjVar);
                    sk.e(textView2, gt7Var, xjVar, yjVar);
                    acVar.setPadding(pm.M(34.0f), 0, pm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(i5);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(pm.o());
                    acVar.setBackground(wue.e(i6, 24.0f));
                    njVar.addView(acVar, f2i.t(-1, 48, 83, 14, 15, 14, 16));
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: ai
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr2[0] = false;
                            long j3 = g;
                            gt7 gt7Var2 = gt7Var;
                            xj xjVar2 = xjVar;
                            yj yjVar2 = yjVar;
                            boolean g2 = sk.g(null, null, 0L, j3, 3, gt7Var2, xjVar2, yjVar2);
                            sk.e(textView2, gt7Var2, xjVar2, yjVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, gt7Var2.getValue());
                            calendar2.set(11, xjVar2.getValue());
                            calendar2.set(12, yjVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            j11Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((ny0) t25Var.a).z0.run();
                        }
                    });
                    njVar.addView(textView2, f2i.t(-1, -2, 83, 14, 0, 14, 16));
                    ny0 ny0Var = (ny0) t25Var.a;
                    ny0Var.Q = frameLayout3;
                    ny0Var.show();
                    ny0Var.setOnDismissListener(new j5(udVar, zArr2, (byte) 3));
                    ny0Var.p0(i11);
                    ny0Var.E(i11);
                    return;
                }
                return;
            case 7:
                ((k72) obj4).N.h5((em0) obj3, (oic) obj2);
                ((uv5) obj).v();
                return;
            case 8:
                ((ba2) obj4).h0((bf[]) obj3, (jlb) obj2, (ue5) obj);
                return;
            case 9:
                hd2 hd2Var = (hd2) obj4;
                bvb bvbVar = (bvb) obj3;
                TLObject tLObject = (TLObject) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                hd2Var.getClass();
                if (bvbVar == null) {
                    oed oedVar = (oed) tLObject;
                    twoStepVerificationActivity.H = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    hd2Var.l0(twoStepVerificationActivity.k0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                nf2 nf2Var2 = (nf2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                w8d w8dVar = (w8d) obj2;
                wf wfVar = (wf) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof snb)) {
                    wfVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nf2Var2.getParentActivity());
                String M0 = md6.M0(R.string.AppName, "AppName");
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = M0;
                bfVar2.X = md6.a0(null, null, 2131754343, hif.r(w8dVar));
                alertDialog$Builder.j(md6.M0(2131747363, "OK"), new rc1((Object) wfVar, (byte) 27));
                alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
                nf2Var2.showDialog(bfVar2);
                return;
            case 11:
                mf2 mf2Var2 = (mf2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                nf2 nf2Var3 = mf2Var2.H;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    pm.h3(new ib7((Object) mf2Var2, (Object) new ArrayList(), (Object) new xj6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = md6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i12 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i12];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                String[] strArr3 = strArr2;
                ArrayList arrayList4 = new ArrayList();
                xj6 xj6Var = new xj6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i13);
                        if (tLObject3 instanceof qnb) {
                            nf2Var = nf2Var3;
                            strArr = strArr3;
                            G1 = ((qnb) tLObject3).user_id;
                        } else {
                            nf2Var = nf2Var3;
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                G1 = n57.G1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                arrayList = arrayList2;
                                mf2Var = mf2Var2;
                                i8 = size;
                                i7 = i13;
                                i13 = i7 + 1;
                                strArr3 = strArr;
                                nf2Var3 = nf2Var;
                                mf2Var2 = mf2Var;
                                arrayList2 = arrayList;
                                size = i8;
                            }
                        }
                        if (G1 > 0) {
                            w8d b22 = nf2Var.getMessagesController().b2(Long.valueOf(G1));
                            ArrayList arrayList7 = arrayList2;
                            if (b22.id == nf2Var.getUserConfig().e()) {
                                mf2Var = mf2Var2;
                                arrayList = arrayList7;
                                i8 = size;
                                i7 = i13;
                                i13 = i7 + 1;
                                strArr3 = strArr;
                                nf2Var3 = nf2Var;
                                mf2Var2 = mf2Var;
                                arrayList2 = arrayList;
                                size = i8;
                            } else {
                                String lowerCase3 = hif.r(b22).toLowerCase();
                                String p = hif.p(b22);
                                String str5 = b22.first_name;
                                arrayList = arrayList7;
                                str3 = b22.last_name;
                                str = str5;
                                lowerCase = lowerCase3;
                                mf2Var = mf2Var2;
                                str2 = p;
                                z2 = false;
                            }
                        } else {
                            ArrayList arrayList8 = arrayList2;
                            jlb O0 = nf2Var.getMessagesController().O0(Long.valueOf(-G1));
                            lowerCase = O0.title.toLowerCase();
                            z2 = false;
                            String K = lc2.K(false, O0);
                            str = O0.title;
                            mf2Var = mf2Var2;
                            str2 = K;
                            arrayList = arrayList8;
                            str3 = null;
                        }
                        i8 = size;
                        i7 = i13;
                        String S02 = md6.D0().S0(lowerCase, true, z2);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z5 = false;
                        int i14 = 0;
                        while (true) {
                            if (i14 < i12) {
                                boolean z6 = z5;
                                String str6 = strArr[i14];
                                if (lowerCase.startsWith(str6) || sr2.A(" ", str6, lowerCase) || (S02 != null && (S02.startsWith(str6) || sr2.A(" ", str6, S02)))) {
                                    str4 = lowerCase;
                                    r1 = 1;
                                } else if (str2 == null || !str2.startsWith(str6)) {
                                    str4 = lowerCase;
                                    r1 = z6;
                                } else {
                                    str4 = lowerCase;
                                    r1 = 2;
                                }
                                if (r1 != 0) {
                                    if (r1 == 1) {
                                        arrayList5.add(pm.s0(str, str3, str6));
                                    } else {
                                        arrayList5.add(pm.s0(b50.i("@", str2), null, "@" + str6));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i14++;
                                    z5 = r1;
                                    lowerCase = str4;
                                }
                            }
                        }
                        i13 = i7 + 1;
                        strArr3 = strArr;
                        nf2Var3 = nf2Var;
                        mf2Var2 = mf2Var;
                        arrayList2 = arrayList;
                        size = i8;
                    }
                }
                nf2 nf2Var4 = nf2Var3;
                String[] strArr4 = strArr3;
                mf2 mf2Var3 = mf2Var2;
                if (arrayList3 != null) {
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        w8d b23 = nf2Var4.getMessagesController().b2(Long.valueOf(((ppb) arrayList3.get(i15)).user_id));
                        if (b23.id != nf2Var4.getUserConfig().e()) {
                            String lowerCase4 = hif.r(b23).toLowerCase();
                            String S03 = md6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i16 = 0;
                            while (true) {
                                if (i16 < i12) {
                                    String str7 = strArr4[i16];
                                    if (lowerCase4.startsWith(str7) || sr2.A(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || sr2.A(" ", str7, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = hif.p(b23);
                                        if (p2 != null && p2.startsWith(str7)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(pm.s0(b23.first_name, b23.last_name, str7));
                                        } else {
                                            arrayList5.add(pm.s0("@" + hif.p(b23), null, "@" + str7));
                                        }
                                        arrayList4.add(b23);
                                        xj6Var.k(b23.id, b23);
                                    } else {
                                        i16++;
                                    }
                                }
                            }
                        }
                    }
                }
                pm.h3(new ib7((Object) mf2Var3, (Object) arrayList4, (Object) xj6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                pc3 pc3Var = (pc3) obj4;
                pc0 pc0Var = (pc0) obj3;
                String str8 = pc0Var.a;
                qcf qcfVar = (qcf) obj2;
                nb0 nb0Var = (nb0) obj;
                pc3Var.getClass();
                Logger logger = pc3.f;
                try {
                    lcf a = pc3Var.c.a(str8);
                    if (a == null) {
                        String str9 = "Transport backend '" + str8 + "' is not registered";
                        logger.warning(str9);
                        qcfVar.b(new IllegalArgumentException(str9));
                    } else {
                        pc3Var.e.i(new st2(pc3Var, pc0Var, ((oe1) a).a(nb0Var), b3));
                        qcfVar.b(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    qcfVar.b(e);
                    return;
                }
            case 13:
                iw1 iw1Var = (iw1) obj4;
                bf[] bfVarArr = (bf[]) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                t25 t25Var2 = (t25) obj;
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                if (tLObject4 instanceof dub) {
                    i4h.u(((h14) ((i6) iw1Var.d).b).J.getContext(), ((dub) tLObject4).url);
                    ((ny0) t25Var2.a).z0.run();
                    return;
                }
                return;
            case 14:
                y14 y14Var = (y14) obj4;
                mce mceVar = (mce) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList9 = y14Var.s;
                z14 z14Var = y14Var.x;
                if (z14Var.Q == y14Var.b) {
                    z14Var.P = 0;
                    if (mceVar.emoticon.equals(y14Var.a)) {
                        if (!(tLObject5 instanceof rpd)) {
                            runnable.run();
                            return;
                        }
                        rpd rpdVar = (rpd) tLObject5;
                        int size2 = arrayList9.size();
                        int size3 = rpdVar.stickers.size();
                        while (i10 < size3) {
                            dsb dsbVar = rpdVar.stickers.get(i10);
                            if (y14Var.w.indexOfKey(dsbVar.id) < 0) {
                                arrayList9.add(dsbVar);
                            }
                            i10++;
                        }
                        if (size2 != arrayList9.size()) {
                            y14Var.f.put(arrayList9, z14Var.R);
                            if (size2 == 0) {
                                y14Var.h.add(arrayList9);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 15:
                fd4 fd4Var = (fd4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                fd4Var.getClass();
                ThreadLocal threadLocal = fd4.k;
                long currentTimeMillis = System.currentTimeMillis();
                fd4Var.c();
                boolean z7 = arrayList10.size() > 1;
                if (z7) {
                    threadLocal.set(new HashSet());
                }
                for (int i17 = 0; i17 < arrayList10.size(); i17++) {
                    try {
                        ((n57) arrayList10.get(i17)).L(false);
                    } catch (Throwable th2) {
                        try {
                            xc4.g(th2, true);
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
                fd4 fd4Var2 = (fd4) obj4;
                ArrayList arrayList11 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                fd4Var2.getClass();
                try {
                    fd4Var2.c();
                    ed4 ed4Var = new ed4();
                    for (int i18 = 0; i18 < arrayList11.size(); i18++) {
                        ed4 f10 = fd4Var2.f(((x61) arrayList11.get(i18)).a, ed4Var);
                        if (f10 != null) {
                            long j3 = f10.a;
                            if (j3 != 0) {
                                ArrayList arrayList12 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList12 == null) {
                                    arrayList12 = new ArrayList();
                                    longSparseArray.put(f10.a, arrayList12);
                                }
                                ((x61) arrayList11.get(i18)).d = f10.c == 23;
                                arrayList12.add((x61) arrayList11.get(i18));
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
                ((ud4) obj4).s((String) obj3, (String) obj2, (z2b) obj, null, true, false);
                return;
            case 18:
                bo4 bo4Var = (bo4) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                xjf xjfVar = (xjf) obj;
                bo4Var.t2 = -1;
                e eVar = bo4Var.q1;
                fg4.F0((bvb) obj3, eVar, d41.b0(eVar));
                if (tLObject6 == null) {
                    bo4Var.f2.a(false);
                    return;
                }
                if (tLObject6 instanceof k8d) {
                    k8d k8dVar = (k8d) tLObject6;
                    ArrayList<e2d> arrayList13 = k8dVar.updates;
                    if (arrayList13.isEmpty()) {
                        e2d e2dVar = k8dVar.update;
                        if (e2dVar instanceof t3d) {
                            i9 = ((t3d) e2dVar).id;
                        }
                    } else {
                        while (true) {
                            if (i10 < arrayList13.size()) {
                                if (arrayList13.get(i10) instanceof t3d) {
                                    i9 = ((t3d) arrayList13.get(i10)).id;
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                }
                if (bo4Var.T1 instanceof uhd) {
                    eVar.getMessagesController().n3(true, new j71(bo4Var, xjfVar, i9, b4));
                    return;
                }
                if (bo4Var.U1 != null) {
                    eVar.getMessagesController().F(bo4Var.S1, true);
                }
                bo4Var.u2 = true;
                bo4Var.dismiss();
                xjfVar.a(Integer.valueOf(i9));
                return;
            case 19:
                ((dk3) obj4).Y4(((Integer) obj3).intValue());
                pm.i3(new of4((aw1) obj2, (e) obj, b2), 200L);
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
                vb5 vb5Var = (vb5) obj4;
                jlb jlbVar = (jlb) obj3;
                r2c r2cVar = (r2c) obj2;
                m4d m4dVar = (m4d) obj;
                l5 l5Var = vb5Var.m1;
                jc2 jc2Var = new jc2();
                vb5Var.S2 = jc2Var;
                jc2Var.b = new vwb();
                jc2 jc2Var2 = vb5Var.S2;
                lwb lwbVar = jc2Var2.b;
                lwbVar.participants_count = 0;
                lwbVar.version = 1;
                lwbVar.can_start_video = true;
                lwbVar.can_change_join_muted = true;
                jc2Var2.c = jlbVar == null ? 0L : jlbVar.id;
                lwbVar.schedule_date = vb5Var.b4;
                lwbVar.flags |= 128;
                jc2Var2.C = l5Var;
                jc2Var2.y(r2cVar);
                jc2 jc2Var3 = vb5Var.S2;
                lwb lwbVar2 = jc2Var3.b;
                lwb lwbVar3 = m4dVar.call;
                lwbVar2.access_hash = lwbVar3.access_hash;
                lwbVar2.id = lwbVar3.id;
                jc2Var3.f();
                ac5 ac5Var = vb5Var.g4;
                jc2 jc2Var4 = vb5Var.S2;
                ac5Var.c = jc2Var4;
                vb5Var.S3.setGroupCall(jc2Var4);
                sd5 sd5Var = vb5Var.f4;
                jc2 jc2Var5 = vb5Var.S2;
                sd5Var.c = jc2Var5;
                vb5Var.U1.J0(l5Var.a, jc2Var5.h(false));
                rd7 w1 = rd7.w1(l5Var.a);
                jc2 jc2Var6 = vb5Var.S2;
                w1.m4(jc2Var6.c, jc2Var6);
                return;
        }
    }

    public /* synthetic */ po1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public /* synthetic */ po1(long[] jArr, boolean[] zArr, ImageView imageView, ImageView imageView2) {
        this.a = (byte) 1;
        this.c = jArr;
        this.b = zArr;
        this.d = imageView;
        this.e = imageView2;
    }
}
