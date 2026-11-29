// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        so4 so4Var = (so4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        rfc rfcVar = (rfc) this.e;
        int i = -1;
        so4Var.u2 = -1;
        e eVar = so4Var.r1;
        rg4.x0(tL_error, eVar, d41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            so4Var.g2.a(false);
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
        if (so4Var.U1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().l3(true, new i71((Object) so4Var, (Object) rfcVar, i, (byte) 2));
            return;
        }
        if (so4Var.V1 != null) {
            eVar.getMessagesController().F(so4Var.T1, true);
        }
        so4Var.v2 = true;
        so4Var.dismiss();
        rfcVar.a(Integer.valueOf(i));
    }

    private final void b() {
        q45 q45Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            rfc rfcVar = (rfc) cVar.q.remove(wallettransaction);
            if (rfcVar != null) {
                rfcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (q45Var = cVar.o) != null) {
                q45Var.h(wallettransaction);
            }
            bVar.k();
            bVar.i();
            bVar.g();
            cVar.a0();
        }
    }

    private final void c() {
        byte[] bArr = (byte[]) this.b;
        i45 i45Var = (i45) this.c;
        String str = (String) this.d;
        k65 k65Var = (k65) this.e;
        if (bArr == null) {
            i45Var.a(str);
        } else {
            k65Var.a(bArr);
        }
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        s65 s65Var = (s65) this.b;
        v45 v45Var = (v45) this.c;
        o65 o65Var = (o65) this.d;
        i45 i45Var = (i45) this.e;
        try {
            jSONObject = WalletEngine2.signData(v45Var, o65Var.a, o65Var.h, o65Var.g, new JSONObject(o65Var.k), s65.n(o65Var.a.manifest.url), s65Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = s65.h("sign data", e);
            jSONObject = null;
        }
        hm.c3(new cb7((Object) s65Var, (Object) o65Var, (Object) v45Var, (Object) i45Var, (Object) jSONObject, (Object) h, (byte) 13));
    }

    private final void e() {
        ((s65) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (p72) this.e);
    }

    private final void f() {
        s65 s65Var = (s65) this.b;
        n65 n65Var = (n65) this.c;
        gl3 gl3Var = (gl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = s65Var.b;
        String x = cVar.x();
        byte[] D = cVar.D();
        byte[] bArr = D == null ? null : (byte[]) D.clone();
        i45 i45Var = new i45(n65Var, gl3Var, (byte) 2);
        if (x == null || bArr == null) {
            i45Var.a("Wallet is not ready");
        } else {
            cVar.E(true, false, false, new s55(s65Var, (Object) i45Var, (TLObject) tonconnectsession, x, bArr, (Object) n65Var, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v18, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r26v1, types: [aj, android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    @Override // java.lang.Runnable
    public final void run() {
        float f;
        char c;
        float f2;
        qsa qsaVar;
        Dialog dialog;
        qsa qsaVar2;
        int w0;
        int w02;
        int i;
        int i2;
        ViewGroup viewGroup;
        String[] strArr;
        gh2 gh2Var;
        hh2 hh2Var;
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
        byte b2 = 28;
        byte b3 = 4;
        byte b4 = 11;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj4;
                nh7 nh7Var = (nh7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i6 = messages_messages.messages.get(0).id;
                    s67 s67Var = (s67) zv1Var.G6[0].get(i6);
                    nh7Var.a.c(new mf7(nh7Var, i6, zv1Var.l6, (byte) 4));
                    if (s67Var != null) {
                        TLRPC.Message message = s67Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    zv1Var.J(i6, 0, 0, 0, false, true);
                    return;
                }
                if (messages_messages != null) {
                    zv1Var.D6 = messages_messages.count;
                } else {
                    zv1Var.D6 = 0;
                }
                nh7Var.a.c(new eg7(nh7Var, zv1Var.c(), zv1Var.l6, zv1Var.D6, (byte) 1));
                int i7 = zv1Var.D6;
                if (i7 == 0) {
                    zv1Var.E6 = true;
                    zv1Var.nc(false);
                    return;
                } else {
                    zv1Var.y1.c(2, i7, true);
                    zv1Var.X9();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                l53 l53Var = (l53) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0(l53Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(r53.f);
                ofFloat.start();
                return;
            case 2:
                ((zv1) obj4).z9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final qoa qoaVar = (qoa) obj3;
                int[] iArr = (int[]) obj2;
                taa taaVar = (taa) obj;
                int i8 = ChatActivityEnterView.f8;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    Dialog dialog2 = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(qoaVar, dve.e(40, 40, 3));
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
                    hm.l3(dialog2, brb.w0(null, brb.s8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        hm.i3(dialog2, hm.B(brb.w0(null, brb.a7, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f3 = iArr2[0];
                    final float f4 = iArr2[1];
                    float L = hm.L(5.0f);
                    float L2 = iArr[0] + chatActivityEnterView.t0 + L + hm.L(4.0f) + 0.0f;
                    float f5 = iArr[1] + chatActivityEnterView.u0 + L + 0.0f;
                    qoaVar.setTranslationX(L2);
                    qoaVar.setTranslationY(f5);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.b8 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / hm.L(40.0f);
                    qoaVar.setPivotX(0.0f);
                    qoaVar.setPivotY(0.0f);
                    qoaVar.setScaleX(0.75f);
                    qoaVar.setScaleY(0.75f);
                    qoaVar.getViewTreeObserver().addOnDrawListener(new ky1(qoaVar, taaVar));
                    dialog2.show();
                    if (chatActivityEnterView.b8) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.q0.setAlpha(f);
                    jy1 jy1Var = chatActivityEnterView.r0;
                    boolean z2 = chatActivityEnterView.b8;
                    xt3 xt3Var = qsa.q;
                    if (z2) {
                        c = 4;
                        f2 = 0.5f;
                        qsaVar = null;
                    } else {
                        c = 4;
                        qsa qsaVar3 = new qsa(chatActivityEnterView.q0, xt3Var);
                        f2 = 0.5f;
                        qsaVar3.m = bq1.j(0.5f, 750.0f, f);
                        qsaVar = qsaVar3;
                    }
                    boolean z3 = chatActivityEnterView.b8;
                    xt3 xt3Var2 = qsa.r;
                    if (z3) {
                        dialog = dialog2;
                        qsaVar2 = null;
                    } else {
                        dialog = dialog2;
                        qsa qsaVar4 = new qsa(chatActivityEnterView.q0, xt3Var2);
                        qsaVar4.m = bq1.j(f2, 750.0f, f);
                        qsaVar2 = qsaVar4;
                    }
                    qsa qsaVar5 = new qsa(chatActivityEnterView.q0, qsa.v);
                    qsaVar5.m = bq1.j(0.0f, 750.0f, f);
                    final byte b5 = 0;
                    final Dialog dialog3 = dialog;
                    qsaVar5.a(new yt3() { // from class: fx1
                        @Override // yt3
                        public final void a(qsa qsaVar6, boolean z4, float f6, float f7) {
                            byte b6 = b5;
                            float f8 = f4;
                            float f9 = f3;
                            qoa qoaVar2 = qoaVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b6) {
                                case 0:
                                    int i9 = ChatActivityEnterView.f8;
                                    if (dialog4.isShowing()) {
                                        qoaVar2.setTranslationX(f9);
                                        qoaVar2.setTranslationY(f8);
                                        vaa vaaVar = chatActivityEnterView2.q0;
                                        vaaVar.getClass();
                                        vaaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.b8) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ly1(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i10 = ChatActivityEnterView.f8;
                                    if (dialog4.isShowing()) {
                                        qoaVar2.setTranslationX(f9);
                                        qoaVar2.setTranslationY(f8);
                                        vaa vaaVar2 = chatActivityEnterView2.q0;
                                        vaaVar2.getClass();
                                        vaaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.b8) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ly1(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    qsa qsaVar6 = new qsa(qoaVar, qsa.o);
                    qsaVar6.b = owe.a(L2, f3 - hm.L(6.0f), L2);
                    qsaVar6.c = true;
                    qsaVar6.m = bq1.j(f3, 700.0f, 0.75f);
                    qsaVar6.h = f3 - hm.L(6.0f);
                    qsa qsaVar7 = new qsa(qoaVar, qsa.p);
                    qsaVar7.b = owe.a(f5, f5, hm.L(6.0f) + f4);
                    qsaVar7.c = true;
                    qsaVar7.m = bq1.j(f4, 700.0f, 0.75f);
                    qsaVar7.g = hm.L(6.0f) + f4;
                    qsaVar7.b(new my1(f4, qoaVar));
                    final byte b6 = 1;
                    qsaVar7.a(new yt3() { // from class: fx1
                        @Override // yt3
                        public final void a(qsa qsaVar62, boolean z4, float f6, float f7) {
                            byte b62 = b6;
                            float f8 = f4;
                            float f9 = f3;
                            qoa qoaVar2 = qoaVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b62) {
                                case 0:
                                    int i9 = ChatActivityEnterView.f8;
                                    if (dialog4.isShowing()) {
                                        qoaVar2.setTranslationX(f9);
                                        qoaVar2.setTranslationY(f8);
                                        vaa vaaVar = chatActivityEnterView2.q0;
                                        vaaVar.getClass();
                                        vaaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.b8) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ly1(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i10 = ChatActivityEnterView.f8;
                                    if (dialog4.isShowing()) {
                                        qoaVar2.setTranslationX(f9);
                                        qoaVar2.setTranslationY(f8);
                                        vaa vaaVar2 = chatActivityEnterView2.q0;
                                        vaaVar2.getClass();
                                        vaaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.b8) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ly1(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    qsa qsaVar8 = new qsa(qoaVar, xt3Var);
                    qsaVar8.m = bq1.j(scaleX, 1000.0f, 1.0f);
                    qsa qsaVar9 = new qsa(qoaVar, xt3Var2);
                    qsaVar9.m = bq1.j(scaleX, 1000.0f, 1.0f);
                    qsa[] qsaVarArr = new qsa[7];
                    qsaVarArr[0] = qsaVar;
                    qsaVarArr[1] = qsaVar2;
                    qsaVarArr[2] = qsaVar5;
                    qsaVarArr[3] = qsaVar6;
                    qsaVarArr[c] = qsaVar7;
                    qsaVarArr[5] = qsaVar8;
                    qsaVarArr[6] = qsaVar9;
                    jy1Var.l(qsaVarArr);
                    return;
                }
                return;
            case 4:
                int i9 = ChatActivityEnterView.f8;
                ((ChatActivityEnterView) obj4).H1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                rx4 rx4Var = (rx4) obj3;
                oqc oqcVar = (oqc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.x6 == rx4Var) {
                    chatActivityEnterView2.x6 = null;
                }
                oqcVar.setLanguagePillAlpha(1.0f);
                oqcVar.setLanguageMenuUp(false);
                hm.B2(frameLayout2);
                return;
            case 6:
                d82 d82Var = (d82) obj4;
                Context context = (Context) obj3;
                wqb wqbVar = (wqb) obj;
                long j = d82Var.W;
                final h11 h11Var = new h11(d82Var, (View) obj2, b2);
                kd kdVar = new kd((byte) 10);
                int i10 = brb.j5;
                if (wqbVar != null) {
                    w0 = wqbVar.f(i10);
                    w02 = wqbVar.f(brb.h5);
                    wqbVar.f(brb.Aj);
                    wqbVar.f(brb.Ej);
                    wqbVar.f(brb.E8);
                    wqbVar.f(brb.G8);
                    wqbVar.f(brb.i6);
                    i = wqbVar.f(brb.Ji);
                    i2 = wqbVar.f(brb.Fi);
                    wqbVar.f(brb.Hi);
                } else {
                    w0 = brb.w0(null, i10, false);
                    w02 = brb.w0(null, brb.h5, false);
                    brb.w0(null, brb.Aj, false);
                    brb.w0(null, brb.Ej, false);
                    brb.w0(null, brb.E8, false);
                    brb.w0(null, brb.G8, false);
                    brb.w0(null, brb.i6, false);
                    int w03 = brb.w0(null, brb.Ji, false);
                    int w04 = brb.w0(null, brb.Fi, false);
                    brb.w0(null, brb.Hi, false);
                    i = w03;
                    i2 = w04;
                }
                Pattern pattern = jk.a;
                if (context != null) {
                    final int g = (int) ye7.t1(aec.t0).m4.P.g(TimeUnit.SECONDS);
                    final jcd jcdVar = new jcd(context, wqbVar);
                    Object obj5 = jcdVar.b;
                    ((my0) obj5).w0 = false;
                    final ns7 ns7Var = new ns7(context, wqbVar);
                    ns7Var.setTextColor(w0);
                    ns7Var.setTextOffset(hm.L(10.0f));
                    ns7Var.setItemCount(5);
                    final lj ljVar = new lj(context, wqbVar);
                    ljVar.setWrapSelectorWheel(true);
                    ljVar.setAllItemsCount(24);
                    ljVar.setItemCount(5);
                    ljVar.setTextColor(w0);
                    ljVar.setTextOffset(-hm.L(10.0f));
                    final mj mjVar = new mj(context, wqbVar);
                    mjVar.setWrapSelectorWheel(true);
                    mjVar.setAllItemsCount(60);
                    mjVar.setItemCount(5);
                    mjVar.setTextColor(w0);
                    mjVar.setTextOffset(-hm.L(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? ajVar = new aj(context, ns7Var, ljVar, mjVar, (byte) 3);
                    ajVar.setOrientation(1);
                    frameLayout3.addView(ajVar, dve.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    ajVar.addView(frameLayout4, dve.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(nd6.M0(2131744452, null));
                    textView.setTextColor(w0);
                    ht2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, dve.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ajVar.addView(linearLayout, dve.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    asb.X(textView2, brb.q5, wqbVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    xb xbVar = new xb(context, (byte) 3);
                    xbVar.setText(nd6.M0(2131744453, null));
                    s1f.b(xbVar, 0.02f, 1.2f);
                    linearLayout.addView(ns7Var, dve.l(0.5f, 0, op7.s4));
                    ns7Var.setMinValue(0);
                    ns7Var.setMaxValue(365);
                    ns7Var.setWrapSelectorWheel(false);
                    ns7Var.setFormatter(new bh((byte) 1));
                    eh ehVar = new eh(g, ns7Var, ljVar, mjVar, textView2);
                    ns7Var.setOnValueChangedListener(ehVar);
                    ljVar.setMinValue(0);
                    ljVar.setMaxValue(23);
                    int i11 = w02;
                    linearLayout.addView(ljVar, dve.l(0.2f, 0, op7.s4));
                    ljVar.setFormatter(new bh((byte) 2));
                    ljVar.setOnValueChangedListener(ehVar);
                    mjVar.setMinValue(0);
                    mjVar.setMaxValue(59);
                    mjVar.setValue(0);
                    mjVar.setFormatter(new bh((byte) 3));
                    linearLayout.addView(mjVar, dve.l(0.3f, 0, op7.s4));
                    mjVar.setOnValueChangedListener(ehVar);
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
                            mjVar.setValue(calendar.get(12));
                            ljVar.setValue(calendar.get(11));
                            ns7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    jk.g(null, null, 0L, g, 3, ns7Var, ljVar, mjVar);
                    jk.e(textView2, ns7Var, ljVar, mjVar);
                    xbVar.setPadding(hm.L(34.0f), 0, hm.L(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(i);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(hm.o());
                    xbVar.setBackground(sqb.e(i2, 24.0f));
                    ajVar.addView(xbVar, dve.t(-1, 48, 83, 14, 15, 14, 16));
                    xbVar.setOnClickListener(new View.OnClickListener() { // from class: fh
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            ns7 ns7Var2 = ns7Var;
                            lj ljVar2 = ljVar;
                            mj mjVar2 = mjVar;
                            boolean g2 = jk.g(null, null, 0L, j3, 3, ns7Var2, ljVar2, mjVar2);
                            jk.e(textView2, ns7Var2, ljVar2, mjVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, ns7Var2.getValue());
                            calendar2.set(11, ljVar2.getValue());
                            calendar2.set(12, mjVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            h11Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((my0) jcdVar.b).y0.run();
                        }
                    });
                    ajVar.addView(textView2, dve.t(-1, -2, 83, 14, 0, 14, 16));
                    my0 my0Var = (my0) obj5;
                    my0Var.O = viewGroup;
                    my0Var.show();
                    my0Var.setOnDismissListener(new h5(kdVar, zArr, (byte) 3));
                    my0Var.t0(i11);
                    my0Var.K(i11);
                    return;
                }
                return;
            case 7:
                ((y82) obj4).r.a5((ml0) obj3, (TL_iv.PageBlock) obj2);
                ((bw5) obj).u();
                return;
            case 8:
                ((rb2) obj4).b0((ie[]) obj3, (TLRPC.Chat) obj2, (re5) obj);
                return;
            case 9:
                we2 we2Var = (we2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                we2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    we2Var.f0(twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                hh2 hh2Var2 = (hh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                mf mfVar = (mf) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    mfVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hh2Var2.getParentActivity());
                String M0 = nd6.M0(R.string.AppName, "AppName");
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.a0(null, null, 2131754343, nec.r(user));
                alertDialog$Builder.j(nd6.M0(2131747526, "OK"), new yc1(mfVar, b2));
                alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                hh2Var2.showDialog(ieVar);
                return;
            case 11:
                gh2 gh2Var2 = (gh2) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                hh2 hh2Var3 = gh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    hm.c3(new pc7((Object) gh2Var2, (Object) new ArrayList(), (Object) new zj6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = nd6.D0().S0(lowerCase2, true, false);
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
                zj6 zj6Var = new zj6();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLObject tLObject3 = (TLObject) arrayList3.get(i13);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            gh2Var = gh2Var2;
                            B1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            gh2Var = gh2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                B1 = s67.B1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                hh2Var = hh2Var3;
                                arrayList = arrayList3;
                                i3 = size;
                                i4 = i13;
                                i13 = i4 + 1;
                                gh2Var2 = gh2Var;
                                strArr3 = strArr;
                                size = i3;
                                hh2Var3 = hh2Var;
                                arrayList3 = arrayList;
                            }
                        }
                        if (B1 > 0) {
                            TLRPC.User Y1 = hh2Var3.getMessagesController().Y1(Long.valueOf(B1));
                            arrayList2 = arrayList3;
                            i3 = size;
                            if (Y1.id == hh2Var3.getUserConfig().e()) {
                                hh2Var = hh2Var3;
                                arrayList = arrayList2;
                                i4 = i13;
                                i13 = i4 + 1;
                                gh2Var2 = gh2Var;
                                strArr3 = strArr;
                                size = i3;
                                hh2Var3 = hh2Var;
                                arrayList3 = arrayList;
                            } else {
                                lowerCase = nec.r(Y1).toLowerCase();
                                String p = nec.p(Y1);
                                String str4 = Y1.first_name;
                                hh2Var = hh2Var3;
                                str2 = Y1.last_name;
                                str = str4;
                                K = p;
                                z = false;
                            }
                        } else {
                            arrayList2 = arrayList3;
                            i3 = size;
                            TLRPC.Chat N0 = hh2Var3.getMessagesController().N0(Long.valueOf(-B1));
                            lowerCase = N0.title.toLowerCase();
                            z = false;
                            K = de2.K(N0, false);
                            str = N0.title;
                            hh2Var = hh2Var3;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i4 = i13;
                        String S02 = nd6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i14 = 0;
                        while (true) {
                            if (i14 < i12) {
                                boolean z5 = z4;
                                String str5 = strArr[i14];
                                if (lowerCase.startsWith(str5) || mk9.t(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || mk9.t(" ", str5, S02)))) {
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
                                        arrayList6.add(hm.r0(str, str2, str5));
                                    } else {
                                        arrayList6.add(hm.r0(b10.i("@", K), null, "@" + str5));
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
                        gh2Var2 = gh2Var;
                        strArr3 = strArr;
                        size = i3;
                        hh2Var3 = hh2Var;
                        arrayList3 = arrayList;
                    }
                }
                hh2 hh2Var4 = hh2Var3;
                String[] strArr4 = strArr3;
                gh2 gh2Var3 = gh2Var2;
                if (arrayList4 != null) {
                    for (int i15 = 0; i15 < arrayList4.size(); i15++) {
                        TLRPC.User Y12 = hh2Var4.getMessagesController().Y1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i15)).user_id));
                        if (Y12.id != hh2Var4.getUserConfig().e()) {
                            String lowerCase3 = nec.r(Y12).toLowerCase();
                            String S03 = nd6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c2 = 0;
                            int i16 = 0;
                            while (true) {
                                if (i16 < i12) {
                                    String str6 = strArr4[i16];
                                    if (lowerCase3.startsWith(str6) || mk9.t(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || mk9.t(" ", str6, S03)))) {
                                        c2 = 1;
                                    } else {
                                        String p2 = nec.p(Y12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c2 = 2;
                                        }
                                    }
                                    if (c2 != 0) {
                                        if (c2 == 1) {
                                            arrayList6.add(hm.r0(Y12.first_name, Y12.last_name, str6));
                                        } else {
                                            arrayList6.add(hm.r0("@" + nec.p(Y12), null, "@" + str6));
                                        }
                                        arrayList5.add(Y12);
                                        zj6Var.k(Y12.id, Y12);
                                    } else {
                                        i16++;
                                    }
                                }
                            }
                        }
                    }
                }
                hm.c3(new pc7((Object) gh2Var3, (Object) arrayList5, (Object) zj6Var, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                return;
            case 12:
                zd3 zd3Var = (zd3) obj4;
                tb0 tb0Var = (tb0) obj3;
                String str7 = tb0Var.a;
                j8c j8cVar = (j8c) obj2;
                ra0 ra0Var = (ra0) obj;
                zd3Var.getClass();
                Logger logger = zd3.f;
                try {
                    e8c a = zd3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        j8cVar.d(new IllegalArgumentException(str8));
                    } else {
                        zd3Var.e.f(new kv2(zd3Var, tb0Var, ((te1) a).a(ra0Var), b3));
                        j8cVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    j8cVar.d(e);
                    return;
                }
            case 13:
                hab habVar = (hab) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.f0((float[]) obj4, (wn3) obj3, habVar, zArr2);
                    return;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    hm.c3(new ye3(zArr2, habVar, (byte) 16));
                    return;
                }
            case 14:
                DictationAsr.H((String) obj4, (boolean[]) obj3, (t5c) obj2, (wn3) obj);
                return;
            case 15:
                q24 q24Var = (q24) obj4;
                ie[] ieVarArr = (ie[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                jcd jcdVar2 = (jcd) obj;
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ieVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    m11.u(((t24) q24Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((my0) jcdVar2.b).y0.run();
                    return;
                }
                return;
            case 16:
                n34 n34Var = (n34) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList8 = n34Var.s;
                o34 o34Var = n34Var.x;
                if (o34Var.N == n34Var.b) {
                    o34Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(n34Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList8.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i17 = 0; i17 < size3; i17++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i17);
                            if (n34Var.w.indexOfKey(document.id) < 0) {
                                arrayList8.add(document);
                            }
                        }
                        if (size2 != arrayList8.size()) {
                            n34Var.f.put(arrayList8, o34Var.O);
                            if (size2 == 0) {
                                n34Var.h.add(arrayList8);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                ld4 ld4Var = (ld4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                ld4Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                ld4Var.c();
                for (int i18 = 0; i18 < arrayList9.size(); i18++) {
                    try {
                        ((s67) arrayList9.get(i18)).K(false);
                    } finally {
                        try {
                            fd4.g(th, true);
                            return;
                        } finally {
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                return;
            case 18:
                ld4 ld4Var2 = (ld4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                ld4Var2.getClass();
                try {
                    ld4Var2.c();
                    kd4 kd4Var = new kd4();
                    for (int i19 = 0; i19 < arrayList10.size(); i19++) {
                        kd4 e2 = ld4Var2.e(((v61) arrayList10.get(i19)).a, kd4Var);
                        if (e2 != null) {
                            long j3 = e2.a;
                            if (j3 != 0) {
                                ArrayList arrayList11 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList11 == null) {
                                    arrayList11 = new ArrayList();
                                    longSparseArray.put(e2.a, arrayList11);
                                }
                                ((v61) arrayList10.get(i19)).d = e2.c == 23;
                                arrayList11.add((v61) arrayList10.get(i19));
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
                ((ae4) obj4).s((String) obj3, (String) obj2, (l8b) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((bl3) obj4).Q4(((Integer) obj3).intValue());
                hm.d3(new vf4((ox1) obj2, (e) obj, b4), 200L);
                return;
            case 22:
                e eVar = (e) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                l11 l11Var = (l11) obj3;
                ie ieVar2 = (ie) obj;
                if (eVar != null && tL_error2 != null) {
                    d41.b0(eVar).g0(tL_error2, false);
                }
                if ((eVar instanceof zv1) && tL_error2 == null) {
                    ((zv1) eVar).Ec();
                }
                l11Var.c(false);
                ieVar2.dismiss();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((v45) obj3).close();
                c.P("disable backup: fail!");
                wallettransaction.pending = false;
                wallettransaction.failed = true;
                bVar.k();
                bVar.i();
                bVar.g();
                ((c) obj4).a0();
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
                f75 f75Var = (f75) obj4;
                c61 c61Var = (c61) obj3;
                int[] iArr3 = (int[]) obj2;
                c61 c61Var2 = (c61) obj;
                boolean a2 = f75Var.a();
                c61Var.setText(nd6.M0(iArr3[0] == 2 ? 2131742589 : 2131742787, null));
                c61Var.setEnabled((a2 || f75Var.d || ((i5 = iArr3[0]) != 1 && i5 != 2)) ? false : true);
                c61Var2.setEnabled((a2 || f75Var.d) ? false : true);
                return;
        }
    }

    public /* synthetic */ bp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
