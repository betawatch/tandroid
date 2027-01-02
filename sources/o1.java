// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.util.Log;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;
import java.util.WeakHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0cff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        int i;
        int i2;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout;
        boolean z;
        int i3;
        boolean z2;
        String L0;
        int min;
        yv2 yv2Var;
        yv2 yv2Var2;
        a5c a5cVar;
        int i4;
        String str;
        int i5;
        tve tveVar;
        uv5 N1;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        aw2 aw2Var = (aw2) this.b;
        bn0 bn0Var = aw2Var.t;
        if (aw2Var.w == null || aw2Var.m) {
            return;
        }
        aw2Var.R = true;
        yv2 yv2Var3 = aw2Var.l;
        byte b = 20;
        if (yv2Var3 != null && (N1 = yv2Var3.N1(aw2Var.z)) != null) {
            N1.T(bn0Var, n3h.k(aw2Var.c0), true);
            N1.t = false;
            N1.b0();
            N1.p = new w82(this, b);
            ViewGroup viewGroup = N1.H;
            tv2 tv2Var = new tv2(this, viewGroup);
            aw2Var.k = tv2Var;
            tv2Var.e = true;
            tv2Var.c = (short) 150;
            tv2Var.g = true;
            tv2Var.setOutsideTouchable(true);
            aw2Var.k.setClippingEnabled(true);
            aw2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            aw2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
            aw2Var.k.setInputMethodMode(2);
            aw2Var.k.getContentView().setFocusableInTouchMode(true);
            wr5 wr5Var = aw2Var.q;
            int min2 = (Math.min(aw2Var.z.getWidth(), aw2Var.z.getHeight() - (wr5Var.d + wr5Var.b)) - pm.M(40.0f)) / 2;
            int M = (int) ((pm.M(24.0f) - aw2Var.e) + ((int) (aw2Var.e + Math.max(r2 + min2 + (aw2Var.G != null ? pm.M(40.0f) : 0), ((aw2Var.z.getHeight() - r3) - aw2Var.I) / 2) + min2)));
            aw2Var.k.showAtLocation(aw2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                aw2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = aw2Var.e;
            if (f != 0.0f) {
                aw2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rv2
                    public final /* synthetic */ o1 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        o1 o1Var = this.b;
                        switch (b3) {
                            case 0:
                                aw2 aw2Var2 = (aw2) o1Var.b;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                aw2Var2.g = floatValue;
                                float f2 = aw2Var2.f;
                                aw2Var2.e = vd4.A(0.0f, f2, floatValue, f2);
                                aw2Var2.z.invalidate();
                                break;
                            case 1:
                                aw2 aw2Var3 = (aw2) o1Var.b;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                aw2Var3.g = floatValue2;
                                float f3 = aw2Var3.f;
                                aw2Var3.e = vd4.A(0.0f, f3, floatValue2, f3);
                                aw2Var3.z.invalidate();
                                break;
                            default:
                                aw2 aw2Var4 = (aw2) o1Var.b;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                aw2Var4.g = floatValue3;
                                float f4 = aw2Var4.f;
                                aw2Var4.e = vd4.A(0.0f, f4, floatValue3, f4);
                                aw2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(q33.f);
                ofFloat.start();
            }
            aw2Var.K = true;
            return;
        }
        if (aw2Var.V != 3) {
            yv2 yv2Var4 = aw2Var.l;
            if (yv2Var4 != null) {
                bfc r = yv2Var4.r();
                boc u = aw2Var.l.u();
                if (r != null && r.poll != null && u != null) {
                    coc J1 = n57.J1(r, u.option);
                    if (J1 != null && J1.voters > 0) {
                        n57.A(r);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, aw2Var.c0, aw2Var.z.getContext());
            ave aveVar = null;
            zm0 c = bn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout2, null, true);
            c.q(n3h.k(aw2Var.c0));
            qm8.s(c, pm.M(12.0f), 8.0f);
            c.V.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setBackground(c);
            i2 = aw2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                jpd jpdVar = aw2Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (jpdVar == null) {
                    yv2 yv2Var5 = aw2Var.l;
                    if (yv2Var5 == null || !yv2Var5.c1()) {
                        if (aw2Var.l.N0()) {
                            b50.u(null, 2131745111, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        b50.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        b50.t(null, 2131745047, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                yv2 yv2Var6 = aw2Var.l;
                if (yv2Var6 == null || !yv2Var6.c1()) {
                    yv2 yv2Var7 = aw2Var.l;
                    arrayList.add(md6.M0((yv2Var7 == null || !yv2Var7.f2()) ? 2131754363 : 2131744232, null));
                    yv2 yv2Var8 = aw2Var.l;
                    if (yv2Var8 != null && yv2Var8.f2()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                byte b3 = 20;
                c8 c8Var = new c8(0, aw2Var.c0, aw2Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(md6.M0(2131753710, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(md6.a0 ? 0 : pm.M(40.0f), 0, md6.a0 ? pm.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(aw2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(aw2Var.z.getContext());
                fwe.h(eve.A8, aw2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (aw2Var.w == null) {
                    tveVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new a0d());
                    hbe hbeVar = new hbe();
                    hbeVar.limit = 100;
                    ConnectionsManager.getInstance(aw2Var.r).sendRequest(hbeVar, new to0(aw2Var, arrayList4, hbeVar, b3));
                    byte b4 = 4;
                    tve tveVar2 = new tve(aw2Var.w, aveVar, b4);
                    tveVar2.setLayoutManager(new h66());
                    tveVar2.i(new ys(arrayList4, b4));
                    tveVar2.setAdapter(new st((Object) aw2Var, (Object) arrayList4, (byte) 3));
                    tveVar = tveVar2;
                }
                tveVar.setOnItemClickListener(new t(this, (byte) 17));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(aw2Var.z.getContext(), aw2Var.c0), f2i.o(-1, 8));
                aj ajVar = new aj(this, arrayList2, tveVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, aw2Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(ajVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(tveVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth() - pm.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout2.b(linearLayout);
                frameLayout.setOnClickListener(new to1(actionBarPopupWindow$ActionBarPopupWindowLayout2, (byte) 2));
                wr5 wr5Var2 = aw2Var.q;
                int i8 = wr5Var2.d + wr5Var2.b;
                int min3 = ((int) (Math.min(aw2Var.z.getWidth(), aw2Var.z.getHeight() - i8) / 1.8f)) / 2;
                aw2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, f2i.d(-2, -2.0f, 49, 0.0f, (pm.M(84.0f) + ((int) ((aw2Var.e + Math.max(r0 + min3, ((aw2Var.z.getHeight() - i8) - aw2Var.I) / 2)) + min3))) / pm.p, 0.0f, 0.0f));
                aw2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                actionBarPopupWindow$ActionBarPopupWindowLayout2.setTranslationY(-pm.M(12.0f));
                aw2Var.L.setAlpha(0.0f);
                aw2Var.L.setScaleX(0.8f);
                aw2Var.L.setScaleY(0.8f);
                aw2Var.L.setPivotY(0.0f);
                aw2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                aw2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(q33.h).start();
                if (aw2Var.P == null) {
                    f31 f31Var = new f31(aw2Var, aw2Var.z.getContext(), yhf.w0, aw2Var.c0);
                    aw2Var.P = f31Var;
                    f31Var.R0 = true;
                    f31Var.setPadding(0, pm.M(22.0f), 0, pm.M(22.0f));
                    aw2Var.P.setClipChildren(false);
                    aw2Var.P.setClipToPadding(false);
                    aw2Var.P.setVisibility(0);
                    aw2Var.P.setHint(md6.M0(2131744231, null));
                    aw2Var.P.setBubbleOffset(-pm.M(105.0f));
                    aw2Var.P.setMiniBubblesOffset(-pm.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(aw2Var.z.getContext());
                    aw2Var.Q = frameLayout2;
                    frameLayout2.addView(aw2Var.P, f2i.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    aw2Var.z.addView(aw2Var.Q, f2i.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                aw2Var.P.setSelectedEmojis(aw2Var.o);
                aw2Var.P.setDelegate(new ov2(aw2Var));
                aw2Var.P.m(null, null, false);
                aw2Var.Q.setScaleY(0.6f);
                aw2Var.Q.setScaleX(0.6f);
                aw2Var.Q.setAlpha(0.0f);
                pm.i3(new nv2(aw2Var, (byte) 2), 10L);
                aw2Var.K = true;
                aw2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                byte b5 = 1;
                byte b6 = 0;
                if (i2 != 0) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    if (i2 == 2 && aw2Var.l != null) {
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        if (aw2Var.l.Q(aw2Var.V)) {
                            b50.r(2131745149, arrayList5, arrayList7, valueOf4);
                            arrayList6.add(0);
                        }
                        Boolean F = aw2Var.l.F(aw2Var.W);
                        if (F != null) {
                            if (F.booleanValue()) {
                                b50.r(2131745069, arrayList5, arrayList7, valueOf);
                                arrayList6.add(1);
                            } else {
                                b50.r(2131745819, arrayList5, arrayList7, valueOf);
                                arrayList6.add(2);
                            }
                        }
                        if (aw2Var.l.M0(aw2Var.W)) {
                            arrayList5.add(md6.L0(2131751687));
                            arrayList7.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList6.add(3);
                        }
                        if (aw2Var.l.t0(aw2Var.W)) {
                            b50.r(2131745842, arrayList5, arrayList7, valueOf5);
                            arrayList6.add(4);
                        }
                        boolean D0 = ut6.e0(aw2Var.r).D0(aw2Var.W);
                        if (!n57.T2(aw2Var.W) && !n57.S3(aw2Var.W)) {
                            if (D0) {
                                L0 = md6.L0(2131751461);
                            } else if (ut6.e0(aw2Var.r).v() && n57.I4(aw2Var.W)) {
                                L0 = md6.L0(2131754367);
                            }
                            arrayList5.add(L0);
                            arrayList7.add(Integer.valueOf(D0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList6.add(5);
                        }
                        if (arrayList5.isEmpty()) {
                            return;
                        }
                        aw2Var.K = true;
                        aw2Var.z.invalidate();
                        int[] iArr = new int[arrayList7.size()];
                        for (int i9 = 0; i9 < arrayList7.size(); i9++) {
                            iArr[i9] = ((Integer) arrayList7.get(i9)).intValue();
                        }
                        sv2 sv2Var = new sv2(this, arrayList6, D0);
                        boolean a = aw2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        int i10 = 0;
                        while (i10 < arrayList5.size()) {
                            c8 c3 = t7.c(!a && i10 == 0, i10 == arrayList5.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout, ((Integer) arrayList7.get(i10)).intValue(), (CharSequence) arrayList5.get(i10), false, aw2Var.c0);
                            if (((Integer) arrayList6.get(i10)).intValue() == 4) {
                                c3.c(eve.k7, eve.j7);
                            }
                            c3.setTag(Integer.valueOf(i10));
                            c3.setOnClickListener(sv2Var);
                            i10++;
                        }
                        wv2 wv2Var = new wv2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        aw2Var.k = wv2Var;
                        wv2Var.e = true;
                        wv2Var.c = (short) 150;
                        wv2Var.g = true;
                        wv2Var.setOutsideTouchable(true);
                        aw2Var.k.setClippingEnabled(true);
                        aw2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        aw2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                        aw2Var.k.setInputMethodMode(2);
                        aw2Var.k.getContentView().setFocusableInTouchMode(true);
                        wr5 wr5Var3 = aw2Var.q;
                        int min4 = (Math.min(aw2Var.z.getWidth(), aw2Var.z.getHeight() - (wr5Var3.d + wr5Var3.b)) - pm.M(40.0f)) / 2;
                        int M2 = (int) ((pm.M(24.0f) - aw2Var.e) + ((int) (aw2Var.e + Math.max(r0 + min4 + (aw2Var.G != null ? pm.M(40.0f) : 0), ((aw2Var.z.getHeight() - r2) - aw2Var.I) / 2) + min4)));
                        aw2Var.k.showAtLocation(aw2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M2);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            aw2Var.z.performHapticFeedback(0);
                        } catch (Exception unused2) {
                        }
                        float f2 = aw2Var.e;
                        if (f2 != 0.0f) {
                            aw2Var.f = f2;
                            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b7 = 1;
                            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rv2
                                public final /* synthetic */ o1 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b7;
                                    o1 o1Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            aw2 aw2Var2 = (aw2) o1Var.b;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            aw2Var2.g = floatValue;
                                            float f22 = aw2Var2.f;
                                            aw2Var2.e = vd4.A(0.0f, f22, floatValue, f22);
                                            aw2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            aw2 aw2Var3 = (aw2) o1Var.b;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            aw2Var3.g = floatValue2;
                                            float f3 = aw2Var3.f;
                                            aw2Var3.e = vd4.A(0.0f, f3, floatValue2, f3);
                                            aw2Var3.z.invalidate();
                                            break;
                                        default:
                                            aw2 aw2Var4 = (aw2) o1Var.b;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            aw2Var4.g = floatValue3;
                                            float f4 = aw2Var4.f;
                                            aw2Var4.e = vd4.A(0.0f, f4, floatValue3, f4);
                                            aw2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat2.setDuration(350L);
                            ofFloat2.setInterpolator(q33.f);
                            ofFloat2.start();
                        }
                    } else if (aw2Var.l != null) {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                        if (aw2Var.l.Q(aw2Var.V) && !aw2Var.l.f()) {
                            b50.r(2131745146, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        if (aw2Var.l.Q(aw2Var.V) && !aw2Var.l.f()) {
                            b50.r(2131745106, arrayList8, arrayList10, valueOf3);
                            arrayList9.add(4);
                        }
                        if (aw2Var.l.b()) {
                            b50.r(2131745389, arrayList8, arrayList10, valueOf2);
                            arrayList9.add(3);
                        }
                        dsb dsbVar = aw2Var.W;
                        if (dsbVar != null && aw2Var.l.E1(dsbVar)) {
                            arrayList9.add(op1.m(2131754478, arrayList8, R.drawable.outline_caption_24, arrayList10, 11));
                        }
                        if (aw2Var.W != null) {
                            ut6 e0 = ut6.e0(aw2Var.r);
                            dsb dsbVar2 = aw2Var.W;
                            int i11 = 0;
                            while (true) {
                                if (i11 >= e0.m0.size()) {
                                    z2 = false;
                                    break;
                                }
                                dsb dsbVar3 = (dsb) e0.m0.get(i11);
                                if (dsbVar3.id == dsbVar2.id) {
                                    e0.m0.remove(i11);
                                    e0.m0.add(0, dsbVar3);
                                    z2 = true;
                                    break;
                                }
                                i11++;
                            }
                            if (z2) {
                                arrayList8.add(md6.Y(2131751521, "Delete", new Object[0]));
                                arrayList10.add(valueOf5);
                                arrayList9.add(1);
                            } else {
                                arrayList8.add(md6.Y(2131745459, "SaveToGIFs", new Object[0]));
                                arrayList10.add(Integer.valueOf(R.drawable.msg_gif_add));
                                arrayList9.add(2);
                            }
                            z = z2;
                        } else {
                            z = false;
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        aw2Var.K = true;
                        aw2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i12 = 0; i12 < arrayList10.size(); i12++) {
                            iArr2[i12] = ((Integer) arrayList10.get(i12)).intValue();
                        }
                        mc1 mc1Var = new mc1((Object) this, (Object) arrayList9, (byte) 24);
                        int i13 = 0;
                        while (i13 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout4, ((Integer) arrayList10.get(i13)).intValue(), (CharSequence) arrayList8.get(i13), false, aw2Var.c0);
                            c4.setTag(Integer.valueOf(i13));
                            c4.setOnClickListener(mc1Var);
                            if (z && i13 == arrayList8.size() - 1) {
                                c4.c(eve.k7, eve.j7);
                            }
                            i13++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout3 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                        xv2 xv2Var = new xv2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        aw2Var.k = xv2Var;
                        xv2Var.e = true;
                        xv2Var.c = (short) 150;
                        xv2Var.g = true;
                        xv2Var.setOutsideTouchable(true);
                        aw2Var.k.setClippingEnabled(true);
                        aw2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        aw2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                        aw2Var.k.setInputMethodMode(2);
                        aw2Var.k.getContentView().setFocusableInTouchMode(true);
                        wr5 wr5Var4 = aw2Var.q;
                        int min5 = (Math.min(aw2Var.z.getWidth(), aw2Var.z.getHeight() - (wr5Var4.d + wr5Var4.b)) - pm.M(40.0f)) / 2;
                        int M3 = (int) ((pm.M(24.0f) - aw2Var.e) + ((int) (aw2Var.e + Math.max(r0 + min5 + (aw2Var.G != null ? pm.M(40.0f) : 0), ((aw2Var.z.getHeight() - r2) - aw2Var.I) / 2) + min5)));
                        i3 = 0;
                        aw2Var.k.showAtLocation(aw2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        try {
                            aw2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = aw2Var.e;
                        if (f3 != 0.0f) {
                            aw2Var.f = f3;
                            final byte b8 = 2;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: rv2
                                public final /* synthetic */ o1 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b8;
                                    o1 o1Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            aw2 aw2Var2 = (aw2) o1Var.b;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            aw2Var2.g = floatValue;
                                            float f22 = aw2Var2.f;
                                            aw2Var2.e = vd4.A(0.0f, f22, floatValue, f22);
                                            aw2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            aw2 aw2Var3 = (aw2) o1Var.b;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            aw2Var3.g = floatValue2;
                                            float f32 = aw2Var3.f;
                                            aw2Var3.e = vd4.A(0.0f, f32, floatValue2, f32);
                                            aw2Var3.z.invalidate();
                                            break;
                                        default:
                                            aw2 aw2Var4 = (aw2) o1Var.b;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            aw2Var4.g = floatValue3;
                                            float f4 = aw2Var4.f;
                                            aw2Var4.e = vd4.A(0.0f, f4, floatValue3, f4);
                                            aw2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(q33.f);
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
                    if (n57.k4(aw2Var.W) && !yhf.h(l5.a(aw2Var.r).a).p()) {
                        if (aw2Var.O == null) {
                            wm8 wm8Var = new wm8(aw2Var.z.getContext(), aw2Var.c0);
                            aw2Var.O = wm8Var;
                            aw2Var.z.addView(wm8Var, f2i.c(-1.0f, -1));
                            aw2Var.O.setOnClickListener(new pv2(aw2Var, b6));
                            aw2Var.O.b.y.setOnClickListener(new pv2(aw2Var, b5));
                        }
                        pm.Y3(aw2Var.O, false, 1.0f, true, false);
                        pm.W3(aw2Var.O, true);
                        aw2Var.O.setTranslationY(0.0f);
                        aw2Var.K = true;
                        aw2Var.z.invalidate();
                        try {
                            aw2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean D02 = ut6.e0(aw2Var.r).D0(aw2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    yv2 yv2Var9 = aw2Var.l;
                    if (yv2Var9 != null) {
                        if (yv2Var9.Q(aw2Var.V) && !aw2Var.l.f()) {
                            b50.u(null, 2131745111, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!aw2Var.l.Q(aw2Var.V) || aw2Var.l.f()) {
                            str = null;
                        } else {
                            str = null;
                            b50.u(null, 2131745106, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (aw2Var.l.b()) {
                            b50.u(str, 2131745389, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (aw2Var.l.t()) {
                            b50.u(str, 2131748869, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!n57.S3(aw2Var.W)) {
                        if (!D02) {
                            i4 = (ut6.e0(aw2Var.r).v() && n57.I4(aw2Var.W)) ? 2131754367 : 2131751461;
                        }
                        arrayList11.add(md6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(D02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    yv2 yv2Var10 = aw2Var.l;
                    if (yv2Var10 != null && (a5cVar = aw2Var.a0) != null && !(a5cVar instanceof j5c) && yv2Var10.b3()) {
                        arrayList11.add(md6.a0(null, null, 2131742895, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (aw2Var.p) {
                        b50.u(null, 2131751460, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (aw2Var.a0 != null && aw2Var.W != null) {
                        jpd o0 = ut6.e0(aw2Var.r).o0(aw2Var.a0, true);
                        if (o0 != null && (yv2Var2 = aw2Var.l) != null && yv2Var2.g1()) {
                            uzc uzcVar = o0.set;
                            if (!uzcVar.emojis && !uzcVar.masks) {
                                b50.t(null, 2131751146, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (o0 != null && o0.set.creator && (yv2Var = aw2Var.l) != null && yv2Var.J1()) {
                            b50.u(null, 2131751418, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    aw2Var.K = true;
                    aw2Var.z.invalidate();
                    uv2 uv2Var = new uv2(this, arrayList12, D02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout2;
                    aw2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout5);
                    int i14 = 0;
                    while (i14 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList13.get(i14)).intValue(), (CharSequence) arrayList11.get(i14), false, aw2Var.c0);
                        c5.setTag(Integer.valueOf(i14));
                        c5.setOnClickListener(uv2Var);
                        if (((Integer) arrayList12.get(i14)).intValue() == 8) {
                            int i15 = eve.k7;
                            c5.c(i15, i15);
                            c5.i(0.1f, i15);
                        }
                        i14++;
                        actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                    vv2 vv2Var = new vv2(this, actionBarPopupWindow$ActionBarPopupWindowLayout7);
                    aw2Var.k = vv2Var;
                    vv2Var.e = true;
                    vv2Var.c = (short) 100;
                    vv2Var.g = true;
                    vv2Var.setOutsideTouchable(true);
                    aw2Var.k.setClippingEnabled(true);
                    aw2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    aw2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout7.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                    aw2Var.k.setInputMethodMode(2);
                    aw2Var.k.getContentView().setFocusableInTouchMode(true);
                    wr5 wr5Var5 = aw2Var.q;
                    int i16 = wr5Var5.d + wr5Var5.b;
                    if (aw2Var.V == 1) {
                        min = Math.min(aw2Var.z.getWidth(), aw2Var.z.getHeight() - i16) - pm.M(40.0f);
                    } else {
                        boolean z3 = aw2Var.S;
                        ey9 ey9Var = aw2Var.z;
                        min = (int) (z3 ? Math.min(ey9Var.getWidth(), aw2Var.z.getHeight() - i16) - pm.O(40.0f) : Math.min(ey9Var.getWidth(), aw2Var.z.getHeight() - i16) / 1.8f);
                    }
                    int M4 = pm.M(24.0f) + ((int) (aw2Var.e + Math.max(r0 + r2 + (aw2Var.G != null ? pm.M(40.0f) : 0), ((aw2Var.z.getHeight() - i16) - aw2Var.I) / 2) + (min / 2)));
                    if (aw2Var.S) {
                        M4 += pm.M(24.0f);
                    }
                    aw2Var.k.showAtLocation(aw2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout7.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        aw2Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout22 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, aw2Var.c0, aw2Var.z.getContext());
        ave aveVar2 = null;
        zm0 c6 = bn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout22, null, true);
        c6.q(n3h.k(aw2Var.c0));
        qm8.s(c6, pm.M(12.0f), 8.0f);
        c6.V.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout22.setBackground(c6);
        i2 = aw2Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount()) {
        }
    }

    private final void b() {
        boolean z;
        boolean z2;
        int i;
        uo3[] uo3VarArr;
        int i2;
        Layout layout;
        long j;
        xo3 xo3Var = (xo3) this.b;
        TextView textView = xo3Var.a;
        Editable editableText = textView.getEditableText();
        int i3 = 0;
        if (editableText == null) {
            xo3Var.g = false;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        vo3[] vo3VarArr = (vo3[]) editableText.getSpans(0, editableText.length(), vo3.class);
        int length = vo3VarArr.length;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < length) {
            vo3 vo3Var = vo3VarArr[i4];
            int spanStart = editableText.getSpanStart(vo3Var);
            int spanEnd = editableText.getSpanEnd(vo3Var);
            if (spanStart < 0 || spanEnd <= spanStart) {
                j = uptimeMillis;
            } else {
                j = uptimeMillis;
                if (j < (Math.max(0, vo3Var.c - 1) * 22) + vo3Var.a + 320) {
                    editableText.setSpan(vo3Var, spanStart, spanEnd, 33);
                    z3 = true;
                    i4++;
                    uptimeMillis = j;
                }
            }
            editableText.removeSpan(vo3Var);
            i4++;
            uptimeMillis = j;
        }
        long j2 = uptimeMillis;
        boolean z4 = true;
        uo3[] uo3VarArr2 = (uo3[]) editableText.getSpans(0, editableText.length(), uo3.class);
        int i5 = 0;
        for (int length2 = uo3VarArr2.length; i5 < length2; length2 = i2) {
            uo3 uo3Var = uo3VarArr2[i5];
            int spanStart2 = editableText.getSpanStart(uo3Var);
            int spanEnd2 = editableText.getSpanEnd(uo3Var);
            if (spanStart2 < 0 || spanEnd2 <= spanStart2) {
                i = i3;
                uo3VarArr = uo3VarArr2;
                i2 = length2;
                editableText.removeSpan(uo3Var);
            } else if (tm6.A(j2 - uo3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                editableText.removeSpan(uo3Var);
                i = i3;
                uo3VarArr = uo3VarArr2;
                i2 = length2;
            } else {
                long j3 = uo3Var.b;
                if (j3 <= 0) {
                    j3 = uo3Var.a;
                }
                if (j2 >= j3 - 16) {
                    if (uo3Var.e) {
                        i = i3;
                        uo3VarArr = uo3VarArr2;
                        i2 = length2;
                    } else {
                        uo3Var.e = z4;
                        gn3 gn3Var = xo3Var.h;
                        if (gn3Var != null) {
                            on3 on3Var = gn3Var.b;
                            float[] fArr = on3Var.H0;
                            un unVar = on3Var.c0;
                            if (unVar != null && unVar.c >= 0.2f && on3Var.v(fArr) && (layout = on3Var.f.a.I0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                int lineForOffset = layout.getLineForOffset(spanStart2);
                                i = i3;
                                float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                float primaryHorizontal2 = layout.getLineForOffset(spanEnd2) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd2) : layout.getLineRight(lineForOffset);
                                uo3VarArr = uo3VarArr2;
                                sn3 sn3Var = on3Var.x;
                                float f = primaryHorizontal + fArr[i];
                                i2 = length2;
                                z4 = true;
                                float lineTop = layout.getLineTop(lineForOffset) + fArr[1];
                                float max = Math.max(primaryHorizontal, primaryHorizontal2) + fArr[i];
                                float lineBottom = layout.getLineBottom(lineForOffset) + fArr[1];
                                int i6 = ((int) (on3Var.U * 2.5f)) + 2;
                                Random random = sn3Var.t;
                                float f2 = 0.5f;
                                int i7 = i6 + (random.nextFloat() < 0.5f ? 1 : i);
                                int i8 = i;
                                while (i8 < i7) {
                                    float f3 = f2;
                                    float f4 = max;
                                    float max2 = (Math.max(1.0f, max - f) * random.nextFloat()) + f;
                                    float A = vd4.A(lineBottom, lineTop, qm8.f(random, 0.85f, 0.15f), lineTop);
                                    float M = pm.M((random.nextFloat() * 7.0f) + 3.0f);
                                    sn3 sn3Var2 = sn3Var;
                                    double nextFloat = ((random.nextFloat() - f3) * 2.2f) - 1.5707963267948966d;
                                    sn3Var2.j(max2, A, ((float) Math.cos(nextFloat)) * M, ((float) Math.sin(nextFloat)) * M, qm8.f(random, 0.55f, 0.45f), qm8.f(random, f3, 0.55f));
                                    i8++;
                                    f2 = f3;
                                    sn3Var = sn3Var2;
                                    max = f4;
                                }
                            }
                        }
                        i = i3;
                        uo3VarArr = uo3VarArr2;
                        i2 = length2;
                        z4 = true;
                    }
                    editableText.setSpan(uo3Var, spanStart2, spanEnd2, 33);
                } else {
                    i = i3;
                    uo3VarArr = uo3VarArr2;
                    i2 = length2;
                }
                z3 = z4;
            }
            i5++;
            i3 = i;
            uo3VarArr2 = uo3VarArr;
        }
        for (to3 to3Var : (to3[]) editableText.getSpans(i3, editableText.length(), to3.class)) {
            if (to3Var.a != 0) {
                int spanStart3 = editableText.getSpanStart(to3Var);
                int spanEnd3 = editableText.getSpanEnd(to3Var);
                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                    long j4 = to3Var.a;
                    if (j4 == 0 || j2 < j4 + 300) {
                        editableText.setSpan(to3Var, spanStart3, spanEnd3, 33);
                        z3 = z4;
                    }
                }
                editableText.removeSpan(to3Var);
            }
        }
        wo3 wo3Var = xo3Var.j;
        if (wo3Var == null || xo3Var.m <= 0.0f || editableText.getSpanStart(wo3Var) < 0) {
            z = false;
            z2 = z3;
        } else {
            z = false;
            editableText.setSpan(xo3Var.j, 0, editableText.length(), 18);
            z2 = z4;
        }
        if (z2) {
            textView.postOnAnimation(this);
        } else {
            xo3Var.g = z;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        vm vmVar;
        boolean z2;
        float f;
        float f2;
        float hypot;
        float f3;
        float f4;
        int M;
        int i;
        byte b;
        long j;
        int i2;
        byte b2 = 4;
        char c = 2;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.b;
                y76 y76Var = s1Var.x;
                if (y76Var != null) {
                    CharacterStyle characterStyle = y76Var.i;
                    final String url = characterStyle instanceof dff ? ((dff) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        s1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = s1Var.H;
                    final float f5 = s1Var.y;
                    if (s1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) s1Var.x.i;
                        ny0 g = s98.g(1, null, s1Var.getContext(), false);
                        g.R = url;
                        g.S = false;
                        CharSequence[] charSequenceArr = {md6.M0(2131747349, null), md6.M0(2131751690, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: m1
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i3) {
                                s1 s1Var2 = (s1) o1.this.b;
                                e eVar = s1Var2.L;
                                if (i3 == 0) {
                                    s1Var2.d(clickableSpan, staticLayout, f5);
                                    return;
                                }
                                if (i3 == 1) {
                                    String str = url;
                                    pm.g(str);
                                    if (pm.H3()) {
                                        if (str.startsWith("@")) {
                                            sr2.u(null, 2131743016, d41.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            sr2.u(null, 2131749004, d41.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            sr2.u(null, 2131748557, d41.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        g.O = charSequenceArr;
                        g.N = onClickListener;
                        g.J0 = new n1(this, (byte) 0);
                        g.show();
                    }
                    s1Var.x = null;
                    return;
                }
                return;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.b;
                if (actionBarLayout.d == this) {
                    actionBarLayout.d = null;
                    actionBarLayout.g0(false, true, false);
                    return;
                }
                return;
            case 2:
                kb kbVar = (kb) this.b;
                ValueAnimator valueAnimator = kbVar.m;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                kbVar.m.start();
                return;
            case 3:
                sz szVar = (sz) this.b;
                if (szVar.R != this || (z = szVar.Q)) {
                    return;
                }
                szVar.R = null;
                if (!szVar.W.a) {
                    szVar.S = true;
                    return;
                }
                if (z) {
                    return;
                }
                szVar.d.setVisibility(0);
                f12 f12Var = (f12) szVar;
                f12Var.s1.setTranslationX(0.0f);
                f12Var.d.setTranslationY(f12Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                f12Var.V3 = animatorSet;
                n02 n02Var = f12Var.T3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(f12Var, n02Var, 0.0f, 400.0f));
                f12Var.V3.setDuration(400L);
                f12Var.V3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                n02Var.getClass();
                n02Var.a(f12Var, valueOf);
                f12Var.V3.start();
                eoa eoaVar = f12Var.U3;
                if (eoaVar != null) {
                    eoaVar.d();
                }
                eoa eoaVar2 = new eoa((Object) f12Var.d, (hl4) eoa.p, 0.0f);
                f12Var.U3 = eoaVar2;
                eoaVar2.m.a(f12Var.L0 ? 0.86f : 0.75f);
                f12Var.U3.m.b(350.0f);
                f12Var.U3.h();
                f12Var.H = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                f12Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(f12Var.f, hp.d, f12Var.h ? f12Var.n : 0));
                f12Var.y.setDuration(400L);
                f12Var.y.setStartDelay(20L);
                f12Var.y.setInterpolator(f12Var.I);
                ep epVar = new ep((int[]) null);
                f12Var.W3 = new jo1((Object) f12Var, (Object) epVar, (Object) f12Var.x, (byte) 12);
                f12Var.U3.a(new jx0(f12Var, b2));
                f12Var.y.addListener(new mz(f12Var, (byte) 2));
                epVar.d();
                jq7.e().k(101, 512);
                f12Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                f12Var.F();
                f12Var.b.invalidate();
                ofFloat.addUpdateListener(new mz1(f12Var, r11));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(q33.f);
                ofFloat.start();
                return;
            case 4:
                j30 j30Var = (j30) this.b;
                d40 d40Var = j30Var.H;
                if (MediaController.x().y0 != null) {
                    int i3 = d40Var.B2 + 1;
                    d40Var.B2 = i3;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            MediaController.x().k0(true, 13.0f);
                            return;
                        } else {
                            MediaController.x().k0(true, 7.0f);
                            pm.i3(this, 2000L);
                            return;
                        }
                    }
                    j30Var.w = true;
                    d40Var.z2 = 1;
                    if (MediaController.x().G()) {
                        d40Var.O0();
                    } else if (d40Var.z2 == 1) {
                        pm.r(d40Var.G2);
                        d40Var.D2 = 0L;
                    }
                    MediaController.x().k0(true, 4.0f);
                    pm.i3(this, 2000L);
                    return;
                }
                return;
            case 5:
                d40 d40Var2 = (d40) this.b;
                aof aofVar = MediaController.x().m0;
                long U = aofVar == null ? 0L : aofVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    d40Var2.C2 = System.currentTimeMillis();
                    return;
                }
                float f6 = d40Var2.A2;
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = currentTimeMillis - d40Var2.C2;
                d40Var2.C2 = currentTimeMillis;
                long j3 = currentTimeMillis - d40Var2.D2;
                int i4 = d40Var2.B2;
                float f7 = ((long) ((f6 * r1) + (((i4 == 1 ? 3L : i4 == 2 ? 6L : 12L) * j2) - j2))) / U;
                if (f7 < 0.0f) {
                    f7 = 0.0f;
                }
                d40Var2.A2 = f7;
                n57 n57Var = MediaController.x().y0;
                if (n57Var != null && n57Var.W3()) {
                    if (!MediaController.x().G()) {
                        MediaController.x().y0.b0 = d40Var2.A2;
                    }
                    d40Var2.S0(n57Var, false);
                }
                if (d40Var2.z2 == 1 && d40Var2.B2 > 0 && MediaController.x().G()) {
                    if (j3 > 200 || d40Var2.A2 == 0.0f) {
                        d40Var2.D2 = currentTimeMillis;
                        MediaController.x().f0(MediaController.x().y0, f7);
                    }
                    if (d40Var2.B2 <= 0 || d40Var2.A2 <= 0.0f) {
                        return;
                    }
                    pm.i3(d40Var2.G2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.S = new xj6();
                usersSelectActivity.T = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.K = false;
                s80 s80Var = (s80) this.b;
                usersSelectActivity.W = s80Var.e0();
                usersSelectActivity.n = new l0(this, (byte) 27);
                s80Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                e96 e96Var = (e96) this.b;
                ls3 ls3Var = e96Var.c;
                l90 l90Var = e96Var.a;
                if (e96Var.H) {
                    if (e96Var.x) {
                        e96Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        l90Var.d = currentAnimationTimeMillis;
                        l90Var.f = -1L;
                        l90Var.e = currentAnimationTimeMillis;
                        l90Var.g = 0.5f;
                    }
                    if ((l90Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > l90Var.f + l90Var.h) || !e96Var.e()) {
                        e96Var.H = false;
                        return;
                    }
                    if (e96Var.y) {
                        e96Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        ls3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (l90Var.e == 0) {
                        zi4.h("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = l90Var.a(currentAnimationTimeMillis2);
                    long j4 = currentAnimationTimeMillis2 - l90Var.e;
                    l90Var.e = currentAnimationTimeMillis2;
                    e96Var.J.scrollListBy((int) (j4 * ((a * 4.0f) + ((-4.0f) * a * a)) * l90Var.c));
                    WeakHashMap weakHashMap = eqf.a;
                    ls3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                o52 o52Var = (o52) this.b;
                pm.i3(o52Var.H, 1000L);
                vtb vtbVar = o52Var.n;
                if (vtbVar == null || vtbVar.document_id.isEmpty() || o52Var.x != 1.0f) {
                    return;
                }
                if (o52Var.y || ((vmVar = o52Var.b.k) != null && vmVar.B())) {
                    int i5 = o52Var.w + 1;
                    o52Var.w = i5;
                    o52Var.s++;
                    if (i5 > vtbVar.document_id.size() - 1) {
                        o52Var.w = 0;
                    }
                    int i6 = o52Var.s;
                    int[][] iArr = kd0.i0;
                    if (i6 > 6) {
                        o52Var.s = 0;
                    }
                    en enVar = new en(4, o52Var.r, vtbVar.document_id.get(o52Var.w).longValue());
                    o52Var.a = enVar;
                    o52Var.d.setAnimatedEmojiDrawable(enVar);
                    int[] iArr2 = iArr[o52Var.s];
                    int i7 = iArr2[0];
                    int i8 = iArr2[1];
                    int i9 = iArr2[2];
                    int i10 = iArr2[3];
                    k45 k45Var = new k45();
                    o52Var.f = k45Var;
                    k45Var.d(i7, i8, i9, i10);
                    o52Var.x = 0.0f;
                    o52Var.b();
                    o52Var.invalidate();
                    return;
                }
                return;
            case 9:
                ah0 ah0Var = (ah0) this.b;
                yg0 yg0Var = ah0Var.b;
                if (yg0Var == null) {
                    yg0Var = new yg0(ah0Var, b3);
                    ah0Var.b = yg0Var;
                }
                int i11 = ah0Var.c + 1;
                ah0Var.c = i11;
                yg0Var.b = i11;
                ah0Var.postDelayed(yg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 10:
                for (Thread thread : wl0.w.keySet()) {
                    if (!thread.isAlive()) {
                        wl0.w.remove(thread);
                    }
                }
                if (wl0.w.isEmpty()) {
                    wl0.x = false;
                    return;
                } else {
                    pm.i3(((wl0) this.b).p, 5000L);
                    return;
                }
            case 11:
                ny0 ny0Var = (ny0) this.b;
                if (ny0Var.J != this || (z2 = ny0Var.L)) {
                    return;
                }
                ny0Var.J = null;
                q33 q33Var = ny0Var.m0;
                if (z2) {
                    return;
                }
                ny0Var.b.setVisibility(0);
                ny0Var.g0();
                if (ny0Var.M) {
                    ny0Var.c.setLayerType(2, null);
                }
                boolean z3 = ny0Var.W0;
                ViewGroup viewGroup = ny0Var.b;
                if (z3) {
                    viewGroup.setTranslationX(pm.M(48.0f));
                    ny0Var.b.setAlpha(0.0f);
                    ny0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(pm.n, ny0Var.I())) + pm.M(10.0f) + ny0Var.L() + ny0Var.e);
                }
                ny0Var.b0();
                ny0Var.C0 = (byte) 1;
                ValueAnimator valueAnimator2 = ny0Var.D0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ny0Var.E0, 1.0f);
                ny0Var.D0 = ofFloat2;
                ofFloat2.addUpdateListener(new by0(ny0Var, (byte) 0));
                ny0Var.B0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(ny0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ny0Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ny0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new by0(ny0Var, (byte) 1));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(ny0Var.b0, hp.d, ny0Var.q0 ? ny0Var.r0 : 0));
                arrayList.add(ny0Var.D0);
                ny0Var.y(arrayList, true);
                ny0Var.B0.playTogether(arrayList);
                boolean z4 = ny0Var.W0;
                AnimatorSet animatorSet3 = ny0Var.B0;
                if (z4) {
                    animatorSet3.setDuration(250L);
                    ny0Var.B0.setInterpolator(q33.f);
                } else {
                    animatorSet3.setDuration(ny0Var.l0);
                    ny0Var.B0.setInterpolator(q33Var);
                }
                ny0Var.B0.setStartDelay(ny0Var.y ? 0L : 20L);
                ny0Var.B0.setInterpolator(q33Var);
                ny0Var.N0.d();
                ny0Var.B0.addListener(new gy0(ny0Var, (byte) 0));
                if (ny0Var.M0) {
                    jq7.e().k(101, 512);
                }
                ny0Var.B0.start();
                return;
            case 12:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (pm.r2(true)) {
                        if (i21.a) {
                            xc4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (i21.a) {
                        xc4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 13:
                hb1 hb1Var = (hb1) this.b;
                CameraView cameraView = hb1Var.d;
                if (cameraView == null || hb1Var.S || cameraView.getCameraSession() == null) {
                    return;
                }
                hb1Var.f.post(new zs0(this, (byte) 20));
                return;
            case 14:
                vb1 vb1Var = (vb1) this.b;
                vb1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                vb1Var.f.performHapticFeedback(0);
                Runnable runnable = vb1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                int i12 = 2;
                bd1 bd1Var = (bd1) this.b;
                gd1 gd1Var = bd1Var.f;
                if (gd1Var == null || bd1Var.e == null) {
                    return;
                }
                float[] fArr = bd1Var.h;
                float[] fArr2 = bd1Var.g;
                float width = gd1Var.getWidth();
                float height = gd1Var.getHeight();
                float f8 = Float.MAX_VALUE;
                float f9 = -3.4028235E38f;
                int i13 = 0;
                while (i13 < 4) {
                    bd1Var.d(gd1Var, i13 % 2 == 0 ? 0.0f : width, i13 < i12 ? 0.0f : height);
                    f8 = Math.min(f8, fArr2[1]);
                    f9 = Math.max(f9, fArr2[1]);
                    i13++;
                    i12 = 2;
                }
                float f10 = width / 2.0f;
                float f11 = height / 2.0f;
                float d = bd1Var.d(gd1Var, f10, f11);
                float f12 = fArr2[1];
                float d2 = bd1Var.d(gd1Var, width, f11) - d;
                float f13 = fArr2[1] - f12;
                if (width <= 0.0f) {
                    f = f8;
                    f2 = f9;
                    hypot = 1.0f;
                } else {
                    f = f8;
                    f2 = f9;
                    hypot = ((float) Math.hypot(d2, f13)) / f10;
                }
                bd1.g(gd1Var, fArr);
                bd1Var.e.d(d, f12, f, f2, (float) Math.toDegrees(Math.atan2(f13, d2)), hypot, gd1Var.getEditText().getPaint(), gd1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], gd1Var.getEditText().getLayout() != null ? gd1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = gd1Var.getParent();
                wc1 wc1Var = bd1Var.e;
                if (parent == null) {
                    wc1Var.e(null, null);
                } else {
                    wc1Var.e(gd1Var.x(-1), gd1Var.x(1));
                }
                bd1Var.e.postOnAnimation(this);
                return;
            case 16:
                gd1 gd1Var2 = (gd1) this.b;
                if (gd1Var2.isAttachedToWindow()) {
                    gd1Var2.z();
                    gd1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                f12 f12Var2 = (f12) this.b;
                if (f12Var2.F4 == this) {
                    f12Var2.F4 = null;
                    f12Var2.P0();
                    return;
                }
                return;
            case 18:
                k32 k32Var = (k32) this.b;
                if (k32Var.W) {
                    k32Var.R.clear();
                    k32Var.T.clear();
                    k32Var.U.clear();
                    k32Var.f();
                    return;
                }
                return;
            case 19:
                w52 w52Var = (w52) this.b;
                x52 x52Var = w52Var.T;
                if (x52Var.b0 == null || x52Var.c0) {
                    return;
                }
                int computeVerticalScrollOffset = x52Var.N.computeVerticalScrollOffset();
                boolean z5 = x52Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (w52Var.e() - w52Var.r) + w52Var.n;
                float max = Math.max(0.0f, (x52Var.T - Math.max(0, computeVerticalScrollOffset - x52Var.getListTopPadding())) - pm.M(52.0f));
                float max2 = Math.max(0.0f, ((x52Var.N.getMeasuredHeight() - (x52Var.T - computeVerticalScrollOffset)) - x52Var.getListTopPadding()) - pm.M(84.0f));
                float M2 = pm.M(32.0f);
                if (max < M2 && computeVerticalScrollOffset > x52Var.getListTopPadding()) {
                    f4 = -(1.0f - (max / M2));
                    M = pm.M(6.0f);
                } else {
                    if (max2 >= M2) {
                        f3 = 0.0f;
                        i = (int) f3;
                        if (Math.abs(i) > 0 && x52Var.N.canScrollVertically(i) && (f3 <= 0.0f || !z5)) {
                            x52Var.T += f3;
                            x52Var.N.scrollBy(0, i);
                            w52Var.invalidate();
                        }
                        w52Var.P = true;
                        w52Var.postDelayed(this, 15L);
                        return;
                    }
                    f4 = 1.0f - (max2 / M2);
                    M = pm.M(6.0f);
                }
                f3 = f4 * M;
                i = (int) f3;
                if (Math.abs(i) > 0) {
                    x52Var.T += f3;
                    x52Var.N.scrollBy(0, i);
                    w52Var.invalidate();
                }
                w52Var.P = true;
                w52Var.postDelayed(this, 15L);
                return;
            case 20:
                s62 s62Var = (s62) this.b;
                o1 o1Var = s62Var.j1;
                f12 f12Var3 = s62Var.d;
                jk8 jk8Var = s62Var.v1;
                if (jk8Var != null) {
                    EditTextBoldCursor editField = jk8Var.getEditField();
                    if (s62Var.W || editField == null || !s62Var.V || s62Var.t1 || pm.D || pm.E || !f12Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    f12Var3.v(editField);
                    pm.r(o1Var);
                    pm.i3(o1Var, 100L);
                    return;
                }
                return;
            case 21:
                jc2 jc2Var = (jc2) this.b;
                xj6 xj6Var = jc2Var.P;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                int i14 = 0;
                boolean z6 = false;
                while (i14 < xj6Var.m()) {
                    long j5 = xj6Var.j(i14);
                    char c2 = c;
                    int i15 = i14;
                    if (uptimeMillis2 - ((pwb) xj6Var.f(j5)).lastSpeakTime >= 500) {
                        xj6Var.l(j5);
                        l5 l5Var = jc2Var.C;
                        if (j5 > 0) {
                            w8d b22 = rd7.w1(l5Var.a).b2(Long.valueOf(j5));
                            StringBuilder o = qm8.o(j5, "remove from speaking ", " ");
                            o.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o.toString());
                            b = b3;
                            j = uptimeMillis2;
                        } else {
                            b = b3;
                            j = uptimeMillis2;
                            jlb O0 = rd7.w1(l5Var.a).O0(Long.valueOf(-j5));
                            StringBuilder o2 = qm8.o(j5, "remove from speaking ", " ");
                            o2.append(O0 == null ? null : O0.title);
                            Log.d("GroupCall", o2.toString());
                        }
                        i2 = i15 - 1;
                        z6 = true;
                    } else {
                        b = b3;
                        j = uptimeMillis2;
                        i2 = i15;
                    }
                    i14 = i2 + 1;
                    uptimeMillis2 = j;
                    c = c2;
                    b3 = b;
                }
                byte b4 = b3;
                char c3 = c;
                if (xj6Var.m() > 0) {
                    pm.i3(jc2Var.Q, 550L);
                }
                if (z6) {
                    jq7 f14 = jq7.f(jc2Var.C.a);
                    Long valueOf2 = Long.valueOf(jc2Var.c);
                    Long valueOf3 = Long.valueOf(jc2Var.b.id);
                    Object[] objArr = new Object[3];
                    objArr[b4] = valueOf2;
                    objArr[1] = valueOf3;
                    objArr[c3] = Boolean.FALSE;
                    f14.k(jq7.z2, objArr);
                    return;
                }
                return;
            case 22:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e) {
                    if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e;
                    }
                    return;
                } catch (NullPointerException e2) {
                    if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e2;
                    }
                    return;
                }
            case 23:
                ContactsActivity contactsActivity = (ContactsActivity) this.b;
                contactsActivity.b.Z();
                contactsActivity.j0 = false;
                return;
            case 24:
                a();
                return;
            case 25:
                kg3 kg3Var = (kg3) this.b;
                kg3Var.r0.onDismiss(kg3Var.z0);
                return;
            case 26:
                pm.r(this);
                on3 on3Var = (on3) this.b;
                if (on3Var.r != 1 || on3Var.s == null) {
                    return;
                }
                Editable text = on3Var.f.a.I0.getText();
                boolean z7 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis3 = SystemClock.uptimeMillis();
                r11 = on3Var.s.getRightMode() != 2 ? (byte) 0 : (byte) 1;
                long j6 = on3Var.v0;
                if (uptimeMillis3 - j6 >= 300) {
                    if (r11 == 0) {
                        if (z7 && uptimeMillis3 - on3Var.Y > 1200 && uptimeMillis3 - on3Var.u0 > 1200) {
                            on3Var.s.setRightMode(2);
                            on3Var.v0 = uptimeMillis3;
                        }
                    } else if (!z7 || on3Var.Y > j6) {
                        on3Var.s.setRightMode(0);
                        on3Var.v0 = uptimeMillis3;
                    }
                }
                pm.i3(this, 50L);
                return;
            case 27:
                rn3 rn3Var = (rn3) this.b;
                rn3Var.m1 = false;
                if (rn3Var.isAttachedToWindow() && rn3Var.getVisibility() == 0) {
                    rn3Var.invalidate();
                    rn3Var.m1 = true;
                    rn3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 28:
                b();
                return;
            default:
                if (!((mp3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((mp3) this.b).a.size()) {
                        lp3 lp3Var = (lp3) ((mp3) this.b).a.get(i16);
                        if (lp3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            lp3Var.recycle();
                            ((mp3) this.b).a.remove(i16);
                            ((mp3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((mp3) this.b).a.isEmpty() && ((mp3) this.b).c.isEmpty()) {
                    ((mp3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((mp3) this.b).h = true;
                    return;
                }
        }
    }
}
