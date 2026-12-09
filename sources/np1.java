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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ np1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        zq4 zq4Var = (zq4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        glc glcVar = (glc) this.e;
        int i = -1;
        zq4Var.q2 = -1;
        e eVar = zq4Var.n1;
        zi4.x0(tL_error, eVar, m41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            zq4Var.c2.a(false);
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
        if (zq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().k3(true, new r71((Object) zq4Var, (Object) glcVar, i, (byte) 2));
            return;
        }
        if (zq4Var.R1 != null) {
            eVar.getMessagesController().F(zq4Var.P1, true);
        }
        zq4Var.r2 = true;
        zq4Var.dismiss();
        glcVar.a(Integer.valueOf(i));
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        u11 u11Var = (u11) this.c;
        de deVar = (de) this.e;
        if (eVar != null && tL_error != null) {
            m41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof kw1) && tL_error == null) {
            ((kw1) eVar).Ec();
        }
        u11Var.c(false);
        deVar.dismiss();
    }

    private final void c() {
        c85 c85Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            glc glcVar = (glc) cVar.q.remove(wallettransaction);
            if (glcVar != null) {
                glcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (c85Var = cVar.o) != null) {
                c85Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        u75 u75Var = (u75) this.c;
        String str = (String) this.d;
        ea5 ea5Var = (ea5) this.e;
        if (bArr == null) {
            u75Var.a(str);
        } else {
            ea5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        ma5 ma5Var = (ma5) this.b;
        h85 h85Var = (h85) this.c;
        ia5 ia5Var = (ia5) this.d;
        u75 u75Var = (u75) this.e;
        try {
            jSONObject = WalletEngine2.signData(h85Var, ia5Var.a, ia5Var.h, ia5Var.g, new JSONObject(ia5Var.k), ma5.n(ia5Var.a.manifest.url), ma5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = ma5.h("sign data", e);
            jSONObject = null;
        }
        bm.f3(new lf7((Object) ma5Var, (Object) ia5Var, (Object) h85Var, (Object) u75Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void f() {
        ((ma5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (j82) this.e);
    }

    private final void g() {
        ma5 ma5Var = (ma5) this.b;
        ha5 ha5Var = (ha5) this.c;
        gm3 gm3Var = (gm3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = ma5Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        byte[] bArr = E == null ? null : (byte[]) E.clone();
        u75 u75Var = new u75(ha5Var, gm3Var, (byte) 3);
        if (y == null || bArr == null) {
            u75Var.a("Wallet is not ready");
        } else {
            cVar.F(true, false, false, new m95(ma5Var, (Object) u75Var, (TLObject) tonconnectsession, y, bArr, (Object) ha5Var, (byte) 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0170, code lost:
    
        if (r4 != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x017f, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v17, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r27v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ui] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        char c;
        float f2;
        fya fyaVar;
        fya fyaVar2;
        float f3;
        int x0;
        int i;
        int i2;
        int i3;
        vc vcVar;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        String[] strArr;
        ai2 ai2Var;
        long C1;
        int i4;
        ArrayList arrayList;
        int i5;
        zh2 zh2Var;
        String lowerCase;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        ?? r2;
        CountDownLatch countDownLatch;
        int i6;
        byte b = this.a;
        byte b2 = 26;
        byte b3 = 4;
        byte b4 = 14;
        byte b5 = 12;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                kw1 kw1Var = (kw1) obj4;
                ml7 ml7Var = (ml7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i7 = messages_messages.messages.get(0).id;
                    pa7 pa7Var = (pa7) kw1Var.G6[0].get(i7);
                    ml7Var.a.b(new nj7(ml7Var, i7, kw1Var.l6, (byte) 4));
                    if (pa7Var != null) {
                        TLRPC.Message message = pa7Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    kw1Var.k(i7, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    kw1Var.D6 = messages_messages.count;
                } else {
                    kw1Var.D6 = 0;
                }
                ml7Var.a.b(new hk7(ml7Var, kw1Var.c(), kw1Var.l6, kw1Var.D6, (byte) 1));
                int i8 = kw1Var.D6;
                if (i8 == 0) {
                    kw1Var.E6 = true;
                    kw1Var.nc(false);
                    return;
                } else {
                    kw1Var.y1.c(2, i8, true);
                    kw1Var.W9();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                byte b6 = 0;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                n63 n63Var = (n63) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new eq1(n63Var, b6));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(t63.f);
                ofFloat.start();
                return;
            case 2:
                ((kw1) obj4).y9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final iua iuaVar = (iua) obj3;
                int[] iArr = (int[]) obj2;
                zfa zfaVar = (zfa) obj;
                int i9 = ChatActivityEnterView.W7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(iuaVar, k1f.e(40, 40, 3));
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
                    bm.o3(dialog, nwb.x0(null, nwb.s8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        bm.l3(dialog, bm.B(nwb.x0(null, nwb.a7, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    float f5 = iArr2[1];
                    float M = bm.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + bm.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    iuaVar.setTranslationX(M2);
                    iuaVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.S7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / bm.M(40.0f);
                    iuaVar.setPivotX(0.0f);
                    iuaVar.setPivotY(0.0f);
                    iuaVar.setScaleX(0.75f);
                    iuaVar.setScaleY(0.75f);
                    iuaVar.getViewTreeObserver().addOnDrawListener(new vy1(iuaVar, zfaVar));
                    dialog.show();
                    if (chatActivityEnterView.S7) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.q0.setAlpha(f);
                    uy1 uy1Var = chatActivityEnterView.r0;
                    boolean z2 = chatActivityEnterView.S7;
                    av3 av3Var = fya.q;
                    if (z2) {
                        c = 4;
                        f2 = 0.5f;
                        fyaVar = null;
                    } else {
                        c = 4;
                        fya fyaVar3 = new fya(chatActivityEnterView.q0, av3Var);
                        f2 = 0.5f;
                        fyaVar3.m = nq1.l(0.5f, 750.0f, f);
                        fyaVar = fyaVar3;
                    }
                    boolean z3 = chatActivityEnterView.S7;
                    av3 av3Var2 = fya.r;
                    if (z3) {
                        f3 = f5;
                        fyaVar2 = null;
                    } else {
                        f3 = f5;
                        fyaVar2 = new fya(chatActivityEnterView.q0, av3Var2);
                        fyaVar2.m = nq1.l(f2, 750.0f, f);
                    }
                    fya fyaVar4 = new fya(chatActivityEnterView.q0, fya.v);
                    fyaVar4.m = nq1.l(0.0f, 750.0f, f);
                    final byte b7 = 0;
                    final float f7 = f3;
                    fyaVar4.a(new bv3() { // from class: nx1
                        @Override // bv3
                        public final void a(fya fyaVar5, boolean z4, float f8, float f9) {
                            byte b8 = b7;
                            float f10 = f7;
                            float f11 = f4;
                            iua iuaVar2 = iuaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b8) {
                                case 0:
                                    int i10 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        iuaVar2.setTranslationX(f11);
                                        iuaVar2.setTranslationY(f10);
                                        cga cgaVar = chatActivityEnterView2.q0;
                                        cgaVar.getClass();
                                        cgaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new wy1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i11 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        iuaVar2.setTranslationX(f11);
                                        iuaVar2.setTranslationY(f10);
                                        cga cgaVar2 = chatActivityEnterView2.q0;
                                        cgaVar2.getClass();
                                        cgaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new wy1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    fya fyaVar5 = new fya(iuaVar, fya.o);
                    fyaVar5.b = r2f.a(M2, f4 - bm.M(6.0f), M2);
                    fyaVar5.c = true;
                    fyaVar5.m = nq1.l(f4, 700.0f, 0.75f);
                    fyaVar5.h = f4 - bm.M(6.0f);
                    fya fyaVar6 = new fya(iuaVar, fya.p);
                    fyaVar6.b = r2f.a(f6, f6, bm.M(6.0f) + f7);
                    fyaVar6.c = true;
                    fyaVar6.m = nq1.l(f7, 700.0f, 0.75f);
                    fyaVar6.g = bm.M(6.0f) + f7;
                    fyaVar6.b(new xy1(f7, iuaVar));
                    final byte b8 = 1;
                    fyaVar6.a(new bv3() { // from class: nx1
                        @Override // bv3
                        public final void a(fya fyaVar52, boolean z4, float f8, float f9) {
                            byte b82 = b8;
                            float f10 = f7;
                            float f11 = f4;
                            iua iuaVar2 = iuaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b82) {
                                case 0:
                                    int i10 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        iuaVar2.setTranslationX(f11);
                                        iuaVar2.setTranslationY(f10);
                                        cga cgaVar = chatActivityEnterView2.q0;
                                        cgaVar.getClass();
                                        cgaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new wy1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i11 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        iuaVar2.setTranslationX(f11);
                                        iuaVar2.setTranslationY(f10);
                                        cga cgaVar2 = chatActivityEnterView2.q0;
                                        cgaVar2.getClass();
                                        cgaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new wy1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    fya fyaVar7 = new fya(iuaVar, av3Var);
                    fyaVar7.m = nq1.l(scaleX, 1000.0f, 1.0f);
                    fya fyaVar8 = new fya(iuaVar, av3Var2);
                    fyaVar8.m = nq1.l(scaleX, 1000.0f, 1.0f);
                    fya[] fyaVarArr = new fya[7];
                    fyaVarArr[0] = fyaVar;
                    fyaVarArr[1] = fyaVar2;
                    fyaVarArr[2] = fyaVar4;
                    fyaVarArr[3] = fyaVar5;
                    fyaVarArr[c] = fyaVar6;
                    fyaVarArr[5] = fyaVar7;
                    fyaVarArr[6] = fyaVar8;
                    uy1Var.l(fyaVarArr);
                    return;
                }
                return;
            case 4:
                int i10 = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj4).E1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                w05 w05Var = (w05) obj3;
                dwc dwcVar = (dwc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.w6 == w05Var) {
                    chatActivityEnterView2.w6 = null;
                }
                dwcVar.setLanguagePillAlpha(1.0f);
                dwcVar.setLanguageMenuUp(false);
                bm.E2(frameLayout2);
                return;
            case 6:
                x82 x82Var = (x82) obj4;
                Context context = (Context) obj3;
                iwb iwbVar = (iwb) obj;
                long j = x82Var.k0;
                final q11 q11Var = new q11((Object) x82Var, obj2, (byte) 28);
                vc vcVar2 = new vc((byte) 10);
                int i11 = nwb.j5;
                if (iwbVar != null) {
                    x0 = iwbVar.g(i11);
                    i = iwbVar.g(nwb.h5);
                    iwbVar.g(nwb.yj);
                    iwbVar.g(nwb.Cj);
                    iwbVar.g(nwb.E8);
                    iwbVar.g(nwb.G8);
                    iwbVar.g(nwb.i6);
                    i2 = iwbVar.g(nwb.Hi);
                    i3 = iwbVar.g(nwb.Di);
                    iwbVar.g(nwb.Fi);
                } else {
                    x0 = nwb.x0(null, i11, false);
                    int x02 = nwb.x0(null, nwb.h5, false);
                    nwb.x0(null, nwb.yj, false);
                    nwb.x0(null, nwb.Cj, false);
                    nwb.x0(null, nwb.E8, false);
                    nwb.x0(null, nwb.G8, false);
                    nwb.x0(null, nwb.i6, false);
                    int x03 = nwb.x0(null, nwb.Hi, false);
                    int x04 = nwb.x0(null, nwb.Di, false);
                    nwb.x0(null, nwb.Fi, false);
                    i = x02;
                    i2 = x03;
                    i3 = x04;
                }
                Pattern pattern = dk.a;
                if (context != null) {
                    int i12 = i2;
                    final int g = (int) xi7.s1(njc.t0).n4.R.g(TimeUnit.SECONDS);
                    final oo6 oo6Var = new oo6(context, iwbVar);
                    ((vy0) oo6Var.a).u0 = false;
                    final by7 by7Var = new by7(context, iwbVar);
                    by7Var.setTextColor(x0);
                    by7Var.setTextOffset(bm.M(10.0f));
                    by7Var.setItemCount(5);
                    final fj fjVar = new fj(context, iwbVar);
                    fjVar.setWrapSelectorWheel(true);
                    fjVar.setAllItemsCount(24);
                    fjVar.setItemCount(5);
                    fjVar.setTextColor(x0);
                    fjVar.setTextOffset(-bm.M(10.0f));
                    final gj gjVar = new gj(context, iwbVar);
                    gjVar.setWrapSelectorWheel(true);
                    gjVar.setAllItemsCount(60);
                    gjVar.setItemCount(5);
                    gjVar.setTextColor(x0);
                    gjVar.setTextOffset(-bm.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? uiVar = new ui(context, by7Var, fjVar, gjVar, (byte) 3);
                    uiVar.setOrientation(1);
                    frameLayout3.addView(uiVar, k1f.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    uiVar.addView(frameLayout4, k1f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(kh6.M0(2131744417, null));
                    textView.setTextColor(x0);
                    lu2.s(textView, 1, 20.0f);
                    frameLayout4.addView(textView, k1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new r8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    uiVar.addView(linearLayout, k1f.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    lxb.X(textView2, nwb.q5, iwbVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 3);
                    acVar.setText(kh6.M0(2131744418, null));
                    w7f.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(by7Var, k1f.l(0.5f, 0, dv7.s4));
                    by7Var.setMinValue(0);
                    by7Var.setMaxValue(365);
                    by7Var.setWrapSelectorWheel(false);
                    by7Var.setFormatter(new vg((byte) 1));
                    yg ygVar = new yg(g, by7Var, fjVar, gjVar, textView2);
                    by7Var.setOnValueChangedListener(ygVar);
                    fjVar.setMinValue(0);
                    fjVar.setMaxValue(23);
                    linearLayout.addView(fjVar, k1f.l(0.2f, 0, dv7.s4));
                    fjVar.setFormatter(new vg((byte) 2));
                    fjVar.setOnValueChangedListener(ygVar);
                    gjVar.setMinValue(0);
                    gjVar.setMaxValue(59);
                    gjVar.setValue(0);
                    gjVar.setFormatter(new vg((byte) 3));
                    linearLayout.addView(gjVar, k1f.l(0.3f, 0, dv7.s4));
                    gjVar.setOnValueChangedListener(ygVar);
                    if (j <= 0 || j == 2147483646) {
                        vcVar = vcVar2;
                        viewGroup = uiVar;
                        viewGroup2 = frameLayout3;
                    } else {
                        vcVar = vcVar2;
                        long j2 = j * 1000;
                        viewGroup = uiVar;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        viewGroup2 = frameLayout3;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            gjVar.setValue(calendar.get(12));
                            fjVar.setValue(calendar.get(11));
                            by7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    dk.g(null, null, 0L, g, 3, by7Var, fjVar, gjVar);
                    dk.e(textView2, by7Var, fjVar, gjVar);
                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(i12);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(bm.o());
                    acVar.setBackground(ewb.e(i3, 24.0f));
                    viewGroup.addView(acVar, k1f.t(-1, 48, 83, 14, 15, 14, 16));
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: zg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            by7 by7Var2 = by7Var;
                            fj fjVar2 = fjVar;
                            gj gjVar2 = gjVar;
                            boolean g2 = dk.g(null, null, 0L, j3, 3, by7Var2, fjVar2, gjVar2);
                            dk.e(textView2, by7Var2, fjVar2, gjVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, by7Var2.getValue());
                            calendar2.set(11, fjVar2.getValue());
                            calendar2.set(12, gjVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            q11Var.A((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((vy0) oo6Var.a).w0.run();
                        }
                    });
                    viewGroup.addView(textView2, k1f.t(-1, -2, 83, 14, 0, 14, 16));
                    vy0 vy0Var = (vy0) oo6Var.a;
                    vy0Var.N = viewGroup2;
                    vy0Var.show();
                    vy0Var.setOnDismissListener(new h5(vcVar, zArr, (byte) 3));
                    vy0Var.o0(i);
                    vy0Var.H(i);
                    return;
                }
                return;
            case 7:
                ((s92) obj4).K.f5((vl0) obj3, (TL_iv.PageBlock) obj2);
                ((wz5) obj).v();
                return;
            case 8:
                ((mc2) obj4).b0((de[]) obj3, (TLRPC.Chat) obj2, (ki5) obj);
                return;
            case 9:
                pf2 pf2Var = (pf2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                pf2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    pf2Var.f0(twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                ai2 ai2Var2 = (ai2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ff ffVar = (ff) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ffVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ai2Var2.getParentActivity());
                String M0 = kh6.M0(R.string.AppName, "AppName");
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = kh6.a0(null, null, 2131754343, bkc.r(user));
                alertDialog$Builder.j(kh6.M0(2131747497, "OK"), new cf1(ffVar, b2));
                alertDialog$Builder.g(kh6.M0(2131752563, "Cancel"), null);
                ai2Var2.showDialog(deVar);
                return;
            case 11:
                zh2 zh2Var2 = (zh2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ai2 ai2Var3 = zh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    bm.f3(new ig7((Object) zh2Var2, (Object) new ArrayList(), (Object) new wn6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = kh6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i13 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i13];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList4 = new ArrayList();
                String[] strArr3 = strArr2;
                wn6 wn6Var = new wn6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i14 = 0;
                    while (i14 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i14);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            C1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                C1 = pa7.C1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                ai2Var = ai2Var3;
                                zh2Var = zh2Var2;
                                i5 = i14;
                                arrayList = arrayList2;
                                i4 = size;
                                i14 = i5 + 1;
                                strArr3 = strArr;
                                ai2Var3 = ai2Var;
                                zh2Var2 = zh2Var;
                                arrayList2 = arrayList;
                                size = i4;
                            }
                        }
                        if (C1 > 0) {
                            ai2Var = ai2Var3;
                            TLRPC.User X1 = ai2Var.getMessagesController().X1(Long.valueOf(C1));
                            if (X1.id != ai2Var.getUserConfig().e()) {
                                String lowerCase3 = bkc.r(X1).toLowerCase();
                                String p = bkc.p(X1);
                                String str5 = X1.first_name;
                                i5 = i14;
                                str3 = X1.last_name;
                                str = str5;
                                lowerCase = lowerCase3;
                                zh2Var = zh2Var2;
                                str2 = p;
                                z = false;
                            }
                            zh2Var = zh2Var2;
                            i5 = i14;
                            arrayList = arrayList2;
                            i4 = size;
                            i14 = i5 + 1;
                            strArr3 = strArr;
                            ai2Var3 = ai2Var;
                            zh2Var2 = zh2Var;
                            arrayList2 = arrayList;
                            size = i4;
                        } else {
                            ai2Var = ai2Var3;
                            TLRPC.Chat M02 = ai2Var.getMessagesController().M0(Long.valueOf(-C1));
                            lowerCase = M02.title.toLowerCase();
                            z = false;
                            String K = we2.K(M02, false);
                            str = M02.title;
                            zh2Var = zh2Var2;
                            str2 = K;
                            i5 = i14;
                            str3 = null;
                        }
                        arrayList = arrayList2;
                        i4 = size;
                        String S02 = kh6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i15 = 0;
                        while (true) {
                            if (i15 < i13) {
                                boolean z5 = z4;
                                String str6 = strArr[i15];
                                if (lowerCase.startsWith(str6) || op9.t(" ", str6, lowerCase) || (S02 != null && (S02.startsWith(str6) || op9.t(" ", str6, S02)))) {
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
                                        arrayList5.add(bm.s0(str, str3, str6));
                                    } else {
                                        arrayList5.add(bm.s0(k10.i("@", str2), null, "@" + str6));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i15++;
                                    z4 = r2;
                                    lowerCase = str4;
                                }
                            }
                        }
                        i14 = i5 + 1;
                        strArr3 = strArr;
                        ai2Var3 = ai2Var;
                        zh2Var2 = zh2Var;
                        arrayList2 = arrayList;
                        size = i4;
                    }
                }
                ai2 ai2Var4 = ai2Var3;
                String[] strArr4 = strArr3;
                zh2 zh2Var3 = zh2Var2;
                if (arrayList3 != null) {
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        TLRPC.User X12 = ai2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i16)).user_id));
                        if (X12.id != ai2Var4.getUserConfig().e()) {
                            String lowerCase4 = bkc.r(X12).toLowerCase();
                            String S03 = kh6.D0().S0(lowerCase4, true, false);
                            if (lowerCase4.equals(S03)) {
                                S03 = null;
                            }
                            char c2 = 0;
                            int i17 = 0;
                            while (true) {
                                if (i17 < i13) {
                                    String str7 = strArr4[i17];
                                    if (lowerCase4.startsWith(str7) || op9.t(" ", str7, lowerCase4) || (S03 != null && (S03.startsWith(str7) || op9.t(" ", str7, S03)))) {
                                        c2 = 1;
                                    } else {
                                        String p2 = bkc.p(X12);
                                        if (p2 != null && p2.startsWith(str7)) {
                                            c2 = 2;
                                        }
                                    }
                                    if (c2 != 0) {
                                        if (c2 == 1) {
                                            arrayList5.add(bm.s0(X12.first_name, X12.last_name, str7));
                                        } else {
                                            arrayList5.add(bm.s0("@" + bkc.p(X12), null, "@" + str7));
                                        }
                                        arrayList4.add(X12);
                                        wn6Var.k(X12.id, X12);
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                    }
                }
                bm.f3(new ig7((Object) zh2Var3, (Object) arrayList4, (Object) wn6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                bf3 bf3Var = (bf3) obj4;
                bc0 bc0Var = (bc0) obj3;
                String str8 = bc0Var.a;
                vdc vdcVar = (vdc) obj2;
                za0 za0Var = (za0) obj;
                bf3Var.getClass();
                Logger logger = bf3.f;
                try {
                    qdc a = bf3Var.c.a(str8);
                    if (a == null) {
                        String str9 = "Transport backend '" + str8 + "' is not registered";
                        logger.warning(str9);
                        vdcVar.a(new IllegalArgumentException(str9));
                    } else {
                        bf3Var.e.f(new lw2(bf3Var, bc0Var, ((ef1) a).a(za0Var), b3));
                        vdcVar.a(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    vdcVar.a(e);
                    return;
                }
            case 13:
                xfb xfbVar = (xfb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.r0((float[]) obj4, (xo3) obj3, xfbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    mf4.e("Dictation: tinyasr: transcription failed", th);
                    bm.f3(new gg3(zArr2, xfbVar, b4));
                    return;
                }
            case 14:
                DictationAsr.O((String) obj4, (boolean[]) obj3, (ebc) obj2, (xo3) obj);
                return;
            case 15:
                x34 x34Var = (x34) obj4;
                de[] deVarArr = (de[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                oo6 oo6Var2 = (oo6) obj;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    v11.u(((a44) x34Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((vy0) oo6Var2.a).w0.run();
                    return;
                }
                return;
            case 16:
                u44 u44Var = (u44) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = u44Var.s;
                v44 v44Var = u44Var.x;
                if (v44Var.N == u44Var.b) {
                    v44Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(u44Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i18 = 0; i18 < size3; i18++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i18);
                            if (u44Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                        }
                        if (size2 != arrayList7.size()) {
                            u44Var.f.put(arrayList7, v44Var.O);
                            if (size2 == 0) {
                                u44Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                tf4 tf4Var = (tf4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                tf4Var.getClass();
                ThreadLocal threadLocal = tf4.k;
                long currentTimeMillis = System.currentTimeMillis();
                tf4Var.c();
                boolean z6 = arrayList8.size() > 1;
                if (z6) {
                    threadLocal.set(new HashSet());
                }
                for (int i19 = 0; i19 < arrayList8.size(); i19++) {
                    try {
                        ((pa7) arrayList8.get(i19)).K(false);
                    } catch (Throwable th2) {
                        try {
                            mf4.g(th2, true);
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
                tf4 tf4Var2 = (tf4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                tf4Var2.getClass();
                try {
                    tf4Var2.c();
                    sf4 sf4Var = new sf4();
                    for (int i20 = 0; i20 < arrayList9.size(); i20++) {
                        sf4 f8 = tf4Var2.f(((e71) arrayList9.get(i20)).a, sf4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList10);
                                }
                                ((e71) arrayList9.get(i20)).d = f8.c == 23;
                                arrayList10.add((e71) arrayList9.get(i20));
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
                ((ig4) obj4).s((String) obj3, (String) obj2, (deb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((bm3) obj4).Q4(((Integer) obj3).intValue());
                bm.g3(new di4((xx1) obj2, (e) obj, b5), 200L);
                return;
            case 22:
                b();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((h85) obj3).close();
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
                za5 za5Var = (za5) obj4;
                l61 l61Var = (l61) obj3;
                int[] iArr3 = (int[]) obj2;
                l61 l61Var2 = (l61) obj;
                boolean a2 = za5Var.a();
                l61Var.setText(kh6.M0(iArr3[0] == 2 ? 2131742495 : 2131742752, null));
                l61Var.setEnabled((a2 || za5Var.d || ((i6 = iArr3[0]) != 1 && i6 != 2)) ? false : true);
                l61Var2.setEnabled((a2 || za5Var.d) ? false : true);
                return;
        }
    }

    public /* synthetic */ np1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
