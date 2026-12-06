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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class py2 implements Runnable {
    public final /* synthetic */ ty2 a;

    public py2(ty2 ty2Var) {
        this.a = ty2Var;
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
        ry2 ry2Var;
        ry2 ry2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i5;
        String str;
        boolean z2;
        int i6;
        iwb iwbVar;
        byte b;
        sy5 I;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        ty2 ty2Var = this.a;
        nm0 nm0Var = ty2Var.t;
        if (ty2Var.w == null || ty2Var.m) {
            return;
        }
        ty2Var.R = true;
        ry2 ry2Var3 = ty2Var.l;
        if (ry2Var3 != null && (I = ry2Var3.I(ty2Var.z)) != null) {
            I.T(nm0Var, c2e.k(ty2Var.c0), true);
            I.t = false;
            I.b0();
            I.p = new ge2(this, (byte) 18);
            ViewGroup viewGroup = I.H;
            ky2 ky2Var = new ky2(this, viewGroup);
            ty2Var.k = ky2Var;
            ky2Var.e = true;
            ky2Var.c = (short) 150;
            ky2Var.g = true;
            ky2Var.setOutsideTouchable(true);
            ty2Var.k.setClippingEnabled(true);
            ty2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            ty2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
            ty2Var.k.setInputMethodMode(2);
            ty2Var.k.getContentView().setFocusableInTouchMode(true);
            uu5 uu5Var = ty2Var.q;
            int min2 = (Math.min(ty2Var.z.getWidth(), ty2Var.z.getHeight() - (uu5Var.d + uu5Var.b)) - ul.M(40.0f)) / 2;
            int M = (int) ((ul.M(24.0f) - ty2Var.e) + ((int) (ty2Var.e + Math.max(r2 + min2 + (ty2Var.G != null ? ul.M(40.0f) : 0), ((ty2Var.z.getHeight() - r3) - ty2Var.I) / 2) + min2)));
            ty2Var.k.showAtLocation(ty2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                ty2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = ty2Var.e;
            if (f != 0.0f) {
                ty2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: iy2
                    public final /* synthetic */ py2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        py2 py2Var = this.b;
                        switch (b3) {
                            case 0:
                                ty2 ty2Var2 = py2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ty2Var2.g = floatValue;
                                float f2 = ty2Var2.f;
                                ty2Var2.e = xg4.A(0.0f, f2, floatValue, f2);
                                ty2Var2.z.invalidate();
                                break;
                            case 1:
                                ty2 ty2Var3 = py2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ty2Var3.g = floatValue2;
                                float f3 = ty2Var3.f;
                                ty2Var3.e = xg4.A(0.0f, f3, floatValue2, f3);
                                ty2Var3.z.invalidate();
                                break;
                            default:
                                ty2 ty2Var4 = py2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                ty2Var4.g = floatValue3;
                                float f4 = ty2Var4.f;
                                ty2Var4.e = xg4.A(0.0f, f4, floatValue3, f4);
                                ty2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(n63.f);
                ofFloat.start();
            }
            ty2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (ty2Var.V != 3) {
            ry2 ry2Var4 = ty2Var.l;
            if (ry2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = ry2Var4.d();
                TLRPC.PollAnswer g = ty2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters F1 = k97.F1(d, g.option);
                    if (F1 != null && F1.voters > 0) {
                        k97.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, ty2Var.c0, ty2Var.z.getContext());
            nvb nvbVar = null;
            lm0 c = nm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(c2e.k(ty2Var.c0));
            er8.r(c, ul.M(12.0f), 8.0f);
            c.T.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = ty2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ty2Var.T;
                int i7 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    ry2 ry2Var5 = ty2Var.l;
                    if (ry2Var5 == null || !ry2Var5.x()) {
                        if (ty2Var.l.t()) {
                            f10.t(null, 2131745261, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        f10.s(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        f10.s(null, 2131745197, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                ry2 ry2Var6 = ty2Var.l;
                if (ry2Var6 == null || !ry2Var6.x()) {
                    ry2 ry2Var7 = ty2Var.l;
                    arrayList.add(fg6.M0((ry2Var7 == null || !ry2Var7.M()) ? 2131754363 : 2131744448, null));
                    ry2 ry2Var8 = ty2Var.l;
                    if (ry2Var8 != null && ry2Var8.M()) {
                        i7 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i7));
                    arrayList2.add(2);
                }
                c8 c8Var = new c8(0, ty2Var.c0, ty2Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(fg6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(fg6.a0 ? 0 : ul.M(40.0f), 0, fg6.a0 ? ul.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(ty2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(ty2Var.z.getContext());
                qwb.h(svb.G8, ty2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (ty2Var.w == null) {
                    iwbVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(ty2Var.r).sendRequest(tL_messages_getMyStickers, new io0((Object) ty2Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    iwbVar = new iwb(ty2Var.w, nvbVar, (byte) 4);
                    iwbVar.setLayoutManager(new l96());
                    b = 1;
                    iwbVar.i(new cs(arrayList4, b));
                    iwbVar.setAdapter(new qy2(ty2Var, arrayList4));
                }
                iwbVar.setOnItemClickListener(new u(this, (byte) 16));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(ty2Var.z.getContext(), ty2Var.c0), n0f.o(-1, 8));
                boolean z3 = b;
                bi biVar = new bi(this, arrayList2, iwbVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i8)).intValue(), (CharSequence) arrayList.get(i8), false, ty2Var.c0);
                    c2.setTag(Integer.valueOf(i8));
                    c2.setOnClickListener(biVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(iwbVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - ul.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new mp1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                uu5 uu5Var2 = ty2Var.q;
                int i9 = uu5Var2.d + uu5Var2.b;
                int min3 = ((int) (Math.min(ty2Var.z.getWidth(), ty2Var.z.getHeight() - i9) / 1.8f)) / 2;
                ty2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, n0f.d(-2, -2.0f, 49, 0.0f, (ul.M(84.0f) + ((int) ((ty2Var.e + Math.max(r0 + min3, ((ty2Var.z.getHeight() - i9) - ty2Var.I) / 2)) + min3))) / ul.p, 0.0f, 0.0f));
                ty2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-ul.M(12.0f));
                ty2Var.L.setAlpha(0.0f);
                ty2Var.L.setScaleX(0.8f);
                ty2Var.L.setScaleY(0.8f);
                ty2Var.L.setPivotY(0.0f);
                ty2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                ty2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(n63.h).start();
                if (ty2Var.P == null) {
                    h31 h31Var = new h31(ty2Var, ty2Var.z.getContext(), uic.t0, ty2Var.c0);
                    ty2Var.P = h31Var;
                    h31Var.O0 = z3;
                    h31Var.setPadding(0, ul.M(22.0f), 0, ul.M(22.0f));
                    ty2Var.P.setClipChildren(false);
                    ty2Var.P.setClipToPadding(false);
                    ty2Var.P.setVisibility(0);
                    ty2Var.P.setHint(fg6.M0(2131744447, null));
                    ty2Var.P.setBubbleOffset(-ul.M(105.0f));
                    ty2Var.P.setMiniBubblesOffset(-ul.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(ty2Var.z.getContext());
                    ty2Var.Q = frameLayout2;
                    frameLayout2.addView(ty2Var.P, n0f.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    ty2Var.z.addView(ty2Var.Q, n0f.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                ty2Var.P.setSelectedEmojis(ty2Var.o);
                ty2Var.P.setDelegate(new fy2(ty2Var));
                ty2Var.P.m(null, null, false);
                ty2Var.Q.setScaleY(0.6f);
                ty2Var.Q.setScaleX(0.6f);
                ty2Var.Q.setAlpha(0.0f);
                ul.f3(new ey2(ty2Var, (byte) 2), 10L);
                ty2Var.K = true;
                ty2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                i4 = 0;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                if (i2 != 0) {
                    if (i2 != 2 || ty2Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        i3 = 0;
                        if (ty2Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (ty2Var.l.j(ty2Var.V) && !ty2Var.l.c()) {
                                iq1.q(2131745296, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (ty2Var.l.j(ty2Var.V) && !ty2Var.l.c()) {
                                iq1.q(2131745256, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (ty2Var.l.b()) {
                                iq1.q(2131745533, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = ty2Var.W;
                            if (document != null && ty2Var.l.e(document)) {
                                arrayList6.add(iq1.n(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (ty2Var.W != null) {
                                yw6 d0 = yw6.d0(ty2Var.r);
                                TLRPC.Document document2 = ty2Var.W;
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
                                    arrayList5.add(fg6.Y(2131751556, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(fg6.Y(2131745603, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            ty2Var.K = true;
                            ty2Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            xc1 xc1Var = new xc1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, ty2Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(xc1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(svb.q7, svb.p7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            oy2 oy2Var = new oy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            ty2Var.k = oy2Var;
                            oy2Var.e = true;
                            oy2Var.c = (short) 150;
                            oy2Var.g = true;
                            oy2Var.setOutsideTouchable(true);
                            ty2Var.k.setClippingEnabled(true);
                            ty2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            ty2Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                            ty2Var.k.setInputMethodMode(2);
                            ty2Var.k.getContentView().setFocusableInTouchMode(true);
                            uu5 uu5Var3 = ty2Var.q;
                            int min4 = (Math.min(ty2Var.z.getWidth(), ty2Var.z.getHeight() - (uu5Var3.d + uu5Var3.b)) - ul.M(40.0f)) / 2;
                            int M2 = (int) ((ul.M(24.0f) - ty2Var.e) + ((int) (ty2Var.e + Math.max(r0 + min4 + (ty2Var.G != null ? ul.M(40.0f) : 0), ((ty2Var.z.getHeight() - r2) - ty2Var.I) / 2) + min4)));
                            i4 = 0;
                            ty2Var.k.showAtLocation(ty2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M2);
                            try {
                                ty2Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = ty2Var.e;
                            if (f2 != 0.0f) {
                                ty2Var.f = f2;
                                final byte b4 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: iy2
                                    public final /* synthetic */ py2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b32 = b4;
                                        py2 py2Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                ty2 ty2Var2 = py2Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                ty2Var2.g = floatValue;
                                                float f22 = ty2Var2.f;
                                                ty2Var2.e = xg4.A(0.0f, f22, floatValue, f22);
                                                ty2Var2.z.invalidate();
                                                break;
                                            case 1:
                                                ty2 ty2Var3 = py2Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                ty2Var3.g = floatValue2;
                                                float f3 = ty2Var3.f;
                                                ty2Var3.e = xg4.A(0.0f, f3, floatValue2, f3);
                                                ty2Var3.z.invalidate();
                                                break;
                                            default:
                                                ty2 ty2Var4 = py2Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                ty2Var4.g = floatValue3;
                                                float f4 = ty2Var4.f;
                                                ty2Var4.e = xg4.A(0.0f, f4, floatValue3, f4);
                                                ty2Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(n63.f);
                                ofFloat2.start();
                            }
                        }
                    } else {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        if (ty2Var.l.j(ty2Var.V)) {
                            iq1.q(2131745299, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean T = ty2Var.l.T(ty2Var.W);
                        if (T != null) {
                            if (T.booleanValue()) {
                                iq1.q(2131745219, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                iq1.q(2131745963, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (ty2Var.l.A(ty2Var.W)) {
                            arrayList8.add(fg6.L0(2131751722));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (ty2Var.l.R(ty2Var.W)) {
                            iq1.q(2131745986, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean C0 = yw6.d0(ty2Var.r).C0(ty2Var.W);
                        if (!k97.I2(ty2Var.W) && !k97.F3(ty2Var.W)) {
                            if (C0) {
                                L0 = fg6.L0(2131751496);
                            } else if (yw6.d0(ty2Var.r).u() && k97.v4(ty2Var.W)) {
                                L0 = fg6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        ty2Var.K = true;
                        ty2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        jy2 jy2Var = new jy2(this, arrayList9, C0);
                        boolean a = ty2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            c8 c4 = t7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, ty2Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(svb.q7, svb.p7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(jy2Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        ny2 ny2Var = new ny2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        ty2Var.k = ny2Var;
                        ny2Var.e = true;
                        ny2Var.c = (short) 150;
                        ny2Var.g = true;
                        ny2Var.setOutsideTouchable(true);
                        ty2Var.k.setClippingEnabled(true);
                        ty2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        ty2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                        ty2Var.k.setInputMethodMode(2);
                        ty2Var.k.getContentView().setFocusableInTouchMode(true);
                        uu5 uu5Var4 = ty2Var.q;
                        int min5 = (Math.min(ty2Var.z.getWidth(), ty2Var.z.getHeight() - (uu5Var4.d + uu5Var4.b)) - ul.M(40.0f)) / 2;
                        int M3 = (int) ((ul.M(24.0f) - ty2Var.e) + ((int) (ty2Var.e + Math.max(r0 + min5 + (ty2Var.G != null ? ul.M(40.0f) : 0), ((ty2Var.z.getHeight() - r2) - ty2Var.I) / 2) + min5)));
                        o8 o8Var = ty2Var.k;
                        ku kuVar = ty2Var.z;
                        i3 = 0;
                        o8Var.showAtLocation(kuVar, 0, (int) ((kuVar.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            ty2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = ty2Var.e;
                        if (f3 != 0.0f) {
                            ty2Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b5 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: iy2
                                public final /* synthetic */ py2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    py2 py2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            ty2 ty2Var2 = py2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            ty2Var2.g = floatValue;
                                            float f22 = ty2Var2.f;
                                            ty2Var2.e = xg4.A(0.0f, f22, floatValue, f22);
                                            ty2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            ty2 ty2Var3 = py2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            ty2Var3.g = floatValue2;
                                            float f32 = ty2Var3.f;
                                            ty2Var3.e = xg4.A(0.0f, f32, floatValue2, f32);
                                            ty2Var3.z.invalidate();
                                            break;
                                        default:
                                            ty2 ty2Var4 = py2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            ty2Var4.g = floatValue3;
                                            float f4 = ty2Var4.f;
                                            ty2Var4.e = xg4.A(0.0f, f4, floatValue3, f4);
                                            ty2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(n63.f);
                            ofFloat3.start();
                        }
                    }
                    i4 = i3;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (k97.X3(ty2Var.W) && !uic.h(k5.a(ty2Var.r).a).p()) {
                        if (ty2Var.O == null) {
                            jr8 jr8Var = new jr8(ty2Var.z.getContext(), ty2Var.c0);
                            ty2Var.O = jr8Var;
                            ty2Var.z.addView(jr8Var, n0f.c(-1.0f, -1));
                            ty2Var.O.setOnClickListener(new gy2(ty2Var, b3));
                            z2 = true;
                            ty2Var.O.b.w.setOnClickListener(new gy2(ty2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        ul.V3(ty2Var.O, false, 1.0f, z2, false);
                        ul.T3(ty2Var.O, z2);
                        ty2Var.O.setTranslationY(0.0f);
                        ty2Var.K = true;
                        ty2Var.z.invalidate();
                        try {
                            ty2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean C02 = yw6.d0(ty2Var.r).C0(ty2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    ry2 ry2Var9 = ty2Var.l;
                    if (ry2Var9 != null) {
                        if (ry2Var9.j(ty2Var.V) && !ty2Var.l.c()) {
                            f10.t(null, 2131745261, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!ty2Var.l.j(ty2Var.V) || ty2Var.l.c()) {
                            str = null;
                        } else {
                            str = null;
                            f10.t(null, 2131745256, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (ty2Var.l.b()) {
                            f10.t(str, 2131745533, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (ty2Var.l.f()) {
                            f10.t(str, 2131748974, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!k97.F3(ty2Var.W)) {
                        if (!C02) {
                            i5 = (yw6.d0(ty2Var.r).u() && k97.v4(ty2Var.W)) ? 2131754367 : 2131751496;
                        }
                        arrayList11.add(fg6.M0(i5, null));
                        arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    ry2 ry2Var10 = ty2Var.l;
                    if (ry2Var10 != null && (inputStickerSet = ty2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && ry2Var10.U()) {
                        arrayList11.add(fg6.a0(null, null, 2131743142, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (ty2Var.p) {
                        f10.t(null, 2131751495, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (ty2Var.a0 != null && ty2Var.W != null) {
                        TLRPC.TL_messages_stickerSet n0 = yw6.d0(ty2Var.r).n0(ty2Var.a0, true);
                        if (n0 != null && (ry2Var2 = ty2Var.l) != null && ry2Var2.z()) {
                            TLRPC.StickerSet stickerSet = n0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                f10.s(null, 2131751181, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (n0 != null && n0.set.creator && (ry2Var = ty2Var.l) != null && ry2Var.H()) {
                            f10.t(null, 2131751453, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    ty2Var.K = true;
                    ty2Var.z.invalidate();
                    ly2 ly2Var = new ly2(this, arrayList12, C02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    ty2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, ty2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(ly2Var);
                        if (((Integer) arrayList12.get(i15)).intValue() == 8) {
                            int i16 = svb.q7;
                            c5.c(i16, i16);
                            c5.i(0.1f, i16);
                        }
                        i15++;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    my2 my2Var = new my2(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    ty2Var.k = my2Var;
                    my2Var.e = true;
                    my2Var.c = (short) 100;
                    my2Var.g = true;
                    my2Var.setOutsideTouchable(true);
                    ty2Var.k.setClippingEnabled(true);
                    ty2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    ty2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(1000.0f), TLObject.FLAG_31));
                    ty2Var.k.setInputMethodMode(2);
                    ty2Var.k.getContentView().setFocusableInTouchMode(true);
                    uu5 uu5Var5 = ty2Var.q;
                    int i17 = uu5Var5.d + uu5Var5.b;
                    if (ty2Var.V == 1) {
                        min = Math.min(ty2Var.z.getWidth(), ty2Var.z.getHeight() - i17) - ul.M(40.0f);
                    } else {
                        boolean z4 = ty2Var.S;
                        ku kuVar2 = ty2Var.z;
                        min = (int) (z4 ? Math.min(kuVar2.getWidth(), ty2Var.z.getHeight() - i17) - ul.O(40.0f) : Math.min(kuVar2.getWidth(), ty2Var.z.getHeight() - i17) / 1.8f);
                    }
                    int M4 = ul.M(24.0f) + ((int) (ty2Var.e + Math.max(r0 + r2 + (ty2Var.G != null ? ul.M(40.0f) : 0), ((ty2Var.z.getHeight() - i17) - ty2Var.I) / 2) + (min / 2)));
                    if (ty2Var.S) {
                        M4 += ul.M(24.0f);
                    }
                    i4 = 0;
                    ty2Var.k.showAtLocation(ty2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        ty2Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, ty2Var.c0, ty2Var.z.getContext());
        nvb nvbVar2 = null;
        lm0 c6 = nm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(c2e.k(ty2Var.c0));
        er8.r(c6, ul.M(12.0f), 8.0f);
        c6.T.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = ty2Var.V;
        if (i2 != 3) {
        }
        i6 = i4;
        while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
