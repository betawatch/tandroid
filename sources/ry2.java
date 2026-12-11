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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ry2 implements Runnable {
    public final /* synthetic */ vy2 a;

    public ry2(vy2 vy2Var) {
        this.a = vy2Var;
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
        ty2 ty2Var;
        ty2 ty2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i5;
        String str;
        boolean z2;
        int i6;
        zwb zwbVar;
        byte b;
        uz5 I;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        vy2 vy2Var = this.a;
        tm0 tm0Var = vy2Var.t;
        if (vy2Var.w == null || vy2Var.m) {
            return;
        }
        vy2Var.R = true;
        ty2 ty2Var3 = vy2Var.l;
        if (ty2Var3 != null && (I = ty2Var3.I(vy2Var.z)) != null) {
            I.T(tm0Var, o2e.k(vy2Var.c0), true);
            I.t = false;
            I.b0();
            I.p = new je2(this, (byte) 18);
            ViewGroup viewGroup = I.H;
            my2 my2Var = new my2(this, viewGroup);
            vy2Var.k = my2Var;
            my2Var.e = true;
            my2Var.c = (short) 150;
            my2Var.g = true;
            my2Var.setOutsideTouchable(true);
            vy2Var.k.setClippingEnabled(true);
            vy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            vy2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
            vy2Var.k.setInputMethodMode(2);
            vy2Var.k.getContentView().setFocusableInTouchMode(true);
            xv5 xv5Var = vy2Var.q;
            int min2 = (Math.min(vy2Var.z.getWidth(), vy2Var.z.getHeight() - (xv5Var.d + xv5Var.b)) - am.M(40.0f)) / 2;
            int M = (int) ((am.M(24.0f) - vy2Var.e) + ((int) (vy2Var.e + Math.max(r2 + min2 + (vy2Var.G != null ? am.M(40.0f) : 0), ((vy2Var.z.getHeight() - r3) - vy2Var.I) / 2) + min2)));
            vy2Var.k.showAtLocation(vy2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                vy2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = vy2Var.e;
            if (f != 0.0f) {
                vy2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ky2
                    public final /* synthetic */ ry2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        ry2 ry2Var = this.b;
                        switch (b3) {
                            case 0:
                                vy2 vy2Var2 = ry2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                vy2Var2.g = floatValue;
                                float f2 = vy2Var2.f;
                                vy2Var2.e = ah4.A(0.0f, f2, floatValue, f2);
                                vy2Var2.z.invalidate();
                                break;
                            case 1:
                                vy2 vy2Var3 = ry2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                vy2Var3.g = floatValue2;
                                float f3 = vy2Var3.f;
                                vy2Var3.e = ah4.A(0.0f, f3, floatValue2, f3);
                                vy2Var3.z.invalidate();
                                break;
                            default:
                                vy2 vy2Var4 = ry2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                vy2Var4.g = floatValue3;
                                float f4 = vy2Var4.f;
                                vy2Var4.e = ah4.A(0.0f, f4, floatValue3, f4);
                                vy2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(r63.f);
                ofFloat.start();
            }
            vy2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (vy2Var.V != 3) {
            ty2 ty2Var4 = vy2Var.l;
            if (ty2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = ty2Var4.d();
                TLRPC.PollAnswer g = vy2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters F1 = ca7.F1(d, g.option);
                    if (F1 != null && F1.voters > 0) {
                        ca7.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, vy2Var.c0, vy2Var.z.getContext());
            ewb ewbVar = null;
            rm0 c = tm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(o2e.k(vy2Var.c0));
            zr8.r(c, am.M(12.0f), 8.0f);
            c.T.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = vy2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = vy2Var.T;
                int i7 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    ty2 ty2Var5 = vy2Var.l;
                    if (ty2Var5 == null || !ty2Var5.y()) {
                        if (vy2Var.l.t()) {
                            j10.t(null, 2131745238, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        j10.s(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        j10.s(null, 2131745174, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                ty2 ty2Var6 = vy2Var.l;
                if (ty2Var6 == null || !ty2Var6.y()) {
                    ty2 ty2Var7 = vy2Var.l;
                    arrayList.add(jh6.M0((ty2Var7 == null || !ty2Var7.M()) ? 2131754363 : 2131744425, null));
                    ty2 ty2Var8 = vy2Var.l;
                    if (ty2Var8 != null && ty2Var8.M()) {
                        i7 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i7));
                    arrayList2.add(2);
                }
                c8 c8Var = new c8(0, vy2Var.c0, vy2Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(jh6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(jh6.a0 ? 0 : am.M(40.0f), 0, jh6.a0 ? am.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(vy2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(vy2Var.z.getContext());
                hxb.h(jwb.G8, vy2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (vy2Var.w == null) {
                    zwbVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(vy2Var.r).sendRequest(tL_messages_getMyStickers, new oo0((Object) vy2Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    zwbVar = new zwb(vy2Var.w, ewbVar, (byte) 4);
                    zwbVar.setLayoutManager(new pa6());
                    b = 1;
                    zwbVar.i(new js(arrayList4, b));
                    zwbVar.setAdapter(new sy2(vy2Var, arrayList4));
                }
                zwbVar.setOnItemClickListener(new u(this, (byte) 16));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(vy2Var.z.getContext(), vy2Var.c0), b1f.o(-1, 8));
                boolean z3 = b;
                gi giVar = new gi(this, arrayList2, zwbVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i8)).intValue(), (CharSequence) arrayList.get(i8), false, vy2Var.c0);
                    c2.setTag(Integer.valueOf(i8));
                    c2.setOnClickListener(giVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(zwbVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - am.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new op1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                xv5 xv5Var2 = vy2Var.q;
                int i9 = xv5Var2.d + xv5Var2.b;
                int min3 = ((int) (Math.min(vy2Var.z.getWidth(), vy2Var.z.getHeight() - i9) / 1.8f)) / 2;
                vy2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, b1f.d(-2, -2.0f, 49, 0.0f, (am.M(84.0f) + ((int) ((vy2Var.e + Math.max(r0 + min3, ((vy2Var.z.getHeight() - i9) - vy2Var.I) / 2)) + min3))) / am.p, 0.0f, 0.0f));
                vy2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-am.M(12.0f));
                vy2Var.L.setAlpha(0.0f);
                vy2Var.L.setScaleX(0.8f);
                vy2Var.L.setScaleY(0.8f);
                vy2Var.L.setPivotY(0.0f);
                vy2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                vy2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(r63.h).start();
                if (vy2Var.P == null) {
                    m31 m31Var = new m31(vy2Var, vy2Var.z.getContext(), djc.t0, vy2Var.c0);
                    vy2Var.P = m31Var;
                    m31Var.O0 = z3;
                    m31Var.setPadding(0, am.M(22.0f), 0, am.M(22.0f));
                    vy2Var.P.setClipChildren(false);
                    vy2Var.P.setClipToPadding(false);
                    vy2Var.P.setVisibility(0);
                    vy2Var.P.setHint(jh6.M0(2131744424, null));
                    vy2Var.P.setBubbleOffset(-am.M(105.0f));
                    vy2Var.P.setMiniBubblesOffset(-am.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(vy2Var.z.getContext());
                    vy2Var.Q = frameLayout2;
                    frameLayout2.addView(vy2Var.P, b1f.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    vy2Var.z.addView(vy2Var.Q, b1f.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                vy2Var.P.setSelectedEmojis(vy2Var.o);
                vy2Var.P.setDelegate(new hy2(vy2Var));
                vy2Var.P.m(null, null, false);
                vy2Var.Q.setScaleY(0.6f);
                vy2Var.Q.setScaleX(0.6f);
                vy2Var.Q.setAlpha(0.0f);
                am.g3(new gy2(vy2Var, (byte) 2), 10L);
                vy2Var.K = true;
                vy2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                i4 = 0;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                if (i2 != 0) {
                    if (i2 != 2 || vy2Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        i3 = 0;
                        if (vy2Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (vy2Var.l.j(vy2Var.V) && !vy2Var.l.c()) {
                                kq1.q(2131745273, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (vy2Var.l.j(vy2Var.V) && !vy2Var.l.c()) {
                                kq1.q(2131745233, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (vy2Var.l.b()) {
                                kq1.q(2131745516, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = vy2Var.W;
                            if (document != null && vy2Var.l.e(document)) {
                                arrayList6.add(kq1.n(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (vy2Var.W != null) {
                                rx6 d0 = rx6.d0(vy2Var.r);
                                TLRPC.Document document2 = vy2Var.W;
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
                                    arrayList5.add(jh6.Y(2131751557, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(jh6.Y(2131745586, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            vy2Var.K = true;
                            vy2Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            cd1 cd1Var = new cd1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, vy2Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(cd1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(jwb.q7, jwb.p7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            qy2 qy2Var = new qy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            vy2Var.k = qy2Var;
                            qy2Var.e = true;
                            qy2Var.c = (short) 150;
                            qy2Var.g = true;
                            qy2Var.setOutsideTouchable(true);
                            vy2Var.k.setClippingEnabled(true);
                            vy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            vy2Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                            vy2Var.k.setInputMethodMode(2);
                            vy2Var.k.getContentView().setFocusableInTouchMode(true);
                            xv5 xv5Var3 = vy2Var.q;
                            int min4 = (Math.min(vy2Var.z.getWidth(), vy2Var.z.getHeight() - (xv5Var3.d + xv5Var3.b)) - am.M(40.0f)) / 2;
                            int M2 = (int) ((am.M(24.0f) - vy2Var.e) + ((int) (vy2Var.e + Math.max(r0 + min4 + (vy2Var.G != null ? am.M(40.0f) : 0), ((vy2Var.z.getHeight() - r2) - vy2Var.I) / 2) + min4)));
                            i4 = 0;
                            vy2Var.k.showAtLocation(vy2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M2);
                            try {
                                vy2Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = vy2Var.e;
                            if (f2 != 0.0f) {
                                vy2Var.f = f2;
                                final byte b4 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ky2
                                    public final /* synthetic */ ry2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b32 = b4;
                                        ry2 ry2Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                vy2 vy2Var2 = ry2Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                vy2Var2.g = floatValue;
                                                float f22 = vy2Var2.f;
                                                vy2Var2.e = ah4.A(0.0f, f22, floatValue, f22);
                                                vy2Var2.z.invalidate();
                                                break;
                                            case 1:
                                                vy2 vy2Var3 = ry2Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                vy2Var3.g = floatValue2;
                                                float f3 = vy2Var3.f;
                                                vy2Var3.e = ah4.A(0.0f, f3, floatValue2, f3);
                                                vy2Var3.z.invalidate();
                                                break;
                                            default:
                                                vy2 vy2Var4 = ry2Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                vy2Var4.g = floatValue3;
                                                float f4 = vy2Var4.f;
                                                vy2Var4.e = ah4.A(0.0f, f4, floatValue3, f4);
                                                vy2Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(r63.f);
                                ofFloat2.start();
                            }
                        }
                    } else {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        if (vy2Var.l.j(vy2Var.V)) {
                            kq1.q(2131745276, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean T = vy2Var.l.T(vy2Var.W);
                        if (T != null) {
                            if (T.booleanValue()) {
                                kq1.q(2131745196, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                kq1.q(2131745946, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (vy2Var.l.C(vy2Var.W)) {
                            arrayList8.add(jh6.L0(2131751723));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (vy2Var.l.R(vy2Var.W)) {
                            kq1.q(2131745969, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean C0 = rx6.d0(vy2Var.r).C0(vy2Var.W);
                        if (!ca7.I2(vy2Var.W) && !ca7.F3(vy2Var.W)) {
                            if (C0) {
                                L0 = jh6.L0(2131751497);
                            } else if (rx6.d0(vy2Var.r).u() && ca7.v4(vy2Var.W)) {
                                L0 = jh6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        vy2Var.K = true;
                        vy2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        ly2 ly2Var = new ly2(this, arrayList9, C0);
                        boolean a = vy2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            c8 c4 = t7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, vy2Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(jwb.q7, jwb.p7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(ly2Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        py2 py2Var = new py2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        vy2Var.k = py2Var;
                        py2Var.e = true;
                        py2Var.c = (short) 150;
                        py2Var.g = true;
                        py2Var.setOutsideTouchable(true);
                        vy2Var.k.setClippingEnabled(true);
                        vy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        vy2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                        vy2Var.k.setInputMethodMode(2);
                        vy2Var.k.getContentView().setFocusableInTouchMode(true);
                        xv5 xv5Var4 = vy2Var.q;
                        int min5 = (Math.min(vy2Var.z.getWidth(), vy2Var.z.getHeight() - (xv5Var4.d + xv5Var4.b)) - am.M(40.0f)) / 2;
                        int M3 = (int) ((am.M(24.0f) - vy2Var.e) + ((int) (vy2Var.e + Math.max(r0 + min5 + (vy2Var.G != null ? am.M(40.0f) : 0), ((vy2Var.z.getHeight() - r2) - vy2Var.I) / 2) + min5)));
                        o8 o8Var = vy2Var.k;
                        f6a f6aVar = vy2Var.z;
                        i3 = 0;
                        o8Var.showAtLocation(f6aVar, 0, (int) ((f6aVar.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            vy2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = vy2Var.e;
                        if (f3 != 0.0f) {
                            vy2Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b5 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ky2
                                public final /* synthetic */ ry2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    ry2 ry2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            vy2 vy2Var2 = ry2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            vy2Var2.g = floatValue;
                                            float f22 = vy2Var2.f;
                                            vy2Var2.e = ah4.A(0.0f, f22, floatValue, f22);
                                            vy2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            vy2 vy2Var3 = ry2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            vy2Var3.g = floatValue2;
                                            float f32 = vy2Var3.f;
                                            vy2Var3.e = ah4.A(0.0f, f32, floatValue2, f32);
                                            vy2Var3.z.invalidate();
                                            break;
                                        default:
                                            vy2 vy2Var4 = ry2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            vy2Var4.g = floatValue3;
                                            float f4 = vy2Var4.f;
                                            vy2Var4.e = ah4.A(0.0f, f4, floatValue3, f4);
                                            vy2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(r63.f);
                            ofFloat3.start();
                        }
                    }
                    i4 = i3;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (ca7.X3(vy2Var.W) && !djc.h(k5.a(vy2Var.r).a).p()) {
                        if (vy2Var.O == null) {
                            es8 es8Var = new es8(vy2Var.z.getContext(), vy2Var.c0);
                            vy2Var.O = es8Var;
                            vy2Var.z.addView(es8Var, b1f.c(-1.0f, -1));
                            vy2Var.O.setOnClickListener(new iy2(vy2Var, b3));
                            z2 = true;
                            vy2Var.O.b.w.setOnClickListener(new iy2(vy2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        am.W3(vy2Var.O, false, 1.0f, z2, false);
                        am.U3(vy2Var.O, z2);
                        vy2Var.O.setTranslationY(0.0f);
                        vy2Var.K = true;
                        vy2Var.z.invalidate();
                        try {
                            vy2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean C02 = rx6.d0(vy2Var.r).C0(vy2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    ty2 ty2Var9 = vy2Var.l;
                    if (ty2Var9 != null) {
                        if (ty2Var9.j(vy2Var.V) && !vy2Var.l.c()) {
                            j10.t(null, 2131745238, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!vy2Var.l.j(vy2Var.V) || vy2Var.l.c()) {
                            str = null;
                        } else {
                            str = null;
                            j10.t(null, 2131745233, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (vy2Var.l.b()) {
                            j10.t(str, 2131745516, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (vy2Var.l.f()) {
                            j10.t(str, 2131748957, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!ca7.F3(vy2Var.W)) {
                        if (!C02) {
                            i5 = (rx6.d0(vy2Var.r).u() && ca7.v4(vy2Var.W)) ? 2131754367 : 2131751497;
                        }
                        arrayList11.add(jh6.M0(i5, null));
                        arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    ty2 ty2Var10 = vy2Var.l;
                    if (ty2Var10 != null && (inputStickerSet = vy2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && ty2Var10.U()) {
                        arrayList11.add(jh6.a0(null, null, 2131743119, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (vy2Var.p) {
                        j10.t(null, 2131751496, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (vy2Var.a0 != null && vy2Var.W != null) {
                        TLRPC.TL_messages_stickerSet n0 = rx6.d0(vy2Var.r).n0(vy2Var.a0, true);
                        if (n0 != null && (ty2Var2 = vy2Var.l) != null && ty2Var2.B()) {
                            TLRPC.StickerSet stickerSet = n0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                j10.s(null, 2131751182, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (n0 != null && n0.set.creator && (ty2Var = vy2Var.l) != null && ty2Var.H()) {
                            j10.t(null, 2131751454, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    vy2Var.K = true;
                    vy2Var.z.invalidate();
                    ny2 ny2Var = new ny2(this, arrayList12, C02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    vy2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, vy2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(ny2Var);
                        if (((Integer) arrayList12.get(i15)).intValue() == 8) {
                            int i16 = jwb.q7;
                            c5.c(i16, i16);
                            c5.i(0.1f, i16);
                        }
                        i15++;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    oy2 oy2Var = new oy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    vy2Var.k = oy2Var;
                    oy2Var.e = true;
                    oy2Var.c = (short) 100;
                    oy2Var.g = true;
                    oy2Var.setOutsideTouchable(true);
                    vy2Var.k.setClippingEnabled(true);
                    vy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    vy2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                    vy2Var.k.setInputMethodMode(2);
                    vy2Var.k.getContentView().setFocusableInTouchMode(true);
                    xv5 xv5Var5 = vy2Var.q;
                    int i17 = xv5Var5.d + xv5Var5.b;
                    if (vy2Var.V == 1) {
                        min = Math.min(vy2Var.z.getWidth(), vy2Var.z.getHeight() - i17) - am.M(40.0f);
                    } else {
                        boolean z4 = vy2Var.S;
                        f6a f6aVar2 = vy2Var.z;
                        min = (int) (z4 ? Math.min(f6aVar2.getWidth(), vy2Var.z.getHeight() - i17) - am.O(40.0f) : Math.min(f6aVar2.getWidth(), vy2Var.z.getHeight() - i17) / 1.8f);
                    }
                    int M4 = am.M(24.0f) + ((int) (vy2Var.e + Math.max(r0 + r2 + (vy2Var.G != null ? am.M(40.0f) : 0), ((vy2Var.z.getHeight() - i17) - vy2Var.I) / 2) + (min / 2)));
                    if (vy2Var.S) {
                        M4 += am.M(24.0f);
                    }
                    i4 = 0;
                    vy2Var.k.showAtLocation(vy2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        vy2Var.z.performHapticFeedback(0);
                    } catch (Exception unused5) {
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout10;
                }
            }
            i6 = i4;
            while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
                View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(i6);
                if (childAt instanceof c8) {
                    ((c8) childAt).n(12, i6 == 0 ? 1 : i4, i6 == actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() + (-1) ? 1 : i4);
                }
                i6++;
            }
        }
        i = 1;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, vy2Var.c0, vy2Var.z.getContext());
        ewb ewbVar2 = null;
        rm0 c6 = tm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(o2e.k(vy2Var.c0));
        zr8.r(c6, am.M(12.0f), 8.0f);
        c6.T.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = vy2Var.V;
        if (i2 != 3) {
        }
        i6 = i4;
        while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
