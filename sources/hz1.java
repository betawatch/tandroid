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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz1 implements Runnable {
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

    public /* synthetic */ hz1(wm6 wm6Var, TLObject tLObject, TLRPC.TL_error tL_error, lw8 lw8Var, int i, ow8 ow8Var, TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode, String str, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 4;
        this.b = wm6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = lw8Var;
        this.n = i;
        this.s = ow8Var;
        this.f = tL_inputStorePaymentAuthCode;
        this.h = str;
        this.r = tL_payments_canPurchaseStore;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        yvc yvcVar;
        ArrayList arrayList;
        c cVar;
        ChatActivityEnterView chatActivityEnterView;
        awc awcVar;
        w05 w05Var;
        rm0 rm0Var;
        jm0 jm0Var;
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
                lz1 lz1Var = (lz1) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                uvc uvcVar = (uvc) obj5;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                yvc yvcVar2 = (yvc) obj;
                cVar2.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar2.a;
                Context context = chatActivityEnterView2.getContext();
                hw1 hw1Var = chatActivityEnterView2.E3;
                w05 w05Var2 = new w05(context, lz1Var, chatActivityEnterView2.K4, new iz1(cVar2, frameLayout, b2));
                w05Var2.c0 = true;
                w05Var2.a0 = true;
                w05Var2.M = am.M(220.0f);
                w05Var2.L = 0;
                int i2 = ChatActivityEnterView.W7;
                wb2 F0 = chatActivityEnterView2.F0();
                tm0 tm0Var = chatActivityEnterView2.K1;
                w05Var2.S = (tm0Var == null || F0 == null || (rm0Var = F0.r) == null || (jm0Var = rm0Var.w) == null) ? null : tm0Var.c(w05Var2, jm0Var, false);
                w05Var2.W = new q11(w05Var2, uvcVar, (byte) 22);
                w05Var2.V = new wo1(uvcVar, frameLayout, lz1Var, (byte) 10);
                uvcVar.setLanguageMenuUp(true);
                int I0 = chatActivityEnterView2.I0(jwb.G6);
                int M = layoutParams.topMargin - am.M(28.0f);
                int i3 = 0;
                int i4 = 0;
                while (i3 < arrayList2.size()) {
                    i4 += am.M((i3 >= arrayList3.size() || arrayList3.get(i3) == null) ? 44.0f : 54.0f);
                    i3++;
                }
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout.getLocationInWindow(iArr);
                chatActivityEnterView2.getLocationInWindow(iArr2);
                int M2 = am.M(8.0f);
                if (hw1Var == null || hw1Var.getActionBar() == null) {
                    c = 1;
                } else {
                    int[] iArr3 = new int[2];
                    hw1Var.getActionBar().getLocationInWindow(iArr3);
                    c = 1;
                    M2 = am.M(8.0f) + hw1Var.getActionBar().getHeight() + (iArr3[1] - iArr[1]);
                }
                int i5 = M2;
                int M3 = (iArr2[c] - iArr[c]) - am.M(8.0f);
                int M4 = (M3 - i5) - am.M(12.0f);
                boolean z = M < am.M(198.0f) && M4 > M;
                if (z) {
                    w05Var2.T = i5;
                    w05Var2.U = M3;
                }
                int min = Math.min(i4, am.M(286.0f));
                int M5 = am.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, am.M(6.0f), 0, am.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new r8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    awc awcVar2 = i6 < arrayList3.size() ? (awc) arrayList3.get(i6) : null;
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList2.get(i6);
                    String str = awcVar2 != null ? awcVar2.a : null;
                    boolean z2 = i6 == i;
                    r63 r63Var = kp3.J0;
                    m7 m7Var = new m7(context2, charSequence, str, I0, z2);
                    int i7 = I0;
                    FrameLayout frameLayout2 = frameLayout;
                    uvc uvcVar2 = uvcVar;
                    m7Var.setBackground(jwb.f0(jwb.r1(0.08f, i7), 2, -1));
                    if (awcVar2 == null) {
                        m7Var.setOnClickListener(new te((Object) w05Var2, (Object) yvcVar2, i6, (byte) 4));
                        arrayList = arrayList3;
                        chatActivityEnterView = chatActivityEnterView2;
                        awcVar = awcVar2;
                        I0 = i7;
                        cVar = cVar2;
                        yvcVar = yvcVar2;
                        w05Var = w05Var2;
                    } else {
                        I0 = i7;
                        c cVar3 = cVar2;
                        yvcVar = yvcVar2;
                        arrayList = arrayList3;
                        cVar = cVar3;
                        chatActivityEnterView = chatActivityEnterView2;
                        awcVar = awcVar2;
                        w05Var = w05Var2;
                        m7Var.setOnClickListener(new cg((Object) cVar, (Object) awcVar, I0, (Object) w05Var2, (byte) 3));
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(-1, am.M(awcVar != null ? 54.0f : 44.0f)));
                    i6++;
                    w05Var2 = w05Var;
                    yvcVar2 = yvcVar;
                    chatActivityEnterView2 = chatActivityEnterView;
                    uvcVar = uvcVar2;
                    cVar2 = cVar;
                    arrayList3 = arrayList;
                    frameLayout = frameLayout2;
                }
                ViewGroup viewGroup = frameLayout;
                uvc uvcVar3 = uvcVar;
                w05 w05Var3 = w05Var2;
                c cVar4 = cVar2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout3 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout3.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                w05Var3.a(frameLayout3, Math.round(min2 / am.p) + 12, null);
                frameLayout3.setBackground(null);
                if (frameLayout3.getParent() instanceof View) {
                    ((View) frameLayout3.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i > 0) {
                    scrollView.post(new zt(scrollView, i, min2, (byte) 2));
                }
                chatActivityEnterView3.w6 = w05Var3;
                w05Var3.R = new lp1(cVar4, w05Var3, uvcVar3, viewGroup, (byte) 5);
                viewGroup.addView(w05Var3, new FrameLayout.LayoutParams(-1, -1));
                w05Var3.setFocusableInTouchMode(true);
                w05Var3.setOnKeyListener(new jz1(w05Var3, (byte) 0));
                w05Var3.requestFocus();
                w05Var3.g();
                break;
            case 1:
                c cVar5 = (c) obj8;
                uvc uvcVar4 = (uvc) obj5;
                FrameLayout frameLayout4 = (FrameLayout) obj6;
                lz1 lz1Var2 = (lz1) obj7;
                RectF rectF = (RectF) obj4;
                yvc yvcVar3 = (yvc) obj;
                cVar5.getClass();
                uvcVar4.getLocationInWindow(new int[2]);
                frameLayout4.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) lz1Var2.getLayoutParams();
                layoutParams2.leftMargin = Math.round((rectF.left + r5[0]) - r2[0]);
                layoutParams2.topMargin = Math.round((rectF.top + r5[1]) - r2[1]);
                lz1Var2.setLayoutParams(layoutParams2);
                lz1Var2.post(new hz1(cVar5, lz1Var2, frameLayout4, uvcVar4, layoutParams2, (ArrayList) obj3, (ArrayList) obj2, this.n, yvcVar3));
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                b76 b76Var = (b76) obj7;
                TLObject tLObject = (TLObject) obj6;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) obj5;
                TL_account.getAuthorizationForm getauthorizationform = (TL_account.getAuthorizationForm) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.D1;
                try {
                    b76Var.run();
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                if (tLObject != null) {
                    li7.s1(i).k4(authorizationform.users, false);
                    launchActivity.t0(new m88(5, getauthorizationform.bot_id, getauthorizationform.scope, getauthorizationform.public_key, str2, str3, str4, authorizationform, (TL_account.Password) tLObject));
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                TLObject tLObject2 = (TLObject) obj7;
                int[] iArr4 = (int[]) obj6;
                b76 b76Var2 = (b76) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str6 = LaunchActivity.D1;
                if (tLObject2 instanceof TLRPC.TL_messages_chats) {
                    TLRPC.TL_messages_chats tL_messages_chats = (TLRPC.TL_messages_chats) tLObject2;
                    if (!tL_messages_chats.chats.isEmpty()) {
                        li7.s1(launchActivity2.P).d4(tL_messages_chats.chats, false);
                        iArr4[0] = launchActivity2.z0(this.n, b76Var2, num, num2, l, num3, null, tL_messages_chats.chats.get(0), null, null, 0, -1);
                        break;
                    }
                }
                try {
                    b76Var2.run();
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
                launchActivity2.F0(ck.E(launchActivity2, jh6.M0(2131751413, null), jh6.M0(2131748622, null)));
                break;
            case 4:
                wm6 wm6Var = (wm6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                lw8 lw8Var = (lw8) obj5;
                ow8 ow8Var = (ow8) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                String str7 = (String) obj2;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) obj;
                nn6 nn6Var = wm6Var.w;
                l61 l61Var = wm6Var.b;
                lf4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (!(tLObject3 instanceof TLRPC.TL_boolTrue)) {
                    if (!(tLObject3 instanceof TLRPC.TL_boolFalse)) {
                        if (tL_error != null) {
                            wm6Var.e = tL_error.text;
                            new m41(nn6Var.a0, null).g0(tL_error, false);
                            break;
                        }
                    } else {
                        wm6Var.e = "RESPONSE_FALSE";
                        new m41(nn6Var.a0, null).H(R.raw.error, jh6.a0(null, null, 2131743452, "RESPONSE_FALSE"));
                        break;
                    }
                } else {
                    l61Var.i(jh6.a0(null, null, 2131745623, lw8Var.a), false, true);
                    l61Var.g(i == 7 ? jh6.M0(2131745627, null) : jh6.H(',', "SMSFeePurchaseTextDays", i), false);
                    l61Var.setLoading(false);
                    l61Var.setOnClickListener(new gi(wm6Var, ow8Var, tL_inputStorePaymentAuthCode, str7, tL_payments_canPurchaseStore, (byte) 9));
                    break;
                }
                break;
            default:
                o5b o5bVar = (o5b) obj8;
                ((boolean[]) obj7)[0] = true;
                o5bVar.Y((ca7) obj6, (TLRPC.InputInvoice) obj5, (TLRPC.TL_payments_paymentFormStars) obj4, new y3b(o5bVar, (boolean[]) obj3, this.n, (xkc) obj2, (xkc) obj));
                break;
        }
    }

    public /* synthetic */ hz1(o5b o5bVar, boolean[] zArr, ca7 ca7Var, TLRPC.InputInvoice inputInvoice, TLRPC.TL_payments_paymentFormStars tL_payments_paymentFormStars, boolean[] zArr2, int i, xkc xkcVar, xkc xkcVar2) {
        this.a = (byte) 5;
        this.b = o5bVar;
        this.e = zArr;
        this.d = ca7Var;
        this.c = inputInvoice;
        this.s = tL_payments_paymentFormStars;
        this.f = zArr2;
        this.n = i;
        this.h = xkcVar;
        this.r = xkcVar2;
    }

    public /* synthetic */ hz1(c cVar, lz1 lz1Var, FrameLayout frameLayout, uvc uvcVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, yvc yvcVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = lz1Var;
        this.d = frameLayout;
        this.c = uvcVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = yvcVar;
    }

    public /* synthetic */ hz1(c cVar, uvc uvcVar, FrameLayout frameLayout, lz1 lz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, yvc yvcVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = uvcVar;
        this.d = frameLayout;
        this.e = lz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = yvcVar;
    }

    public /* synthetic */ hz1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
