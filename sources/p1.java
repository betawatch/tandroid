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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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
        float f;
        float hypot;
        boolean z2;
        byte b;
        lp3[] lp3VarArr;
        int i;
        float f2;
        int i2;
        Layout layout;
        boolean z3;
        TextView textView;
        int i3;
        float f3 = 0.0f;
        boolean z4 = true;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                o86 o86Var = t1Var.x;
                if (o86Var != null) {
                    CharacterStyle characterStyle = o86Var.i;
                    final String url = characterStyle instanceof ibc ? ((ibc) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        t1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = t1Var.E;
                    final float f4 = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        my0 h = mk9.h(1, null, t1Var.getContext(), false);
                        h.P = url;
                        h.Q = false;
                        CharSequence[] charSequenceArr = {nd6.M0(2131747512, null), nd6.M0(2131751700, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: n1
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i4) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i4 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f4);
                                    return;
                                }
                                if (i4 == 1) {
                                    String str = url;
                                    hm.g(str);
                                    if (hm.C3()) {
                                        if (str.startsWith("@")) {
                                            ht2.v(null, 2131743288, d41.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            ht2.v(null, 2131749084, d41.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            ht2.v(null, 2131748643, d41.b0(eVar), R.raw.copy, 36);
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
                hb hbVar = (hb) this.b;
                ValueAnimator valueAnimator = hbVar.m;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                hbVar.m.start();
                return;
            case 3:
                n20 n20Var = (n20) this.b;
                i30 i30Var = n20Var.E;
                if (MediaController.z().v0 != null) {
                    int i4 = i30Var.C2 + 1;
                    i30Var.C2 = i4;
                    if (i4 != 1) {
                        if (i4 != 2) {
                            MediaController.z().o0(true, 13.0f);
                            return;
                        } else {
                            MediaController.z().o0(true, 7.0f);
                            hm.d3(this, 2000L);
                            return;
                        }
                    }
                    n20Var.w = true;
                    i30Var.A2 = 1;
                    if (MediaController.z().G()) {
                        i30Var.T0();
                    } else if (i30Var.A2 == 1) {
                        hm.r(i30Var.H2);
                        i30Var.E2 = 0L;
                    }
                    MediaController.z().o0(true, 4.0f);
                    hm.d3(this, 2000L);
                    return;
                }
                return;
            case 4:
                i30 i30Var2 = (i30) this.b;
                mic micVar = MediaController.z().j0;
                long U = micVar == null ? 0L : micVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    i30Var2.D2 = System.currentTimeMillis();
                    return;
                }
                float f5 = i30Var2.B2;
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - i30Var2.D2;
                i30Var2.D2 = currentTimeMillis;
                long j2 = currentTimeMillis - i30Var2.E2;
                int i5 = i30Var2.C2;
                float f6 = ((long) ((f5 * r1) + (((i5 == 1 ? 3L : i5 == 2 ? 6L : 12L) * j) - j))) / U;
                float f7 = f6 < 0.0f ? 0.0f : f6;
                i30Var2.B2 = f7;
                s67 s67Var = MediaController.z().v0;
                if (s67Var != null && s67Var.I3()) {
                    if (!MediaController.z().G()) {
                        MediaController.z().v0.b0 = i30Var2.B2;
                    }
                    i30Var2.X0(s67Var, false);
                }
                if (i30Var2.A2 == 1 && i30Var2.C2 > 0 && MediaController.z().G()) {
                    if (j2 > 200 || i30Var2.B2 == 0.0f) {
                        i30Var2.E2 = currentTimeMillis;
                        MediaController.z().k0(MediaController.z().v0, f7);
                    }
                    if (i30Var2.C2 <= 0 || i30Var2.B2 <= 0.0f) {
                        return;
                    }
                    hm.d3(i30Var2.H2, 16L);
                    return;
                }
                return;
            case 5:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.P = new zj6();
                usersSelectActivity.Q = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.H = false;
                w70 w70Var = (w70) this.b;
                usersSelectActivity.T = w70Var.Z();
                usersSelectActivity.n = new m0(this, (byte) 26);
                w70Var.presentFragment(usersSelectActivity);
                return;
            case 6:
                u96 u96Var = (u96) this.b;
                dt3 dt3Var = u96Var.c;
                p80 p80Var = u96Var.a;
                if (u96Var.E) {
                    if (u96Var.x) {
                        u96Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        p80Var.d = currentAnimationTimeMillis;
                        p80Var.f = -1L;
                        p80Var.e = currentAnimationTimeMillis;
                        p80Var.g = 0.5f;
                    }
                    if ((p80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > p80Var.f + p80Var.h) || !u96Var.e()) {
                        u96Var.E = false;
                        return;
                    }
                    if (u96Var.y) {
                        u96Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        dt3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (p80Var.e == 0) {
                        qj4.k("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = p80Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - p80Var.e;
                    p80Var.e = currentAnimationTimeMillis2;
                    u96Var.G.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * p80Var.c));
                    WeakHashMap weakHashMap = lkc.a;
                    dt3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                jg0 jg0Var = (jg0) this.b;
                gg0 gg0Var = jg0Var.b;
                if (gg0Var == null) {
                    gg0Var = new gg0(jg0Var, b2);
                    jg0Var.b = gg0Var;
                }
                int i6 = jg0Var.c + 1;
                jg0Var.c = i6;
                gg0Var.b = i6;
                jg0Var.postDelayed(gg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 8:
                for (Thread thread : el0.w.keySet()) {
                    if (!thread.isAlive()) {
                        el0.w.remove(thread);
                    }
                }
                if (el0.w.isEmpty()) {
                    el0.x = false;
                    return;
                } else {
                    hm.d3(((el0) this.b).p, 5000L);
                    return;
                }
            case 9:
                my0 my0Var = (my0) this.b;
                if (my0Var.H != this || (z = my0Var.J)) {
                    return;
                }
                my0Var.H = null;
                if (z) {
                    return;
                }
                my0Var.b.setVisibility(0);
                if (my0Var.k0()) {
                    return;
                }
                if (my0Var.K) {
                    my0Var.c.setLayerType(2, null);
                }
                boolean z5 = my0Var.V0;
                ViewGroup viewGroup = my0Var.b;
                if (z5) {
                    viewGroup.setTranslationX(hm.L(48.0f));
                    my0Var.b.setAlpha(0.0f);
                    my0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(hm.n, my0Var.O())) + hm.L(10.0f) + my0Var.P() + my0Var.f);
                }
                my0Var.f0();
                my0Var.B0 = (byte) 1;
                ValueAnimator valueAnimator2 = my0Var.C0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(my0Var.D0, 1.0f);
                my0Var.C0 = ofFloat;
                ofFloat.addUpdateListener(new ay0(my0Var, (byte) 0));
                my0Var.A0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(my0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(my0Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(my0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat2.addUpdateListener(new ay0(my0Var, (byte) 1));
                arrayList.add(ofFloat2);
                arrayList.add(ObjectAnimator.ofInt(my0Var.Z, to.d, my0Var.p0 ? my0Var.q0 : 0));
                arrayList.add(my0Var.C0);
                my0Var.C(arrayList, true);
                my0Var.A0.playTogether(arrayList);
                boolean z6 = my0Var.V0;
                AnimatorSet animatorSet = my0Var.A0;
                if (z6) {
                    animatorSet.setDuration(250L);
                    my0Var.A0.setInterpolator(r53.f);
                } else {
                    animatorSet.setDuration(my0Var.k0);
                    my0Var.A0.setInterpolator(my0Var.l0);
                }
                my0Var.A0.setStartDelay(my0Var.E ? 0L : 20L);
                my0Var.A0.setInterpolator(my0Var.l0);
                my0Var.M0.d();
                my0Var.A0.addListener(new fy0(my0Var, (byte) 0));
                if (my0Var.L0) {
                    op7.e().k(99, 512);
                }
                my0Var.A0.start();
                return;
            case 10:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (hm.n2(true)) {
                        if (f21.a) {
                            fd4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (f21.a) {
                        fd4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 11:
                nb1 nb1Var = (nb1) this.b;
                CameraView cameraView = nb1Var.d;
                if (cameraView == null || nb1Var.P || cameraView.getCameraSession() == null) {
                    return;
                }
                nb1Var.f.post(new vs0(this, (byte) 18));
                return;
            case 12:
                bc1 bc1Var = (bc1) this.b;
                bc1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                bc1Var.f.performHapticFeedback(0);
                Runnable runnable = bc1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 13:
                id1 id1Var = (id1) this.b;
                md1 md1Var = id1Var.f;
                if (md1Var == null || id1Var.e == null) {
                    return;
                }
                float[] fArr = id1Var.h;
                float[] fArr2 = id1Var.g;
                float width = md1Var.getWidth();
                float height = md1Var.getHeight();
                float f8 = Float.MAX_VALUE;
                float f9 = -3.4028235E38f;
                int i7 = 0;
                while (i7 < 4) {
                    id1Var.d(md1Var, i7 % 2 == 0 ? 0.0f : width, i7 < 2 ? 0.0f : height);
                    f8 = Math.min(f8, fArr2[1]);
                    f9 = Math.max(f9, fArr2[1]);
                    i7++;
                }
                float f10 = width / 2.0f;
                float f11 = height / 2.0f;
                float d = id1Var.d(md1Var, f10, f11);
                float f12 = fArr2[1];
                float d2 = id1Var.d(md1Var, width, f11) - d;
                float f13 = fArr2[1] - f12;
                if (width <= 0.0f) {
                    f = d2;
                    hypot = 1.0f;
                } else {
                    f = d2;
                    hypot = ((float) Math.hypot(d2, f13)) / f10;
                }
                id1.g(md1Var, fArr);
                id1Var.e.d(d, f12, f8, f9, (float) Math.toDegrees(Math.atan2(f13, f)), hypot, md1Var.getEditText().getPaint(), md1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], md1Var.getEditText().getLayout() != null ? md1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = md1Var.getParent();
                dd1 dd1Var = id1Var.e;
                if (parent == null) {
                    dd1Var.e(null, null);
                } else {
                    dd1Var.e(md1Var.x(-1), md1Var.x(1));
                }
                id1Var.e.postOnAnimation(this);
                return;
            case 14:
                md1 md1Var2 = (md1) this.b;
                if (md1Var2.isAttachedToWindow()) {
                    md1Var2.z();
                    md1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 15:
                u42 u42Var = (u42) this.b;
                if (u42Var.T) {
                    u42Var.O.clear();
                    u42Var.Q.clear();
                    u42Var.R.clear();
                    u42Var.f();
                    return;
                }
                return;
            case 16:
                e72 e72Var = (e72) this.b;
                f72 f72Var = e72Var.Q;
                if (f72Var.K == null || f72Var.L) {
                    return;
                }
                int computeVerticalScrollOffset = f72Var.r.computeVerticalScrollOffset();
                boolean z7 = f72Var.r.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (e72Var.e() - e72Var.r) + e72Var.n;
                float max = Math.max(0.0f, (f72Var.F - Math.max(0, computeVerticalScrollOffset - f72Var.getListTopPadding())) - hm.L(52.0f));
                float max2 = Math.max(0.0f, ((f72Var.r.getMeasuredHeight() - (f72Var.F - computeVerticalScrollOffset)) - f72Var.getListTopPadding()) - hm.L(84.0f));
                float L = hm.L(32.0f);
                float L2 = (max >= L || computeVerticalScrollOffset <= f72Var.getListTopPadding()) ? max2 < L ? hm.L(6.0f) * (1.0f - (max2 / L)) : 0.0f : (-(1.0f - (max / L))) * hm.L(6.0f);
                int i8 = (int) L2;
                if (Math.abs(i8) > 0 && f72Var.r.canScrollVertically(i8) && (L2 <= 0.0f || !z7)) {
                    f72Var.F += L2;
                    f72Var.r.scrollBy(0, i8);
                    e72Var.invalidate();
                }
                e72Var.M = true;
                e72Var.postDelayed(this, 15L);
                return;
            case 17:
                d82 d82Var = (d82) this.b;
                p1 p1Var = d82Var.V0;
                lk8 lk8Var = d82Var.h1;
                if (lk8Var != null) {
                    EditTextBoldCursor editField = lk8Var.getEditField();
                    if (d82Var.I || editField == null || !d82Var.H || d82Var.f1 || hm.D || hm.E || !hm.O1()) {
                        return;
                    }
                    editField.requestFocus();
                    hm.E3(editField);
                    hm.r(p1Var);
                    hm.d3(p1Var, 100L);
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
                ch3 ch3Var = (ch3) this.b;
                ch3Var.o0.onDismiss(ch3Var.w0);
                return;
            case 21:
                hm.r(this);
                io3 io3Var = (io3) this.b;
                if (io3Var.r != 1 || io3Var.s == null) {
                    return;
                }
                Editable text = io3Var.f.a.F0.getText();
                boolean z8 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z9 = io3Var.s.getRightMode() == 2;
                long j4 = io3Var.s0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z9) {
                        if (!z8 || io3Var.V > j4) {
                            io3Var.s.setRightMode(0);
                            io3Var.s0 = uptimeMillis2;
                        }
                    } else if (z8 && uptimeMillis2 - io3Var.V > 1200 && uptimeMillis2 - io3Var.r0 > 1200) {
                        io3Var.s.setRightMode(2);
                        io3Var.s0 = uptimeMillis2;
                    }
                }
                hm.d3(this, 50L);
                return;
            case 22:
                lo3 lo3Var = (lo3) this.b;
                lo3Var.j1 = false;
                if (lo3Var.isAttachedToWindow() && lo3Var.getVisibility() == 0) {
                    lo3Var.invalidate();
                    lo3Var.j1 = true;
                    lo3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 23:
                op3 op3Var = (op3) this.b;
                TextView textView2 = op3Var.a;
                Editable editableText = textView2.getEditableText();
                if (editableText == null) {
                    op3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                mp3[] mp3VarArr = (mp3[]) editableText.getSpans(0, editableText.length(), mp3.class);
                int length = mp3VarArr.length;
                int i9 = 0;
                boolean z10 = false;
                while (true) {
                    int i10 = 33;
                    if (i9 >= length) {
                        boolean z11 = z4;
                        TextView textView3 = textView2;
                        float f14 = 0.5f;
                        lp3[] lp3VarArr2 = (lp3[]) editableText.getSpans(0, editableText.length(), lp3.class);
                        int length2 = lp3VarArr2.length;
                        int i11 = 0;
                        while (i11 < length2) {
                            lp3 lp3Var = lp3VarArr2[i11];
                            int spanStart = editableText.getSpanStart(lp3Var);
                            int spanEnd = editableText.getSpanEnd(lp3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                b = b2;
                                lp3VarArr = lp3VarArr2;
                                i = length2;
                                f2 = f3;
                                editableText.removeSpan(lp3Var);
                            } else if (ow6.w(uptimeMillis3 - lp3Var.a, 750.0f, 1.0f, f3) >= 1.0f) {
                                editableText.removeSpan(lp3Var);
                                b = b2;
                                lp3VarArr = lp3VarArr2;
                                i = length2;
                                f2 = f3;
                            } else {
                                long j5 = lp3Var.b;
                                if (j5 <= 0) {
                                    j5 = lp3Var.a;
                                }
                                if (uptimeMillis3 >= j5 - 16) {
                                    if (!lp3Var.e) {
                                        lp3Var.e = z11;
                                        bo3 bo3Var = op3Var.h;
                                        if (bo3Var != null) {
                                            io3 io3Var2 = bo3Var.b;
                                            float[] fArr3 = io3Var2.E0;
                                            mn mnVar = io3Var2.Z;
                                            if (mnVar == null || mnVar.c < 0.2f || !io3Var2.u(fArr3) || (layout = io3Var2.f.a.F0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                b = b2;
                                                lp3VarArr = lp3VarArr2;
                                                i = length2;
                                                f2 = f3;
                                            } else {
                                                int lineForOffset = layout.getLineForOffset(spanStart);
                                                f2 = f3;
                                                float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                b = b2;
                                                float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                no3 no3Var = io3Var2.x;
                                                float f15 = primaryHorizontal + fArr3[b];
                                                lp3VarArr = lp3VarArr2;
                                                float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr3[b];
                                                float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                int i12 = ((int) (io3Var2.R * 2.5f)) + 2;
                                                Random random = no3Var.t;
                                                int i13 = i12 + (random.nextFloat() < f14 ? (byte) 1 : b);
                                                int i14 = b;
                                                while (i14 < i13) {
                                                    float f16 = max3;
                                                    float max4 = (Math.max(1.0f, f16 - f15) * random.nextFloat()) + f15;
                                                    float A = te4.A(lineBottom, lineTop, um8.e(random, 0.85f, 0.15f), lineTop);
                                                    float L3 = hm.L((random.nextFloat() * 7.0f) + 3.0f);
                                                    double nextFloat = ((random.nextFloat() - f14) * 2.2f) - 1.5707963267948966d;
                                                    no3Var.j(max4, A, ((float) Math.cos(nextFloat)) * L3, ((float) Math.sin(nextFloat)) * L3, um8.e(random, 0.55f, 0.45f), um8.e(random, f14, 0.55f));
                                                    i14++;
                                                    lineTop = lineTop;
                                                    max3 = f16;
                                                    length2 = length2;
                                                    f14 = 0.5f;
                                                }
                                                i = length2;
                                            }
                                            i2 = 33;
                                            editableText.setSpan(lp3Var, spanStart, spanEnd, i2);
                                        }
                                    }
                                    b = b2;
                                    lp3VarArr = lp3VarArr2;
                                    i = length2;
                                    f2 = f3;
                                    i2 = i10;
                                    editableText.setSpan(lp3Var, spanStart, spanEnd, i2);
                                } else {
                                    b = b2;
                                    lp3VarArr = lp3VarArr2;
                                    i = length2;
                                    f2 = f3;
                                }
                                z10 = true;
                            }
                            i11++;
                            f3 = f2;
                            b2 = b;
                            lp3VarArr2 = lp3VarArr;
                            length2 = i;
                            i10 = 33;
                            z11 = true;
                            f14 = 0.5f;
                        }
                        float f17 = f3;
                        for (kp3 kp3Var : (kp3[]) editableText.getSpans(b2, editableText.length(), kp3.class)) {
                            if (kp3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(kp3Var);
                                int spanEnd2 = editableText.getSpanEnd(kp3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = kp3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(kp3Var, spanStart2, spanEnd2, 33);
                                        z10 = true;
                                    }
                                }
                                editableText.removeSpan(kp3Var);
                            }
                        }
                        np3 np3Var = op3Var.j;
                        if (np3Var == null || op3Var.m <= f17 || editableText.getSpanStart(np3Var) < 0) {
                            z2 = false;
                        } else {
                            z2 = false;
                            editableText.setSpan(op3Var.j, 0, editableText.length(), 18);
                            z10 = true;
                        }
                        if (z10) {
                            textView3.postOnAnimation(this);
                            return;
                        } else {
                            op3Var.g = z2;
                            return;
                        }
                    }
                    mp3 mp3Var = mp3VarArr[i9];
                    int spanStart3 = editableText.getSpanStart(mp3Var);
                    int spanEnd3 = editableText.getSpanEnd(mp3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        z3 = z4;
                        textView = textView2;
                        i3 = length;
                    } else {
                        z3 = z4;
                        textView = textView2;
                        i3 = length;
                        if (uptimeMillis3 < (Math.max(0, mp3Var.c - 1) * 22) + mp3Var.a + 320) {
                            editableText.setSpan(mp3Var, spanStart3, spanEnd3, 33);
                            z10 = z3;
                            i9++;
                            z4 = z3;
                            textView2 = textView;
                            length = i3;
                        }
                    }
                    editableText.removeSpan(mp3Var);
                    i9++;
                    z4 = z3;
                    textView2 = textView;
                    length = i3;
                }
                break;
            case 24:
                if (!((cq3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i15 = 0;
                    while (i15 < ((cq3) this.b).a.size()) {
                        bq3 bq3Var = (bq3) ((cq3) this.b).a.get(i15);
                        if (bq3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            bq3Var.recycle();
                            ((cq3) this.b).a.remove(i15);
                            ((cq3) this.b).e--;
                            i15--;
                        }
                        i15++;
                    }
                }
                if (((cq3) this.b).a.isEmpty() && ((cq3) this.b).c.isEmpty()) {
                    ((cq3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.d(this, 30000L);
                    ((cq3) this.b).h = true;
                    return;
                }
            case 25:
                sr3 sr3Var = (sr3) this.b;
                sr3Var.J.clear();
                sr3Var.getNotificationCenter().k(op7.e5, new Object[0]);
                return;
            case 26:
                yn ynVar = (yn) this.b;
                ynVar.a(true);
                ynVar.invalidateSelf();
                return;
            case 27:
                dt3 dt3Var2 = (dt3) this.b;
                dt3Var2.x = null;
                dt3Var2.drawableStateChanged();
                return;
            case 28:
                qv3 qv3Var = (qv3) this.b;
                p1 p1Var2 = qv3Var.Q;
                lv3 lv3Var = qv3Var.a;
                if (qv3Var.E || lv3Var == null || !qv3Var.O || qv3Var.w || hm.D || hm.E || !hm.O1()) {
                    return;
                }
                lv3Var.requestFocus();
                hm.E3(lv3Var);
                hm.r(p1Var2);
                hm.d3(p1Var2, 100L);
                return;
            default:
                bj4 bj4Var = (bj4) ((i8) this.b).d;
                if (!bj4Var.a || ((ArrayList) bj4Var.c).isEmpty() || ((AnimatorSet) bj4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) bj4Var.d).start();
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
