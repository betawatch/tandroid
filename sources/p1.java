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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        boolean z4;
        kp3[] kp3VarArr;
        int i;
        int i2;
        float f;
        int i3;
        Layout layout;
        boolean z5;
        byte b = 4;
        float f2 = 0.0f;
        boolean z6 = true;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                u96 u96Var = t1Var.x;
                if (u96Var != null) {
                    CharacterStyle characterStyle = u96Var.i;
                    final String url = characterStyle instanceof ldc ? ((ldc) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        t1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = t1Var.E;
                    final float f3 = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        yx0 h = nm9.h(1, null, t1Var.getContext(), false);
                        h.O = url;
                        h.P = false;
                        CharSequence[] charSequenceArr = {ue6.M0(2131747531, null), ue6.M0(2131751724, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: n1
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i4) {
                                t1 t1Var2 = (t1) p1.this.b;
                                e eVar = t1Var2.I;
                                if (i4 == 0) {
                                    t1Var2.d(clickableSpan, staticLayout, f3);
                                    return;
                                }
                                if (i4 == 1) {
                                    String str = url;
                                    gl.g(str);
                                    if (gl.D3()) {
                                        if (str.startsWith("@")) {
                                            et2.u(null, 2131743307, p31.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            et2.u(null, 2131749108, p31.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            et2.u(null, 2131748664, p31.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        h.L = charSequenceArr;
                        h.K = onClickListener;
                        h.G0 = new o1(this, (byte) 0);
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
                jy jyVar = (jy) this.b;
                if (jyVar.O != this || (z = jyVar.N)) {
                    return;
                }
                jyVar.O = null;
                if (!jyVar.T.a) {
                    jyVar.P = true;
                    return;
                }
                if (z) {
                    return;
                }
                jyVar.d.setVisibility(0);
                j22 j22Var = (j22) jyVar;
                j22Var.p1.setTranslationX(0.0f);
                j22Var.d.setTranslationY(j22Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                j22Var.S3 = animatorSet;
                p12 p12Var = j22Var.Q3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(j22Var, p12Var, 0.0f, 400.0f));
                j22Var.S3.setDuration(400L);
                j22Var.S3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                p12Var.getClass();
                p12Var.a(j22Var, valueOf);
                j22Var.S3.start();
                uua uuaVar = j22Var.R3;
                if (uuaVar != null) {
                    uuaVar.d();
                }
                uua uuaVar2 = new uua((Object) j22Var.d, (tm4) uua.p, 0.0f);
                j22Var.R3 = uuaVar2;
                uuaVar2.m.a(j22Var.I0 ? 0.86f : 0.75f);
                j22Var.R3.m.b(350.0f);
                j22Var.R3.h();
                j22Var.E = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                j22Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(j22Var.f, rn.d, j22Var.h ? j22Var.n : 0));
                j22Var.y.setDuration(400L);
                j22Var.y.setStartDelay(20L);
                j22Var.y.setInterpolator(j22Var.F);
                on onVar = new on((int[]) null);
                j22Var.T3 = new co1(j22Var, onVar, j22Var.x, (byte) 14);
                j22Var.R3.a(new tw0(j22Var, b));
                j22Var.y.addListener(new dy(j22Var, (byte) 2));
                onVar.d();
                or7.e().k(99, 512);
                j22Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                j22Var.H();
                j22Var.b.invalidate();
                ofFloat.addUpdateListener(new m02(j22Var, (byte) 1));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(q53.f);
                ofFloat.start();
                return;
            case 4:
                y10 y10Var = (y10) this.b;
                s20 s20Var = y10Var.E;
                if (MediaController.z().v0 != null) {
                    int i4 = s20Var.y2 + 1;
                    s20Var.y2 = i4;
                    if (i4 != 1) {
                        if (i4 != 2) {
                            MediaController.z().o0(true, 13.0f);
                            return;
                        } else {
                            MediaController.z().o0(true, 7.0f);
                            gl.e3(this, 2000L);
                            return;
                        }
                    }
                    y10Var.w = true;
                    s20Var.w2 = 1;
                    if (MediaController.z().G()) {
                        s20Var.N0();
                    } else if (s20Var.w2 == 1) {
                        gl.r(s20Var.D2);
                        s20Var.A2 = 0L;
                    }
                    MediaController.z().o0(true, 4.0f);
                    gl.e3(this, 2000L);
                    return;
                }
                return;
            case 5:
                s20 s20Var2 = (s20) this.b;
                rkc rkcVar = MediaController.z().j0;
                long U = rkcVar == null ? 0L : rkcVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    s20Var2.z2 = System.currentTimeMillis();
                    return;
                }
                float f4 = s20Var2.x2;
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - s20Var2.z2;
                s20Var2.z2 = currentTimeMillis;
                long j2 = currentTimeMillis - s20Var2.A2;
                int i5 = s20Var2.y2;
                float f5 = ((long) ((f4 * r1) + (((i5 == 1 ? 3L : i5 == 2 ? 6L : 12L) * j) - j))) / U;
                if (f5 < 0.0f) {
                    f5 = 0.0f;
                }
                s20Var2.x2 = f5;
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null && z77Var.I3()) {
                    if (!MediaController.z().G()) {
                        MediaController.z().v0.b0 = s20Var2.x2;
                    }
                    s20Var2.R0(z77Var, false);
                }
                if (s20Var2.w2 == 1 && s20Var2.y2 > 0 && MediaController.z().G()) {
                    if (j2 > 200 || s20Var2.x2 == 0.0f) {
                        s20Var2.A2 = currentTimeMillis;
                        MediaController.z().k0(MediaController.z().v0, f5);
                    }
                    if (s20Var2.y2 <= 0 || s20Var2.x2 <= 0.0f) {
                        return;
                    }
                    gl.e3(s20Var2.D2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.P = new fl6();
                usersSelectActivity.Q = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.H = false;
                g70 g70Var = (g70) this.b;
                usersSelectActivity.T = g70Var.Z();
                usersSelectActivity.n = new m0(this, (byte) 25);
                g70Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                ab6 ab6Var = (ab6) this.b;
                ct3 ct3Var = ab6Var.c;
                z70 z70Var = ab6Var.a;
                if (ab6Var.E) {
                    if (ab6Var.x) {
                        ab6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        z70Var.d = currentAnimationTimeMillis;
                        z70Var.f = -1L;
                        z70Var.e = currentAnimationTimeMillis;
                        z70Var.g = 0.5f;
                    }
                    if ((z70Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > z70Var.f + z70Var.h) || !ab6Var.e()) {
                        ab6Var.E = false;
                        return;
                    }
                    if (ab6Var.y) {
                        ab6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        ct3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (z70Var.e == 0) {
                        kk4.i("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = z70Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - z70Var.e;
                    z70Var.e = currentAnimationTimeMillis2;
                    ab6Var.G.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * z70Var.c));
                    WeakHashMap weakHashMap = pmc.a;
                    ct3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                tf0 tf0Var = (tf0) this.b;
                qf0 qf0Var = tf0Var.b;
                if (qf0Var == null) {
                    qf0Var = new qf0(tf0Var, b2);
                    tf0Var.b = qf0Var;
                }
                int i6 = tf0Var.c + 1;
                tf0Var.c = i6;
                qf0Var.b = i6;
                tf0Var.postDelayed(qf0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : pk0.w.keySet()) {
                    if (!thread.isAlive()) {
                        pk0.w.remove(thread);
                    }
                }
                if (pk0.w.isEmpty()) {
                    pk0.x = false;
                    return;
                } else {
                    gl.e3(((pk0) this.b).p, 5000L);
                    return;
                }
            case 10:
                yx0 yx0Var = (yx0) this.b;
                if (yx0Var.G != this || (z2 = yx0Var.I)) {
                    return;
                }
                yx0Var.G = null;
                q53 q53Var = yx0Var.j0;
                if (z2) {
                    return;
                }
                yx0Var.b.setVisibility(0);
                yx0Var.f0();
                if (yx0Var.J) {
                    yx0Var.c.setLayerType(2, null);
                }
                boolean z7 = yx0Var.T0;
                ViewGroup viewGroup = yx0Var.b;
                if (z7) {
                    viewGroup.setTranslationX(gl.M(48.0f));
                    yx0Var.b.setAlpha(0.0f);
                    yx0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(gl.n, yx0Var.K())) + gl.M(10.0f) + yx0Var.L() + yx0Var.e);
                }
                yx0Var.b0();
                yx0Var.z0 = (byte) 1;
                ValueAnimator valueAnimator2 = yx0Var.A0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(yx0Var.B0, 1.0f);
                yx0Var.A0 = ofFloat2;
                ofFloat2.addUpdateListener(new mx0(yx0Var, (byte) 0));
                yx0Var.y0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(yx0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(yx0Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(yx0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new mx0(yx0Var, (byte) 1));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(yx0Var.Y, rn.d, yx0Var.n0 ? yx0Var.o0 : 0));
                arrayList.add(yx0Var.A0);
                yx0Var.z(arrayList, true);
                yx0Var.y0.playTogether(arrayList);
                boolean z8 = yx0Var.T0;
                AnimatorSet animatorSet3 = yx0Var.y0;
                if (z8) {
                    animatorSet3.setDuration(250L);
                    yx0Var.y0.setInterpolator(q53.f);
                } else {
                    animatorSet3.setDuration(yx0Var.i0);
                    yx0Var.y0.setInterpolator(q53Var);
                }
                yx0Var.y0.setStartDelay(yx0Var.y ? 0L : 20L);
                yx0Var.y0.setInterpolator(q53Var);
                yx0Var.K0.d();
                yx0Var.y0.addListener(new rx0(yx0Var, (byte) 0));
                if (yx0Var.J0) {
                    or7.e().k(99, 512);
                }
                yx0Var.y0.start();
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (gl.o2(true)) {
                        if (r11.a) {
                            zd4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (r11.a) {
                        zd4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                za1 za1Var = (za1) this.b;
                CameraView cameraView = za1Var.d;
                if (cameraView == null || za1Var.P || cameraView.getCameraSession() == null) {
                    return;
                }
                za1Var.f.post(new gs0(this, (byte) 18));
                return;
            case 13:
                nb1 nb1Var = (nb1) this.b;
                nb1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                nb1Var.f.performHapticFeedback(0);
                Runnable runnable = nb1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                tc1 tc1Var = (tc1) this.b;
                yc1 yc1Var = tc1Var.f;
                if (yc1Var == null || tc1Var.e == null) {
                    return;
                }
                float[] fArr = tc1Var.h;
                float[] fArr2 = tc1Var.g;
                float width = yc1Var.getWidth();
                float height = yc1Var.getHeight();
                float f6 = Float.MAX_VALUE;
                float f7 = -3.4028235E38f;
                int i7 = 0;
                while (i7 < 4) {
                    tc1Var.d(yc1Var, i7 % 2 == 0 ? 0.0f : width, i7 < 2 ? 0.0f : height);
                    f6 = Math.min(f6, fArr2[1]);
                    f7 = Math.max(f7, fArr2[1]);
                    i7++;
                }
                float f8 = width / 2.0f;
                float f9 = height / 2.0f;
                float d = tc1Var.d(yc1Var, f8, f9);
                float f10 = fArr2[1];
                float d2 = tc1Var.d(yc1Var, width, f9) - d;
                float f11 = fArr2[1] - f10;
                float hypot = width <= 0.0f ? 1.0f : ((float) Math.hypot(d2, f11)) / f8;
                tc1.g(yc1Var, fArr);
                tc1Var.e.d(d, f10, f6, f7, (float) Math.toDegrees(Math.atan2(f11, d2)), hypot, yc1Var.getEditText().getPaint(), yc1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], yc1Var.getEditText().getLayout() != null ? yc1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = yc1Var.getParent();
                oc1 oc1Var = tc1Var.e;
                if (parent == null) {
                    oc1Var.e(null, null);
                } else {
                    oc1Var.e(yc1Var.x(-1), yc1Var.x(1));
                }
                tc1Var.e.postOnAnimation(this);
                return;
            case 15:
                yc1 yc1Var2 = (yc1) this.b;
                if (yc1Var2.isAttachedToWindow()) {
                    yc1Var2.z();
                    yc1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                j22 j22Var2 = (j22) this.b;
                if (j22Var2.C4 == this) {
                    j22Var2.C4 = null;
                    j22Var2.P0();
                    return;
                }
                return;
            case 17:
                o42 o42Var = (o42) this.b;
                if (o42Var.T) {
                    o42Var.O.clear();
                    o42Var.Q.clear();
                    o42Var.R.clear();
                    o42Var.f();
                    return;
                }
                return;
            case 18:
                b72 b72Var = (b72) this.b;
                c72 c72Var = b72Var.Q;
                if (c72Var.V == null || c72Var.W) {
                    return;
                }
                int computeVerticalScrollOffset = c72Var.K.computeVerticalScrollOffset();
                boolean z9 = c72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (b72Var.e() - b72Var.r) + b72Var.n;
                float max = Math.max(0.0f, (c72Var.Q - Math.max(0, computeVerticalScrollOffset - c72Var.getListTopPadding())) - gl.M(52.0f));
                float max2 = Math.max(0.0f, ((c72Var.K.getMeasuredHeight() - (c72Var.Q - computeVerticalScrollOffset)) - c72Var.getListTopPadding()) - gl.M(84.0f));
                float M = gl.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= c72Var.getListTopPadding()) ? max2 < M ? gl.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * gl.M(6.0f);
                int i8 = (int) M2;
                if (Math.abs(i8) > 0 && c72Var.K.canScrollVertically(i8) && (M2 <= 0.0f || !z9)) {
                    c72Var.Q += M2;
                    c72Var.K.scrollBy(0, i8);
                    b72Var.invalidate();
                }
                b72Var.M = true;
                b72Var.postDelayed(this, 15L);
                return;
            case 19:
                b82 b82Var = (b82) this.b;
                p1 p1Var = b82Var.g1;
                j22 j22Var3 = b82Var.d;
                pm8 pm8Var = b82Var.s1;
                if (pm8Var != null) {
                    EditTextBoldCursor editField = pm8Var.getEditField();
                    if (b82Var.T || editField == null || !b82Var.S || b82Var.q1 || gl.D || gl.E || !j22Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    j22Var3.w(editField);
                    gl.r(p1Var);
                    gl.e3(p1Var, 100L);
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
                yg3 yg3Var = (yg3) this.b;
                yg3Var.o0.onDismiss(yg3Var.w0);
                return;
            case 23:
                gl.r(this);
                ho3 ho3Var = (ho3) this.b;
                if (ho3Var.r != 1 || ho3Var.s == null) {
                    return;
                }
                Editable text = ho3Var.f.a.F0.getText();
                boolean z10 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = ho3Var.s.getRightMode() == 2;
                long j4 = ho3Var.s0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z11) {
                        if (!z10 || ho3Var.V > j4) {
                            ho3Var.s.setRightMode(0);
                            ho3Var.s0 = uptimeMillis2;
                        }
                    } else if (z10 && uptimeMillis2 - ho3Var.V > 1200 && uptimeMillis2 - ho3Var.r0 > 1200) {
                        ho3Var.s.setRightMode(2);
                        ho3Var.s0 = uptimeMillis2;
                    }
                }
                gl.e3(this, 50L);
                return;
            case 24:
                ko3 ko3Var = (ko3) this.b;
                ko3Var.j1 = false;
                if (ko3Var.isAttachedToWindow() && ko3Var.getVisibility() == 0) {
                    ko3Var.invalidate();
                    ko3Var.j1 = true;
                    ko3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                np3 np3Var = (np3) this.b;
                TextView textView = np3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    np3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                lp3[] lp3VarArr = (lp3[]) editableText.getSpans(0, editableText.length(), lp3.class);
                int length = lp3VarArr.length;
                int i9 = 0;
                boolean z12 = false;
                while (true) {
                    int i10 = 33;
                    if (i9 >= length) {
                        boolean z13 = z6;
                        float f12 = 0.5f;
                        kp3[] kp3VarArr2 = (kp3[]) editableText.getSpans(0, editableText.length(), kp3.class);
                        int length2 = kp3VarArr2.length;
                        int i11 = 0;
                        while (i11 < length2) {
                            kp3 kp3Var = kp3VarArr2[i11];
                            int spanStart = editableText.getSpanStart(kp3Var);
                            int spanEnd = editableText.getSpanEnd(kp3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                kp3VarArr = kp3VarArr2;
                                i = length2;
                                i2 = i11;
                                f = f2;
                                editableText.removeSpan(kp3Var);
                            } else if (rw6.x(uptimeMillis3 - kp3Var.a, 750.0f, 1.0f, f2) >= 1.0f) {
                                editableText.removeSpan(kp3Var);
                                kp3VarArr = kp3VarArr2;
                                i = length2;
                                i2 = i11;
                                f = f2;
                            } else {
                                long j5 = kp3Var.b;
                                if (j5 <= 0) {
                                    j5 = kp3Var.a;
                                }
                                if (uptimeMillis3 >= j5 - 16) {
                                    if (!kp3Var.e) {
                                        kp3Var.e = z13;
                                        zn3 zn3Var = np3Var.h;
                                        if (zn3Var != null) {
                                            ho3 ho3Var2 = zn3Var.b;
                                            float[] fArr3 = ho3Var2.E0;
                                            lm lmVar = ho3Var2.Z;
                                            if (lmVar == null || lmVar.c < 0.2f || !ho3Var2.u(fArr3) || (layout = ho3Var2.f.a.F0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                kp3VarArr = kp3VarArr2;
                                                i = length2;
                                                i2 = i11;
                                                f = f2;
                                            } else {
                                                int lineForOffset = layout.getLineForOffset(spanStart);
                                                f = f2;
                                                float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                kp3VarArr = kp3VarArr2;
                                                mo3 mo3Var = ho3Var2.x;
                                                float f13 = primaryHorizontal + fArr3[0];
                                                i = length2;
                                                float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr3[0];
                                                float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                int i12 = ((int) (ho3Var2.R * 2.5f)) + 2;
                                                Random random = mo3Var.t;
                                                int i13 = i12 + (random.nextFloat() < f12 ? 1 : 0);
                                                int i14 = 0;
                                                while (i14 < i13) {
                                                    mo3 mo3Var2 = mo3Var;
                                                    float max4 = (Math.max(1.0f, max3 - f13) * random.nextFloat()) + f13;
                                                    float A = nf4.A(lineBottom, lineTop, zo8.e(random, 0.85f, 0.15f), lineTop);
                                                    float M3 = gl.M((random.nextFloat() * 7.0f) + 3.0f);
                                                    double nextFloat = ((random.nextFloat() - f12) * 2.2f) - 1.5707963267948966d;
                                                    mo3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, zo8.e(random, 0.55f, 0.45f), zo8.e(random, f12, 0.55f));
                                                    i14++;
                                                    lineTop = lineTop;
                                                    mo3Var = mo3Var2;
                                                    i11 = i11;
                                                    f12 = 0.5f;
                                                }
                                                i2 = i11;
                                            }
                                            i3 = 33;
                                            editableText.setSpan(kp3Var, spanStart, spanEnd, i3);
                                        }
                                    }
                                    kp3VarArr = kp3VarArr2;
                                    i = length2;
                                    i2 = i11;
                                    f = f2;
                                    i3 = i10;
                                    editableText.setSpan(kp3Var, spanStart, spanEnd, i3);
                                } else {
                                    kp3VarArr = kp3VarArr2;
                                    i = length2;
                                    i2 = i11;
                                    f = f2;
                                }
                                z12 = true;
                            }
                            i11 = i2 + 1;
                            kp3VarArr2 = kp3VarArr;
                            length2 = i;
                            f2 = f;
                            i10 = 33;
                            z13 = true;
                            f12 = 0.5f;
                        }
                        float f14 = f2;
                        for (jp3 jp3Var : (jp3[]) editableText.getSpans(0, editableText.length(), jp3.class)) {
                            if (jp3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(jp3Var);
                                int spanEnd2 = editableText.getSpanEnd(jp3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = jp3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(jp3Var, spanStart2, spanEnd2, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(jp3Var);
                            }
                        }
                        mp3 mp3Var = np3Var.j;
                        if (mp3Var == null || np3Var.m <= f14 || editableText.getSpanStart(mp3Var) < 0) {
                            z3 = false;
                            z4 = z12;
                        } else {
                            z3 = false;
                            editableText.setSpan(np3Var.j, 0, editableText.length(), 18);
                            z4 = true;
                        }
                        if (z4) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            np3Var.g = z3;
                            return;
                        }
                    }
                    lp3 lp3Var = lp3VarArr[i9];
                    int spanStart3 = editableText.getSpanStart(lp3Var);
                    int spanEnd3 = editableText.getSpanEnd(lp3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        z5 = z6;
                    } else {
                        z5 = z6;
                        if (uptimeMillis3 < (Math.max((int) b2, lp3Var.c - 1) * 22) + lp3Var.a + 320) {
                            editableText.setSpan(lp3Var, spanStart3, spanEnd3, 33);
                            z12 = z5;
                            i9++;
                            z6 = z5;
                            b2 = 0;
                        }
                    }
                    editableText.removeSpan(lp3Var);
                    i9++;
                    z6 = z5;
                    b2 = 0;
                }
                break;
            case 26:
                if (!((bq3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i15 = 0;
                    while (i15 < ((bq3) this.b).a.size()) {
                        aq3 aq3Var = (aq3) ((bq3) this.b).a.get(i15);
                        if (aq3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            aq3Var.recycle();
                            ((bq3) this.b).a.remove(i15);
                            ((bq3) this.b).e--;
                            i15--;
                        }
                        i15++;
                    }
                }
                if (((bq3) this.b).a.isEmpty() && ((bq3) this.b).c.isEmpty()) {
                    ((bq3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.d(this, 30000L);
                    ((bq3) this.b).h = true;
                    return;
                }
            case 27:
                sr3 sr3Var = (sr3) this.b;
                sr3Var.J.clear();
                sr3Var.getNotificationCenter().k(or7.e5, new Object[0]);
                return;
            case 28:
                xm xmVar = (xm) this.b;
                xmVar.a(true);
                xmVar.invalidateSelf();
                return;
            default:
                ct3 ct3Var2 = (ct3) this.b;
                ct3Var2.x = null;
                ct3Var2.drawableStateChanged();
                return;
        }
    }
}
