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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        mr4 mr4Var = (mr4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        xmc xmcVar = (xmc) this.e;
        int i = -1;
        mr4Var.q2 = -1;
        e eVar = mr4Var.n1;
        mj4.y0(tL_error, eVar, m41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            mr4Var.c2.a(false);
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
        if (mr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().k3(true, new u71((Object) mr4Var, (Object) xmcVar, i, (byte) 2));
            return;
        }
        if (mr4Var.R1 != null) {
            eVar.getMessagesController().F(mr4Var.P1, true);
        }
        mr4Var.r2 = true;
        mr4Var.dismiss();
        xmcVar.a(Integer.valueOf(i));
    }

    private final void b() {
        c cVar = (c) this.b;
        y85 y85Var = (y85) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        b bVar = (b) this.e;
        y85Var.close();
        c.S("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void c() {
        t85 t85Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            xmc xmcVar = (xmc) cVar.q.remove(wallettransaction);
            if (xmcVar != null) {
                xmcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (t85Var = cVar.o) != null) {
                t85Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        l85 l85Var = (l85) this.c;
        String str = (String) this.d;
        wa5 wa5Var = (wa5) this.e;
        if (bArr == null) {
            l85Var.a(str);
        } else {
            wa5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        eb5 eb5Var = (eb5) this.b;
        y85 y85Var = (y85) this.c;
        ab5 ab5Var = (ab5) this.d;
        l85 l85Var = (l85) this.e;
        try {
            jSONObject = WalletEngine2.signData(y85Var, ab5Var.a, ab5Var.h, ab5Var.g, new JSONObject(ab5Var.k), eb5.n(ab5Var.a.manifest.url), eb5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = eb5.h("sign data", e);
            jSONObject = null;
        }
        bm.f3(new zf7((Object) eb5Var, (Object) ab5Var, (Object) y85Var, (Object) l85Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void f() {
        ((eb5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (g82) this.e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0187, code lost:
    
        if (r4 != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0196, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v55, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r26v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ui] */
    /* JADX WARN: Type inference failed for: r4v73 */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r4v78 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        float f2;
        mza mzaVar;
        float f3;
        mza mzaVar2;
        int v0;
        int v02;
        int v03;
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        String[] strArr;
        ii2 ii2Var;
        ji2 ji2Var;
        int i2;
        ArrayList arrayList;
        long C1;
        int i3;
        String lowerCase;
        boolean z;
        String K;
        String str;
        String str2;
        String str3;
        ?? r4;
        CountDownLatch countDownLatch;
        byte b = this.a;
        byte b2 = 28;
        byte b3 = 4;
        byte b4 = 13;
        byte b5 = 10;
        byte b6 = 3;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj4;
                zl7 zl7Var = (zl7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i4 = messages_messages.messages.get(0).id;
                    ab7 ab7Var = (ab7) gw1Var.G6[0].get(i4);
                    zl7Var.a.b(new ck7(zl7Var, i4, gw1Var.l6, (byte) 4));
                    if (ab7Var != null) {
                        TLRPC.Message message = ab7Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    gw1Var.k(i4, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    gw1Var.D6 = messages_messages.count;
                } else {
                    gw1Var.D6 = 0;
                }
                zl7Var.a.b(new rk7(zl7Var, gw1Var.c(), gw1Var.l6, gw1Var.D6, (byte) 1));
                int i5 = gw1Var.D6;
                if (i5 == 0) {
                    gw1Var.E6 = true;
                    gw1Var.lc(false);
                    return;
                } else {
                    gw1Var.y1.c(2, i5, true);
                    gw1Var.T9();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                z63 z63Var = (z63) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0(z63Var, b2));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(f73.f);
                ofFloat.start();
                return;
            case 2:
                ((gw1) obj4).v9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final mva mvaVar = (mva) obj3;
                int[] iArr = (int[]) obj2;
                zga zgaVar = (zga) obj;
                int i6 = ChatActivityEnterView.U7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(mvaVar, h3f.e(40, 40, 3));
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
                    bm.o3(dialog, cyb.v0(null, cyb.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        bm.l3(dialog, bm.B(cyb.v0(null, cyb.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    float f5 = iArr2[1];
                    float M = bm.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + bm.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    mvaVar.setTranslationX(M2);
                    mvaVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.Q7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / bm.M(40.0f);
                    mvaVar.setPivotX(0.0f);
                    mvaVar.setPivotY(0.0f);
                    mvaVar.setScaleX(0.75f);
                    mvaVar.setScaleY(0.75f);
                    mvaVar.getViewTreeObserver().addOnDrawListener(new ry1(mvaVar, zgaVar));
                    dialog.show();
                    if (chatActivityEnterView.Q7) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.q0.setAlpha(f);
                    qy1 qy1Var = chatActivityEnterView.r0;
                    boolean z2 = chatActivityEnterView.Q7;
                    ov3 ov3Var = mza.q;
                    if (z2) {
                        mzaVar = null;
                        f2 = 0.5f;
                    } else {
                        mza mzaVar3 = new mza(chatActivityEnterView.q0, ov3Var);
                        f2 = 0.5f;
                        mzaVar3.m = ds1.n(0.5f, 750.0f, f);
                        mzaVar = mzaVar3;
                    }
                    boolean z3 = chatActivityEnterView.Q7;
                    ov3 ov3Var2 = mza.r;
                    if (z3) {
                        f3 = f5;
                        mzaVar2 = null;
                    } else {
                        f3 = f5;
                        mza mzaVar4 = new mza(chatActivityEnterView.q0, ov3Var2);
                        mzaVar4.m = ds1.n(f2, 750.0f, f);
                        mzaVar2 = mzaVar4;
                    }
                    mza mzaVar5 = new mza(chatActivityEnterView.q0, mza.v);
                    mzaVar5.m = ds1.n(0.0f, 750.0f, f);
                    final byte b7 = 0;
                    final float f7 = f3;
                    mzaVar5.a(new pv3() { // from class: kx1
                        @Override // pv3
                        public final void a(mza mzaVar6, boolean z4, float f8, float f9) {
                            byte b8 = b7;
                            float f10 = f7;
                            float f11 = f4;
                            mva mvaVar2 = mvaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b8) {
                                case 0:
                                    int i7 = ChatActivityEnterView.U7;
                                    if (dialog2.isShowing()) {
                                        mvaVar2.setTranslationX(f11);
                                        mvaVar2.setTranslationY(f10);
                                        cha chaVar = chatActivityEnterView2.q0;
                                        chaVar.getClass();
                                        chaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.Q7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new sy1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i8 = ChatActivityEnterView.U7;
                                    if (dialog2.isShowing()) {
                                        mvaVar2.setTranslationX(f11);
                                        mvaVar2.setTranslationY(f10);
                                        cha chaVar2 = chatActivityEnterView2.q0;
                                        chaVar2.getClass();
                                        chaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.Q7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new sy1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    mza mzaVar6 = new mza(mvaVar, mza.o);
                    mzaVar6.b = m4f.a(M2, f4 - bm.M(6.0f), M2);
                    mzaVar6.c = true;
                    mzaVar6.m = ds1.n(f4, 700.0f, 0.75f);
                    mzaVar6.h = f4 - bm.M(6.0f);
                    mza mzaVar7 = new mza(mvaVar, mza.p);
                    mzaVar7.b = m4f.a(f6, f6, bm.M(6.0f) + f7);
                    mzaVar7.c = true;
                    mzaVar7.m = ds1.n(f7, 700.0f, 0.75f);
                    mzaVar7.g = bm.M(6.0f) + f7;
                    mzaVar7.b(new ty1(f7, mvaVar));
                    final byte b8 = 1;
                    mzaVar7.a(new pv3() { // from class: kx1
                        @Override // pv3
                        public final void a(mza mzaVar62, boolean z4, float f8, float f9) {
                            byte b82 = b8;
                            float f10 = f7;
                            float f11 = f4;
                            mva mvaVar2 = mvaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b82) {
                                case 0:
                                    int i7 = ChatActivityEnterView.U7;
                                    if (dialog2.isShowing()) {
                                        mvaVar2.setTranslationX(f11);
                                        mvaVar2.setTranslationY(f10);
                                        cha chaVar = chatActivityEnterView2.q0;
                                        chaVar.getClass();
                                        chaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.Q7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new sy1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i8 = ChatActivityEnterView.U7;
                                    if (dialog2.isShowing()) {
                                        mvaVar2.setTranslationX(f11);
                                        mvaVar2.setTranslationY(f10);
                                        cha chaVar2 = chatActivityEnterView2.q0;
                                        chaVar2.getClass();
                                        chaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.Q7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new sy1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    mza mzaVar8 = new mza(mvaVar, ov3Var);
                    mzaVar8.m = ds1.n(scaleX, 1000.0f, 1.0f);
                    mza mzaVar9 = new mza(mvaVar, ov3Var2);
                    mzaVar9.m = ds1.n(scaleX, 1000.0f, 1.0f);
                    qy1Var.l(mzaVar, mzaVar2, mzaVar5, mzaVar6, mzaVar7, mzaVar8, mzaVar9);
                    return;
                }
                return;
            case 4:
                int i7 = ChatActivityEnterView.U7;
                ((ChatActivityEnterView) obj4).E1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                o15 o15Var = (o15) obj3;
                vxc vxcVar = (vxc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.w6 == o15Var) {
                    chatActivityEnterView2.w6 = null;
                }
                vxcVar.setLanguagePillAlpha(1.0f);
                vxcVar.setLanguageMenuUp(false);
                bm.E2(frameLayout2);
                return;
            case 6:
                v82 v82Var = (v82) obj4;
                Context context = (Context) obj3;
                yxb yxbVar = (yxb) obj;
                long j = v82Var.k0;
                final q11 q11Var = new q11(v82Var, (View) obj2, b2);
                vc vcVar = new vc(b5);
                int i8 = cyb.d5;
                if (yxbVar != null) {
                    v0 = yxbVar.f(i8);
                    v02 = yxbVar.f(cyb.b5);
                    yxbVar.f(cyb.sj);
                    yxbVar.f(cyb.wj);
                    yxbVar.f(cyb.y8);
                    yxbVar.f(cyb.A8);
                    yxbVar.f(cyb.c6);
                    v03 = yxbVar.f(cyb.Bi);
                    i = yxbVar.f(cyb.xi);
                    yxbVar.f(cyb.zi);
                } else {
                    v0 = cyb.v0(null, i8, false);
                    v02 = cyb.v0(null, cyb.b5, false);
                    cyb.v0(null, cyb.sj, false);
                    cyb.v0(null, cyb.wj, false);
                    cyb.v0(null, cyb.y8, false);
                    cyb.v0(null, cyb.A8, false);
                    cyb.v0(null, cyb.c6, false);
                    v03 = cyb.v0(null, cyb.Bi, false);
                    int v04 = cyb.v0(null, cyb.xi, false);
                    cyb.v0(null, cyb.zi, false);
                    i = v04;
                }
                Pattern pattern = dk.a;
                if (context != null) {
                    final int g = (int) lj7.s1(dlc.t0).n4.R.g(TimeUnit.SECONDS);
                    final akd akdVar = new akd(context, yxbVar);
                    Object obj5 = akdVar.a;
                    ((vy0) obj5).u0 = false;
                    final oy7 oy7Var = new oy7(context, yxbVar);
                    oy7Var.setTextColor(v0);
                    oy7Var.setTextOffset(bm.M(10.0f));
                    oy7Var.setItemCount(5);
                    final fj fjVar = new fj(context, yxbVar);
                    fjVar.setWrapSelectorWheel(true);
                    fjVar.setAllItemsCount(24);
                    fjVar.setItemCount(5);
                    fjVar.setTextColor(v0);
                    fjVar.setTextOffset(-bm.M(10.0f));
                    gj gjVar = new gj(context, yxbVar);
                    gjVar.setWrapSelectorWheel(true);
                    gjVar.setAllItemsCount(60);
                    gjVar.setItemCount(5);
                    gjVar.setTextColor(v0);
                    gjVar.setTextOffset(-bm.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? uiVar = new ui(context, oy7Var, fjVar, gjVar, (byte) 3);
                    uiVar.setOrientation(1);
                    frameLayout3.addView(uiVar, h3f.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), h3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    uiVar.addView(frameLayout4, h3f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(hi6.M0(2131744387, null));
                    textView.setTextColor(v0);
                    zu2.r(textView, 1, 20.0f);
                    frameLayout4.addView(textView, h3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    uiVar.addView(linearLayout, h3f.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    ezb.X(textView2, cyb.k5, yxbVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 3);
                    acVar.setText(hi6.M0(2131744388, null));
                    r9f.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(oy7Var, h3f.l(0.5f, 0, rv7.s4));
                    oy7Var.setMinValue(0);
                    oy7Var.setMaxValue(365);
                    oy7Var.setWrapSelectorWheel(false);
                    oy7Var.setFormatter(new vg((byte) 1));
                    yg ygVar = new yg(g, oy7Var, fjVar, gjVar, textView2);
                    gj gjVar2 = gjVar;
                    oy7Var.setOnValueChangedListener(ygVar);
                    fjVar.setMinValue(0);
                    fjVar.setMaxValue(23);
                    int i9 = v02;
                    linearLayout.addView(fjVar, h3f.l(0.2f, 0, rv7.s4));
                    fjVar.setFormatter(new vg((byte) 2));
                    fjVar.setOnValueChangedListener(ygVar);
                    gjVar2.setMinValue(0);
                    gjVar2.setMaxValue(59);
                    gjVar2.setValue(0);
                    gjVar2.setFormatter(new vg((byte) 3));
                    linearLayout.addView(gjVar2, h3f.l(0.3f, 0, rv7.s4));
                    gjVar2.setOnValueChangedListener(ygVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = frameLayout3;
                        viewGroup2 = uiVar;
                    } else {
                        viewGroup = frameLayout3;
                        long j2 = j * 1000;
                        viewGroup2 = uiVar;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            gjVar2 = gjVar2;
                            gjVar2.setValue(calendar.get(12));
                            fjVar.setValue(calendar.get(11));
                            oy7Var.setValue(timeInMillis);
                        } else {
                            gjVar2 = gjVar2;
                        }
                    }
                    final boolean[] zArr = {true};
                    dk.g(null, null, 0L, g, 3, oy7Var, fjVar, gjVar2);
                    dk.e(textView2, oy7Var, fjVar, gjVar2);
                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(v03);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(bm.o());
                    acVar.setBackground(uxb.e(i, 24.0f));
                    viewGroup2.addView(acVar, h3f.t(-1, 48, 83, 14, 15, 14, 16));
                    final gj gjVar3 = gjVar2;
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: zg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            oy7 oy7Var2 = oy7Var;
                            fj fjVar2 = fjVar;
                            gj gjVar4 = gjVar3;
                            boolean g2 = dk.g(null, null, 0L, j3, 3, oy7Var2, fjVar2, gjVar4);
                            dk.e(textView2, oy7Var2, fjVar2, gjVar4);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, oy7Var2.getValue());
                            calendar2.set(11, fjVar2.getValue());
                            calendar2.set(12, gjVar4.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            q11Var.H((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((vy0) akdVar.a).w0.run();
                        }
                    });
                    viewGroup2.addView(textView2, h3f.t(-1, -2, 83, 14, 0, 14, 16));
                    vy0 vy0Var = (vy0) obj5;
                    vy0Var.N = viewGroup;
                    vy0Var.show();
                    vy0Var.setOnDismissListener(new h5(vcVar, zArr, (byte) 3));
                    vy0Var.o0(i9);
                    vy0Var.H(i9);
                    return;
                }
                return;
            case 7:
                ((q92) obj4).K.f5((wl0) obj3, (TL_iv.PageBlock) obj2);
                ((s06) obj).v();
                return;
            case 8:
                ((pc2) obj4).c0((de[]) obj3, (TLRPC.Chat) obj2, (gj5) obj);
                return;
            case 9:
                xf2 xf2Var = (xf2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                xf2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    xf2Var.g0(twoStepVerificationActivity.f0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                ji2 ji2Var2 = (ji2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ff ffVar = (ff) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ffVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ji2Var2.getParentActivity());
                String M0 = hi6.M0(R.string.AppName, "AppName");
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = hi6.a0(null, null, 2131754343, rlc.r(user));
                alertDialog$Builder.j(hi6.M0(2131747473, "OK"), new ff1((Object) ffVar, (byte) 25));
                alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), null);
                ji2Var2.showDialog(deVar);
                return;
            case 11:
                ii2 ii2Var2 = (ii2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ji2 ji2Var3 = ii2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    bm.f3(new vg7((Object) ii2Var2, (Object) new ArrayList(), (Object) new to6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = hi6.D0().S0(lowerCase2, true, false);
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
                String[] strArr3 = strArr2;
                to6 to6Var = new to6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i11 = 0;
                    while (i11 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i11);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            ii2Var = ii2Var2;
                            C1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            ii2Var = ii2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                C1 = ab7.C1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                ji2Var = ji2Var3;
                                i2 = i11;
                                arrayList = arrayList2;
                                i3 = size;
                                i11 = i2 + 1;
                                ii2Var2 = ii2Var;
                                strArr3 = strArr;
                                arrayList2 = arrayList;
                                ji2Var3 = ji2Var;
                                size = i3;
                            }
                        }
                        if (C1 > 0) {
                            TLRPC.User X1 = ji2Var3.getMessagesController().X1(Long.valueOf(C1));
                            arrayList = arrayList2;
                            if (X1.id == ji2Var3.getUserConfig().e()) {
                                ji2Var = ji2Var3;
                                i2 = i11;
                                i3 = size;
                                i11 = i2 + 1;
                                ii2Var2 = ii2Var;
                                strArr3 = strArr;
                                arrayList2 = arrayList;
                                ji2Var3 = ji2Var;
                                size = i3;
                            } else {
                                lowerCase = rlc.r(X1).toLowerCase();
                                String p = rlc.p(X1);
                                String str4 = X1.first_name;
                                ji2Var = ji2Var3;
                                str2 = X1.last_name;
                                str = str4;
                                K = p;
                                z = false;
                            }
                        } else {
                            arrayList = arrayList2;
                            TLRPC.Chat M02 = ji2Var3.getMessagesController().M0(Long.valueOf(-C1));
                            lowerCase = M02.title.toLowerCase();
                            z = false;
                            K = bf2.K(M02, false);
                            str = M02.title;
                            ji2Var = ji2Var3;
                            str2 = null;
                        }
                        i2 = i11;
                        i3 = size;
                        String S02 = hi6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i12 = 0;
                        while (true) {
                            if (i12 < i10) {
                                boolean z5 = z4;
                                String str5 = strArr[i12];
                                if (lowerCase.startsWith(str5) || ps9.s(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || ps9.s(" ", str5, S02)))) {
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
                                        arrayList5.add(bm.s0(str, str2, str5));
                                    } else {
                                        arrayList5.add(bm.s0(o40.j("@", K), null, "@" + str5));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i12++;
                                    z4 = r4;
                                    lowerCase = str3;
                                }
                            }
                        }
                        i11 = i2 + 1;
                        ii2Var2 = ii2Var;
                        strArr3 = strArr;
                        arrayList2 = arrayList;
                        ji2Var3 = ji2Var;
                        size = i3;
                    }
                }
                ji2 ji2Var4 = ji2Var3;
                String[] strArr4 = strArr3;
                ii2 ii2Var3 = ii2Var2;
                if (arrayList3 != null) {
                    for (int i13 = 0; i13 < arrayList3.size(); i13++) {
                        TLRPC.User X12 = ji2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i13)).user_id));
                        if (X12.id != ji2Var4.getUserConfig().e()) {
                            String lowerCase3 = rlc.r(X12).toLowerCase();
                            String S03 = hi6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 < i10) {
                                    String str6 = strArr4[i14];
                                    if (lowerCase3.startsWith(str6) || ps9.s(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || ps9.s(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = rlc.p(X12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(bm.s0(X12.first_name, X12.last_name, str6));
                                        } else {
                                            arrayList5.add(bm.s0("@" + rlc.p(X12), null, "@" + str6));
                                        }
                                        arrayList4.add(X12);
                                        to6Var.k(X12.id, X12);
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                        }
                    }
                }
                bm.f3(new vg7((Object) ii2Var3, (Object) arrayList4, (Object) to6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                nf3 nf3Var = (nf3) obj4;
                cc0 cc0Var = (cc0) obj3;
                String str7 = cc0Var.a;
                qfc qfcVar = (qfc) obj2;
                ab0 ab0Var = (ab0) obj;
                nf3Var.getClass();
                Logger logger = nf3.f;
                try {
                    kfc a = nf3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        qfcVar.d(new IllegalArgumentException(str8));
                    } else {
                        nf3Var.e.f(new ww2(nf3Var, cc0Var, ((hf1) a).a(ab0Var), b3));
                        qfcVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    qfcVar.d(e);
                    return;
                }
            case 13:
                ghb ghbVar = (ghb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.v0((float[]) obj4, (lp3) obj3, ghbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    bg4.e("Dictation: tinyasr: transcription failed", th);
                    bm.f3(new vj3(zArr2, ghbVar, b4));
                    return;
                }
            case 14:
                DictationAsr.Q((String) obj4, (boolean[]) obj3, (ycc) obj2, (lp3) obj);
                return;
            case 15:
                l44 l44Var = (l44) obj4;
                de[] deVarArr = (de[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                akd akdVar2 = (akd) obj;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    v11.u(((o44) l44Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((vy0) akdVar2.a).w0.run();
                    return;
                }
                return;
            case 16:
                i54 i54Var = (i54) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = i54Var.s;
                j54 j54Var = i54Var.x;
                if (j54Var.N == i54Var.b) {
                    j54Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(i54Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i15);
                            if (i54Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                        }
                        if (size2 != arrayList7.size()) {
                            i54Var.f.put(arrayList7, j54Var.O);
                            if (size2 == 0) {
                                i54Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                ig4 ig4Var = (ig4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                ig4Var.getClass();
                ThreadLocal threadLocal = ig4.k;
                long currentTimeMillis = System.currentTimeMillis();
                ig4Var.c();
                boolean z6 = arrayList8.size() > 1;
                if (z6) {
                    threadLocal.set(new HashSet());
                }
                for (int i16 = 0; i16 < arrayList8.size(); i16++) {
                    try {
                        ((ab7) arrayList8.get(i16)).K(false);
                    } catch (Throwable th2) {
                        try {
                            bg4.g(th2, true);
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
                ig4 ig4Var2 = (ig4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                ig4Var2.getClass();
                try {
                    ig4Var2.c();
                    hg4 hg4Var = new hg4();
                    for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                        hg4 f8 = ig4Var2.f(((h71) arrayList9.get(i17)).a, hg4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList10);
                                }
                                ((h71) arrayList9.get(i17)).d = f8.c == 23;
                                arrayList10.add((h71) arrayList9.get(i17));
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
                ((xg4) obj4).s((String) obj3, (String) obj2, (nfb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((om3) obj4).R4(((Integer) obj3).intValue());
                bm.g3(new ri4((ux1) obj2, (e) obj, b5), 200L);
                return;
            case 22:
                ((im1) obj3).O(((g05) obj4).a, (TLRPC.TL_premiumGiftOption) obj2, (String) obj);
                return;
            case 23:
                e eVar = (e) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                u11 u11Var = (u11) obj3;
                de deVar2 = (de) obj;
                if (eVar != null && tL_error2 != null) {
                    m41.b0(eVar).g0(tL_error2, false);
                }
                if ((eVar instanceof gw1) && tL_error2 == null) {
                    ((gw1) eVar).Cc();
                }
                u11Var.c(false);
                deVar2.dismiss();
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
                eb5 eb5Var = (eb5) obj4;
                za5 za5Var = (za5) obj3;
                bi3 bi3Var = (bi3) obj2;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
                c cVar = eb5Var.b;
                String y = cVar.y();
                byte[] E = cVar.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                l85 l85Var = new l85(za5Var, bi3Var, b6);
                if (y == null || bArr == null) {
                    l85Var.a("Wallet is not ready");
                    return;
                } else {
                    cVar.F(true, false, false, new ea5(eb5Var, (Object) l85Var, (TLObject) tonconnectsession, y, bArr, (Object) za5Var, (byte) 1));
                    return;
                }
        }
    }

    public /* synthetic */ kp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
