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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ep1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        jq4 jq4Var = (jq4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        qic qicVar = (qic) this.e;
        int i = -1;
        jq4Var.q2 = -1;
        e eVar = jq4Var.n1;
        hi4.x0(tL_error, eVar, c41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            jq4Var.c2.a(false);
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
        if (jq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().k3(true, new h71((Object) jq4Var, (Object) qicVar, i, (byte) 2));
            return;
        }
        if (jq4Var.R1 != null) {
            eVar.getMessagesController().F(jq4Var.P1, true);
        }
        jq4Var.r2 = true;
        jq4Var.dismiss();
        qicVar.a(Integer.valueOf(i));
    }

    private final void b() {
        c cVar = (c) this.b;
        n65 n65Var = (n65) this.c;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.d;
        b bVar = (b) this.e;
        n65Var.close();
        c.S("disable backup: fail!");
        wallettransaction.pending = false;
        wallettransaction.failed = true;
        bVar.l();
        bVar.j();
        bVar.h();
        cVar.d0();
    }

    private final void c() {
        i65 i65Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            qic qicVar = (qic) cVar.q.remove(wallettransaction);
            if (qicVar != null) {
                qicVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (i65Var = cVar.o) != null) {
                i65Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        v65 v65Var = (v65) this.c;
        String str = (String) this.d;
        l85 l85Var = (l85) this.e;
        if (bArr == null) {
            v65Var.a(str);
        } else {
            l85Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        t85 t85Var = (t85) this.b;
        n65 n65Var = (n65) this.c;
        p85 p85Var = (p85) this.d;
        v65 v65Var = (v65) this.e;
        try {
            jSONObject = WalletEngine2.signData(n65Var, p85Var.a, p85Var.h, p85Var.g, new JSONObject(p85Var.k), t85.n(p85Var.a.manifest.url), t85Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = t85.h("sign data", e);
            jSONObject = null;
        }
        pl.e3(new yc7((Object) t85Var, (Object) p85Var, (Object) n65Var, (Object) v65Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void f() {
        ((t85) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (b82) this.e);
    }

    private final void g() {
        t85 t85Var = (t85) this.b;
        o85 o85Var = (o85) this.c;
        xl3 xl3Var = (xl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = t85Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        byte[] bArr = E == null ? null : (byte[]) E.clone();
        v65 v65Var = new v65(o85Var, xl3Var, (byte) 2);
        if (y == null || bArr == null) {
            v65Var.a("Wallet is not ready");
        } else {
            cVar.F(true, false, false, new t75(t85Var, (Object) v65Var, (TLObject) tonconnectsession, y, bArr, (Object) o85Var, (byte) 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x0170, code lost:
    
        if (r3 != false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x017f, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ii] */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r5v17, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        float f2;
        nva nvaVar;
        float f3;
        nva nvaVar2;
        int w0;
        int w02;
        int i;
        int i2;
        ViewGroup viewGroup;
        TextView textView;
        String[] strArr;
        rh2 rh2Var;
        sh2 sh2Var;
        ArrayList arrayList;
        int i3;
        long C1;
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
                cw1 cw1Var = (cw1) obj4;
                pj7 pj7Var = (pj7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i6 = messages_messages.messages.get(0).id;
                    u87 u87Var = (u87) cw1Var.G6[0].get(i6);
                    pj7Var.a.b(new qh7(pj7Var, i6, cw1Var.l6, (byte) 4));
                    if (u87Var != null) {
                        TLRPC.Message message = u87Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    cw1Var.k(i6, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    cw1Var.D6 = messages_messages.count;
                } else {
                    cw1Var.D6 = 0;
                }
                pj7Var.a.b(new ki7(pj7Var, cw1Var.c(), cw1Var.l6, cw1Var.D6, (byte) 1));
                int i7 = cw1Var.D6;
                if (i7 == 0) {
                    cw1Var.E6 = true;
                    cw1Var.lc(false);
                    return;
                } else {
                    cw1Var.y1.c(2, i7, true);
                    cw1Var.W9();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                e63 e63Var = (e63) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0(e63Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(k63.f);
                ofFloat.start();
                return;
            case 2:
                ((cw1) obj4).y9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final mra mraVar = (mra) obj3;
                int[] iArr = (int[]) obj2;
                mda mdaVar = (mda) obj;
                int i8 = ChatActivityEnterView.Y7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(mraVar, sye.e(40, 40, 3));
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
                    pl.n3(dialog, wtb.w0(null, wtb.s8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        pl.k3(dialog, pl.B(wtb.w0(null, wtb.a7, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    float f5 = iArr2[1];
                    float M = pl.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + pl.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    mraVar.setTranslationX(M2);
                    mraVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.U7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / pl.M(40.0f);
                    mraVar.setPivotX(0.0f);
                    mraVar.setPivotY(0.0f);
                    mraVar.setScaleX(0.75f);
                    mraVar.setScaleY(0.75f);
                    mraVar.getViewTreeObserver().addOnDrawListener(new my1(mraVar, mdaVar));
                    dialog.show();
                    if (chatActivityEnterView.U7) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.q0.setAlpha(f);
                    ly1 ly1Var = chatActivityEnterView.r0;
                    boolean z2 = chatActivityEnterView.U7;
                    ru3 ru3Var = nva.q;
                    if (z2) {
                        nvaVar = null;
                        f2 = 0.5f;
                    } else {
                        nva nvaVar3 = new nva(chatActivityEnterView.q0, ru3Var);
                        f2 = 0.5f;
                        nvaVar3.m = dq1.k(0.5f, 750.0f, f);
                        nvaVar = nvaVar3;
                    }
                    boolean z3 = chatActivityEnterView.U7;
                    ru3 ru3Var2 = nva.r;
                    if (z3) {
                        f3 = f5;
                        nvaVar2 = null;
                    } else {
                        f3 = f5;
                        nva nvaVar4 = new nva(chatActivityEnterView.q0, ru3Var2);
                        nvaVar4.m = dq1.k(f2, 750.0f, f);
                        nvaVar2 = nvaVar4;
                    }
                    nva nvaVar5 = new nva(chatActivityEnterView.q0, nva.v);
                    nvaVar5.m = dq1.k(0.0f, 750.0f, f);
                    final byte b5 = 0;
                    final float f7 = f3;
                    nvaVar5.a(new su3() { // from class: fx1
                        @Override // su3
                        public final void a(nva nvaVar6, boolean z4, float f8, float f9) {
                            byte b6 = b5;
                            float f10 = f7;
                            float f11 = f4;
                            mra mraVar2 = mraVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b6) {
                                case 0:
                                    int i9 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        mraVar2.setTranslationX(f11);
                                        mraVar2.setTranslationY(f10);
                                        pda pdaVar = chatActivityEnterView2.q0;
                                        pdaVar.getClass();
                                        pdaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ny1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i10 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        mraVar2.setTranslationX(f11);
                                        mraVar2.setTranslationY(f10);
                                        pda pdaVar2 = chatActivityEnterView2.q0;
                                        pdaVar2.getClass();
                                        pdaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ny1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    nva nvaVar6 = new nva(mraVar, nva.o);
                    nvaVar6.b = yze.a(M2, f4 - pl.M(6.0f), M2);
                    nvaVar6.c = true;
                    nvaVar6.m = dq1.k(f4, 700.0f, 0.75f);
                    nvaVar6.h = f4 - pl.M(6.0f);
                    nva nvaVar7 = new nva(mraVar, nva.p);
                    nvaVar7.b = yze.a(f6, f6, pl.M(6.0f) + f7);
                    nvaVar7.c = true;
                    nvaVar7.m = dq1.k(f7, 700.0f, 0.75f);
                    nvaVar7.g = pl.M(6.0f) + f7;
                    nvaVar7.b(new oy1(f7, mraVar));
                    final byte b6 = 1;
                    nvaVar7.a(new su3() { // from class: fx1
                        @Override // su3
                        public final void a(nva nvaVar62, boolean z4, float f8, float f9) {
                            byte b62 = b6;
                            float f10 = f7;
                            float f11 = f4;
                            mra mraVar2 = mraVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b62) {
                                case 0:
                                    int i9 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        mraVar2.setTranslationX(f11);
                                        mraVar2.setTranslationY(f10);
                                        pda pdaVar = chatActivityEnterView2.q0;
                                        pdaVar.getClass();
                                        pdaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ny1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i10 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        mraVar2.setTranslationX(f11);
                                        mraVar2.setTranslationY(f10);
                                        pda pdaVar2 = chatActivityEnterView2.q0;
                                        pdaVar2.getClass();
                                        pdaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.U7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ny1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    nva nvaVar8 = new nva(mraVar, ru3Var);
                    nvaVar8.m = dq1.k(scaleX, 1000.0f, 1.0f);
                    nva nvaVar9 = new nva(mraVar, ru3Var2);
                    nvaVar9.m = dq1.k(scaleX, 1000.0f, 1.0f);
                    ly1Var.l(nvaVar, nvaVar2, nvaVar5, nvaVar6, nvaVar7, nvaVar8, nvaVar9);
                    return;
                }
                return;
            case 4:
                int i9 = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj4).E1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                jz4 jz4Var = (jz4) obj3;
                otc otcVar = (otc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.y6 == jz4Var) {
                    chatActivityEnterView2.y6 = null;
                }
                otcVar.setLanguagePillAlpha(1.0f);
                otcVar.setLanguageMenuUp(false);
                pl.D2(frameLayout2);
                return;
            case 6:
                p82 p82Var = (p82) obj4;
                Context context = (Context) obj3;
                stb stbVar = (stb) obj;
                long j = p82Var.k0;
                final g11 g11Var = new g11((Object) p82Var, obj2, (byte) 28);
                sc scVar = new sc((byte) 10);
                int i10 = wtb.j5;
                if (stbVar != null) {
                    w0 = stbVar.g(i10);
                    w02 = stbVar.g(wtb.h5);
                    stbVar.g(wtb.Aj);
                    stbVar.g(wtb.Ej);
                    stbVar.g(wtb.E8);
                    stbVar.g(wtb.G8);
                    stbVar.g(wtb.i6);
                    i = stbVar.g(wtb.Ji);
                    i2 = stbVar.g(wtb.Fi);
                    stbVar.g(wtb.Hi);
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
                Pattern pattern = rj.a;
                if (context != null) {
                    final int g = (int) ah7.s1(ygc.t0).n4.Q.g(TimeUnit.SECONDS);
                    final rfd rfdVar = new rfd(context, stbVar);
                    ((ly0) rfdVar.a).u0 = false;
                    final fv7 fv7Var = new fv7(context, stbVar);
                    fv7Var.setTextColor(w0);
                    fv7Var.setTextOffset(pl.M(10.0f));
                    fv7Var.setItemCount(5);
                    final ti tiVar = new ti(context, stbVar);
                    tiVar.setWrapSelectorWheel(true);
                    tiVar.setAllItemsCount(24);
                    tiVar.setItemCount(5);
                    tiVar.setTextColor(w0);
                    tiVar.setTextOffset(-pl.M(10.0f));
                    final ui uiVar = new ui(context, stbVar);
                    uiVar.setWrapSelectorWheel(true);
                    uiVar.setAllItemsCount(60);
                    uiVar.setItemCount(5);
                    uiVar.setTextColor(w0);
                    uiVar.setTextOffset(-pl.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? iiVar = new ii(context, fv7Var, tiVar, uiVar, (byte) 3);
                    iiVar.setOrientation(1);
                    frameLayout3.addView(iiVar, sye.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    iiVar.addView(frameLayout4, sye.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(context);
                    textView2.setText(qf6.M0(2131744467, null));
                    textView2.setTextColor(w0);
                    zt2.s(textView2, 1, 20.0f);
                    frameLayout4.addView(textView2, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    iiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 12.0f);
                    uub.X(textView3, wtb.q5, stbVar);
                    textView3.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    xb xbVar = new xb(context, (byte) 3);
                    xbVar.setText(qf6.M0(2131744468, null));
                    d5f.b(xbVar, 0.02f, 1.2f);
                    linearLayout.addView(fv7Var, sye.l(0.5f, 0, es7.s4));
                    fv7Var.setMinValue(0);
                    fv7Var.setMaxValue(365);
                    fv7Var.setWrapSelectorWheel(false);
                    fv7Var.setFormatter(new jg((byte) 1));
                    mg mgVar = new mg(g, fv7Var, tiVar, uiVar, textView3);
                    fv7Var.setOnValueChangedListener(mgVar);
                    tiVar.setMinValue(0);
                    tiVar.setMaxValue(23);
                    int i11 = w02;
                    linearLayout.addView(tiVar, sye.l(0.2f, 0, es7.s4));
                    tiVar.setFormatter(new jg((byte) 2));
                    tiVar.setOnValueChangedListener(mgVar);
                    uiVar.setMinValue(0);
                    uiVar.setMaxValue(59);
                    uiVar.setValue(0);
                    uiVar.setFormatter(new jg((byte) 3));
                    linearLayout.addView(uiVar, sye.l(0.3f, 0, es7.s4));
                    uiVar.setOnValueChangedListener(mgVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = iiVar;
                        textView = textView3;
                    } else {
                        long j2 = 1000 * j;
                        viewGroup = iiVar;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        textView = textView3;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            uiVar.setValue(calendar.get(12));
                            tiVar.setValue(calendar.get(11));
                            fv7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    rj.g(null, null, 0L, g, 3, fv7Var, tiVar, uiVar);
                    final TextView textView4 = textView;
                    rj.e(textView4, fv7Var, tiVar, uiVar);
                    xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(i);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(pl.o());
                    xbVar.setBackground(otb.e(i2, 24.0f));
                    viewGroup.addView(xbVar, sye.t(-1, 48, 83, 14, 15, 14, 16));
                    xbVar.setOnClickListener(new View.OnClickListener() { // from class: ng
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            fv7 fv7Var2 = fv7Var;
                            ti tiVar2 = tiVar;
                            ui uiVar2 = uiVar;
                            boolean g2 = rj.g(null, null, 0L, j3, 3, fv7Var2, tiVar2, uiVar2);
                            rj.e(textView4, fv7Var2, tiVar2, uiVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, fv7Var2.getValue());
                            calendar2.set(11, tiVar2.getValue());
                            calendar2.set(12, uiVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            g11Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((ly0) rfdVar.a).w0.run();
                        }
                    });
                    viewGroup.addView(textView4, sye.t(-1, -2, 83, 14, 0, 14, 16));
                    ly0 ly0Var = (ly0) rfdVar.a;
                    ly0Var.N = frameLayout3;
                    ly0Var.show();
                    ly0Var.setOnDismissListener(new h5(scVar, zArr, (byte) 3));
                    ly0Var.o0(i11);
                    ly0Var.H(i11);
                    return;
                }
                return;
            case 7:
                ((k92) obj4).K.f5((kl0) obj3, (TL_iv.PageBlock) obj2);
                ((dy5) obj).v();
                return;
            case 8:
                ((dc2) obj4).b0((qd[]) obj3, (TLRPC.Chat) obj2, (tg5) obj);
                return;
            case 9:
                hf2 hf2Var = (hf2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                hf2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    hf2Var.f0(twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                sh2 sh2Var2 = (sh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                te teVar = (te) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    teVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sh2Var2.getParentActivity());
                String M0 = qf6.M0(R.string.AppName, "AppName");
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.a0(null, null, 2131754343, mhc.r(user));
                alertDialog$Builder.j(qf6.M0(2131747545, "OK"), new se1(teVar, b2));
                alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
                sh2Var2.showDialog(qdVar);
                return;
            case 11:
                rh2 rh2Var2 = (rh2) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                sh2 sh2Var3 = rh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    pl.e3(new pe7((Object) rh2Var2, (Object) new ArrayList(), (Object) new bm6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = qf6.D0().S0(lowerCase2, true, false);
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
                bm6 bm6Var = new bm6();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLObject tLObject3 = (TLObject) arrayList3.get(i13);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            rh2Var = rh2Var2;
                            C1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            rh2Var = rh2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                C1 = u87.C1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                sh2Var = sh2Var3;
                                arrayList = arrayList3;
                                i3 = size;
                                i4 = i13;
                                i13 = i4 + 1;
                                rh2Var2 = rh2Var;
                                strArr3 = strArr;
                                size = i3;
                                sh2Var3 = sh2Var;
                                arrayList3 = arrayList;
                            }
                        }
                        if (C1 > 0) {
                            TLRPC.User X1 = sh2Var3.getMessagesController().X1(Long.valueOf(C1));
                            arrayList2 = arrayList3;
                            i3 = size;
                            if (X1.id == sh2Var3.getUserConfig().e()) {
                                sh2Var = sh2Var3;
                                arrayList = arrayList2;
                                i4 = i13;
                                i13 = i4 + 1;
                                rh2Var2 = rh2Var;
                                strArr3 = strArr;
                                size = i3;
                                sh2Var3 = sh2Var;
                                arrayList3 = arrayList;
                            } else {
                                lowerCase = mhc.r(X1).toLowerCase();
                                String p = mhc.p(X1);
                                String str4 = X1.first_name;
                                sh2Var = sh2Var3;
                                str2 = X1.last_name;
                                str = str4;
                                K = p;
                                z = false;
                            }
                        } else {
                            arrayList2 = arrayList3;
                            i3 = size;
                            TLRPC.Chat M02 = sh2Var3.getMessagesController().M0(Long.valueOf(-C1));
                            lowerCase = M02.title.toLowerCase();
                            z = false;
                            K = oe2.K(M02, false);
                            str = M02.title;
                            sh2Var = sh2Var3;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i4 = i13;
                        String S02 = qf6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i14 = 0;
                        while (true) {
                            if (i14 < i12) {
                                boolean z5 = z4;
                                String str5 = strArr[i14];
                                if (lowerCase.startsWith(str5) || ep9.s(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || ep9.s(" ", str5, S02)))) {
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
                                        arrayList6.add(pl.s0(str, str2, str5));
                                    } else {
                                        arrayList6.add(pl.s0(a10.i("@", K), null, "@" + str5));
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
                        rh2Var2 = rh2Var;
                        strArr3 = strArr;
                        size = i3;
                        sh2Var3 = sh2Var;
                        arrayList3 = arrayList;
                    }
                }
                sh2 sh2Var4 = sh2Var3;
                String[] strArr4 = strArr3;
                rh2 rh2Var3 = rh2Var2;
                if (arrayList4 != null) {
                    for (int i15 = 0; i15 < arrayList4.size(); i15++) {
                        TLRPC.User X12 = sh2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i15)).user_id));
                        if (X12.id != sh2Var4.getUserConfig().e()) {
                            String lowerCase3 = mhc.r(X12).toLowerCase();
                            String S03 = qf6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i16 = 0;
                            while (true) {
                                if (i16 < i12) {
                                    String str6 = strArr4[i16];
                                    if (lowerCase3.startsWith(str6) || ep9.s(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || ep9.s(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = mhc.p(X12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList6.add(pl.s0(X12.first_name, X12.last_name, str6));
                                        } else {
                                            arrayList6.add(pl.s0("@" + mhc.p(X12), null, "@" + str6));
                                        }
                                        arrayList5.add(X12);
                                        bm6Var.k(X12.id, X12);
                                    } else {
                                        i16++;
                                    }
                                }
                            }
                        }
                    }
                }
                pl.e3(new pe7((Object) rh2Var3, (Object) arrayList5, (Object) bm6Var, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                return;
            case 12:
                re3 re3Var = (re3) obj4;
                rb0 rb0Var = (rb0) obj3;
                String str7 = rb0Var.a;
                hbc hbcVar = (hbc) obj2;
                pa0 pa0Var = (pa0) obj;
                re3Var.getClass();
                Logger logger = re3.f;
                try {
                    cbc a = re3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        hbcVar.d(new IllegalArgumentException(str8));
                    } else {
                        re3Var.e.f(new cw2(re3Var, rb0Var, ((ue1) a).a(pa0Var), b3));
                        hbcVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    hbcVar.d(e);
                    return;
                }
            case 13:
                edb edbVar = (edb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.n0((float[]) obj4, (oo3) obj3, edbVar, zArr2);
                    return;
                } catch (Throwable th) {
                    ve4.e("Dictation: tinyasr: transcription failed", th);
                    pl.e3(new vi3(zArr2, edbVar, b4));
                    return;
                }
            case 14:
                DictationAsr.L((String) obj4, (boolean[]) obj3, (q8c) obj2, (oo3) obj);
                return;
            case 15:
                p34 p34Var = (p34) obj4;
                qd[] qdVarArr = (qd[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                rfd rfdVar2 = (rfd) obj;
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                qdVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    l11.u(((s34) p34Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((ly0) rfdVar2.a).w0.run();
                    return;
                }
                return;
            case 16:
                m44 m44Var = (m44) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList8 = m44Var.s;
                n44 n44Var = m44Var.x;
                if (n44Var.N == m44Var.b) {
                    n44Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(m44Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList8.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i17 = 0; i17 < size3; i17++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i17);
                            if (m44Var.w.indexOfKey(document.id) < 0) {
                                arrayList8.add(document);
                            }
                        }
                        if (size2 != arrayList8.size()) {
                            m44Var.f.put(arrayList8, n44Var.O);
                            if (size2 == 0) {
                                m44Var.h.add(arrayList8);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                cf4 cf4Var = (cf4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                cf4Var.getClass();
                ThreadLocal threadLocal = cf4.k;
                long currentTimeMillis = System.currentTimeMillis();
                cf4Var.c();
                boolean z6 = arrayList9.size() > 1;
                if (z6) {
                    threadLocal.set(new HashSet());
                }
                for (int i18 = 0; i18 < arrayList9.size(); i18++) {
                    try {
                        ((u87) arrayList9.get(i18)).K(false);
                    } catch (Throwable th2) {
                        try {
                            ve4.g(th2, true);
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
                cf4 cf4Var2 = (cf4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                cf4Var2.getClass();
                try {
                    cf4Var2.c();
                    bf4 bf4Var = new bf4();
                    for (int i19 = 0; i19 < arrayList10.size(); i19++) {
                        bf4 f8 = cf4Var2.f(((u61) arrayList10.get(i19)).a, bf4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList11 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList11 == null) {
                                    arrayList11 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList11);
                                }
                                ((u61) arrayList10.get(i19)).d = f8.c == 23;
                                arrayList11.add((u61) arrayList10.get(i19));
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
                ((rf4) obj4).s((String) obj3, (String) obj2, (jbb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((sl3) obj4).Q4(((Integer) obj3).intValue());
                pl.f3(new ji4((uy1) obj2, (e) obj, (byte) 9), 200L);
                return;
            case 22:
                e eVar = (e) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                k11 k11Var = (k11) obj3;
                qd qdVar2 = (qd) obj;
                if (eVar != null && tL_error2 != null) {
                    c41.b0(eVar).g0(tL_error2, false);
                }
                if ((eVar instanceof cw1) && tL_error2 == null) {
                    ((cw1) eVar).Cc();
                }
                k11Var.c(false);
                qdVar2.dismiss();
                return;
            case 23:
                b();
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
                g95 g95Var = (g95) obj4;
                b61 b61Var = (b61) obj3;
                int[] iArr3 = (int[]) obj2;
                b61 b61Var2 = (b61) obj;
                boolean a2 = g95Var.a();
                b61Var.setText(qf6.M0(iArr3[0] == 2 ? 2131742545 : 2131742802, null));
                b61Var.setEnabled((a2 || g95Var.d || ((i5 = iArr3[0]) != 1 && i5 != 2)) ? false : true);
                b61Var2.setEnabled((a2 || g95Var.d) ? false : true);
                return;
        }
    }

    public /* synthetic */ ep1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
