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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ky2 implements Runnable {
    public final /* synthetic */ oy2 a;

    public ky2(oy2 oy2Var) {
        this.a = oy2Var;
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
        my2 my2Var;
        my2 my2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i5;
        String str;
        boolean z2;
        int i6;
        bwb bwbVar;
        byte b;
        ny5 J;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        oy2 oy2Var = this.a;
        jm0 jm0Var = oy2Var.t;
        if (oy2Var.w == null || oy2Var.m) {
            return;
        }
        oy2Var.R = true;
        my2 my2Var3 = oy2Var.l;
        if (my2Var3 != null && (J = my2Var3.J(oy2Var.z)) != null) {
            J.T(jm0Var, x1e.k(oy2Var.c0), true);
            J.t = false;
            J.b0();
            J.p = new be2(this, (byte) 18);
            ViewGroup viewGroup = J.G;
            fy2 fy2Var = new fy2(this, viewGroup);
            oy2Var.k = fy2Var;
            fy2Var.e = true;
            fy2Var.c = (short) 150;
            fy2Var.g = true;
            fy2Var.setOutsideTouchable(true);
            oy2Var.k.setClippingEnabled(true);
            oy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            oy2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
            oy2Var.k.setInputMethodMode(2);
            oy2Var.k.getContentView().setFocusableInTouchMode(true);
            nu5 nu5Var = oy2Var.q;
            int min2 = (Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - (nu5Var.d + nu5Var.b)) - pl.M(40.0f)) / 2;
            int M = (int) ((pl.M(24.0f) - oy2Var.e) + ((int) (oy2Var.e + Math.max(r2 + min2 + (oy2Var.G != null ? pl.M(40.0f) : 0), ((oy2Var.z.getHeight() - r3) - oy2Var.I) / 2) + min2)));
            oy2Var.k.showAtLocation(oy2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                oy2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = oy2Var.e;
            if (f != 0.0f) {
                oy2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: dy2
                    public final /* synthetic */ ky2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        ky2 ky2Var = this.b;
                        switch (b3) {
                            case 0:
                                oy2 oy2Var2 = ky2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oy2Var2.g = floatValue;
                                float f2 = oy2Var2.f;
                                oy2Var2.e = tg4.A(0.0f, f2, floatValue, f2);
                                oy2Var2.z.invalidate();
                                break;
                            case 1:
                                oy2 oy2Var3 = ky2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oy2Var3.g = floatValue2;
                                float f3 = oy2Var3.f;
                                oy2Var3.e = tg4.A(0.0f, f3, floatValue2, f3);
                                oy2Var3.z.invalidate();
                                break;
                            default:
                                oy2 oy2Var4 = ky2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                oy2Var4.g = floatValue3;
                                float f4 = oy2Var4.f;
                                oy2Var4.e = tg4.A(0.0f, f4, floatValue3, f4);
                                oy2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(j63.f);
                ofFloat.start();
            }
            oy2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (oy2Var.V != 3) {
            my2 my2Var4 = oy2Var.l;
            if (my2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = my2Var4.d();
                TLRPC.PollAnswer g = oy2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters F1 = e97.F1(d, g.option);
                    if (F1 != null && F1.voters > 0) {
                        e97.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, oy2Var.c0, oy2Var.z.getContext());
            hvb hvbVar = null;
            hm0 c = jm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(x1e.k(oy2Var.c0));
            xq8.r(c, pl.M(12.0f), 8.0f);
            c.S.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = oy2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = oy2Var.T;
                int i7 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    my2 my2Var5 = oy2Var.l;
                    if (my2Var5 == null || !my2Var5.y()) {
                        if (oy2Var.l.t()) {
                            a10.t(null, 2131745260, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        a10.s(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        a10.s(null, 2131745196, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                my2 my2Var6 = oy2Var.l;
                if (my2Var6 == null || !my2Var6.y()) {
                    my2 my2Var7 = oy2Var.l;
                    arrayList.add(ag6.M0((my2Var7 == null || !my2Var7.M()) ? 2131754363 : 2131744447, null));
                    my2 my2Var8 = oy2Var.l;
                    if (my2Var8 != null && my2Var8.M()) {
                        i7 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i7));
                    arrayList2.add(2);
                }
                b8 b8Var = new b8(0, oy2Var.c0, oy2Var.w, true, false);
                b8Var.setItemHeight(44);
                b8Var.j(ag6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                b8Var.getTextView().setPadding(ag6.a0 ? 0 : pl.M(40.0f), 0, ag6.a0 ? pl.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(oy2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(oy2Var.z.getContext());
                jwb.h(lvb.G8, oy2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (oy2Var.w == null) {
                    bwbVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(oy2Var.r).sendRequest(tL_messages_getMyStickers, new do0((Object) oy2Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    bwbVar = new bwb(oy2Var.w, hvbVar, (byte) 4);
                    bwbVar.setLayoutManager(new g96());
                    b = 1;
                    bwbVar.i(new xr(arrayList4, b));
                    bwbVar.setAdapter(new ly2(oy2Var, arrayList4));
                }
                bwbVar.setOnItemClickListener(new u(this, (byte) 16));
                frameLayout.addView(b8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new k8(oy2Var.z.getContext(), oy2Var.c0), j0f.o(-1, 8));
                boolean z3 = b;
                vh vhVar = new vh(this, arrayList2, bwbVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    b8 c2 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i8)).intValue(), (CharSequence) arrayList.get(i8), false, oy2Var.c0);
                    c2.setTag(Integer.valueOf(i8));
                    c2.setOnClickListener(vhVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(bwbVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - pl.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new gp1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                nu5 nu5Var2 = oy2Var.q;
                int i9 = nu5Var2.d + nu5Var2.b;
                int min3 = ((int) (Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - i9) / 1.8f)) / 2;
                oy2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, j0f.d(-2, -2.0f, 49, 0.0f, (pl.M(84.0f) + ((int) ((oy2Var.e + Math.max(r0 + min3, ((oy2Var.z.getHeight() - i9) - oy2Var.I) / 2)) + min3))) / pl.p, 0.0f, 0.0f));
                oy2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-pl.M(12.0f));
                oy2Var.L.setAlpha(0.0f);
                oy2Var.L.setScaleX(0.8f);
                oy2Var.L.setScaleY(0.8f);
                oy2Var.L.setPivotY(0.0f);
                oy2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                oy2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(j63.h).start();
                if (oy2Var.P == null) {
                    c31 c31Var = new c31(oy2Var, oy2Var.z.getContext(), nic.t0, oy2Var.c0);
                    oy2Var.P = c31Var;
                    c31Var.O0 = z3;
                    c31Var.setPadding(0, pl.M(22.0f), 0, pl.M(22.0f));
                    oy2Var.P.setClipChildren(false);
                    oy2Var.P.setClipToPadding(false);
                    oy2Var.P.setVisibility(0);
                    oy2Var.P.setHint(ag6.M0(2131744446, null));
                    oy2Var.P.setBubbleOffset(-pl.M(105.0f));
                    oy2Var.P.setMiniBubblesOffset(-pl.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(oy2Var.z.getContext());
                    oy2Var.Q = frameLayout2;
                    frameLayout2.addView(oy2Var.P, j0f.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    oy2Var.z.addView(oy2Var.Q, j0f.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                oy2Var.P.setSelectedEmojis(oy2Var.o);
                oy2Var.P.setDelegate(new ay2(oy2Var));
                oy2Var.P.m(null, null, false);
                oy2Var.Q.setScaleY(0.6f);
                oy2Var.Q.setScaleX(0.6f);
                oy2Var.Q.setAlpha(0.0f);
                pl.f3(new zx2(oy2Var, (byte) 2), 10L);
                oy2Var.K = true;
                oy2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                i4 = 0;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                if (i2 != 0) {
                    if (i2 != 2 || oy2Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        i3 = 0;
                        if (oy2Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (oy2Var.l.j(oy2Var.V) && !oy2Var.l.c()) {
                                cq1.q(2131745295, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (oy2Var.l.j(oy2Var.V) && !oy2Var.l.c()) {
                                cq1.q(2131745255, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (oy2Var.l.b()) {
                                cq1.q(2131745532, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = oy2Var.W;
                            if (document != null && oy2Var.l.e(document)) {
                                arrayList6.add(cq1.m(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (oy2Var.W != null) {
                                sw6 d0 = sw6.d0(oy2Var.r);
                                TLRPC.Document document2 = oy2Var.W;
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
                                    arrayList5.add(ag6.Y(2131751555, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(ag6.Y(2131745602, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            oy2Var.K = true;
                            oy2Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            sc1 sc1Var = new sc1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                b8 c3 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, oy2Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(sc1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(lvb.q7, lvb.p7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            jy2 jy2Var = new jy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            oy2Var.k = jy2Var;
                            jy2Var.e = true;
                            jy2Var.c = (short) 150;
                            jy2Var.g = true;
                            jy2Var.setOutsideTouchable(true);
                            oy2Var.k.setClippingEnabled(true);
                            oy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            oy2Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                            oy2Var.k.setInputMethodMode(2);
                            oy2Var.k.getContentView().setFocusableInTouchMode(true);
                            nu5 nu5Var3 = oy2Var.q;
                            int min4 = (Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - (nu5Var3.d + nu5Var3.b)) - pl.M(40.0f)) / 2;
                            int M2 = (int) ((pl.M(24.0f) - oy2Var.e) + ((int) (oy2Var.e + Math.max(r0 + min4 + (oy2Var.G != null ? pl.M(40.0f) : 0), ((oy2Var.z.getHeight() - r2) - oy2Var.I) / 2) + min4)));
                            i4 = 0;
                            oy2Var.k.showAtLocation(oy2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M2);
                            try {
                                oy2Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = oy2Var.e;
                            if (f2 != 0.0f) {
                                oy2Var.f = f2;
                                final byte b4 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: dy2
                                    public final /* synthetic */ ky2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b32 = b4;
                                        ky2 ky2Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                oy2 oy2Var2 = ky2Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                oy2Var2.g = floatValue;
                                                float f22 = oy2Var2.f;
                                                oy2Var2.e = tg4.A(0.0f, f22, floatValue, f22);
                                                oy2Var2.z.invalidate();
                                                break;
                                            case 1:
                                                oy2 oy2Var3 = ky2Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                oy2Var3.g = floatValue2;
                                                float f3 = oy2Var3.f;
                                                oy2Var3.e = tg4.A(0.0f, f3, floatValue2, f3);
                                                oy2Var3.z.invalidate();
                                                break;
                                            default:
                                                oy2 oy2Var4 = ky2Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                oy2Var4.g = floatValue3;
                                                float f4 = oy2Var4.f;
                                                oy2Var4.e = tg4.A(0.0f, f4, floatValue3, f4);
                                                oy2Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(j63.f);
                                ofFloat2.start();
                            }
                        }
                    } else {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        if (oy2Var.l.j(oy2Var.V)) {
                            cq1.q(2131745298, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean T = oy2Var.l.T(oy2Var.W);
                        if (T != null) {
                            if (T.booleanValue()) {
                                cq1.q(2131745218, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                cq1.q(2131745962, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (oy2Var.l.B(oy2Var.W)) {
                            arrayList8.add(ag6.L0(2131751721));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (oy2Var.l.R(oy2Var.W)) {
                            cq1.q(2131745985, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean C0 = sw6.d0(oy2Var.r).C0(oy2Var.W);
                        if (!e97.I2(oy2Var.W) && !e97.F3(oy2Var.W)) {
                            if (C0) {
                                L0 = ag6.L0(2131751495);
                            } else if (sw6.d0(oy2Var.r).u() && e97.v4(oy2Var.W)) {
                                L0 = ag6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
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
                        ey2 ey2Var = new ey2(this, arrayList9, C0);
                        boolean a = oy2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            b8 c4 = s7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, oy2Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(lvb.q7, lvb.p7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(ey2Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        iy2 iy2Var = new iy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        oy2Var.k = iy2Var;
                        iy2Var.e = true;
                        iy2Var.c = (short) 150;
                        iy2Var.g = true;
                        iy2Var.setOutsideTouchable(true);
                        oy2Var.k.setClippingEnabled(true);
                        oy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        oy2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                        oy2Var.k.setInputMethodMode(2);
                        oy2Var.k.getContentView().setFocusableInTouchMode(true);
                        nu5 nu5Var4 = oy2Var.q;
                        int min5 = (Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - (nu5Var4.d + nu5Var4.b)) - pl.M(40.0f)) / 2;
                        int M3 = (int) ((pl.M(24.0f) - oy2Var.e) + ((int) (oy2Var.e + Math.max(r0 + min5 + (oy2Var.G != null ? pl.M(40.0f) : 0), ((oy2Var.z.getHeight() - r2) - oy2Var.I) / 2) + min5)));
                        n8 n8Var = oy2Var.k;
                        fu fuVar = oy2Var.z;
                        i3 = 0;
                        n8Var.showAtLocation(fuVar, 0, (int) ((fuVar.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        n8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            oy2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = oy2Var.e;
                        if (f3 != 0.0f) {
                            oy2Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b5 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: dy2
                                public final /* synthetic */ ky2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    ky2 ky2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            oy2 oy2Var2 = ky2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            oy2Var2.g = floatValue;
                                            float f22 = oy2Var2.f;
                                            oy2Var2.e = tg4.A(0.0f, f22, floatValue, f22);
                                            oy2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            oy2 oy2Var3 = ky2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            oy2Var3.g = floatValue2;
                                            float f32 = oy2Var3.f;
                                            oy2Var3.e = tg4.A(0.0f, f32, floatValue2, f32);
                                            oy2Var3.z.invalidate();
                                            break;
                                        default:
                                            oy2 oy2Var4 = ky2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            oy2Var4.g = floatValue3;
                                            float f4 = oy2Var4.f;
                                            oy2Var4.e = tg4.A(0.0f, f4, floatValue3, f4);
                                            oy2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(j63.f);
                            ofFloat3.start();
                        }
                    }
                    i4 = i3;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (e97.X3(oy2Var.W) && !nic.h(k5.a(oy2Var.r).a).p()) {
                        if (oy2Var.O == null) {
                            cr8 cr8Var = new cr8(oy2Var.z.getContext(), oy2Var.c0);
                            oy2Var.O = cr8Var;
                            oy2Var.z.addView(cr8Var, j0f.c(-1.0f, -1));
                            oy2Var.O.setOnClickListener(new by2(oy2Var, b3));
                            z2 = true;
                            oy2Var.O.b.w.setOnClickListener(new by2(oy2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        pl.V3(oy2Var.O, false, 1.0f, z2, false);
                        pl.T3(oy2Var.O, z2);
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
                    boolean C02 = sw6.d0(oy2Var.r).C0(oy2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    my2 my2Var9 = oy2Var.l;
                    if (my2Var9 != null) {
                        if (my2Var9.j(oy2Var.V) && !oy2Var.l.c()) {
                            a10.t(null, 2131745260, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!oy2Var.l.j(oy2Var.V) || oy2Var.l.c()) {
                            str = null;
                        } else {
                            str = null;
                            a10.t(null, 2131745255, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (oy2Var.l.b()) {
                            a10.t(str, 2131745532, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (oy2Var.l.f()) {
                            a10.t(str, 2131748973, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!e97.F3(oy2Var.W)) {
                        if (!C02) {
                            i5 = (sw6.d0(oy2Var.r).u() && e97.v4(oy2Var.W)) ? 2131754367 : 2131751495;
                        }
                        arrayList11.add(ag6.M0(i5, null));
                        arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    my2 my2Var10 = oy2Var.l;
                    if (my2Var10 != null && (inputStickerSet = oy2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && my2Var10.U()) {
                        arrayList11.add(ag6.a0(null, null, 2131743141, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (oy2Var.p) {
                        a10.t(null, 2131751494, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (oy2Var.a0 != null && oy2Var.W != null) {
                        TLRPC.TL_messages_stickerSet n0 = sw6.d0(oy2Var.r).n0(oy2Var.a0, true);
                        if (n0 != null && (my2Var2 = oy2Var.l) != null && my2Var2.A()) {
                            TLRPC.StickerSet stickerSet = n0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                a10.s(null, 2131751180, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (n0 != null && n0.set.creator && (my2Var = oy2Var.l) != null && my2Var.I()) {
                            a10.t(null, 2131751452, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    oy2Var.K = true;
                    oy2Var.z.invalidate();
                    gy2 gy2Var = new gy2(this, arrayList12, C02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    oy2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        b8 c5 = s7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, oy2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(gy2Var);
                        if (((Integer) arrayList12.get(i15)).intValue() == 8) {
                            int i16 = lvb.q7;
                            c5.c(i16, i16);
                            c5.h(0.1f, i16);
                        }
                        i15++;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    hy2 hy2Var = new hy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    oy2Var.k = hy2Var;
                    hy2Var.e = true;
                    hy2Var.c = (short) 100;
                    hy2Var.g = true;
                    hy2Var.setOutsideTouchable(true);
                    oy2Var.k.setClippingEnabled(true);
                    oy2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    oy2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                    oy2Var.k.setInputMethodMode(2);
                    oy2Var.k.getContentView().setFocusableInTouchMode(true);
                    nu5 nu5Var5 = oy2Var.q;
                    int i17 = nu5Var5.d + nu5Var5.b;
                    if (oy2Var.V == 1) {
                        min = Math.min(oy2Var.z.getWidth(), oy2Var.z.getHeight() - i17) - pl.M(40.0f);
                    } else {
                        boolean z4 = oy2Var.S;
                        fu fuVar2 = oy2Var.z;
                        min = (int) (z4 ? Math.min(fuVar2.getWidth(), oy2Var.z.getHeight() - i17) - pl.O(40.0f) : Math.min(fuVar2.getWidth(), oy2Var.z.getHeight() - i17) / 1.8f);
                    }
                    int M4 = pl.M(24.0f) + ((int) (oy2Var.e + Math.max(r0 + r2 + (oy2Var.G != null ? pl.M(40.0f) : 0), ((oy2Var.z.getHeight() - i17) - oy2Var.I) / 2) + (min / 2)));
                    if (oy2Var.S) {
                        M4 += pl.M(24.0f);
                    }
                    i4 = 0;
                    oy2Var.k.showAtLocation(oy2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        oy2Var.z.performHapticFeedback(0);
                    } catch (Exception unused5) {
                    }
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout10;
                }
            }
            i6 = i4;
            while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
                View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout2.M.getChildAt(i6);
                if (childAt instanceof b8) {
                    ((b8) childAt).m(12, i6 == 0 ? 1 : i4, i6 == actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount() + (-1) ? 1 : i4);
                }
                i6++;
            }
        }
        i = 1;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, oy2Var.c0, oy2Var.z.getContext());
        hvb hvbVar2 = null;
        hm0 c6 = jm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(x1e.k(oy2Var.c0));
        xq8.r(c6, pl.M(12.0f), 8.0f);
        c6.S.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = oy2Var.V;
        if (i2 != 3) {
        }
        i6 = i4;
        while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
