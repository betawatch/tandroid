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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        xq4 xq4Var = (xq4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        xkc xkcVar = (xkc) this.e;
        int i = -1;
        xq4Var.q2 = -1;
        e eVar = xq4Var.n1;
        yi4.y0(tL_error, eVar, m41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            xq4Var.c2.a(false);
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
        if (xq4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().k3(true, new r71((Object) xq4Var, (Object) xkcVar, i, (byte) 2));
            return;
        }
        if (xq4Var.R1 != null) {
            eVar.getMessagesController().F(xq4Var.P1, true);
        }
        xq4Var.r2 = true;
        xq4Var.dismiss();
        xkcVar.a(Integer.valueOf(i));
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        u11 u11Var = (u11) this.c;
        ce ceVar = (ce) this.e;
        if (eVar != null && tL_error != null) {
            m41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof hw1) && tL_error == null) {
            ((hw1) eVar).Fc();
        }
        u11Var.c(false);
        ceVar.dismiss();
    }

    private final void c() {
        b85 b85Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            xkc xkcVar = (xkc) cVar.q.remove(wallettransaction);
            if (xkcVar != null) {
                xkcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (b85Var = cVar.o) != null) {
                b85Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        t75 t75Var = (t75) this.c;
        String str = (String) this.d;
        da5 da5Var = (da5) this.e;
        if (bArr == null) {
            t75Var.a(str);
        } else {
            da5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        la5 la5Var = (la5) this.b;
        g85 g85Var = (g85) this.c;
        ha5 ha5Var = (ha5) this.d;
        t75 t75Var = (t75) this.e;
        try {
            jSONObject = WalletEngine2.signData(g85Var, ha5Var.a, ha5Var.h, ha5Var.g, new JSONObject(ha5Var.k), la5.n(ha5Var.a.manifest.url), la5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = la5.h("sign data", e);
            jSONObject = null;
        }
        am.f3(new ze7((Object) la5Var, (Object) ha5Var, (Object) g85Var, (Object) t75Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void f() {
        ((la5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (g82) this.e);
    }

    private final void g() {
        la5 la5Var = (la5) this.b;
        ga5 ga5Var = (ga5) this.c;
        fm3 fm3Var = (fm3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = la5Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        byte[] bArr = E == null ? null : (byte[]) E.clone();
        t75 t75Var = new t75(ga5Var, fm3Var, (byte) 3);
        if (y == null || bArr == null) {
            t75Var.a("Wallet is not ready");
        } else {
            cVar.F(true, false, false, new l95(la5Var, (Object) t75Var, (TLObject) tonconnectsession, y, bArr, (Object) ga5Var, (byte) 1));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0170, code lost:
    
        if (r5 != false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x017f, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v18, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ti] */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        char c;
        float f2;
        zxa zxaVar;
        float f3;
        zxa zxaVar2;
        int x0;
        int i;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        String[] strArr;
        zh2 zh2Var;
        yh2 yh2Var;
        int i5;
        int i6;
        long C1;
        yh2 yh2Var2;
        String lowerCase;
        boolean z;
        String K;
        String str;
        String str2;
        String str3;
        ?? r4;
        CountDownLatch countDownLatch;
        int i7;
        byte b = this.a;
        byte b2 = 28;
        byte b3 = 26;
        byte b4 = 4;
        byte b5 = 14;
        byte b6 = 12;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                hw1 hw1Var = (hw1) obj4;
                zk7 zk7Var = (zk7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i8 = messages_messages.messages.get(0).id;
                    ca7 ca7Var = (ca7) hw1Var.G6[0].get(i8);
                    zk7Var.a.b(new bj7(zk7Var, i8, hw1Var.l6, (byte) 4));
                    if (ca7Var != null) {
                        TLRPC.Message message = ca7Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    hw1Var.k(i8, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    hw1Var.D6 = messages_messages.count;
                } else {
                    hw1Var.D6 = 0;
                }
                zk7Var.a.b(new uj7(zk7Var, hw1Var.c(), hw1Var.l6, hw1Var.D6, (byte) 1));
                int i9 = hw1Var.D6;
                if (i9 == 0) {
                    hw1Var.E6 = true;
                    hw1Var.oc(false);
                    return;
                } else {
                    hw1Var.y1.c(2, i9, true);
                    hw1Var.X9();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                l63 l63Var = (l63) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0(l63Var, b2));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(r63.f);
                ofFloat.start();
                return;
            case 2:
                ((hw1) obj4).z9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final bua buaVar = (bua) obj3;
                int[] iArr = (int[]) obj2;
                rfa rfaVar = (rfa) obj;
                int i10 = ChatActivityEnterView.W7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(buaVar, b1f.e(40, 40, 3));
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
                    am.o3(dialog, jwb.x0(null, jwb.s8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        am.l3(dialog, am.B(jwb.x0(null, jwb.a7, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    float f5 = iArr2[1];
                    float M = am.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + am.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    buaVar.setTranslationX(M2);
                    buaVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.S7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / am.M(40.0f);
                    buaVar.setPivotX(0.0f);
                    buaVar.setPivotY(0.0f);
                    buaVar.setScaleX(0.75f);
                    buaVar.setScaleY(0.75f);
                    buaVar.getViewTreeObserver().addOnDrawListener(new ry1(buaVar, rfaVar));
                    dialog.show();
                    if (chatActivityEnterView.S7) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.q0.setAlpha(f);
                    qy1 qy1Var = chatActivityEnterView.r0;
                    boolean z2 = chatActivityEnterView.S7;
                    yu3 yu3Var = zxa.q;
                    if (z2) {
                        c = 4;
                        f2 = 0.5f;
                        zxaVar = null;
                    } else {
                        c = 4;
                        zxa zxaVar3 = new zxa(chatActivityEnterView.q0, yu3Var);
                        f2 = 0.5f;
                        zxaVar3.m = kq1.l(0.5f, 750.0f, f);
                        zxaVar = zxaVar3;
                    }
                    boolean z3 = chatActivityEnterView.S7;
                    yu3 yu3Var2 = zxa.r;
                    if (z3) {
                        f3 = f5;
                        zxaVar2 = null;
                    } else {
                        f3 = f5;
                        zxa zxaVar4 = new zxa(chatActivityEnterView.q0, yu3Var2);
                        zxaVar4.m = kq1.l(f2, 750.0f, f);
                        zxaVar2 = zxaVar4;
                    }
                    zxa zxaVar5 = new zxa(chatActivityEnterView.q0, zxa.v);
                    zxaVar5.m = kq1.l(0.0f, 750.0f, f);
                    final byte b7 = 0;
                    final float f7 = f3;
                    zxaVar5.a(new zu3() { // from class: jx1
                        @Override // zu3
                        public final void a(zxa zxaVar6, boolean z4, float f8, float f9) {
                            byte b8 = b7;
                            float f10 = f7;
                            float f11 = f4;
                            bua buaVar2 = buaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b8) {
                                case 0:
                                    int i11 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        buaVar2.setTranslationX(f11);
                                        buaVar2.setTranslationY(f10);
                                        ufa ufaVar = chatActivityEnterView2.q0;
                                        ufaVar.getClass();
                                        ufaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new sy1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i12 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        buaVar2.setTranslationX(f11);
                                        buaVar2.setTranslationY(f10);
                                        ufa ufaVar2 = chatActivityEnterView2.q0;
                                        ufaVar2.getClass();
                                        ufaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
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
                    zxa zxaVar6 = new zxa(buaVar, zxa.o);
                    zxaVar6.b = i2f.a(M2, f4 - am.M(6.0f), M2);
                    zxaVar6.c = true;
                    zxaVar6.m = kq1.l(f4, 700.0f, 0.75f);
                    zxaVar6.h = f4 - am.M(6.0f);
                    zxa zxaVar7 = new zxa(buaVar, zxa.p);
                    zxaVar7.b = i2f.a(f6, f6, am.M(6.0f) + f7);
                    zxaVar7.c = true;
                    zxaVar7.m = kq1.l(f7, 700.0f, 0.75f);
                    zxaVar7.g = am.M(6.0f) + f7;
                    zxaVar7.b(new ty1(f7, buaVar));
                    final byte b8 = 1;
                    zxaVar7.a(new zu3() { // from class: jx1
                        @Override // zu3
                        public final void a(zxa zxaVar62, boolean z4, float f8, float f9) {
                            byte b82 = b8;
                            float f10 = f7;
                            float f11 = f4;
                            bua buaVar2 = buaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b82) {
                                case 0:
                                    int i11 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        buaVar2.setTranslationX(f11);
                                        buaVar2.setTranslationY(f10);
                                        ufa ufaVar = chatActivityEnterView2.q0;
                                        ufaVar.getClass();
                                        ufaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new sy1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i12 = ChatActivityEnterView.W7;
                                    if (dialog2.isShowing()) {
                                        buaVar2.setTranslationX(f11);
                                        buaVar2.setTranslationY(f10);
                                        ufa ufaVar2 = chatActivityEnterView2.q0;
                                        ufaVar2.getClass();
                                        ufaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.S7) {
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
                    zxa zxaVar8 = new zxa(buaVar, yu3Var);
                    zxaVar8.m = kq1.l(scaleX, 1000.0f, 1.0f);
                    zxa zxaVar9 = new zxa(buaVar, yu3Var2);
                    zxaVar9.m = kq1.l(scaleX, 1000.0f, 1.0f);
                    zxa[] zxaVarArr = new zxa[7];
                    zxaVarArr[0] = zxaVar;
                    zxaVarArr[1] = zxaVar2;
                    zxaVarArr[2] = zxaVar5;
                    zxaVarArr[3] = zxaVar6;
                    zxaVarArr[c] = zxaVar7;
                    zxaVarArr[5] = zxaVar8;
                    zxaVarArr[6] = zxaVar9;
                    qy1Var.l(zxaVarArr);
                    return;
                }
                return;
            case 4:
                int i11 = ChatActivityEnterView.W7;
                ((ChatActivityEnterView) obj4).E1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                w05 w05Var = (w05) obj3;
                uvc uvcVar = (uvc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.w6 == w05Var) {
                    chatActivityEnterView2.w6 = null;
                }
                uvcVar.setLanguagePillAlpha(1.0f);
                uvcVar.setLanguageMenuUp(false);
                am.E2(frameLayout2);
                return;
            case 6:
                v82 v82Var = (v82) obj4;
                Context context = (Context) obj3;
                ewb ewbVar = (ewb) obj;
                long j = v82Var.k0;
                final q11 q11Var = new q11(v82Var, (View) obj2, b2);
                uc ucVar = new uc((byte) 10);
                int i12 = jwb.j5;
                if (ewbVar != null) {
                    x0 = ewbVar.g(i12);
                    i = ewbVar.g(jwb.h5);
                    ewbVar.g(jwb.yj);
                    ewbVar.g(jwb.Cj);
                    ewbVar.g(jwb.E8);
                    ewbVar.g(jwb.G8);
                    ewbVar.g(jwb.i6);
                    i2 = ewbVar.g(jwb.Hi);
                    i3 = ewbVar.g(jwb.Di);
                    ewbVar.g(jwb.Fi);
                } else {
                    x0 = jwb.x0(null, i12, false);
                    int x02 = jwb.x0(null, jwb.h5, false);
                    jwb.x0(null, jwb.yj, false);
                    jwb.x0(null, jwb.Cj, false);
                    jwb.x0(null, jwb.E8, false);
                    jwb.x0(null, jwb.G8, false);
                    jwb.x0(null, jwb.i6, false);
                    int x03 = jwb.x0(null, jwb.Hi, false);
                    int x04 = jwb.x0(null, jwb.Di, false);
                    jwb.x0(null, jwb.Fi, false);
                    i = x02;
                    i2 = x03;
                    i3 = x04;
                }
                Pattern pattern = ck.a;
                if (context != null) {
                    final int g = (int) li7.s1(djc.t0).n4.R.g(TimeUnit.SECONDS);
                    final xhd xhdVar = new xhd(context, ewbVar);
                    ((vy0) xhdVar.a).u0 = false;
                    final ox7 ox7Var = new ox7(context, ewbVar);
                    ox7Var.setTextColor(x0);
                    ox7Var.setTextOffset(am.M(10.0f));
                    ox7Var.setItemCount(5);
                    final ej ejVar = new ej(context, ewbVar);
                    ejVar.setWrapSelectorWheel(true);
                    ejVar.setAllItemsCount(24);
                    ejVar.setItemCount(5);
                    ejVar.setTextColor(x0);
                    ejVar.setTextOffset(-am.M(10.0f));
                    final fj fjVar = new fj(context, ewbVar);
                    fjVar.setWrapSelectorWheel(true);
                    fjVar.setAllItemsCount(60);
                    fjVar.setItemCount(5);
                    fjVar.setTextColor(x0);
                    fjVar.setTextOffset(-am.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? tiVar = new ti(context, ox7Var, ejVar, fjVar, (byte) 3);
                    tiVar.setOrientation(1);
                    frameLayout3.addView(tiVar, b1f.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    tiVar.addView(frameLayout4, b1f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(jh6.M0(2131744403, null));
                    textView.setTextColor(x0);
                    ku2.s(textView, 1, 20.0f);
                    frameLayout4.addView(textView, b1f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new r8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    tiVar.addView(linearLayout, b1f.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    hxb.X(textView2, jwb.q5, ewbVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    zb zbVar = new zb(context, (byte) 3);
                    zbVar.setText(jh6.M0(2131744404, null));
                    n7f.b(zbVar, 0.02f, 1.2f);
                    linearLayout.addView(ox7Var, b1f.l(0.5f, 0, ru7.s4));
                    ox7Var.setMinValue(0);
                    ox7Var.setMaxValue(365);
                    ox7Var.setWrapSelectorWheel(false);
                    ox7Var.setFormatter(new ug((byte) 1));
                    xg xgVar = new xg(g, ox7Var, ejVar, fjVar, textView2);
                    ox7Var.setOnValueChangedListener(xgVar);
                    ejVar.setMinValue(0);
                    ejVar.setMaxValue(23);
                    int i13 = i;
                    linearLayout.addView(ejVar, b1f.l(0.2f, 0, ru7.s4));
                    ejVar.setFormatter(new ug((byte) 2));
                    ejVar.setOnValueChangedListener(xgVar);
                    fjVar.setMinValue(0);
                    fjVar.setMaxValue(59);
                    fjVar.setValue(0);
                    fjVar.setFormatter(new ug((byte) 3));
                    linearLayout.addView(fjVar, b1f.l(0.3f, 0, ru7.s4));
                    fjVar.setOnValueChangedListener(xgVar);
                    if (j <= 0 || j == 2147483646) {
                        i4 = i2;
                    } else {
                        long j2 = 1000 * j;
                        i4 = i2;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            fjVar.setValue(calendar.get(12));
                            ejVar.setValue(calendar.get(11));
                            ox7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    ck.g(null, null, 0L, g, 3, ox7Var, ejVar, fjVar);
                    ck.e(textView2, ox7Var, ejVar, fjVar);
                    zbVar.setPadding(am.M(34.0f), 0, am.M(34.0f), 0);
                    zbVar.setGravity(17);
                    zbVar.setTextColor(i4);
                    zbVar.setTextSize(1, 14.0f);
                    zbVar.setTypeface(am.o());
                    zbVar.setBackground(awb.e(i3, 24.0f));
                    tiVar.addView(zbVar, b1f.t(-1, 48, 83, 14, 15, 14, 16));
                    zbVar.setOnClickListener(new View.OnClickListener() { // from class: yg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            ox7 ox7Var2 = ox7Var;
                            ej ejVar2 = ejVar;
                            fj fjVar2 = fjVar;
                            boolean g2 = ck.g(null, null, 0L, j3, 3, ox7Var2, ejVar2, fjVar2);
                            ck.e(textView2, ox7Var2, ejVar2, fjVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, ox7Var2.getValue());
                            calendar2.set(11, ejVar2.getValue());
                            calendar2.set(12, fjVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            q11Var.s((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((vy0) xhdVar.a).w0.run();
                        }
                    });
                    tiVar.addView(textView2, b1f.t(-1, -2, 83, 14, 0, 14, 16));
                    vy0 vy0Var = (vy0) xhdVar.a;
                    vy0Var.N = frameLayout3;
                    vy0Var.show();
                    vy0Var.setOnDismissListener(new h5(ucVar, zArr, (byte) 3));
                    vy0Var.o0(i13);
                    vy0Var.G(i13);
                    return;
                }
                return;
            case 7:
                ((q92) obj4).K.f5((wl0) obj3, (TL_iv.PageBlock) obj2);
                ((uz5) obj).v();
                return;
            case 8:
                ((kc2) obj4).c0((ce[]) obj3, (TLRPC.Chat) obj2, (ji5) obj);
                return;
            case 9:
                of2 of2Var = (of2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                of2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.E = password;
                    TwoStepVerificationActivity.g0(password);
                    of2Var.g0(twoStepVerificationActivity.f0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                zh2 zh2Var2 = (zh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ef efVar = (ef) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    efVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zh2Var2.getParentActivity());
                String M0 = jh6.M0(R.string.AppName, "AppName");
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.a0(null, null, 2131754343, rjc.r(user));
                alertDialog$Builder.j(jh6.M0(2131747489, "OK"), new bf1(efVar, b3));
                alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                zh2Var2.showDialog(ceVar);
                return;
            case 11:
                yh2 yh2Var3 = (yh2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                zh2 zh2Var3 = yh2Var3.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    am.f3(new vf7((Object) yh2Var3, (Object) new ArrayList(), (Object) new vn6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = jh6.D0().S0(lowerCase2, true, false);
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
                vn6 vn6Var = new vn6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i15 = 0;
                    while (i15 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i15);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            arrayList = arrayList2;
                            strArr = strArr3;
                            C1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            arrayList = arrayList2;
                            strArr = strArr3;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                C1 = ca7.C1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                zh2Var = zh2Var3;
                                yh2Var = yh2Var3;
                                i5 = size;
                                i6 = i15;
                                i15 = i6 + 1;
                                arrayList2 = arrayList;
                                strArr3 = strArr;
                                zh2Var3 = zh2Var;
                                size = i5;
                                yh2Var3 = yh2Var;
                            }
                        }
                        if (C1 > 0) {
                            TLRPC.User X1 = zh2Var3.getMessagesController().X1(Long.valueOf(C1));
                            yh2Var2 = yh2Var3;
                            if (X1.id == zh2Var3.getUserConfig().e()) {
                                zh2Var = zh2Var3;
                                i5 = size;
                                i6 = i15;
                                yh2Var = yh2Var2;
                                i15 = i6 + 1;
                                arrayList2 = arrayList;
                                strArr3 = strArr;
                                zh2Var3 = zh2Var;
                                size = i5;
                                yh2Var3 = yh2Var;
                            } else {
                                lowerCase = rjc.r(X1).toLowerCase();
                                K = rjc.p(X1);
                                zh2Var = zh2Var3;
                                str = X1.first_name;
                                i5 = size;
                                str2 = X1.last_name;
                                z = false;
                            }
                        } else {
                            zh2Var = zh2Var3;
                            yh2Var2 = yh2Var3;
                            TLRPC.Chat M02 = zh2Var.getMessagesController().M0(Long.valueOf(-C1));
                            lowerCase = M02.title.toLowerCase();
                            z = false;
                            K = ve2.K(M02, false);
                            str = M02.title;
                            i5 = size;
                            str2 = null;
                        }
                        i6 = i15;
                        yh2Var = yh2Var2;
                        String S02 = jh6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i16 = 0;
                        while (true) {
                            if (i16 < i14) {
                                boolean z5 = z4;
                                String str4 = strArr[i16];
                                if (lowerCase.startsWith(str4) || gp9.t(" ", str4, lowerCase) || (S02 != null && (S02.startsWith(str4) || gp9.t(" ", str4, S02)))) {
                                    str3 = lowerCase;
                                    r4 = 1;
                                } else if (K == null || !K.startsWith(str4)) {
                                    str3 = lowerCase;
                                    r4 = z5;
                                } else {
                                    str3 = lowerCase;
                                    r4 = 2;
                                }
                                if (r4 != 0) {
                                    if (r4 == 1) {
                                        arrayList5.add(am.s0(str, str2, str4));
                                    } else {
                                        arrayList5.add(am.s0(j10.i("@", K), null, "@" + str4));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i16++;
                                    z4 = r4;
                                    lowerCase = str3;
                                }
                            }
                        }
                        i15 = i6 + 1;
                        arrayList2 = arrayList;
                        strArr3 = strArr;
                        zh2Var3 = zh2Var;
                        size = i5;
                        yh2Var3 = yh2Var;
                    }
                }
                zh2 zh2Var4 = zh2Var3;
                String[] strArr4 = strArr3;
                yh2 yh2Var4 = yh2Var3;
                if (arrayList3 != null) {
                    for (int i17 = 0; i17 < arrayList3.size(); i17++) {
                        TLRPC.User X12 = zh2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i17)).user_id));
                        if (X12.id != zh2Var4.getUserConfig().e()) {
                            String lowerCase3 = rjc.r(X12).toLowerCase();
                            String S03 = jh6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c2 = 0;
                            int i18 = 0;
                            while (true) {
                                if (i18 < i14) {
                                    String str5 = strArr4[i18];
                                    if (lowerCase3.startsWith(str5) || gp9.t(" ", str5, lowerCase3) || (S03 != null && (S03.startsWith(str5) || gp9.t(" ", str5, S03)))) {
                                        c2 = 1;
                                    } else {
                                        String p = rjc.p(X12);
                                        if (p != null && p.startsWith(str5)) {
                                            c2 = 2;
                                        }
                                    }
                                    if (c2 != 0) {
                                        if (c2 == 1) {
                                            arrayList5.add(am.s0(X12.first_name, X12.last_name, str5));
                                        } else {
                                            arrayList5.add(am.s0("@" + rjc.p(X12), null, "@" + str5));
                                        }
                                        arrayList4.add(X12);
                                        vn6Var.k(X12.id, X12);
                                    } else {
                                        i18++;
                                    }
                                }
                            }
                        }
                    }
                }
                am.f3(new vf7((Object) yh2Var4, (Object) arrayList4, (Object) vn6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                ze3 ze3Var = (ze3) obj4;
                bc0 bc0Var = (bc0) obj3;
                String str6 = bc0Var.a;
                qdc qdcVar = (qdc) obj2;
                za0 za0Var = (za0) obj;
                ze3Var.getClass();
                Logger logger = ze3.f;
                try {
                    kdc a = ze3Var.c.a(str6);
                    if (a == null) {
                        String str7 = "Transport backend '" + str6 + "' is not registered";
                        logger.warning(str7);
                        qdcVar.a(new IllegalArgumentException(str7));
                    } else {
                        ze3Var.e.f(new jw2(ze3Var, bc0Var, ((df1) a).a(za0Var), b4));
                        qdcVar.a(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    qdcVar.a(e);
                    return;
                }
            case 13:
                sfb sfbVar = (sfb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.r0((float[]) obj4, (wo3) obj3, sfbVar, zArr2, false);
                    return;
                } catch (Throwable th) {
                    lf4.e("Dictation: tinyasr: transcription failed", th);
                    am.f3(new fg3(zArr2, sfbVar, b5));
                    return;
                }
            case 14:
                DictationAsr.O((String) obj4, (boolean[]) obj3, (yac) obj2, (wo3) obj);
                return;
            case 15:
                v34 v34Var = (v34) obj4;
                ce[] ceVarArr = (ce[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                xhd xhdVar2 = (xhd) obj;
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ceVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    v11.u(((y34) v34Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((vy0) xhdVar2.a).w0.run();
                    return;
                }
                return;
            case 16:
                s44 s44Var = (s44) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = s44Var.s;
                t44 t44Var = s44Var.x;
                if (t44Var.N == s44Var.b) {
                    t44Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(s44Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i19 = 0; i19 < size3; i19++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i19);
                            if (s44Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                        }
                        if (size2 != arrayList7.size()) {
                            s44Var.f.put(arrayList7, t44Var.O);
                            if (size2 == 0) {
                                s44Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                sf4 sf4Var = (sf4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                sf4Var.getClass();
                ThreadLocal threadLocal = sf4.k;
                long currentTimeMillis = System.currentTimeMillis();
                sf4Var.c();
                boolean z6 = arrayList8.size() > 1;
                if (z6) {
                    threadLocal.set(new HashSet());
                }
                for (int i20 = 0; i20 < arrayList8.size(); i20++) {
                    try {
                        ((ca7) arrayList8.get(i20)).K(false);
                    } catch (Throwable th2) {
                        try {
                            lf4.g(th2, true);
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
                sf4 sf4Var2 = (sf4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                sf4Var2.getClass();
                try {
                    sf4Var2.c();
                    rf4 rf4Var = new rf4();
                    for (int i21 = 0; i21 < arrayList9.size(); i21++) {
                        rf4 f8 = sf4Var2.f(((e71) arrayList9.get(i21)).a, rf4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList10);
                                }
                                ((e71) arrayList9.get(i21)).d = f8.c == 23;
                                arrayList10.add((e71) arrayList9.get(i21));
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
                ((hg4) obj4).s((String) obj3, (String) obj2, (ydb) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((am3) obj4).R4(((Integer) obj3).intValue());
                am.g3(new ci4((tx1) obj2, (e) obj, b6), 200L);
                return;
            case 22:
                b();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((g85) obj3).close();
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
                ya5 ya5Var = (ya5) obj4;
                l61 l61Var = (l61) obj3;
                int[] iArr3 = (int[]) obj2;
                l61 l61Var2 = (l61) obj;
                boolean a2 = ya5Var.a();
                l61Var.setText(jh6.M0(iArr3[0] == 2 ? 2131742481 : 2131742738, null));
                l61Var.setEnabled((a2 || ya5Var.d || ((i7 = iArr3[0]) != 1 && i7 != 2)) ? false : true);
                l61Var2.setEnabled((a2 || ya5Var.d) ? false : true);
                return;
        }
    }

    public /* synthetic */ lp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
