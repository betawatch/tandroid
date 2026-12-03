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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ly2 implements Runnable {
    public final /* synthetic */ py2 a;

    public ly2(py2 py2Var) {
        this.a = py2Var;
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
        ny2 ny2Var;
        ny2 ny2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i5;
        String str;
        boolean z2;
        int i6;
        mub mubVar;
        byte b;
        dy5 J;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        py2 py2Var = this.a;
        jm0 jm0Var = py2Var.t;
        if (py2Var.w == null || py2Var.m) {
            return;
        }
        py2Var.R = true;
        ny2 ny2Var3 = py2Var.l;
        if (ny2Var3 != null && (J = ny2Var3.J(py2Var.z)) != null) {
            J.T(jm0Var, h0e.k(py2Var.c0), true);
            J.t = false;
            J.b0();
            J.p = new ce2(this, (byte) 18);
            ViewGroup viewGroup = J.F;
            gy2 gy2Var = new gy2(this, viewGroup);
            py2Var.k = gy2Var;
            gy2Var.e = true;
            gy2Var.c = (short) 150;
            gy2Var.g = true;
            gy2Var.setOutsideTouchable(true);
            py2Var.k.setClippingEnabled(true);
            py2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            py2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
            py2Var.k.setInputMethodMode(2);
            py2Var.k.getContentView().setFocusableInTouchMode(true);
            gu5 gu5Var = py2Var.q;
            int min2 = (Math.min(py2Var.z.getWidth(), py2Var.z.getHeight() - (gu5Var.d + gu5Var.b)) - pl.M(40.0f)) / 2;
            int M = (int) ((pl.M(24.0f) - py2Var.e) + ((int) (py2Var.e + Math.max(r2 + min2 + (py2Var.G != null ? pl.M(40.0f) : 0), ((py2Var.z.getHeight() - r3) - py2Var.I) / 2) + min2)));
            py2Var.k.showAtLocation(py2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                py2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = py2Var.e;
            if (f != 0.0f) {
                py2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ey2
                    public final /* synthetic */ ly2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        ly2 ly2Var = this.b;
                        switch (b3) {
                            case 0:
                                py2 py2Var2 = ly2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                py2Var2.g = floatValue;
                                float f2 = py2Var2.f;
                                py2Var2.e = en4.z(0.0f, f2, floatValue, f2);
                                py2Var2.z.invalidate();
                                break;
                            case 1:
                                py2 py2Var3 = ly2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                py2Var3.g = floatValue2;
                                float f3 = py2Var3.f;
                                py2Var3.e = en4.z(0.0f, f3, floatValue2, f3);
                                py2Var3.z.invalidate();
                                break;
                            default:
                                py2 py2Var4 = ly2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                py2Var4.g = floatValue3;
                                float f4 = py2Var4.f;
                                py2Var4.e = en4.z(0.0f, f4, floatValue3, f4);
                                py2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(k63.f);
                ofFloat.start();
            }
            py2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (py2Var.V != 3) {
            ny2 ny2Var4 = py2Var.l;
            if (ny2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = ny2Var4.d();
                TLRPC.PollAnswer g = py2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters F1 = u87.F1(d, g.option);
                    if (F1 != null && F1.voters > 0) {
                        u87.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, py2Var.c0, py2Var.z.getContext());
            stb stbVar = null;
            hm0 c = jm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(h0e.k(py2Var.c0));
            op8.r(c, pl.M(12.0f), 8.0f);
            c.S.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = py2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = py2Var.T;
                int i7 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    ny2 ny2Var5 = py2Var.l;
                    if (ny2Var5 == null || !ny2Var5.y()) {
                        if (py2Var.l.t()) {
                            a10.t(null, 2131745301, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        a10.s(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        a10.s(null, 2131745237, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                ny2 ny2Var6 = py2Var.l;
                if (ny2Var6 == null || !ny2Var6.y()) {
                    ny2 ny2Var7 = py2Var.l;
                    arrayList.add(qf6.M0((ny2Var7 == null || !ny2Var7.M()) ? 2131754363 : 2131744490, null));
                    ny2 ny2Var8 = py2Var.l;
                    if (ny2Var8 != null && ny2Var8.M()) {
                        i7 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i7));
                    arrayList2.add(2);
                }
                a8 a8Var = new a8(0, py2Var.c0, py2Var.w, true, false);
                a8Var.setItemHeight(44);
                a8Var.j(qf6.M0(2131753741, null), R.drawable.msg_arrow_back, null);
                a8Var.getTextView().setPadding(qf6.a0 ? 0 : pl.M(40.0f), 0, qf6.a0 ? pl.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(py2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(py2Var.z.getContext());
                uub.h(wtb.G8, py2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (py2Var.w == null) {
                    mubVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(py2Var.r).sendRequest(tL_messages_getMyStickers, new do0((Object) py2Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    mubVar = new mub(py2Var.w, stbVar, (byte) 4);
                    mubVar.setLayoutManager(new w86());
                    b = 1;
                    mubVar.i(new xr(arrayList4, b));
                    mubVar.setAdapter(new my2(py2Var, arrayList4));
                }
                mubVar.setOnItemClickListener(new u(this, (byte) 16));
                frameLayout.addView(a8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new j8(py2Var.z.getContext(), py2Var.c0), sye.o(-1, 8));
                boolean z3 = b;
                vh vhVar = new vh(this, arrayList2, mubVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i8)).intValue(), (CharSequence) arrayList.get(i8), false, py2Var.c0);
                    c2.setTag(Integer.valueOf(i8));
                    c2.setOnClickListener(vhVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(mubVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - pl.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new hp1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                gu5 gu5Var2 = py2Var.q;
                int i9 = gu5Var2.d + gu5Var2.b;
                int min3 = ((int) (Math.min(py2Var.z.getWidth(), py2Var.z.getHeight() - i9) / 1.8f)) / 2;
                py2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, sye.d(-2, -2.0f, 49, 0.0f, (pl.M(84.0f) + ((int) ((py2Var.e + Math.max(r0 + min3, ((py2Var.z.getHeight() - i9) - py2Var.I) / 2)) + min3))) / pl.p, 0.0f, 0.0f));
                py2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-pl.M(12.0f));
                py2Var.L.setAlpha(0.0f);
                py2Var.L.setScaleX(0.8f);
                py2Var.L.setScaleY(0.8f);
                py2Var.L.setPivotY(0.0f);
                py2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                py2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(k63.h).start();
                if (py2Var.P == null) {
                    c31 c31Var = new c31(py2Var, py2Var.z.getContext(), ygc.t0, py2Var.c0);
                    py2Var.P = c31Var;
                    c31Var.O0 = z3;
                    c31Var.setPadding(0, pl.M(22.0f), 0, pl.M(22.0f));
                    py2Var.P.setClipChildren(false);
                    py2Var.P.setClipToPadding(false);
                    py2Var.P.setVisibility(0);
                    py2Var.P.setHint(qf6.M0(2131744489, null));
                    py2Var.P.setBubbleOffset(-pl.M(105.0f));
                    py2Var.P.setMiniBubblesOffset(-pl.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(py2Var.z.getContext());
                    py2Var.Q = frameLayout2;
                    frameLayout2.addView(py2Var.P, sye.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    py2Var.z.addView(py2Var.Q, sye.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                py2Var.P.setSelectedEmojis(py2Var.o);
                py2Var.P.setDelegate(new by2(py2Var));
                py2Var.P.m(null, null, false);
                py2Var.Q.setScaleY(0.6f);
                py2Var.Q.setScaleX(0.6f);
                py2Var.Q.setAlpha(0.0f);
                pl.f3(new ay2(py2Var, (byte) 2), 10L);
                py2Var.K = true;
                py2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                i4 = 0;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                if (i2 != 0) {
                    if (i2 != 2 || py2Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        i3 = 0;
                        if (py2Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (py2Var.l.j(py2Var.V) && !py2Var.l.c()) {
                                dq1.p(2131745336, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (py2Var.l.j(py2Var.V) && !py2Var.l.c()) {
                                dq1.p(2131745296, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (py2Var.l.b()) {
                                dq1.p(2131745573, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = py2Var.W;
                            if (document != null && py2Var.l.e(document)) {
                                arrayList6.add(dq1.m(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (py2Var.W != null) {
                                iw6 d0 = iw6.d0(py2Var.r);
                                TLRPC.Document document2 = py2Var.W;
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
                                    arrayList5.add(qf6.Y(2131751555, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(qf6.Y(2131745643, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            py2Var.K = true;
                            py2Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            sc1 sc1Var = new sc1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, py2Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(sc1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(wtb.q7, wtb.p7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            ky2 ky2Var = new ky2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            py2Var.k = ky2Var;
                            ky2Var.e = true;
                            ky2Var.c = (short) 150;
                            ky2Var.g = true;
                            ky2Var.setOutsideTouchable(true);
                            py2Var.k.setClippingEnabled(true);
                            py2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            py2Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                            py2Var.k.setInputMethodMode(2);
                            py2Var.k.getContentView().setFocusableInTouchMode(true);
                            gu5 gu5Var3 = py2Var.q;
                            int min4 = (Math.min(py2Var.z.getWidth(), py2Var.z.getHeight() - (gu5Var3.d + gu5Var3.b)) - pl.M(40.0f)) / 2;
                            int M2 = (int) ((pl.M(24.0f) - py2Var.e) + ((int) (py2Var.e + Math.max(r0 + min4 + (py2Var.G != null ? pl.M(40.0f) : 0), ((py2Var.z.getHeight() - r2) - py2Var.I) / 2) + min4)));
                            i4 = 0;
                            py2Var.k.showAtLocation(py2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M2);
                            try {
                                py2Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = py2Var.e;
                            if (f2 != 0.0f) {
                                py2Var.f = f2;
                                final byte b4 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ey2
                                    public final /* synthetic */ ly2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b32 = b4;
                                        ly2 ly2Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                py2 py2Var2 = ly2Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                py2Var2.g = floatValue;
                                                float f22 = py2Var2.f;
                                                py2Var2.e = en4.z(0.0f, f22, floatValue, f22);
                                                py2Var2.z.invalidate();
                                                break;
                                            case 1:
                                                py2 py2Var3 = ly2Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                py2Var3.g = floatValue2;
                                                float f3 = py2Var3.f;
                                                py2Var3.e = en4.z(0.0f, f3, floatValue2, f3);
                                                py2Var3.z.invalidate();
                                                break;
                                            default:
                                                py2 py2Var4 = ly2Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                py2Var4.g = floatValue3;
                                                float f4 = py2Var4.f;
                                                py2Var4.e = en4.z(0.0f, f4, floatValue3, f4);
                                                py2Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(k63.f);
                                ofFloat2.start();
                            }
                        }
                    } else {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        if (py2Var.l.j(py2Var.V)) {
                            dq1.p(2131745339, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean T = py2Var.l.T(py2Var.W);
                        if (T != null) {
                            if (T.booleanValue()) {
                                dq1.p(2131745259, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                dq1.p(2131746002, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (py2Var.l.B(py2Var.W)) {
                            arrayList8.add(qf6.L0(2131751721));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (py2Var.l.R(py2Var.W)) {
                            dq1.p(2131746025, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean C0 = iw6.d0(py2Var.r).C0(py2Var.W);
                        if (!u87.I2(py2Var.W) && !u87.F3(py2Var.W)) {
                            if (C0) {
                                L0 = qf6.L0(2131751495);
                            } else if (iw6.d0(py2Var.r).u() && u87.v4(py2Var.W)) {
                                L0 = qf6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        py2Var.K = true;
                        py2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        fy2 fy2Var = new fy2(this, arrayList9, C0);
                        boolean a = py2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            a8 c4 = r7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, py2Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(wtb.q7, wtb.p7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(fy2Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        jy2 jy2Var = new jy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        py2Var.k = jy2Var;
                        jy2Var.e = true;
                        jy2Var.c = (short) 150;
                        jy2Var.g = true;
                        jy2Var.setOutsideTouchable(true);
                        py2Var.k.setClippingEnabled(true);
                        py2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        py2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                        py2Var.k.setInputMethodMode(2);
                        py2Var.k.getContentView().setFocusableInTouchMode(true);
                        gu5 gu5Var4 = py2Var.q;
                        int min5 = (Math.min(py2Var.z.getWidth(), py2Var.z.getHeight() - (gu5Var4.d + gu5Var4.b)) - pl.M(40.0f)) / 2;
                        int M3 = (int) ((pl.M(24.0f) - py2Var.e) + ((int) (py2Var.e + Math.max(r0 + min5 + (py2Var.G != null ? pl.M(40.0f) : 0), ((py2Var.z.getHeight() - r2) - py2Var.I) / 2) + min5)));
                        m8 m8Var = py2Var.k;
                        fu fuVar = py2Var.z;
                        i3 = 0;
                        m8Var.showAtLocation(fuVar, 0, (int) ((fuVar.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        m8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            py2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = py2Var.e;
                        if (f3 != 0.0f) {
                            py2Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b5 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ey2
                                public final /* synthetic */ ly2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    ly2 ly2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            py2 py2Var2 = ly2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            py2Var2.g = floatValue;
                                            float f22 = py2Var2.f;
                                            py2Var2.e = en4.z(0.0f, f22, floatValue, f22);
                                            py2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            py2 py2Var3 = ly2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            py2Var3.g = floatValue2;
                                            float f32 = py2Var3.f;
                                            py2Var3.e = en4.z(0.0f, f32, floatValue2, f32);
                                            py2Var3.z.invalidate();
                                            break;
                                        default:
                                            py2 py2Var4 = ly2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            py2Var4.g = floatValue3;
                                            float f4 = py2Var4.f;
                                            py2Var4.e = en4.z(0.0f, f4, floatValue3, f4);
                                            py2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(k63.f);
                            ofFloat3.start();
                        }
                    }
                    i4 = i3;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (u87.X3(py2Var.W) && !ygc.h(k5.a(py2Var.r).a).p()) {
                        if (py2Var.O == null) {
                            tp8 tp8Var = new tp8(py2Var.z.getContext(), py2Var.c0);
                            py2Var.O = tp8Var;
                            py2Var.z.addView(tp8Var, sye.c(-1.0f, -1));
                            py2Var.O.setOnClickListener(new cy2(py2Var, b3));
                            z2 = true;
                            py2Var.O.b.w.setOnClickListener(new cy2(py2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        pl.V3(py2Var.O, false, 1.0f, z2, false);
                        pl.T3(py2Var.O, z2);
                        py2Var.O.setTranslationY(0.0f);
                        py2Var.K = true;
                        py2Var.z.invalidate();
                        try {
                            py2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean C02 = iw6.d0(py2Var.r).C0(py2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    ny2 ny2Var9 = py2Var.l;
                    if (ny2Var9 != null) {
                        if (ny2Var9.j(py2Var.V) && !py2Var.l.c()) {
                            a10.t(null, 2131745301, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!py2Var.l.j(py2Var.V) || py2Var.l.c()) {
                            str = null;
                        } else {
                            str = null;
                            a10.t(null, 2131745296, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (py2Var.l.b()) {
                            a10.t(str, 2131745573, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (py2Var.l.f()) {
                            a10.t(str, 2131748973, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!u87.F3(py2Var.W)) {
                        if (!C02) {
                            i5 = (iw6.d0(py2Var.r).u() && u87.v4(py2Var.W)) ? 2131754367 : 2131751495;
                        }
                        arrayList11.add(qf6.M0(i5, null));
                        arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    ny2 ny2Var10 = py2Var.l;
                    if (ny2Var10 != null && (inputStickerSet = py2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && ny2Var10.U()) {
                        arrayList11.add(qf6.a0(null, null, 2131743184, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (py2Var.p) {
                        a10.t(null, 2131751494, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (py2Var.a0 != null && py2Var.W != null) {
                        TLRPC.TL_messages_stickerSet n0 = iw6.d0(py2Var.r).n0(py2Var.a0, true);
                        if (n0 != null && (ny2Var2 = py2Var.l) != null && ny2Var2.A()) {
                            TLRPC.StickerSet stickerSet = n0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                a10.s(null, 2131751180, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (n0 != null && n0.set.creator && (ny2Var = py2Var.l) != null && ny2Var.H()) {
                            a10.t(null, 2131751452, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    py2Var.K = true;
                    py2Var.z.invalidate();
                    hy2 hy2Var = new hy2(this, arrayList12, C02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    py2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, py2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(hy2Var);
                        if (((Integer) arrayList12.get(i15)).intValue() == 8) {
                            int i16 = wtb.q7;
                            c5.c(i16, i16);
                            c5.h(0.1f, i16);
                        }
                        i15++;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    iy2 iy2Var = new iy2(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    py2Var.k = iy2Var;
                    iy2Var.e = true;
                    iy2Var.c = (short) 100;
                    iy2Var.g = true;
                    iy2Var.setOutsideTouchable(true);
                    py2Var.k.setClippingEnabled(true);
                    py2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    py2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                    py2Var.k.setInputMethodMode(2);
                    py2Var.k.getContentView().setFocusableInTouchMode(true);
                    gu5 gu5Var5 = py2Var.q;
                    int i17 = gu5Var5.d + gu5Var5.b;
                    if (py2Var.V == 1) {
                        min = Math.min(py2Var.z.getWidth(), py2Var.z.getHeight() - i17) - pl.M(40.0f);
                    } else {
                        boolean z4 = py2Var.S;
                        fu fuVar2 = py2Var.z;
                        min = (int) (z4 ? Math.min(fuVar2.getWidth(), py2Var.z.getHeight() - i17) - pl.O(40.0f) : Math.min(fuVar2.getWidth(), py2Var.z.getHeight() - i17) / 1.8f);
                    }
                    int M4 = pl.M(24.0f) + ((int) (py2Var.e + Math.max(r0 + r2 + (py2Var.G != null ? pl.M(40.0f) : 0), ((py2Var.z.getHeight() - i17) - py2Var.I) / 2) + (min / 2)));
                    if (py2Var.S) {
                        M4 += pl.M(24.0f);
                    }
                    i4 = 0;
                    py2Var.k.showAtLocation(py2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        py2Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, py2Var.c0, py2Var.z.getContext());
        stb stbVar2 = null;
        hm0 c6 = jm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(h0e.k(py2Var.c0));
        op8.r(c6, pl.M(12.0f), 8.0f);
        c6.S.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = py2Var.V;
        if (i2 != 3) {
        }
        i6 = i4;
        while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
