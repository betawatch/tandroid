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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        gq3[] gq3VarArr;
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
                pa6 pa6Var = t1Var.x;
                if (pa6Var != null) {
                    CharacterStyle characterStyle = pa6Var.i;
                    final String url = characterStyle instanceof gec ? ((gec) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        t1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = t1Var.E;
                    final float f3 = t1Var.y;
                    if (t1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) t1Var.x.i;
                        ly0 g = ep9.g(1, null, t1Var.getContext(), false);
                        g.O = url;
                        g.P = false;
                        CharSequence[] charSequenceArr = {qf6.M0(2131747531, null), qf6.M0(2131751724, null)};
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
                                    pl.g(str);
                                    if (pl.E3()) {
                                        if (str.startsWith("@")) {
                                            zt2.v(null, 2131743304, c41.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            zt2.v(null, 2131749108, c41.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            zt2.v(null, 2131748664, c41.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        g.L = charSequenceArr;
                        g.K = onClickListener;
                        g.G0 = new o1(this, (byte) 0);
                        g.show();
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
                xy xyVar = (xy) this.b;
                if (xyVar.O != this || (z = xyVar.N)) {
                    return;
                }
                xyVar.O = null;
                if (!xyVar.T.a) {
                    xyVar.P = true;
                    return;
                }
                if (z) {
                    return;
                }
                xyVar.d.setVisibility(0);
                x22 x22Var = (x22) xyVar;
                x22Var.p1.setTranslationX(0.0f);
                x22Var.d.setTranslationY(x22Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                x22Var.S3 = animatorSet;
                d22 d22Var = x22Var.Q3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(x22Var, d22Var, 0.0f, 400.0f));
                x22Var.S3.setDuration(400L);
                x22Var.S3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                d22Var.getClass();
                d22Var.a(x22Var, valueOf);
                x22Var.S3.start();
                nva nvaVar = x22Var.R3;
                if (nvaVar != null) {
                    nvaVar.d();
                }
                nva nvaVar2 = new nva((Object) x22Var.d, (on4) nva.p, 0.0f);
                x22Var.R3 = nvaVar2;
                nvaVar2.m.a(x22Var.I0 ? 0.86f : 0.75f);
                x22Var.R3.m.b(350.0f);
                x22Var.R3.h();
                x22Var.E = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                x22Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(x22Var.f, go.d, x22Var.h ? x22Var.n : 0));
                x22Var.y.setDuration(400L);
                x22Var.y.setStartDelay(20L);
                x22Var.y.setInterpolator(x22Var.F);
                co coVar = new co((int[]) null);
                x22Var.T3 = new ko1((Object) x22Var, (Object) coVar, (Object) x22Var.x, (byte) 14);
                x22Var.R3.a(new gx0(x22Var, b));
                x22Var.y.addListener(new ry(x22Var, (byte) 2));
                coVar.d();
                es7.e().k(99, 512);
                x22Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                x22Var.H();
                x22Var.b.invalidate();
                ofFloat.addUpdateListener(new a12(x22Var, (byte) 1));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(k63.f);
                ofFloat.start();
                return;
            case 4:
                m20 m20Var = (m20) this.b;
                g30 g30Var = m20Var.E;
                if (MediaController.z().v0 != null) {
                    int i4 = g30Var.y2 + 1;
                    g30Var.y2 = i4;
                    if (i4 != 1) {
                        if (i4 != 2) {
                            MediaController.z().o0(true, 13.0f);
                            return;
                        } else {
                            MediaController.z().o0(true, 7.0f);
                            pl.f3(this, 2000L);
                            return;
                        }
                    }
                    m20Var.w = true;
                    g30Var.w2 = 1;
                    if (MediaController.z().G()) {
                        g30Var.N0();
                    } else if (g30Var.w2 == 1) {
                        pl.r(g30Var.D2);
                        g30Var.A2 = 0L;
                    }
                    MediaController.z().o0(true, 4.0f);
                    pl.f3(this, 2000L);
                    return;
                }
                return;
            case 5:
                g30 g30Var2 = (g30) this.b;
                mlc mlcVar = MediaController.z().j0;
                long U = mlcVar == null ? 0L : mlcVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    g30Var2.z2 = System.currentTimeMillis();
                    return;
                }
                float f4 = g30Var2.x2;
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - g30Var2.z2;
                g30Var2.z2 = currentTimeMillis;
                long j2 = currentTimeMillis - g30Var2.A2;
                int i5 = g30Var2.y2;
                float f5 = ((long) ((f4 * r1) + (((i5 == 1 ? 3L : i5 == 2 ? 6L : 12L) * j) - j))) / U;
                if (f5 < 0.0f) {
                    f5 = 0.0f;
                }
                g30Var2.x2 = f5;
                u87 u87Var = MediaController.z().v0;
                if (u87Var != null && u87Var.J3()) {
                    if (!MediaController.z().G()) {
                        MediaController.z().v0.b0 = g30Var2.x2;
                    }
                    g30Var2.R0(u87Var, false);
                }
                if (g30Var2.w2 == 1 && g30Var2.y2 > 0 && MediaController.z().G()) {
                    if (j2 > 200 || g30Var2.x2 == 0.0f) {
                        g30Var2.A2 = currentTimeMillis;
                        MediaController.z().k0(MediaController.z().v0, f5);
                    }
                    if (g30Var2.y2 <= 0 || g30Var2.x2 <= 0.0f) {
                        return;
                    }
                    pl.f3(g30Var2.D2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.P = new bm6();
                usersSelectActivity.Q = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.H = false;
                u70 u70Var = (u70) this.b;
                usersSelectActivity.T = u70Var.Z();
                usersSelectActivity.n = new m0(this, (byte) 25);
                u70Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                vb6 vb6Var = (vb6) this.b;
                xt3 xt3Var = vb6Var.c;
                n80 n80Var = vb6Var.a;
                if (vb6Var.E) {
                    if (vb6Var.x) {
                        vb6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        n80Var.d = currentAnimationTimeMillis;
                        n80Var.f = -1L;
                        n80Var.e = currentAnimationTimeMillis;
                        n80Var.g = 0.5f;
                    }
                    if ((n80Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > n80Var.f + n80Var.h) || !vb6Var.e()) {
                        vb6Var.E = false;
                        return;
                    }
                    if (vb6Var.y) {
                        vb6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        xt3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (n80Var.e == 0) {
                        el4.i("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = n80Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - n80Var.e;
                    n80Var.e = currentAnimationTimeMillis2;
                    vb6Var.G.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * n80Var.c));
                    WeakHashMap weakHashMap = knc.a;
                    xt3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                hg0 hg0Var = (hg0) this.b;
                eg0 eg0Var = hg0Var.b;
                if (eg0Var == null) {
                    eg0Var = new eg0(hg0Var, b2);
                    hg0Var.b = eg0Var;
                }
                int i6 = hg0Var.c + 1;
                hg0Var.c = i6;
                eg0Var.b = i6;
                hg0Var.postDelayed(eg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : cl0.w.keySet()) {
                    if (!thread.isAlive()) {
                        cl0.w.remove(thread);
                    }
                }
                if (cl0.w.isEmpty()) {
                    cl0.x = false;
                    return;
                } else {
                    pl.f3(((cl0) this.b).p, 5000L);
                    return;
                }
            case 10:
                ly0 ly0Var = (ly0) this.b;
                if (ly0Var.G != this || (z2 = ly0Var.I)) {
                    return;
                }
                ly0Var.G = null;
                k63 k63Var = ly0Var.j0;
                if (z2) {
                    return;
                }
                ly0Var.b.setVisibility(0);
                ly0Var.f0();
                if (ly0Var.J) {
                    ly0Var.c.setLayerType(2, null);
                }
                boolean z7 = ly0Var.T0;
                ViewGroup viewGroup = ly0Var.b;
                if (z7) {
                    viewGroup.setTranslationX(pl.M(48.0f));
                    ly0Var.b.setAlpha(0.0f);
                    ly0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(pl.n, ly0Var.K())) + pl.M(10.0f) + ly0Var.L() + ly0Var.e);
                }
                ly0Var.b0();
                ly0Var.z0 = (byte) 1;
                ValueAnimator valueAnimator2 = ly0Var.A0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(ly0Var.B0, 1.0f);
                ly0Var.A0 = ofFloat2;
                ofFloat2.addUpdateListener(new zx0(ly0Var, (byte) 0));
                ly0Var.y0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(ly0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(ly0Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ly0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new zx0(ly0Var, (byte) 1));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(ly0Var.Y, go.d, ly0Var.n0 ? ly0Var.o0 : 0));
                arrayList.add(ly0Var.A0);
                ly0Var.y(arrayList, true);
                ly0Var.y0.playTogether(arrayList);
                boolean z8 = ly0Var.T0;
                AnimatorSet animatorSet3 = ly0Var.y0;
                if (z8) {
                    animatorSet3.setDuration(250L);
                    ly0Var.y0.setInterpolator(k63.f);
                } else {
                    animatorSet3.setDuration(ly0Var.i0);
                    ly0Var.y0.setInterpolator(k63Var);
                }
                ly0Var.y0.setStartDelay(ly0Var.y ? 0L : 20L);
                ly0Var.y0.setInterpolator(k63Var);
                ly0Var.K0.d();
                ly0Var.y0.addListener(new ey0(ly0Var, (byte) 0));
                if (ly0Var.J0) {
                    es7.e().k(99, 512);
                }
                ly0Var.y0.start();
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.Z == this) {
                    if (pl.p2(true)) {
                        if (e21.a) {
                            ve4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (e21.a) {
                        ve4.b("didn't pass lock check");
                    }
                    bubbleActivity.Z = null;
                    return;
                }
                return;
            case 12:
                mb1 mb1Var = (mb1) this.b;
                CameraView cameraView = mb1Var.d;
                if (cameraView == null || mb1Var.P || cameraView.getCameraSession() == null) {
                    return;
                }
                mb1Var.f.post(new ts0(this, (byte) 18));
                return;
            case 13:
                ac1 ac1Var = (ac1) this.b;
                ac1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                ac1Var.f.performHapticFeedback(0);
                Runnable runnable = ac1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                gd1 gd1Var = (gd1) this.b;
                ld1 ld1Var = gd1Var.f;
                if (ld1Var == null || gd1Var.e == null) {
                    return;
                }
                float[] fArr = gd1Var.h;
                float[] fArr2 = gd1Var.g;
                float width = ld1Var.getWidth();
                float height = ld1Var.getHeight();
                float f6 = Float.MAX_VALUE;
                float f7 = -3.4028235E38f;
                int i7 = 0;
                while (i7 < 4) {
                    gd1Var.d(ld1Var, i7 % 2 == 0 ? 0.0f : width, i7 < 2 ? 0.0f : height);
                    f6 = Math.min(f6, fArr2[1]);
                    f7 = Math.max(f7, fArr2[1]);
                    i7++;
                }
                float f8 = width / 2.0f;
                float f9 = height / 2.0f;
                float d = gd1Var.d(ld1Var, f8, f9);
                float f10 = fArr2[1];
                float d2 = gd1Var.d(ld1Var, width, f9) - d;
                float f11 = fArr2[1] - f10;
                float hypot = width <= 0.0f ? 1.0f : ((float) Math.hypot(d2, f11)) / f8;
                gd1.g(ld1Var, fArr);
                gd1Var.e.d(d, f10, f6, f7, (float) Math.toDegrees(Math.atan2(f11, d2)), hypot, ld1Var.getEditText().getPaint(), ld1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], ld1Var.getEditText().getLayout() != null ? ld1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = ld1Var.getParent();
                bd1 bd1Var = gd1Var.e;
                if (parent == null) {
                    bd1Var.e(null, null);
                } else {
                    bd1Var.e(ld1Var.x(-1), ld1Var.x(1));
                }
                gd1Var.e.postOnAnimation(this);
                return;
            case 15:
                ld1 ld1Var2 = (ld1) this.b;
                if (ld1Var2.isAttachedToWindow()) {
                    ld1Var2.z();
                    ld1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                x22 x22Var2 = (x22) this.b;
                if (x22Var2.C4 == this) {
                    x22Var2.C4 = null;
                    x22Var2.P0();
                    return;
                }
                return;
            case 17:
                c52 c52Var = (c52) this.b;
                if (c52Var.T) {
                    c52Var.O.clear();
                    c52Var.Q.clear();
                    c52Var.R.clear();
                    c52Var.f();
                    return;
                }
                return;
            case 18:
                p72 p72Var = (p72) this.b;
                q72 q72Var = p72Var.Q;
                if (q72Var.V == null || q72Var.W) {
                    return;
                }
                int computeVerticalScrollOffset = q72Var.K.computeVerticalScrollOffset();
                boolean z9 = q72Var.K.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (p72Var.e() - p72Var.r) + p72Var.n;
                float max = Math.max(0.0f, (q72Var.Q - Math.max(0, computeVerticalScrollOffset - q72Var.getListTopPadding())) - pl.M(52.0f));
                float max2 = Math.max(0.0f, ((q72Var.K.getMeasuredHeight() - (q72Var.Q - computeVerticalScrollOffset)) - q72Var.getListTopPadding()) - pl.M(84.0f));
                float M = pl.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= q72Var.getListTopPadding()) ? max2 < M ? pl.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * pl.M(6.0f);
                int i8 = (int) M2;
                if (Math.abs(i8) > 0 && q72Var.K.canScrollVertically(i8) && (M2 <= 0.0f || !z9)) {
                    q72Var.Q += M2;
                    q72Var.K.scrollBy(0, i8);
                    p72Var.invalidate();
                }
                p72Var.M = true;
                p72Var.postDelayed(this, 15L);
                return;
            case 19:
                p82 p82Var = (p82) this.b;
                p1 p1Var = p82Var.g1;
                x22 x22Var3 = p82Var.d;
                fn8 fn8Var = p82Var.s1;
                if (fn8Var != null) {
                    EditTextBoldCursor editField = fn8Var.getEditField();
                    if (p82Var.T || editField == null || !p82Var.S || p82Var.q1 || pl.D || pl.E || !x22Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    x22Var3.v(editField);
                    pl.r(p1Var);
                    pl.f3(p1Var, 100L);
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
                sh3 sh3Var = (sh3) this.b;
                sh3Var.o0.onDismiss(sh3Var.w0);
                return;
            case 23:
                pl.r(this);
                dp3 dp3Var = (dp3) this.b;
                if (dp3Var.r != 1 || dp3Var.s == null) {
                    return;
                }
                Editable text = dp3Var.f.a.F0.getText();
                boolean z10 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = dp3Var.s.getRightMode() == 2;
                long j4 = dp3Var.s0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z11) {
                        if (!z10 || dp3Var.V > j4) {
                            dp3Var.s.setRightMode(0);
                            dp3Var.s0 = uptimeMillis2;
                        }
                    } else if (z10 && uptimeMillis2 - dp3Var.V > 1200 && uptimeMillis2 - dp3Var.r0 > 1200) {
                        dp3Var.s.setRightMode(2);
                        dp3Var.s0 = uptimeMillis2;
                    }
                }
                pl.f3(this, 50L);
                return;
            case 24:
                gp3 gp3Var = (gp3) this.b;
                gp3Var.j1 = false;
                if (gp3Var.isAttachedToWindow() && gp3Var.getVisibility() == 0) {
                    gp3Var.invalidate();
                    gp3Var.j1 = true;
                    gp3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                jq3 jq3Var = (jq3) this.b;
                TextView textView = jq3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    jq3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                hq3[] hq3VarArr = (hq3[]) editableText.getSpans(0, editableText.length(), hq3.class);
                int length = hq3VarArr.length;
                int i9 = 0;
                boolean z12 = false;
                while (true) {
                    int i10 = 33;
                    if (i9 >= length) {
                        boolean z13 = z6;
                        float f12 = 0.5f;
                        gq3[] gq3VarArr2 = (gq3[]) editableText.getSpans(0, editableText.length(), gq3.class);
                        int length2 = gq3VarArr2.length;
                        int i11 = 0;
                        while (i11 < length2) {
                            gq3 gq3Var = gq3VarArr2[i11];
                            int spanStart = editableText.getSpanStart(gq3Var);
                            int spanEnd = editableText.getSpanEnd(gq3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                gq3VarArr = gq3VarArr2;
                                i = length2;
                                i2 = i11;
                                f = f2;
                                editableText.removeSpan(gq3Var);
                            } else if (x07.d(uptimeMillis3 - gq3Var.a, 750.0f, 1.0f, f2) >= 1.0f) {
                                editableText.removeSpan(gq3Var);
                                gq3VarArr = gq3VarArr2;
                                i = length2;
                                i2 = i11;
                                f = f2;
                            } else {
                                long j5 = gq3Var.b;
                                if (j5 <= 0) {
                                    j5 = gq3Var.a;
                                }
                                if (uptimeMillis3 >= j5 - 16) {
                                    if (!gq3Var.e) {
                                        gq3Var.e = z13;
                                        vo3 vo3Var = jq3Var.h;
                                        if (vo3Var != null) {
                                            dp3 dp3Var2 = vo3Var.b;
                                            float[] fArr3 = dp3Var2.E0;
                                            um umVar = dp3Var2.Z;
                                            if (umVar == null || umVar.c < 0.2f || !dp3Var2.u(fArr3) || (layout = dp3Var2.f.a.F0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                gq3VarArr = gq3VarArr2;
                                                i = length2;
                                                i2 = i11;
                                                f = f2;
                                            } else {
                                                int lineForOffset = layout.getLineForOffset(spanStart);
                                                f = f2;
                                                float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                gq3VarArr = gq3VarArr2;
                                                hp3 hp3Var = dp3Var2.x;
                                                float f13 = primaryHorizontal + fArr3[0];
                                                i = length2;
                                                float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr3[0];
                                                float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                int i12 = ((int) (dp3Var2.R * 2.5f)) + 2;
                                                Random random = hp3Var.t;
                                                int i13 = i12 + (random.nextFloat() < f12 ? 1 : 0);
                                                int i14 = 0;
                                                while (i14 < i13) {
                                                    hp3 hp3Var2 = hp3Var;
                                                    float max4 = (Math.max(1.0f, max3 - f13) * random.nextFloat()) + f13;
                                                    float z14 = en4.z(lineBottom, lineTop, op8.e(random, 0.85f, 0.15f), lineTop);
                                                    float M3 = pl.M((random.nextFloat() * 7.0f) + 3.0f);
                                                    double nextFloat = ((random.nextFloat() - f12) * 2.2f) - 1.5707963267948966d;
                                                    hp3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, op8.e(random, 0.55f, 0.45f), op8.e(random, f12, 0.55f));
                                                    i14++;
                                                    lineTop = lineTop;
                                                    hp3Var = hp3Var2;
                                                    i11 = i11;
                                                    f12 = 0.5f;
                                                }
                                                i2 = i11;
                                            }
                                            i3 = 33;
                                            editableText.setSpan(gq3Var, spanStart, spanEnd, i3);
                                        }
                                    }
                                    gq3VarArr = gq3VarArr2;
                                    i = length2;
                                    i2 = i11;
                                    f = f2;
                                    i3 = i10;
                                    editableText.setSpan(gq3Var, spanStart, spanEnd, i3);
                                } else {
                                    gq3VarArr = gq3VarArr2;
                                    i = length2;
                                    i2 = i11;
                                    f = f2;
                                }
                                z12 = true;
                            }
                            i11 = i2 + 1;
                            gq3VarArr2 = gq3VarArr;
                            length2 = i;
                            f2 = f;
                            i10 = 33;
                            z13 = true;
                            f12 = 0.5f;
                        }
                        float f14 = f2;
                        for (fq3 fq3Var : (fq3[]) editableText.getSpans(0, editableText.length(), fq3.class)) {
                            if (fq3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(fq3Var);
                                int spanEnd2 = editableText.getSpanEnd(fq3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = fq3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(fq3Var, spanStart2, spanEnd2, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(fq3Var);
                            }
                        }
                        iq3 iq3Var = jq3Var.j;
                        if (iq3Var == null || jq3Var.m <= f14 || editableText.getSpanStart(iq3Var) < 0) {
                            z3 = false;
                            z4 = z12;
                        } else {
                            z3 = false;
                            editableText.setSpan(jq3Var.j, 0, editableText.length(), 18);
                            z4 = true;
                        }
                        if (z4) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            jq3Var.g = z3;
                            return;
                        }
                    }
                    hq3 hq3Var = hq3VarArr[i9];
                    int spanStart3 = editableText.getSpanStart(hq3Var);
                    int spanEnd3 = editableText.getSpanEnd(hq3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        z5 = z6;
                    } else {
                        z5 = z6;
                        if (uptimeMillis3 < (Math.max((int) b2, hq3Var.c - 1) * 22) + hq3Var.a + 320) {
                            editableText.setSpan(hq3Var, spanStart3, spanEnd3, 33);
                            z12 = z5;
                            i9++;
                            z6 = z5;
                            b2 = 0;
                        }
                    }
                    editableText.removeSpan(hq3Var);
                    i9++;
                    z6 = z5;
                    b2 = 0;
                }
                break;
            case 26:
                if (!((xq3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i15 = 0;
                    while (i15 < ((xq3) this.b).a.size()) {
                        wq3 wq3Var = (wq3) ((xq3) this.b).a.get(i15);
                        if (wq3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            wq3Var.recycle();
                            ((xq3) this.b).a.remove(i15);
                            ((xq3) this.b).e--;
                            i15--;
                        }
                        i15++;
                    }
                }
                if (((xq3) this.b).a.isEmpty() && ((xq3) this.b).c.isEmpty()) {
                    ((xq3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((xq3) this.b).h = true;
                    return;
                }
            case 27:
                ns3 ns3Var = (ns3) this.b;
                ns3Var.J.clear();
                ns3Var.getNotificationCenter().k(es7.e5, new Object[0]);
                return;
            case 28:
                ln lnVar = (ln) this.b;
                lnVar.a(true);
                lnVar.invalidateSelf();
                return;
            default:
                xt3 xt3Var2 = (xt3) this.b;
                xt3Var2.x = null;
                xt3Var2.drawableStateChanged();
                return;
        }
    }
}
