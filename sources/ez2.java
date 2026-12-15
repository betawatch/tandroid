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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ez2 implements Runnable {
    public final /* synthetic */ iz2 a;

    public ez2(iz2 iz2Var) {
        this.a = iz2Var;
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
        gz2 gz2Var;
        gz2 gz2Var2;
        TLRPC.InputStickerSet inputStickerSet;
        int i5;
        String str;
        boolean z2;
        int i6;
        uyb uybVar;
        byte b;
        t06 G;
        Integer valueOf = Integer.valueOf(R.drawable.msg_smile_status);
        Integer valueOf2 = Integer.valueOf(R.drawable.msg_autodelete);
        Integer valueOf3 = Integer.valueOf(R.drawable.input_notify_off);
        Integer valueOf4 = Integer.valueOf(R.drawable.msg_send);
        Integer valueOf5 = Integer.valueOf(R.drawable.msg_delete);
        iz2 iz2Var = this.a;
        tm0 tm0Var = iz2Var.t;
        if (iz2Var.w == null || iz2Var.m) {
            return;
        }
        iz2Var.R = true;
        gz2 gz2Var3 = iz2Var.l;
        if (gz2Var3 != null && (G = gz2Var3.G(iz2Var.z)) != null) {
            G.T(tm0Var, s4e.k(iz2Var.c0), true);
            G.t = false;
            G.b0();
            G.p = new pe2(this, (byte) 18);
            ViewGroup viewGroup = G.H;
            zy2 zy2Var = new zy2(this, viewGroup);
            iz2Var.k = zy2Var;
            zy2Var.e = true;
            zy2Var.c = (short) 150;
            zy2Var.g = true;
            zy2Var.setOutsideTouchable(true);
            iz2Var.k.setClippingEnabled(true);
            iz2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
            iz2Var.k.setFocusable(true);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
            iz2Var.k.setInputMethodMode(2);
            iz2Var.k.getContentView().setFocusableInTouchMode(true);
            vw5 vw5Var = iz2Var.q;
            int min2 = (Math.min(iz2Var.z.getWidth(), iz2Var.z.getHeight() - (vw5Var.d + vw5Var.b)) - bm.M(40.0f)) / 2;
            int M = (int) ((bm.M(24.0f) - iz2Var.e) + ((int) (iz2Var.e + Math.max(r2 + min2 + (iz2Var.G != null ? bm.M(40.0f) : 0), ((iz2Var.z.getHeight() - r3) - iz2Var.I) / 2) + min2)));
            iz2Var.k.showAtLocation(iz2Var.z, 0, (int) ((r4.getMeasuredWidth() - viewGroup.getMeasuredWidth()) / 2.0f), M);
            try {
                iz2Var.z.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            float f = iz2Var.e;
            if (f != 0.0f) {
                iz2Var.f = f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final byte b2 = 0;
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xy2
                    public final /* synthetic */ ez2 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b3 = b2;
                        ez2 ez2Var = this.b;
                        switch (b3) {
                            case 0:
                                iz2 iz2Var2 = ez2Var.a;
                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                iz2Var2.g = floatValue;
                                float f2 = iz2Var2.f;
                                iz2Var2.e = jo4.z(0.0f, f2, floatValue, f2);
                                iz2Var2.z.invalidate();
                                break;
                            case 1:
                                iz2 iz2Var3 = ez2Var.a;
                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                iz2Var3.g = floatValue2;
                                float f3 = iz2Var3.f;
                                iz2Var3.e = jo4.z(0.0f, f3, floatValue2, f3);
                                iz2Var3.z.invalidate();
                                break;
                            default:
                                iz2 iz2Var4 = ez2Var.a;
                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                iz2Var4.g = floatValue3;
                                float f4 = iz2Var4.f;
                                iz2Var4.e = jo4.z(0.0f, f4, floatValue3, f4);
                                iz2Var4.z.invalidate();
                                break;
                        }
                    }
                });
                ofFloat.setDuration(350L);
                ofFloat.setInterpolator(f73.f);
                ofFloat.start();
            }
            iz2Var.K = true;
            return;
        }
        byte b3 = 0;
        if (iz2Var.V != 3) {
            gz2 gz2Var4 = iz2Var.l;
            if (gz2Var4 != null) {
                TLRPC.TL_messageMediaPoll d = gz2Var4.d();
                TLRPC.PollAnswer g = iz2Var.l.g();
                if (d != null && d.poll != null && g != null) {
                    TLRPC.PollAnswerVoters F1 = bb7.F1(d, g.option);
                    if (F1 != null && F1.voters > 0) {
                        bb7.A(d);
                    }
                }
            }
            i = 0;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout3 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, iz2Var.c0, iz2Var.z.getContext());
            ayb aybVar = null;
            rm0 c = tm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout3, null, true);
            c.q(s4e.k(iz2Var.c0));
            dt8.s(c, bm.M(12.0f), 8.0f);
            c.T.e = true;
            actionBarPopupWindow$ActionBarPopupWindowLayout3.setBackground(c);
            i2 = iz2Var.V;
            if (i2 != 3) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = iz2Var.T;
                int i7 = R.drawable.menu_sticker_add;
                if (tL_messages_stickerSet == null) {
                    gz2 gz2Var5 = iz2Var.l;
                    if (gz2Var5 == null || !gz2Var5.y()) {
                        if (iz2Var.l.u()) {
                            o40.u(null, 2131745222, arrayList, arrayList3, valueOf4);
                            arrayList2.add(0);
                        }
                        o40.t(null, 2131754367, arrayList, R.drawable.msg_fave, arrayList3);
                        arrayList2.add(1);
                    } else {
                        o40.t(null, 2131745158, arrayList, R.drawable.menu_sticker_add, arrayList3);
                        arrayList2.add(0);
                    }
                }
                gz2 gz2Var6 = iz2Var.l;
                if (gz2Var6 == null || !gz2Var6.y()) {
                    gz2 gz2Var7 = iz2Var.l;
                    arrayList.add(ii6.M0((gz2Var7 == null || !gz2Var7.L()) ? 2131754363 : 2131744409, null));
                    gz2 gz2Var8 = iz2Var.l;
                    if (gz2Var8 != null && gz2Var8.L()) {
                        i7 = R.drawable.msg_replace;
                    }
                    arrayList3.add(Integer.valueOf(i7));
                    arrayList2.add(2);
                }
                c8 c8Var = new c8(0, iz2Var.c0, iz2Var.w, true, false);
                c8Var.setItemHeight(44);
                c8Var.k(ii6.M0(2131753742, null), R.drawable.msg_arrow_back, null);
                c8Var.getTextView().setPadding(ii6.a0 ? 0 : bm.M(40.0f), 0, ii6.a0 ? bm.M(40.0f) : 0, 0);
                FrameLayout frameLayout = new FrameLayout(iz2Var.z.getContext());
                LinearLayout linearLayout = new LinearLayout(iz2Var.z.getContext());
                gzb.h(eyb.A8, iz2Var.c0, linearLayout);
                linearLayout.setOrientation(1);
                if (iz2Var.w == null) {
                    uybVar = null;
                    b = 1;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new TLRPC.TL_stickerSetNoCovered());
                    TLRPC.TL_messages_getMyStickers tL_messages_getMyStickers = new TLRPC.TL_messages_getMyStickers();
                    tL_messages_getMyStickers.limit = 100;
                    ConnectionsManager.getInstance(iz2Var.r).sendRequest(tL_messages_getMyStickers, new oo0((Object) iz2Var, (Object) arrayList4, (Object) tL_messages_getMyStickers, (byte) 20));
                    uybVar = new uyb(iz2Var.w, aybVar, (byte) 4);
                    uybVar.setLayoutManager(new ob6());
                    b = 1;
                    uybVar.i(new ks(arrayList4, b));
                    uybVar.setAdapter(new fz2(iz2Var, arrayList4));
                }
                uybVar.setOnItemClickListener(new u(this, (byte) 16));
                frameLayout.addView(c8Var);
                linearLayout.addView(frameLayout);
                linearLayout.addView(new l8(iz2Var.z.getContext(), iz2Var.c0), j3f.o(-1, 8));
                boolean z3 = b;
                hi hiVar = new hi(this, arrayList2, uybVar, linearLayout, actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 7);
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout3, ((Integer) arrayList3.get(i8)).intValue(), (CharSequence) arrayList.get(i8), false, iz2Var.c0);
                    c2.setTag(Integer.valueOf(i8));
                    c2.setOnClickListener(hiVar);
                }
                actionBarPopupWindow$ActionBarPopupWindowLayout3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                linearLayout.addView(uybVar, new LinearLayout.LayoutParams(actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredWidth() - bm.M(16.0f), (int) (actionBarPopupWindow$ActionBarPopupWindowLayout3.getMeasuredHeight() * 1.5f)));
                actionBarPopupWindow$ActionBarPopupWindowLayout3.b(linearLayout);
                frameLayout.setOnClickListener(new np1(actionBarPopupWindow$ActionBarPopupWindowLayout3, (byte) 2));
                vw5 vw5Var2 = iz2Var.q;
                int i9 = vw5Var2.d + vw5Var2.b;
                int min3 = ((int) (Math.min(iz2Var.z.getWidth(), iz2Var.z.getHeight() - i9) / 1.8f)) / 2;
                iz2Var.z.addView(actionBarPopupWindow$ActionBarPopupWindowLayout3, j3f.d(-2, -2.0f, 49, 0.0f, (bm.M(84.0f) + ((int) ((iz2Var.e + Math.max(r0 + min3, ((iz2Var.z.getHeight() - i9) - iz2Var.I) / 2)) + min3))) / bm.p, 0.0f, 0.0f));
                iz2Var.L = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                actionBarPopupWindow$ActionBarPopupWindowLayout3.setTranslationY(-bm.M(12.0f));
                iz2Var.L.setAlpha(0.0f);
                iz2Var.L.setScaleX(0.8f);
                iz2Var.L.setScaleY(0.8f);
                iz2Var.L.setPivotY(0.0f);
                iz2Var.L.setPivotX(r0.getMeasuredWidth() / 2.0f);
                iz2Var.L.animate().translationY(0.0f).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(320L).setInterpolator(f73.h).start();
                if (iz2Var.P == null) {
                    m31 m31Var = new m31(iz2Var, iz2Var.z.getContext(), glc.t0, iz2Var.c0);
                    iz2Var.P = m31Var;
                    m31Var.O0 = z3;
                    m31Var.setPadding(0, bm.M(22.0f), 0, bm.M(22.0f));
                    iz2Var.P.setClipChildren(false);
                    iz2Var.P.setClipToPadding(false);
                    iz2Var.P.setVisibility(0);
                    iz2Var.P.setHint(ii6.M0(2131744408, null));
                    iz2Var.P.setBubbleOffset(-bm.M(105.0f));
                    iz2Var.P.setMiniBubblesOffset(-bm.M(14.0f));
                    FrameLayout frameLayout2 = new FrameLayout(iz2Var.z.getContext());
                    iz2Var.Q = frameLayout2;
                    frameLayout2.addView(iz2Var.P, j3f.d(-2, 116.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
                    iz2Var.z.addView(iz2Var.Q, j3f.d(-2, -2.0f, 1, 0.0f, 100.0f, 0.0f, 0.0f));
                }
                iz2Var.P.setSelectedEmojis(iz2Var.o);
                iz2Var.P.setDelegate(new uy2(iz2Var));
                iz2Var.P.m(null, null, false);
                iz2Var.Q.setScaleY(0.6f);
                iz2Var.Q.setScaleX(0.6f);
                iz2Var.Q.setAlpha(0.0f);
                bm.g3(new sy2(iz2Var, (byte) 2), 10L);
                iz2Var.K = true;
                iz2Var.z.invalidate();
                actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                i4 = 0;
            } else {
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout3;
                if (i2 != 0) {
                    if (i2 != 2 || iz2Var.l == null) {
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        i3 = 0;
                        if (iz2Var.l != null) {
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = new ArrayList();
                            ArrayList arrayList7 = new ArrayList();
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                            if (iz2Var.l.k(iz2Var.V) && !iz2Var.l.c()) {
                                o40.r(2131745257, arrayList5, arrayList7, valueOf4);
                                arrayList6.add(0);
                            }
                            if (iz2Var.l.k(iz2Var.V) && !iz2Var.l.c()) {
                                o40.r(2131745217, arrayList5, arrayList7, valueOf3);
                                arrayList6.add(4);
                            }
                            if (iz2Var.l.b()) {
                                o40.r(2131745500, arrayList5, arrayList7, valueOf2);
                                arrayList6.add(3);
                            }
                            TLRPC.Document document = iz2Var.W;
                            if (document != null && iz2Var.l.e(document)) {
                                arrayList6.add(o40.g(2131754478, arrayList5, R.drawable.outline_caption_24, arrayList7, 11));
                            }
                            if (iz2Var.W != null) {
                                qy6 d0 = qy6.d0(iz2Var.r);
                                TLRPC.Document document2 = iz2Var.W;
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
                                    arrayList5.add(ii6.Y(2131751557, "Delete", new Object[0]));
                                    arrayList7.add(valueOf5);
                                    arrayList6.add(1);
                                } else {
                                    arrayList5.add(ii6.Y(2131745570, "SaveToGIFs", new Object[0]));
                                    arrayList7.add(Integer.valueOf(R.drawable.msg_gif_add));
                                    arrayList6.add(2);
                                }
                            } else {
                                z = false;
                            }
                            if (arrayList5.isEmpty()) {
                                return;
                            }
                            iz2Var.K = true;
                            iz2Var.z.invalidate();
                            int[] iArr = new int[arrayList7.size()];
                            for (int i11 = 0; i11 < arrayList7.size(); i11++) {
                                iArr[i11] = ((Integer) arrayList7.get(i11)).intValue();
                            }
                            fd1 fd1Var = new fd1((Object) this, (Object) arrayList6, (byte) 25);
                            int i12 = 0;
                            while (i12 < arrayList5.size()) {
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout6 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                                c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout6, ((Integer) arrayList7.get(i12)).intValue(), (CharSequence) arrayList5.get(i12), false, iz2Var.c0);
                                c3.setTag(Integer.valueOf(i12));
                                c3.setOnClickListener(fd1Var);
                                if (z && i12 == arrayList5.size() - 1) {
                                    c3.c(eyb.k7, eyb.j7);
                                }
                                i12++;
                                actionBarPopupWindow$ActionBarPopupWindowLayout5 = actionBarPopupWindow$ActionBarPopupWindowLayout6;
                            }
                            actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout5;
                            dz2 dz2Var = new dz2(this, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            iz2Var.k = dz2Var;
                            dz2Var.e = true;
                            dz2Var.c = (short) 150;
                            dz2Var.g = true;
                            dz2Var.setOutsideTouchable(true);
                            iz2Var.k.setClippingEnabled(true);
                            iz2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                            iz2Var.k.setFocusable(true);
                            actionBarPopupWindow$ActionBarPopupWindowLayout2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                            iz2Var.k.setInputMethodMode(2);
                            iz2Var.k.getContentView().setFocusableInTouchMode(true);
                            vw5 vw5Var3 = iz2Var.q;
                            int min4 = (Math.min(iz2Var.z.getWidth(), iz2Var.z.getHeight() - (vw5Var3.d + vw5Var3.b)) - bm.M(40.0f)) / 2;
                            int M2 = (int) ((bm.M(24.0f) - iz2Var.e) + ((int) (iz2Var.e + Math.max(r0 + min4 + (iz2Var.G != null ? bm.M(40.0f) : 0), ((iz2Var.z.getHeight() - r2) - iz2Var.I) / 2) + min4)));
                            i4 = 0;
                            iz2Var.k.showAtLocation(iz2Var.z, 0, (int) ((r3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout2.getMeasuredWidth()) / 2.0f), M2);
                            try {
                                iz2Var.z.performHapticFeedback(0);
                            } catch (Exception unused2) {
                            }
                            float f2 = iz2Var.e;
                            if (f2 != 0.0f) {
                                iz2Var.f = f2;
                                final byte b4 = 2;
                                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xy2
                                    public final /* synthetic */ ez2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        byte b32 = b4;
                                        ez2 ez2Var = this.b;
                                        switch (b32) {
                                            case 0:
                                                iz2 iz2Var2 = ez2Var.a;
                                                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                iz2Var2.g = floatValue;
                                                float f22 = iz2Var2.f;
                                                iz2Var2.e = jo4.z(0.0f, f22, floatValue, f22);
                                                iz2Var2.z.invalidate();
                                                break;
                                            case 1:
                                                iz2 iz2Var3 = ez2Var.a;
                                                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                iz2Var3.g = floatValue2;
                                                float f3 = iz2Var3.f;
                                                iz2Var3.e = jo4.z(0.0f, f3, floatValue2, f3);
                                                iz2Var3.z.invalidate();
                                                break;
                                            default:
                                                iz2 iz2Var4 = ez2Var.a;
                                                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                                iz2Var4.g = floatValue3;
                                                float f4 = iz2Var4.f;
                                                iz2Var4.e = jo4.z(0.0f, f4, floatValue3, f4);
                                                iz2Var4.z.invalidate();
                                                break;
                                        }
                                    }
                                });
                                ofFloat2.setDuration(350L);
                                ofFloat2.setInterpolator(f73.f);
                                ofFloat2.start();
                            }
                        }
                    } else {
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        if (iz2Var.l.k(iz2Var.V)) {
                            o40.r(2131745260, arrayList8, arrayList10, valueOf4);
                            arrayList9.add(0);
                        }
                        Boolean S = iz2Var.l.S(iz2Var.W);
                        if (S != null) {
                            if (S.booleanValue()) {
                                o40.r(2131745180, arrayList8, arrayList10, valueOf);
                                arrayList9.add(1);
                            } else {
                                o40.r(2131745930, arrayList8, arrayList10, valueOf);
                                arrayList9.add(2);
                            }
                        }
                        if (iz2Var.l.B(iz2Var.W)) {
                            arrayList8.add(ii6.L0(2131751723));
                            arrayList10.add(Integer.valueOf(R.drawable.msg_copy));
                            arrayList9.add(3);
                        }
                        if (iz2Var.l.Q(iz2Var.W)) {
                            o40.r(2131745953, arrayList8, arrayList10, valueOf5);
                            arrayList9.add(4);
                        }
                        boolean C0 = qy6.d0(iz2Var.r).C0(iz2Var.W);
                        if (!bb7.J2(iz2Var.W) && !bb7.G3(iz2Var.W)) {
                            if (C0) {
                                L0 = ii6.L0(2131751497);
                            } else if (qy6.d0(iz2Var.r).u() && bb7.w4(iz2Var.W)) {
                                L0 = ii6.L0(2131754367);
                            }
                            arrayList8.add(L0);
                            arrayList10.add(Integer.valueOf(C0 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                            arrayList9.add(5);
                        }
                        if (arrayList8.isEmpty()) {
                            return;
                        }
                        iz2Var.K = true;
                        iz2Var.z.invalidate();
                        int[] iArr2 = new int[arrayList10.size()];
                        for (int i13 = 0; i13 < arrayList10.size(); i13++) {
                            iArr2[i13] = ((Integer) arrayList10.get(i13)).intValue();
                        }
                        yy2 yy2Var = new yy2(this, arrayList9, C0);
                        boolean a = iz2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout4);
                        int i14 = 0;
                        while (i14 < arrayList8.size()) {
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout7 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                            c8 c4 = t7.c(!a && i14 == 0, i14 == arrayList8.size() + (-1), actionBarPopupWindow$ActionBarPopupWindowLayout7, ((Integer) arrayList10.get(i14)).intValue(), (CharSequence) arrayList8.get(i14), false, iz2Var.c0);
                            if (((Integer) arrayList9.get(i14)).intValue() == 4) {
                                c4.c(eyb.k7, eyb.j7);
                            }
                            c4.setTag(Integer.valueOf(i14));
                            c4.setOnClickListener(yy2Var);
                            i14++;
                            actionBarPopupWindow$ActionBarPopupWindowLayout4 = actionBarPopupWindow$ActionBarPopupWindowLayout7;
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                        cz2 cz2Var = new cz2(this, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        iz2Var.k = cz2Var;
                        cz2Var.e = true;
                        cz2Var.c = (short) 150;
                        cz2Var.g = true;
                        cz2Var.setOutsideTouchable(true);
                        iz2Var.k.setClippingEnabled(true);
                        iz2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                        iz2Var.k.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                        iz2Var.k.setInputMethodMode(2);
                        iz2Var.k.getContentView().setFocusableInTouchMode(true);
                        vw5 vw5Var4 = iz2Var.q;
                        int min5 = (Math.min(iz2Var.z.getWidth(), iz2Var.z.getHeight() - (vw5Var4.d + vw5Var4.b)) - bm.M(40.0f)) / 2;
                        int M3 = (int) ((bm.M(24.0f) - iz2Var.e) + ((int) (iz2Var.e + Math.max(r0 + min5 + (iz2Var.G != null ? bm.M(40.0f) : 0), ((iz2Var.z.getHeight() - r2) - iz2Var.I) / 2) + min5)));
                        o8 o8Var = iz2Var.k;
                        n7a n7aVar = iz2Var.z;
                        i3 = 0;
                        o8Var.showAtLocation(n7aVar, 0, (int) ((n7aVar.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) / 2.0f), M3);
                        o8.i(actionBarPopupWindow$ActionBarPopupWindowLayout);
                        try {
                            iz2Var.z.performHapticFeedback(0);
                        } catch (Exception unused3) {
                        }
                        float f3 = iz2Var.e;
                        if (f3 != 0.0f) {
                            iz2Var.f = f3;
                            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                            final byte b5 = 1;
                            ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xy2
                                public final /* synthetic */ ez2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    byte b32 = b5;
                                    ez2 ez2Var = this.b;
                                    switch (b32) {
                                        case 0:
                                            iz2 iz2Var2 = ez2Var.a;
                                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            iz2Var2.g = floatValue;
                                            float f22 = iz2Var2.f;
                                            iz2Var2.e = jo4.z(0.0f, f22, floatValue, f22);
                                            iz2Var2.z.invalidate();
                                            break;
                                        case 1:
                                            iz2 iz2Var3 = ez2Var.a;
                                            float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            iz2Var3.g = floatValue2;
                                            float f32 = iz2Var3.f;
                                            iz2Var3.e = jo4.z(0.0f, f32, floatValue2, f32);
                                            iz2Var3.z.invalidate();
                                            break;
                                        default:
                                            iz2 iz2Var4 = ez2Var.a;
                                            float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                            iz2Var4.g = floatValue3;
                                            float f4 = iz2Var4.f;
                                            iz2Var4.e = jo4.z(0.0f, f4, floatValue3, f4);
                                            iz2Var4.z.invalidate();
                                            break;
                                    }
                                }
                            });
                            ofFloat3.setDuration(350L);
                            ofFloat3.setInterpolator(f73.f);
                            ofFloat3.start();
                        }
                    }
                    i4 = i3;
                    actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                } else {
                    if (bb7.Y3(iz2Var.W) && !glc.h(k5.a(iz2Var.r).a).p()) {
                        if (iz2Var.O == null) {
                            it8 it8Var = new it8(iz2Var.z.getContext(), iz2Var.c0);
                            iz2Var.O = it8Var;
                            iz2Var.z.addView(it8Var, j3f.c(-1.0f, -1));
                            iz2Var.O.setOnClickListener(new vy2(iz2Var, b3));
                            z2 = true;
                            iz2Var.O.b.w.setOnClickListener(new vy2(iz2Var, 1 == true ? 1 : 0));
                        } else {
                            z2 = true;
                        }
                        bm.W3(iz2Var.O, false, 1.0f, z2, false);
                        bm.U3(iz2Var.O, z2);
                        iz2Var.O.setTranslationY(0.0f);
                        iz2Var.K = true;
                        iz2Var.z.invalidate();
                        try {
                            iz2Var.z.performHapticFeedback(0);
                            return;
                        } catch (Exception unused4) {
                            return;
                        }
                    }
                    boolean C02 = qy6.d0(iz2Var.r).C0(iz2Var.W);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    gz2 gz2Var9 = iz2Var.l;
                    if (gz2Var9 != null) {
                        if (gz2Var9.k(iz2Var.V) && !iz2Var.l.c()) {
                            o40.u(null, 2131745222, arrayList11, arrayList13, valueOf4);
                            arrayList12.add(0);
                        }
                        if (!iz2Var.l.k(iz2Var.V) || iz2Var.l.c()) {
                            str = null;
                        } else {
                            str = null;
                            o40.u(null, 2131745217, arrayList11, arrayList13, valueOf3);
                            arrayList12.add(6);
                        }
                        if (iz2Var.l.b()) {
                            o40.u(str, 2131745500, arrayList11, arrayList13, valueOf2);
                            arrayList12.add(3);
                        }
                        if (iz2Var.l.f()) {
                            o40.u(str, 2131748948, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(5);
                        }
                    }
                    if (!bb7.G3(iz2Var.W)) {
                        if (!C02) {
                            i5 = (qy6.d0(iz2Var.r).u() && bb7.w4(iz2Var.W)) ? 2131754367 : 2131751497;
                        }
                        arrayList11.add(ii6.M0(i5, null));
                        arrayList13.add(Integer.valueOf(C02 ? R.drawable.msg_unfave : R.drawable.msg_fave));
                        arrayList12.add(2);
                    }
                    gz2 gz2Var10 = iz2Var.l;
                    if (gz2Var10 != null && (inputStickerSet = iz2Var.a0) != null && !(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty) && gz2Var10.T()) {
                        arrayList11.add(ii6.a0(null, null, 2131743103, new Object[0]));
                        arrayList13.add(Integer.valueOf(R.drawable.msg_media));
                        arrayList12.add(1);
                    }
                    if (iz2Var.p) {
                        o40.u(null, 2131751496, arrayList11, arrayList13, valueOf5);
                        arrayList12.add(4);
                    }
                    if (iz2Var.a0 != null && iz2Var.W != null) {
                        TLRPC.TL_messages_stickerSet n0 = qy6.d0(iz2Var.r).n0(iz2Var.a0, true);
                        if (n0 != null && (gz2Var2 = iz2Var.l) != null && gz2Var2.A()) {
                            TLRPC.StickerSet stickerSet = n0.set;
                            if (!stickerSet.emojis && !stickerSet.masks) {
                                o40.t(null, 2131751182, arrayList11, R.drawable.msg_edit, arrayList13);
                                arrayList12.add(7);
                            }
                        }
                        if (n0 != null && n0.set.creator && (gz2Var = iz2Var.l) != null && gz2Var.F()) {
                            o40.u(null, 2131751454, arrayList11, arrayList13, valueOf5);
                            arrayList12.add(8);
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        return;
                    }
                    iz2Var.K = true;
                    iz2Var.z.invalidate();
                    az2 az2Var = new az2(this, arrayList12, C02);
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout4;
                    iz2Var.a(actionBarPopupWindow$ActionBarPopupWindowLayout8);
                    int i15 = 0;
                    while (i15 < arrayList11.size()) {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout9 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                        c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout9, ((Integer) arrayList13.get(i15)).intValue(), (CharSequence) arrayList11.get(i15), false, iz2Var.c0);
                        c5.setTag(Integer.valueOf(i15));
                        c5.setOnClickListener(az2Var);
                        if (((Integer) arrayList12.get(i15)).intValue() == 8) {
                            int i16 = eyb.k7;
                            c5.c(i16, i16);
                            c5.i(0.1f, i16);
                        }
                        i15++;
                        actionBarPopupWindow$ActionBarPopupWindowLayout8 = actionBarPopupWindow$ActionBarPopupWindowLayout9;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout10 = actionBarPopupWindow$ActionBarPopupWindowLayout8;
                    bz2 bz2Var = new bz2(this, actionBarPopupWindow$ActionBarPopupWindowLayout10);
                    iz2Var.k = bz2Var;
                    bz2Var.e = true;
                    bz2Var.c = (short) 100;
                    bz2Var.g = true;
                    bz2Var.setOutsideTouchable(true);
                    iz2Var.k.setClippingEnabled(true);
                    iz2Var.k.setAnimationStyle(R.style.PopupContextAnimation);
                    iz2Var.k.setFocusable(true);
                    actionBarPopupWindow$ActionBarPopupWindowLayout10.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                    iz2Var.k.setInputMethodMode(2);
                    iz2Var.k.getContentView().setFocusableInTouchMode(true);
                    vw5 vw5Var5 = iz2Var.q;
                    int i17 = vw5Var5.d + vw5Var5.b;
                    if (iz2Var.V == 1) {
                        min = Math.min(iz2Var.z.getWidth(), iz2Var.z.getHeight() - i17) - bm.M(40.0f);
                    } else {
                        boolean z4 = iz2Var.S;
                        n7a n7aVar2 = iz2Var.z;
                        min = (int) (z4 ? Math.min(n7aVar2.getWidth(), iz2Var.z.getHeight() - i17) - bm.O(40.0f) : Math.min(n7aVar2.getWidth(), iz2Var.z.getHeight() - i17) / 1.8f);
                    }
                    int M4 = bm.M(24.0f) + ((int) (iz2Var.e + Math.max(r0 + r2 + (iz2Var.G != null ? bm.M(40.0f) : 0), ((iz2Var.z.getHeight() - i17) - iz2Var.I) / 2) + (min / 2)));
                    if (iz2Var.S) {
                        M4 += bm.M(24.0f);
                    }
                    i4 = 0;
                    iz2Var.k.showAtLocation(iz2Var.z, 0, (int) ((r2.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout10.getMeasuredWidth()) / 2.0f), M4);
                    try {
                        iz2Var.z.performHapticFeedback(0);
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
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout32 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert4, i, iz2Var.c0, iz2Var.z.getContext());
        ayb aybVar2 = null;
        rm0 c6 = tm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout32, null, true);
        c6.q(s4e.k(iz2Var.c0));
        dt8.s(c6, bm.M(12.0f), 8.0f);
        c6.T.e = true;
        actionBarPopupWindow$ActionBarPopupWindowLayout32.setBackground(c6);
        i2 = iz2Var.V;
        if (i2 != 3) {
        }
        i6 = i4;
        while (i6 < actionBarPopupWindow$ActionBarPopupWindowLayout2.getItemsCount()) {
        }
    }
}
