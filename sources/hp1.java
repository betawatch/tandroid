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
import org.telegram.tlgen.TLMethod_messages_getStickers;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        cqc cqcVar = (cqc) this.e;
        int i = -1;
        mr4Var.q2 = -1;
        e eVar = mr4Var.n1;
        kj4.y0(tL_error, eVar, j41.b0(eVar));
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
            eVar.getMessagesController().m3(true, new r71((Object) mr4Var, (Object) cqcVar, i, (byte) 2));
            return;
        }
        if (mr4Var.R1 != null) {
            eVar.getMessagesController().F(mr4Var.P1, true);
        }
        mr4Var.r2 = true;
        mr4Var.dismiss();
        cqcVar.a(Integer.valueOf(i));
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        r11 r11Var = (r11) this.c;
        de deVar = (de) this.e;
        if (eVar != null && tL_error != null) {
            j41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof zv1) && tL_error == null) {
            ((zv1) eVar).Gc();
        }
        r11Var.c(false);
        deVar.dismiss();
    }

    private final void c() {
        e95 e95Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            cqc cqcVar = (cqc) cVar.q.remove(wallettransaction);
            if (cqcVar != null) {
                cqcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (e95Var = cVar.o) != null) {
                e95Var.i(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.g0();
        }
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        pb5 pb5Var = (pb5) this.b;
        j95 j95Var = (j95) this.c;
        lb5 lb5Var = (lb5) this.d;
        w85 w85Var = (w85) this.e;
        try {
            jSONObject = WalletEngine2.signData(j95Var, lb5Var.a, lb5Var.h, lb5Var.g, new JSONObject(lb5Var.k), pb5.n(lb5Var.a.manifest.url), pb5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = pb5.h("sign data", e);
            jSONObject = null;
        }
        bm.g3(new gg7((Object) pb5Var, (Object) lb5Var, (Object) j95Var, (Object) w85Var, (Object) jSONObject, (Object) h, (byte) 16));
    }

    private final void e() {
        ((pb5) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (b82) this.e);
    }

    private final void f() {
        byte[] bArr = (byte[]) this.b;
        w85 w85Var = (w85) this.c;
        String str = (String) this.d;
        hb5 hb5Var = (hb5) this.e;
        if (bArr == null) {
            w85Var.a(str);
        } else {
            hb5Var.a(bArr);
        }
    }

    private final void g() {
        pb5 pb5Var = (pb5) this.b;
        kb5 kb5Var = (kb5) this.c;
        zh3 zh3Var = (zh3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = pb5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        byte[] bArr = G == null ? null : (byte[]) G.clone();
        w85 w85Var = new w85((Object) kb5Var, (Object) zh3Var, (byte) 4);
        if (A == null || bArr == null) {
            w85Var.a("Wallet is not ready");
        } else {
            cVar.H(true, false, false, new oa5(pb5Var, (Object) w85Var, (TLObject) tonconnectsession, A, bArr, (Object) kb5Var, (byte) 1));
        }
    }

    private final void h() {
        int i;
        cc5 cc5Var = (cc5) this.b;
        l61 l61Var = (l61) this.c;
        int[] iArr = (int[]) this.d;
        l61 l61Var2 = (l61) this.e;
        boolean a = cc5Var.a();
        boolean z = false;
        l61Var.setText(wi6.M0(iArr[0] == 2 ? 2131742378 : 2131742639, null));
        l61Var.setEnabled((a || cc5Var.d || ((i = iArr[0]) != 1 && i != 2)) ? false : true);
        if (!a && !cc5Var.d) {
            z = true;
        }
        l61Var2.setEnabled(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b9, code lost:
    
        if (r3 != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c8, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v51, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r26v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ui] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        char c;
        float f2;
        l1b l1bVar;
        float f3;
        l1b l1bVar2;
        int v0;
        int i;
        int i2;
        int i3;
        ViewGroup viewGroup;
        String[] strArr;
        ii2 ii2Var;
        ji2 ji2Var;
        int i4;
        int i5;
        ArrayList arrayList;
        long F1;
        int i6;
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
        byte b3 = 26;
        byte b4 = 4;
        byte b5 = 10;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                zv1 zv1Var = (zv1) obj4;
                en7 en7Var = (en7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i7 = messages_messages.messages.get(0).id;
                    fc7 fc7Var = (fc7) zv1Var.H6[0].get(i7);
                    en7Var.a.b(new gl7(en7Var, i7, zv1Var.m6, (byte) 4));
                    if (fc7Var != null) {
                        TLRPC.Message message = fc7Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    zv1Var.k(i7, 0, false, 0, true, 0);
                    return;
                }
                if (messages_messages != null) {
                    zv1Var.E6 = messages_messages.count;
                } else {
                    zv1Var.E6 = 0;
                }
                en7Var.a.b(new vl7(en7Var, zv1Var.c(), zv1Var.m6, zv1Var.E6, (byte) 1));
                int i8 = zv1Var.E6;
                if (i8 == 0) {
                    zv1Var.F6 = true;
                    zv1Var.oc(false);
                    return;
                } else {
                    zv1Var.z1.c(2, i8, true);
                    zv1Var.V9();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                u63 u63Var = (u63) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0(u63Var, b2));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(a73.f);
                ofFloat.start();
                return;
            case 2:
                ((zv1) obj4).x9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final oxa oxaVar = (oxa) obj3;
                int[] iArr = (int[]) obj2;
                yia yiaVar = (yia) obj;
                int i9 = ChatActivityEnterView.V7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(oxaVar, o6f.e(40, 40, 3));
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
                    bm.p3(dialog, p0c.v0(null, p0c.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        bm.m3(dialog, bm.B(p0c.v0(null, p0c.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    float f4 = iArr2[0];
                    final float f5 = iArr2[1];
                    float M = bm.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + bm.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    oxaVar.setTranslationX(M2);
                    oxaVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.R7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / bm.M(40.0f);
                    oxaVar.setPivotX(0.0f);
                    oxaVar.setPivotY(0.0f);
                    oxaVar.setScaleX(0.75f);
                    oxaVar.setScaleY(0.75f);
                    oxaVar.getViewTreeObserver().addOnDrawListener(new ky1(oxaVar, yiaVar));
                    dialog.show();
                    if (chatActivityEnterView.R7) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.q0.setAlpha(f);
                    jy1 jy1Var = chatActivityEnterView.r0;
                    boolean z2 = chatActivityEnterView.R7;
                    qv3 qv3Var = l1b.q;
                    if (z2) {
                        c = 4;
                        f2 = 0.5f;
                        l1bVar = null;
                    } else {
                        c = 4;
                        l1b l1bVar3 = new l1b(chatActivityEnterView.q0, qv3Var);
                        f2 = 0.5f;
                        l1bVar3.m = xr1.n(0.5f, 750.0f, f);
                        l1bVar = l1bVar3;
                    }
                    boolean z3 = chatActivityEnterView.R7;
                    qv3 qv3Var2 = l1b.r;
                    if (z3) {
                        f3 = f4;
                        l1bVar2 = null;
                    } else {
                        f3 = f4;
                        l1b l1bVar4 = new l1b(chatActivityEnterView.q0, qv3Var2);
                        l1bVar4.m = xr1.n(f2, 750.0f, f);
                        l1bVar2 = l1bVar4;
                    }
                    l1b l1bVar5 = new l1b(chatActivityEnterView.q0, l1b.v);
                    l1bVar5.m = xr1.n(0.0f, 750.0f, f);
                    final byte b6 = 0;
                    final float f7 = f3;
                    l1bVar5.a(new rv3() { // from class: dx1
                        @Override // rv3
                        public final void a(l1b l1bVar6, boolean z4, float f8, float f9) {
                            byte b7 = b6;
                            float f10 = f5;
                            float f11 = f7;
                            oxa oxaVar2 = oxaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b7) {
                                case 0:
                                    int i10 = ChatActivityEnterView.V7;
                                    if (dialog2.isShowing()) {
                                        oxaVar2.setTranslationX(f11);
                                        oxaVar2.setTranslationY(f10);
                                        bja bjaVar = chatActivityEnterView2.q0;
                                        bjaVar.getClass();
                                        bjaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.R7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ly1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i11 = ChatActivityEnterView.V7;
                                    if (dialog2.isShowing()) {
                                        oxaVar2.setTranslationX(f11);
                                        oxaVar2.setTranslationY(f10);
                                        bja bjaVar2 = chatActivityEnterView2.q0;
                                        bjaVar2.getClass();
                                        bjaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.R7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ly1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    l1b l1bVar6 = new l1b(oxaVar, l1b.o);
                    l1bVar6.b = u7f.a(M2, f7 - bm.M(6.0f), M2);
                    l1bVar6.c = true;
                    l1bVar6.m = xr1.n(f7, 700.0f, 0.75f);
                    l1bVar6.h = f7 - bm.M(6.0f);
                    l1b l1bVar7 = new l1b(oxaVar, l1b.p);
                    l1bVar7.b = u7f.a(f6, f6, bm.M(6.0f) + f5);
                    l1bVar7.c = true;
                    l1bVar7.m = xr1.n(f5, 700.0f, 0.75f);
                    l1bVar7.g = bm.M(6.0f) + f5;
                    l1bVar7.b(new my1(f5, oxaVar));
                    final byte b7 = 1;
                    l1bVar7.a(new rv3() { // from class: dx1
                        @Override // rv3
                        public final void a(l1b l1bVar62, boolean z4, float f8, float f9) {
                            byte b72 = b7;
                            float f10 = f5;
                            float f11 = f7;
                            oxa oxaVar2 = oxaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b72) {
                                case 0:
                                    int i10 = ChatActivityEnterView.V7;
                                    if (dialog2.isShowing()) {
                                        oxaVar2.setTranslationX(f11);
                                        oxaVar2.setTranslationY(f10);
                                        bja bjaVar = chatActivityEnterView2.q0;
                                        bjaVar.getClass();
                                        bjaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.R7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ly1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i11 = ChatActivityEnterView.V7;
                                    if (dialog2.isShowing()) {
                                        oxaVar2.setTranslationX(f11);
                                        oxaVar2.setTranslationY(f10);
                                        bja bjaVar2 = chatActivityEnterView2.q0;
                                        bjaVar2.getClass();
                                        bjaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.R7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new ly1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    l1b l1bVar8 = new l1b(oxaVar, qv3Var);
                    l1bVar8.m = xr1.n(scaleX, 1000.0f, 1.0f);
                    l1b l1bVar9 = new l1b(oxaVar, qv3Var2);
                    l1bVar9.m = xr1.n(scaleX, 1000.0f, 1.0f);
                    l1b[] l1bVarArr = new l1b[7];
                    l1bVarArr[0] = l1bVar;
                    l1bVarArr[1] = l1bVar2;
                    l1bVarArr[2] = l1bVar5;
                    l1bVarArr[3] = l1bVar6;
                    l1bVarArr[c] = l1bVar7;
                    l1bVarArr[5] = l1bVar8;
                    l1bVarArr[6] = l1bVar9;
                    jy1Var.l(l1bVarArr);
                    return;
                }
                return;
            case 4:
                int i10 = ChatActivityEnterView.V7;
                ((ChatActivityEnterView) obj4).F1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                y15 y15Var = (y15) obj3;
                h1d h1dVar = (h1d) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.w6 == y15Var) {
                    chatActivityEnterView2.w6 = null;
                }
                h1dVar.setLanguagePillAlpha(1.0f);
                h1dVar.setLanguageMenuUp(false);
                bm.F2(frameLayout2);
                return;
            case 6:
                q82 q82Var = (q82) obj4;
                Context context = (Context) obj3;
                k0c k0cVar = (k0c) obj;
                long j = q82Var.k0;
                final n11 n11Var = new n11(q82Var, (View) obj2, b2);
                vc vcVar = new vc(b5);
                int i11 = p0c.d5;
                if (k0cVar != null) {
                    v0 = k0cVar.f(i11);
                    i = k0cVar.f(p0c.b5);
                    k0cVar.f(p0c.sj);
                    k0cVar.f(p0c.wj);
                    k0cVar.f(p0c.y8);
                    k0cVar.f(p0c.A8);
                    k0cVar.f(p0c.c6);
                    i2 = k0cVar.f(p0c.Bi);
                    i3 = k0cVar.f(p0c.xi);
                    k0cVar.f(p0c.zi);
                } else {
                    v0 = p0c.v0(null, i11, false);
                    int v02 = p0c.v0(null, p0c.b5, false);
                    p0c.v0(null, p0c.sj, false);
                    p0c.v0(null, p0c.wj, false);
                    p0c.v0(null, p0c.y8, false);
                    p0c.v0(null, p0c.A8, false);
                    p0c.v0(null, p0c.c6, false);
                    int v03 = p0c.v0(null, p0c.Bi, false);
                    int v04 = p0c.v0(null, p0c.xi, false);
                    p0c.v0(null, p0c.zi, false);
                    i = v02;
                    i2 = v03;
                    i3 = v04;
                }
                Pattern pattern = dk.a;
                if (context != null) {
                    final int g = (int) pk7.u1(znc.t0).n4.W.g(TimeUnit.SECONDS);
                    final mnd mndVar = new mnd(context, k0cVar);
                    Object obj5 = mndVar.b;
                    ((ry0) obj5).u0 = false;
                    final uz7 uz7Var = new uz7(context, k0cVar);
                    uz7Var.setTextColor(v0);
                    uz7Var.setTextOffset(bm.M(10.0f));
                    uz7Var.setItemCount(5);
                    final fj fjVar = new fj(context, k0cVar);
                    fjVar.setWrapSelectorWheel(true);
                    fjVar.setAllItemsCount(24);
                    fjVar.setItemCount(5);
                    fjVar.setTextColor(v0);
                    fjVar.setTextOffset(-bm.M(10.0f));
                    final gj gjVar = new gj(context, k0cVar);
                    gjVar.setWrapSelectorWheel(true);
                    gjVar.setAllItemsCount(60);
                    gjVar.setItemCount(5);
                    gjVar.setTextColor(v0);
                    gjVar.setTextOffset(-bm.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? uiVar = new ui(context, uz7Var, fjVar, gjVar, (byte) 3);
                    uiVar.setOrientation(1);
                    frameLayout3.addView(uiVar, o6f.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), o6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    uiVar.addView(frameLayout4, o6f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(wi6.M0(2131744308, null));
                    textView.setTextColor(v0);
                    xu2.r(textView, 1, 20.0f);
                    frameLayout4.addView(textView, o6f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    uiVar.addView(linearLayout, o6f.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    r1c.X(textView2, p0c.k5, k0cVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    ac acVar = new ac(context, (byte) 3);
                    acVar.setText(wi6.M0(2131744309, null));
                    cdf.b(acVar, 0.02f, 1.2f);
                    linearLayout.addView(uz7Var, o6f.l(0.5f, 0, xw7.s4));
                    uz7Var.setMinValue(0);
                    uz7Var.setMaxValue(365);
                    uz7Var.setWrapSelectorWheel(false);
                    uz7Var.setFormatter(new vg((byte) 1));
                    yg ygVar = new yg(g, uz7Var, fjVar, gjVar, textView2);
                    uz7Var.setOnValueChangedListener(ygVar);
                    fjVar.setMinValue(0);
                    fjVar.setMaxValue(23);
                    int i12 = i;
                    linearLayout.addView(fjVar, o6f.l(0.2f, 0, xw7.s4));
                    fjVar.setFormatter(new vg((byte) 2));
                    fjVar.setOnValueChangedListener(ygVar);
                    gjVar.setMinValue(0);
                    gjVar.setMaxValue(59);
                    gjVar.setValue(0);
                    gjVar.setFormatter(new vg((byte) 3));
                    linearLayout.addView(gjVar, o6f.l(0.3f, 0, xw7.s4));
                    gjVar.setOnValueChangedListener(ygVar);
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
                            gjVar.setValue(calendar.get(12));
                            fjVar.setValue(calendar.get(11));
                            uz7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    dk.g(null, null, 0L, g, 3, uz7Var, fjVar, gjVar);
                    dk.e(textView2, uz7Var, fjVar, gjVar);
                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(i2);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(bm.o());
                    acVar.setBackground(g0c.e(i3, 24.0f));
                    uiVar.addView(acVar, o6f.t(-1, 48, 83, 14, 15, 14, 16));
                    acVar.setOnClickListener(new View.OnClickListener() { // from class: zg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            uz7 uz7Var2 = uz7Var;
                            fj fjVar2 = fjVar;
                            gj gjVar2 = gjVar;
                            boolean g2 = dk.g(null, null, 0L, j3, 3, uz7Var2, fjVar2, gjVar2);
                            dk.e(textView2, uz7Var2, fjVar2, gjVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, uz7Var2.getValue());
                            calendar2.set(11, fjVar2.getValue());
                            calendar2.set(12, gjVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            n11Var.F((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((ry0) mndVar.b).w0.run();
                        }
                    });
                    uiVar.addView(textView2, o6f.t(-1, -2, 83, 14, 0, 14, 16));
                    ry0 ry0Var = (ry0) obj5;
                    ry0Var.N = viewGroup;
                    ry0Var.show();
                    ry0Var.setOnDismissListener(new h5(vcVar, zArr, (byte) 3));
                    ry0Var.p0(i12);
                    ry0Var.G(i12);
                    return;
                }
                return;
            case 7:
                ((l92) obj4).K.g5((vl0) obj3, (TL_iv.PageBlock) obj2);
                ((g16) obj).v();
                return;
            case 8:
                ((oc2) obj4).b0((de[]) obj3, (TLRPC.Chat) obj2, (uj5) obj);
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
                    TwoStepVerificationActivity.f0(password);
                    xf2Var.f0(twoStepVerificationActivity.e0(), twoStepVerificationActivity);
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
                String M0 = wi6.M0(R.string.AppName, "AppName");
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = wi6.a0(null, null, 2131754343, moc.r(user));
                alertDialog$Builder.j(wi6.M0(2131747424, "OK"), new bf1(ffVar, b3));
                alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                ji2Var2.showDialog(deVar);
                return;
            case 11:
                ii2 ii2Var2 = (ii2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                ji2 ji2Var3 = ii2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    bm.g3(new di7((Object) ii2Var2, (Object) new ArrayList(), (Object) new kp6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = wi6.D0().S0(lowerCase2, true, false);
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
                kp6 kp6Var = new kp6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i14 = 0;
                    while (i14 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i14);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            ii2Var = ii2Var2;
                            F1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            ii2Var = ii2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                F1 = fc7.F1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                ji2Var = ji2Var3;
                                i4 = size;
                                i5 = i14;
                                arrayList = arrayList2;
                                i14 = i5 + 1;
                                ii2Var2 = ii2Var;
                                strArr3 = strArr;
                                ji2Var3 = ji2Var;
                                arrayList2 = arrayList;
                                size = i4;
                            }
                        }
                        if (F1 > 0) {
                            TLRPC.User Z1 = ji2Var3.getMessagesController().Z1(Long.valueOf(F1));
                            i6 = size;
                            i5 = i14;
                            if (Z1.id == ji2Var3.getUserConfig().e()) {
                                ji2Var = ji2Var3;
                                arrayList = arrayList2;
                                i4 = i6;
                                i14 = i5 + 1;
                                ii2Var2 = ii2Var;
                                strArr3 = strArr;
                                ji2Var3 = ji2Var;
                                arrayList2 = arrayList;
                                size = i4;
                            } else {
                                lowerCase = moc.r(Z1).toLowerCase();
                                String p = moc.p(Z1);
                                String str4 = Z1.first_name;
                                ji2Var = ji2Var3;
                                str2 = Z1.last_name;
                                str = str4;
                                K = p;
                                z = false;
                            }
                        } else {
                            i6 = size;
                            i5 = i14;
                            TLRPC.Chat M02 = ji2Var3.getMessagesController().M0(Long.valueOf(-F1));
                            lowerCase = M02.title.toLowerCase();
                            z = false;
                            K = bf2.K(M02, false);
                            str = M02.title;
                            ji2Var = ji2Var3;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i4 = i6;
                        String S02 = wi6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i15 = 0;
                        while (true) {
                            if (i15 < i13) {
                                boolean z5 = z4;
                                String str5 = strArr[i15];
                                if (lowerCase.startsWith(str5) || nu9.t(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || nu9.t(" ", str5, S02)))) {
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
                                    i15++;
                                    z4 = r4;
                                    lowerCase = str3;
                                }
                            }
                        }
                        i14 = i5 + 1;
                        ii2Var2 = ii2Var;
                        strArr3 = strArr;
                        ji2Var3 = ji2Var;
                        arrayList2 = arrayList;
                        size = i4;
                    }
                }
                ji2 ji2Var4 = ji2Var3;
                String[] strArr4 = strArr3;
                ii2 ii2Var3 = ii2Var2;
                if (arrayList3 != null) {
                    for (int i16 = 0; i16 < arrayList3.size(); i16++) {
                        TLRPC.User Z12 = ji2Var4.getMessagesController().Z1(Long.valueOf(((TLRPC.TL_contact) arrayList3.get(i16)).user_id));
                        if (Z12.id != ji2Var4.getUserConfig().e()) {
                            String lowerCase3 = moc.r(Z12).toLowerCase();
                            String S03 = wi6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c2 = 0;
                            int i17 = 0;
                            while (true) {
                                if (i17 < i13) {
                                    String str6 = strArr4[i17];
                                    if (lowerCase3.startsWith(str6) || nu9.t(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || nu9.t(" ", str6, S03)))) {
                                        c2 = 1;
                                    } else {
                                        String p2 = moc.p(Z12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c2 = 2;
                                        }
                                    }
                                    if (c2 != 0) {
                                        if (c2 == 1) {
                                            arrayList5.add(bm.s0(Z12.first_name, Z12.last_name, str6));
                                        } else {
                                            arrayList5.add(bm.s0("@" + moc.p(Z12), null, "@" + str6));
                                        }
                                        arrayList4.add(Z12);
                                        kp6Var.k(Z12.id, Z12);
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                        }
                    }
                }
                bm.g3(new di7((Object) ii2Var3, (Object) arrayList4, (Object) kp6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                jf3 jf3Var = (jf3) obj4;
                cc0 cc0Var = (cc0) obj3;
                String str7 = cc0Var.a;
                jic jicVar = (jic) obj2;
                ab0 ab0Var = (ab0) obj;
                jf3Var.getClass();
                Logger logger = jf3.f;
                try {
                    eic a = jf3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        jicVar.c(new IllegalArgumentException(str8));
                    } else {
                        jf3Var.e.g(new tw2(jf3Var, cc0Var, ((df1) a).a(ab0Var), b4));
                        jicVar.c(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    jicVar.c(e);
                    return;
                }
            case 13:
                k44 k44Var = (k44) obj4;
                de[] deVarArr = (de[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                mnd mndVar2 = (mnd) obj;
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    s11.u(((n44) k44Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((ry0) mndVar2.b).w0.run();
                    return;
                }
                return;
            case 14:
                h54 h54Var = (h54) obj4;
                TLMethod_messages_getStickers tLMethod_messages_getStickers = (TLMethod_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = h54Var.s;
                i54 i54Var = h54Var.x;
                if (i54Var.N == h54Var.b) {
                    i54Var.M = 0;
                    if (tLMethod_messages_getStickers.emoticon.equals(h54Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i18 = 0; i18 < size3; i18++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i18);
                            if (h54Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                        }
                        if (size2 != arrayList7.size()) {
                            h54Var.f.put(arrayList7, i54Var.O);
                            if (size2 == 0) {
                                h54Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 15:
                gg4 gg4Var = (gg4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                gg4Var.getClass();
                ThreadLocal threadLocal = gg4.k;
                long currentTimeMillis = System.currentTimeMillis();
                gg4Var.c();
                boolean z6 = arrayList8.size() > 1;
                if (z6) {
                    threadLocal.set(new HashSet());
                }
                for (int i19 = 0; i19 < arrayList8.size(); i19++) {
                    try {
                        ((fc7) arrayList8.get(i19)).L(false);
                    } catch (Throwable th) {
                        try {
                            zf4.g(th, true);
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
            case 16:
                gg4 gg4Var2 = (gg4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                gg4Var2.getClass();
                try {
                    gg4Var2.c();
                    fg4 fg4Var = new fg4();
                    for (int i20 = 0; i20 < arrayList9.size(); i20++) {
                        fg4 f8 = gg4Var2.f(((e71) arrayList9.get(i20)).a, fg4Var);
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
            case 17:
                ((vg4) obj4).s((String) obj3, (String) obj2, (khb) obj, null, true, false);
                return;
            case 18:
                a();
                return;
            case 19:
                ((om3) obj4).R4(((Integer) obj3).intValue());
                bm.h3(new pi4((nx1) obj2, (e) obj, b5), 200L);
                return;
            case 20:
                ((fm1) obj3).Q(((n05) obj4).a, (TLRPC.TL_premiumGiftOption) obj2, (String) obj);
                return;
            case 21:
                b();
                return;
            case 22:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((j95) obj3).close();
                c.V("disable backup: fail!");
                wallettransaction.pending = false;
                wallettransaction.failed = true;
                bVar.l();
                bVar.j();
                bVar.h();
                ((c) obj4).g0();
                return;
            case 23:
                c();
                return;
            case 24:
                d();
                return;
            case 25:
                e();
                return;
            case 26:
                g();
                return;
            case 27:
                f();
                return;
            case 28:
                h();
                return;
            default:
                jg5 jg5Var = (jg5) obj4;
                TLRPC.Chat chat = (TLRPC.Chat) obj3;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) obj2;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) obj;
                k5 k5Var = jg5Var.j1;
                ze2 ze2Var = new ze2();
                jg5Var.P2 = ze2Var;
                ze2Var.b = new TLRPC.TL_groupCall();
                ze2 ze2Var2 = jg5Var.P2;
                TLRPC.GroupCall groupCall = ze2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                ze2Var2.c = chat == null ? 0L : chat.id;
                groupCall.schedule_date = jg5Var.Y3;
                groupCall.flags |= 128;
                ze2Var2.C = k5Var;
                ze2Var2.y(inputPeer);
                ze2 ze2Var3 = jg5Var.P2;
                TLRPC.GroupCall groupCall2 = ze2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                ze2Var3.f();
                pg5 pg5Var = jg5Var.d4;
                ze2 ze2Var4 = jg5Var.P2;
                pg5Var.c = ze2Var4;
                jg5Var.P3.setGroupCall(ze2Var4);
                qi5 qi5Var = jg5Var.c4;
                ze2 ze2Var5 = jg5Var.P2;
                qi5Var.c = ze2Var5;
                jg5Var.R1.J0(k5Var.a, ze2Var5.h(false));
                pk7 u1 = pk7.u1(k5Var.a);
                ze2 ze2Var6 = jg5Var.P2;
                u1.k4(ze2Var6.c, ze2Var6);
                return;
        }
    }

    public /* synthetic */ hp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
