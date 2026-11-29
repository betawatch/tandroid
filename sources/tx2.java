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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class tx2 implements Runnable {
    public final /* synthetic */ xx2 a;

    public tx2(xx2 xx2Var) {
        this.a = xx2Var;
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
        vx2 vx2Var;
        vx2 vx2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i5;
        String str;
        boolean z2;
        int i6;
        srb srbVar;
        byte b;
        bw5 J;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        xx2 xx2Var = this.a;
        lm0 lm0Var = xx2Var.t;
        if (xx2Var.w == null || xx2Var.m) {
            return;
        }
        xx2Var.R = true;
        vx2 vx2Var3 = xx2Var.l;
        if (vx2Var3 != null && (J = vx2Var3.J(xx2Var.z)) != null) {
            J.R(lm0Var, swd.k(xx2Var.c0), true);
            J.t = false;
            J.Z();
            J.p = new rd2(this, (byte) 18);
            ViewGroup viewGroup = J.A;
            ox2 ox2Var = new ox2(this, viewGroup);
            xx2Var.k = ox2Var;
            ox2Var.e = true;
            ox2Var.c = (short) 150;
            ox2Var.g = true;
            ox2Var.setOutsideTouchable(true);
            xx2Var.k.setClippingEnabled(true);
            xx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            xx2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
            xx2Var.k.setInputMethodMode(2);
            xx2Var.k.getContentView().setFocusableInTouchMode(true);
            gs5 gs5Var = xx2Var.q;
            int min2 = (Math.min(xx2Var.z.getWidth(), xx2Var.z.getHeight() - (gs5Var.d + gs5Var.b)) - hm.L(40.0f)) / 2;
            int L = (int) ((hm.L(24.0f) - xx2Var.e) + ((int) (xx2Var.e + Math.max(r2 + min2 + (xx2Var.G != null ? hm.L(40.0f) : 0), ((xx2Var.z.getHeight() - r3) - xx2Var.I) / 2) + min2)));
            xx2Var.k.showAtLocation(xx2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), L);
            try {
                xx2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = xx2Var.e;
            if (f != 0.0f) {
                xx2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mx2
                    public final /* synthetic */ tx2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        tx2 tx2Var = this.b;
                        switch (b3) {
                            case 0:
                                xx2 xx2Var2 = tx2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xx2Var2.g = floatValue;
                                float f2 = xx2Var2.f;
                                xx2Var2.e = te4.A(0.0f, f2, floatValue, f2);
                                xx2Var2.z.invalidate();
                                break;
                            case 1:
                                xx2 xx2Var3 = tx2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xx2Var3.g = floatValue2;
                                float f3 = xx2Var3.f;
                                xx2Var3.e = te4.A(0.0f, f3, floatValue2, f3);
                                xx2Var3.z.invalidate();
                                break;
                            default:
                                xx2 xx2Var4 = tx2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                xx2Var4.g = floatValue3;
                                float f4 = xx2Var4.f;
                                xx2Var4.e = te4.A(0.0f, f4, floatValue3, f4);
                                xx2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(r53.f);
                ofFloat.start();
            }
            xx2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (xx2Var.V != 3) {
            vx2 vx2Var4 = xx2Var.l;
            if (vx2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = vx2Var4.d();
                TLRPC.PollAnswer g = xx2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters E1 = s67.E1(d, g.option);
                    if (E1 != null && E1.voters > 0) {
                        s67.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, xx2Var.c0, xx2Var.z.getContext());
            wqb wqbVar = null;
            jm0 c = lm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(swd.k(xx2Var.c0));
            um8.r(c, hm.L(12.0f), 8.0f);
            c.S.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = xx2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = xx2Var.T;
                int i7 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    vx2 vx2Var5 = xx2Var.l;
                    if (vx2Var5 == null || !vx2Var5.z()) {
                        if (xx2Var.l.v()) {
                            b10.t(null, 2131745284, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        b10.s(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        b10.s(null, 2131745220, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                vx2 vx2Var6 = xx2Var.l;
                if (vx2Var6 == null || !vx2Var6.z()) {
                    vx2 vx2Var7 = xx2Var.l;
                    arrayList.add(nd6.M0((vx2Var7 == null || !vx2Var7.M()) ? 2131754363 : 2131744474, null));
                    vx2 vx2Var8 = xx2Var.l;
                    if (vx2Var8 != null && vx2Var8.M()) {
                        i7 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i7));
                    arrayList2.add(2);
                }
                a8 a8Var = new a8(0, xx2Var.c0, xx2Var.w, true, false);
                a8Var.setItemHeight(44);
                a8Var.j(nd6.M0(2131753717, null), R.drawable.msg_arrow_back, null);
                a8Var.getTextView().setPadding(nd6.a0 ? 0 : hm.L(40.0f), 0, nd6.a0 ? hm.L(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(xx2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(xx2Var.z.getContext());
                asb.h(brb.G8, xx2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (xx2Var.w == null) {
                    srbVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(xx2Var.r).sendRequest(tL_messages_getMyStickers, new fo0((Object) xx2Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    srbVar = new srb(xx2Var.w, wqbVar, (byte) 4);
                    srbVar.setLayoutManager(new v66());
                    b = 1;
                    srbVar.i(new ks(arrayList4, b));
                    srbVar.setAdapter(new ux2(xx2Var, arrayList4));
                }
                srbVar.setOnItemClickListener(new u(this, (byte) 17));
                frameLayout.addView(a8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new j8(xx2Var.z.getContext(), xx2Var.c0), dve.o(-1, 8));
                boolean z3 = b;
                ni niVar = new ni(this, arrayList2, srbVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i8)).intValue(), (CharSequence) arrayList.get(i8), false, xx2Var.c0);
                    c2.setTag(Integer.valueOf(i8));
                    c2.setOnClickListener(niVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(srbVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - hm.L(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new dp1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                gs5 gs5Var2 = xx2Var.q;
                int i9 = gs5Var2.d + gs5Var2.b;
                int min3 = ((int) (Math.min(xx2Var.z.getWidth(), xx2Var.z.getHeight() - i9) / 1.8f)) / 2;
                xx2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, dve.d(-2, -2.0f, 49, 0.0f, (hm.L(84.0f) + ((int) ((xx2Var.e + Math.max(r0 + min3, ((xx2Var.z.getHeight() - i9) - xx2Var.I) / 2)) + min3))) / hm.p, 0.0f, 0.0f));
                xx2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-hm.L(12.0f));
                xx2Var.L.setAlpha(0.0f);
                xx2Var.L.setScaleX(0.8f);
                xx2Var.L.setScaleY(0.8f);
                xx2Var.L.setPivotY(0.0f);
                xx2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                xx2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r53.h).start();
                if (xx2Var.P == null) {
                    d31 d31Var = new d31(xx2Var, xx2Var.z.getContext(), aec.t0, xx2Var.c0);
                    xx2Var.P = d31Var;
                    d31Var.O0 = z3;
                    d31Var.setPadding(0, hm.L(22.0f), 0, hm.L(22.0f));
                    xx2Var.P.setClipChildren(false);
                    xx2Var.P.setClipToPadding(false);
                    xx2Var.P.setVisibility(0);
                    xx2Var.P.setHint(nd6.M0(2131744473, null));
                    xx2Var.P.setBubbleOffset(-hm.L(105.0f));
                    xx2Var.P.setMiniBubblesOffset(-hm.L(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(xx2Var.z.getContext());
                    xx2Var.Q = frameLayout2;
                    frameLayout2.addView(xx2Var.P, dve.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    xx2Var.z.addView(xx2Var.Q, dve.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                xx2Var.P.setSelectedEmojis(xx2Var.o);
                xx2Var.P.setDelegate(new jx2(xx2Var));
                xx2Var.P.m(null, null, false);
                xx2Var.Q.setScaleY(0.6f);
                xx2Var.Q.setScaleX(0.6f);
                xx2Var.Q.setAlpha(0.0f);
                hm.d3(new ix2(xx2Var, (byte) 2), 10L);
                xx2Var.K = true;
                xx2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                i4 = 0;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                if (i2 != 0) {
                    if (i2 != 2 || xx2Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        i3 = 0;
                        if (xx2Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (xx2Var.l.j(xx2Var.V) && !xx2Var.l.c()) {
                                bq1.p(2131745319, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (xx2Var.l.j(xx2Var.V) && !xx2Var.l.c()) {
                                bq1.p(2131745279, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (xx2Var.l.b()) {
                                bq1.p(2131745556, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = xx2Var.W;
                            if (document != null && xx2Var.l.e(document)) {
                                arrayList6.add(bq1.l(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (xx2Var.W != null) {
                                iu6 d0 = iu6.d0(xx2Var.r);
                                TLRPC.Document document2 = xx2Var.W;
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
                                    arrayList5.add(nd6.Y(2131751531, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(nd6.Y(2131745626, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            xx2Var.K = true;
                            xx2Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            tc1 tc1Var = new tc1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, xx2Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(tc1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(brb.q7, brb.p7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            sx2 sx2Var = new sx2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            xx2Var.k = sx2Var;
                            sx2Var.e = true;
                            sx2Var.c = (short) 150;
                            sx2Var.g = true;
                            sx2Var.setOutsideTouchable(true);
                            xx2Var.k.setClippingEnabled(true);
                            xx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            xx2Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                            xx2Var.k.setInputMethodMode(2);
                            xx2Var.k.getContentView().setFocusableInTouchMode(true);
                            gs5 gs5Var3 = xx2Var.q;
                            int min4 = (Math.min(xx2Var.z.getWidth(), xx2Var.z.getHeight() - (gs5Var3.d + gs5Var3.b)) - hm.L(40.0f)) / 2;
                            int L2 = (int) ((hm.L(24.0f) - xx2Var.e) + ((int) (xx2Var.e + Math.max(r0 + min4 + (xx2Var.G != null ? hm.L(40.0f) : 0), ((xx2Var.z.getHeight() - r2) - xx2Var.I) / 2) + min4)));
                            i4 = 0;
                            xx2Var.k.showAtLocation(xx2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), L2);
                            try {
                                xx2Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = xx2Var.e;
                            if (f2 != 0.0f) {
                                xx2Var.f = f2;
                                final byte b4 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mx2
                                    public final /* synthetic */ tx2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b32 = b4;
                                        tx2 tx2Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                xx2 xx2Var2 = tx2Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                xx2Var2.g = floatValue;
                                                float f22 = xx2Var2.f;
                                                xx2Var2.e = te4.A(0.0f, f22, floatValue, f22);
                                                xx2Var2.z.invalidate();
                                                break;
                                            case 1:
                                                xx2 xx2Var3 = tx2Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                xx2Var3.g = floatValue2;
                                                float f3 = xx2Var3.f;
                                                xx2Var3.e = te4.A(0.0f, f3, floatValue2, f3);
                                                xx2Var3.z.invalidate();
                                                break;
                                            default:
                                                xx2 xx2Var4 = tx2Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                xx2Var4.g = floatValue3;
                                                float f4 = xx2Var4.f;
                                                xx2Var4.e = te4.A(0.0f, f4, floatValue3, f4);
                                                xx2Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(r53.f);
                                ofFloat2.start();
                            }
                        }
                    } else {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        if (xx2Var.l.j(xx2Var.V)) {
                            bq1.p(2131745322, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean T = xx2Var.l.T(xx2Var.W);
                        if (T != null) {
                            if (T.booleanValue()) {
                                bq1.p(2131745242, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                bq1.p(2131745983, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (xx2Var.l.D(xx2Var.W)) {
                            arrayList8.add(nd6.L0(2131751697));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (xx2Var.l.R(xx2Var.W)) {
                            bq1.p(2131746006, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean C0 = iu6.d0(xx2Var.r).C0(xx2Var.W);
                        if (!s67.H2(xx2Var.W) && !s67.E3(xx2Var.W)) {
                            if (C0) {
                                L0 = nd6.L0(2131751471);
                            } else if (iu6.d0(xx2Var.r).u() && s67.u4(xx2Var.W)) {
                                L0 = nd6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        xx2Var.K = true;
                        xx2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        nx2 nx2Var = new nx2(this, arrayList9, C0);
                        boolean a = xx2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            a8 c4 = r7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, xx2Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(brb.q7, brb.p7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(nx2Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        rx2 rx2Var = new rx2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        xx2Var.k = rx2Var;
                        rx2Var.e = true;
                        rx2Var.c = (short) 150;
                        rx2Var.g = true;
                        rx2Var.setOutsideTouchable(true);
                        xx2Var.k.setClippingEnabled(true);
                        xx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        xx2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                        xx2Var.k.setInputMethodMode(2);
                        xx2Var.k.getContentView().setFocusableInTouchMode(true);
                        gs5 gs5Var4 = xx2Var.q;
                        int min5 = (Math.min(xx2Var.z.getWidth(), xx2Var.z.getHeight() - (gs5Var4.d + gs5Var4.b)) - hm.L(40.0f)) / 2;
                        int L3 = (int) ((hm.L(24.0f) - xx2Var.e) + ((int) (xx2Var.e + Math.max(r0 + min5 + (xx2Var.G != null ? hm.L(40.0f) : 0), ((xx2Var.z.getHeight() - r2) - xx2Var.I) / 2) + min5)));
                        m8 m8Var = xx2Var.k;
                        su suVar = xx2Var.z;
                        i3 = 0;
                        m8Var.showAtLocation(suVar, 0, (int) ((suVar.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), L3);
                        m8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            xx2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = xx2Var.e;
                        if (f3 != 0.0f) {
                            xx2Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b5 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: mx2
                                public final /* synthetic */ tx2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    tx2 tx2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            xx2 xx2Var2 = tx2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            xx2Var2.g = floatValue;
                                            float f22 = xx2Var2.f;
                                            xx2Var2.e = te4.A(0.0f, f22, floatValue, f22);
                                            xx2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            xx2 xx2Var3 = tx2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            xx2Var3.g = floatValue2;
                                            float f32 = xx2Var3.f;
                                            xx2Var3.e = te4.A(0.0f, f32, floatValue2, f32);
                                            xx2Var3.z.invalidate();
                                            break;
                                        default:
                                            xx2 xx2Var4 = tx2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            xx2Var4.g = floatValue3;
                                            float f4 = xx2Var4.f;
                                            xx2Var4.e = te4.A(0.0f, f4, floatValue3, f4);
                                            xx2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(r53.f);
                            ofFloat3.start();
                        }
                    }
                    i4 = i3;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (s67.W3(xx2Var.W) && !aec.h(k5.a(xx2Var.r).a).p()) {
                        if (xx2Var.O == null) {
                            zm8 zm8Var = new zm8(xx2Var.z.getContext(), xx2Var.c0);
                            xx2Var.O = zm8Var;
                            xx2Var.z.addView(zm8Var, dve.c(-1.0f, -1));
                            xx2Var.O.setOnClickListener(new kx2(xx2Var, b3));
                            z2 = true;
                            xx2Var.O.b.w.setOnClickListener(new kx2(xx2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        hm.T3(xx2Var.O, false, 1.0f, z2, false);
                        hm.R3(xx2Var.O, z2);
                        xx2Var.O.setTranslationY(0.0f);
                        xx2Var.K = true;
                        xx2Var.z.invalidate();
                        try {
                            xx2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean C02 = iu6.d0(xx2Var.r).C0(xx2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    vx2 vx2Var9 = xx2Var.l;
                    if (vx2Var9 != null) {
                        if (vx2Var9.j(xx2Var.V) && !xx2Var.l.c()) {
                            b10.t(null, 2131745284, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!xx2Var.l.j(xx2Var.V) || xx2Var.l.c()) {
                            str = null;
                        } else {
                            str = null;
                            b10.t(null, 2131745279, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (xx2Var.l.b()) {
                            b10.t(str, 2131745556, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (xx2Var.l.f()) {
                            b10.t(str, 2131748949, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!s67.E3(xx2Var.W)) {
                        if (!C02) {
                            i5 = (iu6.d0(xx2Var.r).u() && s67.u4(xx2Var.W)) ? 2131754367 : 2131751471;
                        }
                        arrayList11.add(nd6.M0(i5, null));
                        arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    vx2 vx2Var10 = xx2Var.l;
                    if (vx2Var10 != null && (inputStickerSet = xx2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && vx2Var10.U()) {
                        arrayList11.add(nd6.a0(null, null, 2131743168, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (xx2Var.p) {
                        b10.t(null, 2131751470, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (xx2Var.a0 != null && xx2Var.W != null) {
                        TLRPC.TL_messages_stickerSet n0 = iu6.d0(xx2Var.r).n0(xx2Var.a0, true);
                        if (n0 != null && (vx2Var2 = xx2Var.l) != null && vx2Var2.B()) {
                            TLRPC.StickerSet stickerSet = n0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                b10.s(null, 2131751156, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (n0 != null && n0.set.creator && (vx2Var = xx2Var.l) != null && vx2Var.I()) {
                            b10.t(null, 2131751428, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    xx2Var.K = true;
                    xx2Var.z.invalidate();
                    px2 px2Var = new px2(this, arrayList12, C02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    xx2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, xx2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(px2Var);
                        if (((Integer) arrayList12.get(i15)).intValue() == 8) {
                            int i16 = brb.q7;
                            c5.c(i16, i16);
                            c5.h(0.1f, i16);
                        }
                        i15++;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    qx2 qx2Var = new qx2(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    xx2Var.k = qx2Var;
                    qx2Var.e = true;
                    qx2Var.c = (short) 100;
                    qx2Var.g = true;
                    qx2Var.setOutsideTouchable(true);
                    xx2Var.k.setClippingEnabled(true);
                    xx2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    xx2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                    xx2Var.k.setInputMethodMode(2);
                    xx2Var.k.getContentView().setFocusableInTouchMode(true);
                    gs5 gs5Var5 = xx2Var.q;
                    int i17 = gs5Var5.d + gs5Var5.b;
                    if (xx2Var.V == 1) {
                        min = Math.min(xx2Var.z.getWidth(), xx2Var.z.getHeight() - i17) - hm.L(40.0f);
                    } else {
                        boolean z4 = xx2Var.S;
                        su suVar2 = xx2Var.z;
                        min = (int) (z4 ? Math.min(suVar2.getWidth(), xx2Var.z.getHeight() - i17) - hm.N(40.0f) : Math.min(suVar2.getWidth(), xx2Var.z.getHeight() - i17) / 1.8f);
                    }
                    int L4 = hm.L(24.0f) + ((int) (xx2Var.e + Math.max(r0 + r2 + (xx2Var.G != null ? hm.L(40.0f) : 0), ((xx2Var.z.getHeight() - i17) - xx2Var.I) / 2) + (min / 2)));
                    if (xx2Var.S) {
                        L4 += hm.L(24.0f);
                    }
                    i4 = 0;
                    xx2Var.k.showAtLocation(xx2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), L4);
                    try {
                        xx2Var.z.performHapticFeedback(0);
                    } catch (Exception unused5) {
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout10;
                }
            }
            i6 = i4;
            while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
                View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(i6);
                if (childAt instanceof a8) {
                    ((a8) childAt).n(i6 == 0 ? 1 : i4, i6 == actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() + (-1) ? 1 : i4);
                }
                i6++;
            }
        }
        i = 1;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, xx2Var.c0, xx2Var.z.getContext());
        wqb wqbVar2 = null;
        jm0 c6 = lm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(swd.k(xx2Var.c0));
        um8.r(c6, hm.L(12.0f), 8.0f);
        c6.S.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = xx2Var.V;
        if (i2 != 3) {
        }
        i6 = i4;
        while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
