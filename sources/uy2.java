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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uy2 implements Runnable {
    public final /* synthetic */ yy2 a;

    public uy2(yy2 yy2Var) {
        this.a = yy2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0d08  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        String L0;
        int min;
        wy2 wy2Var;
        wy2 wy2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i4;
        String str;
        boolean z2;
        int i5;
        dxb dxbVar;
        byte b;
        wz5 I;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        yy2 yy2Var = this.a;
        sm0 sm0Var = yy2Var.t;
        if (yy2Var.w == null || yy2Var.m) {
            return;
        }
        yy2Var.R = true;
        wy2 wy2Var3 = yy2Var.l;
        if (wy2Var3 != null && (I = wy2Var3.I(yy2Var.z)) != null) {
            I.T(sm0Var, v2e.k(yy2Var.c0), true);
            I.t = false;
            I.b0();
            I.p = new ab2(this, (byte) 20);
            ViewGroup viewGroup = I.H;
            py2 py2Var = new py2(this, viewGroup);
            yy2Var.k = py2Var;
            py2Var.e = true;
            py2Var.c = (short) 150;
            py2Var.g = true;
            py2Var.setOutsideTouchable(true);
            yy2Var.k.setClippingEnabled(true);
            yy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            yy2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
            yy2Var.k.setInputMethodMode(2);
            yy2Var.k.getContentView().setFocusableInTouchMode(true);
            yv5 yv5Var = yy2Var.q;
            int min2 = (Math.min(yy2Var.z.getWidth(), yy2Var.z.getHeight() - (yv5Var.d + yv5Var.b)) - bm.M(40.0f)) / 2;
            int M = (int) ((bm.M(24.0f) - yy2Var.e) + ((int) (yy2Var.e + Math.max(r2 + min2 + (yy2Var.G != null ? bm.M(40.0f) : 0), ((yy2Var.z.getHeight() - r3) - yy2Var.I) / 2) + min2)));
            yy2Var.k.showAtLocation(yy2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                yy2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = yy2Var.e;
            if (f != 0.0f) {
                yy2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ny2
                    public final /* synthetic */ uy2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        uy2 uy2Var = this.b;
                        switch (b3) {
                            case 0:
                                yy2 yy2Var2 = uy2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yy2Var2.g = floatValue;
                                float f2 = yy2Var2.f;
                                yy2Var2.e = bh4.A(0.0f, f2, floatValue, f2);
                                yy2Var2.z.invalidate();
                                break;
                            case 1:
                                yy2 yy2Var3 = uy2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yy2Var3.g = floatValue2;
                                float f3 = yy2Var3.f;
                                yy2Var3.e = bh4.A(0.0f, f3, floatValue2, f3);
                                yy2Var3.z.invalidate();
                                break;
                            default:
                                yy2 yy2Var4 = uy2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                yy2Var4.g = floatValue3;
                                float f4 = yy2Var4.f;
                                yy2Var4.e = bh4.A(0.0f, f4, floatValue3, f4);
                                yy2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(t63.f);
                ofFloat.start();
            }
            yy2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (yy2Var.V != 3) {
            wy2 wy2Var4 = yy2Var.l;
            if (wy2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = wy2Var4.d();
                TLRPC.PollAnswer g = yy2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters F1 = pa7.F1(d, g.option);
                    if (F1 != null && F1.voters > 0) {
                        pa7.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, yy2Var.c0, yy2Var.z.getContext());
            iwb iwbVar = null;
            qm0 c = sm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(v2e.k(yy2Var.c0));
            js8.r(c, bm.M(12.0f), 8.0f);
            c.T.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = yy2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = yy2Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    wy2 wy2Var5 = yy2Var.l;
                    if (wy2Var5 == null || !wy2Var5.y()) {
                        if (yy2Var.l.t()) {
                            k10.t(null, 2131745252, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        k10.s(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        k10.s(null, 2131745188, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                wy2 wy2Var6 = yy2Var.l;
                if (wy2Var6 == null || !wy2Var6.y()) {
                    wy2 wy2Var7 = yy2Var.l;
                    arrayList.add(kh6.M0((wy2Var7 == null || !wy2Var7.M()) ? 2131754363 : 2131744439, null));
                    wy2 wy2Var8 = yy2Var.l;
                    if (wy2Var8 != null && wy2Var8.M()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b4 = 20;
                c8 c8Var = new c8(0, yy2Var.c0, yy2Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(kh6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(kh6.a0 ? 0 : bm.M(40.0f), 0, kh6.a0 ? bm.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(yy2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(yy2Var.z.getContext());
                lxb.h(nwb.G8, yy2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (yy2Var.w == null) {
                    dxbVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(yy2Var.r).sendRequest(tL_messages_getMyStickers, new no0(yy2Var, arrayList4, tL_messages_getMyStickers, b4));
                    dxbVar = new dxb(yy2Var.w, iwbVar, (byte) 4);
                    dxbVar.setLayoutManager(new ra6());
                    b = 1;
                    dxbVar.i(new js(arrayList4, b));
                    dxbVar.setAdapter(new vy2(yy2Var, arrayList4));
                }
                dxbVar.setOnItemClickListener(new u(this, (byte) 16));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(yy2Var.z.getContext(), yy2Var.c0), k1f.o(-1, 8));
                boolean z3 = b;
                hi hiVar = new hi(this, arrayList2, dxbVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, yy2Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(hiVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(dxbVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - bm.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new qp1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                yv5 yv5Var2 = yy2Var.q;
                int i8 = yv5Var2.d + yv5Var2.b;
                int min3 = ((int) (Math.min(yy2Var.z.getWidth(), yy2Var.z.getHeight() - i8) / 1.8f)) / 2;
                yy2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, k1f.d(-2, -2.0f, 49, 0.0f, (bm.M(84.0f) + ((int) ((yy2Var.e + Math.max(r0 + min3, ((yy2Var.z.getHeight() - i8) - yy2Var.I) / 2)) + min3))) / bm.p, 0.0f, 0.0f));
                yy2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-bm.M(12.0f));
                yy2Var.L.setAlpha(0.0f);
                yy2Var.L.setScaleX(0.8f);
                yy2Var.L.setScaleY(0.8f);
                yy2Var.L.setPivotY(0.0f);
                yy2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                yy2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(t63.h).start();
                if (yy2Var.P == null) {
                    m31 m31Var = new m31(yy2Var, yy2Var.z.getContext(), njc.t0, yy2Var.c0);
                    yy2Var.P = m31Var;
                    m31Var.O0 = z3;
                    m31Var.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                    yy2Var.P.setClipChildren(false);
                    yy2Var.P.setClipToPadding(false);
                    yy2Var.P.setVisibility(0);
                    yy2Var.P.setHint(kh6.M0(2131744438, null));
                    yy2Var.P.setBubbleOffset(-bm.M(105.0f));
                    yy2Var.P.setMiniBubblesOffset(-bm.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(yy2Var.z.getContext());
                    yy2Var.Q = frameLayout2;
                    frameLayout2.addView(yy2Var.P, k1f.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    yy2Var.z.addView(yy2Var.Q, k1f.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                yy2Var.P.setSelectedEmojis(yy2Var.o);
                yy2Var.P.setDelegate(new ky2(yy2Var));
                yy2Var.P.m(null, null, false);
                yy2Var.Q.setScaleY(0.6f);
                yy2Var.Q.setScaleX(0.6f);
                yy2Var.Q.setAlpha(0.0f);
                bm.g3(new jy2(yy2Var, (byte) 2), 10L);
                yy2Var.K = true;
                yy2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                i3 = 0;
            } else if (i2 != 0) {
                if (i2 != 2 || yy2Var.l == null) {
                    i3 = 0;
                    if (yy2Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                        if (yy2Var.l.j(yy2Var.V) && !yy2Var.l.c()) {
                            nq1.q(2131745287, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        if (yy2Var.l.j(yy2Var.V) && !yy2Var.l.c()) {
                            nq1.q(2131745247, arrayList5, arrayList7, valueOf3);
                            arrayList6.add(4);
                        }
                        if (yy2Var.l.b()) {
                            nq1.q(2131745524, arrayList5, arrayList7, valueOf2);
                            arrayList6.add(3);
                        }
                        TLRPC.Document document = yy2Var.W;
                        if (document != null && yy2Var.l.e(document)) {
                            arrayList6.add(nq1.n(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                        }
                        if (yy2Var.W != null) {
                            dy6 d0 = dy6.d0(yy2Var.r);
                            TLRPC.Document document2 = yy2Var.W;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= d0.j0.size()) {
                                    z = false;
                                    break;
                                }
                                TLRPC.Document document3 = (TLRPC.Document) d0.j0.get(i9);
                                if (document3.id == document2.id) {
                                    d0.j0.remove(i9);
                                    d0.j0.add(0, document3);
                                    z = true;
                                    break;
                                }
                                i9++;
                            }
                            if (z) {
                                arrayList5.add(kh6.Y(2131751556, "Delete", new Object[0]));
                                arrayList7.add(valueOf5);
                                arrayList6.add(1);
                            } else {
                                arrayList5.add(kh6.Y(2131745594, "SaveToGIFs", new Object[0]));
                                arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList6.add(2);
                            }
                        } else {
                            z = false;
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        yy2Var.K = true;
                        yy2Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                            iArr[i10] = ((Integer) arrayList7.get(i10)).intValue();
                        }
                        cd1 cd1Var = new cd1((Object) this, (Object) arrayList6, (byte) 25);
                        int i11 = 0;
                        while (i11 < arrayList5.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList7.get(i11)).intValue(), (CharSequence) arrayList5.get(i11), false, yy2Var.c0);
                            c3.setTag(Integer.valueOf(i11));
                            c3.setOnClickListener(cd1Var);
                            if (z && i11 == arrayList5.size() - 1) {
                                c3.c(nwb.q7, nwb.p7);
                            }
                            i11++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        ty2 ty2Var = new ty2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        yy2Var.k = ty2Var;
                        ty2Var.e = true;
                        ty2Var.c = (short) 150;
                        ty2Var.g = true;
                        ty2Var.setOutsideTouchable(true);
                        yy2Var.k.setClippingEnabled(true);
                        yy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        yy2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                        yy2Var.k.setInputMethodMode(2);
                        yy2Var.k.getContentView().setFocusableInTouchMode(true);
                        yv5 yv5Var3 = yy2Var.q;
                        int min4 = (Math.min(yy2Var.z.getWidth(), yy2Var.z.getHeight() - (yv5Var3.d + yv5Var3.b)) - bm.M(40.0f)) / 2;
                        int M2 = (int) ((bm.M(24.0f) - yy2Var.e) + ((int) (yy2Var.e + Math.max(r0 + min4 + (yy2Var.G != null ? bm.M(40.0f) : 0), ((yy2Var.z.getHeight() - r2) - yy2Var.I) / 2) + min4)));
                        i3 = 0;
                        yy2Var.k.showAtLocation(yy2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        try {
                            yy2Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f2 = yy2Var.e;
                        if (f2 != 0.0f) {
                            yy2Var.f = f2;
                            final byte b5 = 2;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ny2
                                public final /* synthetic */ uy2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    uy2 uy2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            yy2 yy2Var2 = uy2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            yy2Var2.g = floatValue;
                                            float f22 = yy2Var2.f;
                                            yy2Var2.e = bh4.A(0.0f, f22, floatValue, f22);
                                            yy2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            yy2 yy2Var3 = uy2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            yy2Var3.g = floatValue2;
                                            float f3 = yy2Var3.f;
                                            yy2Var3.e = bh4.A(0.0f, f3, floatValue2, f3);
                                            yy2Var3.z.invalidate();
                                            break;
                                        default:
                                            yy2 yy2Var4 = uy2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            yy2Var4.g = floatValue3;
                                            float f4 = yy2Var4.f;
                                            yy2Var4.e = bh4.A(0.0f, f4, floatValue3, f4);
                                            yy2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(t63.f);
                            ofFloat2.start();
                        }
                    }
                } else {
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    if (yy2Var.l.j(yy2Var.V)) {
                        nq1.q(2131745290, arrayList8, arrayList10, valueOf4);
                        arrayList9.add(0);
                    }
                    Boolean T = yy2Var.l.T(yy2Var.W);
                    if (T != null) {
                        if (T.booleanValue()) {
                            nq1.q(2131745210, arrayList8, arrayList10, valueOf);
                            arrayList9.add(1);
                        } else {
                            nq1.q(2131745954, arrayList8, arrayList10, valueOf);
                            arrayList9.add(2);
                        }
                    }
                    if (yy2Var.l.B(yy2Var.W)) {
                        arrayList8.add(kh6.L0(2131751722));
                        arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                        arrayList9.add(3);
                    }
                    if (yy2Var.l.R(yy2Var.W)) {
                        nq1.q(2131745977, arrayList8, arrayList10, valueOf5);
                        arrayList9.add(4);
                    }
                    boolean C0 = dy6.d0(yy2Var.r).C0(yy2Var.W);
                    if (!pa7.I2(yy2Var.W) && !pa7.F3(yy2Var.W)) {
                        if (C0) {
                            L0 = kh6.L0(2131751496);
                        } else if (dy6.d0(yy2Var.r).u() && pa7.v4(yy2Var.W)) {
                            L0 = kh6.L0(2131754367);
                        }
                        arrayList8.add(L0);
                        arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList9.add(5);
                    }
                    if (arrayList8.isEmpty()) {
                        return;
                    }
                    yy2Var.K = true;
                    yy2Var.z.invalidate();
                    int[] iArr2 = new int[arrayList10.size()];
                    for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                        iArr2[i12] = ((Integer) arrayList10.get(i12)).intValue();
                    }
                    oy2 oy2Var = new oy2(this, arrayList9, C0);
                    boolean a = yy2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout2);
                    int i13 = 0;
                    while (i13 < arrayList8.size()) {
                        c8 c4 = t7.c(!a && i13 == 0, i13 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList10.get(i13)).intValue(), (CharSequence) arrayList8.get(i13), false, yy2Var.c0);
                        if (((Integer) arrayList9.get(i13)).intValue() == 4) {
                            c4.c(nwb.q7, nwb.p7);
                        }
                        c4.setTag(Integer.valueOf(i13));
                        c4.setOnClickListener(oy2Var);
                        i13++;
                    }
                    sy2 sy2Var = new sy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                    yy2Var.k = sy2Var;
                    sy2Var.e = true;
                    sy2Var.c = (short) 150;
                    sy2Var.g = true;
                    sy2Var.setOutsideTouchable(true);
                    yy2Var.k.setClippingEnabled(true);
                    yy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    yy2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    yy2Var.k.setInputMethodMode(2);
                    yy2Var.k.getContentView().setFocusableInTouchMode(true);
                    yv5 yv5Var4 = yy2Var.q;
                    int min5 = (Math.min(yy2Var.z.getWidth(), yy2Var.z.getHeight() - (yv5Var4.d + yv5Var4.b)) - bm.M(40.0f)) / 2;
                    int M3 = (int) ((bm.M(24.0f) - yy2Var.e) + ((int) (yy2Var.e + Math.max(r0 + min5 + (yy2Var.G != null ? bm.M(40.0f) : 0), ((yy2Var.z.getHeight() - r2) - yy2Var.I) / 2) + min5)));
                    i3 = 0;
                    yy2Var.k.showAtLocation(yy2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M3);
                    o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout2);
                    try {
                        yy2Var.z.performHapticFeedback(0);
                    } catch (Exception unused3) {
                    }
                    float f3 = yy2Var.e;
                    if (f3 != 0.0f) {
                        yy2Var.f = f3;
                        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        final byte b6 = 1;
                        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ny2
                            public final /* synthetic */ uy2 b;

                            {
                                this.b = this;
                            }

                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b32 = b6;
                                uy2 uy2Var = this.b;
                                switch (b32) {
                                    case 0:
                                        yy2 yy2Var2 = uy2Var.a;
                                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yy2Var2.g = floatValue;
                                        float f22 = yy2Var2.f;
                                        yy2Var2.e = bh4.A(0.0f, f22, floatValue, f22);
                                        yy2Var2.z.invalidate();
                                        break;
                                    case 1:
                                        yy2 yy2Var3 = uy2Var.a;
                                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yy2Var3.g = floatValue2;
                                        float f32 = yy2Var3.f;
                                        yy2Var3.e = bh4.A(0.0f, f32, floatValue2, f32);
                                        yy2Var3.z.invalidate();
                                        break;
                                    default:
                                        yy2 yy2Var4 = uy2Var.a;
                                        float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                        yy2Var4.g = floatValue3;
                                        float f4 = yy2Var4.f;
                                        yy2Var4.e = bh4.A(0.0f, f4, floatValue3, f4);
                                        yy2Var4.z.invalidate();
                                        break;
                                }
                            }
                        });
                        ofFloat3.setDuration(350L);
                        ofFloat3.setInterpolator(t63.f);
                        ofFloat3.start();
                    }
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                if (pa7.X3(yy2Var.W) && !njc.h(k5.a(yy2Var.r).a).p()) {
                    if (yy2Var.O == null) {
                        os8 os8Var = new os8(yy2Var.z.getContext(), yy2Var.c0);
                        yy2Var.O = os8Var;
                        yy2Var.z.addView(os8Var, k1f.c(-1.0f, -1));
                        yy2Var.O.setOnClickListener(new ly2(yy2Var, b3));
                        z2 = true;
                        yy2Var.O.b.w.setOnClickListener(new ly2(yy2Var, 1 == true ? 1 : 0));
                    } else {
                        z2 = true;
                    }
                    bm.W3(yy2Var.O, false, 1.0f, z2, false);
                    bm.U3(yy2Var.O, z2);
                    yy2Var.O.setTranslationY(0.0f);
                    yy2Var.K = true;
                    yy2Var.z.invalidate();
                    try {
                        yy2Var.z.performHapticFeedback(0);
                        return;
                    } catch (Exception unused4) {
                        return;
                    }
                }
                boolean C02 = dy6.d0(yy2Var.r).C0(yy2Var.W);
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                wy2 wy2Var9 = yy2Var.l;
                if (wy2Var9 != null) {
                    if (wy2Var9.j(yy2Var.V) && !yy2Var.l.c()) {
                        k10.t(null, 2131745252, arrayList11, arrayList13, valueOf4);
                        arrayList12.add(0);
                    }
                    if (!yy2Var.l.j(yy2Var.V) || yy2Var.l.c()) {
                        str = null;
                    } else {
                        str = null;
                        k10.t(null, 2131745247, arrayList11, arrayList13, valueOf3);
                        arrayList12.add(6);
                    }
                    if (yy2Var.l.b()) {
                        k10.t(str, 2131745524, arrayList11, arrayList13, valueOf2);
                        arrayList12.add(3);
                    }
                    if (yy2Var.l.f()) {
                        k10.t(str, 2131748965, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(5);
                    }
                }
                if (!pa7.F3(yy2Var.W)) {
                    if (!C02) {
                        i4 = (dy6.d0(yy2Var.r).u() && pa7.v4(yy2Var.W)) ? 2131754367 : 2131751496;
                    }
                    arrayList11.add(kh6.M0(i4, null));
                    arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                    arrayList12.add(2);
                }
                wy2 wy2Var10 = yy2Var.l;
                if (wy2Var10 != null && (inputStickerSet = yy2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && wy2Var10.U()) {
                    arrayList11.add(kh6.a0(null, null, 2131743133, new Object[0]));
                    arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                    arrayList12.add(1);
                }
                if (yy2Var.p) {
                    k10.t(null, 2131751495, arrayList11, arrayList13, valueOf5);
                    arrayList12.add(4);
                }
                if (yy2Var.a0 != null && yy2Var.W != null) {
                    TLRPC.TL_messages_stickerSet n0 = dy6.d0(yy2Var.r).n0(yy2Var.a0, true);
                    if (n0 != null && (wy2Var2 = yy2Var.l) != null && wy2Var2.A()) {
                        TLRPC.StickerSet stickerSet = n0.set;
                        if (!stickerSet.emojis && !stickerSet.masks) {
                            k10.s(null, 2131751181, arrayList11, R.drawable.msg_edit, arrayList13);
                            arrayList12.add(7);
                        }
                    }
                    if (n0 != null && n0.set.creator && (wy2Var = yy2Var.l) != null && wy2Var.H()) {
                        k10.t(null, 2131751453, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(8);
                    }
                }
                if (arrayList11.isEmpty()) {
                    return;
                }
                yy2Var.K = true;
                yy2Var.z.invalidate();
                qy2 qy2Var = new qy2(this, arrayList12, C02);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                yy2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                int i14 = 0;
                while (i14 < arrayList11.size()) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i14)).intValue(), (CharSequence) arrayList11.get(i14), false, yy2Var.c0);
                    c5.setTag(Integer.valueOf(i14));
                    c5.setOnClickListener(qy2Var);
                    if (((Integer) arrayList12.get(i14)).intValue() == 8) {
                        int i15 = nwb.q7;
                        c5.c(i15, i15);
                        c5.i(0.1f, i15);
                    }
                    i14++;
                    actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                ry2 ry2Var = new ry2(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                yy2Var.k = ry2Var;
                ry2Var.e = true;
                ry2Var.c = (short) 100;
                ry2Var.g = true;
                ry2Var.setOutsideTouchable(true);
                yy2Var.k.setClippingEnabled(true);
                yy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                yy2Var.k.setFocusable(true);
                actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                yy2Var.k.setInputMethodMode(2);
                yy2Var.k.getContentView().setFocusableInTouchMode(true);
                yv5 yv5Var5 = yy2Var.q;
                int i16 = yv5Var5.d + yv5Var5.b;
                if (yy2Var.V == 1) {
                    min = Math.min(yy2Var.z.getWidth(), yy2Var.z.getHeight() - i16) - bm.M(40.0f);
                } else {
                    boolean z4 = yy2Var.S;
                    pu puVar = yy2Var.z;
                    min = (int) (z4 ? Math.min(puVar.getWidth(), yy2Var.z.getHeight() - i16) - bm.O(40.0f) : Math.min(puVar.getWidth(), yy2Var.z.getHeight() - i16) / 1.8f);
                }
                int M4 = bm.M(24.0f) + ((int) (yy2Var.e + Math.max(r0 + r2 + (yy2Var.G != null ? bm.M(40.0f) : 0), ((yy2Var.z.getHeight() - i16) - yy2Var.I) / 2) + (min / 2)));
                if (yy2Var.S) {
                    M4 += bm.M(24.0f);
                }
                yy2Var.k.showAtLocation(yy2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                try {
                    yy2Var.z.performHapticFeedback(0);
                } catch (Exception unused5) {
                }
                i3 = 0;
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout7;
            }
            i5 = i3;
            while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
                View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i5);
                if (childAt instanceof c8) {
                    ((c8) childAt).n(12, i5 == 0 ? 1 : i3, i5 == actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() + (-1) ? 1 : i3);
                }
                i5++;
            }
        }
        i = 1;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, yy2Var.c0, yy2Var.z.getContext());
        iwb iwbVar2 = null;
        qm0 c6 = sm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(v2e.k(yy2Var.c0));
        js8.r(c6, bm.M(12.0f), 8.0f);
        c6.T.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = yy2Var.V;
        if (i2 != 3) {
        }
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }
}
