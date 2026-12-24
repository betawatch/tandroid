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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class l13 implements Runnable {
    public final /* synthetic */ p13 a;

    public l13(p13 p13Var) {
        this.a = p13Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0d08  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        boolean z;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2;
        int i3;
        String L0;
        int min;
        n13 n13Var;
        n13 n13Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i4;
        String str;
        boolean z2;
        int i5;
        b9c b9cVar;
        g76 N;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        p13 p13Var = this.a;
        ko0 ko0Var = p13Var.t;
        if (p13Var.w == null || p13Var.m) {
            return;
        }
        p13Var.R = true;
        n13 n13Var3 = p13Var.l;
        if (n13Var3 != null && (N = n13Var3.N(p13Var.z)) != null) {
            N.T(ko0Var, fie.k(p13Var.c0), true);
            N.t = false;
            N.b0();
            N.p = new mg2(this, (byte) 19);
            ViewGroup viewGroup = N.H;
            g13 g13Var = new g13(this, viewGroup);
            p13Var.k = g13Var;
            g13Var.e = true;
            g13Var.c = (short) 150;
            g13Var.g = true;
            g13Var.setOutsideTouchable(true);
            p13Var.k.setClippingEnabled(true);
            p13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            p13Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
            p13Var.k.setInputMethodMode(2);
            p13Var.k.getContentView().setFocusableInTouchMode(true);
            b36 b36Var = p13Var.q;
            int min2 = (Math.min(p13Var.z.getWidth(), p13Var.z.getHeight() - (b36Var.d + b36Var.b)) - cn.M(40.0f)) / 2;
            int M = (int) ((cn.M(24.0f) - p13Var.e) + ((int) (p13Var.e + Math.max(r2 + min2 + (p13Var.G != null ? cn.M(40.0f) : 0), ((p13Var.z.getHeight() - r3) - p13Var.I) / 2) + min2)));
            p13Var.k.showAtLocation(p13Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                p13Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = p13Var.e;
            if (f != 0.0f) {
                p13Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: e13
                    public final /* synthetic */ l13 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        l13 l13Var = this.b;
                        switch (b2) {
                            case 0:
                                p13 p13Var2 = l13Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                p13Var2.g = floatValue;
                                float f2 = p13Var2.f;
                                p13Var2.e = rl4.z(0.0f, f2, floatValue, f2);
                                p13Var2.z.invalidate();
                                break;
                            case 1:
                                p13 p13Var3 = l13Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                p13Var3.g = floatValue2;
                                float f3 = p13Var3.f;
                                p13Var3.e = rl4.z(0.0f, f3, floatValue2, f3);
                                p13Var3.z.invalidate();
                                break;
                            default:
                                p13 p13Var4 = l13Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                p13Var4.g = floatValue3;
                                float f4 = p13Var4.f;
                                p13Var4.e = rl4.z(0.0f, f4, floatValue3, f4);
                                p13Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(m93.f);
                ofFloat.start();
            }
            p13Var.K = true;
            return;
        }
        byte b2 = 0;
        if (p13Var.V != 3) {
            n13 n13Var4 = p13Var.l;
            if (n13Var4 != null) {
                TLRPC.TL_messageMediaPoll e = n13Var4.e();
                TLRPC.PollAnswer j = p13Var.l.j();
                if (e != null && e.poll != null && j != null) {
                    TLRPC.PollAnswerVoters I1 = fi7.I1(e, j.option);
                    if (I1 != null && I1.voters > 0) {
                        fi7.A(e);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, p13Var.c0, p13Var.z.getContext());
            h8c h8cVar = null;
            io0 c = ko0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(fie.k(p13Var.c0));
            j19.s(c, cn.M(12.0f), 8.0f);
            c.V.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = p13Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p13Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    n13 n13Var5 = p13Var.l;
                    if (n13Var5 == null || !n13Var5.D()) {
                        if (p13Var.l.y()) {
                            y50.u(null, 2131745141, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        y50.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        y50.t(null, 2131745077, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                n13 n13Var6 = p13Var.l;
                if (n13Var6 == null || !n13Var6.D()) {
                    n13 n13Var7 = p13Var.l;
                    arrayList.add(xo6.M0((n13Var7 == null || !n13Var7.Q()) ? 2131754363 : 2131744299, null));
                    n13 n13Var8 = p13Var.l;
                    if (n13Var8 != null && n13Var8.Q()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                c8 c8Var = new c8(0, p13Var.c0, p13Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(xo6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(xo6.a0 ? 0 : cn.M(40.0f), 0, xo6.a0 ? cn.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(p13Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(p13Var.z.getContext());
                n9c.h(l8c.A8, p13Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (p13Var.w == null) {
                    b9cVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLMethod_messages_getMyStickers tLMethod_messages_getMyStickers = new TLMethod_messages_getMyStickers();
                    tLMethod_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(p13Var.r).sendRequest(tLMethod_messages_getMyStickers, new eq0((Object) p13Var, (Object) arrayList4, (Object) tLMethod_messages_getMyStickers, (byte) 20));
                    b9cVar = new b9c(p13Var.w, h8cVar, (byte) 4);
                    b9cVar.setLayoutManager(new di6());
                    b9cVar.i(new mt(arrayList4, (byte) 2));
                    b9cVar.setAdapter(new m13(p13Var, arrayList4));
                }
                b9cVar.setOnItemClickListener(new t(this, (byte) 17));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(p13Var.z.getContext(), p13Var.c0), mgf.o(-1, 8));
                ij ijVar = new ij(this, arrayList2, b9cVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, p13Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(ijVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(b9cVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - cn.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new fr1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                b36 b36Var2 = p13Var.q;
                int i8 = b36Var2.d + b36Var2.b;
                int min3 = ((int) (Math.min(p13Var.z.getWidth(), p13Var.z.getHeight() - i8) / 1.8f)) / 2;
                p13Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, mgf.d(-2, -2.0f, 49, 0.0f, (cn.M(84.0f) + ((int) ((p13Var.e + Math.max(r0 + min3, ((p13Var.z.getHeight() - i8) - p13Var.I) / 2)) + min3))) / cn.p, 0.0f, 0.0f));
                p13Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-cn.M(12.0f));
                p13Var.L.setAlpha(0.0f);
                p13Var.L.setScaleX(0.8f);
                p13Var.L.setScaleY(0.8f);
                p13Var.L.setPivotY(0.0f);
                p13Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                p13Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(m93.h).start();
                if (p13Var.P == null) {
                    e51 e51Var = new e51(p13Var, p13Var.z.getContext(), hwc.w0, p13Var.c0);
                    p13Var.P = e51Var;
                    e51Var.R0 = true;
                    e51Var.setPadding(0, cn.M(22.0f), 0, cn.M(22.0f));
                    p13Var.P.setClipChildren(false);
                    p13Var.P.setClipToPadding(false);
                    p13Var.P.setVisibility(0);
                    p13Var.P.setHint(xo6.M0(2131744298, null));
                    p13Var.P.setBubbleOffset(-cn.M(105.0f));
                    p13Var.P.setMiniBubblesOffset(-cn.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(p13Var.z.getContext());
                    p13Var.Q = frameLayout2;
                    frameLayout2.addView(p13Var.P, mgf.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    p13Var.z.addView(p13Var.Q, mgf.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                p13Var.P.setSelectedEmojis(p13Var.o);
                p13Var.P.setDelegate(new b13(p13Var));
                p13Var.P.m(null, null, false);
                p13Var.Q.setScaleY(0.6f);
                p13Var.Q.setScaleX(0.6f);
                p13Var.Q.setAlpha(0.0f);
                cn.h3(new a13(p13Var, (byte) 2), 10L);
                p13Var.K = true;
                p13Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                int i9 = 8;
                if (i2 != 0) {
                    if (i2 != 2 || p13Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        if (p13Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (p13Var.l.o(p13Var.V) && !p13Var.l.d()) {
                                y50.r(2131745176, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (p13Var.l.o(p13Var.V) && !p13Var.l.d()) {
                                y50.r(2131745136, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (p13Var.l.b()) {
                                y50.r(2131745419, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = p13Var.W;
                            if (document != null && p13Var.l.f(document)) {
                                arrayList6.add(ds1.m(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (p13Var.W != null) {
                                x57 e0 = x57.e0(p13Var.r);
                                TLRPC.Document document2 = p13Var.W;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= e0.m0.size()) {
                                        z = false;
                                        break;
                                    }
                                    TLRPC.Document document3 = (TLRPC.Document) e0.m0.get(i10);
                                    if (document3.id == document2.id) {
                                        e0.m0.remove(i10);
                                        e0.m0.add(0, document3);
                                        z = true;
                                        break;
                                    }
                                    i10++;
                                }
                                if (z) {
                                    arrayList5.add(xo6.Y(2131751521, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(xo6.Y(2131745489, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            p13Var.K = true;
                            p13Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            ve1 ve1Var = new ve1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, p13Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(ve1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(l8c.k7, l8c.j7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            k13 k13Var = new k13(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            p13Var.k = k13Var;
                            k13Var.e = true;
                            k13Var.c = (short) 150;
                            k13Var.g = true;
                            k13Var.setOutsideTouchable(true);
                            p13Var.k.setClippingEnabled(true);
                            p13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            p13Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                            p13Var.k.setInputMethodMode(2);
                            p13Var.k.getContentView().setFocusableInTouchMode(true);
                            b36 b36Var3 = p13Var.q;
                            int min4 = (Math.min(p13Var.z.getWidth(), p13Var.z.getHeight() - (b36Var3.d + b36Var3.b)) - cn.M(40.0f)) / 2;
                            int M2 = (int) ((cn.M(24.0f) - p13Var.e) + ((int) (p13Var.e + Math.max(r0 + min4 + (p13Var.G != null ? cn.M(40.0f) : 0), ((p13Var.z.getHeight() - r2) - p13Var.I) / 2) + min4)));
                            i3 = 0;
                            p13Var.k.showAtLocation(p13Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M2);
                            try {
                                p13Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = p13Var.e;
                            if (f2 != 0.0f) {
                                p13Var.f = f2;
                                final byte b3 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: e13
                                    public final /* synthetic */ l13 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b22 = b3;
                                        l13 l13Var = this.b;
                                        switch (b22) {
                                            case 0:
                                                p13 p13Var2 = l13Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                p13Var2.g = floatValue;
                                                float f22 = p13Var2.f;
                                                p13Var2.e = rl4.z(0.0f, f22, floatValue, f22);
                                                p13Var2.z.invalidate();
                                                break;
                                            case 1:
                                                p13 p13Var3 = l13Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                p13Var3.g = floatValue2;
                                                float f3 = p13Var3.f;
                                                p13Var3.e = rl4.z(0.0f, f3, floatValue2, f3);
                                                p13Var3.z.invalidate();
                                                break;
                                            default:
                                                p13 p13Var4 = l13Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                p13Var4.g = floatValue3;
                                                float f4 = p13Var4.f;
                                                p13Var4.e = rl4.z(0.0f, f4, floatValue3, f4);
                                                p13Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(m93.f);
                                ofFloat2.start();
                            }
                            i5 = i3;
                            while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
                                View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout2.P.getChildAt(i5);
                                if (childAt instanceof c8) {
                                    ((c8) childAt).n(12, i5 == 0 ? 1 : i3, i5 == actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() + (-1) ? 1 : i3);
                                }
                                i5++;
                            }
                        }
                    } else {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        if (p13Var.l.o(p13Var.V)) {
                            y50.r(2131745179, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean X = p13Var.l.X(p13Var.W);
                        if (X != null) {
                            if (X.booleanValue()) {
                                y50.r(2131745099, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                y50.r(2131745849, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (p13Var.l.G(p13Var.W)) {
                            arrayList8.add(xo6.L0(2131751687));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (p13Var.l.U(p13Var.W)) {
                            y50.r(2131745872, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean D0 = x57.e0(p13Var.r).D0(p13Var.W);
                        if (!fi7.R2(p13Var.W) && !fi7.Q3(p13Var.W)) {
                            if (D0) {
                                L0 = xo6.L0(2131751461);
                            } else if (x57.e0(p13Var.r).v() && fi7.G4(p13Var.W)) {
                                L0 = xo6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(D0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        p13Var.K = true;
                        p13Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        f13 f13Var = new f13(this, arrayList9, D0);
                        boolean a = p13Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            c8 c4 = t7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, p13Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(l8c.k7, l8c.j7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(f13Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        j13 j13Var = new j13(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        p13Var.k = j13Var;
                        j13Var.e = true;
                        j13Var.c = (short) 150;
                        j13Var.g = true;
                        j13Var.setOutsideTouchable(true);
                        p13Var.k.setClippingEnabled(true);
                        p13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        p13Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                        p13Var.k.setInputMethodMode(2);
                        p13Var.k.getContentView().setFocusableInTouchMode(true);
                        b36 b36Var4 = p13Var.q;
                        int min5 = (Math.min(p13Var.z.getWidth(), p13Var.z.getHeight() - (b36Var4.d + b36Var4.b)) - cn.M(40.0f)) / 2;
                        int M3 = (int) ((cn.M(24.0f) - p13Var.e) + ((int) (p13Var.e + Math.max(r0 + min5 + (p13Var.G != null ? cn.M(40.0f) : 0), ((p13Var.z.getHeight() - r2) - p13Var.I) / 2) + min5)));
                        p13Var.k.showAtLocation(p13Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            p13Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = p13Var.e;
                        if (f3 != 0.0f) {
                            p13Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b4 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: e13
                                public final /* synthetic */ l13 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b4;
                                    l13 l13Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            p13 p13Var2 = l13Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            p13Var2.g = floatValue;
                                            float f22 = p13Var2.f;
                                            p13Var2.e = rl4.z(0.0f, f22, floatValue, f22);
                                            p13Var2.z.invalidate();
                                            break;
                                        case 1:
                                            p13 p13Var3 = l13Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            p13Var3.g = floatValue2;
                                            float f32 = p13Var3.f;
                                            p13Var3.e = rl4.z(0.0f, f32, floatValue2, f32);
                                            p13Var3.z.invalidate();
                                            break;
                                        default:
                                            p13 p13Var4 = l13Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            p13Var4.g = floatValue3;
                                            float f4 = p13Var4.f;
                                            p13Var4.e = rl4.z(0.0f, f4, floatValue3, f4);
                                            p13Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(m93.f);
                            ofFloat3.start();
                        }
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (fi7.i4(p13Var.W) && !hwc.h(k5.a(p13Var.r).a).p()) {
                        if (p13Var.O == null) {
                            p19 p19Var = new p19(p13Var.z.getContext(), p13Var.c0);
                            p13Var.O = p19Var;
                            p13Var.z.addView(p19Var, mgf.c(-1.0f, -1));
                            p13Var.O.setOnClickListener(new c13(p13Var, b2));
                            z2 = true;
                            p13Var.O.b.y.setOnClickListener(new c13(p13Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        cn.X3(p13Var.O, false, 1.0f, z2, false);
                        cn.V3(p13Var.O, z2);
                        p13Var.O.setTranslationY(0.0f);
                        p13Var.K = true;
                        p13Var.z.invalidate();
                        try {
                            p13Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean D02 = x57.e0(p13Var.r).D0(p13Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    n13 n13Var9 = p13Var.l;
                    if (n13Var9 != null) {
                        if (n13Var9.o(p13Var.V) && !p13Var.l.d()) {
                            y50.u(null, 2131745141, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!p13Var.l.o(p13Var.V) || p13Var.l.d()) {
                            str = null;
                        } else {
                            str = null;
                            y50.u(null, 2131745136, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (p13Var.l.b()) {
                            y50.u(str, 2131745419, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (p13Var.l.h()) {
                            y50.u(str, 2131748866, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!fi7.Q3(p13Var.W)) {
                        if (!D02) {
                            i4 = (x57.e0(p13Var.r).v() && fi7.G4(p13Var.W)) ? 2131754367 : 2131751461;
                        }
                        arrayList11.add(xo6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(D02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    n13 n13Var10 = p13Var.l;
                    if (n13Var10 != null && (inputStickerSet = p13Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && n13Var10.Y()) {
                        arrayList11.add(xo6.a0(null, null, 2131742991, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (p13Var.p) {
                        y50.u(null, 2131751460, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (p13Var.a0 != null && p13Var.W != null) {
                        TLRPC.TL_messages_stickerSet o0 = x57.e0(p13Var.r).o0(p13Var.a0, true);
                        if (o0 != null && (n13Var2 = p13Var.l) != null && n13Var2.F()) {
                            TLRPC.StickerSet stickerSet = o0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                y50.t(null, 2131751146, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (o0 != null && o0.set.creator && (n13Var = p13Var.l) != null && n13Var.M()) {
                            y50.u(null, 2131751418, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    p13Var.K = true;
                    p13Var.z.invalidate();
                    h13 h13Var = new h13(this, arrayList12, D02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    p13Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, p13Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(h13Var);
                        int i16 = i9;
                        if (((Integer) arrayList12.get(i15)).intValue() == i16) {
                            int i17 = l8c.k7;
                            c5.c(i17, i17);
                            c5.i(0.1f, i17);
                        }
                        i15++;
                        i9 = i16;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    i13 i13Var = new i13(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    p13Var.k = i13Var;
                    i13Var.e = true;
                    i13Var.c = (short) 100;
                    i13Var.g = true;
                    i13Var.setOutsideTouchable(true);
                    p13Var.k.setClippingEnabled(true);
                    p13Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    p13Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                    p13Var.k.setInputMethodMode(2);
                    p13Var.k.getContentView().setFocusableInTouchMode(true);
                    b36 b36Var5 = p13Var.q;
                    int i18 = b36Var5.d + b36Var5.b;
                    if (p13Var.V == 1) {
                        min = Math.min(p13Var.z.getWidth(), p13Var.z.getHeight() - i18) - cn.M(40.0f);
                    } else {
                        boolean z3 = p13Var.S;
                        wga wgaVar = p13Var.z;
                        min = (int) (z3 ? Math.min(wgaVar.getWidth(), p13Var.z.getHeight() - i18) - cn.O(40.0f) : Math.min(wgaVar.getWidth(), p13Var.z.getHeight() - i18) / 1.8f);
                    }
                    int M4 = cn.M(24.0f) + ((int) (p13Var.e + Math.max(r0 + r2 + (p13Var.G != null ? cn.M(40.0f) : 0), ((p13Var.z.getHeight() - i18) - p13Var.I) / 2) + (min / 2)));
                    if (p13Var.S) {
                        M4 += cn.M(24.0f);
                    }
                    p13Var.k.showAtLocation(p13Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        p13Var.z.performHapticFeedback(0);
                    } catch (Exception unused5) {
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout10;
                }
            }
            i3 = 0;
            i5 = i3;
            while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
            }
        }
        i = 1;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, p13Var.c0, p13Var.z.getContext());
        h8c h8cVar2 = null;
        io0 c6 = ko0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(fie.k(p13Var.c0));
        j19.s(c6, cn.M(12.0f), 8.0f);
        c6.V.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = p13Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
