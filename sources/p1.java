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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        oo3[] oo3VarArr;
        int i;
        byte b;
        int i2;
        Layout layout;
        boolean z4;
        int i3;
        int i4;
        boolean z5 = true;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                t76 t76Var = t1Var.x;
                if (t76Var != null) {
                    CharacterStyle characterStyle = t76Var.i;
                    final String url = characterStyle instanceof xac ? ((xac) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        t1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = t1Var.E;
                    final float f = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        nx0 h = ck9.h(1, null, t1Var.getContext(), false);
                        h.P = url;
                        h.Q = false;
                        CharSequence[] charSequenceArr = {sc6.M0(2131747536, null), sc6.M0(2131751724, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: n1
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i5) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i5 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f);
                                    return;
                                }
                                if (i5 == 1) {
                                    String str = url;
                                    gl.g(str);
                                    if (gl.D3()) {
                                        if (str.startsWith("@")) {
                                            ks2.v(null, 2131743312, e31.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            ks2.v(null, 2131749108, e31.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            ks2.v(null, 2131748667, e31.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        h.M = charSequenceArr;
                        h.L = onClickListener;
                        h.I0 = new o1(this, (byte) 0);
                        h.show();
                    }
                    t1Var.x = null;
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
                gb gbVar = (gb) this.b;
                ValueAnimator valueAnimator = gbVar.m;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                gbVar.m.start();
                return;
            case 3:
                n10 n10Var = (n10) this.b;
                i20 i20Var = n10Var.E;
                if (MediaController.z().v0 != null) {
                    int i5 = i20Var.C2 + 1;
                    i20Var.C2 = i5;
                    if (i5 != 1) {
                        if (i5 != 2) {
                            MediaController.z().p0(true, 13.0f);
                            return;
                        } else {
                            MediaController.z().p0(true, 7.0f);
                            gl.e3(this, 2000L);
                            return;
                        }
                    }
                    n10Var.w = true;
                    i20Var.A2 = 1;
                    if (MediaController.z().G()) {
                        i20Var.T0();
                    } else if (i20Var.A2 == 1) {
                        gl.r(i20Var.H2);
                        i20Var.E2 = 0L;
                    }
                    MediaController.z().p0(true, 4.0f);
                    gl.e3(this, 2000L);
                    return;
                }
                return;
            case 4:
                i20 i20Var2 = (i20) this.b;
                bic bicVar = MediaController.z().j0;
                long U = bicVar == null ? 0L : bicVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    i20Var2.D2 = System.currentTimeMillis();
                    return;
                }
                float f2 = i20Var2.B2;
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - i20Var2.D2;
                i20Var2.D2 = currentTimeMillis;
                long j2 = currentTimeMillis - i20Var2.E2;
                int i6 = i20Var2.C2;
                float f3 = ((long) ((f2 * r1) + (((i6 == 1 ? 3L : i6 == 2 ? 6L : 12L) * j) - j))) / U;
                if (f3 < 0.0f) {
                    f3 = 0.0f;
                }
                i20Var2.B2 = f3;
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null && y57Var.I3()) {
                    if (!MediaController.z().G()) {
                        MediaController.z().v0.b0 = i20Var2.B2;
                    }
                    i20Var2.X0(y57Var, false);
                }
                if (i20Var2.A2 == 1 && i20Var2.C2 > 0 && MediaController.z().G()) {
                    if (j2 > 200 || i20Var2.B2 == 0.0f) {
                        i20Var2.E2 = currentTimeMillis;
                        MediaController.z().l0(MediaController.z().v0, f3);
                    }
                    if (i20Var2.C2 <= 0 || i20Var2.B2 <= 0.0f) {
                        return;
                    }
                    gl.e3(i20Var2.H2, 16L);
                    return;
                }
                return;
            case 5:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.P = new ej6();
                usersSelectActivity.Q = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.H = false;
                w60 w60Var = (w60) this.b;
                usersSelectActivity.T = w60Var.X();
                usersSelectActivity.n = new m0(this, (byte) 24);
                w60Var.presentFragment(usersSelectActivity);
                return;
            case 6:
                z86 z86Var = (z86) this.b;
                fs3 fs3Var = z86Var.c;
                p70 p70Var = z86Var.a;
                if (z86Var.E) {
                    if (z86Var.x) {
                        z86Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        p70Var.d = currentAnimationTimeMillis;
                        p70Var.f = -1L;
                        p70Var.e = currentAnimationTimeMillis;
                        p70Var.g = 0.5f;
                    }
                    if ((p70Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > p70Var.f + p70Var.h) || !z86Var.e()) {
                        z86Var.E = false;
                        return;
                    }
                    if (z86Var.y) {
                        z86Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        fs3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (p70Var.e == 0) {
                        uj4.l("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = p70Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - p70Var.e;
                    p70Var.e = currentAnimationTimeMillis2;
                    z86Var.G.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * p70Var.c));
                    WeakHashMap weakHashMap = zjc.a;
                    fs3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                jf0 jf0Var = (jf0) this.b;
                gf0 gf0Var = jf0Var.b;
                if (gf0Var == null) {
                    gf0Var = new gf0(jf0Var, b2);
                    jf0Var.b = gf0Var;
                }
                int i7 = jf0Var.c + 1;
                jf0Var.c = i7;
                gf0Var.b = i7;
                jf0Var.postDelayed(gf0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 8:
                for (Thread thread : ek0.w.keySet()) {
                    if (!thread.isAlive()) {
                        ek0.w.remove(thread);
                    }
                }
                if (ek0.w.isEmpty()) {
                    ek0.x = false;
                    return;
                } else {
                    gl.e3(((ek0) this.b).p, 5000L);
                    return;
                }
            case 9:
                nx0 nx0Var = (nx0) this.b;
                if (nx0Var.H != this || (z = nx0Var.J)) {
                    return;
                }
                nx0Var.H = null;
                if (z) {
                    return;
                }
                nx0Var.b.setVisibility(0);
                if (nx0Var.j0()) {
                    return;
                }
                if (nx0Var.K) {
                    nx0Var.c.setLayerType(2, null);
                }
                boolean z6 = nx0Var.V0;
                ViewGroup viewGroup = nx0Var.b;
                if (z6) {
                    viewGroup.setTranslationX(gl.M(48.0f));
                    nx0Var.b.setAlpha(0.0f);
                    nx0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(gl.n, nx0Var.O())) + gl.M(10.0f) + nx0Var.P() + nx0Var.f);
                }
                nx0Var.e0();
                nx0Var.B0 = (byte) 1;
                ValueAnimator valueAnimator2 = nx0Var.C0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(nx0Var.D0, 1.0f);
                nx0Var.C0 = ofFloat;
                ofFloat.addUpdateListener(new bx0(nx0Var, (byte) 0));
                nx0Var.A0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(nx0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(nx0Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(nx0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat2.addUpdateListener(new bx0(nx0Var, (byte) 1));
                arrayList.add(ofFloat2);
                arrayList.add(ObjectAnimator.ofInt(nx0Var.Z, rn.d, nx0Var.p0 ? nx0Var.q0 : 0));
                arrayList.add(nx0Var.C0);
                nx0Var.C(arrayList, true);
                nx0Var.A0.playTogether(arrayList);
                boolean z7 = nx0Var.V0;
                AnimatorSet animatorSet = nx0Var.A0;
                if (z7) {
                    animatorSet.setDuration(250L);
                    nx0Var.A0.setInterpolator(t43.f);
                } else {
                    animatorSet.setDuration(nx0Var.k0);
                    nx0Var.A0.setInterpolator(nx0Var.l0);
                }
                nx0Var.A0.setStartDelay(nx0Var.E ? 0L : 20L);
                nx0Var.A0.setInterpolator(nx0Var.l0);
                nx0Var.M0.d();
                nx0Var.A0.addListener(new gx0(nx0Var, (byte) 0));
                if (nx0Var.L0) {
                    ep7.e().k(99, 512);
                }
                nx0Var.A0.start();
                return;
            case 10:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (gl.o2(true)) {
                        if (g11.a) {
                            yc4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (g11.a) {
                        yc4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 11:
                na1 na1Var = (na1) this.b;
                CameraView cameraView = na1Var.d;
                if (cameraView == null || na1Var.P || cameraView.getCameraSession() == null) {
                    return;
                }
                na1Var.f.post(new fv0(this, (byte) 16));
                return;
            case 12:
                bb1 bb1Var = (bb1) this.b;
                bb1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                bb1Var.f.performHapticFeedback(0);
                Runnable runnable = bb1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 13:
                ic1 ic1Var = (ic1) this.b;
                mc1 mc1Var = ic1Var.f;
                if (mc1Var == null || ic1Var.e == null) {
                    return;
                }
                float[] fArr = ic1Var.h;
                float[] fArr2 = ic1Var.g;
                float width = mc1Var.getWidth();
                float height = mc1Var.getHeight();
                float f4 = Float.MAX_VALUE;
                float f5 = -3.4028235E38f;
                int i8 = 0;
                while (i8 < 4) {
                    ic1Var.d(mc1Var, i8 % 2 == 0 ? 0.0f : width, i8 < 2 ? 0.0f : height);
                    f4 = Math.min(f4, fArr2[1]);
                    f5 = Math.max(f5, fArr2[1]);
                    i8++;
                }
                float f6 = width / 2.0f;
                float f7 = height / 2.0f;
                float d = ic1Var.d(mc1Var, f6, f7);
                float f8 = fArr2[1];
                float d2 = ic1Var.d(mc1Var, width, f7) - d;
                float f9 = fArr2[1] - f8;
                float hypot = width <= 0.0f ? 1.0f : ((float) Math.hypot(d2, f9)) / f6;
                ic1.g(mc1Var, fArr);
                ic1Var.e.d(d, f8, f4, f5, (float) Math.toDegrees(Math.atan2(f9, d2)), hypot, mc1Var.getEditText().getPaint(), mc1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], mc1Var.getEditText().getLayout() != null ? mc1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = mc1Var.getParent();
                dc1 dc1Var = ic1Var.e;
                if (parent == null) {
                    dc1Var.e(null, null);
                } else {
                    dc1Var.e(mc1Var.x(-1), mc1Var.x(1));
                }
                ic1Var.e.postOnAnimation(this);
                return;
            case 14:
                mc1 mc1Var2 = (mc1) this.b;
                if (mc1Var2.isAttachedToWindow()) {
                    mc1Var2.z();
                    mc1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                y32 y32Var = (y32) this.b;
                if (y32Var.T) {
                    y32Var.O.clear();
                    y32Var.Q.clear();
                    y32Var.R.clear();
                    y32Var.f();
                    return;
                }
                return;
            case 16:
                h62 h62Var = (h62) this.b;
                i62 i62Var = h62Var.Q;
                if (i62Var.K == null || i62Var.L) {
                    return;
                }
                int computeVerticalScrollOffset = i62Var.r.computeVerticalScrollOffset();
                boolean z8 = i62Var.r.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (h62Var.e() - h62Var.r) + h62Var.n;
                float max = Math.max(0.0f, (i62Var.F - Math.max(0, computeVerticalScrollOffset - i62Var.getListTopPadding())) - gl.M(52.0f));
                float max2 = Math.max(0.0f, ((i62Var.r.getMeasuredHeight() - (i62Var.F - computeVerticalScrollOffset)) - i62Var.getListTopPadding()) - gl.M(84.0f));
                float M = gl.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= i62Var.getListTopPadding()) ? max2 < M ? gl.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * gl.M(6.0f);
                int i9 = (int) M2;
                if (Math.abs(i9) > 0 && i62Var.r.canScrollVertically(i9) && (M2 <= 0.0f || !z8)) {
                    i62Var.F += M2;
                    i62Var.r.scrollBy(0, i9);
                    h62Var.invalidate();
                }
                h62Var.M = true;
                h62Var.postDelayed(this, 15L);
                return;
            case 17:
                g72 g72Var = (g72) this.b;
                p1 p1Var = g72Var.V0;
                bk8 bk8Var = g72Var.h1;
                if (bk8Var != null) {
                    EditTextBoldCursor editField = bk8Var.getEditField();
                    if (g72Var.I || editField == null || !g72Var.H || g72Var.f1 || gl.D || gl.E || !gl.P1()) {
                        return;
                    }
                    editField.requestFocus();
                    gl.F3(editField);
                    gl.r(p1Var);
                    gl.e3(p1Var, 100L);
                    return;
                }
                return;
            case 18:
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
            case 19:
                ContactsActivity contactsActivity = (ContactsActivity) this.b;
                contactsActivity.b.Z();
                contactsActivity.g0 = false;
                return;
            case 20:
                cg3 cg3Var = (cg3) this.b;
                cg3Var.o0.onDismiss(cg3Var.w0);
                return;
            case 21:
                gl.r(this);
                ln3 ln3Var = (ln3) this.b;
                if (ln3Var.r != 1 || ln3Var.s == null) {
                    return;
                }
                Editable text = ln3Var.f.a.F0.getText();
                boolean z9 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z10 = ln3Var.s.getRightMode() == 2;
                long j4 = ln3Var.s0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z10) {
                        if (!z9 || ln3Var.V > j4) {
                            ln3Var.s.setRightMode(0);
                            ln3Var.s0 = uptimeMillis2;
                        }
                    } else if (z9 && uptimeMillis2 - ln3Var.V > 1200 && uptimeMillis2 - ln3Var.r0 > 1200) {
                        ln3Var.s.setRightMode(2);
                        ln3Var.s0 = uptimeMillis2;
                    }
                }
                gl.e3(this, 50L);
                return;
            case 22:
                on3 on3Var = (on3) this.b;
                on3Var.j1 = false;
                if (on3Var.isAttachedToWindow() && on3Var.getVisibility() == 0) {
                    on3Var.invalidate();
                    on3Var.j1 = true;
                    on3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 23:
                ro3 ro3Var = (ro3) this.b;
                TextView textView = ro3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    ro3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                po3[] po3VarArr = (po3[]) editableText.getSpans(0, editableText.length(), po3.class);
                int length = po3VarArr.length;
                int i10 = 0;
                boolean z11 = false;
                while (true) {
                    int i11 = 33;
                    if (i10 >= length) {
                        boolean z12 = z5;
                        float f10 = 0.5f;
                        oo3[] oo3VarArr2 = (oo3[]) editableText.getSpans(0, editableText.length(), oo3.class);
                        int length2 = oo3VarArr2.length;
                        int i12 = 0;
                        while (i12 < length2) {
                            oo3 oo3Var = oo3VarArr2[i12];
                            int spanStart = editableText.getSpanStart(oo3Var);
                            int spanEnd = editableText.getSpanEnd(oo3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                oo3VarArr = oo3VarArr2;
                                i = length2;
                                b = b2;
                                editableText.removeSpan(oo3Var);
                            } else {
                                b = b2;
                                if (uv6.w(uptimeMillis3 - oo3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(oo3Var);
                                    oo3VarArr = oo3VarArr2;
                                    i = length2;
                                } else {
                                    long j5 = oo3Var.b;
                                    if (j5 <= 0) {
                                        j5 = oo3Var.a;
                                    }
                                    if (uptimeMillis3 >= j5 - 16) {
                                        if (!oo3Var.e) {
                                            oo3Var.e = z12;
                                            en3 en3Var = ro3Var.h;
                                            if (en3Var != null) {
                                                ln3 ln3Var2 = en3Var.b;
                                                float[] fArr3 = ln3Var2.E0;
                                                lm lmVar = ln3Var2.Z;
                                                if (lmVar == null || lmVar.c < 0.2f || !ln3Var2.u(fArr3) || (layout = ln3Var2.f.a.F0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                    oo3VarArr = oo3VarArr2;
                                                    i = length2;
                                                } else {
                                                    int lineForOffset = layout.getLineForOffset(spanStart);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                    float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                    oo3VarArr = oo3VarArr2;
                                                    qn3 qn3Var = ln3Var2.x;
                                                    float f11 = primaryHorizontal + fArr3[b];
                                                    i = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                    float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr3[b];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                    int i13 = ((int) (ln3Var2.R * 2.5f)) + 2;
                                                    Random random = qn3Var.t;
                                                    int i14 = i13 + (random.nextFloat() < f10 ? (byte) 1 : b);
                                                    int i15 = b;
                                                    while (i15 < i14) {
                                                        qn3 qn3Var2 = qn3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f11) * random.nextFloat()) + f11;
                                                        float A = me4.A(lineBottom, lineTop, km8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M3 = gl.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        double nextFloat = ((random.nextFloat() - f10) * 2.2f) - 1.5707963267948966d;
                                                        qn3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, km8.e(random, 0.55f, 0.45f), km8.e(random, f10, 0.55f));
                                                        i15++;
                                                        lineTop = lineTop;
                                                        qn3Var = qn3Var2;
                                                        i14 = i14;
                                                        f10 = 0.5f;
                                                    }
                                                }
                                                i2 = 33;
                                                editableText.setSpan(oo3Var, spanStart, spanEnd, i2);
                                            }
                                        }
                                        oo3VarArr = oo3VarArr2;
                                        i = length2;
                                        i2 = i11;
                                        editableText.setSpan(oo3Var, spanStart, spanEnd, i2);
                                    } else {
                                        oo3VarArr = oo3VarArr2;
                                        i = length2;
                                    }
                                    z11 = true;
                                }
                            }
                            i12++;
                            b2 = b;
                            oo3VarArr2 = oo3VarArr;
                            length2 = i;
                            i11 = 33;
                            f10 = 0.5f;
                            z12 = true;
                        }
                        no3[] no3VarArr = (no3[]) editableText.getSpans(b2, editableText.length(), no3.class);
                        for (no3 no3Var : no3VarArr) {
                            if (no3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(no3Var);
                                int spanEnd2 = editableText.getSpanEnd(no3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = no3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(no3Var, spanStart2, spanEnd2, 33);
                                        z11 = true;
                                    }
                                }
                                editableText.removeSpan(no3Var);
                            }
                        }
                        qo3 qo3Var = ro3Var.j;
                        if (qo3Var == null || ro3Var.m <= 0.0f || editableText.getSpanStart(qo3Var) < 0) {
                            z2 = false;
                            z3 = z11;
                        } else {
                            z2 = false;
                            editableText.setSpan(ro3Var.j, 0, editableText.length(), 18);
                            z3 = true;
                        }
                        if (z3) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            ro3Var.g = z2;
                            return;
                        }
                    }
                    po3 po3Var = po3VarArr[i10];
                    int spanStart3 = editableText.getSpanStart(po3Var);
                    int spanEnd3 = editableText.getSpanEnd(po3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        z4 = z5;
                        i3 = i10;
                        i4 = length;
                    } else {
                        i3 = i10;
                        z4 = z5;
                        i4 = length;
                        if (uptimeMillis3 < (Math.max(0, po3Var.c - 1) * 22) + po3Var.a + 320) {
                            editableText.setSpan(po3Var, spanStart3, spanEnd3, 33);
                            z11 = z4;
                            i10 = i3 + 1;
                            z5 = z4;
                            length = i4;
                        }
                    }
                    editableText.removeSpan(po3Var);
                    i10 = i3 + 1;
                    z5 = z4;
                    length = i4;
                }
                break;
            case 24:
                if (!((fp3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((fp3) this.b).a.size()) {
                        ep3 ep3Var = (ep3) ((fp3) this.b).a.get(i16);
                        if (ep3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            ep3Var.recycle();
                            ((fp3) this.b).a.remove(i16);
                            ((fp3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((fp3) this.b).a.isEmpty() && ((fp3) this.b).c.isEmpty()) {
                    ((fp3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.d(this, 30000L);
                    ((fp3) this.b).h = true;
                    return;
                }
            case 25:
                vq3 vq3Var = (vq3) this.b;
                vq3Var.J.clear();
                vq3Var.getNotificationCenter().k(ep7.e5, new Object[0]);
                return;
            case 26:
                xm xmVar = (xm) this.b;
                xmVar.a(true);
                xmVar.invalidateSelf();
                return;
            case 27:
                fs3 fs3Var2 = (fs3) this.b;
                fs3Var2.x = null;
                fs3Var2.drawableStateChanged();
                return;
            case 28:
                su3 su3Var = (su3) this.b;
                p1 p1Var2 = su3Var.Q;
                mu3 mu3Var = su3Var.a;
                if (su3Var.E || mu3Var == null || !su3Var.O || su3Var.w || gl.D || gl.E || !gl.P1()) {
                    return;
                }
                mu3Var.requestFocus();
                gl.F3(mu3Var);
                gl.r(p1Var2);
                gl.e3(p1Var2, 100L);
                return;
            default:
                si4 si4Var = (si4) ((i8) this.b).d;
                if (!si4Var.a || ((ArrayList) si4Var.c).isEmpty() || ((AnimatorSet) si4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) si4Var.d).start();
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
