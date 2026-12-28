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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez1 implements Runnable {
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

    public /* synthetic */ ez1(zn6 zn6Var, TLObject tLObject, TLRPC.TL_error tL_error, fx8 fx8Var, int i, ix8 ix8Var, n8c n8cVar, String str, r4e r4eVar) {
        this.a = (byte) 4;
        this.b = zn6Var;
        this.e = tLObject;
        this.d = tL_error;
        this.c = fx8Var;
        this.n = i;
        this.s = ix8Var;
        this.f = n8cVar;
        this.h = str;
        this.r = r4eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c;
        rkf rkfVar;
        s25 s25Var;
        nkf nkfVar;
        c cVar;
        int i;
        ChatActivityEnterView chatActivityEnterView;
        ukf ukfVar;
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
                nkf nkfVar2 = (nkf) obj7;
                FrameLayout frameLayout = (FrameLayout) obj6;
                fz1 fz1Var = (fz1) obj5;
                RectF rectF = (RectF) obj4;
                cVar2.getClass();
                nkfVar2.getLocationInWindow(new int[2]);
                frameLayout.getLocationInWindow(new int[2]);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fz1Var.getLayoutParams();
                layoutParams.leftMargin = Math.round((rectF.left + r2[0]) - r1[0]);
                layoutParams.topMargin = Math.round((rectF.top + r2[1]) - r1[1]);
                fz1Var.setLayoutParams(layoutParams);
                fz1Var.post(new ez1(cVar2, fz1Var, frameLayout, nkfVar2, layoutParams, (ArrayList) obj3, (ArrayList) obj2, this.n, (rkf) obj));
                break;
            case 1:
                c cVar3 = (c) obj8;
                fz1 fz1Var2 = (fz1) obj5;
                FrameLayout frameLayout2 = (FrameLayout) obj6;
                nkf nkfVar3 = (nkf) obj7;
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                rkf rkfVar2 = (rkf) obj;
                cVar3.getClass();
                ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                Context context = chatActivityEnterView2.getContext();
                yv1 yv1Var = chatActivityEnterView2.H3;
                s25 s25Var2 = new s25(context, fz1Var2, chatActivityEnterView2.N4, new bz1(cVar3, frameLayout2, b2));
                s25Var2.f0 = true;
                s25Var2.d0 = true;
                s25Var2.P = nm.M(220.0f);
                s25Var2.O = 0;
                float f = ChatActivityEnterView.s9;
                tb2 I0 = chatActivityEnterView2.I0();
                kn0 kn0Var = chatActivityEnterView2.N1;
                s25Var2.V = (kn0Var == null || I0 == null || (in0Var = I0.r) == null || (an0Var = in0Var.w) == null) ? null : kn0Var.c(s25Var2, an0Var, false);
                s25Var2.c0 = new y11(s25Var2, nkfVar3, (byte) 22);
                s25Var2.b0 = new up1(nkfVar3, frameLayout2, fz1Var2, (byte) 8);
                nkfVar3.setLanguageMenuUp(true);
                int M0 = chatActivityEnterView2.M0(aje.A6);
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
                    s25Var2.W = i5;
                    s25Var2.a0 = M3;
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
                    ukf ukfVar2 = i6 < arrayList2.size() ? (ukf) arrayList2.get(i6) : null;
                    Context context2 = chatActivityEnterView2.getContext();
                    CharSequence charSequence = (CharSequence) arrayList.get(i6);
                    String str = ukfVar2 != null ? ukfVar2.a : null;
                    boolean z2 = i6 == i2;
                    h63 h63Var = mq3.M0;
                    k7 k7Var = new k7(context2, charSequence, str, M0, z2);
                    int i7 = M0;
                    FrameLayout frameLayout3 = frameLayout2;
                    c cVar4 = cVar3;
                    k7Var.setBackground(aje.d0(aje.q1(0.08f, i7), 2, -1));
                    if (ukfVar2 == null) {
                        k7Var.setOnClickListener(new yf((Object) s25Var2, (Object) rkfVar2, i6, (byte) 4));
                        rkfVar = rkfVar2;
                        s25Var = s25Var2;
                        M0 = i7;
                        nkfVar = nkfVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        ukfVar = ukfVar2;
                    } else {
                        rkfVar = rkfVar2;
                        M0 = i7;
                        s25Var = s25Var2;
                        nkfVar = nkfVar3;
                        cVar = cVar4;
                        i = -1;
                        chatActivityEnterView = chatActivityEnterView2;
                        ukfVar = ukfVar2;
                        k7Var.setOnClickListener(new ah((Object) cVar, (Object) ukfVar, M0, (Object) s25Var, (byte) 3));
                    }
                    linearLayout.addView(k7Var, new LinearLayout.LayoutParams(i, nm.M(ukfVar != null ? 54.0f : 44.0f)));
                    i6++;
                    rkfVar2 = rkfVar;
                    cVar3 = cVar;
                    s25Var2 = s25Var;
                    frameLayout2 = frameLayout3;
                    chatActivityEnterView2 = chatActivityEnterView;
                    nkfVar3 = nkfVar;
                }
                ViewGroup viewGroup = frameLayout2;
                ChatActivityEnterView chatActivityEnterView3 = chatActivityEnterView2;
                nkf nkfVar4 = nkfVar3;
                s25 s25Var3 = s25Var2;
                c cVar5 = cVar3;
                scrollView.addView(linearLayout);
                FrameLayout frameLayout4 = new FrameLayout(chatActivityEnterView3.getContext());
                frameLayout4.addView(scrollView, new FrameLayout.LayoutParams(-1, -1));
                s25Var3.a(frameLayout4, Math.round(min2 / nm.p) + 12, null);
                frameLayout4.setBackground(null);
                if (frameLayout4.getParent() instanceof View) {
                    ((View) frameLayout4.getParent()).setPadding(0, 0, 0, 0);
                }
                if (i2 > 0) {
                    scrollView.post(new mu(scrollView, i2, min2, (byte) 2));
                }
                chatActivityEnterView3.z6 = s25Var3;
                s25Var3.U = new mp1(cVar5, s25Var3, nkfVar4, viewGroup, (byte) 5);
                viewGroup.addView(s25Var3, new FrameLayout.LayoutParams(-1, -1));
                s25Var3.setFocusableInTouchMode(true);
                s25Var3.setOnKeyListener(new cz1(s25Var3, (byte) 0));
                s25Var3.requestFocus();
                s25Var3.g();
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj8;
                j66 j66Var = (j66) obj7;
                TLObject tLObject = (TLObject) obj6;
                x2d x2dVar = (x2d) obj5;
                lkd lkdVar = (lkd) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                try {
                    j66Var.run();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                if (tLObject != null) {
                    gj7.w1(i2).q4(x2dVar.users, false);
                    launchActivity.u0(new u98(5, lkdVar.bot_id, lkdVar.scope, lkdVar.public_key, str2, str3, str4, x2dVar, (p3d) tLObject));
                    break;
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj8;
                TLObject tLObject2 = (TLObject) obj7;
                int[] iArr4 = (int[]) obj6;
                j66 j66Var2 = (j66) obj5;
                Integer num = (Integer) obj4;
                Integer num2 = (Integer) obj3;
                Long l = (Long) obj2;
                Integer num3 = (Integer) obj;
                String str6 = LaunchActivity.I1;
                if (tLObject2 instanceof vad) {
                    vad vadVar = (vad) tLObject2;
                    if (!vadVar.chats.isEmpty()) {
                        gj7.w1(launchActivity2.S).j4(vadVar.chats, false);
                        iArr4[0] = launchActivity2.A0(this.n, j66Var2, num, num2, l, num3, null, vadVar.chats.get(0), null, null, 0, -1);
                        break;
                    }
                }
                try {
                    j66Var2.run();
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                launchActivity2.G0(qk.E(launchActivity2, ki6.M0(2131751377, null), ki6.M0(2131748534, null)));
                break;
            case 4:
                zn6 zn6Var = (zn6) obj8;
                TLObject tLObject3 = (TLObject) obj7;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj6;
                fx8 fx8Var = (fx8) obj5;
                ix8 ix8Var = (ix8) obj4;
                n8c n8cVar = (n8c) obj3;
                String str7 = (String) obj2;
                r4e r4eVar = (r4e) obj;
                po6 po6Var = zn6Var.w;
                v61 v61Var = zn6Var.b;
                tg4.b("LoginBilling canPurchaseStore returned " + tLObject3 + " " + tL_error);
                if (!emb.d(hqb.b, tLObject3)) {
                    if (!emb.d(hqb.a, tLObject3)) {
                        if (tL_error != null) {
                            zn6Var.e = tL_error.text;
                            new u41(po6Var.d0, null).g0(tL_error, false);
                            break;
                        }
                    } else {
                        zn6Var.e = "RESPONSE_FALSE";
                        new u41(po6Var.d0, null).H(R.raw.error, ki6.a0(null, null, 2131743327, "RESPONSE_FALSE"));
                        break;
                    }
                } else {
                    v61Var.i(ki6.a0(null, null, 2131745529, fx8Var.a), false, true);
                    v61Var.g(i2 == 7 ? ki6.M0(2131745533, null) : ki6.H(',', "SMSFeePurchaseTextDays", i2), false);
                    v61Var.setLoading(false);
                    v61Var.setOnClickListener(new yi(zn6Var, ix8Var, n8cVar, str7, r4eVar, (byte) 9));
                    break;
                }
                break;
            default:
                o5b o5bVar = (o5b) obj8;
                ((boolean[]) obj7)[0] = true;
                o5bVar.Y((xa7) obj6, (l4c) obj5, (bfd) obj4, new b4b(o5bVar, (boolean[]) obj3, this.n, (d8f) obj2, (d8f) obj));
                break;
        }
    }

    public /* synthetic */ ez1(o5b o5bVar, boolean[] zArr, xa7 xa7Var, l4c l4cVar, bfd bfdVar, boolean[] zArr2, int i, d8f d8fVar, d8f d8fVar2) {
        this.a = (byte) 5;
        this.b = o5bVar;
        this.e = zArr;
        this.d = xa7Var;
        this.c = l4cVar;
        this.s = bfdVar;
        this.f = zArr2;
        this.n = i;
        this.h = d8fVar;
        this.r = d8fVar2;
    }

    public /* synthetic */ ez1(c cVar, fz1 fz1Var, FrameLayout frameLayout, nkf nkfVar, FrameLayout.LayoutParams layoutParams, ArrayList arrayList, ArrayList arrayList2, int i, rkf rkfVar) {
        this.a = (byte) 1;
        this.b = cVar;
        this.c = fz1Var;
        this.d = frameLayout;
        this.e = nkfVar;
        this.s = layoutParams;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rkfVar;
    }

    public /* synthetic */ ez1(c cVar, nkf nkfVar, FrameLayout frameLayout, fz1 fz1Var, RectF rectF, ArrayList arrayList, ArrayList arrayList2, int i, rkf rkfVar) {
        this.a = (byte) 0;
        this.b = cVar;
        this.e = nkfVar;
        this.d = frameLayout;
        this.c = fz1Var;
        this.s = rectF;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = i;
        this.r = rkfVar;
    }

    public /* synthetic */ ez1(LaunchActivity launchActivity, Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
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
