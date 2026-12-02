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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class rx2 implements Runnable {
    public final /* synthetic */ vx2 a;

    public rx2(vx2 vx2Var) {
        this.a = vx2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0d09  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        int i3;
        boolean z;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        int i4;
        String L0;
        int min;
        tx2 tx2Var;
        tx2 tx2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i5;
        String str;
        boolean z2;
        int i6;
        utb utbVar;
        byte b;
        hx5 J;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        vx2 vx2Var = this.a;
        wl0 wl0Var = vx2Var.t;
        if (vx2Var.w == null || vx2Var.m) {
            return;
        }
        vx2Var.R = true;
        tx2 tx2Var3 = vx2Var.l;
        if (tx2Var3 != null && (J = tx2Var3.J(vx2Var.z)) != null) {
            J.T(wl0Var, izd.k(vx2Var.c0), true);
            J.t = false;
            J.b0();
            J.p = new od2(this, (byte) 18);
            ViewGroup viewGroup = J.F;
            mx2 mx2Var = new mx2(this, viewGroup);
            vx2Var.k = mx2Var;
            mx2Var.e = true;
            mx2Var.c = (short) 150;
            mx2Var.g = true;
            mx2Var.setOutsideTouchable(true);
            vx2Var.k.setClippingEnabled(true);
            vx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            vx2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
            vx2Var.k.setInputMethodMode(2);
            vx2Var.k.getContentView().setFocusableInTouchMode(true);
            kt5 kt5Var = vx2Var.q;
            int min2 = (Math.min(vx2Var.z.getWidth(), vx2Var.z.getHeight() - (kt5Var.d + kt5Var.b)) - gl.M(40.0f)) / 2;
            int M = (int) ((gl.M(24.0f) - vx2Var.e) + ((int) (vx2Var.e + Math.max(r2 + min2 + (vx2Var.G != null ? gl.M(40.0f) : 0), ((vx2Var.z.getHeight() - r3) - vx2Var.I) / 2) + min2)));
            vx2Var.k.showAtLocation(vx2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                vx2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = vx2Var.e;
            if (f != 0.0f) {
                vx2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kx2
                    public final /* synthetic */ rx2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        rx2 rx2Var = this.b;
                        switch (b3) {
                            case 0:
                                vx2 vx2Var2 = rx2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                vx2Var2.g = floatValue;
                                float f2 = vx2Var2.f;
                                vx2Var2.e = nf4.A(0.0f, f2, floatValue, f2);
                                vx2Var2.z.invalidate();
                                break;
                            case 1:
                                vx2 vx2Var3 = rx2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                vx2Var3.g = floatValue2;
                                float f3 = vx2Var3.f;
                                vx2Var3.e = nf4.A(0.0f, f3, floatValue2, f3);
                                vx2Var3.z.invalidate();
                                break;
                            default:
                                vx2 vx2Var4 = rx2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                vx2Var4.g = floatValue3;
                                float f4 = vx2Var4.f;
                                vx2Var4.e = nf4.A(0.0f, f4, floatValue3, f4);
                                vx2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(q53.f);
                ofFloat.start();
            }
            vx2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (vx2Var.V != 3) {
            tx2 tx2Var4 = vx2Var.l;
            if (tx2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = tx2Var4.d();
                TLRPC.PollAnswer g = vx2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters E1 = z77.E1(d, g.option);
                    if (E1 != null && E1.voters > 0) {
                        z77.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, vx2Var.c0, vx2Var.z.getContext());
            atb atbVar = null;
            ul0 c = wl0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(izd.k(vx2Var.c0));
            zo8.r(c, gl.M(12.0f), 8.0f);
            c.S.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = vx2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = vx2Var.T;
                int i7 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    tx2 tx2Var5 = vx2Var.l;
                    if (tx2Var5 == null || !tx2Var5.y()) {
                        if (vx2Var.l.t()) {
                            m00.t(null, 2131745303, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        m00.s(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        m00.s(null, 2131745239, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                tx2 tx2Var6 = vx2Var.l;
                if (tx2Var6 == null || !tx2Var6.y()) {
                    tx2 tx2Var7 = vx2Var.l;
                    arrayList.add(ue6.M0((tx2Var7 == null || !tx2Var7.M()) ? 2131754363 : 2131744493, null));
                    tx2 tx2Var8 = vx2Var.l;
                    if (tx2Var8 != null && tx2Var8.M()) {
                        i7 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i7));
                    arrayList2.add(2);
                }
                a8 a8Var = new a8(0, vx2Var.c0, vx2Var.w, true, false);
                a8Var.setItemHeight(44);
                a8Var.j(ue6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                a8Var.getTextView().setPadding(ue6.a0 ? 0 : gl.M(40.0f), 0, ue6.a0 ? gl.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(vx2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(vx2Var.z.getContext());
                cub.h(etb.G8, vx2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (vx2Var.w == null) {
                    utbVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(vx2Var.r).sendRequest(tL_messages_getMyStickers, new qn0((Object) vx2Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    utbVar = new utb(vx2Var.w, atbVar, (byte) 4);
                    utbVar.setLayoutManager(new a86());
                    b = 1;
                    utbVar.i(new jr(arrayList4, b));
                    utbVar.setAdapter(new sx2(vx2Var, arrayList4));
                }
                utbVar.setOnItemClickListener(new u(this, (byte) 16));
                frameLayout.addView(a8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new j8(vx2Var.z.getContext(), vx2Var.c0), vxe.o(-1, 8));
                boolean z3 = b;
                mh mhVar = new mh(this, arrayList2, utbVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i8)).intValue(), (CharSequence) arrayList.get(i8), false, vx2Var.c0);
                    c2.setTag(Integer.valueOf(i8));
                    c2.setOnClickListener(mhVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(utbVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - gl.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new ro1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                kt5 kt5Var2 = vx2Var.q;
                int i9 = kt5Var2.d + kt5Var2.b;
                int min3 = ((int) (Math.min(vx2Var.z.getWidth(), vx2Var.z.getHeight() - i9) / 1.8f)) / 2;
                vx2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, vxe.d(-2, -2.0f, 49, 0.0f, (gl.M(84.0f) + ((int) ((vx2Var.e + Math.max(r0 + min3, ((vx2Var.z.getHeight() - i9) - vx2Var.I) / 2)) + min3))) / gl.p, 0.0f, 0.0f));
                vx2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-gl.M(12.0f));
                vx2Var.L.setAlpha(0.0f);
                vx2Var.L.setScaleX(0.8f);
                vx2Var.L.setScaleY(0.8f);
                vx2Var.L.setPivotY(0.0f);
                vx2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                vx2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(q53.h).start();
                if (vx2Var.P == null) {
                    p21 p21Var = new p21(vx2Var, vx2Var.z.getContext(), dgc.t0, vx2Var.c0);
                    vx2Var.P = p21Var;
                    p21Var.O0 = z3;
                    p21Var.setPadding(0, gl.M(22.0f), 0, gl.M(22.0f));
                    vx2Var.P.setClipChildren(false);
                    vx2Var.P.setClipToPadding(false);
                    vx2Var.P.setVisibility(0);
                    vx2Var.P.setHint(ue6.M0(2131744492, null));
                    vx2Var.P.setBubbleOffset(-gl.M(105.0f));
                    vx2Var.P.setMiniBubblesOffset(-gl.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(vx2Var.z.getContext());
                    vx2Var.Q = frameLayout2;
                    frameLayout2.addView(vx2Var.P, vxe.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    vx2Var.z.addView(vx2Var.Q, vxe.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                vx2Var.P.setSelectedEmojis(vx2Var.o);
                vx2Var.P.setDelegate(new hx2(vx2Var));
                vx2Var.P.m(null, null, false);
                vx2Var.Q.setScaleY(0.6f);
                vx2Var.Q.setScaleX(0.6f);
                vx2Var.Q.setAlpha(0.0f);
                gl.e3(new gx2(vx2Var, (byte) 2), 10L);
                vx2Var.K = true;
                vx2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                i4 = 0;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                if (i2 != 0) {
                    if (i2 != 2 || vx2Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        i3 = 0;
                        if (vx2Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (vx2Var.l.j(vx2Var.V) && !vx2Var.l.c()) {
                                pp1.p(2131745338, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (vx2Var.l.j(vx2Var.V) && !vx2Var.l.c()) {
                                pp1.p(2131745298, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (vx2Var.l.b()) {
                                pp1.p(2131745575, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = vx2Var.W;
                            if (document != null && vx2Var.l.e(document)) {
                                arrayList6.add(pp1.l(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (vx2Var.W != null) {
                                nv6 d0 = nv6.d0(vx2Var.r);
                                TLRPC.Document document2 = vx2Var.W;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= d0.j0.size()) {
                                        z = false;
                                        break;
                                    }
                                    TLRPC.Document document3 = (TLRPC.Document) d0.j0.get(i10);
                                    if (document3.id == document2.id) {
                                        d0.j0.remove(i10);
                                        d0.j0.add(0, document3);
                                        z = true;
                                        break;
                                    }
                                    i10++;
                                }
                                if (z) {
                                    arrayList5.add(ue6.Y(2131751555, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(ue6.Y(2131745645, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            vx2Var.K = true;
                            vx2Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            fc1 fc1Var = new fc1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, vx2Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(fc1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(etb.q7, etb.p7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            qx2 qx2Var = new qx2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            vx2Var.k = qx2Var;
                            qx2Var.e = true;
                            qx2Var.c = (short) 150;
                            qx2Var.g = true;
                            qx2Var.setOutsideTouchable(true);
                            vx2Var.k.setClippingEnabled(true);
                            vx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            vx2Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                            vx2Var.k.setInputMethodMode(2);
                            vx2Var.k.getContentView().setFocusableInTouchMode(true);
                            kt5 kt5Var3 = vx2Var.q;
                            int min4 = (Math.min(vx2Var.z.getWidth(), vx2Var.z.getHeight() - (kt5Var3.d + kt5Var3.b)) - gl.M(40.0f)) / 2;
                            int M2 = (int) ((gl.M(24.0f) - vx2Var.e) + ((int) (vx2Var.e + Math.max(r0 + min4 + (vx2Var.G != null ? gl.M(40.0f) : 0), ((vx2Var.z.getHeight() - r2) - vx2Var.I) / 2) + min4)));
                            i4 = 0;
                            vx2Var.k.showAtLocation(vx2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M2);
                            try {
                                vx2Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = vx2Var.e;
                            if (f2 != 0.0f) {
                                vx2Var.f = f2;
                                final byte b4 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kx2
                                    public final /* synthetic */ rx2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b32 = b4;
                                        rx2 rx2Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                vx2 vx2Var2 = rx2Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                vx2Var2.g = floatValue;
                                                float f22 = vx2Var2.f;
                                                vx2Var2.e = nf4.A(0.0f, f22, floatValue, f22);
                                                vx2Var2.z.invalidate();
                                                break;
                                            case 1:
                                                vx2 vx2Var3 = rx2Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                vx2Var3.g = floatValue2;
                                                float f3 = vx2Var3.f;
                                                vx2Var3.e = nf4.A(0.0f, f3, floatValue2, f3);
                                                vx2Var3.z.invalidate();
                                                break;
                                            default:
                                                vx2 vx2Var4 = rx2Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                vx2Var4.g = floatValue3;
                                                float f4 = vx2Var4.f;
                                                vx2Var4.e = nf4.A(0.0f, f4, floatValue3, f4);
                                                vx2Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(q53.f);
                                ofFloat2.start();
                            }
                        }
                    } else {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        if (vx2Var.l.j(vx2Var.V)) {
                            pp1.p(2131745341, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean T = vx2Var.l.T(vx2Var.W);
                        if (T != null) {
                            if (T.booleanValue()) {
                                pp1.p(2131745261, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                pp1.p(2131746002, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (vx2Var.l.B(vx2Var.W)) {
                            arrayList8.add(ue6.L0(2131751721));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (vx2Var.l.R(vx2Var.W)) {
                            pp1.p(2131746025, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean C0 = nv6.d0(vx2Var.r).C0(vx2Var.W);
                        if (!z77.H2(vx2Var.W) && !z77.E3(vx2Var.W)) {
                            if (C0) {
                                L0 = ue6.L0(2131751495);
                            } else if (nv6.d0(vx2Var.r).u() && z77.u4(vx2Var.W)) {
                                L0 = ue6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        vx2Var.K = true;
                        vx2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        lx2 lx2Var = new lx2(this, arrayList9, C0);
                        boolean a = vx2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            a8 c4 = r7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, vx2Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(etb.q7, etb.p7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(lx2Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        px2 px2Var = new px2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        vx2Var.k = px2Var;
                        px2Var.e = true;
                        px2Var.c = (short) 150;
                        px2Var.g = true;
                        px2Var.setOutsideTouchable(true);
                        vx2Var.k.setClippingEnabled(true);
                        vx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        vx2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                        vx2Var.k.setInputMethodMode(2);
                        vx2Var.k.getContentView().setFocusableInTouchMode(true);
                        kt5 kt5Var4 = vx2Var.q;
                        int min5 = (Math.min(vx2Var.z.getWidth(), vx2Var.z.getHeight() - (kt5Var4.d + kt5Var4.b)) - gl.M(40.0f)) / 2;
                        int M3 = (int) ((gl.M(24.0f) - vx2Var.e) + ((int) (vx2Var.e + Math.max(r0 + min5 + (vx2Var.G != null ? gl.M(40.0f) : 0), ((vx2Var.z.getHeight() - r2) - vx2Var.I) / 2) + min5)));
                        m8 m8Var = vx2Var.k;
                        rt rtVar = vx2Var.z;
                        i3 = 0;
                        m8Var.showAtLocation(rtVar, 0, (int) ((rtVar.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        m8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            vx2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = vx2Var.e;
                        if (f3 != 0.0f) {
                            vx2Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b5 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: kx2
                                public final /* synthetic */ rx2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    rx2 rx2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            vx2 vx2Var2 = rx2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            vx2Var2.g = floatValue;
                                            float f22 = vx2Var2.f;
                                            vx2Var2.e = nf4.A(0.0f, f22, floatValue, f22);
                                            vx2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            vx2 vx2Var3 = rx2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            vx2Var3.g = floatValue2;
                                            float f32 = vx2Var3.f;
                                            vx2Var3.e = nf4.A(0.0f, f32, floatValue2, f32);
                                            vx2Var3.z.invalidate();
                                            break;
                                        default:
                                            vx2 vx2Var4 = rx2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            vx2Var4.g = floatValue3;
                                            float f4 = vx2Var4.f;
                                            vx2Var4.e = nf4.A(0.0f, f4, floatValue3, f4);
                                            vx2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(q53.f);
                            ofFloat3.start();
                        }
                    }
                    i4 = i3;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (z77.W3(vx2Var.W) && !dgc.h(k5.a(vx2Var.r).a).p()) {
                        if (vx2Var.O == null) {
                            ep8 ep8Var = new ep8(vx2Var.z.getContext(), vx2Var.c0);
                            vx2Var.O = ep8Var;
                            vx2Var.z.addView(ep8Var, vxe.c(-1.0f, -1));
                            vx2Var.O.setOnClickListener(new ix2(vx2Var, b3));
                            z2 = true;
                            vx2Var.O.b.w.setOnClickListener(new ix2(vx2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        gl.U3(vx2Var.O, false, 1.0f, z2, false);
                        gl.S3(vx2Var.O, z2);
                        vx2Var.O.setTranslationY(0.0f);
                        vx2Var.K = true;
                        vx2Var.z.invalidate();
                        try {
                            vx2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean C02 = nv6.d0(vx2Var.r).C0(vx2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    tx2 tx2Var9 = vx2Var.l;
                    if (tx2Var9 != null) {
                        if (tx2Var9.j(vx2Var.V) && !vx2Var.l.c()) {
                            m00.t(null, 2131745303, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!vx2Var.l.j(vx2Var.V) || vx2Var.l.c()) {
                            str = null;
                        } else {
                            str = null;
                            m00.t(null, 2131745298, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (vx2Var.l.b()) {
                            m00.t(str, 2131745575, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (vx2Var.l.f()) {
                            m00.t(str, 2131748973, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!z77.E3(vx2Var.W)) {
                        if (!C02) {
                            i5 = (nv6.d0(vx2Var.r).u() && z77.u4(vx2Var.W)) ? 2131754367 : 2131751495;
                        }
                        arrayList11.add(ue6.M0(i5, null));
                        arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    tx2 tx2Var10 = vx2Var.l;
                    if (tx2Var10 != null && (inputStickerSet = vx2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && tx2Var10.U()) {
                        arrayList11.add(ue6.a0(null, null, 2131743187, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (vx2Var.p) {
                        m00.t(null, 2131751494, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (vx2Var.a0 != null && vx2Var.W != null) {
                        TLRPC.TL_messages_stickerSet n0 = nv6.d0(vx2Var.r).n0(vx2Var.a0, true);
                        if (n0 != null && (tx2Var2 = vx2Var.l) != null && tx2Var2.A()) {
                            TLRPC.StickerSet stickerSet = n0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                m00.s(null, 2131751180, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (n0 != null && n0.set.creator && (tx2Var = vx2Var.l) != null && tx2Var.H()) {
                            m00.t(null, 2131751452, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    vx2Var.K = true;
                    vx2Var.z.invalidate();
                    nx2 nx2Var = new nx2(this, arrayList12, C02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    vx2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, vx2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(nx2Var);
                        if (((Integer) arrayList12.get(i15)).intValue() == 8) {
                            int i16 = etb.q7;
                            c5.c(i16, i16);
                            c5.h(0.1f, i16);
                        }
                        i15++;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    ox2 ox2Var = new ox2(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    vx2Var.k = ox2Var;
                    ox2Var.e = true;
                    ox2Var.c = (short) 100;
                    ox2Var.g = true;
                    ox2Var.setOutsideTouchable(true);
                    vx2Var.k.setClippingEnabled(true);
                    vx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    vx2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                    vx2Var.k.setInputMethodMode(2);
                    vx2Var.k.getContentView().setFocusableInTouchMode(true);
                    kt5 kt5Var5 = vx2Var.q;
                    int i17 = kt5Var5.d + kt5Var5.b;
                    if (vx2Var.V == 1) {
                        min = Math.min(vx2Var.z.getWidth(), vx2Var.z.getHeight() - i17) - gl.M(40.0f);
                    } else {
                        boolean z4 = vx2Var.S;
                        rt rtVar2 = vx2Var.z;
                        min = (int) (z4 ? Math.min(rtVar2.getWidth(), vx2Var.z.getHeight() - i17) - gl.O(40.0f) : Math.min(rtVar2.getWidth(), vx2Var.z.getHeight() - i17) / 1.8f);
                    }
                    int M4 = gl.M(24.0f) + ((int) (vx2Var.e + Math.max(r0 + r2 + (vx2Var.G != null ? gl.M(40.0f) : 0), ((vx2Var.z.getHeight() - i17) - vx2Var.I) / 2) + (min / 2)));
                    if (vx2Var.S) {
                        M4 += gl.M(24.0f);
                    }
                    i4 = 0;
                    vx2Var.k.showAtLocation(vx2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        vx2Var.z.performHapticFeedback(0);
                    } catch (Exception unused5) {
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout10;
                }
            }
            i6 = i4;
            while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
                View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(i6);
                if (childAt instanceof a8) {
                    ((a8) childAt).m(12, i6 == 0 ? 1 : i4, i6 == actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() + (-1) ? 1 : i4);
                }
                i6++;
            }
        }
        i = 1;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, vx2Var.c0, vx2Var.z.getContext());
        atb atbVar2 = null;
        ul0 c6 = wl0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(izd.k(vx2Var.c0));
        zo8.r(c6, gl.M(12.0f), 8.0f);
        c6.S.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = vx2Var.V;
        if (i2 != 3) {
        }
        i6 = i4;
        while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
