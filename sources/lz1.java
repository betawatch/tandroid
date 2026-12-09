// default package

import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ int n;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ lz1(wm6 wm6Var, TLObject tLObject, TLRPC.TL_error tL_error, uw8 uw8Var, int i, xw8 xw8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = wm6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = uw8Var;
        this.n = i;
        this.s = xw8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        hwc hwcVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        jwc jwcVar;
        c cVar;
        w05 w05Var;
        qm0 qm0Var;
        im0 im0Var;
        byte b = this.a;
        int i = this.n;
        Object obj = this.r;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.s;
        Object obj5 = this.c;
        Object obj6 = this.d;
        Object obj7 = this.e;
        Object obj8 = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                c cVar2 = (c) obj8;
                pz1 pz1Var = (pz1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                dwc dwcVar = (dwc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                hwc hwcVar2 = (hwc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                kw1 kw1Var = chatActivityEnterView2.E3;
                w05 w05Var2 = new w05(context, pz1Var, chatActivityEnterView2.K4, new mz1(cVar2, frameLayout, b2));
                w05Var2.c0 = true;
                w05Var2.a0 = true;
                w05Var2.M = bm.M(220.0f);
                w05Var2.L = 0;
                int i2 = ChatActivityEnterView.W7;
                yb2 F0 = chatActivityEnterView2.F0();
                sm0 sm0Var = chatActivityEnterView2.K1;
                w05Var2.S = (sm0Var == null || F0 == null || (qm0Var = F0.r) == null || (im0Var = qm0Var.w) == null) ? null : sm0Var.c(w05Var2, im0Var, false);
                w05Var2.W = new q11(w05Var2, dwcVar, (byte) 22);
                w05Var2.V = new yo1(dwcVar, frameLayout, pz1Var, (byte) 11);
                dwcVar.setLanguageMenuUp(true);
                int I0 = chatActivityEnterView2.I0(nwb.G6);
                int M = layoutParams.topMargin - bm.M(28.0f);
                int i3 = 0;
                int i4 = 0;
                while (i3 < arrayList2.size()) {
                    i4 += bm.M((i3 >= arrayList3.size() || arrayList3.get(i3) == null) ? 44.0f : 54.0f);
                    i3++;
                }
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                chatActivityEnterView2.getLocationInWindow(iArr2);
                int M2 = bm.M(8.0f);
                if (kw1Var == null || kw1Var.getActionBar() == null) {
                    c = 1;
                } else {
                    int[] iArr3 = new int[2];
                    kw1Var.getActionBar().getLocationInWindow(iArr3);
                    c = 1;
                    M2 = bm.M(8.0f) + kw1Var.getActionBar().getHeight() + (iArr3[1] - iArr[1]);
                }
                int i5 = M2;
                int M3 = (iArr2[c] - iArr[c]) - bm.M(8.0f);
                int M4 = (M3 - i5) - bm.M(12.0f);
                boolean z = M < bm.M(198.0f) && M4 > M;
                if (z) {
                    w05Var2.T = i5;
                    w05Var2.U = M3;
                }
                int min = Math.min(i4, bm.M(286.0f));
                int M5 = bm.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, bm.M(6.0f), 0, bm.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new r8((byte) 29));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    jwc jwcVar2 = i6 < arrayList3.size() ? (jwc) arrayList3.get(i6) : null;
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    String str = jwcVar2 != null ? jwcVar2.a : null;
                    boolean z2 = i6 == i;
                    t63 t63Var = lp3.J0;
                    m7 m7Var = new m7(context2, charSequence, str, I0, z2);
                    int i7 = I0;
                    FrameLayout frameLayout2 = frameLayout;
                    dwc dwcVar2 = dwcVar;
                    m7Var.setBackground(nwb.f0(nwb.r1(0.08f, i7), 2, -1));
                    if (jwcVar2 == null) {
                        m7Var.setOnClickListener(new ue((Object) w05Var2, (Object) hwcVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        hwcVar = hwcVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        jwcVar = jwcVar2;
                        w05Var = w05Var2;
                        I0 = i7;
                    } else {
                        I0 = i7;
                        c cVar4 = cVar2;
                        hwcVar = hwcVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        jwcVar = jwcVar2;
                        cVar = cVar4;
                        w05Var = w05Var2;
                        m7Var.setOnClickListener(new dg((Object) cVar4, (Object) jwcVar, I0, (Object) w05Var2, (byte) 3));
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(-1, bm.M(jwcVar != null ? 54.0f : 44.0f)));
                    i6++;
                    hwc hwcVar3 = hwcVar;
                    cVar2 = cVar;
                    hwcVar2 = hwcVar3;
                    w05Var2 = w05Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    dwcVar = dwcVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                ViewGroup viewGroup = frameLayout;
                dwc dwcVar3 = dwcVar;
                w05 w05Var3 = w05Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout3 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout3.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                w05Var3.a(frameLayout3, Math.round(min2 / bm.p) + 12, null);
                frameLayout3.setBackground(null);
                if (frameLayout3.getParent() instanceof View) {
                    ((View) frameLayout3.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new zt(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.w6 = w05Var3;
                w05Var3.R = new np1(cVar5, w05Var3, dwcVar3, viewGroup, (byte) 5);
                viewGroup.addView(w05Var3, new FrameLayout.LayoutParams(-1, -1));
                w05Var3.setFocusableInTouchMode(true);
                w05Var3.setOnKeyListener(new nz1(w05Var3, (byte) 0));
                w05Var3.requestFocus();
                w05Var3.g();
                break;
            case 1:
                c cVar6 = (c) obj8;
                dwc dwcVar4 = (dwc) obj5;
                FrameLayout frameLayout4 = (FrameLayout) obj6;
                pz1 pz1Var2 = (pz1) obj7;
                RectF rectF = (RectF) obj4;
                hwc hwcVar4 = (hwc) obj;
                cVar6.getClass();
                dwcVar4.getLocationInWindow(new int[2]);
                frameLayout4.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) pz1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + r1[0]) - r2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + r1[1]) - r2[1]);
                pz1Var2.setLayoutParams(layoutParams2);
                pz1Var2.post(new lz1(cVar6, pz1Var2, frameLayout4, dwcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, hwcVar4));
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr4 = (int[]) obj6;
                g76 g76Var = (g76) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        xi7.s1(launchActivity.P).d4(tL_messages_chats.chats, false);
                        iArr4[0] = launchActivity.z0(this.n, g76Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        break;
                    }
                }
                try {
                    g76Var.run();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                launchActivity.F0(dk.E(launchActivity, kh6.M0(2131751412, null), kh6.M0(2131748630, null)));
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                g76 g76Var2 = (g76) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.C1;
                try {
                    g76Var2.run();
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
                if (tLObject2 != null) {
                    xi7.s1(i).k4(authorizationform.users, false);
                    launchActivity2.t0(new w88(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    break;
                }
                break;
            case 4:
                wm6 wm6Var = (wm6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                uw8 uw8Var = (uw8) obj5;
                xw8 xw8Var = (xw8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                nn6 nn6Var = wm6Var.w;
                l61 l61Var = wm6Var.b;
                mf4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    if (!(tLObject3 instanceof TLRPC.TL_boolFalse)) {
                        if (tL_error != null) {
                            wm6Var.e = tL_error.text;
                            new m41(nn6Var.a0, null).g0(tL_error, false);
                            break;
                        }
                    } else {
                        wm6Var.e = "RESPONSE_FALSE";
                        new m41(nn6Var.a0, null).H(R.raw.error, kh6.a0(null, null, 2131743466, "RESPONSE_FALSE"));
                        break;
                    }
                } else {
                    l61Var.i(kh6.a0(null, null, 2131745631, uw8Var.a), false, true);
                    l61Var.g(i == 7 ? kh6.M0(2131745635, null) : kh6.H(',', "SMSFeePurchaseTextDays", i), false);
                    l61Var.setLoading(false);
                    l61Var.setOnClickListener(new hi(wm6Var, xw8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    break;
                }
                break;
            default:
                s5b s5bVar = (s5b) obj8;
                ((boolean[]) obj7)[0] = true;
                s5bVar.Y((pa7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new c4b(s5bVar, (boolean[]) obj3, this.n, (glc) obj2, (glc) obj));
                break;
        }
    }

    public /* synthetic */ lz1(s5b s5bVar, boolean[] zArr, pa7 pa7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, glc glcVar, glc glcVar2) {
        this.a = (byte) 5;
        this.b = s5bVar;
        this.e = zArr;
        this.d = pa7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = glcVar;
        this.r = glcVar2;
    }

    public /* synthetic */ lz1(c cVar, pz1 pz1Var, FrameLayout frameLayout, dwc dwcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, hwc hwcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = pz1Var;
        this.d = frameLayout;
        this.c = dwcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = hwcVar;
    }

    public /* synthetic */ lz1(c cVar, dwc dwcVar, FrameLayout frameLayout, pz1 pz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, hwc hwcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = dwcVar;
        this.d = frameLayout;
        this.e = pz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = hwcVar;
    }

    public /* synthetic */ lz1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.e = obj;
        this.d = obj2;
        this.n = i;
        this.c = obj3;
        this.s = obj4;
        this.f = obj5;
        this.h = obj6;
        this.r = obj7;
    }
}
