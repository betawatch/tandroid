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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        nr4 nr4Var = (nr4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        zmc zmcVar = (zmc) this.e;
        int i = -1;
        nr4Var.q2 = -1;
        e eVar = nr4Var.n1;
        nj4.y0(tL_error, eVar, m41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            nr4Var.c2.a(false);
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
        if (nr4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().k3(true, new u71((Object) nr4Var, (Object) zmcVar, i, (byte) 2));
            return;
        }
        if (nr4Var.R1 != null) {
            eVar.getMessagesController().F(nr4Var.P1, true);
        }
        nr4Var.r2 = true;
        nr4Var.dismiss();
        zmcVar.a(Integer.valueOf(i));
    }

    private final void b() {
        c cVar = (c) this.b;
        z85 z85Var = (z85) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        b bVar = (b) this.e;
        z85Var.close();
        c.S("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void c() {
        u85 u85Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            zmc zmcVar = (zmc) cVar.q.remove(wallettransaction);
            if (zmcVar != null) {
                zmcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (u85Var = cVar.o) != null) {
                u85Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        m85 m85Var = (m85) this.c;
        String str = (String) this.d;
        xa5 xa5Var = (xa5) this.e;
        if (bArr == null) {
            m85Var.a(str);
        } else {
            xa5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        fb5 fb5Var = (fb5) this.b;
        z85 z85Var = (z85) this.c;
        bb5 bb5Var = (bb5) this.d;
        m85 m85Var = (m85) this.e;
        try {
            jSONObject = WalletEngine2.signData(z85Var, bb5Var.a, bb5Var.h, bb5Var.g, new JSONObject(bb5Var.k), fb5.n(bb5Var.a.manifest.url), fb5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = fb5.h("sign data", e);
            jSONObject = null;
        }
        bm.f3(new ag7((Object) fb5Var, (Object) bb5Var, (Object) z85Var, (Object) m85Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void f() {
        ((fb5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (g82) this.e);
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
        nza nzaVar;
        float f3;
        nza nzaVar2;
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
                am7 am7Var = (am7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i4 = messages_messages.messages.get(0).id;
                    bb7 bb7Var = (bb7) gw1Var.G6[0].get(i4);
                    am7Var.a.b(new dk7(am7Var, i4, gw1Var.l6, (byte) 4));
                    if (bb7Var != null) {
                        TLRPC.Message message = bb7Var.k;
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
                am7Var.a.b(new sk7(am7Var, gw1Var.c(), gw1Var.l6, gw1Var.D6, (byte) 1));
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
                final nva nvaVar = (nva) obj3;
                int[] iArr = (int[]) obj2;
                aha ahaVar = (aha) obj;
                int i6 = ChatActivityEnterView.U7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(nvaVar, j3f.e(40, 40, 3));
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
                    bm.o3(dialog, eyb.v0(null, eyb.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        bm.l3(dialog, bm.B(eyb.v0(null, eyb.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    float f5 = iArr2[1];
                    float M = bm.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + bm.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    nvaVar.setTranslationX(M2);
                    nvaVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.Q7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / bm.M(40.0f);
                    nvaVar.setPivotX(0.0f);
                    nvaVar.setPivotY(0.0f);
                    nvaVar.setScaleX(0.75f);
                    nvaVar.setScaleY(0.75f);
                    nvaVar.getViewTreeObserver().addOnDrawListener(new ry1(nvaVar, ahaVar));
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
                    pv3 pv3Var = nza.q;
                    if (z2) {
                        nzaVar = null;
                        f2 = 0.5f;
                    } else {
                        nza nzaVar3 = new nza(chatActivityEnterView.q0, pv3Var);
                        f2 = 0.5f;
                        nzaVar3.m = ds1.n(0.5f, 750.0f, f);
                        nzaVar = nzaVar3;
                    }
                    boolean z3 = chatActivityEnterView.Q7;
                    pv3 pv3Var2 = nza.r;
                    if (z3) {
                        f3 = f5;
                        nzaVar2 = null;
                    } else {
                        f3 = f5;
                        nza nzaVar4 = new nza(chatActivityEnterView.q0, pv3Var2);
                        nzaVar4.m = ds1.n(f2, 750.0f, f);
                        nzaVar2 = nzaVar4;
                    }
                    nza nzaVar5 = new nza(chatActivityEnterView.q0, nza.v);
                    nzaVar5.m = ds1.n(0.0f, 750.0f, f);
                    final byte b7 = 0;
                    final float f7 = f3;
                    nzaVar5.a(new qv3() { // from class: kx1
                        @Override // qv3
                        public final void a(nza nzaVar6, boolean z4, float f8, float f9) {
                            byte b8 = b7;
                            float f10 = f7;
                            float f11 = f4;
                            nva nvaVar2 = nvaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b8) {
                                case 0:
                                    int i7 = ChatActivityEnterView.U7;
                                    if (dialog2.isShowing()) {
                                        nvaVar2.setTranslationX(f11);
                                        nvaVar2.setTranslationY(f10);
                                        dha dhaVar = chatActivityEnterView2.q0;
                                        dhaVar.getClass();
                                        dhaVar.a(false, false, 0.0f);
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
                                        nvaVar2.setTranslationX(f11);
                                        nvaVar2.setTranslationY(f10);
                                        dha dhaVar2 = chatActivityEnterView2.q0;
                                        dhaVar2.getClass();
                                        dhaVar2.a(false, false, 0.0f);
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
                    nza nzaVar6 = new nza(nvaVar, nza.o);
                    nzaVar6.b = o4f.a(M2, f4 - bm.M(6.0f), M2);
                    nzaVar6.c = true;
                    nzaVar6.m = ds1.n(f4, 700.0f, 0.75f);
                    nzaVar6.h = f4 - bm.M(6.0f);
                    nza nzaVar7 = new nza(nvaVar, nza.p);
                    nzaVar7.b = o4f.a(f6, f6, bm.M(6.0f) + f7);
                    nzaVar7.c = true;
                    nzaVar7.m = ds1.n(f7, 700.0f, 0.75f);
                    nzaVar7.g = bm.M(6.0f) + f7;
                    nzaVar7.b(new ty1(f7, nvaVar));
                    final byte b8 = 1;
                    nzaVar7.a(new qv3() { // from class: kx1
                        @Override // qv3
                        public final void a(nza nzaVar62, boolean z4, float f8, float f9) {
                            byte b82 = b8;
                            float f10 = f7;
                            float f11 = f4;
                            nva nvaVar2 = nvaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b82) {
                                case 0:
                                    int i7 = ChatActivityEnterView.U7;
                                    if (dialog2.isShowing()) {
                                        nvaVar2.setTranslationX(f11);
                                        nvaVar2.setTranslationY(f10);
                                        dha dhaVar = chatActivityEnterView2.q0;
                                        dhaVar.getClass();
                                        dhaVar.a(false, false, 0.0f);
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
                                        nvaVar2.setTranslationX(f11);
                                        nvaVar2.setTranslationY(f10);
                                        dha dhaVar2 = chatActivityEnterView2.q0;
                                        dhaVar2.getClass();
                                        dhaVar2.a(false, false, 0.0f);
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
                    nza nzaVar8 = new nza(nvaVar, pv3Var);
                    nzaVar8.m = ds1.n(scaleX, 1000.0f, 1.0f);
                    nza nzaVar9 = new nza(nvaVar, pv3Var2);
                    nzaVar9.m = ds1.n(scaleX, 1000.0f, 1.0f);
                    qy1Var.l(nzaVar, nzaVar2, nzaVar5, nzaVar6, nzaVar7, nzaVar8, nzaVar9);
                    return;
                }
                return;
            case 4:
                int i7 = ChatActivityEnterView.U7;
                ((ChatActivityEnterView) obj4).E1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                p15 p15Var = (p15) obj3;
                yxc yxcVar = (yxc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.w6 == p15Var) {
                    chatActivityEnterView2.w6 = null;
                }
                yxcVar.setLanguagePillAlpha(1.0f);
                yxcVar.setLanguageMenuUp(false);
                bm.E2(frameLayout2);
                return;
            case 6:
                v82 v82Var = (v82) obj4;
                Context context = (Context) obj3;
                ayb aybVar = (ayb) obj;
                long j = v82Var.k0;
                final q11 q11Var = new q11(v82Var, (View) obj2, b2);
                vc vcVar = new vc(b5);
                int i8 = eyb.d5;
                if (aybVar != null) {
                    v0 = aybVar.f(i8);
                    v02 = aybVar.f(eyb.b5);
                    aybVar.f(eyb.sj);
                    aybVar.f(eyb.wj);
                    aybVar.f(eyb.y8);
                    aybVar.f(eyb.A8);
                    aybVar.f(eyb.c6);
                    v03 = aybVar.f(eyb.Bi);
                    i = aybVar.f(eyb.xi);
                    aybVar.f(eyb.zi);
                } else {
                    v0 = eyb.v0(null, i8, false);
                    v02 = eyb.v0(null, eyb.b5, false);
                    eyb.v0(null, eyb.sj, false);
                    eyb.v0(null, eyb.wj, false);
                    eyb.v0(null, eyb.y8, false);
                    eyb.v0(null, eyb.A8, false);
                    eyb.v0(null, eyb.c6, false);
                    v03 = eyb.v0(null, eyb.Bi, false);
                    int v04 = eyb.v0(null, eyb.xi, false);
                    eyb.v0(null, eyb.zi, false);
                    i = v04;
                }
                Pattern pattern = dk.a;
                if (context != null) {
                    final int g = (int) mj7.s1(glc.t0).n4.R.g(TimeUnit.SECONDS);
                    final ckd ckdVar = new ckd(context, aybVar);
                    Object obj5 = ckdVar.a;
                    ((vy0) obj5).u0 = false;
                    final py7 py7Var = new py7(context, aybVar);
                    py7Var.setTextColor(v0);
                    py7Var.setTextOffset(bm.M(10.0f));
                    py7Var.setItemCount(5);
                    final fj fjVar = new fj(context, aybVar);
                    fjVar.setWrapSelectorWheel(true);
                    fjVar.setAllItemsCount(24);
                    fjVar.setItemCount(5);
                    fjVar.setTextColor(v0);
                    fjVar.setTextOffset(-bm.M(10.0f));
                    gj gjVar = new gj(context, aybVar);
                    gjVar.setWrapSelectorWheel(true);
                    gjVar.setAllItemsCount(60);
                    gjVar.setItemCount(5);
                    gjVar.setTextColor(v0);
                    gjVar.setTextOffset(-bm.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? uiVar = new ui(context, py7Var, fjVar, gjVar, (byte) 3);
                    uiVar.setOrientation(1);
                    frameLayout3.addView(uiVar, j3f.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), j3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    uiVar.addView(frameLayout4, j3f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(ii6.M0(2131744387, null));
                    textView.setTextColor(v0);
                    zu2.r(textView, 1, 20.0f);
                    frameLayout4.addView(textView, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    uiVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    gzb.X(textView2, eyb.k5, aybVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 3);
                    acVar.setText(ii6.M0(2131744388, null));
                    t9f.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(py7Var, j3f.l(0.5f, 0, sv7.s4));
                    py7Var.setMinValue(0);
                    py7Var.setMaxValue(365);
                    py7Var.setWrapSelectorWheel(false);
                    py7Var.setFormatter(new vg((byte) 1));
                    yg ygVar = new yg(g, py7Var, fjVar, gjVar, textView2);
                    gj gjVar2 = gjVar;
                    py7Var.setOnValueChangedListener(ygVar);
                    fjVar.setMinValue(0);
                    fjVar.setMaxValue(23);
                    int i9 = v02;
                    linearLayout.addView(fjVar, j3f.l(0.2f, 0, sv7.s4));
                    fjVar.setFormatter(new vg((byte) 2));
                    fjVar.setOnValueChangedListener(ygVar);
                    gjVar2.setMinValue(0);
                    gjVar2.setMaxValue(59);
                    gjVar2.setValue(0);
                    gjVar2.setFormatter(new vg((byte) 3));
                    linearLayout.addView(gjVar2, j3f.l(0.3f, 0, sv7.s4));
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
                            py7Var.setValue(timeInMillis);
                        } else {
                            gjVar2 = gjVar2;
                        }
                    }
                    final boolean[] zArr = {true};
                    dk.g(null, null, 0L, g, 3, py7Var, fjVar, gjVar2);
                    dk.e(textView2, py7Var, fjVar, gjVar2);
                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(v03);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(bm.o());
                    acVar.setBackground(wxb.e(i, 24.0f));
                    viewGroup2.addView(acVar, j3f.t(-1, 48, 83, 14, 15, 14, 16));
                    final gj gjVar3 = gjVar2;
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: zg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            py7 py7Var2 = py7Var;
                            fj fjVar2 = fjVar;
                            gj gjVar4 = gjVar3;
                            boolean g2 = dk.g(null, null, 0L, j3, 3, py7Var2, fjVar2, gjVar4);
                            dk.e(textView2, py7Var2, fjVar2, gjVar4);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, py7Var2.getValue());
                            calendar2.set(11, fjVar2.getValue());
                            calendar2.set(12, gjVar4.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            q11Var.H((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((vy0) ckdVar.a).w0.run();
                        }
                    });
                    viewGroup2.addView(textView2, j3f.t(-1, -2, 83, 14, 0, 14, 16));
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
                ((t06) obj).v();
                return;
            case 8:
                ((pc2) obj4).c0((de[]) obj3, (TLRPC.Chat) obj2, (hj5) obj);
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
                String M0 = ii6.M0(R.string.AppName, "AppName");
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.a0(null, null, 2131754343, tlc.r(user));
                alertDialog$Builder.j(ii6.M0(2131747473, "OK"), new ff1((Object) ffVar, (byte) 25));
                alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), null);
                ji2Var2.showDialog(deVar);
                return;
            case 11:
                ii2 ii2Var2 = (ii2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ji2 ji2Var3 = ii2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    bm.f3(new wg7((Object) ii2Var2, (Object) new ArrayList(), (Object) new uo6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = ii6.D0().S0(lowerCase2, true, false);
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
                uo6 uo6Var = new uo6();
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
                                C1 = bb7.C1(((TLRPC.ChannelParticipant) tLObject3).peer);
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
                                lowerCase = tlc.r(X1).toLowerCase();
                                String p = tlc.p(X1);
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
                        String S02 = ii6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i12 = 0;
                        while (true) {
                            if (i12 < i10) {
                                boolean z5 = z4;
                                String str5 = strArr[i12];
                                if (lowerCase.startsWith(str5) || qs9.s(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || qs9.s(" ", str5, S02)))) {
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
                            String lowerCase3 = tlc.r(X12).toLowerCase();
                            String S03 = ii6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i14 = 0;
                            while (true) {
                                if (i14 < i10) {
                                    String str6 = strArr4[i14];
                                    if (lowerCase3.startsWith(str6) || qs9.s(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || qs9.s(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = tlc.p(X12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(bm.s0(X12.first_name, X12.last_name, str6));
                                        } else {
                                            arrayList5.add(bm.s0("@" + tlc.p(X12), null, "@" + str6));
                                        }
                                        arrayList4.add(X12);
                                        uo6Var.k(X12.id, X12);
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                        }
                    }
                }
                bm.f3(new wg7((Object) ii2Var3, (Object) arrayList4, (Object) uo6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                nf3 nf3Var = (nf3) obj4;
                cc0 cc0Var = (cc0) obj3;
                String str7 = cc0Var.a;
                sfc sfcVar = (sfc) obj2;
                ab0 ab0Var = (ab0) obj;
                nf3Var.getClass();
                Logger logger = nf3.f;
                try {
                    mfc a = nf3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        sfcVar.d(new IllegalArgumentException(str8));
                    } else {
                        nf3Var.e.f(new ww2(nf3Var, cc0Var, ((hf1) a).a(ab0Var), b3));
                        sfcVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    sfcVar.d(e);
                    return;
                }
            case 13:
                hhb hhbVar = (hhb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.w0((float[]) obj4, (lp3) obj3, hhbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    cg4.e("Dictation: tinyasr: transcription failed", th);
                    bm.f3(new vj3(zArr2, hhbVar, b4));
                    return;
                }
            case 14:
                DictationAsr.R((String) obj4, (boolean[]) obj3, (adc) obj2, (lp3) obj);
                return;
            case 15:
                m44 m44Var = (m44) obj4;
                de[] deVarArr = (de[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                ckd ckdVar2 = (ckd) obj;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    v11.u(((p44) m44Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((vy0) ckdVar2.a).w0.run();
                    return;
                }
                return;
            case 16:
                j54 j54Var = (j54) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = j54Var.s;
                k54 k54Var = j54Var.x;
                if (k54Var.N == j54Var.b) {
                    k54Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(j54Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i15 = 0; i15 < size3; i15++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i15);
                            if (j54Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                        }
                        if (size2 != arrayList7.size()) {
                            j54Var.f.put(arrayList7, k54Var.O);
                            if (size2 == 0) {
                                j54Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                jg4 jg4Var = (jg4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                jg4Var.getClass();
                ThreadLocal threadLocal = jg4.k;
                long currentTimeMillis = System.currentTimeMillis();
                jg4Var.c();
                boolean z6 = arrayList8.size() > 1;
                if (z6) {
                    threadLocal.set(new HashSet());
                }
                for (int i16 = 0; i16 < arrayList8.size(); i16++) {
                    try {
                        ((bb7) arrayList8.get(i16)).K(false);
                    } catch (Throwable th2) {
                        try {
                            cg4.g(th2, true);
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
                jg4 jg4Var2 = (jg4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                jg4Var2.getClass();
                try {
                    jg4Var2.c();
                    ig4 ig4Var = new ig4();
                    for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                        ig4 f8 = jg4Var2.f(((h71) arrayList9.get(i17)).a, ig4Var);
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
                ((yg4) obj4).s((String) obj3, (String) obj2, (ofb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((om3) obj4).R4(((Integer) obj3).intValue());
                bm.g3(new si4((ux1) obj2, (e) obj, b5), 200L);
                return;
            case 22:
                ((im1) obj3).O(((h05) obj4).a, (TLRPC.TL_premiumGiftOption) obj2, (String) obj);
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
                fb5 fb5Var = (fb5) obj4;
                ab5 ab5Var = (ab5) obj3;
                bi3 bi3Var = (bi3) obj2;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj;
                c cVar = fb5Var.b;
                String y = cVar.y();
                byte[] E = cVar.E();
                byte[] bArr = E != null ? (byte[]) E.clone() : null;
                m85 m85Var = new m85(ab5Var, bi3Var, b6);
                if (y == null || bArr == null) {
                    m85Var.a("Wallet is not ready");
                    return;
                } else {
                    cVar.F(true, false, false, new fa5(fb5Var, (Object) m85Var, (TLObject) tonconnectsession, y, bArr, (Object) ab5Var, (byte) 1));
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
