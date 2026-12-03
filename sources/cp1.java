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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        hq4 hq4Var = (hq4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        pic picVar = (pic) this.e;
        int i = -1;
        hq4Var.q2 = -1;
        e eVar = hq4Var.n1;
        gi4.x0(tL_error, eVar, b41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            hq4Var.c2.a(false);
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
        if (hq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().j3(true, new g71((Object) hq4Var, (Object) picVar, i, (byte) 2));
            return;
        }
        if (hq4Var.R1 != null) {
            eVar.getMessagesController().F(hq4Var.P1, true);
        }
        hq4Var.r2 = true;
        hq4Var.dismiss();
        picVar.a(Integer.valueOf(i));
    }

    private final void b() {
        g65 g65Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            pic picVar = (pic) cVar.q.remove(wallettransaction);
            if (picVar != null) {
                picVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (g65Var = cVar.o) != null) {
                g65Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void c() {
        byte[] bArr = (byte[]) this.b;
        t65 t65Var = (t65) this.c;
        String str = (String) this.d;
        j85 j85Var = (j85) this.e;
        if (bArr == null) {
            t65Var.a(str);
        } else {
            j85Var.a(bArr);
        }
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        r85 r85Var = (r85) this.b;
        l65 l65Var = (l65) this.c;
        n85 n85Var = (n85) this.d;
        t65 t65Var = (t65) this.e;
        try {
            jSONObject = WalletEngine2.signData(l65Var, n85Var.a, n85Var.h, n85Var.g, new JSONObject(n85Var.k), r85.n(n85Var.a.manifest.url), r85Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = r85.h("sign data", e);
            jSONObject = null;
        }
        ol.d3(new bd7((Object) r85Var, (Object) n85Var, (Object) l65Var, (Object) t65Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void e() {
        ((r85) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (a82) this.e);
    }

    private final void f() {
        r85 r85Var = (r85) this.b;
        m85 m85Var = (m85) this.c;
        wl3 wl3Var = (wl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = r85Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        byte[] bArr = E == null ? null : (byte[]) E.clone();
        t65 t65Var = new t65(m85Var, wl3Var, (byte) 2);
        if (y == null || bArr == null) {
            t65Var.a("Wallet is not ready");
        } else {
            cVar.F(true, false, false, new r75(r85Var, (Object) t65Var, (TLObject) tonconnectsession, y, bArr, (Object) m85Var, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, hi] */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r5v17, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // java.lang.Runnable
    public final void run() {
        float f;
        float f2;
        mva mvaVar;
        float f3;
        mva mvaVar2;
        int w0;
        int w02;
        int i;
        int i2;
        ViewGroup viewGroup;
        TextView textView;
        String[] strArr;
        qh2 qh2Var;
        rh2 rh2Var;
        ArrayList arrayList;
        int i3;
        long B1;
        int i4;
        ArrayList arrayList2;
        String lowerCase;
        boolean z;
        String K;
        String str;
        String str2;
        String str3;
        ?? r4;
        CountDownLatch countDownLatch;
        int i5;
        byte b = this.a;
        byte b2 = 26;
        byte b3 = 4;
        byte b4 = 13;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj4;
                oj7 oj7Var = (oj7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i6 = messages_messages.messages.get(0).id;
                    s87 s87Var = (s87) bw1Var.G6[0].get(i6);
                    oj7Var.a.c(new lh7(oj7Var, i6, bw1Var.l6, (byte) 4));
                    if (s87Var != null) {
                        TLRPC.Message message = s87Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    bw1Var.k(i6, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    bw1Var.D6 = messages_messages.count;
                } else {
                    bw1Var.D6 = 0;
                }
                oj7Var.a.c(new ei7(oj7Var, bw1Var.c(), bw1Var.l6, bw1Var.D6, (byte) 1));
                int i7 = bw1Var.D6;
                if (i7 == 0) {
                    bw1Var.E6 = true;
                    bw1Var.mc(false);
                    return;
                } else {
                    bw1Var.y1.c(2, i7, true);
                    bw1Var.W9();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                d63 d63Var = (d63) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0(d63Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(j63.f);
                ofFloat.start();
                return;
            case 2:
                ((bw1) obj4).y9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final lra lraVar = (lra) obj3;
                int[] iArr = (int[]) obj2;
                lda ldaVar = (lda) obj;
                int i8 = ChatActivityEnterView.Y7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(lraVar, sye.e(40, 40, 3));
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
                    ol.m3(dialog, wtb.w0(null, wtb.s8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        ol.j3(dialog, ol.B(wtb.w0(null, wtb.a7, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    float f5 = iArr2[1];
                    float M = ol.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + ol.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    lraVar.setTranslationX(M2);
                    lraVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.U7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / ol.M(40.0f);
                    lraVar.setPivotX(0.0f);
                    lraVar.setPivotY(0.0f);
                    lraVar.setScaleX(0.75f);
                    lraVar.setScaleY(0.75f);
                    lraVar.getViewTreeObserver().addOnDrawListener(new ly1(lraVar, ldaVar));
                    dialog.show();
                    if (chatActivityEnterView.U7) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.q0.setAlpha(f);
                    ky1 ky1Var = chatActivityEnterView.r0;
                    boolean z2 = chatActivityEnterView.U7;
                    qu3 qu3Var = mva.q;
                    if (z2) {
                        mvaVar = null;
                        f2 = 0.5f;
                    } else {
                        mva mvaVar3 = new mva(chatActivityEnterView.q0, qu3Var);
                        f2 = 0.5f;
                        mvaVar3.m = cq1.j(0.5f, 750.0f, f);
                        mvaVar = mvaVar3;
                    }
                    boolean z3 = chatActivityEnterView.U7;
                    qu3 qu3Var2 = mva.r;
                    if (z3) {
                        f3 = f5;
                        mvaVar2 = null;
                    } else {
                        f3 = f5;
                        mva mvaVar4 = new mva(chatActivityEnterView.q0, qu3Var2);
                        mvaVar4.m = cq1.j(f2, 750.0f, f);
                        mvaVar2 = mvaVar4;
                    }
                    mva mvaVar5 = new mva(chatActivityEnterView.q0, mva.v);
                    mvaVar5.m = cq1.j(0.0f, 750.0f, f);
                    final byte b5 = 0;
                    final float f7 = f3;
                    mvaVar5.a(new ru3() { // from class: ex1
                        @Override // ru3
                        public final void a(mva mvaVar6, boolean z4, float f8, float f9) {
                            byte b6 = b5;
                            float f10 = f7;
                            float f11 = f4;
                            lra lraVar2 = lraVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b6) {
                                case 0:
                                    int i9 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        lraVar2.setTranslationX(f11);
                                        lraVar2.setTranslationY(f10);
                                        oda odaVar = chatActivityEnterView2.q0;
                                        odaVar.getClass();
                                        odaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i10 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        lraVar2.setTranslationX(f11);
                                        lraVar2.setTranslationY(f10);
                                        oda odaVar2 = chatActivityEnterView2.q0;
                                        odaVar2.getClass();
                                        odaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    mva mvaVar6 = new mva(lraVar, mva.o);
                    mvaVar6.b = yze.a(M2, f4 - ol.M(6.0f), M2);
                    mvaVar6.c = true;
                    mvaVar6.m = cq1.j(f4, 700.0f, 0.75f);
                    mvaVar6.h = f4 - ol.M(6.0f);
                    mva mvaVar7 = new mva(lraVar, mva.p);
                    mvaVar7.b = yze.a(f6, f6, ol.M(6.0f) + f7);
                    mvaVar7.c = true;
                    mvaVar7.m = cq1.j(f7, 700.0f, 0.75f);
                    mvaVar7.g = ol.M(6.0f) + f7;
                    mvaVar7.b(new ny1(f7, lraVar));
                    final byte b6 = 1;
                    mvaVar7.a(new ru3() { // from class: ex1
                        @Override // ru3
                        public final void a(mva mvaVar62, boolean z4, float f8, float f9) {
                            byte b62 = b6;
                            float f10 = f7;
                            float f11 = f4;
                            lra lraVar2 = lraVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b62) {
                                case 0:
                                    int i9 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        lraVar2.setTranslationX(f11);
                                        lraVar2.setTranslationY(f10);
                                        oda odaVar = chatActivityEnterView2.q0;
                                        odaVar.getClass();
                                        odaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i10 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        lraVar2.setTranslationX(f11);
                                        lraVar2.setTranslationY(f10);
                                        oda odaVar2 = chatActivityEnterView2.q0;
                                        odaVar2.getClass();
                                        odaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new my1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    mva mvaVar8 = new mva(lraVar, qu3Var);
                    mvaVar8.m = cq1.j(scaleX, 1000.0f, 1.0f);
                    mva mvaVar9 = new mva(lraVar, qu3Var2);
                    mvaVar9.m = cq1.j(scaleX, 1000.0f, 1.0f);
                    ky1Var.l(mvaVar, mvaVar2, mvaVar5, mvaVar6, mvaVar7, mvaVar8, mvaVar9);
                    return;
                }
                return;
            case 4:
                int i9 = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj4).F1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                hz4 hz4Var = (hz4) obj3;
                ntc ntcVar = (ntc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.y6 == hz4Var) {
                    chatActivityEnterView2.y6 = null;
                }
                ntcVar.setLanguagePillAlpha(1.0f);
                ntcVar.setLanguageMenuUp(false);
                ol.C2(frameLayout2);
                return;
            case 6:
                o82 o82Var = (o82) obj4;
                Context context = (Context) obj3;
                rtb rtbVar = (rtb) obj;
                long j = o82Var.k0;
                final f11 f11Var = new f11((Object) o82Var, obj2, (byte) 28);
                rc rcVar = new rc((byte) 10);
                int i10 = wtb.j5;
                if (rtbVar != null) {
                    w0 = rtbVar.g(i10);
                    w02 = rtbVar.g(wtb.h5);
                    rtbVar.g(wtb.Aj);
                    rtbVar.g(wtb.Ej);
                    rtbVar.g(wtb.E8);
                    rtbVar.g(wtb.G8);
                    rtbVar.g(wtb.i6);
                    i = rtbVar.g(wtb.Ji);
                    i2 = rtbVar.g(wtb.Fi);
                    rtbVar.g(wtb.Hi);
                } else {
                    w0 = wtb.w0(null, i10, false);
                    w02 = wtb.w0(null, wtb.h5, false);
                    wtb.w0(null, wtb.Aj, false);
                    wtb.w0(null, wtb.Ej, false);
                    wtb.w0(null, wtb.E8, false);
                    wtb.w0(null, wtb.G8, false);
                    wtb.w0(null, wtb.i6, false);
                    int w03 = wtb.w0(null, wtb.Ji, false);
                    int w04 = wtb.w0(null, wtb.Fi, false);
                    wtb.w0(null, wtb.Hi, false);
                    i = w03;
                    i2 = w04;
                }
                Pattern pattern = qj.a;
                if (context != null) {
                    final int g = (int) yg7.s1(xgc.t0).l4.Q.g(TimeUnit.SECONDS);
                    final rfd rfdVar = new rfd(context, rtbVar);
                    ((ky0) rfdVar.a).u0 = false;
                    final ev7 ev7Var = new ev7(context, rtbVar);
                    ev7Var.setTextColor(w0);
                    ev7Var.setTextOffset(ol.M(10.0f));
                    ev7Var.setItemCount(5);
                    final si siVar = new si(context, rtbVar);
                    siVar.setWrapSelectorWheel(true);
                    siVar.setAllItemsCount(24);
                    siVar.setItemCount(5);
                    siVar.setTextColor(w0);
                    siVar.setTextOffset(-ol.M(10.0f));
                    final ti tiVar = new ti(context, rtbVar);
                    tiVar.setWrapSelectorWheel(true);
                    tiVar.setAllItemsCount(60);
                    tiVar.setItemCount(5);
                    tiVar.setTextColor(w0);
                    tiVar.setTextOffset(-ol.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? hiVar = new hi(context, ev7Var, siVar, tiVar, (byte) 3);
                    hiVar.setOrientation(1);
                    frameLayout3.addView(hiVar, sye.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    hiVar.addView(frameLayout4, sye.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(context);
                    textView2.setText(of6.M0(2131744470, null));
                    textView2.setTextColor(w0);
                    wt2.t(textView2, 1, 20.0f);
                    frameLayout4.addView(textView2, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    hiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 12.0f);
                    uub.X(textView3, wtb.q5, rtbVar);
                    textView3.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    xb xbVar = new xb(context, (byte) 3);
                    xbVar.setText(of6.M0(2131744471, null));
                    d5f.b(xbVar, 0.02f, 1.2f);
                    linearLayout.addView(ev7Var, sye.l(0.5f, 0, ds7.s4));
                    ev7Var.setMinValue(0);
                    ev7Var.setMaxValue(365);
                    ev7Var.setWrapSelectorWheel(false);
                    ev7Var.setFormatter(new ig((byte) 1));
                    lg lgVar = new lg(g, ev7Var, siVar, tiVar, textView3);
                    ev7Var.setOnValueChangedListener(lgVar);
                    siVar.setMinValue(0);
                    siVar.setMaxValue(23);
                    int i11 = w02;
                    linearLayout.addView(siVar, sye.l(0.2f, 0, ds7.s4));
                    siVar.setFormatter(new ig((byte) 2));
                    siVar.setOnValueChangedListener(lgVar);
                    tiVar.setMinValue(0);
                    tiVar.setMaxValue(59);
                    tiVar.setValue(0);
                    tiVar.setFormatter(new ig((byte) 3));
                    linearLayout.addView(tiVar, sye.l(0.3f, 0, ds7.s4));
                    tiVar.setOnValueChangedListener(lgVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = hiVar;
                        textView = textView3;
                    } else {
                        long j2 = 1000 * j;
                        viewGroup = hiVar;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        textView = textView3;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            tiVar.setValue(calendar.get(12));
                            siVar.setValue(calendar.get(11));
                            ev7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    qj.g(null, null, 0L, g, 3, ev7Var, siVar, tiVar);
                    final TextView textView4 = textView;
                    qj.e(textView4, ev7Var, siVar, tiVar);
                    xbVar.setPadding(ol.M(34.0f), 0, ol.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(i);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(ol.o());
                    xbVar.setBackground(ntb.e(i2, 24.0f));
                    viewGroup.addView(xbVar, sye.t(-1, 48, 83, 14, 15, 14, 16));
                    xbVar.setOnClickListener(new View.OnClickListener() { // from class: mg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            ev7 ev7Var2 = ev7Var;
                            si siVar2 = siVar;
                            ti tiVar2 = tiVar;
                            boolean g2 = qj.g(null, null, 0L, j3, 3, ev7Var2, siVar2, tiVar2);
                            qj.e(textView4, ev7Var2, siVar2, tiVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, ev7Var2.getValue());
                            calendar2.set(11, siVar2.getValue());
                            calendar2.set(12, tiVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            f11Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((ky0) rfdVar.a).w0.run();
                        }
                    });
                    viewGroup.addView(textView4, sye.t(-1, -2, 83, 14, 0, 14, 16));
                    ky0 ky0Var = (ky0) rfdVar.a;
                    ky0Var.N = frameLayout3;
                    ky0Var.show();
                    ky0Var.setOnDismissListener(new h5(rcVar, zArr, (byte) 3));
                    ky0Var.o0(i11);
                    ky0Var.H(i11);
                    return;
                }
                return;
            case 7:
                ((j92) obj4).K.f5((jl0) obj3, (TL_iv.PageBlock) obj2);
                ((by5) obj).v();
                return;
            case 8:
                ((cc2) obj4).b0((pd[]) obj3, (TLRPC.Chat) obj2, (rg5) obj);
                return;
            case 9:
                gf2 gf2Var = (gf2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                gf2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    gf2Var.f0(twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                rh2 rh2Var2 = (rh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                se seVar = (se) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    seVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rh2Var2.getParentActivity());
                String M0 = of6.M0(R.string.AppName, "AppName");
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = of6.a0(null, null, 2131754343, lhc.r(user));
                alertDialog$Builder.j(of6.M0(2131747545, "OK"), new re1(seVar, b2));
                alertDialog$Builder.g(of6.M0(2131752562, "Cancel"), null);
                rh2Var2.showDialog(pdVar);
                return;
            case 11:
                qh2 qh2Var2 = (qh2) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                rh2 rh2Var3 = qh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    ol.d3(new oe7((Object) qh2Var2, (Object) new ArrayList(), (Object) new zl6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = of6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i12 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i12];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList5 = new ArrayList();
                String[] strArr3 = strArr2;
                zl6 zl6Var = new zl6();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLObject tLObject3 = (TLObject) arrayList3.get(i13);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            qh2Var = qh2Var2;
                            B1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            qh2Var = qh2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                B1 = s87.B1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                rh2Var = rh2Var3;
                                arrayList = arrayList3;
                                i3 = size;
                                i4 = i13;
                                i13 = i4 + 1;
                                qh2Var2 = qh2Var;
                                strArr3 = strArr;
                                size = i3;
                                rh2Var3 = rh2Var;
                                arrayList3 = arrayList;
                            }
                        }
                        if (B1 > 0) {
                            TLRPC.User X1 = rh2Var3.getMessagesController().X1(Long.valueOf(B1));
                            arrayList2 = arrayList3;
                            i3 = size;
                            if (X1.id == rh2Var3.getUserConfig().e()) {
                                rh2Var = rh2Var3;
                                arrayList = arrayList2;
                                i4 = i13;
                                i13 = i4 + 1;
                                qh2Var2 = qh2Var;
                                strArr3 = strArr;
                                size = i3;
                                rh2Var3 = rh2Var;
                                arrayList3 = arrayList;
                            } else {
                                lowerCase = lhc.r(X1).toLowerCase();
                                String p = lhc.p(X1);
                                String str4 = X1.first_name;
                                rh2Var = rh2Var3;
                                str2 = X1.last_name;
                                str = str4;
                                K = p;
                                z = false;
                            }
                        } else {
                            arrayList2 = arrayList3;
                            i3 = size;
                            TLRPC.Chat M02 = rh2Var3.getMessagesController().M0(Long.valueOf(-B1));
                            lowerCase = M02.title.toLowerCase();
                            z = false;
                            K = ne2.K(M02, false);
                            str = M02.title;
                            rh2Var = rh2Var3;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i4 = i13;
                        String S02 = of6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i14 = 0;
                        while (true) {
                            if (i14 < i12) {
                                boolean z5 = z4;
                                String str5 = strArr[i14];
                                if (lowerCase.startsWith(str5) || cn9.t(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || cn9.t(" ", str5, S02)))) {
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
                                        arrayList6.add(ol.s0(str, str2, str5));
                                    } else {
                                        arrayList6.add(ol.s0(z00.i("@", K), null, "@" + str5));
                                    }
                                    arrayList7.add(tLObject3);
                                } else {
                                    i14++;
                                    z4 = r4;
                                    lowerCase = str3;
                                }
                            }
                        }
                        i13 = i4 + 1;
                        qh2Var2 = qh2Var;
                        strArr3 = strArr;
                        size = i3;
                        rh2Var3 = rh2Var;
                        arrayList3 = arrayList;
                    }
                }
                rh2 rh2Var4 = rh2Var3;
                String[] strArr4 = strArr3;
                qh2 qh2Var3 = qh2Var2;
                if (arrayList4 != null) {
                    for (int i15 = 0; i15 < arrayList4.size(); i15++) {
                        TLRPC.User X12 = rh2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i15)).user_id));
                        if (X12.id != rh2Var4.getUserConfig().e()) {
                            String lowerCase3 = lhc.r(X12).toLowerCase();
                            String S03 = of6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i16 = 0;
                            while (true) {
                                if (i16 < i12) {
                                    String str6 = strArr4[i16];
                                    if (lowerCase3.startsWith(str6) || cn9.t(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || cn9.t(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = lhc.p(X12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList6.add(ol.s0(X12.first_name, X12.last_name, str6));
                                        } else {
                                            arrayList6.add(ol.s0("@" + lhc.p(X12), null, "@" + str6));
                                        }
                                        arrayList5.add(X12);
                                        zl6Var.k(X12.id, X12);
                                    } else {
                                        i16++;
                                    }
                                }
                            }
                        }
                    }
                }
                ol.d3(new oe7((Object) qh2Var3, (Object) arrayList5, (Object) zl6Var, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                return;
            case 12:
                qe3 qe3Var = (qe3) obj4;
                qb0 qb0Var = (qb0) obj3;
                String str7 = qb0Var.a;
                gbc gbcVar = (gbc) obj2;
                oa0 oa0Var = (oa0) obj;
                qe3Var.getClass();
                Logger logger = qe3.f;
                try {
                    bbc a = qe3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        gbcVar.d(new IllegalArgumentException(str8));
                    } else {
                        qe3Var.e.f(new bw2(qe3Var, qb0Var, ((te1) a).a(oa0Var), b3));
                        gbcVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    gbcVar.d(e);
                    return;
                }
            case 13:
                ddb ddbVar = (ddb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.m0((float[]) obj4, (no3) obj3, ddbVar, zArr2);
                    return;
                } catch (Throwable th) {
                    ue4.e("Dictation: tinyasr: transcription failed", th);
                    ol.d3(new ui3(zArr2, ddbVar, b4));
                    return;
                }
            case 14:
                DictationAsr.K((String) obj4, (boolean[]) obj3, (p8c) obj2, (no3) obj);
                return;
            case 15:
                o34 o34Var = (o34) obj4;
                pd[] pdVarArr = (pd[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                rfd rfdVar2 = (rfd) obj;
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                pdVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    k11.u(((r34) o34Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((ky0) rfdVar2.a).w0.run();
                    return;
                }
                return;
            case 16:
                l44 l44Var = (l44) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList8 = l44Var.s;
                m44 m44Var = l44Var.x;
                if (m44Var.N == l44Var.b) {
                    m44Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(l44Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList8.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i17 = 0; i17 < size3; i17++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i17);
                            if (l44Var.w.indexOfKey(document.id) < 0) {
                                arrayList8.add(document);
                            }
                        }
                        if (size2 != arrayList8.size()) {
                            l44Var.f.put(arrayList8, m44Var.O);
                            if (size2 == 0) {
                                l44Var.h.add(arrayList8);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                af4 af4Var = (af4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                af4Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                af4Var.c();
                for (int i18 = 0; i18 < arrayList9.size(); i18++) {
                    try {
                        ((s87) arrayList9.get(i18)).K(false);
                    } finally {
                        try {
                            ue4.g(th, true);
                            return;
                        } finally {
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                return;
            case 18:
                af4 af4Var2 = (af4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                af4Var2.getClass();
                try {
                    af4Var2.c();
                    ze4 ze4Var = new ze4();
                    for (int i19 = 0; i19 < arrayList10.size(); i19++) {
                        ze4 e2 = af4Var2.e(((t61) arrayList10.get(i19)).a, ze4Var);
                        if (e2 != null) {
                            long j3 = e2.a;
                            if (j3 != 0) {
                                ArrayList arrayList11 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList11 == null) {
                                    arrayList11 = new ArrayList();
                                    longSparseArray.put(e2.a, arrayList11);
                                }
                                ((t61) arrayList10.get(i19)).d = e2.c == 23;
                                arrayList11.add((t61) arrayList10.get(i19));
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
                ((pf4) obj4).s((String) obj3, (String) obj2, (ibb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((rl3) obj4).Q4(((Integer) obj3).intValue());
                ol.e3(new ii4((ty1) obj2, (e) obj, (byte) 9), 200L);
                return;
            case 22:
                e eVar = (e) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                j11 j11Var = (j11) obj3;
                pd pdVar2 = (pd) obj;
                if (eVar != null && tL_error2 != null) {
                    b41.b0(eVar).g0(tL_error2, false);
                }
                if ((eVar instanceof bw1) && tL_error2 == null) {
                    ((bw1) eVar).Dc();
                }
                j11Var.c(false);
                pdVar2.dismiss();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((l65) obj3).close();
                c.S("disable backup: fail!");
                wallettransaction.pending = false;
                wallettransaction.failed = true;
                bVar.l();
                bVar.j();
                bVar.h();
                ((c) obj4).d0();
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
                e95 e95Var = (e95) obj4;
                a61 a61Var = (a61) obj3;
                int[] iArr3 = (int[]) obj2;
                a61 a61Var2 = (a61) obj;
                boolean a2 = e95Var.a();
                a61Var.setText(of6.M0(iArr3[0] == 2 ? 2131742548 : 2131742805, null));
                a61Var.setEnabled((a2 || e95Var.d || ((i5 = iArr3[0]) != 1 && i5 != 2)) ? false : true);
                a61Var2.setEnabled((a2 || e95Var.d) ? false : true);
                return;
        }
    }

    public /* synthetic */ cp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
