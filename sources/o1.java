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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
        qj6 qj6Var;
        boolean z;
        boolean z2;
        float f;
        float[] fArr;
        float hypot;
        boolean z3;
        boolean z4;
        tu3[] tu3VarArr;
        int i;
        int i2;
        byte b;
        int i3;
        Layout layout;
        uu3[] uu3VarArr;
        boolean z5;
        int i4;
        byte b2 = 4;
        boolean z6 = true;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.b;
                qj6 qj6Var2 = s1Var.x;
                if (qj6Var2 != null) {
                    CharacterStyle characterStyle = qj6Var2.i;
                    final String url = characterStyle instanceof pce ? ((pce) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        s1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = s1Var.H;
                    final float f2 = s1Var.y;
                    if (s1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) s1Var.x.i;
                        qj6Var = null;
                        d01 h = de9.h(1, null, s1Var.getContext(), false);
                        h.R = url;
                        h.S = false;
                        CharSequence[] charSequenceArr = {qo6.M0(2131747382, null), qo6.M0(2131751690, null)};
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
                                    an.g(str);
                                    if (an.H3()) {
                                        if (str.startsWith("@")) {
                                            sw2.v(null, 2131743114, x51.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            sw2.v(null, 2131749004, x51.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            sw2.v(null, 2131748560, x51.b0(eVar), R.raw.copy, 36);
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
                        qj6Var = null;
                    }
                    s1Var.x = qj6Var;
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
                m00 m00Var = (m00) this.b;
                if (m00Var.R != this || (z = m00Var.Q)) {
                    return;
                }
                m00Var.R = null;
                if (!m00Var.W.a) {
                    m00Var.S = true;
                    return;
                }
                if (z) {
                    return;
                }
                m00Var.d.setVisibility(0);
                t42 t42Var = (t42) m00Var;
                t42Var.s1.setTranslationX(0.0f);
                t42Var.d.setTranslationY(t42Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                t42Var.V3 = animatorSet;
                z32 z32Var = t42Var.T3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(t42Var, z32Var, 0.0f, 400.0f));
                t42Var.V3.setDuration(400L);
                t42Var.V3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                z32Var.getClass();
                z32Var.a(t42Var, valueOf);
                t42Var.V3.start();
                z8b z8bVar = t42Var.U3;
                if (z8bVar != null) {
                    z8bVar.d();
                }
                z8b z8bVar2 = new z8b((Object) t42Var.d, (kt4) z8b.p, 0.0f);
                t42Var.U3 = z8bVar2;
                z8bVar2.m.a(t42Var.L0 ? 0.86f : 0.75f);
                t42Var.U3.m.b(350.0f);
                t42Var.U3.h();
                t42Var.H = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                t42Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(t42Var.f, sp.d, t42Var.h ? t42Var.n : 0));
                t42Var.y.setDuration(400L);
                t42Var.y.setStartDelay(20L);
                t42Var.y.setInterpolator(t42Var.I);
                pp ppVar = new pp((int[]) null);
                t42Var.W3 = new dr1(t42Var, ppVar, t42Var.x, (byte) 11);
                t42Var.U3.a(new yy0(t42Var, b2));
                t42Var.y.addListener(new g00(t42Var, (byte) 2));
                ppVar.d();
                e38.e().k(101, 512);
                t42Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                t42Var.F();
                t42Var.b.invalidate();
                ofFloat.addUpdateListener(new x22(t42Var, (byte) 1));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(d93.f);
                ofFloat.start();
                return;
            case 4:
                e40 e40Var = (e40) this.b;
                y40 y40Var = e40Var.H;
                if (MediaController.x().y0 != null) {
                    int i5 = y40Var.B2 + 1;
                    y40Var.B2 = i5;
                    if (i5 != 1) {
                        if (i5 != 2) {
                            MediaController.x().k0(true, 13.0f);
                            return;
                        } else {
                            MediaController.x().k0(true, 7.0f);
                            an.i3(this, 2000L);
                            return;
                        }
                    }
                    e40Var.w = true;
                    y40Var.z2 = 1;
                    if (MediaController.x().G()) {
                        y40Var.O0();
                    } else if (y40Var.z2 == 1) {
                        an.r(y40Var.G2);
                        y40Var.D2 = 0L;
                    }
                    MediaController.x().k0(true, 4.0f);
                    an.i3(this, 2000L);
                    return;
                }
                return;
            case 5:
                y40 y40Var2 = (y40) this.b;
                rle rleVar = MediaController.x().m0;
                long U = rleVar == null ? 0L : rleVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    y40Var2.C2 = System.currentTimeMillis();
                    return;
                }
                float f3 = y40Var2.A2;
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - y40Var2.C2;
                y40Var2.C2 = currentTimeMillis;
                long j2 = currentTimeMillis - y40Var2.D2;
                int i6 = y40Var2.B2;
                float f4 = ((long) ((f3 * r1) + (((i6 == 1 ? 3L : i6 == 2 ? 6L : 12L) * j) - j))) / U;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                y40Var2.A2 = f4;
                vh7 vh7Var = MediaController.x().y0;
                if (vh7Var != null && vh7Var.U3()) {
                    if (!MediaController.x().G()) {
                        MediaController.x().y0.b0 = y40Var2.A2;
                    }
                    y40Var2.S0(vh7Var, false);
                }
                if (y40Var2.z2 == 1 && y40Var2.B2 > 0 && MediaController.x().G()) {
                    if (j2 > 200 || y40Var2.A2 == 0.0f) {
                        y40Var2.D2 = currentTimeMillis;
                        MediaController.x().f0(MediaController.x().y0, f4);
                    }
                    if (y40Var2.B2 <= 0 || y40Var2.A2 <= 0.0f) {
                        return;
                    }
                    an.i3(y40Var2.G2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.S = new fv6();
                usersSelectActivity.T = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.K = false;
                o90 o90Var = (o90) this.b;
                usersSelectActivity.W = o90Var.h0();
                usersSelectActivity.n = new l0(this, (byte) 27);
                o90Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                wk6 wk6Var = (wk6) this.b;
                ly3 ly3Var = wk6Var.c;
                ha0 ha0Var = wk6Var.a;
                if (wk6Var.H) {
                    if (wk6Var.x) {
                        wk6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        ha0Var.d = currentAnimationTimeMillis;
                        ha0Var.f = -1L;
                        ha0Var.e = currentAnimationTimeMillis;
                        ha0Var.g = 0.5f;
                    }
                    if ((ha0Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > ha0Var.f + ha0Var.h) || !wk6Var.e()) {
                        wk6Var.H = false;
                        return;
                    }
                    if (wk6Var.y) {
                        wk6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        ly3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (ha0Var.e == 0) {
                        ar4.i("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = ha0Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - ha0Var.e;
                    ha0Var.e = currentAnimationTimeMillis2;
                    wk6Var.J.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * ha0Var.c));
                    WeakHashMap weakHashMap = sne.a;
                    ly3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                ai0 ai0Var = (ai0) this.b;
                yh0 yh0Var = ai0Var.b;
                if (yh0Var == null) {
                    yh0Var = new yh0(ai0Var, b3);
                    ai0Var.b = yh0Var;
                }
                int i7 = ai0Var.c + 1;
                ai0Var.c = i7;
                yh0Var.b = i7;
                ai0Var.postDelayed(yh0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : bn0.w.keySet()) {
                    if (!thread.isAlive()) {
                        bn0.w.remove(thread);
                    }
                }
                if (bn0.w.isEmpty()) {
                    bn0.x = false;
                    return;
                } else {
                    an.i3(((bn0) this.b).p, 5000L);
                    return;
                }
            case 10:
                d01 d01Var = (d01) this.b;
                if (d01Var.J != this || (z2 = d01Var.L)) {
                    return;
                }
                d01Var.J = null;
                d93 d93Var = d01Var.m0;
                if (z2) {
                    return;
                }
                d01Var.b.setVisibility(0);
                d01Var.g0();
                if (d01Var.M) {
                    d01Var.c.setLayerType(2, null);
                }
                boolean z7 = d01Var.W0;
                ViewGroup viewGroup = d01Var.b;
                if (z7) {
                    viewGroup.setTranslationX(an.M(48.0f));
                    d01Var.b.setAlpha(0.0f);
                    d01Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(an.n, d01Var.I())) + an.M(10.0f) + d01Var.K() + d01Var.e);
                }
                d01Var.b0();
                d01Var.C0 = (byte) 1;
                ValueAnimator valueAnimator2 = d01Var.D0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(d01Var.E0, 1.0f);
                d01Var.D0 = ofFloat2;
                ofFloat2.addUpdateListener(new rz0(d01Var, (byte) 0));
                d01Var.B0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(d01Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(d01Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(d01Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new rz0(d01Var, (byte) 1));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(d01Var.b0, sp.d, d01Var.q0 ? d01Var.r0 : 0));
                arrayList.add(d01Var.D0);
                d01Var.y(arrayList, true);
                d01Var.B0.playTogether(arrayList);
                boolean z8 = d01Var.W0;
                AnimatorSet animatorSet3 = d01Var.B0;
                if (z8) {
                    animatorSet3.setDuration(250L);
                    d01Var.B0.setInterpolator(d93.f);
                } else {
                    animatorSet3.setDuration(d01Var.l0);
                    d01Var.B0.setInterpolator(d93Var);
                }
                d01Var.B0.setStartDelay(d01Var.y ? 0L : 20L);
                d01Var.B0.setInterpolator(d93Var);
                d01Var.N0.d();
                d01Var.B0.addListener(new wz0(d01Var, (byte) 0));
                if (d01Var.M0) {
                    e38.e().k(101, 512);
                }
                d01Var.B0.start();
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (an.r2(true)) {
                        if (a41.a) {
                            mk4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (a41.a) {
                        mk4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 12:
                jd1 jd1Var = (jd1) this.b;
                CameraView cameraView = jd1Var.d;
                if (cameraView == null || jd1Var.S || cameraView.getCameraSession() == null) {
                    return;
                }
                jd1Var.f.post(new lu0(this, (byte) 20));
                return;
            case 13:
                xd1 xd1Var = (xd1) this.b;
                xd1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                xd1Var.f.performHapticFeedback(0);
                Runnable runnable = xd1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                ef1 ef1Var = (ef1) this.b;
                jf1 jf1Var = ef1Var.f;
                if (jf1Var == null || ef1Var.e == null) {
                    return;
                }
                float[] fArr2 = ef1Var.h;
                float[] fArr3 = ef1Var.g;
                float width = jf1Var.getWidth();
                float height = jf1Var.getHeight();
                float f5 = -3.4028235E38f;
                float f6 = Float.MAX_VALUE;
                int i8 = 0;
                while (i8 < 4) {
                    ef1Var.d(jf1Var, i8 % 2 == 0 ? 0.0f : width, i8 < 2 ? 0.0f : height);
                    f6 = Math.min(f6, fArr3[1]);
                    f5 = Math.max(f5, fArr3[1]);
                    i8++;
                }
                float f7 = width / 2.0f;
                float f8 = height / 2.0f;
                float d = ef1Var.d(jf1Var, f7, f8);
                float f9 = fArr3[1];
                float d2 = ef1Var.d(jf1Var, width, f8) - d;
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
                ef1.g(jf1Var, fArr);
                ef1Var.e.d(d, f9, f6, f, (float) Math.toDegrees(Math.atan2(f10, d2)), hypot, jf1Var.getEditText().getPaint(), jf1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], jf1Var.getEditText().getLayout() != null ? jf1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = jf1Var.getParent();
                ze1 ze1Var = ef1Var.e;
                if (parent == null) {
                    ze1Var.e(null, null);
                } else {
                    ze1Var.e(jf1Var.x(-1), jf1Var.x(1));
                }
                ef1Var.e.postOnAnimation(this);
                return;
            case 15:
                jf1 jf1Var2 = (jf1) this.b;
                if (jf1Var2.isAttachedToWindow()) {
                    jf1Var2.z();
                    jf1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                t42 t42Var2 = (t42) this.b;
                if (t42Var2.F4 == this) {
                    t42Var2.F4 = null;
                    t42Var2.P0();
                    return;
                }
                return;
            case 17:
                y62 y62Var = (y62) this.b;
                if (y62Var.W) {
                    y62Var.R.clear();
                    y62Var.T.clear();
                    y62Var.U.clear();
                    y62Var.f();
                    return;
                }
                return;
            case 18:
                n92 n92Var = (n92) this.b;
                o92 o92Var = n92Var.T;
                if (o92Var.b0 == null || o92Var.c0) {
                    return;
                }
                int computeVerticalScrollOffset = o92Var.N.computeVerticalScrollOffset();
                boolean z9 = o92Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (n92Var.e() - n92Var.r) + n92Var.n;
                float max = Math.max(0.0f, (o92Var.T - Math.max(0, computeVerticalScrollOffset - o92Var.getListTopPadding())) - an.M(52.0f));
                float max2 = Math.max(0.0f, ((o92Var.N.getMeasuredHeight() - (o92Var.T - computeVerticalScrollOffset)) - o92Var.getListTopPadding()) - an.M(84.0f));
                float M = an.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= o92Var.getListTopPadding()) ? max2 < M ? an.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * an.M(6.0f);
                int i9 = (int) M2;
                if (Math.abs(i9) > 0 && o92Var.N.canScrollVertically(i9) && (M2 <= 0.0f || !z9)) {
                    o92Var.T += M2;
                    o92Var.N.scrollBy(0, i9);
                    n92Var.invalidate();
                }
                n92Var.P = true;
                n92Var.postDelayed(this, 15L);
                return;
            case 19:
                oa2 oa2Var = (oa2) this.b;
                o1 o1Var = oa2Var.j1;
                t42 t42Var3 = oa2Var.d;
                vy8 vy8Var = oa2Var.v1;
                if (vy8Var != null) {
                    EditTextBoldCursor editField = vy8Var.getEditField();
                    if (oa2Var.W || editField == null || !oa2Var.V || oa2Var.t1 || an.D || an.E || !t42Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    t42Var3.v(editField);
                    an.r(o1Var);
                    an.i3(o1Var, 100L);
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
                am3 am3Var = (am3) this.b;
                am3Var.r0.onDismiss(am3Var.z0);
                return;
            case 23:
                an.r(this);
                nt3 nt3Var = (nt3) this.b;
                if (nt3Var.r != 1 || nt3Var.s == null) {
                    return;
                }
                Editable text = nt3Var.f.a.I0.getText();
                boolean z10 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = nt3Var.s.getRightMode() == 2;
                long j4 = nt3Var.v0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z11) {
                        if (!z10 || nt3Var.Y > j4) {
                            nt3Var.s.setRightMode(0);
                            nt3Var.v0 = uptimeMillis2;
                        }
                    } else if (z10 && uptimeMillis2 - nt3Var.Y > 1200 && uptimeMillis2 - nt3Var.u0 > 1200) {
                        nt3Var.s.setRightMode(2);
                        nt3Var.v0 = uptimeMillis2;
                    }
                }
                an.i3(this, 50L);
                return;
            case 24:
                qt3 qt3Var = (qt3) this.b;
                qt3Var.m1 = false;
                if (qt3Var.isAttachedToWindow() && qt3Var.getVisibility() == 0) {
                    qt3Var.invalidate();
                    qt3Var.m1 = true;
                    qt3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                wu3 wu3Var = (wu3) this.b;
                TextView textView = wu3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    wu3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                uu3[] uu3VarArr2 = (uu3[]) editableText.getSpans(0, editableText.length(), uu3.class);
                int length = uu3VarArr2.length;
                int i10 = 0;
                boolean z12 = false;
                while (true) {
                    int i11 = 33;
                    if (i10 >= length) {
                        boolean z13 = z6;
                        float f11 = 0.5f;
                        tu3[] tu3VarArr2 = (tu3[]) editableText.getSpans(0, editableText.length(), tu3.class);
                        int length2 = tu3VarArr2.length;
                        int i12 = 0;
                        while (i12 < length2) {
                            tu3 tu3Var = tu3VarArr2[i12];
                            int spanStart = editableText.getSpanStart(tu3Var);
                            int spanEnd = editableText.getSpanEnd(tu3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                tu3VarArr = tu3VarArr2;
                                i = length2;
                                i2 = i12;
                                b = b3;
                                editableText.removeSpan(tu3Var);
                            } else {
                                b = b3;
                                if (qz6.y(uptimeMillis3 - tu3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(tu3Var);
                                    tu3VarArr = tu3VarArr2;
                                    i = length2;
                                    i2 = i12;
                                } else {
                                    long j5 = tu3Var.b;
                                    if (j5 <= 0) {
                                        j5 = tu3Var.a;
                                    }
                                    if (uptimeMillis3 >= j5 - 16) {
                                        if (!tu3Var.e) {
                                            tu3Var.e = z13;
                                            gt3 gt3Var = wu3Var.h;
                                            if (gt3Var != null) {
                                                nt3 nt3Var2 = gt3Var.b;
                                                float[] fArr4 = nt3Var2.H0;
                                                go goVar = nt3Var2.c0;
                                                if (goVar == null || goVar.c < 0.2f || !nt3Var2.u(fArr4) || (layout = nt3Var2.f.a.I0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                    tu3VarArr = tu3VarArr2;
                                                    i = length2;
                                                } else {
                                                    int lineForOffset = layout.getLineForOffset(spanStart);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                    float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                    tu3VarArr = tu3VarArr2;
                                                    rt3 rt3Var = nt3Var2.x;
                                                    float f12 = primaryHorizontal + fArr4[b];
                                                    i = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr4[b];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i13 = ((int) (nt3Var2.U * 2.5f)) + 2;
                                                    Random random = rt3Var.t;
                                                    int i14 = i13 + (random.nextFloat() < f11 ? (byte) 1 : b);
                                                    int i15 = b;
                                                    while (i15 < i14) {
                                                        rt3 rt3Var2 = rt3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f12) * random.nextFloat()) + f12;
                                                        float z14 = kl4.z(lineBottom, lineTop, g19.f(random, 0.85f, 0.15f), lineTop);
                                                        float M3 = an.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f13 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f11) * 2.2f) - 1.5707963267948966d;
                                                        rt3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, g19.f(random, 0.55f, 0.45f), g19.f(random, f11, 0.55f));
                                                        i15++;
                                                        lineTop = f13;
                                                        rt3Var = rt3Var2;
                                                        i12 = i12;
                                                        f11 = 0.5f;
                                                    }
                                                }
                                                i2 = i12;
                                                i3 = 33;
                                                editableText.setSpan(tu3Var, spanStart, spanEnd, i3);
                                            }
                                        }
                                        tu3VarArr = tu3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                        i3 = i11;
                                        editableText.setSpan(tu3Var, spanStart, spanEnd, i3);
                                    } else {
                                        tu3VarArr = tu3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                    }
                                    z12 = true;
                                }
                            }
                            i12 = i2 + 1;
                            b3 = b;
                            tu3VarArr2 = tu3VarArr;
                            length2 = i;
                            i11 = 33;
                            f11 = 0.5f;
                            z13 = true;
                        }
                        for (su3 su3Var : (su3[]) editableText.getSpans(b3, editableText.length(), su3.class)) {
                            if (su3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(su3Var);
                                int spanEnd2 = editableText.getSpanEnd(su3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = su3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(su3Var, spanStart2, spanEnd2, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(su3Var);
                            }
                        }
                        vu3 vu3Var = wu3Var.j;
                        if (vu3Var == null || wu3Var.m <= 0.0f || editableText.getSpanStart(vu3Var) < 0) {
                            z3 = false;
                            z4 = z12;
                        } else {
                            z3 = false;
                            editableText.setSpan(wu3Var.j, 0, editableText.length(), 18);
                            z4 = true;
                        }
                        if (z4) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            wu3Var.g = z3;
                            return;
                        }
                    }
                    uu3 uu3Var = uu3VarArr2[i10];
                    int spanStart3 = editableText.getSpanStart(uu3Var);
                    int spanEnd3 = editableText.getSpanEnd(uu3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        uu3VarArr = uu3VarArr2;
                        z5 = z6;
                        i4 = length;
                    } else {
                        z5 = z6;
                        i4 = length;
                        uu3VarArr = uu3VarArr2;
                        if (uptimeMillis3 < (Math.max(0, uu3Var.c - 1) * 22) + uu3Var.a + 320) {
                            editableText.setSpan(uu3Var, spanStart3, spanEnd3, 33);
                            z12 = z5;
                            i10++;
                            length = i4;
                            uu3VarArr2 = uu3VarArr;
                            z6 = z5;
                        }
                    }
                    editableText.removeSpan(uu3Var);
                    i10++;
                    length = i4;
                    uu3VarArr2 = uu3VarArr;
                    z6 = z5;
                }
                break;
            case 26:
                if (!((lv3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((lv3) this.b).a.size()) {
                        kv3 kv3Var = (kv3) ((lv3) this.b).a.get(i16);
                        if (kv3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            kv3Var.recycle();
                            ((lv3) this.b).a.remove(i16);
                            ((lv3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((lv3) this.b).a.isEmpty() && ((lv3) this.b).c.isEmpty()) {
                    ((lv3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((lv3) this.b).h = true;
                    return;
                }
            case 27:
                cx3 cx3Var = (cx3) this.b;
                cx3Var.M.clear();
                cx3Var.getNotificationCenter().k(e38.k5, new Object[0]);
                return;
            case 28:
                xo xoVar = (xo) this.b;
                xoVar.a(true);
                xoVar.invalidateSelf();
                return;
            default:
                ly3 ly3Var2 = (ly3) this.b;
                ly3Var2.x = null;
                ly3Var2.drawableStateChanged();
                return;
        }
    }
}
