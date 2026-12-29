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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.b;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qp1(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        js4 js4Var = (js4) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.c;
        ubf ubfVar = (ubf) this.e;
        int i = -1;
        js4Var.t2 = -1;
        e eVar = js4Var.q1;
        ik4.F0(tL_error, eVar, v41.b0(eVar));
        int i2 = 0;
        if (tLObject == null) {
            js4Var.f2.a(false);
            return;
        }
        if (tLObject instanceof y1d) {
            y1d y1dVar = (y1d) tLObject;
            ArrayList<rvc> arrayList = y1dVar.updates;
            if (arrayList.isEmpty()) {
                rvc rvcVar = y1dVar.update;
                if (rvcVar instanceof gxc) {
                    i = ((gxc) rvcVar).id;
                }
            } else {
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    if (arrayList.get(i2) instanceof gxc) {
                        i = ((gxc) arrayList.get(i2)).id;
                        break;
                    }
                    i2++;
                }
            }
        }
        if (js4Var.T1 instanceof o9d) {
            eVar.getMessagesController().n3(true, new b81((Object) js4Var, (Object) ubfVar, i, (byte) 2));
            return;
        }
        if (js4Var.U1 != null) {
            eVar.getMessagesController().F(js4Var.S1, true);
        }
        js4Var.u2 = true;
        js4Var.dismiss();
        ubfVar.a(Integer.valueOf(i));
    }

    private final void b() {
        e eVar = (e) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        e21 e21Var = (e21) this.c;
        ze zeVar = (ze) this.e;
        if (eVar != null && tL_error != null) {
            v41.b0(eVar).g0(tL_error, false);
        }
        if ((eVar instanceof yv1) && tL_error == null) {
            ((yv1) eVar).Vc();
        }
        e21Var.c(false);
        zeVar.dismiss();
    }

    private final void c() {
        ka5 ka5Var;
        c cVar = (c) this.b;
        TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        b bVar = (b) this.e;
        if (wallettransaction.pending || wallettransaction.failed || TextUtils.isEmpty(wallettransaction.id)) {
            wallettransaction.pending = false;
            wallettransaction.failed = true;
            cVar.r.remove(wallettransaction);
            ubf ubfVar = (ubf) cVar.q.remove(wallettransaction);
            if (ubfVar != null) {
                ubfVar.a(Boolean.FALSE);
            }
            if (nftitem != null && (ka5Var = cVar.o) != null) {
                ka5Var.i(wallettransaction);
            }
            bVar.l();
            bVar.j();
            bVar.h();
            cVar.g0();
        }
    }

    private final void d() {
        byte[] bArr = (byte[]) this.b;
        ca5 ca5Var = (ca5) this.c;
        String str = (String) this.d;
        mc5 mc5Var = (mc5) this.e;
        if (bArr == null) {
            ca5Var.a(str);
        } else {
            mc5Var.a(bArr);
        }
    }

    private final void e() {
        String h;
        JSONObject jSONObject;
        uc5 uc5Var = (uc5) this.b;
        pa5 pa5Var = (pa5) this.c;
        rc5 rc5Var = (rc5) this.d;
        ca5 ca5Var = (ca5) this.e;
        try {
            jSONObject = WalletEngine2.signData(pa5Var, rc5Var.a, rc5Var.h, rc5Var.g, j0i.c(rc5Var.k), uc5.n(rc5Var.a.manifest.url), uc5Var.f.getCurrentTime());
            h = null;
        } catch (Exception e) {
            h = uc5.h("sign data", e);
            jSONObject = null;
        }
        nm.h3(new qg7((Object) uc5Var, (Object) rc5Var, (Object) pa5Var, (Object) ca5Var, (Object) jSONObject, (Object) h, (byte) 15));
    }

    private final void f() {
        ((uc5) this.b).l((lvc) this.c, (String) this.d, (a82) this.e);
    }

    private final void g() {
        uc5 uc5Var = (uc5) this.b;
        qc5 qc5Var = (qc5) this.c;
        fn3 fn3Var = (fn3) this.d;
        lvc lvcVar = (lvc) this.e;
        c cVar = uc5Var.b;
        String A = cVar.A();
        byte[] G = cVar.G();
        byte[] bArr = G == null ? null : (byte[]) G.clone();
        ca5 ca5Var = new ca5((Object) qc5Var, (Object) fn3Var, (byte) 3);
        if (A == null || bArr == null) {
            ca5Var.a("Wallet is not ready");
        } else {
            cVar.H(true, false, false, new rb5(uc5Var, ca5Var, lvcVar, A, bArr, qc5Var, (byte) 0));
        }
    }

    private final void h() {
        int i;
        hd5 hd5Var = (hd5) this.b;
        w61 w61Var = (w61) this.c;
        int[] iArr = (int[]) this.d;
        w61 w61Var2 = (w61) this.e;
        boolean a = hd5Var.a();
        boolean z = false;
        w61Var.setText(fj6.M0(iArr[0] == 2 ? 2131742315 : 2131742576, null));
        w61Var.setEnabled((a || hd5Var.d || ((i = iArr[0]) != 1 && i != 2)) ? false : true);
        if (!a && !hd5Var.d) {
            z = true;
        }
        w61Var2.setEnabled(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b6, code lost:
    
        if (r2 != false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c5, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, lj] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float f;
        float f2;
        sza szaVar;
        sza szaVar2;
        Dialog dialog;
        int v0;
        int v02;
        int i;
        int i2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int i3;
        ArrayList arrayList;
        int i4;
        long G1;
        vh2 vh2Var;
        uh2 uh2Var;
        String[] strArr;
        int i5;
        String lowerCase;
        boolean z;
        String K;
        String str;
        String str2;
        String str3;
        ?? r5;
        CountDownLatch countDownLatch;
        byte b = this.a;
        byte b2 = 4;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj4;
                cn7 cn7Var = (cn7) obj;
                ifd ifdVar = (ifd) ((TLObject) obj3);
                if (((TLRPC.TL_error) obj2) == null && !ifdVar.messages.isEmpty()) {
                    int i6 = ifdVar.messages.get(0).id;
                    dc7 dc7Var = (dc7) yv1Var.L6[0].get(i6);
                    cn7Var.a.b(new cl7(cn7Var, i6, yv1Var.q6, (byte) 4));
                    if (dc7Var != null) {
                        TLRPC.Message message = dc7Var.k;
                        message.media_unread = true;
                        message.mentioned = true;
                    }
                    yv1Var.l(i6, 0, false, 0, true, 0);
                    return;
                }
                if (ifdVar != null) {
                    yv1Var.I6 = ifdVar.count;
                } else {
                    yv1Var.I6 = 0;
                }
                cn7Var.a.b(new ql7(cn7Var, yv1Var.b(), yv1Var.q6, yv1Var.I6, (byte) 1));
                int i7 = yv1Var.I6;
                if (i7 == 0) {
                    yv1Var.J6 = true;
                    yv1Var.Dc(false);
                    return;
                } else {
                    yv1Var.C1.c(2, i7, true);
                    yv1Var.ha();
                    return;
                }
            case 1:
                ImageView imageView = (ImageView) obj2;
                ImageView imageView2 = (ImageView) obj;
                ((long[]) obj4)[0] = SystemClock.elapsedRealtime();
                if (!((boolean[]) obj3)[0]) {
                    imageView = imageView2;
                }
                c63 c63Var = (c63) imageView.getDrawable();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new f0(c63Var, (byte) 29));
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(i63.f);
                ofFloat.start();
                return;
            case 2:
                ((yv1) obj4).J9((TLRPC.TL_messageMediaWebPage) obj3, (TLRPC.TL_webPageAttributeStory) obj2, (p) obj);
                return;
            case 3:
                final ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                final rva rvaVar = (rva) obj3;
                int[] iArr = (int[]) obj2;
                vha vhaVar = (vha) obj;
                float f3 = ChatActivityEnterView.s9;
                int[] iArr2 = chatActivityEnterView.F3;
                if (chatActivityEnterView.u0 != null) {
                    Dialog dialog2 = new Dialog(chatActivityEnterView.getContext(), R.style.TransparentDialogNoAnimation);
                    FrameLayout frameLayout = new FrameLayout(chatActivityEnterView.getContext());
                    frameLayout.addView(rvaVar, euh.e(40, 40, 3));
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
                    nm.q3(dialog2, yle.v0(null, yle.m8, true) == -1);
                    if (Build.VERSION.SDK_INT >= 26) {
                        nm.n3(dialog2, nm.B(yle.v0(null, yle.U6, true)) >= 0.721f);
                    }
                    chatActivityEnterView.w0 = chatActivityEnterView.getRootWindowInsets().getSystemWindowInsetLeft() + chatActivityEnterView.w0;
                    chatActivityEnterView.t0.getLocationInWindow(iArr2);
                    final float f4 = iArr2[0];
                    final float f5 = iArr2[1];
                    float M = nm.M(5.0f);
                    float M2 = iArr[0] + chatActivityEnterView.w0 + M + nm.M(4.0f) + 0.0f;
                    float f6 = iArr[1] + chatActivityEnterView.x0 + M + 0.0f;
                    rvaVar.setTranslationX(M2);
                    rvaVar.setTranslationY(f6);
                    float scaleX = (chatActivityEnterView.t0.getLayoutParams().width * (chatActivityEnterView.o9 ? chatActivityEnterView.t0.getScaleX() : 1.0f)) / nm.M(40.0f);
                    rvaVar.setPivotX(0.0f);
                    rvaVar.setPivotY(0.0f);
                    rvaVar.setScaleX(0.75f);
                    rvaVar.setScaleY(0.75f);
                    rvaVar.getViewTreeObserver().addOnDrawListener(new my1(rvaVar, vhaVar));
                    dialog2.show();
                    if (chatActivityEnterView.o9) {
                        f = 1.0f;
                    } else {
                        f = 1.0f;
                        chatActivityEnterView.t0.setScaleX(1.0f);
                        chatActivityEnterView.t0.setScaleY(1.0f);
                    }
                    chatActivityEnterView.t0.setAlpha(f);
                    ly1 ly1Var = chatActivityEnterView.u0;
                    boolean z2 = chatActivityEnterView.o9;
                    ew3 ew3Var = sza.q;
                    if (z2) {
                        f2 = 0.5f;
                        szaVar = null;
                    } else {
                        sza szaVar3 = new sza(chatActivityEnterView.t0, ew3Var);
                        f2 = 0.5f;
                        szaVar3.m = oq1.k(0.5f, 750.0f, f);
                        szaVar = szaVar3;
                    }
                    boolean z3 = chatActivityEnterView.o9;
                    ew3 ew3Var2 = sza.r;
                    if (z3) {
                        dialog = dialog2;
                        szaVar2 = null;
                    } else {
                        dialog = dialog2;
                        szaVar2 = new sza(chatActivityEnterView.t0, ew3Var2);
                        szaVar2.m = oq1.k(f2, 750.0f, f);
                    }
                    sza szaVar4 = new sza(chatActivityEnterView.t0, sza.v);
                    szaVar4.m = oq1.k(0.0f, 750.0f, f);
                    final byte b3 = 0;
                    final Dialog dialog3 = dialog;
                    szaVar4.a(new fw3() { // from class: fx1
                        @Override // fw3
                        public final void a(sza szaVar5, boolean z4, float f7, float f8) {
                            byte b4 = b3;
                            float f9 = f5;
                            float f10 = f4;
                            rva rvaVar2 = rvaVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b4) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        rvaVar2.setTranslationX(f10);
                                        rvaVar2.setTranslationY(f9);
                                        zha zhaVar = chatActivityEnterView2.t0;
                                        zhaVar.getClass();
                                        zhaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new ny1(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        rvaVar2.setTranslationX(f10);
                                        rvaVar2.setTranslationY(f9);
                                        zha zhaVar2 = chatActivityEnterView2.t0;
                                        zhaVar2.getClass();
                                        zhaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new ny1(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    sza szaVar5 = new sza(rvaVar, sza.o);
                    szaVar5.b = mvh.a(M2, f4 - nm.M(6.0f), M2);
                    szaVar5.c = true;
                    szaVar5.m = oq1.k(f4, 700.0f, 0.75f);
                    szaVar5.h = f4 - nm.M(6.0f);
                    sza szaVar6 = new sza(rvaVar, sza.p);
                    szaVar6.b = mvh.a(f6, f6, nm.M(6.0f) + f5);
                    szaVar6.c = true;
                    szaVar6.m = oq1.k(f5, 700.0f, 0.75f);
                    szaVar6.g = nm.M(6.0f) + f5;
                    szaVar6.b(new oy1(f5, rvaVar));
                    final byte b4 = 1;
                    szaVar6.a(new fw3() { // from class: fx1
                        @Override // fw3
                        public final void a(sza szaVar52, boolean z4, float f7, float f8) {
                            byte b42 = b4;
                            float f9 = f5;
                            float f10 = f4;
                            rva rvaVar2 = rvaVar;
                            Dialog dialog4 = dialog3;
                            ChatActivityEnterView chatActivityEnterView2 = chatActivityEnterView;
                            switch (b42) {
                                case 0:
                                    float f11 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        rvaVar2.setTranslationX(f10);
                                        rvaVar2.setTranslationY(f9);
                                        zha zhaVar = chatActivityEnterView2.t0;
                                        zhaVar.getClass();
                                        zhaVar.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new ny1(chatActivityEnterView2, dialog4, (byte) 0));
                                        break;
                                    }
                                    break;
                                default:
                                    float f12 = ChatActivityEnterView.s9;
                                    if (dialog4.isShowing()) {
                                        rvaVar2.setTranslationX(f10);
                                        rvaVar2.setTranslationY(f9);
                                        zha zhaVar2 = chatActivityEnterView2.t0;
                                        zhaVar2.getClass();
                                        zhaVar2.a(false, false, 0.0f);
                                        if (!chatActivityEnterView2.o9) {
                                            chatActivityEnterView2.t0.setScaleX(1.0f);
                                            chatActivityEnterView2.t0.setScaleY(1.0f);
                                        }
                                        chatActivityEnterView2.t0.setAlpha(1.0f);
                                        chatActivityEnterView2.t0.getViewTreeObserver().addOnPreDrawListener(new ny1(chatActivityEnterView2, dialog4, (byte) 1));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    sza szaVar7 = new sza(rvaVar, ew3Var);
                    szaVar7.m = oq1.k(scaleX, 1000.0f, 1.0f);
                    sza szaVar8 = new sza(rvaVar, ew3Var2);
                    szaVar8.m = oq1.k(scaleX, 1000.0f, 1.0f);
                    ly1Var.l(szaVar, szaVar2, szaVar4, szaVar5, szaVar6, szaVar7, szaVar8);
                    return;
                }
                return;
            case 4:
                float f7 = ChatActivityEnterView.s9;
                ((ChatActivityEnterView) obj4).L1(((Boolean) obj3).booleanValue(), ((Integer) obj2).intValue(), ((Integer) obj).intValue(), 0L, true);
                return;
            case 5:
                t25 t25Var = (t25) obj3;
                iof iofVar = (iof) obj2;
                FrameLayout frameLayout2 = (FrameLayout) obj;
                ChatActivityEnterView chatActivityEnterView2 = ((org.telegram.ui.Components.c) obj4).a;
                if (chatActivityEnterView2.z6 == t25Var) {
                    chatActivityEnterView2.z6 = null;
                }
                iofVar.setLanguagePillAlpha(1.0f);
                iofVar.setLanguageMenuUp(false);
                nm.F2(frameLayout2);
                return;
            case 6:
                p82 p82Var = (p82) obj4;
                Context context = (Context) obj3;
                ule uleVar = (ule) obj;
                long j = p82Var.n0;
                final z11 z11Var = new z11((Object) p82Var, obj2, (byte) 28);
                sd sdVar = new sd((byte) 10);
                if (uleVar != null) {
                    i2 = uleVar.f(yle.d5);
                    v0 = uleVar.f(yle.b5);
                    uleVar.f(yle.sj);
                    uleVar.f(yle.wj);
                    uleVar.f(yle.y8);
                    uleVar.f(yle.A8);
                    uleVar.f(yle.c6);
                    v02 = uleVar.f(yle.Bi);
                    i = uleVar.f(yle.xi);
                    uleVar.f(yle.zi);
                } else {
                    int v03 = yle.v0(null, yle.d5, false);
                    v0 = yle.v0(null, yle.b5, false);
                    yle.v0(null, yle.sj, false);
                    yle.v0(null, yle.wj, false);
                    yle.v0(null, yle.y8, false);
                    yle.v0(null, yle.A8, false);
                    yle.v0(null, yle.c6, false);
                    v02 = yle.v0(null, yle.Bi, false);
                    int v04 = yle.v0(null, yle.xi, false);
                    yle.v0(null, yle.zi, false);
                    i = v04;
                    i2 = v03;
                }
                Pattern pattern = qk.a;
                if (context != null) {
                    final int g = (int) mk7.w1(t9f.w0).r4.W.g(TimeUnit.SECONDS);
                    final j75 j75Var = new j75(context, uleVar);
                    ((dz0) j75Var.b).x0 = false;
                    final c08 c08Var = new c08(context, uleVar);
                    c08Var.setTextColor(i2);
                    c08Var.setTextOffset(nm.M(10.0f));
                    c08Var.setItemCount(5);
                    final vj vjVar = new vj(context, uleVar);
                    vjVar.setWrapSelectorWheel(true);
                    vjVar.setAllItemsCount(24);
                    vjVar.setItemCount(5);
                    vjVar.setTextColor(i2);
                    vjVar.setTextOffset(-nm.M(10.0f));
                    final wj wjVar = new wj(context, uleVar);
                    wjVar.setWrapSelectorWheel(true);
                    wjVar.setAllItemsCount(60);
                    wjVar.setItemCount(5);
                    wjVar.setTextColor(i2);
                    wjVar.setTextOffset(-nm.M(34.0f));
                    ?? frameLayout3 = new FrameLayout(context);
                    ?? ljVar = new lj(context, c08Var, vjVar, wjVar, (byte) 3);
                    ljVar.setOrientation(1);
                    frameLayout3.addView(ljVar, euh.c(-1.0f, -1));
                    frameLayout3.addView(new FrameLayout(context), euh.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 120.0f));
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    ljVar.addView(frameLayout4, euh.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(fj6.M0(2131744247, null));
                    textView.setTextColor(i2);
                    eu2.t(textView, 1, 20.0f);
                    frameLayout4.addView(textView, euh.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new q8((byte) 6));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ljVar.addView(linearLayout, euh.q(-1, -2, 1.0f, 0, 0, 23, 0, 23));
                    final TextView textView2 = new TextView(context);
                    textView2.setTextSize(1, 12.0f);
                    ane.X(textView2, yle.k5, uleVar);
                    textView2.setGravity(17);
                    final Calendar calendar = Calendar.getInstance();
                    yb ybVar = new yb(context, (byte) 7);
                    ybVar.setText(fj6.M0(2131744248, null));
                    u0i.b(ybVar, 0.02f, 1.2f);
                    linearLayout.addView(c08Var, euh.l(0.5f, 0, ex7.s4));
                    c08Var.setMinValue(0);
                    c08Var.setMaxValue(365);
                    c08Var.setWrapSelectorWheel(false);
                    c08Var.setFormatter(new sh((byte) 2));
                    wh whVar = new wh(g, c08Var, vjVar, wjVar, textView2);
                    c08Var.setOnValueChangedListener(whVar);
                    vjVar.setMinValue(0);
                    vjVar.setMaxValue(23);
                    int i8 = v0;
                    linearLayout.addView(vjVar, euh.l(0.2f, 0, ex7.s4));
                    vjVar.setFormatter(new sh((byte) 3));
                    vjVar.setOnValueChangedListener(whVar);
                    wjVar.setMinValue(0);
                    wjVar.setMaxValue(59);
                    wjVar.setValue(0);
                    wjVar.setFormatter(new sh((byte) 4));
                    linearLayout.addView(wjVar, euh.l(0.3f, 0, ex7.s4));
                    wjVar.setOnValueChangedListener(whVar);
                    if (j <= 0 || j == 2147483646) {
                        viewGroup = frameLayout3;
                        viewGroup2 = ljVar;
                        i3 = v02;
                    } else {
                        long j2 = 1000 * j;
                        viewGroup = frameLayout3;
                        viewGroup2 = ljVar;
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        i3 = v02;
                        int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j2);
                        if (timeInMillis >= 0) {
                            wjVar.setValue(calendar.get(12));
                            vjVar.setValue(calendar.get(11));
                            c08Var.setValue(timeInMillis);
                        }
                    }
                    final boolean[] zArr = {true};
                    qk.g(null, null, 0L, g, 3, c08Var, vjVar, wjVar);
                    qk.e(textView2, c08Var, vjVar, wjVar);
                    ybVar.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
                    ybVar.setGravity(17);
                    ybVar.setTextColor(i3);
                    ybVar.setTextSize(1, 14.0f);
                    ybVar.setTypeface(nm.o());
                    ybVar.setBackground(qle.e(i, 24.0f));
                    ViewGroup viewGroup3 = viewGroup2;
                    viewGroup3.addView(ybVar, euh.t(-1, 48, 83, 14, 15, 14, 16));
                    ybVar.setOnClickListener(new View.OnClickListener() { // from class: xh
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            zArr[0] = false;
                            long j3 = g;
                            c08 c08Var2 = c08Var;
                            vj vjVar2 = vjVar;
                            wj wjVar2 = wjVar;
                            boolean g2 = qk.g(null, null, 0L, j3, 3, c08Var2, vjVar2, wjVar2);
                            qk.e(textView2, c08Var2, vjVar2, wjVar2);
                            long currentTimeMillis = System.currentTimeMillis();
                            Calendar calendar2 = calendar;
                            calendar2.setTimeInMillis(currentTimeMillis);
                            calendar2.add(6, c08Var2.getValue());
                            calendar2.set(11, vjVar2.getValue());
                            calendar2.set(12, wjVar2.getValue());
                            if (g2) {
                                calendar2.set(13, 0);
                                calendar2.set(14, 0);
                            }
                            z11Var.C((int) (calendar2.getTimeInMillis() / 1000), 0, true);
                            ((dz0) j75Var.b).z0.run();
                        }
                    });
                    viewGroup3.addView(textView2, euh.t(-1, -2, 83, 14, 0, 14, 16));
                    dz0 dz0Var = (dz0) j75Var.b;
                    dz0Var.Q = viewGroup;
                    dz0Var.show();
                    dz0Var.setOnDismissListener(new h5(sdVar, zArr, (byte) 3));
                    dz0Var.p0(i8);
                    dz0Var.E(i8);
                    return;
                }
                return;
            case 7:
                ((i92) obj4).N.h5((nm0) obj3, (TL_iv.PageBlock) obj2);
                ((h16) obj).v();
                return;
            case 8:
                ((ec2) obj4).j0((ze[]) obj3, (bxb) obj2, (pj5) obj);
                return;
            case 9:
                mf2 mf2Var = (mf2) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj3;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                mf2Var.getClass();
                if (tL_error == null) {
                    j6d j6dVar = (j6d) tLObject;
                    twoStepVerificationActivity.H = j6dVar;
                    TwoStepVerificationActivity.n0(j6dVar);
                    mf2Var.n0(twoStepVerificationActivity.m0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 10:
                vh2 vh2Var2 = (vh2) obj4;
                TLObject tLObject2 = (TLObject) obj3;
                k2d k2dVar = (k2d) obj2;
                uf ufVar = (uf) obj;
                if (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ufVar.a(1);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vh2Var2.getParentActivity());
                String M0 = fj6.M0(R.string.AppName, "AppName");
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.a0(null, null, 2131754343, faf.r(k2dVar));
                alertDialog$Builder.j(fj6.M0(2131747363, "OK"), new md1((Object) ufVar, (byte) 27));
                alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                vh2Var2.showDialog(zeVar);
                return;
            case 11:
                uh2 uh2Var2 = (uh2) obj4;
                ArrayList arrayList2 = (ArrayList) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                vh2 vh2Var3 = uh2Var2.H;
                String lowerCase2 = ((String) obj3).trim().toLowerCase();
                if (lowerCase2.length() == 0) {
                    nm.h3(new yh7((Object) uh2Var2, (Object) new ArrayList(), (Object) new sp6(), (Object) new ArrayList(), (Object) new ArrayList(), (byte) 25));
                    return;
                }
                String S0 = fj6.D0().S0(lowerCase2, true, false);
                if (lowerCase2.equals(S0) || S0.length() == 0) {
                    S0 = null;
                }
                int i9 = (S0 != null ? 1 : 0) + 1;
                String[] strArr2 = new String[i9];
                strArr2[0] = lowerCase2;
                if (S0 != null) {
                    strArr2[1] = S0;
                }
                ArrayList arrayList4 = new ArrayList();
                sp6 sp6Var = new sp6();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size) {
                        TLObject tLObject3 = (TLObject) arrayList2.get(i10);
                        if (tLObject3 instanceof TLRPC.ChatParticipant) {
                            arrayList = arrayList2;
                            i4 = size;
                            G1 = ((TLRPC.ChatParticipant) tLObject3).user_id;
                        } else {
                            arrayList = arrayList2;
                            i4 = size;
                            if (tLObject3 instanceof TLRPC.ChannelParticipant) {
                                G1 = dc7.G1(((TLRPC.ChannelParticipant) tLObject3).peer);
                            }
                            vh2Var = vh2Var3;
                            uh2Var = uh2Var2;
                            strArr = strArr2;
                            i5 = i10;
                            i10 = i5 + 1;
                            arrayList2 = arrayList;
                            size = i4;
                            vh2Var3 = vh2Var;
                            uh2Var2 = uh2Var;
                            strArr2 = strArr;
                        }
                        if (G1 > 0) {
                            k2d b22 = vh2Var3.getMessagesController().b2(Long.valueOf(G1));
                            if (b22.id != vh2Var3.getUserConfig().e()) {
                                lowerCase = faf.r(b22).toLowerCase();
                                K = faf.p(b22);
                                vh2Var = vh2Var3;
                                str = b22.first_name;
                                uh2Var = uh2Var2;
                                str2 = b22.last_name;
                                z = false;
                            }
                            vh2Var = vh2Var3;
                            uh2Var = uh2Var2;
                            strArr = strArr2;
                            i5 = i10;
                            i10 = i5 + 1;
                            arrayList2 = arrayList;
                            size = i4;
                            vh2Var3 = vh2Var;
                            uh2Var2 = uh2Var;
                            strArr2 = strArr;
                        } else {
                            vh2Var = vh2Var3;
                            bxb O0 = vh2Var.getMessagesController().O0(Long.valueOf(-G1));
                            lowerCase = O0.title.toLowerCase();
                            z = false;
                            K = qe2.K(O0, false);
                            str = O0.title;
                            uh2Var = uh2Var2;
                            str2 = null;
                        }
                        strArr = strArr2;
                        i5 = i10;
                        String S02 = fj6.D0().S0(lowerCase, true, z);
                        if (lowerCase.equals(S02)) {
                            S02 = null;
                        }
                        boolean z4 = false;
                        int i11 = 0;
                        while (true) {
                            if (i11 < i9) {
                                boolean z5 = z4;
                                String str4 = strArr[i11];
                                if (lowerCase.startsWith(str4) || y69.s(" ", str4, lowerCase) || (S02 != null && (S02.startsWith(str4) || y69.s(" ", str4, S02)))) {
                                    str3 = S02;
                                    r5 = 1;
                                } else if (K == null || !K.startsWith(str4)) {
                                    str3 = S02;
                                    r5 = z5;
                                } else {
                                    str3 = S02;
                                    r5 = 2;
                                }
                                if (r5 != 0) {
                                    if (r5 == 1) {
                                        arrayList5.add(nm.s0(str, str2, str4));
                                    } else {
                                        arrayList5.add(nm.s0(h50.i("@", K), null, "@" + str4));
                                    }
                                    arrayList6.add(tLObject3);
                                } else {
                                    i11++;
                                    z4 = r5;
                                    S02 = str3;
                                }
                            }
                        }
                        i10 = i5 + 1;
                        arrayList2 = arrayList;
                        size = i4;
                        vh2Var3 = vh2Var;
                        uh2Var2 = uh2Var;
                        strArr2 = strArr;
                    }
                }
                vh2 vh2Var4 = vh2Var3;
                uh2 uh2Var3 = uh2Var2;
                String[] strArr3 = strArr2;
                if (arrayList3 != null) {
                    for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                        k2d b23 = vh2Var4.getMessagesController().b2(Long.valueOf(((zzb) arrayList3.get(i12)).user_id));
                        if (b23.id != vh2Var4.getUserConfig().e()) {
                            String lowerCase3 = faf.r(b23).toLowerCase();
                            String S03 = fj6.D0().S0(lowerCase3, true, false);
                            if (lowerCase3.equals(S03)) {
                                S03 = null;
                            }
                            char c = 0;
                            int i13 = 0;
                            while (true) {
                                if (i13 < i9) {
                                    String str5 = strArr3[i13];
                                    if (lowerCase3.startsWith(str5) || y69.s(" ", str5, lowerCase3) || (S03 != null && (S03.startsWith(str5) || y69.s(" ", str5, S03)))) {
                                        c = 1;
                                    } else {
                                        String p = faf.p(b23);
                                        if (p != null && p.startsWith(str5)) {
                                            c = 2;
                                        }
                                    }
                                    if (c != 0) {
                                        if (c == 1) {
                                            arrayList5.add(nm.s0(b23.first_name, b23.last_name, str5));
                                        } else {
                                            arrayList5.add(nm.s0("@" + faf.p(b23), null, "@" + str5));
                                        }
                                        arrayList4.add(b23);
                                        sp6Var.k(b23.id, b23);
                                    } else {
                                        i13++;
                                    }
                                }
                            }
                        }
                    }
                }
                nm.h3(new yh7((Object) uh2Var3, (Object) arrayList4, (Object) sp6Var, (Object) arrayList5, (Object) arrayList6, (byte) 25));
                return;
            case 12:
                lf3 lf3Var = (lf3) obj4;
                vc0 vc0Var = (vc0) obj3;
                String str6 = vc0Var.a;
                i4f i4fVar = (i4f) obj2;
                tb0 tb0Var = (tb0) obj;
                lf3Var.getClass();
                Logger logger = lf3.f;
                try {
                    d4f a = lf3Var.c.a(str6);
                    if (a == null) {
                        String str7 = "Transport backend '" + str6 + "' is not registered";
                        logger.warning(str7);
                        i4fVar.c(new IllegalArgumentException(str7));
                    } else {
                        lf3Var.e.i(new fw2(lf3Var, vc0Var, ((jf1) a).a(tb0Var), b2));
                        i4fVar.c(null);
                    }
                    return;
                } catch (Exception e) {
                    logger.warning("Error scheduling event " + e.getMessage());
                    i4fVar.c(e);
                    return;
                }
            case 13:
                s44 s44Var = (s44) obj4;
                ze[] zeVarArr = (ze[]) obj2;
                TLObject tLObject4 = (TLObject) obj3;
                j75 j75Var2 = (j75) obj;
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                if (tLObject4 instanceof c2c) {
                    f21.u(((v44) s44Var.c.b).J.getContext(), ((c2c) tLObject4).url);
                    ((dz0) j75Var2.b).z0.run();
                    return;
                }
                return;
            case 14:
                o54 o54Var = (o54) obj4;
                f3e f3eVar = (f3e) obj2;
                TLObject tLObject5 = (TLObject) obj3;
                Runnable runnable = (Runnable) obj;
                ArrayList arrayList7 = o54Var.s;
                p54 p54Var = o54Var.x;
                if (p54Var.Q == o54Var.b) {
                    p54Var.P = 0;
                    if (f3eVar.emoticon.equals(o54Var.a)) {
                        if (!(tLObject5 instanceof ygd)) {
                            runnable.run();
                            return;
                        }
                        ygd ygdVar = (ygd) tLObject5;
                        int size2 = arrayList7.size();
                        int size3 = ygdVar.stickers.size();
                        for (int i14 = 0; i14 < size3; i14++) {
                            TLRPC.Document document = ygdVar.stickers.get(i14);
                            if (o54Var.w.indexOfKey(document.id) < 0) {
                                arrayList7.add(document);
                            }
                        }
                        if (size2 != arrayList7.size()) {
                            o54Var.f.put(arrayList7, p54Var.R);
                            if (size2 == 0) {
                                o54Var.h.add(arrayList7);
                            }
                        }
                    }
                    runnable.run();
                    return;
                }
                return;
            case 15:
                ch4 ch4Var = (ch4) obj4;
                ArrayList arrayList8 = (ArrayList) obj3;
                long[] jArr = (long[]) obj2;
                countDownLatch = (CountDownLatch) obj;
                ch4Var.getClass();
                ThreadLocal threadLocal = ch4.k;
                long currentTimeMillis = System.currentTimeMillis();
                ch4Var.c();
                boolean z6 = arrayList8.size() > 1;
                if (z6) {
                    threadLocal.set(new HashSet());
                }
                for (int i15 = 0; i15 < arrayList8.size(); i15++) {
                    try {
                        ((dc7) arrayList8.get(i15)).L(false);
                    } catch (Throwable th) {
                        try {
                            ug4.g(th, true);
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
                ch4 ch4Var2 = (ch4) obj4;
                ArrayList arrayList9 = (ArrayList) obj3;
                LongSparseArray longSparseArray = (LongSparseArray) obj2;
                countDownLatch = (CountDownLatch) obj;
                ch4Var2.getClass();
                try {
                    ch4Var2.c();
                    bh4 bh4Var = new bh4();
                    for (int i16 = 0; i16 < arrayList9.size(); i16++) {
                        bh4 f8 = ch4Var2.f(((p71) arrayList9.get(i16)).a, bh4Var);
                        if (f8 != null) {
                            long j3 = f8.a;
                            if (j3 != 0) {
                                ArrayList arrayList10 = (ArrayList) longSparseArray.get(j3);
                                if (arrayList10 == null) {
                                    arrayList10 = new ArrayList();
                                    longSparseArray.put(f8.a, arrayList10);
                                }
                                ((p71) arrayList9.get(i16)).d = f8.c == 23;
                                arrayList10.add((p71) arrayList9.get(i16));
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
                ((rh4) obj4).s((String) obj3, (String) obj2, (ifb) obj, null, true, false);
                return;
            case 18:
                a();
                return;
            case 19:
                ((an3) obj4).Y4(((Integer) obj3).intValue());
                nm.i3(new nj4((ox1) obj2, (e) obj, (byte) 18), 200L);
                return;
            case 20:
                ((mm1) obj3).K0(((j15) obj4).a, (TLRPC.TL_premiumGiftOption) obj2, (String) obj);
                return;
            case 21:
                b();
                return;
            case 22:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj2;
                b bVar = (b) obj;
                ((pa5) obj3).close();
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
                f();
                return;
            case 27:
                g();
                return;
            case 28:
                h();
                return;
            default:
                og5 og5Var = (og5) obj4;
                bxb bxbVar = (bxb) obj3;
                g8c g8cVar = (g8c) obj2;
                ayc aycVar = (ayc) obj;
                j5 j5Var = og5Var.m1;
                oe2 oe2Var = new oe2();
                og5Var.S2 = oe2Var;
                oe2Var.b = new a4c();
                oe2 oe2Var2 = og5Var.S2;
                r3c r3cVar = oe2Var2.b;
                r3cVar.participants_count = 0;
                r3cVar.version = 1;
                r3cVar.can_start_video = true;
                r3cVar.can_change_join_muted = true;
                oe2Var2.c = bxbVar == null ? 0L : bxbVar.id;
                r3cVar.schedule_date = og5Var.b4;
                r3cVar.flags |= 128;
                oe2Var2.C = j5Var;
                oe2Var2.y(g8cVar);
                oe2 oe2Var3 = og5Var.S2;
                r3c r3cVar2 = oe2Var3.b;
                r3c r3cVar3 = aycVar.call;
                r3cVar2.access_hash = r3cVar3.access_hash;
                r3cVar2.id = r3cVar3.id;
                oe2Var3.f();
                tg5 tg5Var = og5Var.g4;
                oe2 oe2Var4 = og5Var.S2;
                tg5Var.c = oe2Var4;
                og5Var.S3.setGroupCall(oe2Var4);
                ni5 ni5Var = og5Var.f4;
                oe2 oe2Var5 = og5Var.S2;
                ni5Var.c = oe2Var5;
                og5Var.U1.J0(j5Var.a, oe2Var5.h(false));
                mk7 w1 = mk7.w1(j5Var.a);
                oe2 oe2Var6 = og5Var.S2;
                w1.m4(oe2Var6.c, oe2Var6);
                return;
        }
    }

    public /* synthetic */ qp1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
    }
}
