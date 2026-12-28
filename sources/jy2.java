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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jy2 implements Runnable {
    public final /* synthetic */ my2 a;

    public jy2(my2 my2Var) {
        this.a = my2Var;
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
        ky2 ky2Var;
        ky2 ky2Var2;
        x7c x7cVar;
        int i4;
        String str;
        boolean z2;
        int i5;
        qje qjeVar;
        g16 l1;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        my2 my2Var = this.a;
        kn0 kn0Var = my2Var.t;
        if (my2Var.w == null || my2Var.m) {
            return;
        }
        my2Var.R = true;
        ky2 ky2Var3 = my2Var.l;
        if (ky2Var3 != null && (l1 = ky2Var3.l1(my2Var.z)) != null) {
            l1.T(kn0Var, ksg.k(my2Var.c0), true);
            l1.t = false;
            l1.b0();
            l1.p = new va2(this, (byte) 20);
            ViewGroup viewGroup = l1.H;
            ey2 ey2Var = new ey2(this, viewGroup);
            my2Var.k = ey2Var;
            ey2Var.e = true;
            ey2Var.c = (short) 150;
            ey2Var.g = true;
            ey2Var.setOutsideTouchable(true);
            my2Var.k.setClippingEnabled(true);
            my2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            my2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
            my2Var.k.setInputMethodMode(2);
            my2Var.k.getContentView().setFocusableInTouchMode(true);
            dx5 dx5Var = my2Var.q;
            int min2 = (Math.min(my2Var.z.getWidth(), my2Var.z.getHeight() - (dx5Var.d + dx5Var.b)) - nm.M(40.0f)) / 2;
            int M = (int) ((nm.M(24.0f) - my2Var.e) + ((int) (my2Var.e + Math.max(r2 + min2 + (my2Var.G != null ? nm.M(40.0f) : 0), ((my2Var.z.getHeight() - r3) - my2Var.I) / 2) + min2)));
            my2Var.k.showAtLocation(my2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                my2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = my2Var.e;
            if (f != 0.0f) {
                my2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: cy2
                    public final /* synthetic */ jy2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        jy2 jy2Var = this.b;
                        switch (b2) {
                            case 0:
                                my2 my2Var2 = jy2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                my2Var2.g = floatValue;
                                float f2 = my2Var2.f;
                                my2Var2.e = rh4.z(0.0f, f2, floatValue, f2);
                                my2Var2.z.invalidate();
                                break;
                            case 1:
                                my2 my2Var3 = jy2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                my2Var3.g = floatValue2;
                                float f3 = my2Var3.f;
                                my2Var3.e = rh4.z(0.0f, f3, floatValue2, f3);
                                my2Var3.z.invalidate();
                                break;
                            default:
                                my2 my2Var4 = jy2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                my2Var4.g = floatValue3;
                                float f4 = my2Var4.f;
                                my2Var4.e = rh4.z(0.0f, f4, floatValue3, f4);
                                my2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(h63.f);
                ofFloat.start();
            }
            my2Var.K = true;
            return;
        }
        boolean z3 = false;
        if (my2Var.V != 3) {
            ky2 ky2Var4 = my2Var.l;
            if (ky2Var4 != null) {
                TLRPC.TL_messageMediaPoll g = ky2Var4.g();
                TLRPC.PollAnswer o = my2Var.l.o();
                if (g != null && g.poll != null && o != null) {
                    pjc J1 = xa7.J1(g, o.option);
                    if (J1 != null && J1.voters > 0) {
                        xa7.A(g);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, my2Var.c0, my2Var.z.getContext());
            wie wieVar = null;
            in0 c = kn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(ksg.k(my2Var.c0));
            vs8.s(c, nm.M(12.0f), 8.0f);
            c.V.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = my2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = my2Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    ky2 ky2Var5 = my2Var.l;
                    if (ky2Var5 == null || !ky2Var5.A0()) {
                        if (my2Var.l.n0()) {
                            h50.u(null, 2131745144, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        h50.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        h50.t(null, 2131745080, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                ky2 ky2Var6 = my2Var.l;
                if (ky2Var6 == null || !ky2Var6.A0()) {
                    ky2 ky2Var7 = my2Var.l;
                    arrayList.add(ki6.M0((ky2Var7 == null || !ky2Var7.C1()) ? 2131754363 : 2131744302, null));
                    ky2 ky2Var8 = my2Var.l;
                    if (ky2Var8 != null && ky2Var8.C1()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b2 = 20;
                a8 a8Var = new a8(0, my2Var.c0, my2Var.w, true, false);
                a8Var.setItemHeight(44);
                a8Var.k(ki6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                a8Var.getTextView().setPadding(ki6.a0 ? 0 : nm.M(40.0f), 0, ki6.a0 ? nm.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(my2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(my2Var.z.getContext());
                cke.h(aje.A8, my2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (my2Var.w == null) {
                    qjeVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new vrc());
                    ezd ezdVar = new ezd();
                    ezdVar.limit = 100;
                    ConnectionsManager.getInstance(my2Var.r).sendRequest(ezdVar, new dp0(my2Var, arrayList4, ezdVar, b2));
                    qjeVar = new qje(my2Var.w, wieVar, (byte) 4);
                    qjeVar.setLayoutManager(new tb6());
                    qjeVar.i(new ws(arrayList4, (byte) 3));
                    qjeVar.setAdapter(new m82(my2Var, arrayList4, z3, (byte) 2));
                }
                qjeVar.setOnItemClickListener(new t(this, (byte) 17));
                frameLayout.addView(a8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new j8(my2Var.z.getContext(), my2Var.c0), nqh.o(-1, 8));
                yi yiVar = new yi(this, arrayList2, qjeVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, my2Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(yiVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(qjeVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - nm.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new pp1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                dx5 dx5Var2 = my2Var.q;
                int i8 = dx5Var2.d + dx5Var2.b;
                int min3 = ((int) (Math.min(my2Var.z.getWidth(), my2Var.z.getHeight() - i8) / 1.8f)) / 2;
                my2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, nqh.d(-2, -2.0f, 49, 0.0f, (nm.M(84.0f) + ((int) ((my2Var.e + Math.max(r0 + min3, ((my2Var.z.getHeight() - i8) - my2Var.I) / 2)) + min3))) / nm.p, 0.0f, 0.0f));
                my2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-nm.M(12.0f));
                my2Var.L.setAlpha(0.0f);
                my2Var.L.setScaleX(0.8f);
                my2Var.L.setScaleY(0.8f);
                my2Var.L.setPivotY(0.0f);
                my2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                my2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(h63.h).start();
                if (my2Var.P == null) {
                    v31 v31Var = new v31(my2Var, my2Var.z.getContext(), b6f.w0, my2Var.c0);
                    my2Var.P = v31Var;
                    v31Var.R0 = true;
                    v31Var.setPadding(0, nm.M(22.0f), 0, nm.M(22.0f));
                    my2Var.P.setClipChildren(false);
                    my2Var.P.setClipToPadding(false);
                    my2Var.P.setVisibility(0);
                    my2Var.P.setHint(ki6.M0(2131744301, null));
                    my2Var.P.setBubbleOffset(-nm.M(105.0f));
                    my2Var.P.setMiniBubblesOffset(-nm.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(my2Var.z.getContext());
                    my2Var.Q = frameLayout2;
                    frameLayout2.addView(my2Var.P, nqh.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    my2Var.z.addView(my2Var.Q, nqh.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                my2Var.P.setSelectedEmojis(my2Var.o);
                my2Var.P.setDelegate(new zx2(my2Var));
                my2Var.P.m(null, null, false);
                my2Var.Q.setScaleY(0.6f);
                my2Var.Q.setScaleX(0.6f);
                my2Var.Q.setAlpha(0.0f);
                nm.i3(new yx2(my2Var, (byte) 2), 10L);
                my2Var.K = true;
                my2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                int i9 = 8;
                if (i2 != 0) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    if (i2 == 2 && my2Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        if (my2Var.l.v(my2Var.V)) {
                            h50.r(2131745182, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        Boolean j2 = my2Var.l.j2(my2Var.W);
                        if (j2 != null) {
                            if (j2.booleanValue()) {
                                h50.r(2131745102, arrayList5, arrayList7, valueOf);
                                arrayList6.add(1);
                            } else {
                                h50.r(2131745852, arrayList5, arrayList7, valueOf);
                                arrayList6.add(2);
                            }
                        }
                        if (my2Var.l.J0(my2Var.W)) {
                            arrayList5.add(ki6.L0(2131751687));
                            arrayList7.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList6.add(3);
                        }
                        if (my2Var.l.a2(my2Var.W)) {
                            h50.r(2131745875, arrayList5, arrayList7, valueOf5);
                            arrayList6.add(4);
                        }
                        boolean D0 = sy6.e0(my2Var.r).D0(my2Var.W);
                        if (!xa7.S2(my2Var.W) && !xa7.R3(my2Var.W)) {
                            if (D0) {
                                L0 = ki6.L0(2131751461);
                            } else if (sy6.e0(my2Var.r).v() && xa7.H4(my2Var.W)) {
                                L0 = ki6.L0(2131754367);
                            }
                            arrayList5.add(L0);
                            arrayList7.add(Integer.valueOf(D0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList6.add(5);
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        my2Var.K = true;
                        my2Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                            iArr[i10] = ((Integer) arrayList7.get(i10)).intValue();
                        }
                        dy2 dy2Var = new dy2(this, arrayList6, D0);
                        boolean a = my2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        int i11 = 0;
                        while (i11 < arrayList5.size()) {
                            a8 c3 = r7.c(!a && i11 == 0, i11 == arrayList5.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout, ((Integer) arrayList7.get(i11)).intValue(), (CharSequence) arrayList5.get(i11), false, my2Var.c0);
                            if (((Integer) arrayList6.get(i11)).intValue() == 4) {
                                c3.c(aje.k7, aje.j7);
                            }
                            c3.setTag(Integer.valueOf(i11));
                            c3.setOnClickListener(dy2Var);
                            i11++;
                        }
                        hy2 hy2Var = new hy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        my2Var.k = hy2Var;
                        hy2Var.e = true;
                        hy2Var.c = (short) 150;
                        hy2Var.g = true;
                        hy2Var.setOutsideTouchable(true);
                        my2Var.k.setClippingEnabled(true);
                        my2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        my2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                        my2Var.k.setInputMethodMode(2);
                        my2Var.k.getContentView().setFocusableInTouchMode(true);
                        dx5 dx5Var3 = my2Var.q;
                        int min4 = (Math.min(my2Var.z.getWidth(), my2Var.z.getHeight() - (dx5Var3.d + dx5Var3.b)) - nm.M(40.0f)) / 2;
                        int M2 = (int) ((nm.M(24.0f) - my2Var.e) + ((int) (my2Var.e + Math.max(r0 + min4 + (my2Var.G != null ? nm.M(40.0f) : 0), ((my2Var.z.getHeight() - r2) - my2Var.I) / 2) + min4)));
                        my2Var.k.showAtLocation(my2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        m8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            my2Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f2 = my2Var.e;
                        if (f2 != 0.0f) {
                            my2Var.f = f2;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b3 = 1;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: cy2
                                public final /* synthetic */ jy2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b3;
                                    jy2 jy2Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            my2 my2Var2 = jy2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            my2Var2.g = floatValue;
                                            float f22 = my2Var2.f;
                                            my2Var2.e = rh4.z(0.0f, f22, floatValue, f22);
                                            my2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            my2 my2Var3 = jy2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            my2Var3.g = floatValue2;
                                            float f3 = my2Var3.f;
                                            my2Var3.e = rh4.z(0.0f, f3, floatValue2, f3);
                                            my2Var3.z.invalidate();
                                            break;
                                        default:
                                            my2 my2Var4 = jy2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            my2Var4.g = floatValue3;
                                            float f4 = my2Var4.f;
                                            my2Var4.e = rh4.z(0.0f, f4, floatValue3, f4);
                                            my2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(h63.f);
                            ofFloat2.start();
                        }
                    } else if (my2Var.l != null) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        if (my2Var.l.v(my2Var.V) && !my2Var.l.e()) {
                            h50.r(2131745179, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        if (my2Var.l.v(my2Var.V) && !my2Var.l.e()) {
                            h50.r(2131745139, arrayList8, arrayList10, valueOf3);
                            arrayList9.add(4);
                        }
                        if (my2Var.l.b()) {
                            h50.r(2131745422, arrayList8, arrayList10, valueOf2);
                            arrayList9.add(3);
                        }
                        TLRPC.Document document = my2Var.W;
                        if (document != null && my2Var.l.i(document)) {
                            arrayList9.add(mq1.m(2131754478, arrayList8, R.drawable.outline_caption_24, arrayList10, 11));
                        }
                        if (my2Var.W != null) {
                            sy6 e0 = sy6.e0(my2Var.r);
                            TLRPC.Document document2 = my2Var.W;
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
                                arrayList8.add(ki6.Y(2131751521, "Delete", new Object[0]));
                                arrayList10.add(valueOf5);
                                arrayList9.add(1);
                            } else {
                                arrayList8.add(ki6.Y(2131745492, "SaveToGIFs", new Object[0]));
                                arrayList10.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList9.add(2);
                            }
                        } else {
                            z = false;
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        my2Var.K = true;
                        my2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        gd1 gd1Var = new gd1((Object) this, (Object) arrayList9, (byte) 25);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, my2Var.c0);
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(gd1Var);
                            if (z && i14 == arrayList8.size() - 1) {
                                c4.c(aje.k7, aje.j7);
                            }
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        iy2 iy2Var = new iy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        my2Var.k = iy2Var;
                        iy2Var.e = true;
                        iy2Var.c = (short) 150;
                        iy2Var.g = true;
                        iy2Var.setOutsideTouchable(true);
                        my2Var.k.setClippingEnabled(true);
                        my2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        my2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                        my2Var.k.setInputMethodMode(2);
                        my2Var.k.getContentView().setFocusableInTouchMode(true);
                        dx5 dx5Var4 = my2Var.q;
                        int min5 = (Math.min(my2Var.z.getWidth(), my2Var.z.getHeight() - (dx5Var4.d + dx5Var4.b)) - nm.M(40.0f)) / 2;
                        int M3 = (int) ((nm.M(24.0f) - my2Var.e) + ((int) (my2Var.e + Math.max(r0 + min5 + (my2Var.G != null ? nm.M(40.0f) : 0), ((my2Var.z.getHeight() - r2) - my2Var.I) / 2) + min5)));
                        i3 = 0;
                        my2Var.k.showAtLocation(my2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        try {
                            my2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = my2Var.e;
                        if (f3 != 0.0f) {
                            my2Var.f = f3;
                            final byte b4 = 2;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: cy2
                                public final /* synthetic */ jy2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b4;
                                    jy2 jy2Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            my2 my2Var2 = jy2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            my2Var2.g = floatValue;
                                            float f22 = my2Var2.f;
                                            my2Var2.e = rh4.z(0.0f, f22, floatValue, f22);
                                            my2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            my2 my2Var3 = jy2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            my2Var3.g = floatValue2;
                                            float f32 = my2Var3.f;
                                            my2Var3.e = rh4.z(0.0f, f32, floatValue2, f32);
                                            my2Var3.z.invalidate();
                                            break;
                                        default:
                                            my2 my2Var4 = jy2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            my2Var4.g = floatValue3;
                                            float f4 = my2Var4.f;
                                            my2Var4.e = rh4.z(0.0f, f4, floatValue3, f4);
                                            my2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(h63.f);
                            ofFloat3.start();
                        }
                        i5 = i3;
                        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
                            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i5);
                            if (childAt instanceof a8) {
                                ((a8) childAt).n(12, i5 == 0 ? 1 : i3, i5 == actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() + (-1) ? 1 : i3);
                            }
                            i5++;
                        }
                    }
                } else {
                    if (xa7.j4(my2Var.W) && !b6f.h(j5.a(my2Var.r).a).p()) {
                        if (my2Var.O == null) {
                            bt8 bt8Var = new bt8(my2Var.z.getContext(), my2Var.c0);
                            my2Var.O = bt8Var;
                            my2Var.z.addView(bt8Var, nqh.c(-1.0f, -1));
                            my2Var.O.setOnClickListener(new ay2(my2Var, null == true ? 1 : 0));
                            z2 = true;
                            my2Var.O.b.y.setOnClickListener(new ay2(my2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        nm.Y3(my2Var.O, false, 1.0f, z2, false);
                        nm.W3(my2Var.O, z2);
                        my2Var.O.setTranslationY(0.0f);
                        my2Var.K = true;
                        my2Var.z.invalidate();
                        try {
                            my2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean D02 = sy6.e0(my2Var.r).D0(my2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    ky2 ky2Var9 = my2Var.l;
                    if (ky2Var9 != null) {
                        if (ky2Var9.v(my2Var.V) && !my2Var.l.e()) {
                            h50.u(null, 2131745144, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!my2Var.l.v(my2Var.V) || my2Var.l.e()) {
                            str = null;
                        } else {
                            str = null;
                            h50.u(null, 2131745139, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (my2Var.l.b()) {
                            h50.u(str, 2131745422, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (my2Var.l.m()) {
                            h50.u(str, 2131748869, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!xa7.R3(my2Var.W)) {
                        if (!D02) {
                            i4 = (sy6.e0(my2Var.r).v() && xa7.H4(my2Var.W)) ? 2131754367 : 2131751461;
                        }
                        arrayList11.add(ki6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(D02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    ky2 ky2Var10 = my2Var.l;
                    if (ky2Var10 != null && (x7cVar = my2Var.a0) != null && !(x7cVar instanceof e8c) && ky2Var10.m2()) {
                        arrayList11.add(ki6.a0(null, null, 2131742994, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (my2Var.p) {
                        h50.u(null, 2131751460, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (my2Var.a0 != null && my2Var.W != null) {
                        TLRPC.TL_messages_stickerSet o0 = sy6.e0(my2Var.r).o0(my2Var.a0, true);
                        if (o0 != null && (ky2Var2 = my2Var.l) != null && ky2Var2.F0()) {
                            TLRPC.StickerSet stickerSet = o0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                h50.t(null, 2131751146, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (o0 != null && o0.set.creator && (ky2Var = my2Var.l) != null && ky2Var.i1()) {
                            h50.u(null, 2131751418, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    my2Var.K = true;
                    my2Var.z.invalidate();
                    fy2 fy2Var = new fy2(this, arrayList12, D02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    my2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, my2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(fy2Var);
                        int i16 = i9;
                        if (((Integer) arrayList12.get(i15)).intValue() == i16) {
                            int i17 = aje.k7;
                            c5.c(i17, i17);
                            c5.i(0.1f, i17);
                        }
                        i15++;
                        i9 = i16;
                        actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    gy2 gy2Var = new gy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    my2Var.k = gy2Var;
                    gy2Var.e = true;
                    gy2Var.c = (short) 100;
                    gy2Var.g = true;
                    gy2Var.setOutsideTouchable(true);
                    my2Var.k.setClippingEnabled(true);
                    my2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    my2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                    my2Var.k.setInputMethodMode(2);
                    my2Var.k.getContentView().setFocusableInTouchMode(true);
                    dx5 dx5Var5 = my2Var.q;
                    int i18 = dx5Var5.d + dx5Var5.b;
                    if (my2Var.V == 1) {
                        min = Math.min(my2Var.z.getWidth(), my2Var.z.getHeight() - i18) - nm.M(40.0f);
                    } else {
                        boolean z4 = my2Var.S;
                        u6a u6aVar = my2Var.z;
                        min = (int) (z4 ? Math.min(u6aVar.getWidth(), my2Var.z.getHeight() - i18) - nm.O(40.0f) : Math.min(u6aVar.getWidth(), my2Var.z.getHeight() - i18) / 1.8f);
                    }
                    int M4 = nm.M(24.0f) + ((int) (my2Var.e + Math.max(r0 + r2 + (my2Var.G != null ? nm.M(40.0f) : 0), ((my2Var.z.getHeight() - i18) - my2Var.I) / 2) + (min / 2)));
                    if (my2Var.S) {
                        M4 += nm.M(24.0f);
                    }
                    my2Var.k.showAtLocation(my2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        my2Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, my2Var.c0, my2Var.z.getContext());
        wie wieVar2 = null;
        in0 c6 = kn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(ksg.k(my2Var.c0));
        vs8.s(c6, nm.M(12.0f), 8.0f);
        c6.V.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = my2Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }
}
