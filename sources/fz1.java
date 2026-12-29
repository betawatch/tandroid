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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz1 implements Runnable {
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

    public /* synthetic */ fz1(uo6 uo6Var, TLObject tLObject, TLRPC.TL_error tL_error, wy8 wy8Var, int i, zy8 zy8Var, ebc ebcVar, String str, o7e o7eVar) {
        this.a = (byte) 4;
        this.b = uo6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = wy8Var;
        this.n = i;
        this.s = zy8Var;
        this.f = ebcVar;
        this.h = str;
        this.r = o7eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        lof lofVar;
        t25 t25Var;
        iof iofVar;
        c cVar;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        oof oofVar;
        in0 in0Var;
        an0 an0Var;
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
                iof iofVar2 = (iof) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                gz1 gz1Var = (gz1) obj5;
                RectF rectF = (RectF) obj4;
                cVar2.getClass();
                iofVar2.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r2[0]) - r1[0]);
                layoutParams.topMargin = Math.round((rectF.top + r2[1]) - r1[1]);
                gz1Var.setLayoutParams(layoutParams);
                gz1Var.post(new fz1(cVar2, gz1Var, frameLayout, iofVar2, layoutParams, (ArrayList) obj3, (ArrayList) obj2, this.n, (lof) obj));
                break;
            case 1:
                c cVar3 = (c) obj8;
                gz1 gz1Var2 = (gz1) obj5;
                FrameLayout frameLayout2 = (FrameLayout) obj6;
                iof iofVar3 = (iof) obj7;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                lof lofVar2 = (lof) obj;
                cVar3.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                Context context = chatActivityEnterView2.getContext();
                yv1 yv1Var = chatActivityEnterView2.H3;
                t25 t25Var2 = new t25(context, gz1Var2, chatActivityEnterView2.N4, new cz1(cVar3, frameLayout2, b2));
                t25Var2.f0 = true;
                t25Var2.d0 = true;
                t25Var2.i(ex7.w3);
                t25Var2.O = 0;
                float f = ChatActivityEnterView.s9;
                ub2 I0 = chatActivityEnterView2.I0();
                kn0 kn0Var = chatActivityEnterView2.N1;
                t25Var2.V = (kn0Var == null || I0 == null || (in0Var = I0.r) == null || (an0Var = in0Var.w) == null) ? null : kn0Var.c(t25Var2, an0Var, false);
                t25Var2.c0 = new z11(t25Var2, iofVar3, (byte) 22);
                t25Var2.b0 = new ip1(iofVar3, frameLayout2, gz1Var2, (byte) 9);
                iofVar3.setLanguageMenuUp(true);
                int M0 = chatActivityEnterView2.M0(yle.A6);
                int M = layoutParams2.topMargin - nm.M(28.0f);
                int i3 = 0;
                int i4 = 0;
                while (i3 < arrayList.size()) {
                    i4 += nm.M((i3 >= arrayList2.size() || arrayList2.get(i3) == null) ? 44.0f : 54.0f);
                    i3++;
                }
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                frameLayout2.getLocationInWindow(iArr);
                chatActivityEnterView2.getLocationInWindow(iArr2);
                int M2 = nm.M(8.0f);
                if (yv1Var == null || yv1Var.getActionBar() == null) {
                    c = 1;
                } else {
                    int[] iArr3 = new int[2];
                    yv1Var.getActionBar().getLocationInWindow(iArr3);
                    c = 1;
                    M2 = nm.M(8.0f) + yv1Var.getActionBar().getHeight() + (iArr3[1] - iArr[1]);
                }
                int i5 = M2;
                int M3 = (iArr2[c] - iArr[c]) - nm.M(8.0f);
                int M4 = (M3 - i5) - nm.M(12.0f);
                boolean z = M < nm.M(198.0f) && M4 > M;
                if (z) {
                    t25Var2.W = i5;
                    t25Var2.a0 = M3;
                }
                int min = Math.min(i4, nm.M(286.0f));
                int M5 = nm.M(44.0f) * 3;
                if (z) {
                    M = M4;
                }
                int min2 = Math.min(min, Math.max(M5, M));
                ScrollView scrollView = new ScrollView(chatActivityEnterView2.getContext());
                scrollView.setPadding(0, nm.M(6.0f), 0, nm.M(6.0f));
                scrollView.setClipToPadding(false);
                scrollView.setVerticalScrollBarEnabled(false);
                scrollView.setOverScrollMode(2);
                scrollView.setOnTouchListener(new q8((byte) 27));
                LinearLayout linearLayout = new LinearLayout(chatActivityEnterView2.getContext());
                linearLayout.setOrientation(1);
                int i6 = 0;
                while (i6 < arrayList.size()) {
                    oof oofVar2 = i6 < arrayList2.size() ? (oof) arrayList2.get(i6) : null;
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i6);
                    String str = oofVar2 != null ? oofVar2.a : null;
                    boolean z2 = i6 == i2;
                    i63 i63Var = nq3.M0;
                    k7 k7Var = new k7(context2, charSequence, str, M0, z2);
                    int i7 = M0;
                    FrameLayout frameLayout3 = frameLayout2;
                    c cVar4 = cVar3;
                    k7Var.setBackground(yle.d0(yle.q1(0.08f, i7), 2, -1));
                    if (oofVar2 == null) {
                        k7Var.setOnClickListener(new yf((Object) t25Var2, (Object) lofVar2, i6, (byte) 4));
                        lofVar = lofVar2;
                        t25Var = t25Var2;
                        M0 = i7;
                        iofVar = iofVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        oofVar = oofVar2;
                    } else {
                        lofVar = lofVar2;
                        M0 = i7;
                        t25Var = t25Var2;
                        iofVar = iofVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        oofVar = oofVar2;
                        k7Var.setOnClickListener(new ah((Object) cVar, (Object) oofVar, M0, (Object) t25Var, (byte) 3));
                    }
                    linearLayout.addView(k7Var, new LinearLayout.LayoutParams(i, nm.M(oofVar != null ? 54.0f : 44.0f)));
                    i6++;
                    lofVar2 = lofVar;
                    cVar3 = cVar;
                    t25Var2 = t25Var;
                    frameLayout2 = frameLayout3;
                    chatActivityEnterView2 = chatActivityEnterView;
                    iofVar3 = iofVar;
                }
                ViewGroup viewGroup = frameLayout2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                iof iofVar4 = iofVar3;
                t25 t25Var3 = t25Var2;
                c cVar5 = cVar3;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                t25Var3.a(frameLayout4, Math.round(min2 / nm.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i2 > 0) {
                    scrollView.post(new mu(scrollView, i2, min2, (byte) 2));
                }
                chatActivityEnterView3.z6 = t25Var3;
                t25Var3.U = new qp1(cVar5, t25Var3, iofVar4, viewGroup, (byte) 5);
                viewGroup.addView(t25Var3, new FrameLayout.LayoutParams(-1, -1));
                t25Var3.setFocusableInTouchMode(true);
                t25Var3.setOnKeyListener(new dz1(t25Var3, (byte) 0));
                t25Var3.requestFocus();
                t25Var3.g();
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                m66 m66Var = (m66) obj7;
                TLObject tLObject = (TLObject) obj6;
                r5d r5dVar = (r5d) obj5;
                gnd gndVar = (gnd) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                try {
                    m66Var.run();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                if (tLObject != null) {
                    mk7.w1(i2).o4(r5dVar.users, false);
                    launchActivity.u0(new mb8(5, gndVar.bot_id, gndVar.scope, gndVar.public_key, str2, str3, str4, r5dVar, (j6d) tLObject));
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                TLObject tLObject2 = (TLObject) obj7;
                int[] iArr4 = (int[]) obj6;
                m66 m66Var2 = (m66) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str6 = LaunchActivity.I1;
                if (tLObject2 instanceof pdd) {
                    pdd pddVar = (pdd) tLObject2;
                    if (!pddVar.chats.isEmpty()) {
                        mk7.w1(launchActivity2.S).h4(pddVar.chats, false);
                        iArr4[0] = launchActivity2.A0(this.n, m66Var2, num, num2, l, num3, null, pddVar.chats.get(0), null, null, 0, -1);
                        break;
                    }
                }
                try {
                    m66Var2.run();
                } catch (Exception e2) {
                    ug4.g(e2, true);
                }
                launchActivity2.G0(qk.E(launchActivity2, fj6.M0(2131751377, null), fj6.M0(2131748531, null)));
                break;
            case 4:
                uo6 uo6Var = (uo6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                wy8 wy8Var = (wy8) obj5;
                zy8 zy8Var = (zy8) obj4;
                ebc ebcVar = (ebc) obj3;
                String str7 = (String) obj2;
                o7e o7eVar = (o7e) obj;
                kp6 kp6Var = uo6Var.w;
                w61 w61Var = uo6Var.b;
                ug4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (!mob.d(psb.b, tLObject3)) {
                    if (!mob.d(psb.a, tLObject3)) {
                        if (tL_error != null) {
                            uo6Var.e = tL_error.text;
                            new v41(kp6Var.d0, null).g0(tL_error, false);
                            break;
                        }
                    } else {
                        uo6Var.e = "RESPONSE_FALSE";
                        new v41(kp6Var.d0, null).H(R.raw.error, fj6.a0(null, null, 2131743293, "RESPONSE_FALSE"));
                        break;
                    }
                } else {
                    w61Var.i(fj6.a0(null, null, 2131745496, wy8Var.a), false, true);
                    w61Var.g(i2 == 7 ? fj6.M0(2131745500, null) : fj6.H(',', "SMSFeePurchaseTextDays", i2), false);
                    w61Var.setLoading(false);
                    w61Var.setOnClickListener(new yi(uo6Var, zy8Var, ebcVar, str7, o7eVar, (byte) 9));
                    break;
                }
                break;
            default:
                h7b h7bVar = (h7b) obj8;
                ((boolean[]) obj7)[0] = true;
                h7bVar.Y((dc7) obj6, (c7c) obj5, (vhd) obj4, new u5b(h7bVar, (boolean[]) obj3, this.n, (ubf) obj2, (ubf) obj));
                break;
        }
    }

    public /* synthetic */ fz1(h7b h7bVar, boolean[] zArr, dc7 dc7Var, c7c c7cVar, vhd vhdVar, boolean[] zArr2, int i, ubf ubfVar, ubf ubfVar2) {
        this.a = (byte) 5;
        this.b = h7bVar;
        this.e = zArr;
        this.d = dc7Var;
        this.c = c7cVar;
        this.s = vhdVar;
        this.f = zArr2;
        this.n = i;
        this.h = ubfVar;
        this.r = ubfVar2;
    }

    public /* synthetic */ fz1(c cVar, gz1 gz1Var, FrameLayout frameLayout, iof iofVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, lof lofVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = gz1Var;
        this.d = frameLayout;
        this.e = iofVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = lofVar;
    }

    public /* synthetic */ fz1(c cVar, iof iofVar, FrameLayout frameLayout, gz1 gz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, lof lofVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = iofVar;
        this.d = frameLayout;
        this.c = gz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = lofVar;
    }

    public /* synthetic */ fz1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
