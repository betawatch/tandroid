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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d13 implements Runnable {
    public final /* synthetic */ h13 a;

    public d13(h13 h13Var) {
        this.a = h13Var;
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
        f13 f13Var;
        f13 f13Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i4;
        String str;
        boolean z2;
        int i5;
        esd esdVar;
        y66 N;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        h13 h13Var = this.a;
        go0 go0Var = h13Var.t;
        if (h13Var.w == null || h13Var.m) {
            return;
        }
        h13Var.R = true;
        f13 f13Var3 = h13Var.l;
        if (f13Var3 != null && (N = f13Var3.N(h13Var.z)) != null) {
            N.T(go0Var, r1g.k(h13Var.c0), true);
            N.t = false;
            N.b0();
            N.p = new xc2(this, (byte) 20);
            ViewGroup viewGroup = N.H;
            y03 y03Var = new y03(this, viewGroup);
            h13Var.k = y03Var;
            y03Var.e = true;
            y03Var.c = (short) 150;
            y03Var.g = true;
            y03Var.setOutsideTouchable(true);
            h13Var.k.setClippingEnabled(true);
            h13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            h13Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
            h13Var.k.setInputMethodMode(2);
            h13Var.k.getContentView().setFocusableInTouchMode(true);
            t26 t26Var = h13Var.q;
            int min2 = (Math.min(h13Var.z.getWidth(), h13Var.z.getHeight() - (t26Var.d + t26Var.b)) - an.M(40.0f)) / 2;
            int M = (int) ((an.M(24.0f) - h13Var.e) + ((int) (h13Var.e + Math.max(r2 + min2 + (h13Var.G != null ? an.M(40.0f) : 0), ((h13Var.z.getHeight() - r3) - h13Var.I) / 2) + min2)));
            h13Var.k.showAtLocation(h13Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                h13Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = h13Var.e;
            if (f != 0.0f) {
                h13Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: w03
                    public final /* synthetic */ d13 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        d13 d13Var = this.b;
                        switch (b2) {
                            case 0:
                                h13 h13Var2 = d13Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                h13Var2.g = floatValue;
                                float f2 = h13Var2.f;
                                h13Var2.e = kl4.z(0.0f, f2, floatValue, f2);
                                h13Var2.z.invalidate();
                                break;
                            case 1:
                                h13 h13Var3 = d13Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                h13Var3.g = floatValue2;
                                float f3 = h13Var3.f;
                                h13Var3.e = kl4.z(0.0f, f3, floatValue2, f3);
                                h13Var3.z.invalidate();
                                break;
                            default:
                                h13 h13Var4 = d13Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                h13Var4.g = floatValue3;
                                float f4 = h13Var4.f;
                                h13Var4.e = kl4.z(0.0f, f4, floatValue3, f4);
                                h13Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(d93.f);
                ofFloat.start();
            }
            h13Var.K = true;
            return;
        }
        byte b2 = 0;
        if (h13Var.V != 3) {
            f13 f13Var4 = h13Var.l;
            if (f13Var4 != null) {
                TLRPC.TL_messageMediaPoll e = f13Var4.e();
                TLRPC.PollAnswer h = h13Var.l.h();
                if (e != null && e.poll != null && h != null) {
                    TLRPC.PollAnswerVoters I1 = vh7.I1(e, h.option);
                    if (I1 != null && I1.voters > 0) {
                        vh7.A(e);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, h13Var.c0, h13Var.z.getContext());
            krd krdVar = null;
            eo0 c = go0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(r1g.k(h13Var.c0));
            g19.s(c, an.M(12.0f), 8.0f);
            c.V.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = h13Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = h13Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    f13 f13Var5 = h13Var.l;
                    if (f13Var5 == null || !f13Var5.E()) {
                        if (h13Var.l.z()) {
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
                f13 f13Var6 = h13Var.l;
                if (f13Var6 == null || !f13Var6.E()) {
                    f13 f13Var7 = h13Var.l;
                    arrayList.add(qo6.M0((f13Var7 == null || !f13Var7.Q()) ? 2131754363 : 2131744302, null));
                    f13 f13Var8 = h13Var.l;
                    if (f13Var8 != null && f13Var8.Q()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b3 = 20;
                c8 c8Var = new c8(0, h13Var.c0, h13Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(qo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(qo6.a0 ? 0 : an.M(40.0f), 0, qo6.a0 ? an.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(h13Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(h13Var.z.getContext());
                qsd.h(ord.A8, h13Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (h13Var.w == null) {
                    esdVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    f7d f7dVar = new f7d();
                    f7dVar.limit = 100;
                    ConnectionsManager.getInstance(h13Var.r).sendRequest(f7dVar, new aq0(h13Var, arrayList4, f7dVar, b3));
                    esdVar = new esd(h13Var.w, krdVar, (byte) 4);
                    esdVar.setLayoutManager(new xh6());
                    esdVar.i(new kt(arrayList4, (byte) 3));
                    esdVar.setAdapter(new e13(h13Var, arrayList4));
                }
                esdVar.setOnItemClickListener(new t(this, (byte) 17));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(h13Var.z.getContext(), h13Var.c0), tzg.o(-1, 8));
                hj hjVar = new hj(this, arrayList2, esdVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, h13Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(hjVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(esdVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - an.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new zq1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                t26 t26Var2 = h13Var.q;
                int i8 = t26Var2.d + t26Var2.b;
                int min3 = ((int) (Math.min(h13Var.z.getWidth(), h13Var.z.getHeight() - i8) / 1.8f)) / 2;
                h13Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, tzg.d(-2, -2.0f, 49, 0.0f, (an.M(84.0f) + ((int) ((h13Var.e + Math.max(r0 + min3, ((h13Var.z.getHeight() - i8) - h13Var.I) / 2)) + min3))) / an.p, 0.0f, 0.0f));
                h13Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-an.M(12.0f));
                h13Var.L.setAlpha(0.0f);
                h13Var.L.setScaleX(0.8f);
                h13Var.L.setScaleY(0.8f);
                h13Var.L.setPivotY(0.0f);
                h13Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                h13Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(d93.h).start();
                if (h13Var.P == null) {
                    y41 y41Var = new y41(h13Var, h13Var.z.getContext(), mfe.w0, h13Var.c0);
                    h13Var.P = y41Var;
                    y41Var.R0 = true;
                    y41Var.setPadding(0, an.M(22.0f), 0, an.M(22.0f));
                    h13Var.P.setClipChildren(false);
                    h13Var.P.setClipToPadding(false);
                    h13Var.P.setVisibility(0);
                    h13Var.P.setHint(qo6.M0(2131744301, null));
                    h13Var.P.setBubbleOffset(-an.M(105.0f));
                    h13Var.P.setMiniBubblesOffset(-an.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(h13Var.z.getContext());
                    h13Var.Q = frameLayout2;
                    frameLayout2.addView(h13Var.P, tzg.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    h13Var.z.addView(h13Var.Q, tzg.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                h13Var.P.setSelectedEmojis(h13Var.o);
                h13Var.P.setDelegate(new t03(h13Var));
                h13Var.P.m(null, null, false);
                h13Var.Q.setScaleY(0.6f);
                h13Var.Q.setScaleX(0.6f);
                h13Var.Q.setAlpha(0.0f);
                an.i3(new s03(h13Var, (byte) 2), 10L);
                h13Var.K = true;
                h13Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                int i9 = 8;
                if (i2 != 0) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    if (i2 == 2 && h13Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        if (h13Var.l.n(h13Var.V)) {
                            w50.r(2131745182, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        Boolean X = h13Var.l.X(h13Var.W);
                        if (X != null) {
                            if (X.booleanValue()) {
                                w50.r(2131745102, arrayList5, arrayList7, valueOf);
                                arrayList6.add(1);
                            } else {
                                w50.r(2131745852, arrayList5, arrayList7, valueOf);
                                arrayList6.add(2);
                            }
                        }
                        if (h13Var.l.H(h13Var.W)) {
                            arrayList5.add(qo6.L0(2131751687));
                            arrayList7.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList6.add(3);
                        }
                        if (h13Var.l.V(h13Var.W)) {
                            w50.r(2131745875, arrayList5, arrayList7, valueOf5);
                            arrayList6.add(4);
                        }
                        boolean D0 = q57.e0(h13Var.r).D0(h13Var.W);
                        if (!vh7.R2(h13Var.W) && !vh7.Q3(h13Var.W)) {
                            if (D0) {
                                L0 = qo6.L0(2131751461);
                            } else if (q57.e0(h13Var.r).v() && vh7.G4(h13Var.W)) {
                                L0 = qo6.L0(2131754367);
                            }
                            arrayList5.add(L0);
                            arrayList7.add(Integer.valueOf(D0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList6.add(5);
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        h13Var.K = true;
                        h13Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                            iArr[i10] = ((Integer) arrayList7.get(i10)).intValue();
                        }
                        x03 x03Var = new x03(this, arrayList6, D0);
                        boolean a = h13Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        int i11 = 0;
                        while (i11 < arrayList5.size()) {
                            c8 c3 = t7.c(!a && i11 == 0, i11 == arrayList5.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout, ((Integer) arrayList7.get(i11)).intValue(), (CharSequence) arrayList5.get(i11), false, h13Var.c0);
                            if (((Integer) arrayList6.get(i11)).intValue() == 4) {
                                c3.c(ord.k7, ord.j7);
                            }
                            c3.setTag(Integer.valueOf(i11));
                            c3.setOnClickListener(x03Var);
                            i11++;
                        }
                        b13 b13Var = new b13(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        h13Var.k = b13Var;
                        b13Var.e = true;
                        b13Var.c = (short) 150;
                        b13Var.g = true;
                        b13Var.setOutsideTouchable(true);
                        h13Var.k.setClippingEnabled(true);
                        h13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        h13Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                        h13Var.k.setInputMethodMode(2);
                        h13Var.k.getContentView().setFocusableInTouchMode(true);
                        t26 t26Var3 = h13Var.q;
                        int min4 = (Math.min(h13Var.z.getWidth(), h13Var.z.getHeight() - (t26Var3.d + t26Var3.b)) - an.M(40.0f)) / 2;
                        int M2 = (int) ((an.M(24.0f) - h13Var.e) + ((int) (h13Var.e + Math.max(r0 + min4 + (h13Var.G != null ? an.M(40.0f) : 0), ((h13Var.z.getHeight() - r2) - h13Var.I) / 2) + min4)));
                        h13Var.k.showAtLocation(h13Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            h13Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f2 = h13Var.e;
                        if (f2 != 0.0f) {
                            h13Var.f = f2;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b4 = 1;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: w03
                                public final /* synthetic */ d13 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b4;
                                    d13 d13Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            h13 h13Var2 = d13Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            h13Var2.g = floatValue;
                                            float f22 = h13Var2.f;
                                            h13Var2.e = kl4.z(0.0f, f22, floatValue, f22);
                                            h13Var2.z.invalidate();
                                            break;
                                        case 1:
                                            h13 h13Var3 = d13Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            h13Var3.g = floatValue2;
                                            float f3 = h13Var3.f;
                                            h13Var3.e = kl4.z(0.0f, f3, floatValue2, f3);
                                            h13Var3.z.invalidate();
                                            break;
                                        default:
                                            h13 h13Var4 = d13Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            h13Var4.g = floatValue3;
                                            float f4 = h13Var4.f;
                                            h13Var4.e = kl4.z(0.0f, f4, floatValue3, f4);
                                            h13Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(d93.f);
                            ofFloat2.start();
                        }
                    } else if (h13Var.l != null) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        if (h13Var.l.n(h13Var.V) && !h13Var.l.d()) {
                            w50.r(2131745179, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        if (h13Var.l.n(h13Var.V) && !h13Var.l.d()) {
                            w50.r(2131745139, arrayList8, arrayList10, valueOf3);
                            arrayList9.add(4);
                        }
                        if (h13Var.l.b()) {
                            w50.r(2131745422, arrayList8, arrayList10, valueOf2);
                            arrayList9.add(3);
                        }
                        TLRPC.Document document = h13Var.W;
                        if (document != null && h13Var.l.f(document)) {
                            arrayList9.add(xr1.m(2131754478, arrayList8, R.drawable.outline_caption_24, arrayList10, 11));
                        }
                        if (h13Var.W != null) {
                            q57 e0 = q57.e0(h13Var.r);
                            TLRPC.Document document2 = h13Var.W;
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
                                arrayList8.add(qo6.Y(2131751521, "Delete", new Object[0]));
                                arrayList10.add(valueOf5);
                                arrayList9.add(1);
                            } else {
                                arrayList8.add(qo6.Y(2131745492, "SaveToGIFs", new Object[0]));
                                arrayList10.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList9.add(2);
                            }
                        } else {
                            z = false;
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        h13Var.K = true;
                        h13Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        pe1 pe1Var = new pe1((Object) this, (Object) arrayList9, (byte) 25);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, h13Var.c0);
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(pe1Var);
                            if (z && i14 == arrayList8.size() - 1) {
                                c4.c(ord.k7, ord.j7);
                            }
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        c13 c13Var = new c13(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        h13Var.k = c13Var;
                        c13Var.e = true;
                        c13Var.c = (short) 150;
                        c13Var.g = true;
                        c13Var.setOutsideTouchable(true);
                        h13Var.k.setClippingEnabled(true);
                        h13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        h13Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                        h13Var.k.setInputMethodMode(2);
                        h13Var.k.getContentView().setFocusableInTouchMode(true);
                        t26 t26Var4 = h13Var.q;
                        int min5 = (Math.min(h13Var.z.getWidth(), h13Var.z.getHeight() - (t26Var4.d + t26Var4.b)) - an.M(40.0f)) / 2;
                        int M3 = (int) ((an.M(24.0f) - h13Var.e) + ((int) (h13Var.e + Math.max(r0 + min5 + (h13Var.G != null ? an.M(40.0f) : 0), ((h13Var.z.getHeight() - r2) - h13Var.I) / 2) + min5)));
                        i3 = 0;
                        h13Var.k.showAtLocation(h13Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        try {
                            h13Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = h13Var.e;
                        if (f3 != 0.0f) {
                            h13Var.f = f3;
                            final byte b5 = 2;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: w03
                                public final /* synthetic */ d13 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b5;
                                    d13 d13Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            h13 h13Var2 = d13Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            h13Var2.g = floatValue;
                                            float f22 = h13Var2.f;
                                            h13Var2.e = kl4.z(0.0f, f22, floatValue, f22);
                                            h13Var2.z.invalidate();
                                            break;
                                        case 1:
                                            h13 h13Var3 = d13Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            h13Var3.g = floatValue2;
                                            float f32 = h13Var3.f;
                                            h13Var3.e = kl4.z(0.0f, f32, floatValue2, f32);
                                            h13Var3.z.invalidate();
                                            break;
                                        default:
                                            h13 h13Var4 = d13Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            h13Var4.g = floatValue3;
                                            float f4 = h13Var4.f;
                                            h13Var4.e = kl4.z(0.0f, f4, floatValue3, f4);
                                            h13Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(d93.f);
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
                    if (vh7.i4(h13Var.W) && !mfe.h(k5.a(h13Var.r).a).p()) {
                        if (h13Var.O == null) {
                            m19 m19Var = new m19(h13Var.z.getContext(), h13Var.c0);
                            h13Var.O = m19Var;
                            h13Var.z.addView(m19Var, tzg.c(-1.0f, -1));
                            h13Var.O.setOnClickListener(new u03(h13Var, b2));
                            z2 = true;
                            h13Var.O.b.y.setOnClickListener(new u03(h13Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        an.Y3(h13Var.O, false, 1.0f, z2, false);
                        an.W3(h13Var.O, z2);
                        h13Var.O.setTranslationY(0.0f);
                        h13Var.K = true;
                        h13Var.z.invalidate();
                        try {
                            h13Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean D02 = q57.e0(h13Var.r).D0(h13Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    f13 f13Var9 = h13Var.l;
                    if (f13Var9 != null) {
                        if (f13Var9.n(h13Var.V) && !h13Var.l.d()) {
                            w50.u(null, 2131745144, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!h13Var.l.n(h13Var.V) || h13Var.l.d()) {
                            str = null;
                        } else {
                            str = null;
                            w50.u(null, 2131745139, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (h13Var.l.b()) {
                            w50.u(str, 2131745422, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (h13Var.l.g()) {
                            w50.u(str, 2131748869, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!vh7.Q3(h13Var.W)) {
                        if (!D02) {
                            i4 = (q57.e0(h13Var.r).v() && vh7.G4(h13Var.W)) ? 2131754367 : 2131751461;
                        }
                        arrayList11.add(qo6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(D02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    f13 f13Var10 = h13Var.l;
                    if (f13Var10 != null && (inputStickerSet = h13Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && f13Var10.Z()) {
                        arrayList11.add(qo6.a0(null, null, 2131742994, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (h13Var.p) {
                        w50.u(null, 2131751460, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (h13Var.a0 != null && h13Var.W != null) {
                        TLRPC.TL_messages_stickerSet o0 = q57.e0(h13Var.r).o0(h13Var.a0, true);
                        if (o0 != null && (f13Var2 = h13Var.l) != null && f13Var2.G()) {
                            TLRPC.StickerSet stickerSet = o0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                w50.t(null, 2131751146, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (o0 != null && o0.set.creator && (f13Var = h13Var.l) != null && f13Var.L()) {
                            w50.u(null, 2131751418, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    h13Var.K = true;
                    h13Var.z.invalidate();
                    z03 z03Var = new z03(this, arrayList12, D02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    h13Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, h13Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(z03Var);
                        int i16 = i9;
                        if (((Integer) arrayList12.get(i15)).intValue() == i16) {
                            int i17 = ord.k7;
                            c5.c(i17, i17);
                            c5.i(0.1f, i17);
                        }
                        i15++;
                        i9 = i16;
                        actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    a13 a13Var = new a13(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    h13Var.k = a13Var;
                    a13Var.e = true;
                    a13Var.c = (short) 100;
                    a13Var.g = true;
                    a13Var.setOutsideTouchable(true);
                    h13Var.k.setClippingEnabled(true);
                    h13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    h13Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                    h13Var.k.setInputMethodMode(2);
                    h13Var.k.getContentView().setFocusableInTouchMode(true);
                    t26 t26Var5 = h13Var.q;
                    int i18 = t26Var5.d + t26Var5.b;
                    if (h13Var.V == 1) {
                        min = Math.min(h13Var.z.getWidth(), h13Var.z.getHeight() - i18) - an.M(40.0f);
                    } else {
                        boolean z3 = h13Var.S;
                        pga pgaVar = h13Var.z;
                        min = (int) (z3 ? Math.min(pgaVar.getWidth(), h13Var.z.getHeight() - i18) - an.O(40.0f) : Math.min(pgaVar.getWidth(), h13Var.z.getHeight() - i18) / 1.8f);
                    }
                    int M4 = an.M(24.0f) + ((int) (h13Var.e + Math.max(r0 + r2 + (h13Var.G != null ? an.M(40.0f) : 0), ((h13Var.z.getHeight() - i18) - h13Var.I) / 2) + (min / 2)));
                    if (h13Var.S) {
                        M4 += an.M(24.0f);
                    }
                    h13Var.k.showAtLocation(h13Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        h13Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, h13Var.c0, h13Var.z.getContext());
        krd krdVar2 = null;
        eo0 c6 = go0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(r1g.k(h13Var.c0));
        g19.s(c6, an.M(12.0f), 8.0f);
        c6.V.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = h13Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }
}
