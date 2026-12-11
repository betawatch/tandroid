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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        ic6 ic6Var;
        boolean z;
        boolean z2;
        float f;
        float[] fArr;
        float hypot;
        boolean z3;
        boolean z4;
        nq3[] nq3VarArr;
        int i;
        int i2;
        byte b;
        int i3;
        Layout layout;
        oq3[] oq3VarArr;
        boolean z5;
        int i4;
        byte b2 = 4;
        boolean z6 = true;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                ic6 ic6Var2 = t1Var.x;
                if (ic6Var2 != null) {
                    CharacterStyle characterStyle = ic6Var2.i;
                    final String url = characterStyle instanceof kgc ? ((kgc) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        t1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = t1Var.E;
                    final float f2 = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        ic6Var = null;
                        vy0 h = gp9.h(1, null, t1Var.getContext(), false);
                        h.O = url;
                        h.P = false;
                        CharSequence[] charSequenceArr = {jh6.M0(2131747475, null), jh6.M0(2131751726, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: n1
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i5) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i5 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f2);
                                    return;
                                }
                                if (i5 == 1) {
                                    String str = url;
                                    am.g(str);
                                    if (am.F3()) {
                                        if (str.startsWith("@")) {
                                            ku2.u(null, 2131743239, m41.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            ku2.u(null, 2131749092, m41.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            ku2.u(null, 2131748648, m41.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        h.L = charSequenceArr;
                        h.K = onClickListener;
                        h.G0 = new o1(this, (byte) 0);
                        h.show();
                    } else {
                        ic6Var = null;
                    }
                    t1Var.x = ic6Var;
                    return;
                }
                return;
            case 1:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.b;
                if (actionBarLayout.d == this) {
                    actionBarLayout.d = null;
                    actionBarLayout.f0(false, true, false);
                    return;
                }
                return;
            case 2:
                jb jbVar = (jb) this.b;
                ValueAnimator valueAnimator = jbVar.m;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                jbVar.m.start();
                return;
            case 3:
                gz gzVar = (gz) this.b;
                if (gzVar.O != this || (z = gzVar.N)) {
                    return;
                }
                gzVar.O = null;
                if (!gzVar.T.a) {
                    gzVar.P = true;
                    return;
                }
                if (z) {
                    return;
                }
                gzVar.d.setVisibility(0);
                b32 b32Var = (b32) gzVar;
                b32Var.p1.setTranslationX(0.0f);
                b32Var.d.setTranslationY(b32Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                b32Var.S3 = animatorSet;
                h22 h22Var = b32Var.Q3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(b32Var, h22Var, 0.0f, 400.0f));
                b32Var.S3.setDuration(400L);
                b32Var.S3.setStartDelay(20L);
                h22Var.getClass();
                h22Var.c(b32Var, 0.0f);
                b32Var.S3.start();
                zxa zxaVar = b32Var.R3;
                if (zxaVar != null) {
                    zxaVar.d();
                }
                zxa zxaVar2 = new zxa((Object) b32Var.d, (co4) zxa.p, 0.0f);
                b32Var.R3 = zxaVar2;
                zxaVar2.m.a(b32Var.I0 ? 0.86f : 0.75f);
                b32Var.R3.m.b(350.0f);
                b32Var.R3.h();
                b32Var.E = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                b32Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(b32Var.f, so.d, b32Var.h ? b32Var.n : 0));
                b32Var.y.setDuration(400L);
                b32Var.y.setStartDelay(20L);
                b32Var.y.setInterpolator(b32Var.F);
                po poVar = new po((int[]) null);
                b32Var.T3 = new wo1((Object) b32Var, (Object) poVar, (Object) b32Var.x, (byte) 13);
                b32Var.R3.a(new qx0(b32Var, b2));
                b32Var.y.addListener(new az(b32Var, (byte) 2));
                poVar.d();
                ru7.e().k(101, 512);
                b32Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                b32Var.G();
                b32Var.b.invalidate();
                ofFloat.addUpdateListener(new f12(b32Var, (byte) 1));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(r63.f);
                ofFloat.start();
                return;
            case 4:
                v20 v20Var = (v20) this.b;
                p30 p30Var = v20Var.E;
                if (MediaController.y().v0 != null) {
                    int i5 = p30Var.y2 + 1;
                    p30Var.y2 = i5;
                    if (i5 != 1) {
                        if (i5 != 2) {
                            MediaController.y().l0(true, 13.0f);
                            return;
                        } else {
                            MediaController.y().l0(true, 7.0f);
                            am.g3(this, 2000L);
                            return;
                        }
                    }
                    v20Var.w = true;
                    p30Var.w2 = 1;
                    if (MediaController.y().H()) {
                        p30Var.N0();
                    } else if (p30Var.w2 == 1) {
                        am.r(p30Var.D2);
                        p30Var.A2 = 0L;
                    }
                    MediaController.y().l0(true, 4.0f);
                    am.g3(this, 2000L);
                    return;
                }
                return;
            case 5:
                p30 p30Var2 = (p30) this.b;
                tnc tncVar = MediaController.y().j0;
                long U = tncVar == null ? 0L : tncVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    p30Var2.z2 = System.currentTimeMillis();
                    return;
                }
                float f3 = p30Var2.x2;
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - p30Var2.z2;
                p30Var2.z2 = currentTimeMillis;
                long j2 = currentTimeMillis - p30Var2.A2;
                int i6 = p30Var2.y2;
                float f4 = ((long) ((f3 * r1) + (((i6 == 1 ? 3L : i6 == 2 ? 6L : 12L) * j) - j))) / U;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                p30Var2.x2 = f4;
                ca7 ca7Var = MediaController.y().v0;
                if (ca7Var != null && ca7Var.J3()) {
                    if (!MediaController.y().H()) {
                        MediaController.y().v0.b0 = p30Var2.x2;
                    }
                    p30Var2.R0(ca7Var, false);
                }
                if (p30Var2.w2 == 1 && p30Var2.y2 > 0 && MediaController.y().H()) {
                    if (j2 > 200 || p30Var2.x2 == 0.0f) {
                        p30Var2.A2 = currentTimeMillis;
                        MediaController.y().g0(MediaController.y().v0, f4);
                    }
                    if (p30Var2.y2 <= 0 || p30Var2.x2 <= 0.0f) {
                        return;
                    }
                    am.g3(p30Var2.D2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.P = new vn6();
                usersSelectActivity.Q = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.H = false;
                e80 e80Var = (e80) this.b;
                usersSelectActivity.T = e80Var.a0();
                usersSelectActivity.n = new m0(this, (byte) 25);
                e80Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                od6 od6Var = (od6) this.b;
                eu3 eu3Var = od6Var.c;
                x80 x80Var = od6Var.a;
                if (od6Var.E) {
                    if (od6Var.x) {
                        od6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        x80Var.d = currentAnimationTimeMillis;
                        x80Var.f = -1L;
                        x80Var.e = currentAnimationTimeMillis;
                        x80Var.g = 0.5f;
                    }
                    if ((x80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > x80Var.f + x80Var.h) || !od6Var.e()) {
                        od6Var.E = false;
                        return;
                    }
                    if (od6Var.y) {
                        od6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        eu3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (x80Var.e == 0) {
                        ul4.i("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = x80Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - x80Var.e;
                    x80Var.e = currentAnimationTimeMillis2;
                    od6Var.G.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * x80Var.c));
                    WeakHashMap weakHashMap = qpc.a;
                    eu3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                rg0 rg0Var = (rg0) this.b;
                og0 og0Var = rg0Var.b;
                if (og0Var == null) {
                    og0Var = new og0(rg0Var, b3);
                    rg0Var.b = og0Var;
                }
                int i7 = rg0Var.c + 1;
                rg0Var.c = i7;
                og0Var.b = i7;
                rg0Var.postDelayed(og0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : ol0.w.keySet()) {
                    if (!thread.isAlive()) {
                        ol0.w.remove(thread);
                    }
                }
                if (ol0.w.isEmpty()) {
                    ol0.x = false;
                    return;
                } else {
                    am.g3(((ol0) this.b).p, 5000L);
                    return;
                }
            case 10:
                vy0 vy0Var = (vy0) this.b;
                if (vy0Var.G != this || (z2 = vy0Var.I)) {
                    return;
                }
                vy0Var.G = null;
                r63 r63Var = vy0Var.j0;
                if (z2) {
                    return;
                }
                vy0Var.b.setVisibility(0);
                vy0Var.f0();
                if (vy0Var.J) {
                    vy0Var.c.setLayerType(2, null);
                }
                boolean z7 = vy0Var.T0;
                ViewGroup viewGroup = vy0Var.b;
                if (z7) {
                    viewGroup.setTranslationX(am.M(48.0f));
                    vy0Var.b.setAlpha(0.0f);
                    vy0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(am.n, vy0Var.K())) + am.M(10.0f) + vy0Var.L() + vy0Var.e);
                }
                vy0Var.b0();
                vy0Var.z0 = (byte) 1;
                ValueAnimator valueAnimator2 = vy0Var.A0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(vy0Var.B0, 1.0f);
                vy0Var.A0 = ofFloat2;
                ofFloat2.addUpdateListener(new jy0(vy0Var, (byte) 0));
                vy0Var.y0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(vy0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(vy0Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(vy0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new jy0(vy0Var, (byte) 1));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(vy0Var.Y, so.d, vy0Var.n0 ? vy0Var.o0 : 0));
                arrayList.add(vy0Var.A0);
                vy0Var.z(arrayList, true);
                vy0Var.y0.playTogether(arrayList);
                boolean z8 = vy0Var.T0;
                AnimatorSet animatorSet3 = vy0Var.y0;
                if (z8) {
                    animatorSet3.setDuration(250L);
                    vy0Var.y0.setInterpolator(r63.f);
                } else {
                    animatorSet3.setDuration(vy0Var.i0);
                    vy0Var.y0.setInterpolator(r63Var);
                }
                vy0Var.y0.setStartDelay(vy0Var.y ? 0L : 20L);
                vy0Var.y0.setInterpolator(r63Var);
                vy0Var.K0.d();
                vy0Var.y0.addListener(new oy0(vy0Var, (byte) 0));
                if (vy0Var.J0) {
                    ru7.e().k(101, 512);
                }
                vy0Var.y0.start();
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (am.q2(true)) {
                        if (o21.a) {
                            lf4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (o21.a) {
                        lf4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                wb1 wb1Var = (wb1) this.b;
                CameraView cameraView = wb1Var.d;
                if (cameraView == null || wb1Var.P || cameraView.getCameraSession() == null) {
                    return;
                }
                wb1Var.f.post(new ct0(this, (byte) 19));
                return;
            case 13:
                kc1 kc1Var = (kc1) this.b;
                kc1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                kc1Var.f.performHapticFeedback(0);
                Runnable runnable = kc1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                qd1 qd1Var = (qd1) this.b;
                vd1 vd1Var = qd1Var.f;
                if (vd1Var == null || qd1Var.e == null) {
                    return;
                }
                float[] fArr2 = qd1Var.h;
                float[] fArr3 = qd1Var.g;
                float width = vd1Var.getWidth();
                float height = vd1Var.getHeight();
                float f5 = -3.4028235E38f;
                float f6 = Float.MAX_VALUE;
                int i8 = 0;
                while (i8 < 4) {
                    qd1Var.d(vd1Var, i8 % 2 == 0 ? 0.0f : width, i8 < 2 ? 0.0f : height);
                    f6 = Math.min(f6, fArr3[1]);
                    f5 = Math.max(f5, fArr3[1]);
                    i8++;
                }
                float f7 = width / 2.0f;
                float f8 = height / 2.0f;
                float d = qd1Var.d(vd1Var, f7, f8);
                float f9 = fArr3[1];
                float d2 = qd1Var.d(vd1Var, width, f8) - d;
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
                qd1.g(vd1Var, fArr);
                qd1Var.e.d(d, f9, f6, f, (float) Math.toDegrees(Math.atan2(f10, d2)), hypot, vd1Var.getEditText().getPaint(), vd1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], vd1Var.getEditText().getLayout() != null ? vd1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = vd1Var.getParent();
                ld1 ld1Var = qd1Var.e;
                if (parent == null) {
                    ld1Var.e(null, null);
                } else {
                    ld1Var.e(vd1Var.x(-1), vd1Var.x(1));
                }
                qd1Var.e.postOnAnimation(this);
                return;
            case 15:
                vd1 vd1Var2 = (vd1) this.b;
                if (vd1Var2.isAttachedToWindow()) {
                    vd1Var2.z();
                    vd1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                b32 b32Var2 = (b32) this.b;
                if (b32Var2.C4 == this) {
                    b32Var2.C4 = null;
                    b32Var2.P0();
                    return;
                }
                return;
            case 17:
                g52 g52Var = (g52) this.b;
                if (g52Var.T) {
                    g52Var.O.clear();
                    g52Var.Q.clear();
                    g52Var.R.clear();
                    g52Var.f();
                    return;
                }
                return;
            case 18:
                u72 u72Var = (u72) this.b;
                v72 v72Var = u72Var.Q;
                if (v72Var.V == null || v72Var.W) {
                    return;
                }
                int computeVerticalScrollOffset = v72Var.K.computeVerticalScrollOffset();
                boolean z9 = v72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (u72Var.e() - u72Var.r) + u72Var.n;
                float max = Math.max(0.0f, (v72Var.Q - Math.max(0, computeVerticalScrollOffset - v72Var.getListTopPadding())) - am.M(52.0f));
                float max2 = Math.max(0.0f, ((v72Var.K.getMeasuredHeight() - (v72Var.Q - computeVerticalScrollOffset)) - v72Var.getListTopPadding()) - am.M(84.0f));
                float M = am.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= v72Var.getListTopPadding()) ? max2 < M ? am.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * am.M(6.0f);
                int i9 = (int) M2;
                if (Math.abs(i9) > 0 && v72Var.K.canScrollVertically(i9) && (M2 <= 0.0f || !z9)) {
                    v72Var.Q += M2;
                    v72Var.K.scrollBy(0, i9);
                    u72Var.invalidate();
                }
                u72Var.M = true;
                u72Var.postDelayed(this, 15L);
                return;
            case 19:
                v82 v82Var = (v82) this.b;
                p1 p1Var = v82Var.g1;
                b32 b32Var3 = v82Var.d;
                qp8 qp8Var = v82Var.s1;
                if (qp8Var != null) {
                    EditTextBoldCursor editField = qp8Var.getEditField();
                    if (v82Var.T || editField == null || !v82Var.S || v82Var.q1 || am.D || am.E || !b32Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    b32Var3.w(editField);
                    am.r(p1Var);
                    am.g3(p1Var, 100L);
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
                contactsActivity.g0 = false;
                return;
            case 22:
                ci3 ci3Var = (ci3) this.b;
                ci3Var.o0.onDismiss(ci3Var.w0);
                return;
            case 23:
                am.r(this);
                kp3 kp3Var = (kp3) this.b;
                if (kp3Var.r != 1 || kp3Var.s == null) {
                    return;
                }
                Editable text = kp3Var.f.a.F0.getText();
                boolean z10 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = kp3Var.s.getRightMode() == 2;
                long j4 = kp3Var.s0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z11) {
                        if (!z10 || kp3Var.V > j4) {
                            kp3Var.s.setRightMode(0);
                            kp3Var.s0 = uptimeMillis2;
                        }
                    } else if (z10 && uptimeMillis2 - kp3Var.V > 1200 && uptimeMillis2 - kp3Var.r0 > 1200) {
                        kp3Var.s.setRightMode(2);
                        kp3Var.s0 = uptimeMillis2;
                    }
                }
                am.g3(this, 50L);
                return;
            case 24:
                np3 np3Var = (np3) this.b;
                np3Var.j1 = false;
                if (np3Var.isAttachedToWindow() && np3Var.getVisibility() == 0) {
                    np3Var.invalidate();
                    np3Var.j1 = true;
                    np3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                qq3 qq3Var = (qq3) this.b;
                TextView textView = qq3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    qq3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                oq3[] oq3VarArr2 = (oq3[]) editableText.getSpans(0, editableText.length(), oq3.class);
                int length = oq3VarArr2.length;
                int i10 = 0;
                boolean z12 = false;
                while (true) {
                    int i11 = 33;
                    if (i10 >= length) {
                        boolean z13 = z6;
                        float f11 = 0.5f;
                        nq3[] nq3VarArr2 = (nq3[]) editableText.getSpans(0, editableText.length(), nq3.class);
                        int length2 = nq3VarArr2.length;
                        int i12 = 0;
                        while (i12 < length2) {
                            nq3 nq3Var = nq3VarArr2[i12];
                            int spanStart = editableText.getSpanStart(nq3Var);
                            int spanEnd = editableText.getSpanEnd(nq3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                nq3VarArr = nq3VarArr2;
                                i = length2;
                                i2 = i12;
                                b = b3;
                                editableText.removeSpan(nq3Var);
                            } else {
                                b = b3;
                                if (xz6.w(uptimeMillis3 - nq3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(nq3Var);
                                    nq3VarArr = nq3VarArr2;
                                    i = length2;
                                    i2 = i12;
                                } else {
                                    long j5 = nq3Var.b;
                                    if (j5 <= 0) {
                                        j5 = nq3Var.a;
                                    }
                                    if (uptimeMillis3 >= j5 - 16) {
                                        if (!nq3Var.e) {
                                            nq3Var.e = z13;
                                            dp3 dp3Var = qq3Var.h;
                                            if (dp3Var != null) {
                                                kp3 kp3Var2 = dp3Var.b;
                                                float[] fArr4 = kp3Var2.E0;
                                                fn fnVar = kp3Var2.Z;
                                                if (fnVar == null || fnVar.c < 0.2f || !kp3Var2.u(fArr4) || (layout = kp3Var2.f.a.F0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                    nq3VarArr = nq3VarArr2;
                                                    i = length2;
                                                } else {
                                                    int lineForOffset = layout.getLineForOffset(spanStart);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                    float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                    nq3VarArr = nq3VarArr2;
                                                    op3 op3Var = kp3Var2.x;
                                                    float f12 = primaryHorizontal + fArr4[b];
                                                    i = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr4[b];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i13 = ((int) (kp3Var2.R * 2.5f)) + 2;
                                                    Random random = op3Var.t;
                                                    int i14 = i13 + (random.nextFloat() < f11 ? (byte) 1 : b);
                                                    int i15 = b;
                                                    while (i15 < i14) {
                                                        op3 op3Var2 = op3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f12) * random.nextFloat()) + f12;
                                                        float A = ah4.A(lineBottom, lineTop, zr8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M3 = am.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f13 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f11) * 2.2f) - 1.5707963267948966d;
                                                        op3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, zr8.e(random, 0.55f, 0.45f), zr8.e(random, f11, 0.55f));
                                                        i15++;
                                                        lineTop = f13;
                                                        op3Var = op3Var2;
                                                        i12 = i12;
                                                        f11 = 0.5f;
                                                    }
                                                }
                                                i2 = i12;
                                                i3 = 33;
                                                editableText.setSpan(nq3Var, spanStart, spanEnd, i3);
                                            }
                                        }
                                        nq3VarArr = nq3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                        i3 = i11;
                                        editableText.setSpan(nq3Var, spanStart, spanEnd, i3);
                                    } else {
                                        nq3VarArr = nq3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                    }
                                    z12 = true;
                                }
                            }
                            i12 = i2 + 1;
                            b3 = b;
                            nq3VarArr2 = nq3VarArr;
                            length2 = i;
                            i11 = 33;
                            f11 = 0.5f;
                            z13 = true;
                        }
                        for (mq3 mq3Var : (mq3[]) editableText.getSpans(b3, editableText.length(), mq3.class)) {
                            if (mq3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(mq3Var);
                                int spanEnd2 = editableText.getSpanEnd(mq3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = mq3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(mq3Var, spanStart2, spanEnd2, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(mq3Var);
                            }
                        }
                        pq3 pq3Var = qq3Var.j;
                        if (pq3Var == null || qq3Var.m <= 0.0f || editableText.getSpanStart(pq3Var) < 0) {
                            z3 = false;
                            z4 = z12;
                        } else {
                            z3 = false;
                            editableText.setSpan(qq3Var.j, 0, editableText.length(), 18);
                            z4 = true;
                        }
                        if (z4) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            qq3Var.g = z3;
                            return;
                        }
                    }
                    oq3 oq3Var = oq3VarArr2[i10];
                    int spanStart3 = editableText.getSpanStart(oq3Var);
                    int spanEnd3 = editableText.getSpanEnd(oq3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        oq3VarArr = oq3VarArr2;
                        z5 = z6;
                        i4 = length;
                    } else {
                        z5 = z6;
                        i4 = length;
                        oq3VarArr = oq3VarArr2;
                        if (uptimeMillis3 < (Math.max(0, oq3Var.c - 1) * 22) + oq3Var.a + 320) {
                            editableText.setSpan(oq3Var, spanStart3, spanEnd3, 33);
                            z12 = z5;
                            i10++;
                            length = i4;
                            oq3VarArr2 = oq3VarArr;
                            z6 = z5;
                        }
                    }
                    editableText.removeSpan(oq3Var);
                    i10++;
                    length = i4;
                    oq3VarArr2 = oq3VarArr;
                    z6 = z5;
                }
                break;
            case 26:
                if (!((er3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((er3) this.b).a.size()) {
                        dr3 dr3Var = (dr3) ((er3) this.b).a.get(i16);
                        if (dr3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            dr3Var.recycle();
                            ((er3) this.b).a.remove(i16);
                            ((er3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((er3) this.b).a.isEmpty() && ((er3) this.b).c.isEmpty()) {
                    ((er3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((er3) this.b).h = true;
                    return;
                }
            case 27:
                us3 us3Var = (us3) this.b;
                us3Var.J.clear();
                us3Var.getNotificationCenter().k(ru7.g5, new Object[0]);
                return;
            case 28:
                wn wnVar = (wn) this.b;
                wnVar.a(true);
                wnVar.invalidateSelf();
                return;
            default:
                eu3 eu3Var2 = (eu3) this.b;
                eu3Var2.x = null;
                eu3Var2.drawableStateChanged();
                return;
        }
    }
}
