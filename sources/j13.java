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
import org.telegram.tlgen.TLMethod_messages_getMyStickers;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j13 implements Runnable {
    public final /* synthetic */ n13 a;

    public j13(n13 n13Var) {
        this.a = n13Var;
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
        l13 l13Var;
        l13 l13Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i4;
        String str;
        boolean z2;
        int i5;
        t7c t7cVar;
        d76 N;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        n13 n13Var = this.a;
        jo0 jo0Var = n13Var.t;
        if (n13Var.w == null || n13Var.m) {
            return;
        }
        n13Var.R = true;
        l13 l13Var3 = n13Var.l;
        if (l13Var3 != null && (N = l13Var3.N(n13Var.z)) != null) {
            N.T(jo0Var, che.k(n13Var.c0), true);
            N.t = false;
            N.b0();
            N.p = new dd2(this, (byte) 20);
            ViewGroup viewGroup = N.H;
            e13 e13Var = new e13(this, viewGroup);
            n13Var.k = e13Var;
            e13Var.e = true;
            e13Var.c = (short) 150;
            e13Var.g = true;
            e13Var.setOutsideTouchable(true);
            n13Var.k.setClippingEnabled(true);
            n13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            n13Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
            n13Var.k.setInputMethodMode(2);
            n13Var.k.getContentView().setFocusableInTouchMode(true);
            x26 x26Var = n13Var.q;
            int min2 = (Math.min(n13Var.z.getWidth(), n13Var.z.getHeight() - (x26Var.d + x26Var.b)) - cn.M(40.0f)) / 2;
            int M = (int) ((cn.M(24.0f) - n13Var.e) + ((int) (n13Var.e + Math.max(r2 + min2 + (n13Var.G != null ? cn.M(40.0f) : 0), ((n13Var.z.getHeight() - r3) - n13Var.I) / 2) + min2)));
            n13Var.k.showAtLocation(n13Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                n13Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = n13Var.e;
            if (f != 0.0f) {
                n13Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: c13
                    public final /* synthetic */ j13 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        j13 j13Var = this.b;
                        switch (b2) {
                            case 0:
                                n13 n13Var2 = j13Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                n13Var2.g = floatValue;
                                float f2 = n13Var2.f;
                                n13Var2.e = pl4.z(0.0f, f2, floatValue, f2);
                                n13Var2.z.invalidate();
                                break;
                            case 1:
                                n13 n13Var3 = j13Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                n13Var3.g = floatValue2;
                                float f3 = n13Var3.f;
                                n13Var3.e = pl4.z(0.0f, f3, floatValue2, f3);
                                n13Var3.z.invalidate();
                                break;
                            default:
                                n13 n13Var4 = j13Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                n13Var4.g = floatValue3;
                                float f4 = n13Var4.f;
                                n13Var4.e = pl4.z(0.0f, f4, floatValue3, f4);
                                n13Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(k93.f);
                ofFloat.start();
            }
            n13Var.K = true;
            return;
        }
        byte b2 = 0;
        if (n13Var.V != 3) {
            l13 l13Var4 = n13Var.l;
            if (l13Var4 != null) {
                TLRPC.TL_messageMediaPoll e = l13Var4.e();
                TLRPC.PollAnswer j = n13Var.l.j();
                if (e != null && e.poll != null && j != null) {
                    TLRPC.PollAnswerVoters I1 = qh7.I1(e, j.option);
                    if (I1 != null && I1.voters > 0) {
                        qh7.A(e);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, n13Var.c0, n13Var.z.getContext());
            z6c z6cVar = null;
            ho0 c = jo0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(che.k(n13Var.c0));
            k09.s(c, cn.M(12.0f), 8.0f);
            c.V.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = n13Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = n13Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    l13 l13Var5 = n13Var.l;
                    if (l13Var5 == null || !l13Var5.D()) {
                        if (n13Var.l.y()) {
                            y50.u(null, 2131745144, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        y50.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        y50.t(null, 2131745080, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                l13 l13Var6 = n13Var.l;
                if (l13Var6 == null || !l13Var6.D()) {
                    l13 l13Var7 = n13Var.l;
                    arrayList.add(uo6.M0((l13Var7 == null || !l13Var7.Q()) ? 2131754363 : 2131744302, null));
                    l13 l13Var8 = n13Var.l;
                    if (l13Var8 != null && l13Var8.Q()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b3 = 20;
                c8 c8Var = new c8(0, n13Var.c0, n13Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(uo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(uo6.a0 ? 0 : cn.M(40.0f), 0, uo6.a0 ? cn.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(n13Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(n13Var.z.getContext());
                f8c.h(d7c.A8, n13Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (n13Var.w == null) {
                    t7cVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLMethod_messages_getMyStickers tLMethod_messages_getMyStickers = new TLMethod_messages_getMyStickers();
                    tLMethod_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(n13Var.r).sendRequest(tLMethod_messages_getMyStickers, new dq0(n13Var, arrayList4, tLMethod_messages_getMyStickers, b3));
                    t7cVar = new t7c(n13Var.w, z6cVar, (byte) 4);
                    t7cVar.setLayoutManager(new bi6());
                    t7cVar.i(new mt(arrayList4, (byte) 2));
                    t7cVar.setAdapter(new k13(n13Var, arrayList4));
                }
                t7cVar.setOnItemClickListener(new t(this, (byte) 17));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(n13Var.z.getContext(), n13Var.c0), eff.o(-1, 8));
                ij ijVar = new ij(this, arrayList2, t7cVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, n13Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(ijVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(t7cVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - cn.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new dr1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                x26 x26Var2 = n13Var.q;
                int i8 = x26Var2.d + x26Var2.b;
                int min3 = ((int) (Math.min(n13Var.z.getWidth(), n13Var.z.getHeight() - i8) / 1.8f)) / 2;
                n13Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, eff.d(-2, -2.0f, 49, 0.0f, (cn.M(84.0f) + ((int) ((n13Var.e + Math.max(r0 + min3, ((n13Var.z.getHeight() - i8) - n13Var.I) / 2)) + min3))) / cn.p, 0.0f, 0.0f));
                n13Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-cn.M(12.0f));
                n13Var.L.setAlpha(0.0f);
                n13Var.L.setScaleX(0.8f);
                n13Var.L.setScaleY(0.8f);
                n13Var.L.setPivotY(0.0f);
                n13Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                n13Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k93.h).start();
                if (n13Var.P == null) {
                    c51 c51Var = new c51(n13Var, n13Var.z.getContext(), yuc.w0, n13Var.c0);
                    n13Var.P = c51Var;
                    c51Var.R0 = true;
                    c51Var.setPadding(0, cn.M(22.0f), 0, cn.M(22.0f));
                    n13Var.P.setClipChildren(false);
                    n13Var.P.setClipToPadding(false);
                    n13Var.P.setVisibility(0);
                    n13Var.P.setHint(uo6.M0(2131744301, null));
                    n13Var.P.setBubbleOffset(-cn.M(105.0f));
                    n13Var.P.setMiniBubblesOffset(-cn.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(n13Var.z.getContext());
                    n13Var.Q = frameLayout2;
                    frameLayout2.addView(n13Var.P, eff.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    n13Var.z.addView(n13Var.Q, eff.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                n13Var.P.setSelectedEmojis(n13Var.o);
                n13Var.P.setDelegate(new z03(n13Var));
                n13Var.P.m(null, null, false);
                n13Var.Q.setScaleY(0.6f);
                n13Var.Q.setScaleX(0.6f);
                n13Var.Q.setAlpha(0.0f);
                cn.h3(new y03(n13Var, (byte) 2), 10L);
                n13Var.K = true;
                n13Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                int i9 = 8;
                if (i2 != 0) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    if (i2 == 2 && n13Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        if (n13Var.l.o(n13Var.V)) {
                            y50.r(2131745182, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        Boolean X = n13Var.l.X(n13Var.W);
                        if (X != null) {
                            if (X.booleanValue()) {
                                y50.r(2131745102, arrayList5, arrayList7, valueOf);
                                arrayList6.add(1);
                            } else {
                                y50.r(2131745852, arrayList5, arrayList7, valueOf);
                                arrayList6.add(2);
                            }
                        }
                        if (n13Var.l.G(n13Var.W)) {
                            arrayList5.add(uo6.L0(2131751687));
                            arrayList7.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList6.add(3);
                        }
                        if (n13Var.l.U(n13Var.W)) {
                            y50.r(2131745875, arrayList5, arrayList7, valueOf5);
                            arrayList6.add(4);
                        }
                        boolean D0 = i57.e0(n13Var.r).D0(n13Var.W);
                        if (!qh7.R2(n13Var.W) && !qh7.Q3(n13Var.W)) {
                            if (D0) {
                                L0 = uo6.L0(2131751461);
                            } else if (i57.e0(n13Var.r).v() && qh7.G4(n13Var.W)) {
                                L0 = uo6.L0(2131754367);
                            }
                            arrayList5.add(L0);
                            arrayList7.add(Integer.valueOf(D0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList6.add(5);
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        n13Var.K = true;
                        n13Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                            iArr[i10] = ((Integer) arrayList7.get(i10)).intValue();
                        }
                        d13 d13Var = new d13(this, arrayList6, D0);
                        boolean a = n13Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        int i11 = 0;
                        while (i11 < arrayList5.size()) {
                            c8 c3 = t7.c(!a && i11 == 0, i11 == arrayList5.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout, ((Integer) arrayList7.get(i11)).intValue(), (CharSequence) arrayList5.get(i11), false, n13Var.c0);
                            if (((Integer) arrayList6.get(i11)).intValue() == 4) {
                                c3.c(d7c.k7, d7c.j7);
                            }
                            c3.setTag(Integer.valueOf(i11));
                            c3.setOnClickListener(d13Var);
                            i11++;
                        }
                        h13 h13Var = new h13(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        n13Var.k = h13Var;
                        h13Var.e = true;
                        h13Var.c = (short) 150;
                        h13Var.g = true;
                        h13Var.setOutsideTouchable(true);
                        n13Var.k.setClippingEnabled(true);
                        n13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        n13Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                        n13Var.k.setInputMethodMode(2);
                        n13Var.k.getContentView().setFocusableInTouchMode(true);
                        x26 x26Var3 = n13Var.q;
                        int min4 = (Math.min(n13Var.z.getWidth(), n13Var.z.getHeight() - (x26Var3.d + x26Var3.b)) - cn.M(40.0f)) / 2;
                        int M2 = (int) ((cn.M(24.0f) - n13Var.e) + ((int) (n13Var.e + Math.max(r0 + min4 + (n13Var.G != null ? cn.M(40.0f) : 0), ((n13Var.z.getHeight() - r2) - n13Var.I) / 2) + min4)));
                        n13Var.k.showAtLocation(n13Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            n13Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f2 = n13Var.e;
                        if (f2 != 0.0f) {
                            n13Var.f = f2;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b4 = 1;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: c13
                                public final /* synthetic */ j13 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b4;
                                    j13 j13Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            n13 n13Var2 = j13Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            n13Var2.g = floatValue;
                                            float f22 = n13Var2.f;
                                            n13Var2.e = pl4.z(0.0f, f22, floatValue, f22);
                                            n13Var2.z.invalidate();
                                            break;
                                        case 1:
                                            n13 n13Var3 = j13Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            n13Var3.g = floatValue2;
                                            float f3 = n13Var3.f;
                                            n13Var3.e = pl4.z(0.0f, f3, floatValue2, f3);
                                            n13Var3.z.invalidate();
                                            break;
                                        default:
                                            n13 n13Var4 = j13Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            n13Var4.g = floatValue3;
                                            float f4 = n13Var4.f;
                                            n13Var4.e = pl4.z(0.0f, f4, floatValue3, f4);
                                            n13Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(k93.f);
                            ofFloat2.start();
                        }
                    } else if (n13Var.l != null) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        if (n13Var.l.o(n13Var.V) && !n13Var.l.d()) {
                            y50.r(2131745179, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        if (n13Var.l.o(n13Var.V) && !n13Var.l.d()) {
                            y50.r(2131745139, arrayList8, arrayList10, valueOf3);
                            arrayList9.add(4);
                        }
                        if (n13Var.l.b()) {
                            y50.r(2131745422, arrayList8, arrayList10, valueOf2);
                            arrayList9.add(3);
                        }
                        TLRPC.Document document = n13Var.W;
                        if (document != null && n13Var.l.f(document)) {
                            arrayList9.add(bs1.m(2131754478, arrayList8, R.drawable.outline_caption_24, arrayList10, 11));
                        }
                        if (n13Var.W != null) {
                            i57 e0 = i57.e0(n13Var.r);
                            TLRPC.Document document2 = n13Var.W;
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
                                arrayList8.add(uo6.Y(2131751521, "Delete", new Object[0]));
                                arrayList10.add(valueOf5);
                                arrayList9.add(1);
                            } else {
                                arrayList8.add(uo6.Y(2131745492, "SaveToGIFs", new Object[0]));
                                arrayList10.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList9.add(2);
                            }
                        } else {
                            z = false;
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        n13Var.K = true;
                        n13Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        te1 te1Var = new te1((Object) this, (Object) arrayList9, (byte) 25);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, n13Var.c0);
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(te1Var);
                            if (z && i14 == arrayList8.size() - 1) {
                                c4.c(d7c.k7, d7c.j7);
                            }
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        i13 i13Var = new i13(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        n13Var.k = i13Var;
                        i13Var.e = true;
                        i13Var.c = (short) 150;
                        i13Var.g = true;
                        i13Var.setOutsideTouchable(true);
                        n13Var.k.setClippingEnabled(true);
                        n13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        n13Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                        n13Var.k.setInputMethodMode(2);
                        n13Var.k.getContentView().setFocusableInTouchMode(true);
                        x26 x26Var4 = n13Var.q;
                        int min5 = (Math.min(n13Var.z.getWidth(), n13Var.z.getHeight() - (x26Var4.d + x26Var4.b)) - cn.M(40.0f)) / 2;
                        int M3 = (int) ((cn.M(24.0f) - n13Var.e) + ((int) (n13Var.e + Math.max(r0 + min5 + (n13Var.G != null ? cn.M(40.0f) : 0), ((n13Var.z.getHeight() - r2) - n13Var.I) / 2) + min5)));
                        i3 = 0;
                        n13Var.k.showAtLocation(n13Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        try {
                            n13Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = n13Var.e;
                        if (f3 != 0.0f) {
                            n13Var.f = f3;
                            final byte b5 = 2;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: c13
                                public final /* synthetic */ j13 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b5;
                                    j13 j13Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            n13 n13Var2 = j13Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            n13Var2.g = floatValue;
                                            float f22 = n13Var2.f;
                                            n13Var2.e = pl4.z(0.0f, f22, floatValue, f22);
                                            n13Var2.z.invalidate();
                                            break;
                                        case 1:
                                            n13 n13Var3 = j13Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            n13Var3.g = floatValue2;
                                            float f32 = n13Var3.f;
                                            n13Var3.e = pl4.z(0.0f, f32, floatValue2, f32);
                                            n13Var3.z.invalidate();
                                            break;
                                        default:
                                            n13 n13Var4 = j13Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            n13Var4.g = floatValue3;
                                            float f4 = n13Var4.f;
                                            n13Var4.e = pl4.z(0.0f, f4, floatValue3, f4);
                                            n13Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(k93.f);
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
                    if (qh7.i4(n13Var.W) && !yuc.h(k5.a(n13Var.r).a).p()) {
                        if (n13Var.O == null) {
                            q09 q09Var = new q09(n13Var.z.getContext(), n13Var.c0);
                            n13Var.O = q09Var;
                            n13Var.z.addView(q09Var, eff.c(-1.0f, -1));
                            n13Var.O.setOnClickListener(new a13(n13Var, b2));
                            z2 = true;
                            n13Var.O.b.y.setOnClickListener(new a13(n13Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        cn.X3(n13Var.O, false, 1.0f, z2, false);
                        cn.V3(n13Var.O, z2);
                        n13Var.O.setTranslationY(0.0f);
                        n13Var.K = true;
                        n13Var.z.invalidate();
                        try {
                            n13Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean D02 = i57.e0(n13Var.r).D0(n13Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    l13 l13Var9 = n13Var.l;
                    if (l13Var9 != null) {
                        if (l13Var9.o(n13Var.V) && !n13Var.l.d()) {
                            y50.u(null, 2131745144, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!n13Var.l.o(n13Var.V) || n13Var.l.d()) {
                            str = null;
                        } else {
                            str = null;
                            y50.u(null, 2131745139, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (n13Var.l.b()) {
                            y50.u(str, 2131745422, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (n13Var.l.h()) {
                            y50.u(str, 2131748869, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!qh7.Q3(n13Var.W)) {
                        if (!D02) {
                            i4 = (i57.e0(n13Var.r).v() && qh7.G4(n13Var.W)) ? 2131754367 : 2131751461;
                        }
                        arrayList11.add(uo6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(D02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    l13 l13Var10 = n13Var.l;
                    if (l13Var10 != null && (inputStickerSet = n13Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && l13Var10.Z()) {
                        arrayList11.add(uo6.a0(null, null, 2131742994, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (n13Var.p) {
                        y50.u(null, 2131751460, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (n13Var.a0 != null && n13Var.W != null) {
                        TLRPC.TL_messages_stickerSet o0 = i57.e0(n13Var.r).o0(n13Var.a0, true);
                        if (o0 != null && (l13Var2 = n13Var.l) != null && l13Var2.F()) {
                            TLRPC.StickerSet stickerSet = o0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                y50.t(null, 2131751146, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (o0 != null && o0.set.creator && (l13Var = n13Var.l) != null && l13Var.M()) {
                            y50.u(null, 2131751418, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    n13Var.K = true;
                    n13Var.z.invalidate();
                    f13 f13Var = new f13(this, arrayList12, D02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    n13Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, n13Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(f13Var);
                        int i16 = i9;
                        if (((Integer) arrayList12.get(i15)).intValue() == i16) {
                            int i17 = d7c.k7;
                            c5.c(i17, i17);
                            c5.i(0.1f, i17);
                        }
                        i15++;
                        i9 = i16;
                        actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    g13 g13Var = new g13(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    n13Var.k = g13Var;
                    g13Var.e = true;
                    g13Var.c = (short) 100;
                    g13Var.g = true;
                    g13Var.setOutsideTouchable(true);
                    n13Var.k.setClippingEnabled(true);
                    n13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    n13Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                    n13Var.k.setInputMethodMode(2);
                    n13Var.k.getContentView().setFocusableInTouchMode(true);
                    x26 x26Var5 = n13Var.q;
                    int i18 = x26Var5.d + x26Var5.b;
                    if (n13Var.V == 1) {
                        min = Math.min(n13Var.z.getWidth(), n13Var.z.getHeight() - i18) - cn.M(40.0f);
                    } else {
                        boolean z3 = n13Var.S;
                        xfa xfaVar = n13Var.z;
                        min = (int) (z3 ? Math.min(xfaVar.getWidth(), n13Var.z.getHeight() - i18) - cn.O(40.0f) : Math.min(xfaVar.getWidth(), n13Var.z.getHeight() - i18) / 1.8f);
                    }
                    int M4 = cn.M(24.0f) + ((int) (n13Var.e + Math.max(r0 + r2 + (n13Var.G != null ? cn.M(40.0f) : 0), ((n13Var.z.getHeight() - i18) - n13Var.I) / 2) + (min / 2)));
                    if (n13Var.S) {
                        M4 += cn.M(24.0f);
                    }
                    n13Var.k.showAtLocation(n13Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        n13Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, n13Var.c0, n13Var.z.getContext());
        z6c z6cVar2 = null;
        ho0 c6 = jo0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(che.k(n13Var.c0));
        k09.s(c6, cn.M(12.0f), 8.0f);
        c6.V.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = n13Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }
}
