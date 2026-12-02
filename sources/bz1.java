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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bz1 implements Runnable {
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

    public /* synthetic */ bz1(al6 al6Var, TLObject tLObject, TLRPC.TL_error tL_error, cu8 cu8Var, int i, gu8 gu8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = al6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = cu8Var;
        this.n = i;
        this.s = gu8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        rtc rtcVar;
        ArrayList arrayList;
        ChatActivityEnterView chatActivityEnterView;
        ttc ttcVar;
        c cVar;
        iz4 iz4Var;
        gm0 gm0Var;
        yl0 yl0Var;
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
                gz1 gz1Var = (gz1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                otc otcVar = (otc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                rtc rtcVar2 = (rtc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                bw1 bw1Var = chatActivityEnterView2.E3;
                iz4 iz4Var2 = new iz4(context, gz1Var, chatActivityEnterView2.K4, new cz1(cVar2, frameLayout, b2));
                iz4Var2.c0 = true;
                iz4Var2.a0 = true;
                iz4Var2.M = ol.M(220.0f);
                iz4Var2.L = 0;
                int i2 = ChatActivityEnterView.Y7;
                ob2 G0 = chatActivityEnterView2.G0();
                im0 im0Var = chatActivityEnterView2.K1;
                iz4Var2.S = (im0Var == null || G0 == null || (gm0Var = G0.r) == null || (yl0Var = gm0Var.w) == null) ? null : im0Var.c(iz4Var2, yl0Var, false);
                iz4Var2.W = new f11(iz4Var2, otcVar, (byte) 22);
                iz4Var2.V = new po1(otcVar, frameLayout, gz1Var, (byte) 11);
                otcVar.setLanguageMenuUp(true);
                int J0 = chatActivityEnterView2.J0(xtb.G6);
                int M = layoutParams.topMargin - ol.M(28.0f);
                int i3 = 0;
                int i4 = 0;
                while (i3 < arrayList2.size()) {
                    i4 += ol.M((i3 >= arrayList3.size() || arrayList3.get(i3) == null) ? 44.0f : 54.0f);
                    i3++;
                }
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                chatActivityEnterView2.getLocationInWindow(iArr2);
                int M2 = ol.M(8.0f);
                if (bw1Var == null || bw1Var.getActionBar() == null) {
                    c = 1;
                } else {
                    int[] iArr3 = new int[2];
                    bw1Var.getActionBar().getLocationInWindow(iArr3);
                    c = 1;
                    M2 = ol.M(8.0f) + bw1Var.getActionBar().getHeight() + (iArr3[1] - iArr[1]);
                }
                int i5 = M2;
                int M3 = (iArr2[c] - iArr[c]) - ol.M(8.0f);
                int M4 = (M3 - i5) - ol.M(12.0f);
                boolean z = M < ol.M(198.0f) && M4 > M;
                if (z) {
                    iz4Var2.T = i5;
                    iz4Var2.U = M3;
                }
                int min = Math.min(i4, ol.M(286.0f));
                int M5 = ol.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new p8((byte) 29));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    ttc ttcVar2 = i6 < arrayList3.size() ? (ttc) arrayList3.get(i6) : null;
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    String str = ttcVar2 != null ? ttcVar2.a : null;
                    boolean z2 = i6 == i;
                    j63 j63Var = cp3.J0;
                    k7 k7Var = new k7(context2, charSequence, str, J0, z2);
                    int i7 = J0;
                    FrameLayout frameLayout2 = frameLayout;
                    otc otcVar2 = otcVar;
                    k7Var.setBackground(xtb.f0(xtb.p1(0.08f, i7), 2, -1));
                    if (ttcVar2 == null) {
                        k7Var.setOnClickListener(new he((Object) iz4Var2, (Object) rtcVar2, i6, (byte) 4));
                        c cVar3 = cVar2;
                        rtcVar = rtcVar2;
                        cVar = cVar3;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        ttcVar = ttcVar2;
                        iz4Var = iz4Var2;
                        J0 = i7;
                    } else {
                        J0 = i7;
                        c cVar4 = cVar2;
                        rtcVar = rtcVar2;
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        ttcVar = ttcVar2;
                        cVar = cVar4;
                        iz4Var = iz4Var2;
                        k7Var.setOnClickListener(new qf((Object) cVar4, (Object) ttcVar, J0, (Object) iz4Var2, (byte) 3));
                    }
                    linearLayout.addView(k7Var, new LinearLayout.LayoutParams(-1, ol.M(ttcVar != null ? 54.0f : 44.0f)));
                    i6++;
                    rtc rtcVar3 = rtcVar;
                    cVar2 = cVar;
                    rtcVar2 = rtcVar3;
                    iz4Var2 = iz4Var;
                    chatActivityEnterView2 = chatActivityEnterView;
                    otcVar = otcVar2;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                ViewGroup viewGroup = frameLayout;
                otc otcVar3 = otcVar;
                iz4 iz4Var3 = iz4Var2;
                c cVar5 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout3 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout3.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                iz4Var3.a(frameLayout3, Math.round(min2 / ol.p) + 12, null);
                frameLayout3.setBackground(null);
                if (frameLayout3.getParent() instanceof View) {
                    ((View) frameLayout3.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new nt(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.y6 = iz4Var3;
                iz4Var3.R = new cp1(cVar5, iz4Var3, otcVar3, viewGroup, (byte) 5);
                viewGroup.addView(iz4Var3, new FrameLayout.LayoutParams(-1, -1));
                iz4Var3.setFocusableInTouchMode(true);
                iz4Var3.setOnKeyListener(new dz1(iz4Var3, (byte) 0));
                iz4Var3.requestFocus();
                iz4Var3.g();
                break;
            case 1:
                c cVar6 = (c) obj8;
                otc otcVar4 = (otc) obj5;
                FrameLayout frameLayout4 = (FrameLayout) obj6;
                gz1 gz1Var2 = (gz1) obj7;
                RectF rectF = (RectF) obj4;
                rtc rtcVar4 = (rtc) obj;
                cVar6.getClass();
                otcVar4.getLocationInWindow(new int[2]);
                frameLayout4.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) gz1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + r1[0]) - r2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + r1[1]) - r2[1]);
                gz1Var2.setLayoutParams(layoutParams2);
                gz1Var2.post(new bz1(cVar6, gz1Var2, frameLayout4, otcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, rtcVar4));
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr4 = (int[]) obj6;
                ok5 ok5Var = (ok5) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.C1;
                if (tLObject instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        zg7.s1(launchActivity.P).b4(tL_messages_chats.chats, false);
                        iArr4[0] = launchActivity.z0(this.n, ok5Var, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        break;
                    }
                }
                try {
                    ok5Var.run();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                launchActivity.F0(qj.E(launchActivity, pf6.M0(2131751411, null), pf6.M0(2131748638, null)));
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                ok5 ok5Var2 = (ok5) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.C1;
                try {
                    ok5Var2.run();
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                if (tLObject2 != null) {
                    zg7.s1(i).i4(authorizationform.users, false);
                    launchActivity2.t0(new b68(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str3, str4, str5, authorizationform, (TL_account.Password) tLObject2));
                    break;
                }
                break;
            case 4:
                al6 al6Var = (al6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                cu8 cu8Var = (cu8) obj5;
                gu8 gu8Var = (gu8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                sl6 sl6Var = al6Var.w;
                a61 a61Var = al6Var.b;
                ve4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    if (!(tLObject3 instanceof TLRPC.TL_boolFalse)) {
                        if (tL_error != null) {
                            al6Var.e = tL_error.text;
                            new b41(sl6Var.a0, null).g0(tL_error, false);
                            break;
                        }
                    } else {
                        al6Var.e = "RESPONSE_FALSE";
                        new b41(sl6Var.a0, null).H(R.raw.error, pf6.a0(null, null, 2131743519, "RESPONSE_FALSE"));
                        break;
                    }
                } else {
                    a61Var.i(pf6.a0(null, null, 2131745682, cu8Var.a), false, true);
                    a61Var.g(i == 7 ? pf6.M0(2131745686, null) : pf6.H(',', "SMSFeePurchaseTextDays", i), false);
                    a61Var.setLoading(false);
                    a61Var.setOnClickListener(new uh(al6Var, gu8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    break;
                }
                break;
            default:
                c3b c3bVar = (c3b) obj8;
                ((boolean[]) obj7)[0] = true;
                c3bVar.Y((t87) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new l1b(c3bVar, (boolean[]) obj3, this.n, (qic) obj2, (qic) obj));
                break;
        }
    }

    public /* synthetic */ bz1(c3b c3bVar, boolean[] zArr, t87 t87Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, qic qicVar, qic qicVar2) {
        this.a = (byte) 5;
        this.b = c3bVar;
        this.e = zArr;
        this.d = t87Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = qicVar;
        this.r = qicVar2;
    }

    public /* synthetic */ bz1(c cVar, gz1 gz1Var, FrameLayout frameLayout, otc otcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, rtc rtcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = gz1Var;
        this.d = frameLayout;
        this.c = otcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rtcVar;
    }

    public /* synthetic */ bz1(c cVar, otc otcVar, FrameLayout frameLayout, gz1 gz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, rtc rtcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = otcVar;
        this.d = frameLayout;
        this.e = gz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rtcVar;
    }

    public /* synthetic */ bz1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
