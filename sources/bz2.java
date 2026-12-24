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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bz2 implements Runnable {
    public final /* synthetic */ fz2 a;

    public bz2(fz2 fz2Var) {
        this.a = fz2Var;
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
        dz2 dz2Var;
        dz2 dz2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i4;
        String str;
        boolean z2;
        int i5;
        f1c f1cVar;
        g16 I;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        fz2 fz2Var = this.a;
        sm0 sm0Var = fz2Var.t;
        if (fz2Var.w == null || fz2Var.m) {
            return;
        }
        fz2Var.R = true;
        dz2 dz2Var3 = fz2Var.l;
        if (dz2Var3 != null && (I = dz2Var3.I(fz2Var.z)) != null) {
            I.T(sm0Var, v7e.k(fz2Var.c0), true);
            I.t = false;
            I.b0();
            I.p = new pe2(this, (byte) 18);
            ViewGroup viewGroup = I.H;
            wy2 wy2Var = new wy2(this, viewGroup);
            fz2Var.k = wy2Var;
            wy2Var.e = true;
            wy2Var.c = (short) 150;
            wy2Var.g = true;
            wy2Var.setOutsideTouchable(true);
            fz2Var.k.setClippingEnabled(true);
            fz2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            fz2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
            fz2Var.k.setInputMethodMode(2);
            fz2Var.k.getContentView().setFocusableInTouchMode(true);
            hx5 hx5Var = fz2Var.q;
            int min2 = (Math.min(fz2Var.z.getWidth(), fz2Var.z.getHeight() - (hx5Var.d + hx5Var.b)) - bm.M(40.0f)) / 2;
            int M = (int) ((bm.M(24.0f) - fz2Var.e) + ((int) (fz2Var.e + Math.max(r2 + min2 + (fz2Var.G != null ? bm.M(40.0f) : 0), ((fz2Var.z.getHeight() - r3) - fz2Var.I) / 2) + min2)));
            fz2Var.k.showAtLocation(fz2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                fz2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = fz2Var.e;
            if (f != 0.0f) {
                fz2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: uy2
                    public final /* synthetic */ bz2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        bz2 bz2Var = this.b;
                        switch (b2) {
                            case 0:
                                fz2 fz2Var2 = bz2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                fz2Var2.g = floatValue;
                                float f2 = fz2Var2.f;
                                fz2Var2.e = ho4.z(0.0f, f2, floatValue, f2);
                                fz2Var2.z.invalidate();
                                break;
                            case 1:
                                fz2 fz2Var3 = bz2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                fz2Var3.g = floatValue2;
                                float f3 = fz2Var3.f;
                                fz2Var3.e = ho4.z(0.0f, f3, floatValue2, f3);
                                fz2Var3.z.invalidate();
                                break;
                            default:
                                fz2 fz2Var4 = bz2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                fz2Var4.g = floatValue3;
                                float f4 = fz2Var4.f;
                                fz2Var4.e = ho4.z(0.0f, f4, floatValue3, f4);
                                fz2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(a73.f);
                ofFloat.start();
            }
            fz2Var.K = true;
            return;
        }
        byte b2 = 0;
        if (fz2Var.V != 3) {
            dz2 dz2Var4 = fz2Var.l;
            if (dz2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = dz2Var4.d();
                TLRPC.PollAnswer g = fz2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters I1 = fc7.I1(d, g.option);
                    if (I1 != null && I1.voters > 0) {
                        fc7.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, fz2Var.c0, fz2Var.z.getContext());
            k0c k0cVar = null;
            qm0 c = sm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(v7e.k(fz2Var.c0));
            vu8.s(c, bm.M(12.0f), 8.0f);
            c.S.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = fz2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = fz2Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    dz2 dz2Var5 = fz2Var.l;
                    if (dz2Var5 == null || !dz2Var5.z()) {
                        if (fz2Var.l.u()) {
                            o40.u(null, 2131745172, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        o40.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        o40.t(null, 2131745108, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                dz2 dz2Var6 = fz2Var.l;
                if (dz2Var6 == null || !dz2Var6.z()) {
                    dz2 dz2Var7 = fz2Var.l;
                    arrayList.add(wi6.M0((dz2Var7 == null || !dz2Var7.M()) ? 2131754363 : 2131744330, null));
                    dz2 dz2Var8 = fz2Var.l;
                    if (dz2Var8 != null && dz2Var8.M()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                c8 c8Var = new c8(0, fz2Var.c0, fz2Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(wi6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(wi6.a0 ? 0 : bm.M(40.0f), 0, wi6.a0 ? bm.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(fz2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(fz2Var.z.getContext());
                r1c.h(p0c.A8, fz2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (fz2Var.w == null) {
                    f1cVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLMethod_messages_getMyStickers tLMethod_messages_getMyStickers = new TLMethod_messages_getMyStickers();
                    tLMethod_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(fz2Var.r).sendRequest(tLMethod_messages_getMyStickers, new mo0((Object) fz2Var, (Object) arrayList4, (Object) tLMethod_messages_getMyStickers, (byte) 20));
                    f1cVar = new f1c(fz2Var.w, k0cVar, (byte) 4);
                    f1cVar.setLayoutManager(new cc6());
                    f1cVar.i(new ks(arrayList4, (byte) 2));
                    f1cVar.setAdapter(new cz2(fz2Var, arrayList4));
                }
                f1cVar.setOnItemClickListener(new u(this, (byte) 16));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(fz2Var.z.getContext(), fz2Var.c0), n6f.o(-1, 8));
                hi hiVar = new hi(this, arrayList2, f1cVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, fz2Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(hiVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(f1cVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - bm.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new kp1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                hx5 hx5Var2 = fz2Var.q;
                int i8 = hx5Var2.d + hx5Var2.b;
                int min3 = ((int) (Math.min(fz2Var.z.getWidth(), fz2Var.z.getHeight() - i8) / 1.8f)) / 2;
                fz2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, n6f.d(-2, -2.0f, 49, 0.0f, (bm.M(84.0f) + ((int) ((fz2Var.e + Math.max(r0 + min3, ((fz2Var.z.getHeight() - i8) - fz2Var.I) / 2)) + min3))) / bm.p, 0.0f, 0.0f));
                fz2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-bm.M(12.0f));
                fz2Var.L.setAlpha(0.0f);
                fz2Var.L.setScaleX(0.8f);
                fz2Var.L.setScaleY(0.8f);
                fz2Var.L.setPivotY(0.0f);
                fz2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                fz2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(a73.h).start();
                if (fz2Var.P == null) {
                    j31 j31Var = new j31(fz2Var, fz2Var.z.getContext(), znc.t0, fz2Var.c0);
                    fz2Var.P = j31Var;
                    j31Var.O0 = true;
                    j31Var.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                    fz2Var.P.setClipChildren(false);
                    fz2Var.P.setClipToPadding(false);
                    fz2Var.P.setVisibility(0);
                    fz2Var.P.setHint(wi6.M0(2131744329, null));
                    fz2Var.P.setBubbleOffset(-bm.M(105.0f));
                    fz2Var.P.setMiniBubblesOffset(-bm.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(fz2Var.z.getContext());
                    fz2Var.Q = frameLayout2;
                    frameLayout2.addView(fz2Var.P, n6f.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    fz2Var.z.addView(fz2Var.Q, n6f.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                fz2Var.P.setSelectedEmojis(fz2Var.o);
                fz2Var.P.setDelegate(new ry2(fz2Var));
                fz2Var.P.m(null, null, false);
                fz2Var.Q.setScaleY(0.6f);
                fz2Var.Q.setScaleX(0.6f);
                fz2Var.Q.setAlpha(0.0f);
                bm.h3(new py2(fz2Var, (byte) 2), 10L);
                fz2Var.K = true;
                fz2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                int i9 = 8;
                if (i2 != 0) {
                    if (i2 != 2 || fz2Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        if (fz2Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (fz2Var.l.k(fz2Var.V) && !fz2Var.l.c()) {
                                o40.r(2131745207, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (fz2Var.l.k(fz2Var.V) && !fz2Var.l.c()) {
                                o40.r(2131745167, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (fz2Var.l.b()) {
                                o40.r(2131745450, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = fz2Var.W;
                            if (document != null && fz2Var.l.e(document)) {
                                arrayList6.add(o40.g(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (fz2Var.W != null) {
                                uz6 e0 = uz6.e0(fz2Var.r);
                                TLRPC.Document document2 = fz2Var.W;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= e0.j0.size()) {
                                        z = false;
                                        break;
                                    }
                                    TLRPC.Document document3 = (TLRPC.Document) e0.j0.get(i10);
                                    if (document3.id == document2.id) {
                                        e0.j0.remove(i10);
                                        e0.j0.add(0, document3);
                                        z = true;
                                        break;
                                    }
                                    i10++;
                                }
                                if (z) {
                                    arrayList5.add(wi6.Y(2131751554, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(wi6.Y(2131745520, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            fz2Var.K = true;
                            fz2Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            cd1 cd1Var = new cd1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, fz2Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(cd1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(p0c.k7, p0c.j7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            az2 az2Var = new az2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            fz2Var.k = az2Var;
                            az2Var.e = true;
                            az2Var.c = (short) 150;
                            az2Var.g = true;
                            az2Var.setOutsideTouchable(true);
                            fz2Var.k.setClippingEnabled(true);
                            fz2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            fz2Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                            fz2Var.k.setInputMethodMode(2);
                            fz2Var.k.getContentView().setFocusableInTouchMode(true);
                            hx5 hx5Var3 = fz2Var.q;
                            int min4 = (Math.min(fz2Var.z.getWidth(), fz2Var.z.getHeight() - (hx5Var3.d + hx5Var3.b)) - bm.M(40.0f)) / 2;
                            int M2 = (int) ((bm.M(24.0f) - fz2Var.e) + ((int) (fz2Var.e + Math.max(r0 + min4 + (fz2Var.G != null ? bm.M(40.0f) : 0), ((fz2Var.z.getHeight() - r2) - fz2Var.I) / 2) + min4)));
                            i3 = 0;
                            fz2Var.k.showAtLocation(fz2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M2);
                            try {
                                fz2Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = fz2Var.e;
                            if (f2 != 0.0f) {
                                fz2Var.f = f2;
                                final byte b3 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: uy2
                                    public final /* synthetic */ bz2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b22 = b3;
                                        bz2 bz2Var = this.b;
                                        switch (b22) {
                                            case 0:
                                                fz2 fz2Var2 = bz2Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                fz2Var2.g = floatValue;
                                                float f22 = fz2Var2.f;
                                                fz2Var2.e = ho4.z(0.0f, f22, floatValue, f22);
                                                fz2Var2.z.invalidate();
                                                break;
                                            case 1:
                                                fz2 fz2Var3 = bz2Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                fz2Var3.g = floatValue2;
                                                float f3 = fz2Var3.f;
                                                fz2Var3.e = ho4.z(0.0f, f3, floatValue2, f3);
                                                fz2Var3.z.invalidate();
                                                break;
                                            default:
                                                fz2 fz2Var4 = bz2Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                fz2Var4.g = floatValue3;
                                                float f4 = fz2Var4.f;
                                                fz2Var4.e = ho4.z(0.0f, f4, floatValue3, f4);
                                                fz2Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(a73.f);
                                ofFloat2.start();
                            }
                            i5 = i3;
                            while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
                                View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(i5);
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
                        if (fz2Var.l.k(fz2Var.V)) {
                            o40.r(2131745210, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean T = fz2Var.l.T(fz2Var.W);
                        if (T != null) {
                            if (T.booleanValue()) {
                                o40.r(2131745130, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                o40.r(2131745880, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (fz2Var.l.C(fz2Var.W)) {
                            arrayList8.add(wi6.L0(2131751720));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (fz2Var.l.R(fz2Var.W)) {
                            o40.r(2131745903, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean D0 = uz6.e0(fz2Var.r).D0(fz2Var.W);
                        if (!fc7.N2(fz2Var.W) && !fc7.O3(fz2Var.W)) {
                            if (D0) {
                                L0 = wi6.L0(2131751494);
                            } else if (uz6.e0(fz2Var.r).v() && fc7.E4(fz2Var.W)) {
                                L0 = wi6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(D0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        fz2Var.K = true;
                        fz2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        vy2 vy2Var = new vy2(this, arrayList9, D0);
                        boolean a = fz2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            c8 c4 = t7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, fz2Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(p0c.k7, p0c.j7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(vy2Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        zy2 zy2Var = new zy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        fz2Var.k = zy2Var;
                        zy2Var.e = true;
                        zy2Var.c = (short) 150;
                        zy2Var.g = true;
                        zy2Var.setOutsideTouchable(true);
                        fz2Var.k.setClippingEnabled(true);
                        fz2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        fz2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                        fz2Var.k.setInputMethodMode(2);
                        fz2Var.k.getContentView().setFocusableInTouchMode(true);
                        hx5 hx5Var4 = fz2Var.q;
                        int min5 = (Math.min(fz2Var.z.getWidth(), fz2Var.z.getHeight() - (hx5Var4.d + hx5Var4.b)) - bm.M(40.0f)) / 2;
                        int M3 = (int) ((bm.M(24.0f) - fz2Var.e) + ((int) (fz2Var.e + Math.max(r0 + min5 + (fz2Var.G != null ? bm.M(40.0f) : 0), ((fz2Var.z.getHeight() - r2) - fz2Var.I) / 2) + min5)));
                        fz2Var.k.showAtLocation(fz2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            fz2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = fz2Var.e;
                        if (f3 != 0.0f) {
                            fz2Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b4 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: uy2
                                public final /* synthetic */ bz2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b4;
                                    bz2 bz2Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            fz2 fz2Var2 = bz2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            fz2Var2.g = floatValue;
                                            float f22 = fz2Var2.f;
                                            fz2Var2.e = ho4.z(0.0f, f22, floatValue, f22);
                                            fz2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            fz2 fz2Var3 = bz2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            fz2Var3.g = floatValue2;
                                            float f32 = fz2Var3.f;
                                            fz2Var3.e = ho4.z(0.0f, f32, floatValue2, f32);
                                            fz2Var3.z.invalidate();
                                            break;
                                        default:
                                            fz2 fz2Var4 = bz2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            fz2Var4.g = floatValue3;
                                            float f4 = fz2Var4.f;
                                            fz2Var4.e = ho4.z(0.0f, f4, floatValue3, f4);
                                            fz2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(a73.f);
                            ofFloat3.start();
                        }
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (fc7.g4(fz2Var.W) && !znc.h(k5.a(fz2Var.r).a).p()) {
                        if (fz2Var.O == null) {
                            bv8 bv8Var = new bv8(fz2Var.z.getContext(), fz2Var.c0);
                            fz2Var.O = bv8Var;
                            fz2Var.z.addView(bv8Var, n6f.c(-1.0f, -1));
                            fz2Var.O.setOnClickListener(new sy2(fz2Var, b2));
                            z2 = true;
                            fz2Var.O.b.y.setOnClickListener(new sy2(fz2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        bm.X3(fz2Var.O, false, 1.0f, z2, false);
                        bm.V3(fz2Var.O, z2);
                        fz2Var.O.setTranslationY(0.0f);
                        fz2Var.K = true;
                        fz2Var.z.invalidate();
                        try {
                            fz2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean D02 = uz6.e0(fz2Var.r).D0(fz2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    dz2 dz2Var9 = fz2Var.l;
                    if (dz2Var9 != null) {
                        if (dz2Var9.k(fz2Var.V) && !fz2Var.l.c()) {
                            o40.u(null, 2131745172, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!fz2Var.l.k(fz2Var.V) || fz2Var.l.c()) {
                            str = null;
                        } else {
                            str = null;
                            o40.u(null, 2131745167, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (fz2Var.l.b()) {
                            o40.u(str, 2131745450, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (fz2Var.l.f()) {
                            o40.u(str, 2131748899, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!fc7.O3(fz2Var.W)) {
                        if (!D02) {
                            i4 = (uz6.e0(fz2Var.r).v() && fc7.E4(fz2Var.W)) ? 2131754367 : 2131751494;
                        }
                        arrayList11.add(wi6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(D02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    dz2 dz2Var10 = fz2Var.l;
                    if (dz2Var10 != null && (inputStickerSet = fz2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && dz2Var10.U()) {
                        arrayList11.add(wi6.a0(null, null, 2131743022, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (fz2Var.p) {
                        o40.u(null, 2131751493, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (fz2Var.a0 != null && fz2Var.W != null) {
                        TLRPC.TL_messages_stickerSet o0 = uz6.e0(fz2Var.r).o0(fz2Var.a0, true);
                        if (o0 != null && (dz2Var2 = fz2Var.l) != null && dz2Var2.B()) {
                            TLRPC.StickerSet stickerSet = o0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                o40.t(null, 2131751179, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (o0 != null && o0.set.creator && (dz2Var = fz2Var.l) != null && dz2Var.H()) {
                            o40.u(null, 2131751451, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    fz2Var.K = true;
                    fz2Var.z.invalidate();
                    xy2 xy2Var = new xy2(this, arrayList12, D02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    fz2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, fz2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(xy2Var);
                        int i16 = i9;
                        if (((Integer) arrayList12.get(i15)).intValue() == i16) {
                            int i17 = p0c.k7;
                            c5.c(i17, i17);
                            c5.i(0.1f, i17);
                        }
                        i15++;
                        i9 = i16;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    yy2 yy2Var = new yy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    fz2Var.k = yy2Var;
                    yy2Var.e = true;
                    yy2Var.c = (short) 100;
                    yy2Var.g = true;
                    yy2Var.setOutsideTouchable(true);
                    fz2Var.k.setClippingEnabled(true);
                    fz2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    fz2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    fz2Var.k.setInputMethodMode(2);
                    fz2Var.k.getContentView().setFocusableInTouchMode(true);
                    hx5 hx5Var5 = fz2Var.q;
                    int i18 = hx5Var5.d + hx5Var5.b;
                    if (fz2Var.V == 1) {
                        min = Math.min(fz2Var.z.getWidth(), fz2Var.z.getHeight() - i18) - bm.M(40.0f);
                    } else {
                        boolean z3 = fz2Var.S;
                        k9a k9aVar = fz2Var.z;
                        min = (int) (z3 ? Math.min(k9aVar.getWidth(), fz2Var.z.getHeight() - i18) - bm.O(40.0f) : Math.min(k9aVar.getWidth(), fz2Var.z.getHeight() - i18) / 1.8f);
                    }
                    int M4 = bm.M(24.0f) + ((int) (fz2Var.e + Math.max(r0 + r2 + (fz2Var.G != null ? bm.M(40.0f) : 0), ((fz2Var.z.getHeight() - i18) - fz2Var.I) / 2) + (min / 2)));
                    if (fz2Var.S) {
                        M4 += bm.M(24.0f);
                    }
                    fz2Var.k.showAtLocation(fz2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        fz2Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, fz2Var.c0, fz2Var.z.getContext());
        k0c k0cVar2 = null;
        qm0 c6 = sm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(v7e.k(fz2Var.c0));
        vu8.s(c6, bm.M(12.0f), 8.0f);
        c6.S.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = fz2Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
