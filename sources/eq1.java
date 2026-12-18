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
import java.io.Serializable;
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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ eq1(e eVar, TLRPC.TL_error tL_error, k21 k21Var, ee eeVar) {
        this.a = (byte) 23;
        this.c = eVar;
        this.d = tL_error;
        this.b = k21Var;
        this.e = eeVar;
    }

    private final void a() {
        e eVar = (e) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        k21 k21Var = (k21) this.b;
        ee eeVar = (ee) this.e;
        if (eVar != null && tL_error != null) {
            d51.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof zw1) && tL_error == null) {
            ((zw1) eVar).Jc();
        }
        k21Var.c(false);
        eeVar.dismiss();
    }

    private final void b() {
        c cVar = (c) this.c;
        pd5 pd5Var = (pd5) this.d;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.e;
        b bVar = (b) this.b;
        pd5Var.close();
        c.S("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void c() {
        kd5 kd5Var;
        c cVar = (c) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        b bVar = (b) this.b;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            yvc yvcVar = (yvc) cVar.q.remove(wallettransaction);
            if (yvcVar != null) {
                yvcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (kd5Var = cVar.o) != null) {
                kd5Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void d() {
        byte[] bArr = (byte[]) this.c;
        cd5 cd5Var = (cd5) this.d;
        String str = (String) this.e;
        of5 of5Var = (of5) this.b;
        if (bArr == null) {
            cd5Var.a(str);
        } else {
            of5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        wf5 wf5Var = (wf5) this.c;
        pd5 pd5Var = (pd5) this.d;
        sf5 sf5Var = (sf5) this.e;
        cd5 cd5Var = (cd5) this.b;
        try {
            jSONObject = WalletEngine2.signData(pd5Var, sf5Var.a, sf5Var.h, sf5Var.g, new JSONObject(sf5Var.k), wf5.n(sf5Var.a.manifest.url), wf5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = wf5.h("sign data", e);
            jSONObject = null;
        }
        cm.f3(new rl7((Object) wf5Var, (Object) sf5Var, (Object) pd5Var, (Object) cd5Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void f() {
        ((wf5) this.c).l((TL_wallet.tonConnectSession) this.d, (String) this.e, (j92) this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x01da, code lost:
    
        if (r5 != false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01e9, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r27v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, vi] */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        TLRPC.TL_webPage tL_webPage;
        float f;
        j7b j7bVar;
        float f2;
        j7b j7bVar2;
        float f3;
        int v0;
        int i;
        int i2;
        int i3;
        ViewGroup viewGroup;
        int i4;
        ArrayList arrayList;
        mj2 mj2Var;
        long C1;
        int i5;
        int i6;
        lj2 lj2Var;
        String[] strArr;
        String lowerCase;
        boolean z2;
        String str;
        String str2;
        String str3;
        String str4;
        ?? r2;
        CountDownLatch countDownLatch;
        byte b = this.a;
        byte b2 = 24;
        byte b3 = 17;
        byte b4 = 4;
        int i7 = -1;
        byte b5 = 2;
        byte b6 = 3;
        int i8 = 0;
        Object obj = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                zw1 zw1Var = (zw1) obj4;
                ug7 ug7Var = (ug7) obj3;
                ee eeVar = (ee) obj2;
                boolean[] zArr = (boolean[]) obj;
                try {
                    tL_webPage = rx6.d(ug7Var);
                    th = null;
                    z = true;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    pj4.g(th, true);
                    tL_webPage = null;
                }
                cm.f3(new una(zw1Var, eeVar, zArr, (th != null || tL_webPage == null) ? false : z, ug7Var, tL_webPage));
                return;
            case 1:
                ImageView imageView = (ImageView) obj3;
                ImageView imageView2 = (ImageView) obj2;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj)[0]) {
                    imageView = imageView2;
                }
                c83 c83Var = (c83) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f0(c83Var, (byte) 28));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(i83.f);
                ofFloat.start();
                return;
            case 2:
                ((zw1) obj4).C9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (o) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final k3b k3bVar = (k3b) obj3;
                int[] iArr = (int[]) obj2;
                woa woaVar = (woa) obj;
                float f4 = ChatActivityEnterView.j9;
                int[] iArr2 = chatActivityEnterView.F3;
                if (chatActivityEnterView.u0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(k3bVar, zdf.e(40, 40, 3));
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
                    cm.o3(dialog, j6c.v0(null, j6c.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        cm.l3(dialog, cm.B(j6c.v0(null, j6c.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.w0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.w0;
                    chatActivityEnterView.t0.getLocationInWindow(iArr2);
                    final float f5 = iArr2[0];
                    float f6 = iArr2[1];
                    float M = cm.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.w0 + M + cm.M(4.0f) + 0.0f;
                    float f7 = iArr[1] + chatActivityEnterView.x0 + M + 0.0f;
                    k3bVar.setTranslationX(M2);
                    k3bVar.setTranslationY(f7);
                    float scaleX = (chatActivityEnterView.t0.getLayoutParams().width * (chatActivityEnterView.f9 ? chatActivityEnterView.t0.getScaleX() : 1.0f)) / cm.M(40.0f);
                    k3bVar.setPivotX(0.0f);
                    k3bVar.setPivotY(0.0f);
                    k3bVar.setScaleX(0.75f);
                    k3bVar.setScaleY(0.75f);
                    k3bVar.getViewTreeObserver().addOnDrawListener(new pz1(k3bVar, woaVar));
                    dialog.show();
                    if (chatActivityEnterView.f9) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.t0.setScaleX(1.0f);
                        chatActivityEnterView.t0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.t0.setAlpha(f);
                    oz1 oz1Var = chatActivityEnterView.u0;
                    boolean z3 = chatActivityEnterView.f9;
                    cy3 cy3Var = j7b.q;
                    if (z3) {
                        j7bVar = null;
                        f2 = 0.5f;
                    } else {
                        j7bVar = new j7b(chatActivityEnterView.t0, cy3Var);
                        f2 = 0.5f;
                        j7bVar.m = fr1.k(0.5f, 750.0f, f);
                    }
                    boolean z4 = chatActivityEnterView.f9;
                    cy3 cy3Var2 = j7b.r;
                    if (z4) {
                        f3 = f6;
                        j7bVar2 = null;
                    } else {
                        f3 = f6;
                        j7bVar2 = new j7b(chatActivityEnterView.t0, cy3Var2);
                        j7bVar2.m = fr1.k(f2, 750.0f, f);
                    }
                    j7b j7bVar3 = new j7b(chatActivityEnterView.t0, j7b.v);
                    j7bVar3.m = fr1.k(0.0f, 750.0f, f);
                    final float f8 = f3;
                    final byte b7 = 0;
                    j7bVar3.a(new dy3() { // from class: fy1
                        @Override // dy3
                        public final void a(j7b j7bVar4, boolean z5, float f9, float f10) {
                            byte b8 = b7;
                            float f11 = f8;
                            float f12 = f5;
                            k3b k3bVar2 = k3bVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b8) {
                                case 0:
                                    float f13 = ChatActivityEnterView.j9;
                                    if (dialog2.isShowing()) {
                                        k3bVar2.setTranslationX(f12);
                                        k3bVar2.setTranslationY(f11);
                                        zoa zoaVar = chatActivityEnterView2.t0;
                                        zoaVar.getClass();
                                        zoaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.f9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new qz1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f14 = ChatActivityEnterView.j9;
                                    if (dialog2.isShowing()) {
                                        k3bVar2.setTranslationX(f12);
                                        k3bVar2.setTranslationY(f11);
                                        zoa zoaVar2 = chatActivityEnterView2.t0;
                                        zoaVar2.getClass();
                                        zoaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.f9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new qz1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    j7b j7bVar4 = new j7b(k3bVar, j7b.o);
                    j7bVar4.b = dff.a(M2, f5 - cm.M(6.0f), M2);
                    j7bVar4.c = true;
                    j7bVar4.m = fr1.k(f5, 700.0f, 0.75f);
                    j7bVar4.h = f5 - cm.M(6.0f);
                    j7b j7bVar5 = new j7b(k3bVar, j7b.p);
                    j7bVar5.b = dff.a(f7, f7, cm.M(6.0f) + f8);
                    j7bVar5.c = true;
                    j7bVar5.m = fr1.k(f8, 700.0f, 0.75f);
                    j7bVar5.g = cm.M(6.0f) + f8;
                    j7bVar5.b(new rz1(f8, k3bVar));
                    final byte b8 = 1;
                    j7bVar5.a(new dy3() { // from class: fy1
                        @Override // dy3
                        public final void a(j7b j7bVar42, boolean z5, float f9, float f10) {
                            byte b82 = b8;
                            float f11 = f8;
                            float f12 = f5;
                            k3b k3bVar2 = k3bVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b82) {
                                case 0:
                                    float f13 = ChatActivityEnterView.j9;
                                    if (dialog2.isShowing()) {
                                        k3bVar2.setTranslationX(f12);
                                        k3bVar2.setTranslationY(f11);
                                        zoa zoaVar = chatActivityEnterView2.t0;
                                        zoaVar.getClass();
                                        zoaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.f9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new qz1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f14 = ChatActivityEnterView.j9;
                                    if (dialog2.isShowing()) {
                                        k3bVar2.setTranslationX(f12);
                                        k3bVar2.setTranslationY(f11);
                                        zoa zoaVar2 = chatActivityEnterView2.t0;
                                        zoaVar2.getClass();
                                        zoaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.f9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new qz1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    j7b j7bVar6 = new j7b(k3bVar, cy3Var);
                    j7bVar6.m = fr1.k(scaleX, 1000.0f, 1.0f);
                    j7b j7bVar7 = new j7b(k3bVar, cy3Var2);
                    j7bVar7.m = fr1.k(scaleX, 1000.0f, 1.0f);
                    oz1Var.l(j7bVar, j7bVar2, j7bVar3, j7bVar4, j7bVar5, j7bVar6, j7bVar7);
                    return;
                }
                return;
            case 4:
                float f9 = ChatActivityEnterView.j9;
                ((ChatActivityEnterView) obj4).H1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                s55 s55Var = (s55) obj3;
                j8d j8dVar = (j8d) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.z6 == s55Var) {
                    chatActivityEnterView2.z6 = null;
                }
                j8dVar.setLanguagePillAlpha(1.0f);
                j8dVar.setLanguageMenuUp(false);
                cm.E2(frameLayout2);
                return;
            case 6:
                y92 y92Var = (y92) obj4;
                Context context = (Context) obj3;
                f6c f6cVar = (f6c) obj;
                long j = y92Var.n0;
                final g21 g21Var = new g21((Object) y92Var, obj2, (byte) 28);
                vc vcVar = new vc((byte) 10);
                int i9 = j6c.d5;
                if (f6cVar != null) {
                    v0 = f6cVar.f(i9);
                    i = f6cVar.f(j6c.b5);
                    f6cVar.f(j6c.sj);
                    f6cVar.f(j6c.wj);
                    f6cVar.f(j6c.y8);
                    f6cVar.f(j6c.A8);
                    f6cVar.f(j6c.c6);
                    i2 = f6cVar.f(j6c.Bi);
                    i3 = f6cVar.f(j6c.xi);
                    f6cVar.f(j6c.zi);
                } else {
                    v0 = j6c.v0(null, i9, false);
                    int v02 = j6c.v0(null, j6c.b5, false);
                    j6c.v0(null, j6c.sj, false);
                    j6c.v0(null, j6c.wj, false);
                    j6c.v0(null, j6c.y8, false);
                    j6c.v0(null, j6c.A8, false);
                    j6c.v0(null, j6c.c6, false);
                    int v03 = j6c.v0(null, j6c.Bi, false);
                    int v04 = j6c.v0(null, j6c.xi, false);
                    j6c.v0(null, j6c.zi, false);
                    i = v02;
                    i2 = v03;
                    i3 = v04;
                }
                Pattern pattern = ek.a;
                if (context != null) {
                    int g = (int) ep7.s1(ztc.w0).q4.S.g(TimeUnit.SECONDS);
                    final sud sudVar = new sud(context, f6cVar);
                    Object obj5 = sudVar.b;
                    ((jz0) obj5).x0 = false;
                    final s48 s48Var = new s48(context, f6cVar);
                    s48Var.setTextColor(v0);
                    s48Var.setTextOffset(cm.M(10.0f));
                    s48Var.setItemCount(5);
                    final gj gjVar = new gj(context, f6cVar);
                    gjVar.setWrapSelectorWheel(true);
                    gjVar.setAllItemsCount(24);
                    gjVar.setItemCount(5);
                    gjVar.setTextColor(v0);
                    gjVar.setTextOffset(-cm.M(10.0f));
                    final hj hjVar = new hj(context, f6cVar);
                    hjVar.setWrapSelectorWheel(true);
                    hjVar.setAllItemsCount(60);
                    hjVar.setItemCount(5);
                    hjVar.setTextColor(v0);
                    hjVar.setTextOffset(-cm.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? viVar = new vi(context, s48Var, gjVar, hjVar, (byte) 3);
                    viVar.setOrientation(1);
                    frameLayout3.addView(viVar, zdf.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    viVar.addView(frameLayout4, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(on6.M0(2131744351, null));
                    textView.setTextColor(v0);
                    xv2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    m7c.X(textView2, j6c.k5, f6cVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 3);
                    acVar.setText(on6.M0(2131744352, null));
                    nkf.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(s48Var, zdf.l(0.5f, 0, v18.s4));
                    s48Var.setMinValue(0);
                    s48Var.setMaxValue(365);
                    s48Var.setWrapSelectorWheel(false);
                    s48Var.setFormatter(new wg((byte) 2));
                    zg zgVar = new zg(g, s48Var, gjVar, hjVar, textView2);
                    s48Var.setOnValueChangedListener(zgVar);
                    gjVar.setMinValue(0);
                    gjVar.setMaxValue(23);
                    int i10 = i;
                    linearLayout.addView(gjVar, zdf.l(0.2f, 0, v18.s4));
                    gjVar.setFormatter(new wg((byte) 3));
                    gjVar.setOnValueChangedListener(zgVar);
                    hjVar.setMinValue(0);
                    hjVar.setMaxValue(59);
                    hjVar.setValue(0);
                    hjVar.setFormatter(new wg((byte) 4));
                    linearLayout.addView(hjVar, zdf.l(0.3f, 0, v18.s4));
                    hjVar.setOnValueChangedListener(zgVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = frameLayout3;
                        i4 = g;
                    } else {
                        long j2 = 1000 * j;
                        viewGroup = frameLayout3;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        i4 = g;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            hjVar.setValue(calendar.get(12));
                            gjVar.setValue(calendar.get(11));
                            s48Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr2 = {true};
                    final int i11 = i4;
                    ek.g(null, null, 0L, i11, 3, s48Var, gjVar, hjVar);
                    ek.e(textView2, s48Var, gjVar, hjVar);
                    acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(i2);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(cm.o());
                    acVar.setBackground(b6c.e(i3, 24.0f));
                    viVar.addView(acVar, zdf.t(-1, 48, 83, 14, 15, 14, 16));
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: ah
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr2[0] = false;
                            long j3 = i11;
                            s48 s48Var2 = s48Var;
                            gj gjVar2 = gjVar;
                            hj hjVar2 = hjVar;
                            boolean g2 = ek.g(null, null, 0L, j3, 3, s48Var2, gjVar2, hjVar2);
                            ek.e(textView2, s48Var2, gjVar2, hjVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, s48Var2.getValue());
                            calendar2.set(11, gjVar2.getValue());
                            calendar2.set(12, hjVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            g21Var.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((jz0) sudVar.b).z0.run();
                        }
                    });
                    viVar.addView(textView2, zdf.t(-1, -2, 83, 14, 0, 14, 16));
                    jz0 jz0Var = (jz0) obj5;
                    jz0Var.Q = viewGroup;
                    jz0Var.show();
                    jz0Var.setOnDismissListener(new h5(vcVar, zArr2, (byte) 3));
                    jz0Var.n0(i10);
                    jz0Var.E(i10);
                    return;
                }
                return;
            case 7:
                ((ta2) obj4).N.f5((mm0) obj3, (TL_iv.PageBlock) obj2);
                ((y56) obj).v();
                return;
            case 8:
                ((sd2) obj4).i0((ee[]) obj3, (TLRPC.Chat) obj2, (co5) obj);
                return;
            case 9:
                ah2 ah2Var = (ah2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                TLObject tLObject = (TLObject) obj2;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                ah2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    ah2Var.m0(twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                mj2 mj2Var2 = (mj2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                gf gfVar = (gf) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    gfVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mj2Var2.getParentActivity());
                String M0 = on6.M0(R.string.AppName, "AppName");
                ee eeVar2 = alertDialog$Builder.a;
                eeVar2.V = M0;
                eeVar2.X = on6.a0(null, null, 2131754343, muc.r(user));
                alertDialog$Builder.j(on6.M0(2131747437, "OK"), new wf1(gfVar, b2));
                alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                mj2Var2.showDialog(eeVar2);
                return;
            case 11:
                lj2 lj2Var2 = (lj2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                mj2 mj2Var3 = lj2Var2.H;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    cm.f3(new nm7((Object) lj2Var2, (Object) new ArrayList(), (Object) new cu6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = on6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i12 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i12];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList4 = new ArrayList();
                String[] strArr3 = strArr2;
                cu6 cu6Var = new cu6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i13);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            arrayList = arrayList2;
                            C1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            arrayList = arrayList2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                C1 = ug7.C1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                mj2Var = mj2Var3;
                                strArr = strArr3;
                                lj2Var = lj2Var2;
                                i6 = i13;
                                i5 = size;
                                i13 = i6 + 1;
                                arrayList2 = arrayList;
                                mj2Var3 = mj2Var;
                                strArr3 = strArr;
                                lj2Var2 = lj2Var;
                                size = i5;
                            }
                        }
                        if (C1 > 0) {
                            mj2Var = mj2Var3;
                            TLRPC.User X1 = mj2Var.getMessagesController().X1(Long.valueOf(C1));
                            if (X1.id != mj2Var.getUserConfig().e()) {
                                String lowerCase3 = muc.r(X1).toLowerCase();
                                String p = muc.p(X1);
                                String str5 = X1.first_name;
                                lj2Var = lj2Var2;
                                str3 = X1.last_name;
                                str = str5;
                                lowerCase = lowerCase3;
                                strArr = strArr3;
                                str2 = p;
                                z2 = false;
                            }
                            strArr = strArr3;
                            lj2Var = lj2Var2;
                            i6 = i13;
                            i5 = size;
                            i13 = i6 + 1;
                            arrayList2 = arrayList;
                            mj2Var3 = mj2Var;
                            strArr3 = strArr;
                            lj2Var2 = lj2Var;
                            size = i5;
                        } else {
                            mj2Var = mj2Var3;
                            TLRPC.Chat M02 = mj2Var.getMessagesController().M0(Long.valueOf(-C1));
                            lowerCase = M02.title.toLowerCase();
                            z2 = false;
                            String K = dg2.K(M02, false);
                            str = M02.title;
                            strArr = strArr3;
                            str2 = K;
                            lj2Var = lj2Var2;
                            str3 = null;
                        }
                        i6 = i13;
                        i5 = size;
                        String S02 = on6.D0().S0(lowerCase, true, z2);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z5 = false;
                        int i14 = 0;
                        while (true) {
                            if (i14 < i12) {
                                boolean z6 = z5;
                                String str6 = strArr[i14];
                                if (lowerCase.startsWith(str6) || le9.t(" ", str6, lowerCase) || (S02 != null && (S02.startsWith(str6) || le9.t(" ", str6, S02)))) {
                                    str4 = lowerCase;
                                    r2 = 1;
                                } else if (str2 == null || !str2.startsWith(str6)) {
                                    str4 = lowerCase;
                                    r2 = z6;
                                } else {
                                    str4 = lowerCase;
                                    r2 = 2;
                                }
                                if (r2 != 0) {
                                    if (r2 == 1) {
                                        arrayList5.add(cm.s0(str, str3, str6));
                                    } else {
                                        arrayList5.add(cm.s0(y40.i("@", str2), null, "@" + str6));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i14++;
                                    z5 = r2;
                                    lowerCase = str4;
                                }
                            }
                        }
                        i13 = i6 + 1;
                        arrayList2 = arrayList;
                        mj2Var3 = mj2Var;
                        strArr3 = strArr;
                        lj2Var2 = lj2Var;
                        size = i5;
                    }
                }
                mj2 mj2Var4 = mj2Var3;
                String[] strArr4 = strArr3;
                lj2 lj2Var3 = lj2Var2;
                if (arrayList3 != null) {
                    for (int i15 = 0; i15 < arrayList3.size(); i15++) {
                        TLRPC.User X12 = mj2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i15)).user_id));
                        if (X12.id != mj2Var4.getUserConfig().e()) {
                            String lowerCase4 = muc.r(X12).toLowerCase();
                            String S03 = on6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i16 = 0;
                            while (true) {
                                if (i16 < i12) {
                                    String str7 = strArr4[i16];
                                    if (lowerCase4.startsWith(str7) || le9.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || le9.t(" ", str7, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = muc.p(X12);
                                        if (p2 != null && p2.startsWith(str7)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(cm.s0(X12.first_name, X12.last_name, str7));
                                        } else {
                                            arrayList5.add(cm.s0("@" + muc.p(X12), null, "@" + str7));
                                        }
                                        arrayList4.add(X12);
                                        cu6Var.k(X12.id, X12);
                                    } else {
                                        i16++;
                                    }
                                }
                            }
                        }
                    }
                }
                cm.f3(new nm7((Object) lj2Var3, (Object) arrayList4, (Object) cu6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                jh3 jh3Var = (jh3) obj4;
                nc0 nc0Var = (nc0) obj3;
                String str8 = nc0Var.a;
                joc jocVar = (joc) obj2;
                lb0 lb0Var = (lb0) obj;
                jh3Var.getClass();
                Logger logger = jh3.f;
                try {
                    eoc a = jh3Var.c.a(str8);
                    if (a == null) {
                        String str9 = "Transport backend '" + str8 + "' is not registered";
                        logger.warning(str9);
                        jocVar.c(new IllegalArgumentException(str9));
                    } else {
                        jh3Var.e.h(new by2(jh3Var, nc0Var, ((yf1) a).a(lb0Var), b4));
                        jocVar.c(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    jocVar.c(e);
                    return;
                }
            case 13:
                bpb bpbVar = (bpb) obj2;
                boolean[] zArr3 = (boolean[]) obj;
                try {
                    DictationAsr.w0((float[]) obj4, (re3) obj3, bpbVar, zArr3, false);
                    return;
                } catch (Throwable th2) {
                    pj4.e("Dictation: tinyasr: transcription failed", th2);
                    cm.f3(new gj3(zArr3, bpbVar, (byte) 15));
                    return;
                }
            case 14:
                DictationAsr.R((String) obj4, (boolean[]) obj, (llc) obj3, (re3) obj2);
                return;
            case 15:
                f74 f74Var = (f74) obj4;
                ee[] eeVarArr = (ee[]) obj3;
                TLObject tLObject4 = (TLObject) obj2;
                sud sudVar2 = (sud) obj;
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                eeVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    l21.u(((i74) f74Var.c.b).J.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((jz0) sudVar2.b).z0.run();
                    return;
                }
                return;
            case 16:
                c84 c84Var = (c84) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj3;
                TLObject tLObject5 = (TLObject) obj2;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = c84Var.s;
                d84 d84Var = c84Var.x;
                if (d84Var.Q == c84Var.b) {
                    d84Var.P = 0;
                    if (tL_messages_getStickers.emoticon.equals(c84Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        while (i8 < size3) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i8);
                            if (c84Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                            i8++;
                        }
                        if (size2 != arrayList7.size()) {
                            c84Var.f.put(arrayList7, d84Var.R);
                            if (size2 == 0) {
                                c84Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                xj4 xj4Var = (xj4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                xj4Var.getClass();
                ThreadLocal threadLocal = xj4.k;
                long currentTimeMillis = System.currentTimeMillis();
                xj4Var.c();
                boolean z7 = arrayList8.size() > 1;
                if (z7) {
                    threadLocal.set(new HashSet());
                }
                for (int i17 = 0; i17 < arrayList8.size(); i17++) {
                    try {
                        ((ug7) arrayList8.get(i17)).K(false);
                    } catch (Throwable th3) {
                        try {
                            pj4.g(th3, true);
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
            case 18:
                xj4 xj4Var2 = (xj4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                xj4Var2.getClass();
                try {
                    xj4Var2.c();
                    wj4 wj4Var = new wj4();
                    for (int i18 = 0; i18 < arrayList9.size(); i18++) {
                        wj4 f10 = xj4Var2.f(((y71) arrayList9.get(i18)).a, wj4Var);
                        if (f10 != null) {
                            long j3 = f10.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f10.a, arrayList10);
                                }
                                ((y71) arrayList9.get(i18)).d = f10.c == 23;
                                arrayList10.add((y71) arrayList9.get(i18));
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
            case 19:
                ((mk4) obj4).s((String) obj3, (String) obj2, (hnb) obj, null, true, false);
                return;
            case 20:
                jv4 jv4Var = (jv4) obj4;
                TLObject tLObject6 = (TLObject) obj2;
                yvc yvcVar = (yvc) obj;
                jv4Var.t2 = -1;
                e eVar = jv4Var.q1;
                bn4.F0((TLRPC.TL_error) obj3, eVar, d51.b0(eVar));
                if (tLObject6 == null) {
                    jv4Var.f2.a(false);
                    return;
                }
                if (tLObject6 instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject6;
                    ArrayList<TLRPC.Update> arrayList11 = updates.updates;
                    if (arrayList11.isEmpty()) {
                        TLRPC.Update update = updates.update;
                        if (update instanceof TL_update.TL_updateDialogFilter) {
                            i7 = ((TL_update.TL_updateDialogFilter) update).id;
                        }
                    } else {
                        while (true) {
                            if (i8 < arrayList11.size()) {
                                if (arrayList11.get(i8) instanceof TL_update.TL_updateDialogFilter) {
                                    i7 = ((TL_update.TL_updateDialogFilter) arrayList11.get(i8)).id;
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                }
                if (jv4Var.T1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                    eVar.getMessagesController().k3(true, new l81(jv4Var, yvcVar, i7, b5));
                    return;
                }
                if (jv4Var.U1 != null) {
                    eVar.getMessagesController().F(jv4Var.S1, true);
                }
                jv4Var.u2 = true;
                jv4Var.dismiss();
                yvcVar.a(Integer.valueOf(i7));
                return;
            case 21:
                ((bp3) obj4).Y4(((Integer) obj3).intValue());
                cm.g3(new hm4((py1) obj2, (e) obj, b3), 200L);
                return;
            case 22:
                ((en1) obj3).c1(((k45) obj4).a, (TLRPC.TL_premiumGiftOption) obj2, (String) obj);
                return;
            case 23:
                a();
                return;
            case 24:
                b();
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                wf5 wf5Var = (wf5) obj4;
                rf5 rf5Var = (rf5) obj3;
                gp3 gp3Var = (gp3) obj2;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
                c cVar = wf5Var.b;
                String y = cVar.y();
                byte[] E = cVar.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                cd5 cd5Var = new cd5(rf5Var, gp3Var, b6);
                if (y == null || bArr == null) {
                    cd5Var.a("Wallet is not ready");
                    return;
                } else {
                    cVar.F(true, false, false, new ve5(wf5Var, (Object) cd5Var, (TLObject) tonconnectsession, y, bArr, (Object) rf5Var, (byte) 1));
                    return;
                }
        }
    }

    public /* synthetic */ eq1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }

    public /* synthetic */ eq1(Serializable serializable, boolean[] zArr, Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = serializable;
        this.b = zArr;
        this.d = obj;
        this.e = obj2;
    }
}
