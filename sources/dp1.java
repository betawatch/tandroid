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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        rq4 rq4Var = (rq4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        fkc fkcVar = (fkc) this.e;
        int i = -1;
        rq4Var.q2 = -1;
        e eVar = rq4Var.n1;
        ri4.x0(tL_error, eVar, c41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            rq4Var.c2.a(false);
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
        if (rq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().k3(true, new h71((Object) rq4Var, (Object) fkcVar, i, (byte) 2));
            return;
        }
        if (rq4Var.R1 != null) {
            eVar.getMessagesController().F(rq4Var.P1, true);
        }
        rq4Var.r2 = true;
        rq4Var.dismiss();
        fkcVar.a(Integer.valueOf(i));
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        k11 k11Var = (k11) this.c;
        qd qdVar = (qd) this.e;
        if (eVar != null && tL_error != null) {
            c41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof bw1) && tL_error == null) {
            ((bw1) eVar).Dc();
        }
        k11Var.c(false);
        qdVar.dismiss();
    }

    private final void c() {
        q65 q65Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            fkc fkcVar = (fkc) cVar.q.remove(wallettransaction);
            if (fkcVar != null) {
                fkcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (q65Var = cVar.o) != null) {
                q65Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        d75 d75Var = (d75) this.c;
        String str = (String) this.d;
        t85 t85Var = (t85) this.e;
        if (bArr == null) {
            d75Var.a(str);
        } else {
            t85Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        b95 b95Var = (b95) this.b;
        v65 v65Var = (v65) this.c;
        x85 x85Var = (x85) this.d;
        d75 d75Var = (d75) this.e;
        try {
            jSONObject = WalletEngine2.signData(v65Var, x85Var.a, x85Var.h, x85Var.g, new JSONObject(x85Var.k), b95.n(x85Var.a.manifest.url), b95Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = b95.h("sign data", e);
            jSONObject = null;
        }
        pl.e3(new nd7((Object) b95Var, (Object) x85Var, (Object) v65Var, (Object) d75Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void f() {
        ((b95) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (a82) this.e);
    }

    private final void g() {
        b95 b95Var = (b95) this.b;
        w85 w85Var = (w85) this.c;
        wl3 wl3Var = (wl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = b95Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        byte[] bArr = E == null ? null : (byte[]) E.clone();
        d75 d75Var = new d75(w85Var, wl3Var, (byte) 2);
        if (y == null || bArr == null) {
            d75Var.a("Wallet is not ready");
        } else {
            cVar.F(true, false, false, new b85(b95Var, (Object) d75Var, (TLObject) tonconnectsession, y, bArr, (Object) w85Var, (byte) 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0170, code lost:
    
        if (r4 != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x017f, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ii] */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r5v24, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        float f2;
        axa axaVar;
        axa axaVar2;
        int w0;
        int i;
        int i2;
        int i3;
        ViewGroup viewGroup;
        int i4;
        ViewGroup viewGroup2;
        String[] strArr;
        rh2 rh2Var;
        long C1;
        int i5;
        ArrayList arrayList;
        int i6;
        qh2 qh2Var;
        String lowerCase;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        ?? r2;
        CountDownLatch countDownLatch;
        int i7;
        byte b = this.a;
        byte b2 = 26;
        byte b3 = 4;
        byte b4 = 13;
        byte b5 = 11;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                bw1 bw1Var = (bw1) obj4;
                ak7 ak7Var = (ak7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i8 = messages_messages.messages.get(0).id;
                    e97 e97Var = (e97) bw1Var.G6[0].get(i8);
                    ak7Var.a.b(new bi7(ak7Var, i8, bw1Var.l6, (byte) 4));
                    if (e97Var != null) {
                        TLRPC.Message message = e97Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    bw1Var.k(i8, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    bw1Var.D6 = messages_messages.count;
                } else {
                    bw1Var.D6 = 0;
                }
                ak7Var.a.b(new ui7(ak7Var, bw1Var.c(), bw1Var.l6, bw1Var.D6, (byte) 1));
                int i9 = bw1Var.D6;
                if (i9 == 0) {
                    bw1Var.E6 = true;
                    bw1Var.mc(false);
                    return;
                } else {
                    bw1Var.y1.c(2, i9, true);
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
                final ysa ysaVar = (ysa) obj3;
                int[] iArr = (int[]) obj2;
                tea teaVar = (tea) obj;
                int i10 = ChatActivityEnterView.Y7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(ysaVar, j0f.e(40, 40, 3));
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
                    pl.n3(dialog, lvb.w0(null, lvb.s8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        pl.k3(dialog, pl.B(lvb.w0(null, lvb.a7, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f3 = iArr2[0];
                    final float f4 = iArr2[1];
                    float M = pl.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + pl.M(4.0f) + 0.0f;
                    float f5 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    ysaVar.setTranslationX(M2);
                    ysaVar.setTranslationY(f5);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.U7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / pl.M(40.0f);
                    ysaVar.setPivotX(0.0f);
                    ysaVar.setPivotY(0.0f);
                    ysaVar.setScaleX(0.75f);
                    ysaVar.setScaleY(0.75f);
                    ysaVar.getViewTreeObserver().addOnDrawListener(new ly1(ysaVar, teaVar));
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
                    su3 su3Var = axa.q;
                    if (z2) {
                        axaVar = null;
                        f2 = 0.5f;
                    } else {
                        axa axaVar3 = new axa(chatActivityEnterView.q0, su3Var);
                        f2 = 0.5f;
                        axaVar3.m = cq1.k(0.5f, 750.0f, f);
                        axaVar = axaVar3;
                    }
                    boolean z3 = chatActivityEnterView.U7;
                    su3 su3Var2 = axa.r;
                    if (z3) {
                        axaVar2 = null;
                    } else {
                        axa axaVar4 = new axa(chatActivityEnterView.q0, su3Var2);
                        axaVar4.m = cq1.k(f2, 750.0f, f);
                        axaVar2 = axaVar4;
                    }
                    axa axaVar5 = new axa(chatActivityEnterView.q0, axa.v);
                    axaVar5.m = cq1.k(0.0f, 750.0f, f);
                    final byte b6 = 0;
                    axaVar5.a(new tu3() { // from class: ex1
                        @Override // tu3
                        public final void a(axa axaVar6, boolean z4, float f6, float f7) {
                            byte b7 = b6;
                            float f8 = f4;
                            float f9 = f3;
                            ysa ysaVar2 = ysaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b7) {
                                case 0:
                                    int i11 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        ysaVar2.setTranslationX(f9);
                                        ysaVar2.setTranslationY(f8);
                                        wea weaVar = chatActivityEnterView2.q0;
                                        weaVar.getClass();
                                        weaVar.a(false, false, 0.0f);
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
                                    int i12 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        ysaVar2.setTranslationX(f9);
                                        ysaVar2.setTranslationY(f8);
                                        wea weaVar2 = chatActivityEnterView2.q0;
                                        weaVar2.getClass();
                                        weaVar2.a(false, false, 0.0f);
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
                    axa axaVar6 = new axa(ysaVar, axa.o);
                    axaVar6.b = p1f.a(M2, f3 - pl.M(6.0f), M2);
                    axaVar6.c = true;
                    axaVar6.m = cq1.k(f3, 700.0f, 0.75f);
                    axaVar6.h = f3 - pl.M(6.0f);
                    axa axaVar7 = new axa(ysaVar, axa.p);
                    axaVar7.b = p1f.a(f5, f5, pl.M(6.0f) + f4);
                    axaVar7.c = true;
                    axaVar7.m = cq1.k(f4, 700.0f, 0.75f);
                    axaVar7.g = pl.M(6.0f) + f4;
                    axaVar7.b(new ny1(f4, ysaVar));
                    final byte b7 = 1;
                    axaVar7.a(new tu3() { // from class: ex1
                        @Override // tu3
                        public final void a(axa axaVar62, boolean z4, float f6, float f7) {
                            byte b72 = b7;
                            float f8 = f4;
                            float f9 = f3;
                            ysa ysaVar2 = ysaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b72) {
                                case 0:
                                    int i11 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        ysaVar2.setTranslationX(f9);
                                        ysaVar2.setTranslationY(f8);
                                        wea weaVar = chatActivityEnterView2.q0;
                                        weaVar.getClass();
                                        weaVar.a(false, false, 0.0f);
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
                                    int i12 = ChatActivityEnterView.Y7;
                                    if (dialog2.isShowing()) {
                                        ysaVar2.setTranslationX(f9);
                                        ysaVar2.setTranslationY(f8);
                                        wea weaVar2 = chatActivityEnterView2.q0;
                                        weaVar2.getClass();
                                        weaVar2.a(false, false, 0.0f);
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
                    axa axaVar8 = new axa(ysaVar, su3Var);
                    axaVar8.m = cq1.k(scaleX, 1000.0f, 1.0f);
                    axa axaVar9 = new axa(ysaVar, su3Var2);
                    axaVar9.m = cq1.k(scaleX, 1000.0f, 1.0f);
                    ky1Var.l(axaVar, axaVar2, axaVar5, axaVar6, axaVar7, axaVar8, axaVar9);
                    return;
                }
                return;
            case 4:
                int i11 = ChatActivityEnterView.Y7;
                ((ChatActivityEnterView) obj4).E1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                rz4 rz4Var = (rz4) obj3;
                dvc dvcVar = (dvc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.y6 == rz4Var) {
                    chatActivityEnterView2.y6 = null;
                }
                dvcVar.setLanguagePillAlpha(1.0f);
                dvcVar.setLanguageMenuUp(false);
                pl.D2(frameLayout2);
                return;
            case 6:
                o82 o82Var = (o82) obj4;
                Context context = (Context) obj3;
                hvb hvbVar = (hvb) obj;
                long j = o82Var.k0;
                final g11 g11Var = new g11((Object) o82Var, obj2, (byte) 28);
                sc scVar = new sc((byte) 10);
                int i12 = lvb.j5;
                if (hvbVar != null) {
                    w0 = hvbVar.g(i12);
                    i = hvbVar.g(lvb.h5);
                    hvbVar.g(lvb.Aj);
                    hvbVar.g(lvb.Ej);
                    hvbVar.g(lvb.E8);
                    hvbVar.g(lvb.G8);
                    hvbVar.g(lvb.i6);
                    i2 = hvbVar.g(lvb.Ji);
                    i3 = hvbVar.g(lvb.Fi);
                    hvbVar.g(lvb.Hi);
                } else {
                    w0 = lvb.w0(null, i12, false);
                    int w02 = lvb.w0(null, lvb.h5, false);
                    lvb.w0(null, lvb.Aj, false);
                    lvb.w0(null, lvb.Ej, false);
                    lvb.w0(null, lvb.E8, false);
                    lvb.w0(null, lvb.G8, false);
                    lvb.w0(null, lvb.i6, false);
                    int w03 = lvb.w0(null, lvb.Ji, false);
                    int w04 = lvb.w0(null, lvb.Fi, false);
                    lvb.w0(null, lvb.Hi, false);
                    i = w02;
                    i2 = w03;
                    i3 = w04;
                }
                Pattern pattern = rj.a;
                if (context != null) {
                    final int g = (int) kh7.s1(nic.t0).n4.R.g(TimeUnit.SECONDS);
                    final ghd ghdVar = new ghd(context, hvbVar);
                    ((ly0) ghdVar.a).u0 = false;
                    final pw7 pw7Var = new pw7(context, hvbVar);
                    pw7Var.setTextColor(w0);
                    pw7Var.setTextOffset(pl.M(10.0f));
                    pw7Var.setItemCount(5);
                    final ti tiVar = new ti(context, hvbVar);
                    tiVar.setWrapSelectorWheel(true);
                    tiVar.setAllItemsCount(24);
                    tiVar.setItemCount(5);
                    tiVar.setTextColor(w0);
                    tiVar.setTextOffset(-pl.M(10.0f));
                    final ui uiVar = new ui(context, hvbVar);
                    uiVar.setWrapSelectorWheel(true);
                    uiVar.setAllItemsCount(60);
                    uiVar.setItemCount(5);
                    uiVar.setTextColor(w0);
                    uiVar.setTextOffset(-pl.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? iiVar = new ii(context, pw7Var, tiVar, uiVar, (byte) 3);
                    iiVar.setOrientation(1);
                    frameLayout3.addView(iiVar, j0f.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    iiVar.addView(frameLayout4, j0f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(ag6.M0(2131744425, null));
                    textView.setTextColor(w0);
                    zt2.s(textView, 1, 20.0f);
                    frameLayout4.addView(textView, j0f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new q8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    iiVar.addView(linearLayout, j0f.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    jwb.X(textView2, lvb.q5, hvbVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    xb xbVar = new xb(context, (byte) 3);
                    xbVar.setText(ag6.M0(2131744426, null));
                    x6f.b(xbVar, 0.02f, 1.2f);
                    linearLayout.addView(pw7Var, j0f.l(0.5f, 0, rt7.s4));
                    pw7Var.setMinValue(0);
                    pw7Var.setMaxValue(365);
                    pw7Var.setWrapSelectorWheel(false);
                    pw7Var.setFormatter(new jg((byte) 1));
                    mg mgVar = new mg(g, pw7Var, tiVar, uiVar, textView2);
                    pw7Var.setOnValueChangedListener(mgVar);
                    tiVar.setMinValue(0);
                    tiVar.setMaxValue(23);
                    int i13 = i;
                    linearLayout.addView(tiVar, j0f.l(0.2f, 0, rt7.s4));
                    tiVar.setFormatter(new jg((byte) 2));
                    tiVar.setOnValueChangedListener(mgVar);
                    uiVar.setMinValue(0);
                    uiVar.setMaxValue(59);
                    uiVar.setValue(0);
                    uiVar.setFormatter(new jg((byte) 3));
                    linearLayout.addView(uiVar, j0f.l(0.3f, 0, rt7.s4));
                    uiVar.setOnValueChangedListener(mgVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = frameLayout3;
                        i4 = i3;
                        viewGroup2 = iiVar;
                    } else {
                        viewGroup = frameLayout3;
                        long j2 = j * 1000;
                        i4 = i3;
                        viewGroup2 = iiVar;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            uiVar.setValue(calendar.get(12));
                            tiVar.setValue(calendar.get(11));
                            pw7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    rj.g(null, null, 0L, g, 3, pw7Var, tiVar, uiVar);
                    rj.e(textView2, pw7Var, tiVar, uiVar);
                    xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(i2);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(pl.o());
                    xbVar.setBackground(dvb.e(i4, 24.0f));
                    viewGroup2.addView(xbVar, j0f.t(-1, 48, 83, 14, 15, 14, 16));
                    xbVar.setOnClickListener(new View.OnClickListener() { // from class: ng
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            pw7 pw7Var2 = pw7Var;
                            ti tiVar2 = tiVar;
                            ui uiVar2 = uiVar;
                            boolean g2 = rj.g(null, null, 0L, j3, 3, pw7Var2, tiVar2, uiVar2);
                            rj.e(textView2, pw7Var2, tiVar2, uiVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, pw7Var2.getValue());
                            calendar2.set(11, tiVar2.getValue());
                            calendar2.set(12, uiVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            g11Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((ly0) ghdVar.a).w0.run();
                        }
                    });
                    viewGroup2.addView(textView2, j0f.t(-1, -2, 83, 14, 0, 14, 16));
                    ly0 ly0Var = (ly0) ghdVar.a;
                    ly0Var.N = viewGroup;
                    ly0Var.show();
                    ly0Var.setOnDismissListener(new h5(scVar, zArr, (byte) 3));
                    ly0Var.o0(i13);
                    ly0Var.G(i13);
                    return;
                }
                return;
            case 7:
                ((j92) obj4).K.e5((kl0) obj3, (TL_iv.PageBlock) obj2);
                ((ny5) obj).v();
                return;
            case 8:
                ((cc2) obj4).b0((qd[]) obj3, (TLRPC.Chat) obj2, (ah5) obj);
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
                te teVar = (te) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    teVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rh2Var2.getParentActivity());
                String M0 = ag6.M0(R.string.AppName, "AppName");
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.a0(null, null, 2131754343, bjc.r(user));
                alertDialog$Builder.j(ag6.M0(2131747505, "OK"), new se1(teVar, b2));
                alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
                rh2Var2.showDialog(qdVar);
                return;
            case 11:
                qh2 qh2Var2 = (qh2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                rh2 rh2Var3 = qh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    pl.e3(new ze7((Object) qh2Var2, (Object) new ArrayList(), (Object) new lm6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = ag6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i14 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i14];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList4 = new ArrayList();
                String[] strArr3 = strArr2;
                lm6 lm6Var = new lm6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i15 = 0;
                    while (i15 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i15);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            C1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                C1 = e97.C1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                rh2Var = rh2Var3;
                                qh2Var = qh2Var2;
                                i6 = i15;
                                arrayList = arrayList2;
                                i5 = size;
                                i15 = i6 + 1;
                                strArr3 = strArr;
                                rh2Var3 = rh2Var;
                                qh2Var2 = qh2Var;
                                arrayList2 = arrayList;
                                size = i5;
                            }
                        }
                        if (C1 > 0) {
                            rh2Var = rh2Var3;
                            TLRPC.User X1 = rh2Var.getMessagesController().X1(Long.valueOf(C1));
                            if (X1.id != rh2Var.getUserConfig().e()) {
                                String lowerCase3 = bjc.r(X1).toLowerCase();
                                String p = bjc.p(X1);
                                String str5 = X1.first_name;
                                i6 = i15;
                                str3 = X1.last_name;
                                str = str5;
                                lowerCase = lowerCase3;
                                qh2Var = qh2Var2;
                                str2 = p;
                                z = false;
                            }
                            qh2Var = qh2Var2;
                            i6 = i15;
                            arrayList = arrayList2;
                            i5 = size;
                            i15 = i6 + 1;
                            strArr3 = strArr;
                            rh2Var3 = rh2Var;
                            qh2Var2 = qh2Var;
                            arrayList2 = arrayList;
                            size = i5;
                        } else {
                            rh2Var = rh2Var3;
                            TLRPC.Chat M02 = rh2Var.getMessagesController().M0(Long.valueOf(-C1));
                            lowerCase = M02.title.toLowerCase();
                            z = false;
                            String K = ne2.K(M02, false);
                            str = M02.title;
                            qh2Var = qh2Var2;
                            str2 = K;
                            i6 = i15;
                            str3 = null;
                        }
                        arrayList = arrayList2;
                        i5 = size;
                        String S02 = ag6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i16 = 0;
                        while (true) {
                            if (i16 < i14) {
                                boolean z5 = z4;
                                String str6 = strArr[i16];
                                if (lowerCase.startsWith(str6) || io9.s(" ", str6, lowerCase) || (S02 != null && (S02.startsWith(str6) || io9.s(" ", str6, S02)))) {
                                    str4 = lowerCase;
                                    r2 = 1;
                                } else if (str2 == null || !str2.startsWith(str6)) {
                                    str4 = lowerCase;
                                    r2 = z5;
                                } else {
                                    str4 = lowerCase;
                                    r2 = 2;
                                }
                                if (r2 != 0) {
                                    if (r2 == 1) {
                                        arrayList5.add(pl.s0(str, str3, str6));
                                    } else {
                                        arrayList5.add(pl.s0(a10.i("@", str2), null, "@" + str6));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i16++;
                                    z4 = r2;
                                    lowerCase = str4;
                                }
                            }
                        }
                        i15 = i6 + 1;
                        strArr3 = strArr;
                        rh2Var3 = rh2Var;
                        qh2Var2 = qh2Var;
                        arrayList2 = arrayList;
                        size = i5;
                    }
                }
                rh2 rh2Var4 = rh2Var3;
                String[] strArr4 = strArr3;
                qh2 qh2Var3 = qh2Var2;
                if (arrayList3 != null) {
                    for (int i17 = 0; i17 < arrayList3.size(); i17++) {
                        TLRPC.User X12 = rh2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i17)).user_id));
                        if (X12.id != rh2Var4.getUserConfig().e()) {
                            String lowerCase4 = bjc.r(X12).toLowerCase();
                            String S03 = ag6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i18 = 0;
                            while (true) {
                                if (i18 < i14) {
                                    String str7 = strArr4[i18];
                                    if (lowerCase4.startsWith(str7) || io9.s(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || io9.s(" ", str7, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = bjc.p(X12);
                                        if (p2 != null && p2.startsWith(str7)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(pl.s0(X12.first_name, X12.last_name, str7));
                                        } else {
                                            arrayList5.add(pl.s0("@" + bjc.p(X12), null, "@" + str7));
                                        }
                                        arrayList4.add(X12);
                                        lm6Var.k(X12.id, X12);
                                    } else {
                                        i18++;
                                    }
                                }
                            }
                        }
                    }
                }
                pl.e3(new ze7((Object) qh2Var3, (Object) arrayList4, (Object) lm6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                qe3 qe3Var = (qe3) obj4;
                rb0 rb0Var = (rb0) obj3;
                String str8 = rb0Var.a;
                wcc wccVar = (wcc) obj2;
                pa0 pa0Var = (pa0) obj;
                qe3Var.getClass();
                Logger logger = qe3.f;
                try {
                    qcc a = qe3Var.c.a(str8);
                    if (a == null) {
                        String str9 = "Transport backend '" + str8 + "' is not registered";
                        logger.warning(str9);
                        wccVar.a(new IllegalArgumentException(str9));
                    } else {
                        qe3Var.e.f(new bw2(qe3Var, rb0Var, ((ue1) a).a(pa0Var), b3));
                        wccVar.a(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    wccVar.a(e);
                    return;
                }
            case 13:
                teb tebVar = (teb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.r0((float[]) obj4, (oo3) obj3, tebVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    ef4.e("Dictation: tinyasr: transcription failed", th);
                    pl.e3(new ui3(zArr2, tebVar, b4));
                    return;
                }
            case 14:
                DictationAsr.O((String) obj4, (boolean[]) obj3, (eac) obj2, (oo3) obj);
                return;
            case 15:
                p34 p34Var = (p34) obj4;
                qd[] qdVarArr = (qd[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                ghd ghdVar2 = (ghd) obj;
                try {
                    qdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                qdVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    l11.u(((s34) p34Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((ly0) ghdVar2.a).w0.run();
                    return;
                }
                return;
            case 16:
                m44 m44Var = (m44) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = m44Var.s;
                n44 n44Var = m44Var.x;
                if (n44Var.N == m44Var.b) {
                    n44Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(m44Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i19);
                            if (m44Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                        }
                        if (size2 != arrayList7.size()) {
                            m44Var.f.put(arrayList7, n44Var.O);
                            if (size2 == 0) {
                                m44Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                lf4 lf4Var = (lf4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                lf4Var.getClass();
                ThreadLocal threadLocal = lf4.k;
                long currentTimeMillis = System.currentTimeMillis();
                lf4Var.c();
                boolean z6 = arrayList8.size() > 1;
                if (z6) {
                    threadLocal.set(new HashSet());
                }
                for (int i20 = 0; i20 < arrayList8.size(); i20++) {
                    try {
                        ((e97) arrayList8.get(i20)).K(false);
                    } catch (Throwable th2) {
                        try {
                            ef4.g(th2, true);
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
                lf4 lf4Var2 = (lf4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                lf4Var2.getClass();
                try {
                    lf4Var2.c();
                    kf4 kf4Var = new kf4();
                    for (int i21 = 0; i21 < arrayList9.size(); i21++) {
                        kf4 f6 = lf4Var2.f(((u61) arrayList9.get(i21)).a, kf4Var);
                        if (f6 != null) {
                            long j3 = f6.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f6.a, arrayList10);
                                }
                                ((u61) arrayList9.get(i21)).d = f6.c == 23;
                                arrayList10.add((u61) arrayList9.get(i21));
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
                ((ag4) obj4).s((String) obj3, (String) obj2, (ycb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((rl3) obj4).Q4(((Integer) obj3).intValue());
                pl.f3(new vh4((ty1) obj2, (e) obj, b5), 200L);
                return;
            case 22:
                b();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((v65) obj3).close();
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
                o95 o95Var = (o95) obj4;
                b61 b61Var = (b61) obj3;
                int[] iArr3 = (int[]) obj2;
                b61 b61Var2 = (b61) obj;
                boolean a2 = o95Var.a();
                b61Var.setText(ag6.M0(iArr3[0] == 2 ? 2131742503 : 2131742760, null));
                b61Var.setEnabled((a2 || o95Var.d || ((i7 = iArr3[0]) != 1 && i7 != 2)) ? false : true);
                b61Var2.setEnabled((a2 || o95Var.d) ? false : true);
                return;
        }
    }

    public /* synthetic */ dp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
