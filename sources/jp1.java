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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        tq4 tq4Var = (tq4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        mkc mkcVar = (mkc) this.e;
        int i = -1;
        tq4Var.q2 = -1;
        e eVar = tq4Var.n1;
        vi4.x0(tL_error, eVar, h41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            tq4Var.c2.a(false);
            return;
        }
        if (tLObject instanceof TLRPC.Updates) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            ArrayList<TLRPC.Update> arrayList = updates.updates;
            if (arrayList.isEmpty()) {
                TLRPC.Update update = updates.update;
                if (update instanceof TL_update.TL_updateDialogFilter) {
                    i = ((TL_update.TL_updateDialogFilter) update).id;
                }
            } else {
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (arrayList.get(i2) instanceof TL_update.TL_updateDialogFilter) {
                        i = ((TL_update.TL_updateDialogFilter) arrayList.get(i2)).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        if (tq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().k3(true, new m71((Object) tq4Var, (Object) mkcVar, i, (byte) 2));
            return;
        }
        if (tq4Var.R1 != null) {
            eVar.getMessagesController().F(tq4Var.P1, true);
        }
        tq4Var.r2 = true;
        tq4Var.dismiss();
        mkcVar.a(Integer.valueOf(i));
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        p11 p11Var = (p11) this.c;
        wd wdVar = (wd) this.e;
        if (eVar != null && tL_error != null) {
            h41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof gw1) && tL_error == null) {
            ((gw1) eVar).Ec();
        }
        p11Var.c(false);
        wdVar.dismiss();
    }

    private final void c() {
        w65 w65Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            mkc mkcVar = (mkc) cVar.q.remove(wallettransaction);
            if (mkcVar != null) {
                mkcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (w65Var = cVar.o) != null) {
                w65Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        j75 j75Var = (j75) this.c;
        String str = (String) this.d;
        z85 z85Var = (z85) this.e;
        if (bArr == null) {
            j75Var.a(str);
        } else {
            z85Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        h95 h95Var = (h95) this.b;
        b75 b75Var = (b75) this.c;
        d95 d95Var = (d95) this.d;
        j75 j75Var = (j75) this.e;
        try {
            jSONObject = WalletEngine2.signData(b75Var, d95Var.a, d95Var.h, d95Var.g, new JSONObject(d95Var.k), h95.n(d95Var.a.manifest.url), h95Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = h95.h("sign data", e);
            jSONObject = null;
        }
        ul.e3(new ge7((Object) h95Var, (Object) d95Var, (Object) b75Var, (Object) j75Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void f() {
        ((h95) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (f82) this.e);
    }

    private final void g() {
        h95 h95Var = (h95) this.b;
        c95 c95Var = (c95) this.c;
        cm3 cm3Var = (cm3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = h95Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        byte[] bArr = E == null ? null : (byte[]) E.clone();
        j75 j75Var = new j75(c95Var, cm3Var, (byte) 2);
        if (y == null || bArr == null) {
            j75Var.a("Wallet is not ready");
        } else {
            cVar.F(true, false, false, new h85(h95Var, (Object) j75Var, (TLObject) tonconnectsession, y, bArr, (Object) c95Var, (byte) 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x016a, code lost:
    
        if (r3 != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0179, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, oi] */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r5v18, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        float f2;
        jxa jxaVar;
        float f3;
        jxa jxaVar2;
        int x0;
        int i;
        int i2;
        int i3;
        ViewGroup viewGroup;
        zb zbVar;
        String[] strArr;
        vh2 vh2Var;
        wh2 wh2Var;
        ArrayList arrayList;
        int i4;
        long C1;
        int i5;
        ArrayList arrayList2;
        String lowerCase;
        boolean z;
        String K;
        String str;
        String str2;
        String str3;
        ?? r4;
        CountDownLatch countDownLatch;
        int i6;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 13;
        byte b4 = 11;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj4;
                gk7 gk7Var = (gk7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i7 = messages_messages.messages.get(0).id;
                    k97 k97Var = (k97) gw1Var.G6[0].get(i7);
                    gk7Var.a.b(new hi7(gk7Var, i7, gw1Var.l6, (byte) 4));
                    if (k97Var != null) {
                        TLRPC.Message message = k97Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    gw1Var.k(i7, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    gw1Var.D6 = messages_messages.count;
                } else {
                    gw1Var.D6 = 0;
                }
                gk7Var.a.b(new aj7(gk7Var, gw1Var.c(), gw1Var.l6, gw1Var.D6, (byte) 1));
                int i8 = gw1Var.D6;
                if (i8 == 0) {
                    gw1Var.E6 = true;
                    gw1Var.nc(false);
                    return;
                } else {
                    gw1Var.y1.c(2, i8, true);
                    gw1Var.W9();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                h63 h63Var = (h63) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0(h63Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(n63.f);
                ofFloat.start();
                return;
            case 2:
                ((gw1) obj4).y9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final lta ltaVar = (lta) obj3;
                int[] iArr = (int[]) obj2;
                efa efaVar = (efa) obj;
                int i9 = ChatActivityEnterView.W7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(ltaVar, n0f.e(40, 40, 3));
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
                    ul.n3(dialog, svb.x0(null, svb.s8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        ul.k3(dialog, ul.B(svb.x0(null, svb.a7, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    float f5 = iArr2[1];
                    float M = ul.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + ul.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    ltaVar.setTranslationX(M2);
                    ltaVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.S7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / ul.M(40.0f);
                    ltaVar.setPivotX(0.0f);
                    ltaVar.setPivotY(0.0f);
                    ltaVar.setScaleX(0.75f);
                    ltaVar.setScaleY(0.75f);
                    ltaVar.getViewTreeObserver().addOnDrawListener(new qy1(ltaVar, efaVar));
                    dialog.show();
                    if (chatActivityEnterView.S7) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.q0.setAlpha(f);
                    py1 py1Var = chatActivityEnterView.r0;
                    boolean z2 = chatActivityEnterView.S7;
                    wu3 wu3Var = jxa.q;
                    if (z2) {
                        jxaVar = null;
                        f2 = 0.5f;
                    } else {
                        jxa jxaVar3 = new jxa(chatActivityEnterView.q0, wu3Var);
                        f2 = 0.5f;
                        jxaVar3.m = iq1.l(0.5f, 750.0f, f);
                        jxaVar = jxaVar3;
                    }
                    boolean z3 = chatActivityEnterView.S7;
                    wu3 wu3Var2 = jxa.r;
                    if (z3) {
                        f3 = f5;
                        jxaVar2 = null;
                    } else {
                        f3 = f5;
                        jxa jxaVar4 = new jxa(chatActivityEnterView.q0, wu3Var2);
                        jxaVar4.m = iq1.l(f2, 750.0f, f);
                        jxaVar2 = jxaVar4;
                    }
                    jxa jxaVar5 = new jxa(chatActivityEnterView.q0, jxa.v);
                    jxaVar5.m = iq1.l(0.0f, 750.0f, f);
                    final byte b5 = 0;
                    final float f7 = f3;
                    jxaVar5.a(new xu3() { // from class: jx1
                        @Override // xu3
                        public final void a(jxa jxaVar6, boolean z4, float f8, float f9) {
                            byte b6 = b5;
                            float f10 = f7;
                            float f11 = f4;
                            lta ltaVar2 = ltaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b6) {
                                case 0:
                                    int i10 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        ltaVar2.setTranslationX(f11);
                                        ltaVar2.setTranslationY(f10);
                                        hfa hfaVar = chatActivityEnterView2.q0;
                                        hfaVar.getClass();
                                        hfaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ry1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i11 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        ltaVar2.setTranslationX(f11);
                                        ltaVar2.setTranslationY(f10);
                                        hfa hfaVar2 = chatActivityEnterView2.q0;
                                        hfaVar2.getClass();
                                        hfaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ry1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    jxa jxaVar6 = new jxa(ltaVar, jxa.o);
                    jxaVar6.b = t1f.a(M2, f4 - ul.M(6.0f), M2);
                    jxaVar6.c = true;
                    jxaVar6.m = iq1.l(f4, 700.0f, 0.75f);
                    jxaVar6.h = f4 - ul.M(6.0f);
                    jxa jxaVar7 = new jxa(ltaVar, jxa.p);
                    jxaVar7.b = t1f.a(f6, f6, ul.M(6.0f) + f7);
                    jxaVar7.c = true;
                    jxaVar7.m = iq1.l(f7, 700.0f, 0.75f);
                    jxaVar7.g = ul.M(6.0f) + f7;
                    jxaVar7.b(new sy1(f7, ltaVar));
                    final byte b6 = 1;
                    jxaVar7.a(new xu3() { // from class: jx1
                        @Override // xu3
                        public final void a(jxa jxaVar62, boolean z4, float f8, float f9) {
                            byte b62 = b6;
                            float f10 = f7;
                            float f11 = f4;
                            lta ltaVar2 = ltaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b62) {
                                case 0:
                                    int i10 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        ltaVar2.setTranslationX(f11);
                                        ltaVar2.setTranslationY(f10);
                                        hfa hfaVar = chatActivityEnterView2.q0;
                                        hfaVar.getClass();
                                        hfaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ry1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i11 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        ltaVar2.setTranslationX(f11);
                                        ltaVar2.setTranslationY(f10);
                                        hfa hfaVar2 = chatActivityEnterView2.q0;
                                        hfaVar2.getClass();
                                        hfaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ry1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    jxa jxaVar8 = new jxa(ltaVar, wu3Var);
                    jxaVar8.m = iq1.l(scaleX, 1000.0f, 1.0f);
                    jxa jxaVar9 = new jxa(ltaVar, wu3Var2);
                    jxaVar9.m = iq1.l(scaleX, 1000.0f, 1.0f);
                    py1Var.l(jxaVar, jxaVar2, jxaVar5, jxaVar6, jxaVar7, jxaVar8, jxaVar9);
                    return;
                }
                return;
            case 4:
                int i10 = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj4).E1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                xz4 xz4Var = (xz4) obj3;
                kvc kvcVar = (kvc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.w6 == xz4Var) {
                    chatActivityEnterView2.w6 = null;
                }
                kvcVar.setLanguagePillAlpha(1.0f);
                kvcVar.setLanguageMenuUp(false);
                ul.D2(frameLayout2);
                return;
            case 6:
                t82 t82Var = (t82) obj4;
                Context context = (Context) obj3;
                nvb nvbVar = (nvb) obj;
                long j = t82Var.k0;
                final l11 l11Var = new l11((Object) t82Var, obj2, (byte) 28);
                uc ucVar = new uc((byte) 10);
                int i11 = svb.j5;
                if (nvbVar != null) {
                    x0 = nvbVar.g(i11);
                    i = nvbVar.g(svb.h5);
                    nvbVar.g(svb.yj);
                    nvbVar.g(svb.Cj);
                    nvbVar.g(svb.E8);
                    nvbVar.g(svb.G8);
                    nvbVar.g(svb.i6);
                    i2 = nvbVar.g(svb.Hi);
                    i3 = nvbVar.g(svb.Di);
                    nvbVar.g(svb.Fi);
                } else {
                    x0 = svb.x0(null, i11, false);
                    int x02 = svb.x0(null, svb.h5, false);
                    svb.x0(null, svb.yj, false);
                    svb.x0(null, svb.Cj, false);
                    svb.x0(null, svb.E8, false);
                    svb.x0(null, svb.G8, false);
                    svb.x0(null, svb.i6, false);
                    int x03 = svb.x0(null, svb.Hi, false);
                    int x04 = svb.x0(null, svb.Di, false);
                    svb.x0(null, svb.Fi, false);
                    i = x02;
                    i2 = x03;
                    i3 = x04;
                }
                Pattern pattern = xj.a;
                if (context != null) {
                    final int g = (int) qh7.s1(uic.t0).n4.R.g(TimeUnit.SECONDS);
                    final in6 in6Var = new in6(context, nvbVar);
                    ((qy0) in6Var.a).u0 = false;
                    final ww7 ww7Var = new ww7(context, nvbVar);
                    ww7Var.setTextColor(x0);
                    ww7Var.setTextOffset(ul.M(10.0f));
                    ww7Var.setItemCount(5);
                    final zi ziVar = new zi(context, nvbVar);
                    ziVar.setWrapSelectorWheel(true);
                    ziVar.setAllItemsCount(24);
                    ziVar.setItemCount(5);
                    ziVar.setTextColor(x0);
                    ziVar.setTextOffset(-ul.M(10.0f));
                    final aj ajVar = new aj(context, nvbVar);
                    ajVar.setWrapSelectorWheel(true);
                    ajVar.setAllItemsCount(60);
                    ajVar.setItemCount(5);
                    ajVar.setTextColor(x0);
                    ajVar.setTextOffset(-ul.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? oiVar = new oi(context, ww7Var, ziVar, ajVar, (byte) 3);
                    oiVar.setOrientation(1);
                    frameLayout3.addView(oiVar, n0f.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    oiVar.addView(frameLayout4, n0f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(fg6.M0(2131744426, null));
                    textView.setTextColor(x0);
                    gu2.s(textView, 1, 20.0f);
                    frameLayout4.addView(textView, n0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new r8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    oiVar.addView(linearLayout, n0f.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    qwb.X(textView2, svb.q5, nvbVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    zb zbVar2 = new zb(context, (byte) 3);
                    zbVar2.setText(fg6.M0(2131744427, null));
                    b7f.b(zbVar2, 0.02f, 1.2f);
                    linearLayout.addView(ww7Var, n0f.l(0.5f, 0, yt7.s4));
                    ww7Var.setMinValue(0);
                    ww7Var.setMaxValue(365);
                    ww7Var.setWrapSelectorWheel(false);
                    ww7Var.setFormatter(new pg((byte) 1));
                    sg sgVar = new sg(g, ww7Var, ziVar, ajVar, textView2);
                    ww7Var.setOnValueChangedListener(sgVar);
                    ziVar.setMinValue(0);
                    ziVar.setMaxValue(23);
                    int i12 = i;
                    linearLayout.addView(ziVar, n0f.l(0.2f, 0, yt7.s4));
                    ziVar.setFormatter(new pg((byte) 2));
                    ziVar.setOnValueChangedListener(sgVar);
                    ajVar.setMinValue(0);
                    ajVar.setMaxValue(59);
                    ajVar.setValue(0);
                    ajVar.setFormatter(new pg((byte) 3));
                    linearLayout.addView(ajVar, n0f.l(0.3f, 0, yt7.s4));
                    ajVar.setOnValueChangedListener(sgVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = oiVar;
                        zbVar = zbVar2;
                    } else {
                        long j2 = 1000 * j;
                        viewGroup = oiVar;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        zbVar = zbVar2;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            ajVar.setValue(calendar.get(12));
                            ziVar.setValue(calendar.get(11));
                            ww7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    xj.g(null, null, 0L, g, 3, ww7Var, ziVar, ajVar);
                    xj.e(textView2, ww7Var, ziVar, ajVar);
                    zbVar.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
                    zbVar.setGravity(17);
                    zbVar.setTextColor(i2);
                    zbVar.setTextSize(1, 14.0f);
                    zbVar.setTypeface(ul.o());
                    zbVar.setBackground(jvb.e(i3, 24.0f));
                    viewGroup.addView(zbVar, n0f.t(-1, 48, 83, 14, 15, 14, 16));
                    zbVar.setOnClickListener(new View.OnClickListener() { // from class: tg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            ww7 ww7Var2 = ww7Var;
                            zi ziVar2 = ziVar;
                            aj ajVar2 = ajVar;
                            boolean g2 = xj.g(null, null, 0L, j3, 3, ww7Var2, ziVar2, ajVar2);
                            xj.e(textView2, ww7Var2, ziVar2, ajVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, ww7Var2.getValue());
                            calendar2.set(11, ziVar2.getValue());
                            calendar2.set(12, ajVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            l11Var.B((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((qy0) in6Var.a).w0.run();
                        }
                    });
                    viewGroup.addView(textView2, n0f.t(-1, -2, 83, 14, 0, 14, 16));
                    qy0 qy0Var = (qy0) in6Var.a;
                    qy0Var.N = frameLayout3;
                    qy0Var.show();
                    qy0Var.setOnDismissListener(new h5(ucVar, zArr, (byte) 3));
                    qy0Var.o0(i12);
                    qy0Var.G(i12);
                    return;
                }
                return;
            case 7:
                ((o92) obj4).K.f5((ql0) obj3, (TL_iv.PageBlock) obj2);
                ((sy5) obj).v();
                return;
            case 8:
                ((hc2) obj4).b0((wd[]) obj3, (TLRPC.Chat) obj2, (gh5) obj);
                return;
            case 9:
                lf2 lf2Var = (lf2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                lf2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    lf2Var.f0(twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                wh2 wh2Var2 = (wh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ze zeVar = (ze) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    zeVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(wh2Var2.getParentActivity());
                String M0 = fg6.M0(R.string.AppName, "AppName");
                wd wdVar = alertDialog$Builder.a;
                wdVar.S = M0;
                wdVar.U = fg6.a0(null, null, 2131754343, ijc.r(user));
                alertDialog$Builder.j(fg6.M0(2131747506, "OK"), new gf1((Object) zeVar, (byte) 25));
                alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
                wh2Var2.showDialog(wdVar);
                return;
            case 11:
                vh2 vh2Var2 = (vh2) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                wh2 wh2Var3 = vh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    ul.e3(new cf7((Object) vh2Var2, (Object) new ArrayList(), (Object) new qm6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = fg6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i13 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i13];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList5 = new ArrayList();
                String[] strArr3 = strArr2;
                qm6 qm6Var = new qm6();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size) {
                        TLObject tLObject3 = (TLObject) arrayList3.get(i14);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            vh2Var = vh2Var2;
                            C1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            vh2Var = vh2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                C1 = k97.C1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                wh2Var = wh2Var3;
                                arrayList = arrayList3;
                                i4 = size;
                                i5 = i14;
                                i14 = i5 + 1;
                                vh2Var2 = vh2Var;
                                strArr3 = strArr;
                                size = i4;
                                wh2Var3 = wh2Var;
                                arrayList3 = arrayList;
                            }
                        }
                        if (C1 > 0) {
                            TLRPC.User X1 = wh2Var3.getMessagesController().X1(Long.valueOf(C1));
                            arrayList2 = arrayList3;
                            i4 = size;
                            if (X1.id == wh2Var3.getUserConfig().e()) {
                                wh2Var = wh2Var3;
                                arrayList = arrayList2;
                                i5 = i14;
                                i14 = i5 + 1;
                                vh2Var2 = vh2Var;
                                strArr3 = strArr;
                                size = i4;
                                wh2Var3 = wh2Var;
                                arrayList3 = arrayList;
                            } else {
                                lowerCase = ijc.r(X1).toLowerCase();
                                String p = ijc.p(X1);
                                String str4 = X1.first_name;
                                wh2Var = wh2Var3;
                                str2 = X1.last_name;
                                str = str4;
                                K = p;
                                z = false;
                            }
                        } else {
                            arrayList2 = arrayList3;
                            i4 = size;
                            TLRPC.Chat M02 = wh2Var3.getMessagesController().M0(Long.valueOf(-C1));
                            lowerCase = M02.title.toLowerCase();
                            z = false;
                            K = se2.K(M02, false);
                            str = M02.title;
                            wh2Var = wh2Var3;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i5 = i14;
                        String S02 = fg6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i15 = 0;
                        while (true) {
                            if (i15 < i13) {
                                boolean z5 = z4;
                                String str5 = strArr[i15];
                                if (lowerCase.startsWith(str5) || to9.t(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || to9.t(" ", str5, S02)))) {
                                    str3 = lowerCase;
                                    r4 = 1;
                                } else if (K == null || !K.startsWith(str5)) {
                                    str3 = lowerCase;
                                    r4 = z5;
                                } else {
                                    str3 = lowerCase;
                                    r4 = 2;
                                }
                                if (r4 != 0) {
                                    if (r4 == 1) {
                                        arrayList6.add(ul.s0(str, str2, str5));
                                    } else {
                                        arrayList6.add(ul.s0(f10.i("@", K), null, "@" + str5));
                                    }
                                    arrayList7.add(tLObject3);
                                } else {
                                    i15++;
                                    z4 = r4;
                                    lowerCase = str3;
                                }
                            }
                        }
                        i14 = i5 + 1;
                        vh2Var2 = vh2Var;
                        strArr3 = strArr;
                        size = i4;
                        wh2Var3 = wh2Var;
                        arrayList3 = arrayList;
                    }
                }
                wh2 wh2Var4 = wh2Var3;
                String[] strArr4 = strArr3;
                vh2 vh2Var3 = vh2Var2;
                if (arrayList4 != null) {
                    for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                        TLRPC.User X12 = wh2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i16)).user_id));
                        if (X12.id != wh2Var4.getUserConfig().e()) {
                            String lowerCase3 = ijc.r(X12).toLowerCase();
                            String S03 = fg6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i17 = 0;
                            while (true) {
                                if (i17 < i13) {
                                    String str6 = strArr4[i17];
                                    if (lowerCase3.startsWith(str6) || to9.t(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || to9.t(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = ijc.p(X12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList6.add(ul.s0(X12.first_name, X12.last_name, str6));
                                        } else {
                                            arrayList6.add(ul.s0("@" + ijc.p(X12), null, "@" + str6));
                                        }
                                        arrayList5.add(X12);
                                        qm6Var.k(X12.id, X12);
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                    }
                }
                ul.e3(new cf7((Object) vh2Var3, (Object) arrayList5, (Object) qm6Var, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                return;
            case 12:
                we3 we3Var = (we3) obj4;
                wb0 wb0Var = (wb0) obj3;
                String str7 = wb0Var.a;
                bdc bdcVar = (bdc) obj2;
                ua0 ua0Var = (ua0) obj;
                we3Var.getClass();
                Logger logger = we3.f;
                try {
                    wcc a = we3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        bdcVar.a(new IllegalArgumentException(str8));
                    } else {
                        we3Var.e.f(new gw2(we3Var, wb0Var, ((ye1) a).a(ua0Var), b2));
                        bdcVar.a(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    bdcVar.a(e);
                    return;
                }
            case 13:
                cfb cfbVar = (cfb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.r0((float[]) obj4, (uo3) obj3, cfbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    if4.e("Dictation: tinyasr: transcription failed", th);
                    ul.e3(new aj3(zArr2, cfbVar, b3));
                    return;
                }
            case 14:
                DictationAsr.O((String) obj4, (boolean[]) obj3, (kac) obj2, (uo3) obj);
                return;
            case 15:
                t34 t34Var = (t34) obj4;
                wd[] wdVarArr = (wd[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                in6 in6Var2 = (in6) obj;
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                wdVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    q11.u(((w34) t34Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((qy0) in6Var2.a).w0.run();
                    return;
                }
                return;
            case 16:
                q44 q44Var = (q44) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList8 = q44Var.s;
                r44 r44Var = q44Var.x;
                if (r44Var.N == q44Var.b) {
                    r44Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(q44Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList8.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i18 = 0; i18 < size3; i18++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i18);
                            if (q44Var.w.indexOfKey(document.id) < 0) {
                                arrayList8.add(document);
                            }
                        }
                        if (size2 != arrayList8.size()) {
                            q44Var.f.put(arrayList8, r44Var.O);
                            if (size2 == 0) {
                                q44Var.h.add(arrayList8);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                pf4 pf4Var = (pf4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                pf4Var.getClass();
                ThreadLocal threadLocal = pf4.k;
                long currentTimeMillis = System.currentTimeMillis();
                pf4Var.c();
                boolean z6 = arrayList9.size() > 1;
                if (z6) {
                    threadLocal.set(new HashSet());
                }
                for (int i19 = 0; i19 < arrayList9.size(); i19++) {
                    try {
                        ((k97) arrayList9.get(i19)).K(false);
                    } catch (Throwable th2) {
                        try {
                            if4.g(th2, true);
                            break;
                        } finally {
                            if (z6) {
                                threadLocal.remove();
                            }
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                break;
            case 18:
                pf4 pf4Var2 = (pf4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                pf4Var2.getClass();
                try {
                    pf4Var2.c();
                    of4 of4Var = new of4();
                    for (int i20 = 0; i20 < arrayList10.size(); i20++) {
                        of4 f8 = pf4Var2.f(((z61) arrayList10.get(i20)).a, of4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList11 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList11 == null) {
                                    arrayList11 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList11);
                                }
                                ((z61) arrayList10.get(i20)).d = f8.c == 23;
                                arrayList11.add((z61) arrayList10.get(i20));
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
                ((eg4) obj4).s((String) obj3, (String) obj2, (hdb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((xl3) obj4).Q4(((Integer) obj3).intValue());
                ul.f3(new zh4((yy1) obj2, (e) obj, b4), 200L);
                return;
            case 22:
                b();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((b75) obj3).close();
                c.S("disable backup: fail!");
                wallettransaction.pending = false;
                wallettransaction.failed = true;
                bVar.l();
                bVar.j();
                bVar.h();
                ((c) obj4).d0();
                return;
            case 24:
                c();
                return;
            case 25:
                d();
                return;
            case 26:
                e();
                return;
            case 27:
                f();
                return;
            case 28:
                g();
                return;
            default:
                u95 u95Var = (u95) obj4;
                g61 g61Var = (g61) obj3;
                int[] iArr3 = (int[]) obj2;
                g61 g61Var2 = (g61) obj;
                boolean a2 = u95Var.a();
                g61Var.setText(fg6.M0(iArr3[0] == 2 ? 2131742504 : 2131742761, null));
                g61Var.setEnabled((a2 || u95Var.d || ((i6 = iArr3[0]) != 1 && i6 != 2)) ? false : true);
                g61Var2.setEnabled((a2 || u95Var.d) ? false : true);
                return;
        }
    }

    public /* synthetic */ jp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
