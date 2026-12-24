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
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;
import java.util.WeakHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wj6 wj6Var;
        boolean z;
        boolean z2;
        float f;
        float[] fArr;
        float hypot;
        boolean z3;
        boolean z4;
        zu3[] zu3VarArr;
        int i;
        int i2;
        byte b;
        int i3;
        Layout layout;
        av3[] av3VarArr;
        boolean z5;
        int i4;
        byte b2 = 4;
        boolean z6 = true;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.b;
                wj6 wj6Var2 = s1Var.x;
                if (wj6Var2 != null) {
                    CharacterStyle characterStyle = wj6Var2.i;
                    final String url = characterStyle instanceof ltc ? ((ltc) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        s1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = s1Var.H;
                    final float f2 = s1Var.y;
                    if (s1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) s1Var.x.i;
                        wj6Var = null;
                        i01 h = dg9.h(1, null, s1Var.getContext(), false);
                        h.R = url;
                        h.S = false;
                        CharSequence[] charSequenceArr = {xo6.M0(2131747379, null), xo6.M0(2131751690, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: m1
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i5) {
                                s1 s1Var2 = (s1) o1.this.b;
                                e eVar = s1Var2.L;
                                if (i5 == 0) {
                                    s1Var2.d(clickableSpan, staticLayout, f2);
                                    return;
                                }
                                if (i5 == 1) {
                                    String str = url;
                                    cn.g(str);
                                    if (cn.G3()) {
                                        if (str.startsWith("@")) {
                                            ax2.v(null, 2131743111, d61.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            ax2.v(null, 2131749001, d61.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            ax2.v(null, 2131748557, d61.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        h.O = charSequenceArr;
                        h.N = onClickListener;
                        h.J0 = new n1(this, (byte) 0);
                        h.show();
                    } else {
                        wj6Var = null;
                    }
                    s1Var.x = wj6Var;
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
                o00 o00Var = (o00) this.b;
                if (o00Var.R != this || (z = o00Var.Q)) {
                    return;
                }
                o00Var.R = null;
                if (!o00Var.W.a) {
                    o00Var.S = true;
                    return;
                }
                if (z) {
                    return;
                }
                o00Var.d.setVisibility(0);
                a52 a52Var = (a52) o00Var;
                a52Var.s1.setTranslationX(0.0f);
                a52Var.d.setTranslationY(a52Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                a52Var.V3 = animatorSet;
                g42 g42Var = a52Var.T3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(a52Var, g42Var, 0.0f, 400.0f));
                a52Var.V3.setDuration(400L);
                a52Var.V3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                g42Var.getClass();
                g42Var.a(a52Var, valueOf);
                a52Var.V3.start();
                g9b g9bVar = a52Var.U3;
                if (g9bVar != null) {
                    g9bVar.d();
                }
                g9b g9bVar2 = new g9b((Object) a52Var.d, (rt4) g9b.p, 0.0f);
                a52Var.U3 = g9bVar2;
                g9bVar2.m.a(a52Var.L0 ? 0.86f : 0.75f);
                a52Var.U3.m.b(350.0f);
                a52Var.U3.h();
                a52Var.H = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                a52Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(a52Var.f, up.d, a52Var.h ? a52Var.n : 0));
                a52Var.y.setDuration(400L);
                a52Var.y.setStartDelay(20L);
                a52Var.y.setInterpolator(a52Var.I);
                rp rpVar = new rp((int[]) null);
                a52Var.W3 = new jr1(a52Var, rpVar, a52Var.x, (byte) 11);
                a52Var.U3.a(new dz0(a52Var, b2));
                a52Var.y.addListener(new i00(a52Var, (byte) 2));
                rpVar.d();
                j38.e().k(101, 512);
                a52Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                a52Var.G();
                a52Var.b.invalidate();
                ofFloat.addUpdateListener(new e32(a52Var, (byte) 1));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(m93.f);
                ofFloat.start();
                return;
            case 4:
                g40 g40Var = (g40) this.b;
                a50 a50Var = g40Var.H;
                if (MediaController.x().y0 != null) {
                    int i5 = a50Var.B2 + 1;
                    a50Var.B2 = i5;
                    if (i5 != 1) {
                        if (i5 != 2) {
                            MediaController.x().k0(true, 13.0f);
                            return;
                        } else {
                            MediaController.x().k0(true, 7.0f);
                            cn.h3(this, 2000L);
                            return;
                        }
                    }
                    g40Var.w = true;
                    a50Var.z2 = 1;
                    if (MediaController.x().G()) {
                        a50Var.O0();
                    } else if (a50Var.z2 == 1) {
                        cn.r(a50Var.G2);
                        a50Var.D2 = 0L;
                    }
                    MediaController.x().k0(true, 4.0f);
                    cn.h3(this, 2000L);
                    return;
                }
                return;
            case 5:
                a50 a50Var2 = (a50) this.b;
                m2d m2dVar = MediaController.x().m0;
                long U = m2dVar == null ? 0L : m2dVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    a50Var2.C2 = System.currentTimeMillis();
                    return;
                }
                float f3 = a50Var2.A2;
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - a50Var2.C2;
                a50Var2.C2 = currentTimeMillis;
                long j2 = currentTimeMillis - a50Var2.D2;
                int i6 = a50Var2.B2;
                float f4 = ((long) ((f3 * r1) + (((i6 == 1 ? 3L : i6 == 2 ? 6L : 12L) * j) - j))) / U;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                a50Var2.A2 = f4;
                fi7 fi7Var = MediaController.x().y0;
                if (fi7Var != null && fi7Var.U3()) {
                    if (!MediaController.x().G()) {
                        MediaController.x().y0.b0 = a50Var2.A2;
                    }
                    a50Var2.S0(fi7Var, false);
                }
                if (a50Var2.z2 == 1 && a50Var2.B2 > 0 && MediaController.x().G()) {
                    if (j2 > 200 || a50Var2.A2 == 0.0f) {
                        a50Var2.D2 = currentTimeMillis;
                        MediaController.x().f0(MediaController.x().y0, f4);
                    }
                    if (a50Var2.B2 <= 0 || a50Var2.A2 <= 0.0f) {
                        return;
                    }
                    cn.h3(a50Var2.G2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.S = new mv6();
                usersSelectActivity.T = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.K = false;
                q90 q90Var = (q90) this.b;
                usersSelectActivity.W = q90Var.g0();
                usersSelectActivity.n = new l0(this, (byte) 27);
                q90Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                cl6 cl6Var = (cl6) this.b;
                ry3 ry3Var = cl6Var.c;
                ja0 ja0Var = cl6Var.a;
                if (cl6Var.H) {
                    if (cl6Var.x) {
                        cl6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        ja0Var.d = currentAnimationTimeMillis;
                        ja0Var.f = -1L;
                        ja0Var.e = currentAnimationTimeMillis;
                        ja0Var.g = 0.5f;
                    }
                    if ((ja0Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > ja0Var.f + ja0Var.h) || !cl6Var.e()) {
                        cl6Var.H = false;
                        return;
                    }
                    if (cl6Var.y) {
                        cl6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        ry3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (ja0Var.e == 0) {
                        jr4.h("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = ja0Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - ja0Var.e;
                    ja0Var.e = currentAnimationTimeMillis2;
                    cl6Var.J.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * ja0Var.c));
                    WeakHashMap weakHashMap = m4d.a;
                    ry3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                di0 di0Var = (di0) this.b;
                bi0 bi0Var = di0Var.b;
                if (bi0Var == null) {
                    bi0Var = new bi0(di0Var, b3);
                    di0Var.b = bi0Var;
                }
                int i7 = di0Var.c + 1;
                di0Var.c = i7;
                bi0Var.b = i7;
                di0Var.postDelayed(bi0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : fn0.w.keySet()) {
                    if (!thread.isAlive()) {
                        fn0.w.remove(thread);
                    }
                }
                if (fn0.w.isEmpty()) {
                    fn0.x = false;
                    return;
                } else {
                    cn.h3(((fn0) this.b).p, 5000L);
                    return;
                }
            case 10:
                i01 i01Var = (i01) this.b;
                if (i01Var.J != this || (z2 = i01Var.L)) {
                    return;
                }
                i01Var.J = null;
                m93 m93Var = i01Var.m0;
                if (z2) {
                    return;
                }
                i01Var.b.setVisibility(0);
                i01Var.f0();
                if (i01Var.M) {
                    i01Var.c.setLayerType(2, null);
                }
                boolean z7 = i01Var.W0;
                ViewGroup viewGroup = i01Var.b;
                if (z7) {
                    viewGroup.setTranslationX(cn.M(48.0f));
                    i01Var.b.setAlpha(0.0f);
                    i01Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(cn.n, i01Var.J())) + cn.M(10.0f) + i01Var.L() + i01Var.e);
                }
                i01Var.b0();
                i01Var.C0 = (byte) 1;
                ValueAnimator valueAnimator2 = i01Var.D0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(i01Var.E0, 1.0f);
                i01Var.D0 = ofFloat2;
                ofFloat2.addUpdateListener(new wz0(i01Var, (byte) 0));
                i01Var.B0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(i01Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(i01Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(i01Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new wz0(i01Var, (byte) 1));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(i01Var.b0, up.d, i01Var.q0 ? i01Var.r0 : 0));
                arrayList.add(i01Var.D0);
                i01Var.z(arrayList, true);
                i01Var.B0.playTogether(arrayList);
                boolean z8 = i01Var.W0;
                AnimatorSet animatorSet3 = i01Var.B0;
                if (z8) {
                    animatorSet3.setDuration(250L);
                    i01Var.B0.setInterpolator(m93.f);
                } else {
                    animatorSet3.setDuration(i01Var.l0);
                    i01Var.B0.setInterpolator(m93Var);
                }
                i01Var.B0.setStartDelay(i01Var.y ? 0L : 20L);
                i01Var.B0.setInterpolator(m93Var);
                i01Var.N0.d();
                i01Var.B0.addListener(new b01(i01Var, (byte) 0));
                if (i01Var.M0) {
                    j38.e().k(101, 512);
                }
                i01Var.B0.start();
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (cn.r2(true)) {
                        if (g41.a) {
                            tk4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (g41.a) {
                        tk4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 12:
                pd1 pd1Var = (pd1) this.b;
                CameraView cameraView = pd1Var.d;
                if (cameraView == null || pd1Var.S || cameraView.getCameraSession() == null) {
                    return;
                }
                pd1Var.f.post(new qu0(this, (byte) 20));
                return;
            case 13:
                de1 de1Var = (de1) this.b;
                de1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                de1Var.f.performHapticFeedback(0);
                Runnable runnable = de1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                kf1 kf1Var = (kf1) this.b;
                pf1 pf1Var = kf1Var.f;
                if (pf1Var == null || kf1Var.e == null) {
                    return;
                }
                float[] fArr2 = kf1Var.h;
                float[] fArr3 = kf1Var.g;
                float width = pf1Var.getWidth();
                float height = pf1Var.getHeight();
                float f5 = -3.4028235E38f;
                float f6 = Float.MAX_VALUE;
                int i8 = 0;
                while (i8 < 4) {
                    kf1Var.d(pf1Var, i8 % 2 == 0 ? 0.0f : width, i8 < 2 ? 0.0f : height);
                    f6 = Math.min(f6, fArr3[1]);
                    f5 = Math.max(f5, fArr3[1]);
                    i8++;
                }
                float f7 = width / 2.0f;
                float f8 = height / 2.0f;
                float d = kf1Var.d(pf1Var, f7, f8);
                float f9 = fArr3[1];
                float d2 = kf1Var.d(pf1Var, width, f8) - d;
                float f10 = fArr3[1] - f9;
                if (width <= 0.0f) {
                    fArr = fArr2;
                    f = f5;
                    hypot = 1.0f;
                } else {
                    f = f5;
                    fArr = fArr2;
                    hypot = ((float) Math.hypot(d2, f10)) / f7;
                }
                kf1.g(pf1Var, fArr);
                kf1Var.e.d(d, f9, f6, f, (float) Math.toDegrees(Math.atan2(f10, d2)), hypot, pf1Var.getEditText().getPaint(), pf1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], pf1Var.getEditText().getLayout() != null ? pf1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = pf1Var.getParent();
                ff1 ff1Var = kf1Var.e;
                if (parent == null) {
                    ff1Var.e(null, null);
                } else {
                    ff1Var.e(pf1Var.x(-1), pf1Var.x(1));
                }
                kf1Var.e.postOnAnimation(this);
                return;
            case 15:
                pf1 pf1Var2 = (pf1) this.b;
                if (pf1Var2.isAttachedToWindow()) {
                    pf1Var2.z();
                    pf1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                a52 a52Var2 = (a52) this.b;
                if (a52Var2.F4 == this) {
                    a52Var2.F4 = null;
                    a52Var2.P0();
                    return;
                }
                return;
            case 17:
                f72 f72Var = (f72) this.b;
                if (f72Var.W) {
                    f72Var.R.clear();
                    f72Var.T.clear();
                    f72Var.U.clear();
                    f72Var.f();
                    return;
                }
                return;
            case 18:
                u92 u92Var = (u92) this.b;
                v92 v92Var = u92Var.T;
                if (v92Var.b0 == null || v92Var.c0) {
                    return;
                }
                int computeVerticalScrollOffset = v92Var.N.computeVerticalScrollOffset();
                boolean z9 = v92Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (u92Var.e() - u92Var.r) + u92Var.n;
                float max = Math.max(0.0f, (v92Var.T - Math.max(0, computeVerticalScrollOffset - v92Var.getListTopPadding())) - cn.M(52.0f));
                float max2 = Math.max(0.0f, ((v92Var.N.getMeasuredHeight() - (v92Var.T - computeVerticalScrollOffset)) - v92Var.getListTopPadding()) - cn.M(84.0f));
                float M = cn.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= v92Var.getListTopPadding()) ? max2 < M ? cn.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * cn.M(6.0f);
                int i9 = (int) M2;
                if (Math.abs(i9) > 0 && v92Var.N.canScrollVertically(i9) && (M2 <= 0.0f || !z9)) {
                    v92Var.T += M2;
                    v92Var.N.scrollBy(0, i9);
                    u92Var.invalidate();
                }
                u92Var.P = true;
                u92Var.postDelayed(this, 15L);
                return;
            case 19:
                va2 va2Var = (va2) this.b;
                o1 o1Var = va2Var.j1;
                a52 a52Var3 = va2Var.d;
                az8 az8Var = va2Var.v1;
                if (az8Var != null) {
                    EditTextBoldCursor editField = az8Var.getEditField();
                    if (va2Var.W || editField == null || !va2Var.V || va2Var.t1 || cn.D || cn.E || !a52Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    a52Var3.v(editField);
                    cn.r(o1Var);
                    cn.h3(o1Var, 100L);
                    return;
                }
                return;
            case 20:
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
            case 21:
                ContactsActivity contactsActivity = (ContactsActivity) this.b;
                contactsActivity.b.Z();
                contactsActivity.j0 = false;
                return;
            case 22:
                hm3 hm3Var = (hm3) this.b;
                hm3Var.r0.onDismiss(hm3Var.z0);
                return;
            case 23:
                cn.r(this);
                ut3 ut3Var = (ut3) this.b;
                if (ut3Var.r != 1 || ut3Var.s == null) {
                    return;
                }
                Editable text = ut3Var.f.a.I0.getText();
                boolean z10 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = ut3Var.s.getRightMode() == 2;
                long j4 = ut3Var.v0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z11) {
                        if (!z10 || ut3Var.Y > j4) {
                            ut3Var.s.setRightMode(0);
                            ut3Var.v0 = uptimeMillis2;
                        }
                    } else if (z10 && uptimeMillis2 - ut3Var.Y > 1200 && uptimeMillis2 - ut3Var.u0 > 1200) {
                        ut3Var.s.setRightMode(2);
                        ut3Var.v0 = uptimeMillis2;
                    }
                }
                cn.h3(this, 50L);
                return;
            case 24:
                xt3 xt3Var = (xt3) this.b;
                xt3Var.m1 = false;
                if (xt3Var.isAttachedToWindow() && xt3Var.getVisibility() == 0) {
                    xt3Var.invalidate();
                    xt3Var.m1 = true;
                    xt3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                cv3 cv3Var = (cv3) this.b;
                TextView textView = cv3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    cv3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                av3[] av3VarArr2 = (av3[]) editableText.getSpans(0, editableText.length(), av3.class);
                int length = av3VarArr2.length;
                int i10 = 0;
                boolean z12 = false;
                while (true) {
                    int i11 = 33;
                    if (i10 >= length) {
                        boolean z13 = z6;
                        float f11 = 0.5f;
                        zu3[] zu3VarArr2 = (zu3[]) editableText.getSpans(0, editableText.length(), zu3.class);
                        int length2 = zu3VarArr2.length;
                        int i12 = 0;
                        while (i12 < length2) {
                            zu3 zu3Var = zu3VarArr2[i12];
                            int spanStart = editableText.getSpanStart(zu3Var);
                            int spanEnd = editableText.getSpanEnd(zu3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                zu3VarArr = zu3VarArr2;
                                i = length2;
                                i2 = i12;
                                b = b3;
                                editableText.removeSpan(zu3Var);
                            } else {
                                b = b3;
                                if (yz6.x(uptimeMillis3 - zu3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(zu3Var);
                                    zu3VarArr = zu3VarArr2;
                                    i = length2;
                                    i2 = i12;
                                } else {
                                    long j5 = zu3Var.b;
                                    if (j5 <= 0) {
                                        j5 = zu3Var.a;
                                    }
                                    if (uptimeMillis3 >= j5 - 16) {
                                        if (!zu3Var.e) {
                                            zu3Var.e = z13;
                                            nt3 nt3Var = cv3Var.h;
                                            if (nt3Var != null) {
                                                ut3 ut3Var2 = nt3Var.b;
                                                float[] fArr4 = ut3Var2.H0;
                                                io ioVar = ut3Var2.c0;
                                                if (ioVar == null || ioVar.c < 0.2f || !ut3Var2.u(fArr4) || (layout = ut3Var2.f.a.I0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                    zu3VarArr = zu3VarArr2;
                                                    i = length2;
                                                } else {
                                                    int lineForOffset = layout.getLineForOffset(spanStart);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                    float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                    zu3VarArr = zu3VarArr2;
                                                    yt3 yt3Var = ut3Var2.x;
                                                    float f12 = primaryHorizontal + fArr4[b];
                                                    i = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr4[b];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i13 = ((int) (ut3Var2.U * 2.5f)) + 2;
                                                    Random random = yt3Var.t;
                                                    int i14 = i13 + (random.nextFloat() < f11 ? (byte) 1 : b);
                                                    int i15 = b;
                                                    while (i15 < i14) {
                                                        yt3 yt3Var2 = yt3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f12) * random.nextFloat()) + f12;
                                                        float z14 = rl4.z(lineBottom, lineTop, j19.f(random, 0.85f, 0.15f), lineTop);
                                                        float M3 = cn.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f13 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f11) * 2.2f) - 1.5707963267948966d;
                                                        yt3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, j19.f(random, 0.55f, 0.45f), j19.f(random, f11, 0.55f));
                                                        i15++;
                                                        lineTop = f13;
                                                        yt3Var = yt3Var2;
                                                        i12 = i12;
                                                        f11 = 0.5f;
                                                    }
                                                }
                                                i2 = i12;
                                                i3 = 33;
                                                editableText.setSpan(zu3Var, spanStart, spanEnd, i3);
                                            }
                                        }
                                        zu3VarArr = zu3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                        i3 = i11;
                                        editableText.setSpan(zu3Var, spanStart, spanEnd, i3);
                                    } else {
                                        zu3VarArr = zu3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                    }
                                    z12 = true;
                                }
                            }
                            i12 = i2 + 1;
                            b3 = b;
                            zu3VarArr2 = zu3VarArr;
                            length2 = i;
                            i11 = 33;
                            f11 = 0.5f;
                            z13 = true;
                        }
                        for (yu3 yu3Var : (yu3[]) editableText.getSpans(b3, editableText.length(), yu3.class)) {
                            if (yu3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(yu3Var);
                                int spanEnd2 = editableText.getSpanEnd(yu3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = yu3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(yu3Var, spanStart2, spanEnd2, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(yu3Var);
                            }
                        }
                        bv3 bv3Var = cv3Var.j;
                        if (bv3Var == null || cv3Var.m <= 0.0f || editableText.getSpanStart(bv3Var) < 0) {
                            z3 = false;
                            z4 = z12;
                        } else {
                            z3 = false;
                            editableText.setSpan(cv3Var.j, 0, editableText.length(), 18);
                            z4 = true;
                        }
                        if (z4) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            cv3Var.g = z3;
                            return;
                        }
                    }
                    av3 av3Var = av3VarArr2[i10];
                    int spanStart3 = editableText.getSpanStart(av3Var);
                    int spanEnd3 = editableText.getSpanEnd(av3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        av3VarArr = av3VarArr2;
                        z5 = z6;
                        i4 = length;
                    } else {
                        z5 = z6;
                        i4 = length;
                        av3VarArr = av3VarArr2;
                        if (uptimeMillis3 < (Math.max(0, av3Var.c - 1) * 22) + av3Var.a + 320) {
                            editableText.setSpan(av3Var, spanStart3, spanEnd3, 33);
                            z12 = z5;
                            i10++;
                            length = i4;
                            av3VarArr2 = av3VarArr;
                            z6 = z5;
                        }
                    }
                    editableText.removeSpan(av3Var);
                    i10++;
                    length = i4;
                    av3VarArr2 = av3VarArr;
                    z6 = z5;
                }
                break;
            case 26:
                if (!((rv3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((rv3) this.b).a.size()) {
                        qv3 qv3Var = (qv3) ((rv3) this.b).a.get(i16);
                        if (qv3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            qv3Var.recycle();
                            ((rv3) this.b).a.remove(i16);
                            ((rv3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((rv3) this.b).a.isEmpty() && ((rv3) this.b).c.isEmpty()) {
                    ((rv3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((rv3) this.b).h = true;
                    return;
                }
            case 27:
                ix3 ix3Var = (ix3) this.b;
                ix3Var.M.clear();
                ix3Var.getNotificationCenter().k(j38.k5, new Object[0]);
                return;
            case 28:
                zo zoVar = (zo) this.b;
                zoVar.a(true);
                zoVar.invalidateSelf();
                return;
            default:
                ry3 ry3Var2 = (ry3) this.b;
                ry3Var2.x = null;
                ry3Var2.drawableStateChanged();
                return;
        }
    }
}
