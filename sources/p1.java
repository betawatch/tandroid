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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        jc6 jc6Var;
        boolean z;
        boolean z2;
        float f;
        float[] fArr;
        float hypot;
        boolean z3;
        boolean z4;
        oq3[] oq3VarArr;
        int i;
        int i2;
        byte b;
        int i3;
        Layout layout;
        pq3[] pq3VarArr;
        boolean z5;
        int i4;
        byte b2 = 4;
        boolean z6 = true;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                t1 t1Var = (t1) this.b;
                jc6 jc6Var2 = t1Var.x;
                if (jc6Var2 != null) {
                    CharacterStyle characterStyle = jc6Var2.i;
                    final String url = characterStyle instanceof wgc ? ((wgc) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        t1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = t1Var.E;
                    final float f2 = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        jc6Var = null;
                        vy0 h = op9.h(1, null, t1Var.getContext(), false);
                        h.O = url;
                        h.P = false;
                        CharSequence[] charSequenceArr = {kh6.M0(2131747483, null), kh6.M0(2131751725, null)};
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
                                            lu2.u(null, 2131743253, m41.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            lu2.u(null, 2131749100, m41.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            lu2.u(null, 2131748656, m41.b0(eVar), R.raw.copy, 36);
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
                        jc6Var = null;
                    }
                    t1Var.x = jc6Var;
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
                iz izVar = (iz) this.b;
                if (izVar.O != this || (z = izVar.N)) {
                    return;
                }
                izVar.O = null;
                if (!izVar.T.a) {
                    izVar.P = true;
                    return;
                }
                if (z) {
                    return;
                }
                izVar.d.setVisibility(0);
                f32 f32Var = (f32) izVar;
                f32Var.p1.setTranslationX(0.0f);
                f32Var.d.setTranslationY(f32Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                f32Var.S3 = animatorSet;
                l22 l22Var = f32Var.Q3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(f32Var, l22Var, 0.0f, 400.0f));
                f32Var.S3.setDuration(400L);
                f32Var.S3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                l22Var.getClass();
                l22Var.a(f32Var, valueOf);
                f32Var.S3.start();
                fya fyaVar = f32Var.R3;
                if (fyaVar != null) {
                    fyaVar.d();
                }
                fya fyaVar2 = new fya((Object) f32Var.d, (do4) fya.p, 0.0f);
                f32Var.R3 = fyaVar2;
                fyaVar2.m.a(f32Var.I0 ? 0.86f : 0.75f);
                f32Var.R3.m.b(350.0f);
                f32Var.R3.h();
                f32Var.E = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                f32Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(f32Var.f, so.d, f32Var.h ? f32Var.n : 0));
                f32Var.y.setDuration(400L);
                f32Var.y.setStartDelay(20L);
                f32Var.y.setInterpolator(f32Var.F);
                po poVar = new po((int[]) null);
                f32Var.T3 = new yo1(f32Var, poVar, f32Var.x, (byte) 14);
                f32Var.R3.a(new qx0(f32Var, b2));
                f32Var.y.addListener(new cz(f32Var, (byte) 2));
                poVar.d();
                dv7.e().k(101, 512);
                f32Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                f32Var.H();
                f32Var.b.invalidate();
                ofFloat.addUpdateListener(new i12(f32Var, (byte) 1));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(t63.f);
                ofFloat.start();
                return;
            case 4:
                w20 w20Var = (w20) this.b;
                q30 q30Var = w20Var.E;
                if (MediaController.z().v0 != null) {
                    int i5 = q30Var.y2 + 1;
                    q30Var.y2 = i5;
                    if (i5 != 1) {
                        if (i5 != 2) {
                            MediaController.z().o0(true, 13.0f);
                            return;
                        } else {
                            MediaController.z().o0(true, 7.0f);
                            bm.g3(this, 2000L);
                            return;
                        }
                    }
                    w20Var.w = true;
                    q30Var.w2 = 1;
                    if (MediaController.z().G()) {
                        q30Var.N0();
                    } else if (q30Var.w2 == 1) {
                        bm.r(q30Var.D2);
                        q30Var.A2 = 0L;
                    }
                    MediaController.z().o0(true, 4.0f);
                    bm.g3(this, 2000L);
                    return;
                }
                return;
            case 5:
                q30 q30Var2 = (q30) this.b;
                doc docVar = MediaController.z().j0;
                long U = docVar == null ? 0L : docVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    q30Var2.z2 = System.currentTimeMillis();
                    return;
                }
                float f3 = q30Var2.x2;
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - q30Var2.z2;
                q30Var2.z2 = currentTimeMillis;
                long j2 = currentTimeMillis - q30Var2.A2;
                int i6 = q30Var2.y2;
                float f4 = ((long) ((f3 * r1) + (((i6 == 1 ? 3L : i6 == 2 ? 6L : 12L) * j) - j))) / U;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                q30Var2.x2 = f4;
                pa7 pa7Var = MediaController.z().v0;
                if (pa7Var != null && pa7Var.J3()) {
                    if (!MediaController.z().G()) {
                        MediaController.z().v0.b0 = q30Var2.x2;
                    }
                    q30Var2.R0(pa7Var, false);
                }
                if (q30Var2.w2 == 1 && q30Var2.y2 > 0 && MediaController.z().G()) {
                    if (j2 > 200 || q30Var2.x2 == 0.0f) {
                        q30Var2.A2 = currentTimeMillis;
                        MediaController.z().k0(MediaController.z().v0, f4);
                    }
                    if (q30Var2.y2 <= 0 || q30Var2.x2 <= 0.0f) {
                        return;
                    }
                    bm.g3(q30Var2.D2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.P = new wn6();
                usersSelectActivity.Q = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.H = false;
                e80 e80Var = (e80) this.b;
                usersSelectActivity.T = e80Var.Z();
                usersSelectActivity.n = new m0(this, (byte) 25);
                e80Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                pd6 pd6Var = (pd6) this.b;
                gu3 gu3Var = pd6Var.c;
                x80 x80Var = pd6Var.a;
                if (pd6Var.E) {
                    if (pd6Var.x) {
                        pd6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        x80Var.d = currentAnimationTimeMillis;
                        x80Var.f = -1L;
                        x80Var.e = currentAnimationTimeMillis;
                        x80Var.g = 0.5f;
                    }
                    if ((x80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > x80Var.f + x80Var.h) || !pd6Var.e()) {
                        pd6Var.E = false;
                        return;
                    }
                    if (pd6Var.y) {
                        pd6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        gu3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (x80Var.e == 0) {
                        ul4.j("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = x80Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - x80Var.e;
                    x80Var.e = currentAnimationTimeMillis2;
                    pd6Var.G.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * x80Var.c));
                    WeakHashMap weakHashMap = aqc.a;
                    gu3Var.postOnAnimation(this);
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
                for (Thread thread : nl0.w.keySet()) {
                    if (!thread.isAlive()) {
                        nl0.w.remove(thread);
                    }
                }
                if (nl0.w.isEmpty()) {
                    nl0.x = false;
                    return;
                } else {
                    bm.g3(((nl0) this.b).p, 5000L);
                    return;
                }
            case 10:
                vy0 vy0Var = (vy0) this.b;
                if (vy0Var.G != this || (z2 = vy0Var.I)) {
                    return;
                }
                vy0Var.G = null;
                t63 t63Var = vy0Var.j0;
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
                arrayList.add(ObjectAnimator.ofInt(vy0Var.Y, so.d, vy0Var.n0 ? vy0Var.o0 : 0));
                arrayList.add(vy0Var.A0);
                vy0Var.z(arrayList, true);
                vy0Var.y0.playTogether(arrayList);
                boolean z8 = vy0Var.T0;
                AnimatorSet animatorSet3 = vy0Var.y0;
                if (z8) {
                    animatorSet3.setDuration(250L);
                    vy0Var.y0.setInterpolator(t63.f);
                } else {
                    animatorSet3.setDuration(vy0Var.i0);
                    vy0Var.y0.setInterpolator(t63Var);
                }
                vy0Var.y0.setStartDelay(vy0Var.y ? 0L : 20L);
                vy0Var.y0.setInterpolator(t63Var);
                vy0Var.K0.d();
                vy0Var.y0.addListener(new oy0(vy0Var, (byte) 0));
                if (vy0Var.J0) {
                    dv7.e().k(101, 512);
                }
                vy0Var.y0.start();
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (bm.q2(true)) {
                        if (o21.a) {
                            mf4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (o21.a) {
                        mf4.b("didn't pass lock check");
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
                wb1Var.f.post(new ct0(this, (byte) 20));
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
                f32 f32Var2 = (f32) this.b;
                if (f32Var2.C4 == this) {
                    f32Var2.C4 = null;
                    f32Var2.P0();
                    return;
                }
                return;
            case 17:
                k52 k52Var = (k52) this.b;
                if (k52Var.T) {
                    k52Var.O.clear();
                    k52Var.Q.clear();
                    k52Var.R.clear();
                    k52Var.f();
                    return;
                }
                return;
            case 18:
                x72 x72Var = (x72) this.b;
                y72 y72Var = x72Var.Q;
                if (y72Var.V == null || y72Var.W) {
                    return;
                }
                int computeVerticalScrollOffset = y72Var.K.computeVerticalScrollOffset();
                boolean z9 = y72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (x72Var.e() - x72Var.r) + x72Var.n;
                float max = Math.max(0.0f, (y72Var.Q - Math.max(0, computeVerticalScrollOffset - y72Var.getListTopPadding())) - bm.M(52.0f));
                float max2 = Math.max(0.0f, ((y72Var.K.getMeasuredHeight() - (y72Var.Q - computeVerticalScrollOffset)) - y72Var.getListTopPadding()) - bm.M(84.0f));
                float M = bm.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= y72Var.getListTopPadding()) ? max2 < M ? bm.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * bm.M(6.0f);
                int i9 = (int) M2;
                if (Math.abs(i9) > 0 && y72Var.K.canScrollVertically(i9) && (M2 <= 0.0f || !z9)) {
                    y72Var.Q += M2;
                    y72Var.K.scrollBy(0, i9);
                    x72Var.invalidate();
                }
                x72Var.M = true;
                x72Var.postDelayed(this, 15L);
                return;
            case 19:
                x82 x82Var = (x82) this.b;
                p1 p1Var = x82Var.g1;
                f32 f32Var3 = x82Var.d;
                aq8 aq8Var = x82Var.s1;
                if (aq8Var != null) {
                    EditTextBoldCursor editField = aq8Var.getEditField();
                    if (x82Var.T || editField == null || !x82Var.S || x82Var.q1 || bm.D || bm.E || !f32Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    f32Var3.w(editField);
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
                di3 di3Var = (di3) this.b;
                di3Var.o0.onDismiss(di3Var.w0);
                return;
            case 23:
                bm.r(this);
                lp3 lp3Var = (lp3) this.b;
                if (lp3Var.r != 1 || lp3Var.s == null) {
                    return;
                }
                Editable text = lp3Var.f.a.F0.getText();
                boolean z10 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = lp3Var.s.getRightMode() == 2;
                long j4 = lp3Var.s0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z11) {
                        if (!z10 || lp3Var.V > j4) {
                            lp3Var.s.setRightMode(0);
                            lp3Var.s0 = uptimeMillis2;
                        }
                    } else if (z10 && uptimeMillis2 - lp3Var.V > 1200 && uptimeMillis2 - lp3Var.r0 > 1200) {
                        lp3Var.s.setRightMode(2);
                        lp3Var.s0 = uptimeMillis2;
                    }
                }
                bm.g3(this, 50L);
                return;
            case 24:
                op3 op3Var = (op3) this.b;
                op3Var.j1 = false;
                if (op3Var.isAttachedToWindow() && op3Var.getVisibility() == 0) {
                    op3Var.invalidate();
                    op3Var.j1 = true;
                    op3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                rq3 rq3Var = (rq3) this.b;
                TextView textView = rq3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    rq3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                pq3[] pq3VarArr2 = (pq3[]) editableText.getSpans(0, editableText.length(), pq3.class);
                int length = pq3VarArr2.length;
                int i10 = 0;
                boolean z12 = false;
                while (true) {
                    int i11 = 33;
                    if (i10 >= length) {
                        boolean z13 = z6;
                        float f11 = 0.5f;
                        oq3[] oq3VarArr2 = (oq3[]) editableText.getSpans(0, editableText.length(), oq3.class);
                        int length2 = oq3VarArr2.length;
                        int i12 = 0;
                        while (i12 < length2) {
                            oq3 oq3Var = oq3VarArr2[i12];
                            int spanStart = editableText.getSpanStart(oq3Var);
                            int spanEnd = editableText.getSpanEnd(oq3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                oq3VarArr = oq3VarArr2;
                                i = length2;
                                i2 = i12;
                                b = b3;
                                editableText.removeSpan(oq3Var);
                            } else {
                                b = b3;
                                if (j07.w(uptimeMillis3 - oq3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(oq3Var);
                                    oq3VarArr = oq3VarArr2;
                                    i = length2;
                                    i2 = i12;
                                } else {
                                    long j5 = oq3Var.b;
                                    if (j5 <= 0) {
                                        j5 = oq3Var.a;
                                    }
                                    if (uptimeMillis3 >= j5 - 16) {
                                        if (!oq3Var.e) {
                                            oq3Var.e = z13;
                                            ep3 ep3Var = rq3Var.h;
                                            if (ep3Var != null) {
                                                lp3 lp3Var2 = ep3Var.b;
                                                float[] fArr4 = lp3Var2.E0;
                                                gn gnVar = lp3Var2.Z;
                                                if (gnVar == null || gnVar.c < 0.2f || !lp3Var2.u(fArr4) || (layout = lp3Var2.f.a.F0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                    oq3VarArr = oq3VarArr2;
                                                    i = length2;
                                                } else {
                                                    int lineForOffset = layout.getLineForOffset(spanStart);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                    float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                    oq3VarArr = oq3VarArr2;
                                                    pp3 pp3Var = lp3Var2.x;
                                                    float f12 = primaryHorizontal + fArr4[b];
                                                    i = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr4[b];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i13 = ((int) (lp3Var2.R * 2.5f)) + 2;
                                                    Random random = pp3Var.t;
                                                    int i14 = i13 + (random.nextFloat() < f11 ? (byte) 1 : b);
                                                    int i15 = b;
                                                    while (i15 < i14) {
                                                        pp3 pp3Var2 = pp3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f12) * random.nextFloat()) + f12;
                                                        float A = bh4.A(lineBottom, lineTop, js8.e(random, 0.85f, 0.15f), lineTop);
                                                        float M3 = bm.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f13 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f11) * 2.2f) - 1.5707963267948966d;
                                                        pp3Var2.j(max4, A, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, js8.e(random, 0.55f, 0.45f), js8.e(random, f11, 0.55f));
                                                        i15++;
                                                        lineTop = f13;
                                                        pp3Var = pp3Var2;
                                                        i12 = i12;
                                                        f11 = 0.5f;
                                                    }
                                                }
                                                i2 = i12;
                                                i3 = 33;
                                                editableText.setSpan(oq3Var, spanStart, spanEnd, i3);
                                            }
                                        }
                                        oq3VarArr = oq3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                        i3 = i11;
                                        editableText.setSpan(oq3Var, spanStart, spanEnd, i3);
                                    } else {
                                        oq3VarArr = oq3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                    }
                                    z12 = true;
                                }
                            }
                            i12 = i2 + 1;
                            b3 = b;
                            oq3VarArr2 = oq3VarArr;
                            length2 = i;
                            i11 = 33;
                            f11 = 0.5f;
                            z13 = true;
                        }
                        for (nq3 nq3Var : (nq3[]) editableText.getSpans(b3, editableText.length(), nq3.class)) {
                            if (nq3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(nq3Var);
                                int spanEnd2 = editableText.getSpanEnd(nq3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = nq3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(nq3Var, spanStart2, spanEnd2, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(nq3Var);
                            }
                        }
                        qq3 qq3Var = rq3Var.j;
                        if (qq3Var == null || rq3Var.m <= 0.0f || editableText.getSpanStart(qq3Var) < 0) {
                            z3 = false;
                            z4 = z12;
                        } else {
                            z3 = false;
                            editableText.setSpan(rq3Var.j, 0, editableText.length(), 18);
                            z4 = true;
                        }
                        if (z4) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            rq3Var.g = z3;
                            return;
                        }
                    }
                    pq3 pq3Var = pq3VarArr2[i10];
                    int spanStart3 = editableText.getSpanStart(pq3Var);
                    int spanEnd3 = editableText.getSpanEnd(pq3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        pq3VarArr = pq3VarArr2;
                        z5 = z6;
                        i4 = length;
                    } else {
                        z5 = z6;
                        i4 = length;
                        pq3VarArr = pq3VarArr2;
                        if (uptimeMillis3 < (Math.max(0, pq3Var.c - 1) * 22) + pq3Var.a + 320) {
                            editableText.setSpan(pq3Var, spanStart3, spanEnd3, 33);
                            z12 = z5;
                            i10++;
                            length = i4;
                            pq3VarArr2 = pq3VarArr;
                            z6 = z5;
                        }
                    }
                    editableText.removeSpan(pq3Var);
                    i10++;
                    length = i4;
                    pq3VarArr2 = pq3VarArr;
                    z6 = z5;
                }
                break;
            case 26:
                if (!((fr3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((fr3) this.b).a.size()) {
                        er3 er3Var = (er3) ((fr3) this.b).a.get(i16);
                        if (er3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            er3Var.recycle();
                            ((fr3) this.b).a.remove(i16);
                            ((fr3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((fr3) this.b).a.isEmpty() && ((fr3) this.b).c.isEmpty()) {
                    ((fr3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((fr3) this.b).h = true;
                    return;
                }
            case 27:
                ws3 ws3Var = (ws3) this.b;
                ws3Var.J.clear();
                ws3Var.getNotificationCenter().k(dv7.g5, new Object[0]);
                return;
            case 28:
                xn xnVar = (xn) this.b;
                xnVar.a(true);
                xnVar.invalidateSelf();
                return;
            default:
                gu3 gu3Var2 = (gu3) this.b;
                gu3Var2.x = null;
                gu3Var2.drawableStateChanged();
                return;
        }
    }
}
