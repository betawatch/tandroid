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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ po1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        pp4 pp4Var = (pp4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        shc shcVar = (shc) this.e;
        int i = -1;
        pp4Var.q2 = -1;
        e eVar = pp4Var.n1;
        mh4.w0(tL_error, eVar, p31.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            pp4Var.c2.a(false);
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
        if (pp4Var.Q1 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            eVar.getMessagesController().k3(true, new u61((Object) pp4Var, (Object) shcVar, i, (byte) 2));
            return;
        }
        if (pp4Var.R1 != null) {
            eVar.getMessagesController().F(pp4Var.P1, true);
        }
        pp4Var.r2 = true;
        pp4Var.dismiss();
        shcVar.a(Integer.valueOf(i));
    }

    private final void b() {
        n55 n55Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            shc shcVar = (shc) cVar.q.remove(wallettransaction);
            if (shcVar != null) {
                shcVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (n55Var = cVar.o) != null) {
                n55Var.h(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.d0();
        }
    }

    private final void c() {
        byte[] bArr = (byte[]) this.b;
        a65 a65Var = (a65) this.c;
        String str = (String) this.d;
        q75 q75Var = (q75) this.e;
        if (bArr == null) {
            a65Var.a(str);
        } else {
            q75Var.a(bArr);
        }
    }

    private final void d() {
        String h;
        JSONObject jSONObject;
        y75 y75Var = (y75) this.b;
        s55 s55Var = (s55) this.c;
        u75 u75Var = (u75) this.d;
        a65 a65Var = (a65) this.e;
        try {
            jSONObject = WalletEngine2.signData(s55Var, u75Var.a, u75Var.h, u75Var.g, new JSONObject(u75Var.k), y75.n(u75Var.a.manifest.url), y75Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = y75.h("sign data", e);
            jSONObject = null;
        }
        gl.d3(new jc7((Object) y75Var, (Object) u75Var, (Object) s55Var, (Object) a65Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void e() {
        ((y75) this.b).l((TL_wallet.tonConnectSession) this.c, (String) this.d, (n72) this.e);
    }

    private final void f() {
        y75 y75Var = (y75) this.b;
        t75 t75Var = (t75) this.c;
        dl3 dl3Var = (dl3) this.d;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) this.e;
        c cVar = y75Var.b;
        String y = cVar.y();
        byte[] E = cVar.E();
        byte[] bArr = E == null ? null : (byte[]) E.clone();
        a65 a65Var = new a65(t75Var, dl3Var, (byte) 2);
        if (y == null || bArr == null) {
            a65Var.a("Wallet is not ready");
        } else {
            cVar.F(true, false, false, new y65(y75Var, (Object) a65Var, (TLObject) tonconnectsession, y, bArr, (Object) t75Var, (byte) 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, zh] */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r5v17, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // java.lang.Runnable
    public final void run() {
        float f;
        float f2;
        tua tuaVar;
        float f3;
        tua tuaVar2;
        int w0;
        int w02;
        int i;
        int i2;
        ViewGroup viewGroup;
        TextView textView;
        String[] strArr;
        dh2 dh2Var;
        eh2 eh2Var;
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
                ov1 ov1Var = (ov1) obj4;
                vi7 vi7Var = (vi7) obj;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !messages_messages.messages.isEmpty()) {
                    int i6 = messages_messages.messages.get(0).id;
                    a87 a87Var = (a87) ov1Var.G6[0].get(i6);
                    vi7Var.a.c(new tg7(vi7Var, i6, ov1Var.l6, (byte) 4));
                    if (a87Var != null) {
                        TLRPC.Message message = a87Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    ov1Var.J(i6, 0, 0, 0, false, true);
                    return;
                }
                if (messages_messages != null) {
                    ov1Var.D6 = messages_messages.count;
                } else {
                    ov1Var.D6 = 0;
                }
                vi7Var.a.c(new lh7(vi7Var, ov1Var.c(), ov1Var.l6, ov1Var.D6, (byte) 1));
                int i7 = ov1Var.D6;
                if (i7 == 0) {
                    ov1Var.E6 = true;
                    ov1Var.kc(false);
                    return;
                } else {
                    ov1Var.y1.c(2, i7, true);
                    ov1Var.V9();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                k53 k53Var = (k53) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new g0(k53Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(q53.f);
                ofFloat.start();
                return;
            case 2:
                ((ov1) obj4).x9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final vqa vqaVar = (vqa) obj3;
                int[] iArr = (int[]) obj2;
                wca wcaVar = (wca) obj;
                int i8 = ChatActivityEnterView.X7;
                int[] iArr2 = chatActivityEnterView.C3;
                if (chatActivityEnterView.r0 != null) {
                    final Dialog dialog = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(vqaVar, uxe.e(40, 40, 3));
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
                    gl.m3(dialog, ctb.w0(null, ctb.s8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        gl.j3(dialog, gl.B(ctb.w0(null, ctb.a7, true)) >= 0.721f);
                    }
                    chatActivityEnterView.t0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.t0;
                    chatActivityEnterView.q0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    float f5 = iArr2[1];
                    float M = gl.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.t0 + M + gl.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.u0 + M + 0.0f;
                    vqaVar.setTranslationX(M2);
                    vqaVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.q0.getLayoutParams().width * (chatActivityEnterView.T7 ? chatActivityEnterView.q0.getScaleX() : 1.0f)) / gl.M(40.0f);
                    vqaVar.setPivotX(0.0f);
                    vqaVar.setPivotY(0.0f);
                    vqaVar.setScaleX(0.75f);
                    vqaVar.setScaleY(0.75f);
                    vqaVar.getViewTreeObserver().addOnDrawListener(new yx1(vqaVar, wcaVar));
                    dialog.show();
                    if (chatActivityEnterView.T7) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.q0.setScaleX(1.0f);
                        chatActivityEnterView.q0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.q0.setAlpha(f);
                    xx1 xx1Var = chatActivityEnterView.r0;
                    boolean z2 = chatActivityEnterView.T7;
                    xt3 xt3Var = tua.q;
                    if (z2) {
                        tuaVar = null;
                        f2 = 0.5f;
                    } else {
                        tua tuaVar3 = new tua(chatActivityEnterView.q0, xt3Var);
                        f2 = 0.5f;
                        tuaVar3.m = pp1.j(0.5f, 750.0f, f);
                        tuaVar = tuaVar3;
                    }
                    boolean z3 = chatActivityEnterView.T7;
                    xt3 xt3Var2 = tua.r;
                    if (z3) {
                        f3 = f5;
                        tuaVar2 = null;
                    } else {
                        f3 = f5;
                        tua tuaVar4 = new tua(chatActivityEnterView.q0, xt3Var2);
                        tuaVar4.m = pp1.j(f2, 750.0f, f);
                        tuaVar2 = tuaVar4;
                    }
                    tua tuaVar5 = new tua(chatActivityEnterView.q0, tua.v);
                    tuaVar5.m = pp1.j(0.0f, 750.0f, f);
                    final byte b5 = 0;
                    final float f7 = f3;
                    tuaVar5.a(new yt3() { // from class: rw1
                        @Override // yt3
                        public final void a(tua tuaVar6, boolean z4, float f8, float f9) {
                            byte b6 = b5;
                            float f10 = f7;
                            float f11 = f4;
                            vqa vqaVar2 = vqaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b6) {
                                case 0:
                                    int i9 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        vqaVar2.setTranslationX(f11);
                                        vqaVar2.setTranslationY(f10);
                                        zca zcaVar = chatActivityEnterView2.q0;
                                        zcaVar.getClass();
                                        zcaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new zx1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i10 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        vqaVar2.setTranslationX(f11);
                                        vqaVar2.setTranslationY(f10);
                                        zca zcaVar2 = chatActivityEnterView2.q0;
                                        zcaVar2.getClass();
                                        zcaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new zx1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    tua tuaVar6 = new tua(vqaVar, tua.o);
                    tuaVar6.b = aze.a(M2, f4 - gl.M(6.0f), M2);
                    tuaVar6.c = true;
                    tuaVar6.m = pp1.j(f4, 700.0f, 0.75f);
                    tuaVar6.h = f4 - gl.M(6.0f);
                    tua tuaVar7 = new tua(vqaVar, tua.p);
                    tuaVar7.b = aze.a(f6, f6, gl.M(6.0f) + f7);
                    tuaVar7.c = true;
                    tuaVar7.m = pp1.j(f7, 700.0f, 0.75f);
                    tuaVar7.g = gl.M(6.0f) + f7;
                    tuaVar7.b(new ay1(f7, vqaVar));
                    final byte b6 = 1;
                    tuaVar7.a(new yt3() { // from class: rw1
                        @Override // yt3
                        public final void a(tua tuaVar62, boolean z4, float f8, float f9) {
                            byte b62 = b6;
                            float f10 = f7;
                            float f11 = f4;
                            vqa vqaVar2 = vqaVar;
                            Dialog dialog2 = dialog;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b62) {
                                case 0:
                                    int i9 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        vqaVar2.setTranslationX(f11);
                                        vqaVar2.setTranslationY(f10);
                                        zca zcaVar = chatActivityEnterView2.q0;
                                        zcaVar.getClass();
                                        zcaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new zx1(chatActivityEnterView2, dialog2, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    int i10 = ChatActivityEnterView.X7;
                                    if (dialog2.isShowing()) {
                                        vqaVar2.setTranslationX(f11);
                                        vqaVar2.setTranslationY(f10);
                                        zca zcaVar2 = chatActivityEnterView2.q0;
                                        zcaVar2.getClass();
                                        zcaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.T7) {
                                            chatActivityEnterView2.q0.setScaleX(1.0f);
                                            chatActivityEnterView2.q0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.q0.setAlpha(1.0f);
                                        chatActivityEnterView2.q0.getViewTreeObserver().addOnPreDrawListener(new zx1(chatActivityEnterView2, dialog2, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    tua tuaVar8 = new tua(vqaVar, xt3Var);
                    tuaVar8.m = pp1.j(scaleX, 1000.0f, 1.0f);
                    tua tuaVar9 = new tua(vqaVar, xt3Var2);
                    tuaVar9.m = pp1.j(scaleX, 1000.0f, 1.0f);
                    xx1Var.l(tuaVar, tuaVar2, tuaVar5, tuaVar6, tuaVar7, tuaVar8, tuaVar9);
                    return;
                }
                return;
            case 4:
                int i9 = ChatActivityEnterView.X7;
                ((ChatActivityEnterView) obj4).F1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                oy4 oy4Var = (oy4) obj3;
                rsc rscVar = (rsc) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.x6 == oy4Var) {
                    chatActivityEnterView2.x6 = null;
                }
                rscVar.setLanguagePillAlpha(1.0f);
                rscVar.setLanguageMenuUp(false);
                gl.C2(frameLayout2);
                return;
            case 6:
                b82 b82Var = (b82) obj4;
                Context context = (Context) obj3;
                ysb ysbVar = (ysb) obj;
                long j = b82Var.k0;
                final t01 t01Var = new t01((Object) b82Var, obj2, (byte) 28);
                jc jcVar = new jc((byte) 10);
                int i10 = ctb.j5;
                if (ysbVar != null) {
                    w0 = ysbVar.g(i10);
                    w02 = ysbVar.g(ctb.h5);
                    ysbVar.g(ctb.Aj);
                    ysbVar.g(ctb.Ej);
                    ysbVar.g(ctb.E8);
                    ysbVar.g(ctb.G8);
                    ysbVar.g(ctb.i6);
                    i = ysbVar.g(ctb.Ji);
                    i2 = ysbVar.g(ctb.Fi);
                    ysbVar.g(ctb.Hi);
                } else {
                    w0 = ctb.w0(null, i10, false);
                    w02 = ctb.w0(null, ctb.h5, false);
                    ctb.w0(null, ctb.Aj, false);
                    ctb.w0(null, ctb.Ej, false);
                    ctb.w0(null, ctb.E8, false);
                    ctb.w0(null, ctb.G8, false);
                    ctb.w0(null, ctb.i6, false);
                    int w03 = ctb.w0(null, ctb.Ji, false);
                    int w04 = ctb.w0(null, ctb.Fi, false);
                    ctb.w0(null, ctb.Hi, false);
                    i = w03;
                    i2 = w04;
                }
                Pattern pattern = ij.a;
                if (context != null) {
                    final int g = (int) fg7.s1(bgc.t0).l4.P.g(TimeUnit.SECONDS);
                    final red redVar = new red(context, ysbVar);
                    ((yx0) redVar.a).u0 = false;
                    final ou7 ou7Var = new ou7(context, ysbVar);
                    ou7Var.setTextColor(w0);
                    ou7Var.setTextOffset(gl.M(10.0f));
                    ou7Var.setItemCount(5);
                    final ki kiVar = new ki(context, ysbVar);
                    kiVar.setWrapSelectorWheel(true);
                    kiVar.setAllItemsCount(24);
                    kiVar.setItemCount(5);
                    kiVar.setTextColor(w0);
                    kiVar.setTextOffset(-gl.M(10.0f));
                    final li liVar = new li(context, ysbVar);
                    liVar.setWrapSelectorWheel(true);
                    liVar.setAllItemsCount(60);
                    liVar.setItemCount(5);
                    liVar.setTextColor(w0);
                    liVar.setTextOffset(-gl.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? zhVar = new zh(context, ou7Var, kiVar, liVar, (byte) 3);
                    zhVar.setOrientation(1);
                    frameLayout3.addView(zhVar, uxe.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), uxe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    zhVar.addView(frameLayout4, uxe.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView2 = new TextView(context);
                    textView2.setText(ve6.M0(2131744476, null));
                    textView2.setTextColor(w0);
                    et2.s(textView2, 1, 20.0f);
                    frameLayout4.addView(textView2, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView2.setOnTouchListener(new p8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    zhVar.addView(linearLayout, uxe.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    TextView textView3 = new TextView(context);
                    textView3.setTextSize(1, 12.0f);
                    aub.X(textView3, ctb.q5, ysbVar);
                    textView3.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    wb wbVar = new wb(context, (byte) 3);
                    wbVar.setText(ve6.M0(2131744477, null));
                    f4f.b(wbVar, 0.02f, 1.2f);
                    linearLayout.addView(ou7Var, uxe.l(0.5f, 0, nr7.s4));
                    ou7Var.setMinValue(0);
                    ou7Var.setMaxValue(365);
                    ou7Var.setWrapSelectorWheel(false);
                    ou7Var.setFormatter(new ag((byte) 1));
                    dg dgVar = new dg(g, ou7Var, kiVar, liVar, textView3);
                    ou7Var.setOnValueChangedListener(dgVar);
                    kiVar.setMinValue(0);
                    kiVar.setMaxValue(23);
                    int i11 = w02;
                    linearLayout.addView(kiVar, uxe.l(0.2f, 0, nr7.s4));
                    kiVar.setFormatter(new ag((byte) 2));
                    kiVar.setOnValueChangedListener(dgVar);
                    liVar.setMinValue(0);
                    liVar.setMaxValue(59);
                    liVar.setValue(0);
                    liVar.setFormatter(new ag((byte) 3));
                    linearLayout.addView(liVar, uxe.l(0.3f, 0, nr7.s4));
                    liVar.setOnValueChangedListener(dgVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = zhVar;
                        textView = textView3;
                    } else {
                        long j2 = 1000 * j;
                        viewGroup = zhVar;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        textView = textView3;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            liVar.setValue(calendar.get(12));
                            kiVar.setValue(calendar.get(11));
                            ou7Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    ij.g(null, null, 0L, g, 3, ou7Var, kiVar, liVar);
                    final TextView textView4 = textView;
                    ij.e(textView4, ou7Var, kiVar, liVar);
                    wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    wbVar.setGravity(17);
                    wbVar.setTextColor(i);
                    wbVar.setTextSize(1, 14.0f);
                    wbVar.setTypeface(gl.o());
                    wbVar.setBackground(usb.e(i2, 24.0f));
                    viewGroup.addView(wbVar, uxe.t(-1, 48, 83, 14, 15, 14, 16));
                    wbVar.setOnClickListener(new View.OnClickListener() { // from class: eg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            ou7 ou7Var2 = ou7Var;
                            ki kiVar2 = kiVar;
                            li liVar2 = liVar;
                            boolean g2 = ij.g(null, null, 0L, j3, 3, ou7Var2, kiVar2, liVar2);
                            ij.e(textView4, ou7Var2, kiVar2, liVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, ou7Var2.getValue());
                            calendar2.set(11, kiVar2.getValue());
                            calendar2.set(12, liVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            t01Var.y((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((yx0) redVar.a).w0.run();
                        }
                    });
                    viewGroup.addView(textView4, uxe.t(-1, -2, 83, 14, 0, 14, 16));
                    yx0 yx0Var = (yx0) redVar.a;
                    yx0Var.N = frameLayout3;
                    yx0Var.show();
                    yx0Var.setOnDismissListener(new h5(jcVar, zArr, (byte) 3));
                    yx0Var.o0(i11);
                    yx0Var.H(i11);
                    return;
                }
                return;
            case 7:
                ((w82) obj4).K.e5((xk0) obj3, (TL_iv.PageBlock) obj2);
                ((ix5) obj).v();
                return;
            case 8:
                ((pb2) obj4).a0((hd[]) obj3, (TLRPC.Chat) obj2, (yf5) obj);
                return;
            case 9:
                te2 te2Var = (te2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                te2Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.e0(password);
                    te2Var.e0(twoStepVerificationActivity.d0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                eh2 eh2Var2 = (eh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                TLRPC.User user = (TLRPC.User) obj2;
                ke keVar = (ke) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    keVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eh2Var2.getParentActivity());
                String M0 = ve6.M0(R.string.AppName, "AppName");
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = ve6.a0(null, null, 2131754343, ogc.r(user));
                alertDialog$Builder.j(ve6.M0(2131747550, "OK"), new fe1(keVar, b2));
                alertDialog$Builder.g(ve6.M0(2131752562, "Cancel"), null);
                eh2Var2.showDialog(hdVar);
                return;
            case 11:
                dh2 dh2Var2 = (dh2) obj4;
                ArrayList arrayList3 = (ArrayList) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                eh2 eh2Var3 = dh2Var2.E;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    gl.d3(new wd7((Object) dh2Var2, (Object) new ArrayList(), (Object) new gl6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = ve6.D0().S0(lowerCase2, true, false);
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
                gl6 gl6Var = new gl6();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLObject tLObject3 = (TLObject) arrayList3.get(i13);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            strArr = strArr3;
                            dh2Var = dh2Var2;
                            B1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            strArr = strArr3;
                            dh2Var = dh2Var2;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                B1 = a87.B1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            } else {
                                eh2Var = eh2Var3;
                                arrayList = arrayList3;
                                i3 = size;
                                i4 = i13;
                                i13 = i4 + 1;
                                dh2Var2 = dh2Var;
                                strArr3 = strArr;
                                size = i3;
                                eh2Var3 = eh2Var;
                                arrayList3 = arrayList;
                            }
                        }
                        if (B1 > 0) {
                            TLRPC.User X1 = eh2Var3.getMessagesController().X1(Long.valueOf(B1));
                            arrayList2 = arrayList3;
                            i3 = size;
                            if (X1.id == eh2Var3.getUserConfig().e()) {
                                eh2Var = eh2Var3;
                                arrayList = arrayList2;
                                i4 = i13;
                                i13 = i4 + 1;
                                dh2Var2 = dh2Var;
                                strArr3 = strArr;
                                size = i3;
                                eh2Var3 = eh2Var;
                                arrayList3 = arrayList;
                            } else {
                                lowerCase = ogc.r(X1).toLowerCase();
                                String p = ogc.p(X1);
                                String str4 = X1.first_name;
                                eh2Var = eh2Var3;
                                str2 = X1.last_name;
                                str = str4;
                                K = p;
                                z = false;
                            }
                        } else {
                            arrayList2 = arrayList3;
                            i3 = size;
                            TLRPC.Chat M02 = eh2Var3.getMessagesController().M0(Long.valueOf(-B1));
                            lowerCase = M02.title.toLowerCase();
                            z = false;
                            K = ae2.K(M02, false);
                            str = M02.title;
                            eh2Var = eh2Var3;
                            str2 = null;
                        }
                        arrayList = arrayList2;
                        i4 = i13;
                        String S02 = ve6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i14 = 0;
                        while (true) {
                            if (i14 < i12) {
                                boolean z5 = z4;
                                String str5 = strArr[i14];
                                if (lowerCase.startsWith(str5) || mm9.s(" ", str5, lowerCase) || (S02 != null && (S02.startsWith(str5) || mm9.s(" ", str5, S02)))) {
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
                                        arrayList6.add(gl.s0(str, str2, str5));
                                    } else {
                                        arrayList6.add(gl.s0(m00.i("@", K), null, "@" + str5));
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
                        dh2Var2 = dh2Var;
                        strArr3 = strArr;
                        size = i3;
                        eh2Var3 = eh2Var;
                        arrayList3 = arrayList;
                    }
                }
                eh2 eh2Var4 = eh2Var3;
                String[] strArr4 = strArr3;
                dh2 dh2Var3 = dh2Var2;
                if (arrayList4 != null) {
                    for (int i15 = 0; i15 < arrayList4.size(); i15++) {
                        TLRPC.User X12 = eh2Var4.getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i15)).user_id));
                        if (X12.id != eh2Var4.getUserConfig().e()) {
                            String lowerCase3 = ogc.r(X12).toLowerCase();
                            String S03 = ve6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i16 = 0;
                            while (true) {
                                if (i16 < i12) {
                                    String str6 = strArr4[i16];
                                    if (lowerCase3.startsWith(str6) || mm9.s(" ", str6, lowerCase3) || (S03 != null && (S03.startsWith(str6) || mm9.s(" ", str6, S03)))) {
                                        c = 1;
                                    } else {
                                        String p2 = ogc.p(X12);
                                        if (p2 != null && p2.startsWith(str6)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList6.add(gl.s0(X12.first_name, X12.last_name, str6));
                                        } else {
                                            arrayList6.add(gl.s0("@" + ogc.p(X12), null, "@" + str6));
                                        }
                                        arrayList5.add(X12);
                                        gl6Var.k(X12.id, X12);
                                    } else {
                                        i16++;
                                    }
                                }
                            }
                        }
                    }
                }
                gl.d3(new wd7((Object) dh2Var3, (Object) arrayList5, (Object) gl6Var, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                return;
            case 12:
                xd3 xd3Var = (xd3) obj4;
                db0 db0Var = (db0) obj3;
                String str7 = db0Var.a;
                lac lacVar = (lac) obj2;
                ba0 ba0Var = (ba0) obj;
                xd3Var.getClass();
                Logger logger = xd3.f;
                try {
                    gac a = xd3Var.c.a(str7);
                    if (a == null) {
                        String str8 = "Transport backend '" + str7 + "' is not registered";
                        logger.warning(str8);
                        lacVar.d(new IllegalArgumentException(str8));
                    } else {
                        xd3Var.e.f(new iv2(xd3Var, db0Var, ((he1) a).a(ba0Var), b3));
                        lacVar.d(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    lacVar.d(e);
                    return;
                }
            case 13:
                kcb kcbVar = (kcb) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    DictationAsr.g0((float[]) obj4, (vn3) obj3, kcbVar, zArr2);
                    return;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    gl.d3(new bi3(zArr2, kcbVar, b4));
                    return;
                }
            case 14:
                DictationAsr.H((String) obj4, (boolean[]) obj3, (v7c) obj2, (vn3) obj);
                return;
            case 15:
                u24 u24Var = (u24) obj4;
                hd[] hdVarArr = (hd[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                red redVar2 = (red) obj;
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                hdVarArr[0] = null;
                if (tLObject4 instanceof TLRPC.TL_emojiURL) {
                    y01.u(((x24) u24Var.c.b).G.getContext(), ((TLRPC.TL_emojiURL) tLObject4).url);
                    ((yx0) redVar2.a).w0.run();
                    return;
                }
                return;
            case 16:
                r34 r34Var = (r34) obj4;
                TLRPC.TL_messages_getStickers tL_messages_getStickers = (TLRPC.TL_messages_getStickers) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList8 = r34Var.s;
                s34 s34Var = r34Var.x;
                if (s34Var.N == r34Var.b) {
                    s34Var.M = 0;
                    if (tL_messages_getStickers.emoticon.equals(r34Var.a)) {
                        if (!(tLObject5 instanceof TLRPC.TL_messages_stickers)) {
                            runnable.run();
                            return;
                        }
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject5;
                        int size2 = arrayList8.size();
                        int size3 = tL_messages_stickers.stickers.size();
                        for (int i17 = 0; i17 < size3; i17++) {
                            TLRPC.Document document = tL_messages_stickers.stickers.get(i17);
                            if (r34Var.w.indexOfKey(document.id) < 0) {
                                arrayList8.add(document);
                            }
                        }
                        if (size2 != arrayList8.size()) {
                            r34Var.f.put(arrayList8, s34Var.O);
                            if (size2 == 0) {
                                r34Var.h.add(arrayList8);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 17:
                ge4 ge4Var = (ge4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                ge4Var.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                ge4Var.c();
                for (int i18 = 0; i18 < arrayList9.size(); i18++) {
                    try {
                        ((a87) arrayList9.get(i18)).K(false);
                    } finally {
                        try {
                            ae4.g(th, true);
                            return;
                        } finally {
                        }
                    }
                }
                jArr[0] = System.currentTimeMillis() - currentTimeMillis;
                return;
            case 18:
                ge4 ge4Var2 = (ge4) obj4;
                ArrayList arrayList10 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                ge4Var2.getClass();
                try {
                    ge4Var2.c();
                    fe4 fe4Var = new fe4();
                    for (int i19 = 0; i19 < arrayList10.size(); i19++) {
                        fe4 e2 = ge4Var2.e(((h61) arrayList10.get(i19)).a, fe4Var);
                        if (e2 != null) {
                            long j3 = e2.a;
                            if (j3 != 0) {
                                ArrayList arrayList11 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList11 == null) {
                                    arrayList11 = new ArrayList();
                                    longSparseArray.put(e2.a, arrayList11);
                                }
                                ((h61) arrayList10.get(i19)).d = e2.c == 23;
                                arrayList11.add((h61) arrayList10.get(i19));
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
                ((ve4) obj4).s((String) obj3, (String) obj2, (pab) obj, null, true, false);
                return;
            case 20:
                a();
                return;
            case 21:
                ((yk3) obj4).P4(((Integer) obj3).intValue());
                gl.e3(new oh4((gy1) obj2, (e) obj, (byte) 9), 200L);
                return;
            case 22:
                e eVar = (e) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                x01 x01Var = (x01) obj3;
                hd hdVar2 = (hd) obj;
                if (eVar != null && tL_error2 != null) {
                    p31.b0(eVar).g0(tL_error2, false);
                }
                if ((eVar instanceof ov1) && tL_error2 == null) {
                    ((ov1) eVar).Bc();
                }
                x01Var.c(false);
                hdVar2.dismiss();
                return;
            case 23:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((s55) obj3).close();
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
                l85 l85Var = (l85) obj4;
                o51 o51Var = (o51) obj3;
                int[] iArr3 = (int[]) obj2;
                o51 o51Var2 = (o51) obj;
                boolean a2 = l85Var.a();
                o51Var.setText(ve6.M0(iArr3[0] == 2 ? 2131742554 : 2131742811, null));
                o51Var.setEnabled((a2 || l85Var.d || ((i5 = iArr3[0]) != 1 && i5 != 2)) ? false : true);
                o51Var2.setEnabled((a2 || l85Var.d) ? false : true);
                return;
        }
    }

    public /* synthetic */ po1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
