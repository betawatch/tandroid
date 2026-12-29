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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ly2 implements Runnable {
    public final /* synthetic */ oy2 a;

    public ly2(oy2 oy2Var) {
        this.a = oy2Var;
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
        my2 my2Var;
        my2 my2Var2;
        oac oacVar;
        int i4;
        String str;
        boolean z2;
        int i5;
        ome omeVar;
        h16 l1;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        oy2 oy2Var = this.a;
        kn0 kn0Var = oy2Var.t;
        if (oy2Var.w == null || oy2Var.m) {
            return;
        }
        oy2Var.R = true;
        my2 my2Var3 = oy2Var.l;
        if (my2Var3 != null && (l1 = my2Var3.l1(oy2Var.z)) != null) {
            l1.T(kn0Var, awg.k(oy2Var.c0), true);
            l1.t = false;
            l1.b0();
            l1.p = new wa2(this, (byte) 20);
            ViewGroup viewGroup = l1.H;
            gy2 gy2Var = new gy2(this, viewGroup);
            oy2Var.k = gy2Var;
            gy2Var.e = true;
            gy2Var.c = (short) 150;
            gy2Var.g = true;
            gy2Var.setOutsideTouchable(true);
            oy2Var.k.setClippingEnabled(true);
            oy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            oy2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
            oy2Var.k.setInputMethodMode(2);
            oy2Var.k.getContentView().setFocusableInTouchMode(true);
            ex5 ex5Var = oy2Var.q;
            int min2 = (Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - (ex5Var.d + ex5Var.b)) - nm.M(40.0f)) / 2;
            int M = (int) ((nm.M(24.0f) - oy2Var.e) + ((int) (oy2Var.e + Math.max(r2 + min2 + (oy2Var.G != null ? nm.M(40.0f) : 0), ((oy2Var.z.getHeight() - r3) - oy2Var.I) / 2) + min2)));
            oy2Var.k.showAtLocation(oy2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                oy2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = oy2Var.e;
            if (f != 0.0f) {
                oy2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ey2
                    public final /* synthetic */ ly2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        ly2 ly2Var = this.b;
                        switch (b2) {
                            case 0:
                                oy2 oy2Var2 = ly2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oy2Var2.g = floatValue;
                                float f2 = oy2Var2.f;
                                oy2Var2.e = sh4.z(0.0f, f2, floatValue, f2);
                                oy2Var2.z.invalidate();
                                break;
                            case 1:
                                oy2 oy2Var3 = ly2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oy2Var3.g = floatValue2;
                                float f3 = oy2Var3.f;
                                oy2Var3.e = sh4.z(0.0f, f3, floatValue2, f3);
                                oy2Var3.z.invalidate();
                                break;
                            default:
                                oy2 oy2Var4 = ly2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oy2Var4.g = floatValue3;
                                float f4 = oy2Var4.f;
                                oy2Var4.e = sh4.z(0.0f, f4, floatValue3, f4);
                                oy2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(i63.f);
                ofFloat.start();
            }
            oy2Var.K = true;
            return;
        }
        boolean z3 = false;
        if (oy2Var.V != 3) {
            my2 my2Var4 = oy2Var.l;
            if (my2Var4 != null) {
                TLRPC.TL_messageMediaPoll g = my2Var4.g();
                TLRPC.PollAnswer o = oy2Var.l.o();
                if (g != null && g.poll != null && o != null) {
                    hmc J1 = dc7.J1(g, o.option);
                    if (J1 != null && J1.voters > 0) {
                        dc7.A(g);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, oy2Var.c0, oy2Var.z.getContext());
            ule uleVar = null;
            in0 c = kn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(awg.k(oy2Var.c0));
            nu8.s(c, nm.M(12.0f), 8.0f);
            c.V.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = oy2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = oy2Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    my2 my2Var5 = oy2Var.l;
                    if (my2Var5 == null || !my2Var5.A0()) {
                        if (oy2Var.l.m0()) {
                            h50.u(null, 2131745111, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        h50.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        h50.t(null, 2131745047, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                my2 my2Var6 = oy2Var.l;
                if (my2Var6 == null || !my2Var6.A0()) {
                    my2 my2Var7 = oy2Var.l;
                    arrayList.add(fj6.M0((my2Var7 == null || !my2Var7.C1()) ? 2131754363 : 2131744269, null));
                    my2 my2Var8 = oy2Var.l;
                    if (my2Var8 != null && my2Var8.C1()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b2 = 20;
                a8 a8Var = new a8(0, oy2Var.c0, oy2Var.w, true, false);
                a8Var.setItemHeight(44);
                a8Var.k(fj6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                a8Var.getTextView().setPadding(fj6.a0 ? 0 : nm.M(40.0f), 0, fj6.a0 ? nm.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(oy2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(oy2Var.z.getContext());
                ane.h(yle.A8, oy2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (oy2Var.w == null) {
                    omeVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new nuc());
                    b2e b2eVar = new b2e();
                    b2eVar.limit = 100;
                    ConnectionsManager.getInstance(oy2Var.r).sendRequest(b2eVar, new dp0(oy2Var, arrayList4, b2eVar, b2));
                    omeVar = new ome(oy2Var.w, uleVar, (byte) 4);
                    omeVar.setLayoutManager(new xb6());
                    omeVar.i(new ws(arrayList4, (byte) 3));
                    omeVar.setAdapter(new n82(oy2Var, arrayList4, z3, (byte) 2));
                }
                omeVar.setOnItemClickListener(new t(this, (byte) 17));
                frameLayout.addView(a8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new j8(oy2Var.z.getContext(), oy2Var.c0), euh.o(-1, 8));
                yi yiVar = new yi(this, arrayList2, omeVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, oy2Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(yiVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(omeVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - nm.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new sp1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                ex5 ex5Var2 = oy2Var.q;
                int i8 = ex5Var2.d + ex5Var2.b;
                int min3 = ((int) (Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - i8) / 1.8f)) / 2;
                oy2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, euh.d(-2, -2.0f, 49, 0.0f, (nm.M(84.0f) + ((int) ((oy2Var.e + Math.max(r0 + min3, ((oy2Var.z.getHeight() - i8) - oy2Var.I) / 2)) + min3))) / nm.p, 0.0f, 0.0f));
                oy2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-nm.M(12.0f));
                oy2Var.L.setAlpha(0.0f);
                oy2Var.L.setScaleX(0.8f);
                oy2Var.L.setScaleY(0.8f);
                oy2Var.L.setPivotY(0.0f);
                oy2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                oy2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i63.h).start();
                if (oy2Var.P == null) {
                    w31 w31Var = new w31(oy2Var, oy2Var.z.getContext(), t9f.w0, oy2Var.c0);
                    oy2Var.P = w31Var;
                    w31Var.R0 = true;
                    w31Var.setPadding(0, nm.M(22.0f), 0, nm.M(22.0f));
                    oy2Var.P.setClipChildren(false);
                    oy2Var.P.setClipToPadding(false);
                    oy2Var.P.setVisibility(0);
                    oy2Var.P.setHint(fj6.M0(2131744268, null));
                    oy2Var.P.setBubbleOffset(-nm.M(105.0f));
                    oy2Var.P.setMiniBubblesOffset(-nm.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(oy2Var.z.getContext());
                    oy2Var.Q = frameLayout2;
                    frameLayout2.addView(oy2Var.P, euh.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    oy2Var.z.addView(oy2Var.Q, euh.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                oy2Var.P.setSelectedEmojis(oy2Var.o);
                oy2Var.P.setDelegate(new by2(oy2Var));
                oy2Var.P.m(null, null, false);
                oy2Var.Q.setScaleY(0.6f);
                oy2Var.Q.setScaleX(0.6f);
                oy2Var.Q.setAlpha(0.0f);
                nm.i3(new ay2(oy2Var, (byte) 2), 10L);
                oy2Var.K = true;
                oy2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                int i9 = 8;
                if (i2 != 0) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    if (i2 == 2 && oy2Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        if (oy2Var.l.v(oy2Var.V)) {
                            h50.r(2131745149, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        Boolean j2 = oy2Var.l.j2(oy2Var.W);
                        if (j2 != null) {
                            if (j2.booleanValue()) {
                                h50.r(2131745069, arrayList5, arrayList7, valueOf);
                                arrayList6.add(1);
                            } else {
                                h50.r(2131745819, arrayList5, arrayList7, valueOf);
                                arrayList6.add(2);
                            }
                        }
                        if (oy2Var.l.J0(oy2Var.W)) {
                            arrayList5.add(fj6.L0(2131751687));
                            arrayList7.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList6.add(3);
                        }
                        if (oy2Var.l.a2(oy2Var.W)) {
                            h50.r(2131745842, arrayList5, arrayList7, valueOf5);
                            arrayList6.add(4);
                        }
                        boolean D0 = zz6.e0(oy2Var.r).D0(oy2Var.W);
                        if (!dc7.T2(oy2Var.W) && !dc7.S3(oy2Var.W)) {
                            if (D0) {
                                L0 = fj6.L0(2131751461);
                            } else if (zz6.e0(oy2Var.r).v() && dc7.I4(oy2Var.W)) {
                                L0 = fj6.L0(2131754367);
                            }
                            arrayList5.add(L0);
                            arrayList7.add(Integer.valueOf(D0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList6.add(5);
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        oy2Var.K = true;
                        oy2Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                            iArr[i10] = ((Integer) arrayList7.get(i10)).intValue();
                        }
                        fy2 fy2Var = new fy2(this, arrayList6, D0);
                        boolean a = oy2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        int i11 = 0;
                        while (i11 < arrayList5.size()) {
                            a8 c3 = r7.c(!a && i11 == 0, i11 == arrayList5.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout, ((Integer) arrayList7.get(i11)).intValue(), (CharSequence) arrayList5.get(i11), false, oy2Var.c0);
                            if (((Integer) arrayList6.get(i11)).intValue() == 4) {
                                c3.c(yle.k7, yle.j7);
                            }
                            c3.setTag(Integer.valueOf(i11));
                            c3.setOnClickListener(fy2Var);
                            i11++;
                        }
                        jy2 jy2Var = new jy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        oy2Var.k = jy2Var;
                        jy2Var.e = true;
                        jy2Var.c = (short) 150;
                        jy2Var.g = true;
                        jy2Var.setOutsideTouchable(true);
                        oy2Var.k.setClippingEnabled(true);
                        oy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        oy2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                        oy2Var.k.setInputMethodMode(2);
                        oy2Var.k.getContentView().setFocusableInTouchMode(true);
                        ex5 ex5Var3 = oy2Var.q;
                        int min4 = (Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - (ex5Var3.d + ex5Var3.b)) - nm.M(40.0f)) / 2;
                        int M2 = (int) ((nm.M(24.0f) - oy2Var.e) + ((int) (oy2Var.e + Math.max(r0 + min4 + (oy2Var.G != null ? nm.M(40.0f) : 0), ((oy2Var.z.getHeight() - r2) - oy2Var.I) / 2) + min4)));
                        oy2Var.k.showAtLocation(oy2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        m8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            oy2Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f2 = oy2Var.e;
                        if (f2 != 0.0f) {
                            oy2Var.f = f2;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b3 = 1;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ey2
                                public final /* synthetic */ ly2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b3;
                                    ly2 ly2Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            oy2 oy2Var2 = ly2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            oy2Var2.g = floatValue;
                                            float f22 = oy2Var2.f;
                                            oy2Var2.e = sh4.z(0.0f, f22, floatValue, f22);
                                            oy2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            oy2 oy2Var3 = ly2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            oy2Var3.g = floatValue2;
                                            float f3 = oy2Var3.f;
                                            oy2Var3.e = sh4.z(0.0f, f3, floatValue2, f3);
                                            oy2Var3.z.invalidate();
                                            break;
                                        default:
                                            oy2 oy2Var4 = ly2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            oy2Var4.g = floatValue3;
                                            float f4 = oy2Var4.f;
                                            oy2Var4.e = sh4.z(0.0f, f4, floatValue3, f4);
                                            oy2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(i63.f);
                            ofFloat2.start();
                        }
                    } else if (oy2Var.l != null) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        if (oy2Var.l.v(oy2Var.V) && !oy2Var.l.e()) {
                            h50.r(2131745146, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        if (oy2Var.l.v(oy2Var.V) && !oy2Var.l.e()) {
                            h50.r(2131745106, arrayList8, arrayList10, valueOf3);
                            arrayList9.add(4);
                        }
                        if (oy2Var.l.b()) {
                            h50.r(2131745389, arrayList8, arrayList10, valueOf2);
                            arrayList9.add(3);
                        }
                        TLRPC.Document document = oy2Var.W;
                        if (document != null && oy2Var.l.i(document)) {
                            arrayList9.add(oq1.m(2131754478, arrayList8, R.drawable.outline_caption_24, arrayList10, 11));
                        }
                        if (oy2Var.W != null) {
                            zz6 e0 = zz6.e0(oy2Var.r);
                            TLRPC.Document document2 = oy2Var.W;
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
                                arrayList8.add(fj6.Y(2131751521, "Delete", new Object[0]));
                                arrayList10.add(valueOf5);
                                arrayList9.add(1);
                            } else {
                                arrayList8.add(fj6.Y(2131745459, "SaveToGIFs", new Object[0]));
                                arrayList10.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList9.add(2);
                            }
                        } else {
                            z = false;
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        oy2Var.K = true;
                        oy2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        hd1 hd1Var = new hd1((Object) this, (Object) arrayList9, (byte) 25);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, oy2Var.c0);
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(hd1Var);
                            if (z && i14 == arrayList8.size() - 1) {
                                c4.c(yle.k7, yle.j7);
                            }
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        ky2 ky2Var = new ky2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        oy2Var.k = ky2Var;
                        ky2Var.e = true;
                        ky2Var.c = (short) 150;
                        ky2Var.g = true;
                        ky2Var.setOutsideTouchable(true);
                        oy2Var.k.setClippingEnabled(true);
                        oy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        oy2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                        oy2Var.k.setInputMethodMode(2);
                        oy2Var.k.getContentView().setFocusableInTouchMode(true);
                        ex5 ex5Var4 = oy2Var.q;
                        int min5 = (Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - (ex5Var4.d + ex5Var4.b)) - nm.M(40.0f)) / 2;
                        int M3 = (int) ((nm.M(24.0f) - oy2Var.e) + ((int) (oy2Var.e + Math.max(r0 + min5 + (oy2Var.G != null ? nm.M(40.0f) : 0), ((oy2Var.z.getHeight() - r2) - oy2Var.I) / 2) + min5)));
                        i3 = 0;
                        oy2Var.k.showAtLocation(oy2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        try {
                            oy2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = oy2Var.e;
                        if (f3 != 0.0f) {
                            oy2Var.f = f3;
                            final byte b4 = 2;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ey2
                                public final /* synthetic */ ly2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b4;
                                    ly2 ly2Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            oy2 oy2Var2 = ly2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            oy2Var2.g = floatValue;
                                            float f22 = oy2Var2.f;
                                            oy2Var2.e = sh4.z(0.0f, f22, floatValue, f22);
                                            oy2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            oy2 oy2Var3 = ly2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            oy2Var3.g = floatValue2;
                                            float f32 = oy2Var3.f;
                                            oy2Var3.e = sh4.z(0.0f, f32, floatValue2, f32);
                                            oy2Var3.z.invalidate();
                                            break;
                                        default:
                                            oy2 oy2Var4 = ly2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            oy2Var4.g = floatValue3;
                                            float f4 = oy2Var4.f;
                                            oy2Var4.e = sh4.z(0.0f, f4, floatValue3, f4);
                                            oy2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(i63.f);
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
                    if (dc7.k4(oy2Var.W) && !t9f.h(j5.a(oy2Var.r).a).p()) {
                        if (oy2Var.O == null) {
                            tu8 tu8Var = new tu8(oy2Var.z.getContext(), oy2Var.c0);
                            oy2Var.O = tu8Var;
                            oy2Var.z.addView(tu8Var, euh.c(-1.0f, -1));
                            oy2Var.O.setOnClickListener(new cy2(oy2Var, null == true ? 1 : 0));
                            z2 = true;
                            oy2Var.O.b.y.setOnClickListener(new cy2(oy2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        nm.Y3(oy2Var.O, false, 1.0f, z2, false);
                        nm.W3(oy2Var.O, z2);
                        oy2Var.O.setTranslationY(0.0f);
                        oy2Var.K = true;
                        oy2Var.z.invalidate();
                        try {
                            oy2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean D02 = zz6.e0(oy2Var.r).D0(oy2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    my2 my2Var9 = oy2Var.l;
                    if (my2Var9 != null) {
                        if (my2Var9.v(oy2Var.V) && !oy2Var.l.e()) {
                            h50.u(null, 2131745111, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!oy2Var.l.v(oy2Var.V) || oy2Var.l.e()) {
                            str = null;
                        } else {
                            str = null;
                            h50.u(null, 2131745106, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (oy2Var.l.b()) {
                            h50.u(str, 2131745389, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (oy2Var.l.m()) {
                            h50.u(str, 2131748869, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!dc7.S3(oy2Var.W)) {
                        if (!D02) {
                            i4 = (zz6.e0(oy2Var.r).v() && dc7.I4(oy2Var.W)) ? 2131754367 : 2131751461;
                        }
                        arrayList11.add(fj6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(D02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    my2 my2Var10 = oy2Var.l;
                    if (my2Var10 != null && (oacVar = oy2Var.a0) != null && !(oacVar instanceof vac) && my2Var10.m2()) {
                        arrayList11.add(fj6.a0(null, null, 2131742959, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (oy2Var.p) {
                        h50.u(null, 2131751460, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (oy2Var.a0 != null && oy2Var.W != null) {
                        TLRPC.TL_messages_stickerSet o0 = zz6.e0(oy2Var.r).o0(oy2Var.a0, true);
                        if (o0 != null && (my2Var2 = oy2Var.l) != null && my2Var2.F0()) {
                            TLRPC.StickerSet stickerSet = o0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                h50.t(null, 2131751146, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (o0 != null && o0.set.creator && (my2Var = oy2Var.l) != null && my2Var.i1()) {
                            h50.u(null, 2131751418, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    oy2Var.K = true;
                    oy2Var.z.invalidate();
                    hy2 hy2Var = new hy2(this, arrayList12, D02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    oy2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, oy2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(hy2Var);
                        int i16 = i9;
                        if (((Integer) arrayList12.get(i15)).intValue() == i16) {
                            int i17 = yle.k7;
                            c5.c(i17, i17);
                            c5.i(0.1f, i17);
                        }
                        i15++;
                        i9 = i16;
                        actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    iy2 iy2Var = new iy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    oy2Var.k = iy2Var;
                    iy2Var.e = true;
                    iy2Var.c = (short) 100;
                    iy2Var.g = true;
                    iy2Var.setOutsideTouchable(true);
                    oy2Var.k.setClippingEnabled(true);
                    oy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    oy2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                    oy2Var.k.setInputMethodMode(2);
                    oy2Var.k.getContentView().setFocusableInTouchMode(true);
                    ex5 ex5Var5 = oy2Var.q;
                    int i18 = ex5Var5.d + ex5Var5.b;
                    if (oy2Var.V == 1) {
                        min = Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - i18) - nm.M(40.0f);
                    } else {
                        boolean z4 = oy2Var.S;
                        p8a p8aVar = oy2Var.z;
                        min = (int) (z4 ? Math.min(p8aVar.getWidth(), oy2Var.z.getHeight() - i18) - nm.O(40.0f) : Math.min(p8aVar.getWidth(), oy2Var.z.getHeight() - i18) / 1.8f);
                    }
                    int M4 = nm.M(24.0f) + ((int) (oy2Var.e + Math.max(r0 + r2 + (oy2Var.G != null ? nm.M(40.0f) : 0), ((oy2Var.z.getHeight() - i18) - oy2Var.I) / 2) + (min / 2)));
                    if (oy2Var.S) {
                        M4 += nm.M(24.0f);
                    }
                    oy2Var.k.showAtLocation(oy2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        oy2Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, oy2Var.c0, oy2Var.z.getContext());
        ule uleVar2 = null;
        in0 c6 = kn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(awg.k(oy2Var.c0));
        nu8.s(c6, nm.M(12.0f), 8.0f);
        c6.V.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = oy2Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }
}
