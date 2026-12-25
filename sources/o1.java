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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        uj6 uj6Var;
        boolean z;
        boolean z2;
        float f;
        float[] fArr;
        float hypot;
        boolean z3;
        boolean z4;
        xu3[] xu3VarArr;
        int i;
        int i2;
        byte b;
        int i3;
        Layout layout;
        yu3[] yu3VarArr;
        boolean z5;
        int i4;
        byte b2 = 4;
        boolean z6 = true;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.b;
                uj6 uj6Var2 = s1Var.x;
                if (uj6Var2 != null) {
                    CharacterStyle characterStyle = uj6Var2.i;
                    final String url = characterStyle instanceof csc ? ((csc) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        s1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = s1Var.H;
                    final float f2 = s1Var.y;
                    if (s1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) s1Var.x.i;
                        uj6Var = null;
                        h01 h = hd9.h(1, null, s1Var.getContext(), false);
                        h.R = url;
                        h.S = false;
                        CharSequence[] charSequenceArr = {uo6.M0(2131747382, null), uo6.M0(2131751690, null)};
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
                                            yw2.v(null, 2131743114, b61.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            yw2.v(null, 2131749004, b61.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            yw2.v(null, 2131748560, b61.b0(eVar), R.raw.copy, 36);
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
                        uj6Var = null;
                    }
                    s1Var.x = uj6Var;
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
                y42 y42Var = (y42) o00Var;
                y42Var.s1.setTranslationX(0.0f);
                y42Var.d.setTranslationY(y42Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                y42Var.V3 = animatorSet;
                e42 e42Var = y42Var.T3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(y42Var, e42Var, 0.0f, 400.0f));
                y42Var.V3.setDuration(400L);
                y42Var.V3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                e42Var.getClass();
                e42Var.a(y42Var, valueOf);
                y42Var.V3.start();
                h8b h8bVar = y42Var.U3;
                if (h8bVar != null) {
                    h8bVar.d();
                }
                h8b h8bVar2 = new h8b((Object) y42Var.d, (pt4) h8b.p, 0.0f);
                y42Var.U3 = h8bVar2;
                h8bVar2.m.a(y42Var.L0 ? 0.86f : 0.75f);
                y42Var.U3.m.b(350.0f);
                y42Var.U3.h();
                y42Var.H = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                y42Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(y42Var.f, up.d, y42Var.h ? y42Var.n : 0));
                y42Var.y.setDuration(400L);
                y42Var.y.setStartDelay(20L);
                y42Var.y.setInterpolator(y42Var.I);
                rp rpVar = new rp((int[]) null);
                y42Var.W3 = new hr1(y42Var, rpVar, y42Var.x, (byte) 11);
                y42Var.U3.a(new cz0(y42Var, b2));
                y42Var.y.addListener(new i00(y42Var, (byte) 2));
                rpVar.d();
                v28.e().k(101, 512);
                y42Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                y42Var.G();
                y42Var.b.invalidate();
                ofFloat.addUpdateListener(new c32(y42Var, (byte) 1));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(k93.f);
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
                a1d a1dVar = MediaController.x().m0;
                long U = a1dVar == null ? 0L : a1dVar.U();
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
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null && qh7Var.U3()) {
                    if (!MediaController.x().G()) {
                        MediaController.x().y0.b0 = a50Var2.A2;
                    }
                    a50Var2.S0(qh7Var, false);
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
                usersSelectActivity.S = new jv6();
                usersSelectActivity.T = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.K = false;
                q90 q90Var = (q90) this.b;
                usersSelectActivity.W = q90Var.g0();
                usersSelectActivity.n = new l0(this, (byte) 27);
                q90Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                al6 al6Var = (al6) this.b;
                py3 py3Var = al6Var.c;
                ja0 ja0Var = al6Var.a;
                if (al6Var.H) {
                    if (al6Var.x) {
                        al6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        ja0Var.d = currentAnimationTimeMillis;
                        ja0Var.f = -1L;
                        ja0Var.e = currentAnimationTimeMillis;
                        ja0Var.g = 0.5f;
                    }
                    if ((ja0Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > ja0Var.f + ja0Var.h) || !al6Var.e()) {
                        al6Var.H = false;
                        return;
                    }
                    if (al6Var.y) {
                        al6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        py3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (ja0Var.e == 0) {
                        hr4.g("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = ja0Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - ja0Var.e;
                    ja0Var.e = currentAnimationTimeMillis2;
                    al6Var.J.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * ja0Var.c));
                    WeakHashMap weakHashMap = b3d.a;
                    py3Var.postOnAnimation(this);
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
                for (Thread thread : en0.w.keySet()) {
                    if (!thread.isAlive()) {
                        en0.w.remove(thread);
                    }
                }
                if (en0.w.isEmpty()) {
                    en0.x = false;
                    return;
                } else {
                    cn.h3(((en0) this.b).p, 5000L);
                    return;
                }
            case 10:
                h01 h01Var = (h01) this.b;
                if (h01Var.J != this || (z2 = h01Var.L)) {
                    return;
                }
                h01Var.J = null;
                k93 k93Var = h01Var.m0;
                if (z2) {
                    return;
                }
                h01Var.b.setVisibility(0);
                h01Var.f0();
                if (h01Var.M) {
                    h01Var.c.setLayerType(2, null);
                }
                boolean z7 = h01Var.W0;
                ViewGroup viewGroup = h01Var.b;
                if (z7) {
                    viewGroup.setTranslationX(cn.M(48.0f));
                    h01Var.b.setAlpha(0.0f);
                    h01Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(cn.n, h01Var.J())) + cn.M(10.0f) + h01Var.L() + h01Var.e);
                }
                h01Var.b0();
                h01Var.C0 = (byte) 1;
                ValueAnimator valueAnimator2 = h01Var.D0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(h01Var.E0, 1.0f);
                h01Var.D0 = ofFloat2;
                ofFloat2.addUpdateListener(new vz0(h01Var, (byte) 0));
                h01Var.B0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(h01Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(h01Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(h01Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new vz0(h01Var, (byte) 1));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(h01Var.b0, up.d, h01Var.q0 ? h01Var.r0 : 0));
                arrayList.add(h01Var.D0);
                h01Var.z(arrayList, true);
                h01Var.B0.playTogether(arrayList);
                boolean z8 = h01Var.W0;
                AnimatorSet animatorSet3 = h01Var.B0;
                if (z8) {
                    animatorSet3.setDuration(250L);
                    h01Var.B0.setInterpolator(k93.f);
                } else {
                    animatorSet3.setDuration(h01Var.l0);
                    h01Var.B0.setInterpolator(k93Var);
                }
                h01Var.B0.setStartDelay(h01Var.y ? 0L : 20L);
                h01Var.B0.setInterpolator(k93Var);
                h01Var.N0.d();
                h01Var.B0.addListener(new a01(h01Var, (byte) 0));
                if (h01Var.M0) {
                    v28.e().k(101, 512);
                }
                h01Var.B0.start();
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (cn.r2(true)) {
                        if (e41.a) {
                            rk4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (e41.a) {
                        rk4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 12:
                nd1 nd1Var = (nd1) this.b;
                CameraView cameraView = nd1Var.d;
                if (cameraView == null || nd1Var.S || cameraView.getCameraSession() == null) {
                    return;
                }
                nd1Var.f.post(new pu0(this, (byte) 20));
                return;
            case 13:
                be1 be1Var = (be1) this.b;
                be1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                be1Var.f.performHapticFeedback(0);
                Runnable runnable = be1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                if1 if1Var = (if1) this.b;
                nf1 nf1Var = if1Var.f;
                if (nf1Var == null || if1Var.e == null) {
                    return;
                }
                float[] fArr2 = if1Var.h;
                float[] fArr3 = if1Var.g;
                float width = nf1Var.getWidth();
                float height = nf1Var.getHeight();
                float f5 = -3.4028235E38f;
                float f6 = Float.MAX_VALUE;
                int i8 = 0;
                while (i8 < 4) {
                    if1Var.d(nf1Var, i8 % 2 == 0 ? 0.0f : width, i8 < 2 ? 0.0f : height);
                    f6 = Math.min(f6, fArr3[1]);
                    f5 = Math.max(f5, fArr3[1]);
                    i8++;
                }
                float f7 = width / 2.0f;
                float f8 = height / 2.0f;
                float d = if1Var.d(nf1Var, f7, f8);
                float f9 = fArr3[1];
                float d2 = if1Var.d(nf1Var, width, f8) - d;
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
                if1.g(nf1Var, fArr);
                if1Var.e.d(d, f9, f6, f, (float) Math.toDegrees(Math.atan2(f10, d2)), hypot, nf1Var.getEditText().getPaint(), nf1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], nf1Var.getEditText().getLayout() != null ? nf1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = nf1Var.getParent();
                df1 df1Var = if1Var.e;
                if (parent == null) {
                    df1Var.e(null, null);
                } else {
                    df1Var.e(nf1Var.x(-1), nf1Var.x(1));
                }
                if1Var.e.postOnAnimation(this);
                return;
            case 15:
                nf1 nf1Var2 = (nf1) this.b;
                if (nf1Var2.isAttachedToWindow()) {
                    nf1Var2.z();
                    nf1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                y42 y42Var2 = (y42) this.b;
                if (y42Var2.F4 == this) {
                    y42Var2.F4 = null;
                    y42Var2.P0();
                    return;
                }
                return;
            case 17:
                d72 d72Var = (d72) this.b;
                if (d72Var.W) {
                    d72Var.R.clear();
                    d72Var.T.clear();
                    d72Var.U.clear();
                    d72Var.f();
                    return;
                }
                return;
            case 18:
                s92 s92Var = (s92) this.b;
                t92 t92Var = s92Var.T;
                if (t92Var.b0 == null || t92Var.c0) {
                    return;
                }
                int computeVerticalScrollOffset = t92Var.N.computeVerticalScrollOffset();
                boolean z9 = t92Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (s92Var.e() - s92Var.r) + s92Var.n;
                float max = Math.max(0.0f, (t92Var.T - Math.max(0, computeVerticalScrollOffset - t92Var.getListTopPadding())) - cn.M(52.0f));
                float max2 = Math.max(0.0f, ((t92Var.N.getMeasuredHeight() - (t92Var.T - computeVerticalScrollOffset)) - t92Var.getListTopPadding()) - cn.M(84.0f));
                float M = cn.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= t92Var.getListTopPadding()) ? max2 < M ? cn.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * cn.M(6.0f);
                int i9 = (int) M2;
                if (Math.abs(i9) > 0 && t92Var.N.canScrollVertically(i9) && (M2 <= 0.0f || !z9)) {
                    t92Var.T += M2;
                    t92Var.N.scrollBy(0, i9);
                    s92Var.invalidate();
                }
                s92Var.P = true;
                s92Var.postDelayed(this, 15L);
                return;
            case 19:
                ta2 ta2Var = (ta2) this.b;
                o1 o1Var = ta2Var.j1;
                y42 y42Var3 = ta2Var.d;
                ay8 ay8Var = ta2Var.v1;
                if (ay8Var != null) {
                    EditTextBoldCursor editField = ay8Var.getEditField();
                    if (ta2Var.W || editField == null || !ta2Var.V || ta2Var.t1 || cn.D || cn.E || !y42Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    y42Var3.v(editField);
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
                fm3 fm3Var = (fm3) this.b;
                fm3Var.r0.onDismiss(fm3Var.z0);
                return;
            case 23:
                cn.r(this);
                st3 st3Var = (st3) this.b;
                if (st3Var.r != 1 || st3Var.s == null) {
                    return;
                }
                Editable text = st3Var.f.a.I0.getText();
                boolean z10 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = st3Var.s.getRightMode() == 2;
                long j4 = st3Var.v0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z11) {
                        if (!z10 || st3Var.Y > j4) {
                            st3Var.s.setRightMode(0);
                            st3Var.v0 = uptimeMillis2;
                        }
                    } else if (z10 && uptimeMillis2 - st3Var.Y > 1200 && uptimeMillis2 - st3Var.u0 > 1200) {
                        st3Var.s.setRightMode(2);
                        st3Var.v0 = uptimeMillis2;
                    }
                }
                cn.h3(this, 50L);
                return;
            case 24:
                vt3 vt3Var = (vt3) this.b;
                vt3Var.m1 = false;
                if (vt3Var.isAttachedToWindow() && vt3Var.getVisibility() == 0) {
                    vt3Var.invalidate();
                    vt3Var.m1 = true;
                    vt3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                av3 av3Var = (av3) this.b;
                TextView textView = av3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    av3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                yu3[] yu3VarArr2 = (yu3[]) editableText.getSpans(0, editableText.length(), yu3.class);
                int length = yu3VarArr2.length;
                int i10 = 0;
                boolean z12 = false;
                while (true) {
                    int i11 = 33;
                    if (i10 >= length) {
                        boolean z13 = z6;
                        float f11 = 0.5f;
                        xu3[] xu3VarArr2 = (xu3[]) editableText.getSpans(0, editableText.length(), xu3.class);
                        int length2 = xu3VarArr2.length;
                        int i12 = 0;
                        while (i12 < length2) {
                            xu3 xu3Var = xu3VarArr2[i12];
                            int spanStart = editableText.getSpanStart(xu3Var);
                            int spanEnd = editableText.getSpanEnd(xu3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                xu3VarArr = xu3VarArr2;
                                i = length2;
                                i2 = i12;
                                b = b3;
                                editableText.removeSpan(xu3Var);
                            } else {
                                b = b3;
                                if (jz6.y(uptimeMillis3 - xu3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                                    editableText.removeSpan(xu3Var);
                                    xu3VarArr = xu3VarArr2;
                                    i = length2;
                                    i2 = i12;
                                } else {
                                    long j5 = xu3Var.b;
                                    if (j5 <= 0) {
                                        j5 = xu3Var.a;
                                    }
                                    if (uptimeMillis3 >= j5 - 16) {
                                        if (!xu3Var.e) {
                                            xu3Var.e = z13;
                                            lt3 lt3Var = av3Var.h;
                                            if (lt3Var != null) {
                                                st3 st3Var2 = lt3Var.b;
                                                float[] fArr4 = st3Var2.H0;
                                                io ioVar = st3Var2.c0;
                                                if (ioVar == null || ioVar.c < 0.2f || !st3Var2.u(fArr4) || (layout = st3Var2.f.a.I0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                    xu3VarArr = xu3VarArr2;
                                                    i = length2;
                                                } else {
                                                    int lineForOffset = layout.getLineForOffset(spanStart);
                                                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                    float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                    xu3VarArr = xu3VarArr2;
                                                    wt3 wt3Var = st3Var2.x;
                                                    float f12 = primaryHorizontal + fArr4[b];
                                                    i = length2;
                                                    float lineTop = layout.getLineTop(lineForOffset) + fArr4[1];
                                                    float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr4[b];
                                                    float lineBottom = layout.getLineBottom(lineForOffset) + fArr4[1];
                                                    int i13 = ((int) (st3Var2.U * 2.5f)) + 2;
                                                    Random random = wt3Var.t;
                                                    int i14 = i13 + (random.nextFloat() < f11 ? (byte) 1 : b);
                                                    int i15 = b;
                                                    while (i15 < i14) {
                                                        wt3 wt3Var2 = wt3Var;
                                                        float max4 = (Math.max(1.0f, max3 - f12) * random.nextFloat()) + f12;
                                                        float z14 = pl4.z(lineBottom, lineTop, k09.f(random, 0.85f, 0.15f), lineTop);
                                                        float M3 = cn.M((random.nextFloat() * 7.0f) + 3.0f);
                                                        float f13 = lineTop;
                                                        double nextFloat = ((random.nextFloat() - f11) * 2.2f) - 1.5707963267948966d;
                                                        wt3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, k09.f(random, 0.55f, 0.45f), k09.f(random, f11, 0.55f));
                                                        i15++;
                                                        lineTop = f13;
                                                        wt3Var = wt3Var2;
                                                        i12 = i12;
                                                        f11 = 0.5f;
                                                    }
                                                }
                                                i2 = i12;
                                                i3 = 33;
                                                editableText.setSpan(xu3Var, spanStart, spanEnd, i3);
                                            }
                                        }
                                        xu3VarArr = xu3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                        i3 = i11;
                                        editableText.setSpan(xu3Var, spanStart, spanEnd, i3);
                                    } else {
                                        xu3VarArr = xu3VarArr2;
                                        i = length2;
                                        i2 = i12;
                                    }
                                    z12 = true;
                                }
                            }
                            i12 = i2 + 1;
                            b3 = b;
                            xu3VarArr2 = xu3VarArr;
                            length2 = i;
                            i11 = 33;
                            f11 = 0.5f;
                            z13 = true;
                        }
                        for (wu3 wu3Var : (wu3[]) editableText.getSpans(b3, editableText.length(), wu3.class)) {
                            if (wu3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(wu3Var);
                                int spanEnd2 = editableText.getSpanEnd(wu3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = wu3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(wu3Var, spanStart2, spanEnd2, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(wu3Var);
                            }
                        }
                        zu3 zu3Var = av3Var.j;
                        if (zu3Var == null || av3Var.m <= 0.0f || editableText.getSpanStart(zu3Var) < 0) {
                            z3 = false;
                            z4 = z12;
                        } else {
                            z3 = false;
                            editableText.setSpan(av3Var.j, 0, editableText.length(), 18);
                            z4 = true;
                        }
                        if (z4) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            av3Var.g = z3;
                            return;
                        }
                    }
                    yu3 yu3Var = yu3VarArr2[i10];
                    int spanStart3 = editableText.getSpanStart(yu3Var);
                    int spanEnd3 = editableText.getSpanEnd(yu3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        yu3VarArr = yu3VarArr2;
                        z5 = z6;
                        i4 = length;
                    } else {
                        z5 = z6;
                        i4 = length;
                        yu3VarArr = yu3VarArr2;
                        if (uptimeMillis3 < (Math.max(0, yu3Var.c - 1) * 22) + yu3Var.a + 320) {
                            editableText.setSpan(yu3Var, spanStart3, spanEnd3, 33);
                            z12 = z5;
                            i10++;
                            length = i4;
                            yu3VarArr2 = yu3VarArr;
                            z6 = z5;
                        }
                    }
                    editableText.removeSpan(yu3Var);
                    i10++;
                    length = i4;
                    yu3VarArr2 = yu3VarArr;
                    z6 = z5;
                }
                break;
            case 26:
                if (!((pv3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((pv3) this.b).a.size()) {
                        ov3 ov3Var = (ov3) ((pv3) this.b).a.get(i16);
                        if (ov3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            ov3Var.recycle();
                            ((pv3) this.b).a.remove(i16);
                            ((pv3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((pv3) this.b).a.isEmpty() && ((pv3) this.b).c.isEmpty()) {
                    ((pv3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((pv3) this.b).h = true;
                    return;
                }
            case 27:
                gx3 gx3Var = (gx3) this.b;
                gx3Var.M.clear();
                gx3Var.getNotificationCenter().k(v28.k5, new Object[0]);
                return;
            case 28:
                zo zoVar = (zo) this.b;
                zoVar.a(true);
                zoVar.invalidateSelf();
                return;
            default:
                py3 py3Var2 = (py3) this.b;
                py3Var2.x = null;
                py3Var2.drawableStateChanged();
                return;
        }
    }
}
