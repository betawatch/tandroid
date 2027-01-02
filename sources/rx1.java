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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx1 implements Runnable {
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

    public /* synthetic */ rx1(zi6 zi6Var, TLObject tLObject, bvb bvbVar, tq8 tq8Var, int i, wq8 wq8Var, s5c s5cVar, String str, xge xgeVar) {
        this.a = (byte) 4;
        this.b = zi6Var;
        this.e = tLObject;
        this.d = bvbVar;
        this.c = tq8Var;
        this.n = i;
        this.s = wq8Var;
        this.f = s5cVar;
        this.h = str;
        this.r = xgeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        mwf mwfVar;
        iy4 iy4Var;
        c cVar;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        pwf pwfVar;
        zm0 zm0Var;
        rm0 rm0Var;
        byte b = this.a;
        int i2 = this.n;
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
                jwf jwfVar = (jwf) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                sx1 sx1Var = (sx1) obj5;
                RectF rectF = (RectF) obj4;
                cVar2.getClass();
                jwfVar.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sx1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r2[0]) - r1[0]);
                layoutParams.topMargin = Math.round((rectF.top + r2[1]) - r1[1]);
                sx1Var.setLayoutParams(layoutParams);
                sx1Var.post(new rx1(cVar2, sx1Var, frameLayout, jwfVar, layoutParams, (ArrayList) obj3, (ArrayList) obj2, this.n, (mwf) obj));
                break;
            case 1:
                c cVar3 = (c) obj8;
                sx1 sx1Var2 = (sx1) obj5;
                FrameLayout frameLayout2 = (FrameLayout) obj6;
                jwf jwfVar2 = (jwf) obj7;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                mwf mwfVar2 = (mwf) obj;
                cVar3.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                Context context = chatActivityEnterView2.getContext();
                ku1 ku1Var = chatActivityEnterView2.H3;
                iy4 iy4Var2 = new iy4(context, sx1Var2, chatActivityEnterView2.N4, new ox1(cVar3, frameLayout2, b2));
                iy4Var2.f0 = true;
                iy4Var2.d0 = true;
                iy4Var2.i(jq7.w3);
                iy4Var2.O = 0;
                float f = ChatActivityEnterView.s9;
                r92 I0 = chatActivityEnterView2.I0();
                bn0 bn0Var = chatActivityEnterView2.N1;
                iy4Var2.V = (bn0Var == null || I0 == null || (zm0Var = I0.r) == null || (rm0Var = zm0Var.w) == null) ? null : bn0Var.c(iy4Var2, rm0Var, false);
                iy4Var2.c0 = new j11(iy4Var2, jwfVar2, (byte) 22);
                iy4Var2.b0 = new jo1(jwfVar2, frameLayout2, sx1Var2, (byte) 9);
                jwfVar2.setLanguageMenuUp(true);
                int M0 = chatActivityEnterView2.M0(eve.A6);
                int M = layoutParams2.topMargin - pm.M(28.0f);
                int i3 = 0;
                int i4 = 0;
                while (i3 < arrayList.size()) {
                    i4 += pm.M((i3 >= arrayList2.size() || arrayList2.get(i3) == null) ? 44.0f : 54.0f);
                    i3++;
                }
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout2.getLocationInWindow(iArr);
                chatActivityEnterView2.getLocationInWindow(iArr2);
                int M2 = pm.M(8.0f);
                if (ku1Var == null || ku1Var.getActionBar() == null) {
                    c = 1;
                } else {
                    int[] iArr3 = new int[2];
                    ku1Var.getActionBar().getLocationInWindow(iArr3);
                    c = 1;
                    M2 = pm.M(8.0f) + ku1Var.getActionBar().getHeight() + (iArr3[1] - iArr[1]);
                }
                int i5 = M2;
                int M3 = (iArr2[c] - iArr[c]) - pm.M(8.0f);
                int M4 = (M3 - i5) - pm.M(12.0f);
                boolean z = M < pm.M(198.0f) && M4 > M;
                if (z) {
                    iy4Var2.W = i5;
                    iy4Var2.a0 = M3;
                }
                int min = Math.min(i4, pm.M(286.0f));
                int M5 = pm.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, pm.M(6.0f), 0, pm.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new s8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    pwf pwfVar2 = i6 < arrayList2.size() ? (pwf) arrayList2.get(i6) : null;
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i6);
                    String str = pwfVar2 != null ? pwfVar2.a : null;
                    boolean z2 = i6 == i2;
                    q33 q33Var = on3.M0;
                    m7 m7Var = new m7(context2, charSequence, str, M0, z2);
                    int i7 = M0;
                    FrameLayout frameLayout3 = frameLayout2;
                    ArrayList arrayList3 = arrayList;
                    m7Var.setBackground(eve.d0(eve.q1(0.08f, i7), 2, -1));
                    if (pwfVar2 == null) {
                        m7Var.setOnClickListener(new ag(iy4Var2, mwfVar2, i6, (byte) 4));
                        mwfVar = mwfVar2;
                        iy4Var = iy4Var2;
                        M0 = i7;
                        cVar = cVar3;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        pwfVar = pwfVar2;
                    } else {
                        M0 = i7;
                        mwfVar = mwfVar2;
                        iy4Var = iy4Var2;
                        cVar = cVar3;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        pwfVar = pwfVar2;
                        m7Var.setOnClickListener(new eh((Object) cVar, (Object) pwfVar, M0, (Object) iy4Var, (byte) 3));
                    }
                    linearLayout.addView(m7Var, new LinearLayout.LayoutParams(i, pm.M(pwfVar != null ? 54.0f : 44.0f)));
                    i6++;
                    chatActivityEnterView2 = chatActivityEnterView;
                    frameLayout2 = frameLayout3;
                    arrayList = arrayList3;
                    mwfVar2 = mwfVar;
                    cVar3 = cVar;
                    iy4Var2 = iy4Var;
                }
                ViewGroup viewGroup = frameLayout2;
                iy4 iy4Var3 = iy4Var2;
                c cVar4 = cVar3;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                iy4Var3.a(frameLayout4, Math.round(min2 / pm.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i2 > 0) {
                    scrollView.post(new nu(scrollView, i2, min2, (byte) 2));
                }
                chatActivityEnterView3.z6 = iy4Var3;
                iy4Var3.U = new po1(cVar4, iy4Var3, jwfVar2, viewGroup, (byte) 5);
                viewGroup.addView(iy4Var3, new FrameLayout.LayoutParams(-1, -1));
                iy4Var3.setFocusableInTouchMode(true);
                iy4Var3.setOnKeyListener(new px1(iy4Var3, (byte) 0));
                iy4Var3.requestFocus();
                iy4Var3.g();
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                TLObject tLObject = (TLObject) obj7;
                int[] iArr4 = (int[]) obj6;
                y06 y06Var = (y06) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str2 = LaunchActivity.I1;
                if (tLObject instanceof amd) {
                    amd amdVar = (amd) tLObject;
                    if (!amdVar.chats.isEmpty()) {
                        rd7.w1(launchActivity.S).h4(amdVar.chats, false);
                        iArr4[0] = launchActivity.A0(this.n, y06Var, num, num2, l, num3, null, amdVar.chats.get(0), null, null, 0, -1);
                        break;
                    }
                }
                try {
                    y06Var.run();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                launchActivity.G0(sk.E(launchActivity, md6.M0(2131751377, null), md6.M0(2131748531, null)));
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                y06 y06Var2 = (y06) obj7;
                TLObject tLObject2 = (TLObject) obj6;
                wdd wddVar = (wdd) obj5;
                nwd nwdVar = (nwd) obj4;
                String str3 = (String) obj3;
                String str4 = (String) obj2;
                String str5 = (String) obj;
                String str6 = LaunchActivity.I1;
                try {
                    y06Var2.run();
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
                if (tLObject2 != null) {
                    rd7.w1(i2).o4(wddVar.users, false);
                    launchActivity2.u0(new i48(5, nwdVar.bot_id, nwdVar.scope, nwdVar.public_key, str3, str4, str5, wddVar, (oed) tLObject2));
                    break;
                }
                break;
            case 4:
                zi6 zi6Var = (zi6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                bvb bvbVar = (bvb) obj6;
                tq8 tq8Var = (tq8) obj5;
                wq8 wq8Var = (wq8) obj4;
                s5c s5cVar = (s5c) obj3;
                String str7 = (String) obj2;
                xge xgeVar = (xge) obj;
                pj6 pj6Var = zi6Var.w;
                e61 e61Var = zi6Var.b;
                xc4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + bvbVar);
                if (!dja.b(xfb.b, tLObject3)) {
                    if (!dja.b(xfb.a, tLObject3)) {
                        if (bvbVar != null) {
                            zi6Var.e = bvbVar.text;
                            new d41(pj6Var.d0, null).f0(bvbVar, false);
                            break;
                        }
                    } else {
                        zi6Var.e = "RESPONSE_FALSE";
                        new d41(pj6Var.d0, null).H(R.raw.error, md6.a0(null, null, 2131743229, "RESPONSE_FALSE"));
                        break;
                    }
                } else {
                    e61Var.i(md6.a0(null, null, 2131745496, tq8Var.a), false, true);
                    e61Var.g(i2 == 7 ? md6.M0(2131745500, null) : md6.H(',', "SMSFeePurchaseTextDays", i2), false);
                    e61Var.setLoading(false);
                    e61Var.setOnClickListener(new aj(zi6Var, wq8Var, s5cVar, str7, xgeVar, (byte) 9));
                    break;
                }
                break;
            default:
                nva nvaVar = (nva) obj8;
                ((boolean[]) obj7)[0] = true;
                nvaVar.Y((n57) obj6, (n0c) obj5, (pqd) obj4, new xta(nvaVar, (boolean[]) obj3, this.n, (xjf) obj2, (xjf) obj));
                break;
        }
    }

    public /* synthetic */ rx1(nva nvaVar, boolean[] zArr, n57 n57Var, n0c n0cVar, pqd pqdVar, boolean[] zArr2, int i, xjf xjfVar, xjf xjfVar2) {
        this.a = (byte) 5;
        this.b = nvaVar;
        this.e = zArr;
        this.d = n57Var;
        this.c = n0cVar;
        this.s = pqdVar;
        this.f = zArr2;
        this.n = i;
        this.h = xjfVar;
        this.r = xjfVar2;
    }

    public /* synthetic */ rx1(c cVar, sx1 sx1Var, FrameLayout frameLayout, jwf jwfVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, mwf mwfVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = sx1Var;
        this.d = frameLayout;
        this.e = jwfVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = mwfVar;
    }

    public /* synthetic */ rx1(c cVar, jwf jwfVar, FrameLayout frameLayout, sx1 sx1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, mwf mwfVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = jwfVar;
        this.d = frameLayout;
        this.c = sx1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = mwfVar;
    }

    public /* synthetic */ rx1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
