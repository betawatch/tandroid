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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        gd6 gd6Var;
        boolean z;
        boolean z2;
        float f;
        float[] fArr;
        float hypot;
        boolean z3;
        boolean z4;
        dr3[] dr3VarArr;
        int i;
        int i2;
        byte b;
        int i3;
        Layout layout;
        er3[] er3VarArr;
        boolean z5;
        int i4;
        byte b2 = 4;
        boolean z6 = true;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                gd6 gd6Var2 = t1Var.x;
                if (gd6Var2 != null) {
                    CharacterStyle characterStyle = gd6Var2.i;
                    final String url = characterStyle instanceof kic ? ((kic) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        t1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = t1Var.E;
                    final float f2 = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        gd6Var = null;
                        vy0 g = ps9.g(1, null, t1Var.getContext(), false);
                        g.O = url;
                        g.P = false;
                        CharSequence[] charSequenceArr = {hi6.M0(2131747459, null), hi6.M0(2131751726, null)};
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
                                    bm.g(str);
                                    if (bm.F3()) {
                                        if (str.startsWith("@")) {
                                            zu2.u(null, 2131743223, m41.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            zu2.u(null, 2131749083, m41.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            zu2.u(null, 2131748639, m41.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        g.L = charSequenceArr;
                        g.K = onClickListener;
                        g.G0 = new o1(this, (byte) 0);
                        g.show();
                    } else {
                        gd6Var = null;
                    }
                    t1Var.x = gd6Var;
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
                kb kbVar = (kb) this.b;
                ValueAnimator valueAnimator = kbVar.m;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                kbVar.m.start();
                return;
            case 3:
                hz hzVar = (hz) this.b;
                if (hzVar.O != this || (z = hzVar.N)) {
                    return;
                }
                hzVar.O = null;
                if (!hzVar.T.a) {
                    hzVar.P = true;
                    return;
                }
                if (z) {
                    return;
                }
                hzVar.d.setVisibility(0);
                b32 b32Var = (b32) hzVar;
                b32Var.p1.setTranslationX(0.0f);
                b32Var.d.setTranslationY(b32Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                b32Var.S3 = animatorSet;
                h22 h22Var = b32Var.Q3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(b32Var, h22Var, 0.0f, 400.0f));
                b32Var.S3.setDuration(400L);
                b32Var.S3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                h22Var.getClass();
                h22Var.a(b32Var, valueOf);
                b32Var.S3.start();
                mza mzaVar = b32Var.R3;
                if (mzaVar != null) {
                    mzaVar.d();
                }
                mza mzaVar2 = new mza((Object) b32Var.d, (so4) mza.p, 0.0f);
                b32Var.R3 = mzaVar2;
                mzaVar2.m.a(b32Var.I0 ? 0.86f : 0.75f);
                b32Var.R3.m.b(350.0f);
                b32Var.R3.h();
                b32Var.E = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                b32Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(b32Var.f, to.d, b32Var.h ? b32Var.n : 0));
                b32Var.y.setDuration(400L);
                b32Var.y.setStartDelay(20L);
                b32Var.y.setInterpolator(b32Var.F);
                qo qoVar = new qo((int[]) null);
                b32Var.T3 = new ip1(b32Var, qoVar, b32Var.x, (byte) 11);
                b32Var.R3.a(new qx0(b32Var, b2));
                b32Var.y.addListener(new bz(b32Var, (byte) 2));
                qoVar.d();
                rv7.e().k(101, 512);
                b32Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                b32Var.H();
                b32Var.b.invalidate();
                ofFloat.addUpdateListener(new f12(b32Var, (byte) 1));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(f73.f);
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
                            MediaController.y().k0(true, 13.0f);
                            return;
                        } else {
                            MediaController.y().k0(true, 7.0f);
                            bm.g3(this, 2000L);
                            return;
                        }
                    }
                    v20Var.w = true;
                    p30Var.w2 = 1;
                    if (MediaController.y().G()) {
                        p30Var.N0();
                    } else if (p30Var.w2 == 1) {
                        bm.r(p30Var.D2);
                        p30Var.A2 = 0L;
                    }
                    MediaController.y().k0(true, 4.0f);
                    bm.g3(this, 2000L);
                    return;
                }
                return;
            case 5:
                p30 p30Var2 = (p30) this.b;
                tpc tpcVar = MediaController.y().j0;
                long U = tpcVar == null ? 0L : tpcVar.U();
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
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null && ab7Var.K3()) {
                    if (!MediaController.y().G()) {
                        MediaController.y().v0.b0 = p30Var2.x2;
                    }
                    p30Var2.R0(ab7Var, false);
                }
                if (p30Var2.w2 == 1 && p30Var2.y2 > 0 && MediaController.y().G()) {
                    if (j2 > 200 || p30Var2.x2 == 0.0f) {
                        p30Var2.A2 = currentTimeMillis;
                        MediaController.y().f0(MediaController.y().v0, f4);
                    }
                    if (p30Var2.y2 <= 0 || p30Var2.x2 <= 0.0f) {
                        return;
                    }
                    bm.g3(p30Var2.D2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.P = new to6();
                usersSelectActivity.Q = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.H = false;
                f80 f80Var = (f80) this.b;
                usersSelectActivity.T = f80Var.a0();
                usersSelectActivity.n = new m0(this, (byte) 25);
                f80Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                me6 me6Var = (me6) this.b;
                uu3 uu3Var = me6Var.c;
                y80 y80Var = me6Var.a;
                if (me6Var.E) {
                    if (me6Var.x) {
                        me6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        y80Var.d = currentAnimationTimeMillis;
                        y80Var.f = -1L;
                        y80Var.e = currentAnimationTimeMillis;
                        y80Var.g = 0.5f;
                    }
                    if ((y80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > y80Var.f + y80Var.h) || !me6Var.e()) {
                        me6Var.E = false;
                        return;
                    }
                    if (me6Var.y) {
                        me6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        uu3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (y80Var.e == 0) {
                        km4.j("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = y80Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - y80Var.e;
                    y80Var.e = currentAnimationTimeMillis2;
                    me6Var.G.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * y80Var.c));
                    WeakHashMap weakHashMap = rrc.a;
                    uu3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                rg0 rg0Var = (rg0) this.b;
                pg0 pg0Var = rg0Var.b;
                if (pg0Var == null) {
                    pg0Var = new pg0(rg0Var, b3);
                    rg0Var.b = pg0Var;
                }
                int i7 = rg0Var.c + 1;
                rg0Var.c = i7;
                pg0Var.b = i7;
                rg0Var.postDelayed(pg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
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
                    bm.g3(((ol0) this.b).p, 5000L);
                    return;
                }
            case 10:
                vy0 vy0Var = (vy0) this.b;
                if (vy0Var.G != this || (z2 = vy0Var.I)) {
                    return;
                }
                vy0Var.G = null;
                f73 f73Var = vy0Var.j0;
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
                    viewGroup.setTranslationX(bm.M(48.0f));
                    vy0Var.b.setAlpha(0.0f);
                    vy0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(bm.n, vy0Var.K())) + bm.M(10.0f) + vy0Var.L() + vy0Var.e);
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
                arrayList.add(ObjectAnimator.ofInt(vy0Var.Y, to.d, vy0Var.n0 ? vy0Var.o0 : 0));
                arrayList.add(vy0Var.A0);
                vy0Var.z(arrayList, true);
                vy0Var.y0.playTogether(arrayList);
                boolean z8 = vy0Var.T0;
                AnimatorSet animatorSet3 = vy0Var.y0;
                if (z8) {
                    animatorSet3.setDuration(250L);
                    vy0Var.y0.setInterpolator(f73.f);
                } else {
                    animatorSet3.setDuration(vy0Var.i0);
                    vy0Var.y0.setInterpolator(f73Var);
                }
                vy0Var.y0.setStartDelay(vy0Var.y ? 0L : 20L);
                vy0Var.y0.setInterpolator(f73Var);
                vy0Var.K0.d();
                vy0Var.y0.addListener(new oy0(vy0Var, (byte) 0));
                if (vy0Var.J0) {
                    rv7.e().k(101, 512);
                }
                vy0Var.y0.start();
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            bg4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (o21.a) {
                        bg4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                zb1 zb1Var = (zb1) this.b;
                CameraView cameraView = zb1Var.d;
                if (cameraView == null || zb1Var.P || cameraView.getCameraSession() == null) {
                    return;
                }
                zb1Var.f.post(new ct0(this, (byte) 19));
                return;
            case 13:
                nc1 nc1Var = (nc1) this.b;
                nc1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                nc1Var.f.performHapticFeedback(0);
                Runnable runnable = nc1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                td1 td1Var = (td1) this.b;
                yd1 yd1Var = td1Var.f;
                if (yd1Var == null || td1Var.e == null) {
                    return;
                }
                float[] fArr2 = td1Var.h;
                float[] fArr3 = td1Var.g;
                float width = yd1Var.getWidth();
                float height = yd1Var.getHeight();
                float f5 = -3.4028235E38f;
                float f6 = Float.MAX_VALUE;
                int i8 = 0;
                while (i8 < 4) {
                    td1Var.d(yd1Var, i8 % 2 == 0 ? 0.0f : width, i8 < 2 ? 0.0f : height);
                    f6 = Math.min(f6, fArr3[1]);
                    f5 = Math.max(f5, fArr3[1]);
                    i8++;
                }
                float f7 = width / 2.0f;
                float f8 = height / 2.0f;
                float d = td1Var.d(yd1Var, f7, f8);
                float f9 = fArr3[1];
                float d2 = td1Var.d(yd1Var, width, f8) - d;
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
                td1.g(yd1Var, fArr);
                td1Var.e.d(d, f9, f6, f, (float) Math.toDegrees(Math.atan2(f10, d2)), hypot, yd1Var.getEditText().getPaint(), yd1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], yd1Var.getEditText().getLayout() != null ? yd1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = yd1Var.getParent();
                od1 od1Var = td1Var.e;
                if (parent == null) {
                    od1Var.e(null, null);
                } else {
                    od1Var.e(yd1Var.x(-1), yd1Var.x(1));
                }
                td1Var.e.postOnAnimation(this);
                return;
            case 15:
                yd1 yd1Var2 = (yd1) this.b;
                if (yd1Var2.isAttachedToWindow()) {
                    yd1Var2.z();
                    yd1Var2.postOnAnimation(this);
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
                float max = Math.max(0.0f, (v72Var.Q - Math.max(0, computeVerticalScrollOffset - v72Var.getListTopPadding())) - bm.M(52.0f));
                float max2 = Math.max(0.0f, ((v72Var.K.getMeasuredHeight() - (v72Var.Q - computeVerticalScrollOffset)) - v72Var.getListTopPadding()) - bm.M(84.0f));
                float M = bm.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= v72Var.getListTopPadding()) ? max2 < M ? bm.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * bm.M(6.0f);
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
                tq8 tq8Var = v82Var.s1;
                if (tq8Var != null) {
                    EditTextBoldCursor editField = tq8Var.getEditField();
                    if (v82Var.T || editField == null || !v82Var.S || v82Var.q1 || bm.D || bm.E || !b32Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    b32Var3.w(editField);
                    bm.r(p1Var);
                    bm.g3(p1Var, 100L);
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
                pi3 pi3Var = (pi3) this.b;
                pi3Var.o0.onDismiss(pi3Var.w0);
                return;
            case 23:
                bm.r(this);
                zp3 zp3Var = (zp3) this.b;
                if (zp3Var.r != 1 || zp3Var.s == null) {
                    return;
                }
                Editable text = zp3Var.f.a.F0.getText();
                boolean z10 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = zp3Var.s.getRightMode() == 2;
                long j4 = zp3Var.s0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z11) {
                        if (!z10 || zp3Var.V > j4) {
                            zp3Var.s.setRightMode(0);
                            zp3Var.s0 = uptimeMillis2;
                        }
                    } else if (z10 && uptimeMillis2 - zp3Var.V > 1200 && uptimeMillis2 - zp3Var.r0 > 1200) {
                        zp3Var.s.setRightMode(2);
                        zp3Var.s0 = uptimeMillis2;
                    }
                }
                bm.g3(this, 50L);
                return;
            case 24:
                cq3 cq3Var = (cq3) this.b;
                cq3Var.j1 = false;
                if (cq3Var.isAttachedToWindow() && cq3Var.getVisibility() == 0) {
                    cq3Var.invalidate();
                    cq3Var.j1 = true;
                    cq3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                gr3 gr3Var = (gr3) this.b;
                TextView textView = gr3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    gr3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                er3[] er3VarArr2 = (er3[]) editableText.getSpans(0, editableText.length(), er3.class);
                int length = er3VarArr2.length;
                int i10 = 0;
                boolean z12 = false;
                while (true) {
                    int i11 = 33;
                    if (i10 >= length) {
                        boolean z13 = z6;
                        float f11 = 0.5f;
                        dr3[] dr3VarArr2 = (dr3[]) editableText.getSpans(0, editableText.length(), dr3.class);
                        int length2 = dr3VarArr2.length;
                        int i12 = 0;
                        while (i12 < length2) {
                            dr3 dr3Var = dr3VarArr2[i12];
                            int spanStart = editableText.getSpanStart(dr3Var);
                            int spanEnd = editableText.getSpanEnd(dr3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                dr3VarArr = dr3VarArr2;
                                i = length2;
                                i2 = i12;
                                b = b3;
                                editableText.removeSpan(dr3Var);
                            } else {
                                b = b3;
                                if (d37.d(uptimeMillis3 - dr3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(dr3Var);
                                    dr3VarArr = dr3VarArr2;
                                    i = length2;
                                    i2 = i12;
                                } else {
                                    long j5 = dr3Var.b;
                                    if (j5 <= 0) {
                                        j5 = dr3Var.a;
                                    }
                                    if (uptimeMillis3 >= j5 - 16) {
                                        if (!dr3Var.e) {
                                            dr3Var.e = z13;
                                            sp3 sp3Var = gr3Var.h;
                                            if (sp3Var != null) {
                                                zp3 zp3Var2 = sp3Var.b;
                                                float[] fArr4 = zp3Var2.E0;
                                                gn gnVar = zp3Var2.Z;
                                                if (gnVar == null || gnVar.c < 0.2f || !zp3Var2.u(fArr4) || (layout = zp3Var2.f.a.F0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                    dr3VarArr = dr3VarArr2;
                                                    i = length2;
                                                } else {
                                                    int lineForOffset = layout.getLineForOffset(spanStart);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                    float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                    dr3VarArr = dr3VarArr2;
                                                    dq3 dq3Var = zp3Var2.x;
                                                    float f12 = primaryHorizontal + fArr4[b];
                                                    i = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr4[b];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i13 = ((int) (zp3Var2.R * 2.5f)) + 2;
                                                    Random random = dq3Var.t;
                                                    int i14 = i13 + (random.nextFloat() < f11 ? (byte) 1 : b);
                                                    int i15 = b;
                                                    while (i15 < i14) {
                                                        dq3 dq3Var2 = dq3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f12) * random.nextFloat()) + f12;
                                                        float z14 = io4.z(lineBottom, lineTop, ct8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M3 = bm.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f13 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f11) * 2.2f) - 1.5707963267948966d;
                                                        dq3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, ct8.e(random, 0.55f, 0.45f), ct8.e(random, f11, 0.55f));
                                                        i15++;
                                                        lineTop = f13;
                                                        dq3Var = dq3Var2;
                                                        i12 = i12;
                                                        f11 = 0.5f;
                                                    }
                                                }
                                                i2 = i12;
                                                i3 = 33;
                                                editableText.setSpan(dr3Var, spanStart, spanEnd, i3);
                                            }
                                        }
                                        dr3VarArr = dr3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                        i3 = i11;
                                        editableText.setSpan(dr3Var, spanStart, spanEnd, i3);
                                    } else {
                                        dr3VarArr = dr3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                    }
                                    z12 = true;
                                }
                            }
                            i12 = i2 + 1;
                            b3 = b;
                            dr3VarArr2 = dr3VarArr;
                            length2 = i;
                            i11 = 33;
                            f11 = 0.5f;
                            z13 = true;
                        }
                        for (cr3 cr3Var : (cr3[]) editableText.getSpans(b3, editableText.length(), cr3.class)) {
                            if (cr3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(cr3Var);
                                int spanEnd2 = editableText.getSpanEnd(cr3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = cr3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(cr3Var, spanStart2, spanEnd2, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(cr3Var);
                            }
                        }
                        fr3 fr3Var = gr3Var.j;
                        if (fr3Var == null || gr3Var.m <= 0.0f || editableText.getSpanStart(fr3Var) < 0) {
                            z3 = false;
                            z4 = z12;
                        } else {
                            z3 = false;
                            editableText.setSpan(gr3Var.j, 0, editableText.length(), 18);
                            z4 = true;
                        }
                        if (z4) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            gr3Var.g = z3;
                            return;
                        }
                    }
                    er3 er3Var = er3VarArr2[i10];
                    int spanStart3 = editableText.getSpanStart(er3Var);
                    int spanEnd3 = editableText.getSpanEnd(er3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        er3VarArr = er3VarArr2;
                        z5 = z6;
                        i4 = length;
                    } else {
                        z5 = z6;
                        i4 = length;
                        er3VarArr = er3VarArr2;
                        if (uptimeMillis3 < (Math.max(0, er3Var.c - 1) * 22) + er3Var.a + 320) {
                            editableText.setSpan(er3Var, spanStart3, spanEnd3, 33);
                            z12 = z5;
                            i10++;
                            length = i4;
                            er3VarArr2 = er3VarArr;
                            z6 = z5;
                        }
                    }
                    editableText.removeSpan(er3Var);
                    i10++;
                    length = i4;
                    er3VarArr2 = er3VarArr;
                    z6 = z5;
                }
                break;
            case 26:
                if (!((ur3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((ur3) this.b).a.size()) {
                        tr3 tr3Var = (tr3) ((ur3) this.b).a.get(i16);
                        if (tr3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            tr3Var.recycle();
                            ((ur3) this.b).a.remove(i16);
                            ((ur3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((ur3) this.b).a.isEmpty() && ((ur3) this.b).c.isEmpty()) {
                    ((ur3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((ur3) this.b).h = true;
                    return;
                }
            case 27:
                kt3 kt3Var = (kt3) this.b;
                kt3Var.J.clear();
                kt3Var.getNotificationCenter().k(rv7.g5, new Object[0]);
                return;
            case 28:
                xn xnVar = (xn) this.b;
                xnVar.a(true);
                xnVar.invalidateSelf();
                return;
            default:
                uu3 uu3Var2 = (uu3) this.b;
                uu3Var2.x = null;
                uu3Var2.drawableStateChanged();
                return;
        }
    }
}
