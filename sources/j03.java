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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class j03 implements Runnable {
    public final /* synthetic */ n03 a;

    public j03(n03 n03Var) {
        this.a = n03Var;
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
        l03 l03Var;
        l03 l03Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i4;
        String str;
        boolean z2;
        int i5;
        a7c a7cVar;
        y56 N;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        n03 n03Var = this.a;
        jn0 jn0Var = n03Var.t;
        if (n03Var.w == null || n03Var.m) {
            return;
        }
        n03Var.R = true;
        l03 l03Var3 = n03Var.l;
        if (l03Var3 != null && (N = l03Var3.N(n03Var.z)) != null) {
            N.T(jn0Var, pfe.k(n03Var.c0), true);
            N.t = false;
            N.b0();
            N.p = new og2(this, (byte) 17);
            ViewGroup viewGroup = N.H;
            e03 e03Var = new e03(this, viewGroup);
            n03Var.k = e03Var;
            e03Var.e = true;
            e03Var.c = (short) 150;
            e03Var.g = true;
            e03Var.setOutsideTouchable(true);
            n03Var.k.setClippingEnabled(true);
            n03Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            n03Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
            n03Var.k.setInputMethodMode(2);
            n03Var.k.getContentView().setFocusableInTouchMode(true);
            u16 u16Var = n03Var.q;
            int min2 = (Math.min(n03Var.z.getWidth(), n03Var.z.getHeight() - (u16Var.d + u16Var.b)) - cm.M(40.0f)) / 2;
            int M = (int) ((cm.M(24.0f) - n03Var.e) + ((int) (n03Var.e + Math.max(r2 + min2 + (n03Var.G != null ? cm.M(40.0f) : 0), ((n03Var.z.getHeight() - r3) - n03Var.I) / 2) + min2)));
            n03Var.k.showAtLocation(n03Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                n03Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = n03Var.e;
            if (f != 0.0f) {
                n03Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: c03
                    public final /* synthetic */ j03 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b2 = b;
                        j03 j03Var = this.b;
                        switch (b2) {
                            case 0:
                                n03 n03Var2 = j03Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                n03Var2.g = floatValue;
                                float f2 = n03Var2.f;
                                n03Var2.e = nk4.z(0.0f, f2, floatValue, f2);
                                n03Var2.z.invalidate();
                                break;
                            case 1:
                                n03 n03Var3 = j03Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                n03Var3.g = floatValue2;
                                float f3 = n03Var3.f;
                                n03Var3.e = nk4.z(0.0f, f3, floatValue2, f3);
                                n03Var3.z.invalidate();
                                break;
                            default:
                                n03 n03Var4 = j03Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                n03Var4.g = floatValue3;
                                float f4 = n03Var4.f;
                                n03Var4.e = nk4.z(0.0f, f4, floatValue3, f4);
                                n03Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(i83.f);
                ofFloat.start();
            }
            n03Var.K = true;
            return;
        }
        byte b2 = 0;
        if (n03Var.V != 3) {
            l03 l03Var4 = n03Var.l;
            if (l03Var4 != null) {
                TLRPC.TL_messageMediaPoll e = l03Var4.e();
                TLRPC.PollAnswer j = n03Var.l.j();
                if (e != null && e.poll != null && j != null) {
                    TLRPC.PollAnswerVoters F1 = ug7.F1(e, j.option);
                    if (F1 != null && F1.voters > 0) {
                        ug7.A(e);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, n03Var.c0, n03Var.z.getContext());
            f6c f6cVar = null;
            hn0 c = jn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(pfe.k(n03Var.c0));
            wz8.s(c, cm.M(12.0f), 8.0f);
            c.W.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = n03Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = n03Var.T;
                int i6 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    l03 l03Var5 = n03Var.l;
                    if (l03Var5 == null || !l03Var5.D()) {
                        if (n03Var.l.y()) {
                            y40.u(null, 2131745186, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        y40.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        y40.t(null, 2131745122, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                l03 l03Var6 = n03Var.l;
                if (l03Var6 == null || !l03Var6.D()) {
                    l03 l03Var7 = n03Var.l;
                    arrayList.add(on6.M0((l03Var7 == null || !l03Var7.Q()) ? 2131754363 : 2131744373, null));
                    l03 l03Var8 = n03Var.l;
                    if (l03Var8 != null && l03Var8.Q()) {
                        i6 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i6));
                    arrayList2.add(2);
                }
                c8 c8Var = new c8(0, n03Var.c0, n03Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(on6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(on6.a0 ? 0 : cm.M(40.0f), 0, on6.a0 ? cm.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(n03Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(n03Var.z.getContext());
                m7c.h(j6c.A8, n03Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (n03Var.w == null) {
                    a7cVar = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(n03Var.r).sendRequest(tL_messages_getMyStickers, new ep0((Object) n03Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    a7cVar = new a7c(n03Var.w, f6cVar, (byte) 4);
                    a7cVar.setLayoutManager(new ug6());
                    a7cVar.i(new ls(arrayList4, (byte) 2));
                    a7cVar.setAdapter(new k03(n03Var, arrayList4));
                }
                a7cVar.setOnItemClickListener(new t(this, (byte) 16));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(n03Var.z.getContext(), n03Var.c0), zdf.o(-1, 8));
                ii iiVar = new ii(this, arrayList2, a7cVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i7)).intValue(), (CharSequence) arrayList.get(i7), false, n03Var.c0);
                    c2.setTag(Integer.valueOf(i7));
                    c2.setOnClickListener(iiVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(a7cVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - cm.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new jq1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                u16 u16Var2 = n03Var.q;
                int i8 = u16Var2.d + u16Var2.b;
                int min3 = ((int) (Math.min(n03Var.z.getWidth(), n03Var.z.getHeight() - i8) / 1.8f)) / 2;
                n03Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, zdf.d(-2, -2.0f, 49, 0.0f, (cm.M(84.0f) + ((int) ((n03Var.e + Math.max(r0 + min3, ((n03Var.z.getHeight() - i8) - n03Var.I) / 2)) + min3))) / cm.p, 0.0f, 0.0f));
                n03Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-cm.M(12.0f));
                n03Var.L.setAlpha(0.0f);
                n03Var.L.setScaleX(0.8f);
                n03Var.L.setScaleY(0.8f);
                n03Var.L.setPivotY(0.0f);
                n03Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                n03Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(i83.h).start();
                if (n03Var.P == null) {
                    e41 e41Var = new e41(n03Var, n03Var.z.getContext(), ztc.w0, n03Var.c0);
                    n03Var.P = e41Var;
                    e41Var.R0 = true;
                    e41Var.setPadding(0, cm.M(22.0f), 0, cm.M(22.0f));
                    n03Var.P.setClipChildren(false);
                    n03Var.P.setClipToPadding(false);
                    n03Var.P.setVisibility(0);
                    n03Var.P.setHint(on6.M0(2131744372, null));
                    n03Var.P.setBubbleOffset(-cm.M(105.0f));
                    n03Var.P.setMiniBubblesOffset(-cm.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(n03Var.z.getContext());
                    n03Var.Q = frameLayout2;
                    frameLayout2.addView(n03Var.P, zdf.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    n03Var.z.addView(n03Var.Q, zdf.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                n03Var.P.setSelectedEmojis(n03Var.o);
                n03Var.P.setDelegate(new zz2(n03Var));
                n03Var.P.m(null, null, false);
                n03Var.Q.setScaleY(0.6f);
                n03Var.Q.setScaleX(0.6f);
                n03Var.Q.setAlpha(0.0f);
                cm.g3(new yz2(n03Var, (byte) 2), 10L);
                n03Var.K = true;
                n03Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                int i9 = 8;
                if (i2 != 0) {
                    if (i2 != 2 || n03Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        if (n03Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (n03Var.l.o(n03Var.V) && !n03Var.l.d()) {
                                y40.r(2131745221, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (n03Var.l.o(n03Var.V) && !n03Var.l.d()) {
                                y40.r(2131745181, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (n03Var.l.b()) {
                                y40.r(2131745464, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = n03Var.W;
                            if (document != null && n03Var.l.f(document)) {
                                arrayList6.add(fr1.m(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (n03Var.W != null) {
                                l47 d0 = l47.d0(n03Var.r);
                                TLRPC.Document document2 = n03Var.W;
                                int i10 = 0;
                                while (true) {
                                    if (i10 >= d0.m0.size()) {
                                        z = false;
                                        break;
                                    }
                                    TLRPC.Document document3 = (TLRPC.Document) d0.m0.get(i10);
                                    if (document3.id == document2.id) {
                                        d0.m0.remove(i10);
                                        d0.m0.add(0, document3);
                                        z = true;
                                        break;
                                    }
                                    i10++;
                                }
                                if (z) {
                                    arrayList5.add(on6.Y(2131751557, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(on6.Y(2131745534, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            n03Var.K = true;
                            n03Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            wd1 wd1Var = new wd1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, n03Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(wd1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(j6c.k7, j6c.j7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            i03 i03Var = new i03(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            n03Var.k = i03Var;
                            i03Var.e = true;
                            i03Var.c = (short) 150;
                            i03Var.g = true;
                            i03Var.setOutsideTouchable(true);
                            n03Var.k.setClippingEnabled(true);
                            n03Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            n03Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                            n03Var.k.setInputMethodMode(2);
                            n03Var.k.getContentView().setFocusableInTouchMode(true);
                            u16 u16Var3 = n03Var.q;
                            int min4 = (Math.min(n03Var.z.getWidth(), n03Var.z.getHeight() - (u16Var3.d + u16Var3.b)) - cm.M(40.0f)) / 2;
                            int M2 = (int) ((cm.M(24.0f) - n03Var.e) + ((int) (n03Var.e + Math.max(r0 + min4 + (n03Var.G != null ? cm.M(40.0f) : 0), ((n03Var.z.getHeight() - r2) - n03Var.I) / 2) + min4)));
                            i3 = 0;
                            n03Var.k.showAtLocation(n03Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M2);
                            try {
                                n03Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = n03Var.e;
                            if (f2 != 0.0f) {
                                n03Var.f = f2;
                                final byte b3 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: c03
                                    public final /* synthetic */ j03 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b22 = b3;
                                        j03 j03Var = this.b;
                                        switch (b22) {
                                            case 0:
                                                n03 n03Var2 = j03Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                n03Var2.g = floatValue;
                                                float f22 = n03Var2.f;
                                                n03Var2.e = nk4.z(0.0f, f22, floatValue, f22);
                                                n03Var2.z.invalidate();
                                                break;
                                            case 1:
                                                n03 n03Var3 = j03Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                n03Var3.g = floatValue2;
                                                float f3 = n03Var3.f;
                                                n03Var3.e = nk4.z(0.0f, f3, floatValue2, f3);
                                                n03Var3.z.invalidate();
                                                break;
                                            default:
                                                n03 n03Var4 = j03Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                n03Var4.g = floatValue3;
                                                float f4 = n03Var4.f;
                                                n03Var4.e = nk4.z(0.0f, f4, floatValue3, f4);
                                                n03Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(i83.f);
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
                        if (n03Var.l.o(n03Var.V)) {
                            y40.r(2131745224, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean W = n03Var.l.W(n03Var.W);
                        if (W != null) {
                            if (W.booleanValue()) {
                                y40.r(2131745144, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                y40.r(2131745894, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (n03Var.l.G(n03Var.W)) {
                            arrayList8.add(on6.L0(2131751723));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (n03Var.l.U(n03Var.W)) {
                            y40.r(2131745917, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean C0 = l47.d0(n03Var.r).C0(n03Var.W);
                        if (!ug7.M2(n03Var.W) && !ug7.J3(n03Var.W)) {
                            if (C0) {
                                L0 = on6.L0(2131751497);
                            } else if (l47.d0(n03Var.r).u() && ug7.z4(n03Var.W)) {
                                L0 = on6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        n03Var.K = true;
                        n03Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        d03 d03Var = new d03(this, arrayList9, C0);
                        boolean a = n03Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            c8 c4 = t7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, n03Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(j6c.k7, j6c.j7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(d03Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        h03 h03Var = new h03(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        n03Var.k = h03Var;
                        h03Var.e = true;
                        h03Var.c = (short) 150;
                        h03Var.g = true;
                        h03Var.setOutsideTouchable(true);
                        n03Var.k.setClippingEnabled(true);
                        n03Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        n03Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                        n03Var.k.setInputMethodMode(2);
                        n03Var.k.getContentView().setFocusableInTouchMode(true);
                        u16 u16Var4 = n03Var.q;
                        int min5 = (Math.min(n03Var.z.getWidth(), n03Var.z.getHeight() - (u16Var4.d + u16Var4.b)) - cm.M(40.0f)) / 2;
                        int M3 = (int) ((cm.M(24.0f) - n03Var.e) + ((int) (n03Var.e + Math.max(r0 + min5 + (n03Var.G != null ? cm.M(40.0f) : 0), ((n03Var.z.getHeight() - r2) - n03Var.I) / 2) + min5)));
                        n03Var.k.showAtLocation(n03Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            n03Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = n03Var.e;
                        if (f3 != 0.0f) {
                            n03Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b4 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: c03
                                public final /* synthetic */ j03 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b22 = b4;
                                    j03 j03Var = this.b;
                                    switch (b22) {
                                        case 0:
                                            n03 n03Var2 = j03Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            n03Var2.g = floatValue;
                                            float f22 = n03Var2.f;
                                            n03Var2.e = nk4.z(0.0f, f22, floatValue, f22);
                                            n03Var2.z.invalidate();
                                            break;
                                        case 1:
                                            n03 n03Var3 = j03Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            n03Var3.g = floatValue2;
                                            float f32 = n03Var3.f;
                                            n03Var3.e = nk4.z(0.0f, f32, floatValue2, f32);
                                            n03Var3.z.invalidate();
                                            break;
                                        default:
                                            n03 n03Var4 = j03Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            n03Var4.g = floatValue3;
                                            float f4 = n03Var4.f;
                                            n03Var4.e = nk4.z(0.0f, f4, floatValue3, f4);
                                            n03Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(i83.f);
                            ofFloat3.start();
                        }
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (ug7.b4(n03Var.W) && !ztc.h(k5.a(n03Var.r).a).p()) {
                        if (n03Var.O == null) {
                            c09 c09Var = new c09(n03Var.z.getContext(), n03Var.c0);
                            n03Var.O = c09Var;
                            n03Var.z.addView(c09Var, zdf.c(-1.0f, -1));
                            n03Var.O.setOnClickListener(new a03(n03Var, b2));
                            z2 = true;
                            n03Var.O.b.y.setOnClickListener(new a03(n03Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        cm.W3(n03Var.O, false, 1.0f, z2, false);
                        cm.U3(n03Var.O, z2);
                        n03Var.O.setTranslationY(0.0f);
                        n03Var.K = true;
                        n03Var.z.invalidate();
                        try {
                            n03Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean C02 = l47.d0(n03Var.r).C0(n03Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    l03 l03Var9 = n03Var.l;
                    if (l03Var9 != null) {
                        if (l03Var9.o(n03Var.V) && !n03Var.l.d()) {
                            y40.u(null, 2131745186, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!n03Var.l.o(n03Var.V) || n03Var.l.d()) {
                            str = null;
                        } else {
                            str = null;
                            y40.u(null, 2131745181, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (n03Var.l.b()) {
                            y40.u(str, 2131745464, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (n03Var.l.h()) {
                            y40.u(str, 2131748912, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!ug7.J3(n03Var.W)) {
                        if (!C02) {
                            i4 = (l47.d0(n03Var.r).u() && ug7.z4(n03Var.W)) ? 2131754367 : 2131751497;
                        }
                        arrayList11.add(on6.M0(i4, null));
                        arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    l03 l03Var10 = n03Var.l;
                    if (l03Var10 != null && (inputStickerSet = n03Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && l03Var10.X()) {
                        arrayList11.add(on6.a0(null, null, 2131743067, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (n03Var.p) {
                        y40.u(null, 2131751496, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (n03Var.a0 != null && n03Var.W != null) {
                        TLRPC.TL_messages_stickerSet n0 = l47.d0(n03Var.r).n0(n03Var.a0, true);
                        if (n0 != null && (l03Var2 = n03Var.l) != null && l03Var2.F()) {
                            TLRPC.StickerSet stickerSet = n0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                y40.t(null, 2131751182, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (n0 != null && n0.set.creator && (l03Var = n03Var.l) != null && l03Var.K()) {
                            y40.u(null, 2131751454, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    n03Var.K = true;
                    n03Var.z.invalidate();
                    f03 f03Var = new f03(this, arrayList12, C02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    n03Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, n03Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(f03Var);
                        int i16 = i9;
                        if (((Integer) arrayList12.get(i15)).intValue() == i16) {
                            int i17 = j6c.k7;
                            c5.c(i17, i17);
                            c5.i(0.1f, i17);
                        }
                        i15++;
                        i9 = i16;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    g03 g03Var = new g03(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    n03Var.k = g03Var;
                    g03Var.e = true;
                    g03Var.c = (short) 100;
                    g03Var.g = true;
                    g03Var.setOutsideTouchable(true);
                    n03Var.k.setClippingEnabled(true);
                    n03Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    n03Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                    n03Var.k.setInputMethodMode(2);
                    n03Var.k.getContentView().setFocusableInTouchMode(true);
                    u16 u16Var5 = n03Var.q;
                    int i18 = u16Var5.d + u16Var5.b;
                    if (n03Var.V == 1) {
                        min = Math.min(n03Var.z.getWidth(), n03Var.z.getHeight() - i18) - cm.M(40.0f);
                    } else {
                        boolean z3 = n03Var.S;
                        gfa gfaVar = n03Var.z;
                        min = (int) (z3 ? Math.min(gfaVar.getWidth(), n03Var.z.getHeight() - i18) - cm.O(40.0f) : Math.min(gfaVar.getWidth(), n03Var.z.getHeight() - i18) / 1.8f);
                    }
                    int M4 = cm.M(24.0f) + ((int) (n03Var.e + Math.max(r0 + r2 + (n03Var.G != null ? cm.M(40.0f) : 0), ((n03Var.z.getHeight() - i18) - n03Var.I) / 2) + (min / 2)));
                    if (n03Var.S) {
                        M4 += cm.M(24.0f);
                    }
                    n03Var.k.showAtLocation(n03Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        n03Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, n03Var.c0, n03Var.z.getContext());
        f6c f6cVar2 = null;
        hn0 c6 = jn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(pfe.k(n03Var.c0));
        wz8.s(c6, cm.M(12.0f), 8.0f);
        c6.W.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = n03Var.V;
        if (i2 != 3) {
        }
        i3 = 0;
        i5 = i3;
        while (i5 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
