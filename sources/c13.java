// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c13 implements Runnable {
    public final /* synthetic */ g13 a;

    public c13(g13 g13Var) {
        this.a = g13Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0d06  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        boolean z;
        int i3;
        String L0;
        int min;
        e13 e13Var;
        e13 e13Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i4;
        String str;
        boolean z2;
        int i5;
        vqd vqdVar;
        w66 N;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        g13 g13Var = this.a;
        go0 go0Var = g13Var.t;
        if (g13Var.w == null || g13Var.m) {
            return;
        }
        g13Var.R = true;
        e13 e13Var3 = g13Var.l;
        if (e13Var3 != null && (N = e13Var3.N(g13Var.z)) != null) {
            N.T(go0Var, d0g.k(g13Var.c0), true);
            N.t = false;
            N.b0();
            N.p = new wc2(this, (byte) 20);
            ViewGroup viewGroup = N.H;
            x03 x03Var = new x03(this, viewGroup);
            g13Var.k = x03Var;
            x03Var.e = true;
            x03Var.c = (short) 150;
            x03Var.g = true;
            x03Var.setOutsideTouchable(true);
            g13Var.k.setClippingEnabled(true);
            g13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            g13Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
            g13Var.k.setInputMethodMode(2);
            g13Var.k.getContentView().setFocusableInTouchMode(true);
            r26 r26Var = g13Var.q;
            int min2 = (Math.min(g13Var.z.getWidth(), g13Var.z.getHeight() - (r26Var.d + r26Var.b)) - an.M(40.0f)) / 2;
            int M = (int) ((an.M(24.0f) - g13Var.e) + ((int) (g13Var.e + Math.max(r2 + min2 + (g13Var.G != null ? an.M(40.0f) : 0), ((g13Var.z.getHeight() - r3) - g13Var.I) / 2) + min2)));
            g13Var.k.showAtLocation(g13Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                g13Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = g13Var.e;
            if (f != 0.0f) {
                g13Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v03
                    public final /* synthetic */ c13 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        c13 c13Var = this.b;
                        switch (b2) {
                            case 0:
                                g13 g13Var2 = c13Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                g13Var2.g = floatValue;
                                float f2 = g13Var2.f;
                                g13Var2.e = jl4.z(0.0f, f2, floatValue, f2);
                                g13Var2.z.invalidate();
                                break;
                            case 1:
                                g13 g13Var3 = c13Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                g13Var3.g = floatValue2;
                                float f3 = g13Var3.f;
                                g13Var3.e = jl4.z(0.0f, f3, floatValue2, f3);
                                g13Var3.z.invalidate();
                                break;
                            default:
                                g13 g13Var4 = c13Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                g13Var4.g = floatValue3;
                                float f4 = g13Var4.f;
                                g13Var4.e = jl4.z(0.0f, f4, floatValue3, f4);
                                g13Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(c93.f);
                ofFloat.start();
            }
            g13Var.K = true;
            return;
        }
        byte b2 = 0;
        if (g13Var.V != 3) {
            e13 e13Var4 = g13Var.l;
            if (e13Var4 != null) {
                TLRPC.TL_messageMediaPoll e = e13Var4.e();
                TLRPC.PollAnswer h = g13Var.l.h();
                if (e != null && e.poll != null && h != null) {
                    TLRPC.PollAnswerVoters I1 = hh7.I1(e, h.option);
                    if (I1 != null && I1.voters > 0) {
                        hh7.A(e);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, g13Var.c0, g13Var.z.getContext());
            bqd bqdVar = null;
            eo0 c = go0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(d0g.k(g13Var.c0));
            g09.s(c, an.M(12.0f), 8.0f);
            c.V.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = g13Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = g13Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    e13 e13Var5 = g13Var.l;
                    if (e13Var5 == null || !e13Var5.E()) {
                        if (g13Var.l.z()) {
                            w50.u(null, 2131745144, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        w50.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        w50.t(null, 2131745080, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                e13 e13Var6 = g13Var.l;
                if (e13Var6 == null || !e13Var6.E()) {
                    e13 e13Var7 = g13Var.l;
                    arrayList.add(oo6.M0((e13Var7 == null || !e13Var7.Q()) ? 2131754363 : 2131744302, null));
                    e13 e13Var8 = g13Var.l;
                    if (e13Var8 != null && e13Var8.Q()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b3 = 20;
                c8 c8Var = new c8(0, g13Var.c0, g13Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(oo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(oo6.a0 ? 0 : an.M(40.0f), 0, oo6.a0 ? an.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(g13Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(g13Var.z.getContext());
                hrd.h(fqd.A8, g13Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (g13Var.w == null) {
                    vqdVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    v5d v5dVar = new v5d();
                    v5dVar.limit = 100;
                    ConnectionsManager.getInstance(g13Var.r).sendRequest(v5dVar, new aq0(g13Var, arrayList4, v5dVar, b3));
                    vqdVar = new vqd(g13Var.w, bqdVar, (byte) 4);
                    vqdVar.setLayoutManager(new vh6());
                    vqdVar.i(new kt(arrayList4, (byte) 3));
                    vqdVar.setAdapter(new d13(g13Var, arrayList4));
                }
                vqdVar.setOnItemClickListener(new t(this, (byte) 17));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(g13Var.z.getContext(), g13Var.c0), hyg.o(-1, 8));
                hj hjVar = new hj(this, arrayList2, vqdVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, g13Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(hjVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(vqdVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - an.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new yq1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                r26 r26Var2 = g13Var.q;
                int i8 = r26Var2.d + r26Var2.b;
                int min3 = ((int) (Math.min(g13Var.z.getWidth(), g13Var.z.getHeight() - i8) / 1.8f)) / 2;
                g13Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, hyg.d(-2, -2.0f, 49, 0.0f, (an.M(84.0f) + ((int) ((g13Var.e + Math.max(r0 + min3, ((g13Var.z.getHeight() - i8) - g13Var.I) / 2)) + min3))) / an.p, 0.0f, 0.0f));
                g13Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-an.M(12.0f));
                g13Var.L.setAlpha(0.0f);
                g13Var.L.setScaleX(0.8f);
                g13Var.L.setScaleY(0.8f);
                g13Var.L.setPivotY(0.0f);
                g13Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                g13Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(c93.h).start();
                if (g13Var.P == null) {
                    x41 x41Var = new x41(g13Var, g13Var.z.getContext(), aee.w0, g13Var.c0);
                    g13Var.P = x41Var;
                    x41Var.R0 = true;
                    x41Var.setPadding(0, an.M(22.0f), 0, an.M(22.0f));
                    g13Var.P.setClipChildren(false);
                    g13Var.P.setClipToPadding(false);
                    g13Var.P.setVisibility(0);
                    g13Var.P.setHint(oo6.M0(2131744301, null));
                    g13Var.P.setBubbleOffset(-an.M(105.0f));
                    g13Var.P.setMiniBubblesOffset(-an.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(g13Var.z.getContext());
                    g13Var.Q = frameLayout2;
                    frameLayout2.addView(g13Var.P, hyg.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    g13Var.z.addView(g13Var.Q, hyg.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                g13Var.P.setSelectedEmojis(g13Var.o);
                g13Var.P.setDelegate(new s03(g13Var));
                g13Var.P.m(null, null, false);
                g13Var.Q.setScaleY(0.6f);
                g13Var.Q.setScaleX(0.6f);
                g13Var.Q.setAlpha(0.0f);
                an.i3(new r03(g13Var, (byte) 2), 10L);
                g13Var.K = true;
                g13Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                int i9 = 8;
                if (i2 != 0) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    if (i2 == 2 && g13Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        if (g13Var.l.n(g13Var.V)) {
                            w50.r(2131745182, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        Boolean Y = g13Var.l.Y(g13Var.W);
                        if (Y != null) {
                            if (Y.booleanValue()) {
                                w50.r(2131745102, arrayList5, arrayList7, valueOf);
                                arrayList6.add(1);
                            } else {
                                w50.r(2131745852, arrayList5, arrayList7, valueOf);
                                arrayList6.add(2);
                            }
                        }
                        if (g13Var.l.H(g13Var.W)) {
                            arrayList5.add(oo6.L0(2131751687));
                            arrayList7.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList6.add(3);
                        }
                        if (g13Var.l.V(g13Var.W)) {
                            w50.r(2131745875, arrayList5, arrayList7, valueOf5);
                            arrayList6.add(4);
                        }
                        boolean D0 = c57.e0(g13Var.r).D0(g13Var.W);
                        if (!hh7.R2(g13Var.W) && !hh7.Q3(g13Var.W)) {
                            if (D0) {
                                L0 = oo6.L0(2131751461);
                            } else if (c57.e0(g13Var.r).v() && hh7.G4(g13Var.W)) {
                                L0 = oo6.L0(2131754367);
                            }
                            arrayList5.add(L0);
                            arrayList7.add(Integer.valueOf(D0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList6.add(5);
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        g13Var.K = true;
                        g13Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                            iArr[i10] = ((Integer) arrayList7.get(i10)).intValue();
                        }
                        w03 w03Var = new w03(this, arrayList6, D0);
                        boolean a = g13Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        int i11 = 0;
                        while (i11 < arrayList5.size()) {
                            c8 c3 = t7.c(!a && i11 == 0, i11 == arrayList5.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout, ((Integer) arrayList7.get(i11)).intValue(), (CharSequence) arrayList5.get(i11), false, g13Var.c0);
                            if (((Integer) arrayList6.get(i11)).intValue() == 4) {
                                c3.c(fqd.k7, fqd.j7);
                            }
                            c3.setTag(Integer.valueOf(i11));
                            c3.setOnClickListener(w03Var);
                            i11++;
                        }
                        a13 a13Var = new a13(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        g13Var.k = a13Var;
                        a13Var.e = true;
                        a13Var.c = (short) 150;
                        a13Var.g = true;
                        a13Var.setOutsideTouchable(true);
                        g13Var.k.setClippingEnabled(true);
                        g13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        g13Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                        g13Var.k.setInputMethodMode(2);
                        g13Var.k.getContentView().setFocusableInTouchMode(true);
                        r26 r26Var3 = g13Var.q;
                        int min4 = (Math.min(g13Var.z.getWidth(), g13Var.z.getHeight() - (r26Var3.d + r26Var3.b)) - an.M(40.0f)) / 2;
                        int M2 = (int) ((an.M(24.0f) - g13Var.e) + ((int) (g13Var.e + Math.max(r0 + min4 + (g13Var.G != null ? an.M(40.0f) : 0), ((g13Var.z.getHeight() - r2) - g13Var.I) / 2) + min4)));
                        g13Var.k.showAtLocation(g13Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            g13Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f2 = g13Var.e;
                        if (f2 != 0.0f) {
                            g13Var.f = f2;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b4 = 1;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v03
                                public final /* synthetic */ c13 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b4;
                                    c13 c13Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            g13 g13Var2 = c13Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            g13Var2.g = floatValue;
                                            float f22 = g13Var2.f;
                                            g13Var2.e = jl4.z(0.0f, f22, floatValue, f22);
                                            g13Var2.z.invalidate();
                                            break;
                                        case 1:
                                            g13 g13Var3 = c13Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            g13Var3.g = floatValue2;
                                            float f3 = g13Var3.f;
                                            g13Var3.e = jl4.z(0.0f, f3, floatValue2, f3);
                                            g13Var3.z.invalidate();
                                            break;
                                        default:
                                            g13 g13Var4 = c13Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            g13Var4.g = floatValue3;
                                            float f4 = g13Var4.f;
                                            g13Var4.e = jl4.z(0.0f, f4, floatValue3, f4);
                                            g13Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(c93.f);
                            ofFloat2.start();
                        }
                    } else if (g13Var.l != null) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        if (g13Var.l.n(g13Var.V) && !g13Var.l.d()) {
                            w50.r(2131745179, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        if (g13Var.l.n(g13Var.V) && !g13Var.l.d()) {
                            w50.r(2131745139, arrayList8, arrayList10, valueOf3);
                            arrayList9.add(4);
                        }
                        if (g13Var.l.b()) {
                            w50.r(2131745422, arrayList8, arrayList10, valueOf2);
                            arrayList9.add(3);
                        }
                        TLRPC.Document document = g13Var.W;
                        if (document != null && g13Var.l.f(document)) {
                            arrayList9.add(wr1.m(2131754478, arrayList8, R.drawable.outline_caption_24, arrayList10, 11));
                        }
                        if (g13Var.W != null) {
                            c57 e0 = c57.e0(g13Var.r);
                            TLRPC.Document document2 = g13Var.W;
                            int i12 = 0;
                            while (true) {
                                if (i12 >= e0.m0.size()) {
                                    z = false;
                                    break;
                                }
                                TLRPC.Document document3 = (TLRPC.Document) e0.m0.get(i12);
                                if (document3.id == document2.id) {
                                    e0.m0.remove(i12);
                                    e0.m0.add(0, document3);
                                    z = true;
                                    break;
                                }
                                i12++;
                            }
                            if (z) {
                                arrayList8.add(oo6.Y(2131751521, "Delete", new Object[0]));
                                arrayList10.add(valueOf5);
                                arrayList9.add(1);
                            } else {
                                arrayList8.add(oo6.Y(2131745492, "SaveToGIFs", new Object[0]));
                                arrayList10.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList9.add(2);
                            }
                        } else {
                            z = false;
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        g13Var.K = true;
                        g13Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        oe1 oe1Var = new oe1((Object) this, (Object) arrayList9, (byte) 25);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, g13Var.c0);
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(oe1Var);
                            if (z && i14 == arrayList8.size() - 1) {
                                c4.c(fqd.k7, fqd.j7);
                            }
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        b13 b13Var = new b13(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        g13Var.k = b13Var;
                        b13Var.e = true;
                        b13Var.c = (short) 150;
                        b13Var.g = true;
                        b13Var.setOutsideTouchable(true);
                        g13Var.k.setClippingEnabled(true);
                        g13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        g13Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                        g13Var.k.setInputMethodMode(2);
                        g13Var.k.getContentView().setFocusableInTouchMode(true);
                        r26 r26Var4 = g13Var.q;
                        int min5 = (Math.min(g13Var.z.getWidth(), g13Var.z.getHeight() - (r26Var4.d + r26Var4.b)) - an.M(40.0f)) / 2;
                        int M3 = (int) ((an.M(24.0f) - g13Var.e) + ((int) (g13Var.e + Math.max(r0 + min5 + (g13Var.G != null ? an.M(40.0f) : 0), ((g13Var.z.getHeight() - r2) - g13Var.I) / 2) + min5)));
                        i3 = 0;
                        g13Var.k.showAtLocation(g13Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        try {
                            g13Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = g13Var.e;
                        if (f3 != 0.0f) {
                            g13Var.f = f3;
                            final byte b5 = 2;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: v03
                                public final /* synthetic */ c13 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b5;
                                    c13 c13Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            g13 g13Var2 = c13Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            g13Var2.g = floatValue;
                                            float f22 = g13Var2.f;
                                            g13Var2.e = jl4.z(0.0f, f22, floatValue, f22);
                                            g13Var2.z.invalidate();
                                            break;
                                        case 1:
                                            g13 g13Var3 = c13Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            g13Var3.g = floatValue2;
                                            float f32 = g13Var3.f;
                                            g13Var3.e = jl4.z(0.0f, f32, floatValue2, f32);
                                            g13Var3.z.invalidate();
                                            break;
                                        default:
                                            g13 g13Var4 = c13Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            g13Var4.g = floatValue3;
                                            float f4 = g13Var4.f;
                                            g13Var4.e = jl4.z(0.0f, f4, floatValue3, f4);
                                            g13Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(c93.f);
                            ofFloat3.start();
                        }
                        i5 = i3;
                        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
                            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5);
                            if (childAt instanceof c8) {
                                ((c8) childAt).n(12, i5 == 0 ? 1 : i3, i5 == actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() + (-1) ? 1 : i3);
                            }
                            i5++;
                        }
                    }
                } else {
                    if (hh7.i4(g13Var.W) && !aee.h(k5.a(g13Var.r).a).p()) {
                        if (g13Var.O == null) {
                            m09 m09Var = new m09(g13Var.z.getContext(), g13Var.c0);
                            g13Var.O = m09Var;
                            g13Var.z.addView(m09Var, hyg.c(-1.0f, -1));
                            g13Var.O.setOnClickListener(new t03(g13Var, b2));
                            z2 = true;
                            g13Var.O.b.y.setOnClickListener(new t03(g13Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        an.Y3(g13Var.O, false, 1.0f, z2, false);
                        an.W3(g13Var.O, z2);
                        g13Var.O.setTranslationY(0.0f);
                        g13Var.K = true;
                        g13Var.z.invalidate();
                        try {
                            g13Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean D02 = c57.e0(g13Var.r).D0(g13Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    e13 e13Var9 = g13Var.l;
                    if (e13Var9 != null) {
                        if (e13Var9.n(g13Var.V) && !g13Var.l.d()) {
                            w50.u(null, 2131745144, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!g13Var.l.n(g13Var.V) || g13Var.l.d()) {
                            str = null;
                        } else {
                            str = null;
                            w50.u(null, 2131745139, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (g13Var.l.b()) {
                            w50.u(str, 2131745422, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (g13Var.l.g()) {
                            w50.u(str, 2131748869, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!hh7.Q3(g13Var.W)) {
                        if (!D02) {
                            i4 = (c57.e0(g13Var.r).v() && hh7.G4(g13Var.W)) ? 2131754367 : 2131751461;
                        }
                        arrayList11.add(oo6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(D02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    e13 e13Var10 = g13Var.l;
                    if (e13Var10 != null && (inputStickerSet = g13Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && e13Var10.Z()) {
                        arrayList11.add(oo6.a0(null, null, 2131742994, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (g13Var.p) {
                        w50.u(null, 2131751460, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (g13Var.a0 != null && g13Var.W != null) {
                        TLRPC.TL_messages_stickerSet o0 = c57.e0(g13Var.r).o0(g13Var.a0, true);
                        if (o0 != null && (e13Var2 = g13Var.l) != null && e13Var2.G()) {
                            TLRPC.StickerSet stickerSet = o0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                w50.t(null, 2131751146, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (o0 != null && o0.set.creator && (e13Var = g13Var.l) != null && e13Var.L()) {
                            w50.u(null, 2131751418, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    g13Var.K = true;
                    g13Var.z.invalidate();
                    y03 y03Var = new y03(this, arrayList12, D02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    g13Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, g13Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(y03Var);
                        int i16 = i9;
                        if (((Integer) arrayList12.get(i15)).intValue() == i16) {
                            int i17 = fqd.k7;
                            c5.c(i17, i17);
                            c5.i(0.1f, i17);
                        }
                        i15++;
                        i9 = i16;
                        actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    z03 z03Var = new z03(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    g13Var.k = z03Var;
                    z03Var.e = true;
                    z03Var.c = (short) 100;
                    z03Var.g = true;
                    z03Var.setOutsideTouchable(true);
                    g13Var.k.setClippingEnabled(true);
                    g13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    g13Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                    g13Var.k.setInputMethodMode(2);
                    g13Var.k.getContentView().setFocusableInTouchMode(true);
                    r26 r26Var5 = g13Var.q;
                    int i18 = r26Var5.d + r26Var5.b;
                    if (g13Var.V == 1) {
                        min = Math.min(g13Var.z.getWidth(), g13Var.z.getHeight() - i18) - an.M(40.0f);
                    } else {
                        boolean z3 = g13Var.S;
                        qfa qfaVar = g13Var.z;
                        min = (int) (z3 ? Math.min(qfaVar.getWidth(), g13Var.z.getHeight() - i18) - an.O(40.0f) : Math.min(qfaVar.getWidth(), g13Var.z.getHeight() - i18) / 1.8f);
                    }
                    int M4 = an.M(24.0f) + ((int) (g13Var.e + Math.max(r0 + r2 + (g13Var.G != null ? an.M(40.0f) : 0), ((g13Var.z.getHeight() - i18) - g13Var.I) / 2) + (min / 2)));
                    if (g13Var.S) {
                        M4 += an.M(24.0f);
                    }
                    g13Var.k.showAtLocation(g13Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        g13Var.z.performHapticFeedback(0);
                    } catch (Exception unused5) {
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                }
            }
            i3 = 0;
            i5 = i3;
            while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
            }
        }
        i = 1;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, g13Var.c0, g13Var.z.getContext());
        bqd bqdVar2 = null;
        eo0 c6 = go0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(d0g.k(g13Var.c0));
        g09.s(c6, an.M(12.0f), 8.0f);
        c6.V.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = g13Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }
}
