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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        st3[] st3VarArr;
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
                s1 s1Var = (s1) this.b;
                ni6 ni6Var = s1Var.x;
                if (ni6Var != null) {
                    CharacterStyle characterStyle = ni6Var.i;
                    final String url = characterStyle instanceof drc ? ((drc) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        s1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = s1Var.H;
                    final float f3 = s1Var.y;
                    if (s1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) s1Var.x.i;
                        jz0 i4 = le9.i(1, null, s1Var.getContext(), false);
                        i4.R = url;
                        i4.S = false;
                        CharSequence[] charSequenceArr = {on6.M0(2131747423, null), on6.M0(2131751726, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: m1
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i5) {
                                s1 s1Var2 = (s1) o1.this.b;
                                e eVar = s1Var2.L;
                                if (i5 == 0) {
                                    s1Var2.d(clickableSpan, staticLayout, f3);
                                    return;
                                }
                                if (i5 == 1) {
                                    String str = url;
                                    cm.g(str);
                                    if (cm.F3()) {
                                        if (str.startsWith("@")) {
                                            xv2.v(null, 2131743187, d51.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            xv2.v(null, 2131749047, d51.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            xv2.v(null, 2131748603, d51.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        i4.O = charSequenceArr;
                        i4.N = onClickListener;
                        i4.J0 = new n1(this, (byte) 0);
                        i4.show();
                    }
                    s1Var.x = null;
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
                mz mzVar = (mz) this.b;
                if (mzVar.R != this || (z = mzVar.Q)) {
                    return;
                }
                mzVar.R = null;
                if (!mzVar.W.a) {
                    mzVar.S = true;
                    return;
                }
                if (z) {
                    return;
                }
                mzVar.d.setVisibility(0);
                d42 d42Var = (d42) mzVar;
                d42Var.s1.setTranslationX(0.0f);
                d42Var.d.setTranslationY(d42Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                d42Var.V3 = animatorSet;
                j32 j32Var = d42Var.T3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(d42Var, j32Var, 0.0f, 400.0f));
                d42Var.V3.setDuration(400L);
                d42Var.V3.setStartDelay(20L);
                j32Var.getClass();
                j32Var.b(d42Var, 0.0f);
                d42Var.V3.start();
                j7b j7bVar = d42Var.U3;
                if (j7bVar != null) {
                    j7bVar.d();
                }
                j7b j7bVar2 = new j7b((Object) d42Var.d, (ls4) j7b.p, 0.0f);
                d42Var.U3 = j7bVar2;
                j7bVar2.m.a(d42Var.L0 ? 0.86f : 0.75f);
                d42Var.U3.m.b(350.0f);
                d42Var.U3.h();
                d42Var.H = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                d42Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(d42Var.f, uo.d, d42Var.h ? d42Var.n : 0));
                d42Var.y.setDuration(400L);
                d42Var.y.setStartDelay(20L);
                d42Var.y.setInterpolator(d42Var.I);
                ro roVar = new ro((int[]) null);
                d42Var.W3 = new hq1(d42Var, roVar, d42Var.x, (byte) 11);
                d42Var.U3.a(new ey0(d42Var, b));
                d42Var.y.addListener(new gz(d42Var, (byte) 2));
                roVar.d();
                v18.e().k(101, 512);
                d42Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                d42Var.F();
                d42Var.b.invalidate();
                ofFloat.addUpdateListener(new h22(d42Var, (byte) 1));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(i83.f);
                ofFloat.start();
                return;
            case 4:
                f30 f30Var = (f30) this.b;
                z30 z30Var = f30Var.H;
                if (MediaController.x().y0 != null) {
                    int i5 = z30Var.B2 + 1;
                    z30Var.B2 = i5;
                    if (i5 != 1) {
                        if (i5 != 2) {
                            MediaController.x().k0(true, 13.0f);
                            return;
                        } else {
                            MediaController.x().k0(true, 7.0f);
                            cm.g3(this, 2000L);
                            return;
                        }
                    }
                    f30Var.w = true;
                    z30Var.z2 = 1;
                    if (MediaController.x().G()) {
                        z30Var.N0();
                    } else if (z30Var.z2 == 1) {
                        cm.r(z30Var.G2);
                        z30Var.D2 = 0L;
                    }
                    MediaController.x().k0(true, 4.0f);
                    cm.g3(this, 2000L);
                    return;
                }
                return;
            case 5:
                z30 z30Var2 = (z30) this.b;
                b0d b0dVar = MediaController.x().m0;
                long U = b0dVar == null ? 0L : b0dVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    z30Var2.C2 = System.currentTimeMillis();
                    return;
                }
                float f4 = z30Var2.A2;
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - z30Var2.C2;
                z30Var2.C2 = currentTimeMillis;
                long j2 = currentTimeMillis - z30Var2.D2;
                int i6 = z30Var2.B2;
                float f5 = ((long) ((f4 * r1) + (((i6 == 1 ? 3L : i6 == 2 ? 6L : 12L) * j) - j))) / U;
                if (f5 < 0.0f) {
                    f5 = 0.0f;
                }
                z30Var2.A2 = f5;
                ug7 ug7Var = MediaController.x().y0;
                if (ug7Var != null && ug7Var.N3()) {
                    if (!MediaController.x().G()) {
                        MediaController.x().y0.b0 = z30Var2.A2;
                    }
                    z30Var2.R0(ug7Var, false);
                }
                if (z30Var2.z2 == 1 && z30Var2.B2 > 0 && MediaController.x().G()) {
                    if (j2 > 200 || z30Var2.A2 == 0.0f) {
                        z30Var2.D2 = currentTimeMillis;
                        MediaController.x().f0(MediaController.x().y0, f5);
                    }
                    if (z30Var2.B2 <= 0 || z30Var2.A2 <= 0.0f) {
                        return;
                    }
                    cm.g3(z30Var2.G2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.S = new cu6();
                usersSelectActivity.T = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.K = false;
                q80 q80Var = (q80) this.b;
                usersSelectActivity.W = q80Var.g0();
                usersSelectActivity.n = new l0(this, (byte) 25);
                q80Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                tj6 tj6Var = (tj6) this.b;
                jx3 jx3Var = tj6Var.c;
                j90 j90Var = tj6Var.a;
                if (tj6Var.H) {
                    if (tj6Var.x) {
                        tj6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        j90Var.d = currentAnimationTimeMillis;
                        j90Var.f = -1L;
                        j90Var.e = currentAnimationTimeMillis;
                        j90Var.g = 0.5f;
                    }
                    if ((j90Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > j90Var.f + j90Var.h) || !tj6Var.e()) {
                        tj6Var.H = false;
                        return;
                    }
                    if (tj6Var.y) {
                        tj6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        jx3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (j90Var.e == 0) {
                        cq4.i("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = j90Var.a(currentAnimationTimeMillis2);
                    long j3 = currentAnimationTimeMillis2 - j90Var.e;
                    j90Var.e = currentAnimationTimeMillis2;
                    tj6Var.J.scrollListBy((int) (j3 * ((a * 4.0f) + ((-4.0f) * a * a)) * j90Var.c));
                    WeakHashMap weakHashMap = c2d.a;
                    jx3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                ch0 ch0Var = (ch0) this.b;
                ah0 ah0Var = ch0Var.b;
                if (ah0Var == null) {
                    ah0Var = new ah0(ch0Var, b2);
                    ch0Var.b = ah0Var;
                }
                int i7 = ch0Var.c + 1;
                ch0Var.c = i7;
                ah0Var.b = i7;
                ch0Var.postDelayed(ah0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 9:
                for (Thread thread : em0.w.keySet()) {
                    if (!thread.isAlive()) {
                        em0.w.remove(thread);
                    }
                }
                if (em0.w.isEmpty()) {
                    em0.x = false;
                    return;
                } else {
                    cm.g3(((em0) this.b).p, 5000L);
                    return;
                }
            case 10:
                jz0 jz0Var = (jz0) this.b;
                if (jz0Var.J != this || (z2 = jz0Var.L)) {
                    return;
                }
                jz0Var.J = null;
                i83 i83Var = jz0Var.m0;
                if (z2) {
                    return;
                }
                jz0Var.b.setVisibility(0);
                jz0Var.e0();
                if (jz0Var.M) {
                    jz0Var.c.setLayerType(2, null);
                }
                boolean z7 = jz0Var.W0;
                ViewGroup viewGroup = jz0Var.b;
                if (z7) {
                    viewGroup.setTranslationX(cm.M(48.0f));
                    jz0Var.b.setAlpha(0.0f);
                    jz0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(cm.n, jz0Var.I())) + cm.M(10.0f) + jz0Var.J() + jz0Var.e);
                }
                jz0Var.a0();
                jz0Var.C0 = (byte) 1;
                ValueAnimator valueAnimator2 = jz0Var.D0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(jz0Var.E0, 1.0f);
                jz0Var.D0 = ofFloat2;
                ofFloat2.addUpdateListener(new xy0(jz0Var, (byte) 0));
                jz0Var.B0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(jz0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(jz0Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(jz0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new xy0(jz0Var, (byte) 1));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(jz0Var.b0, uo.d, jz0Var.q0 ? jz0Var.r0 : 0));
                arrayList.add(jz0Var.D0);
                jz0Var.y(arrayList, true);
                jz0Var.B0.playTogether(arrayList);
                boolean z8 = jz0Var.W0;
                AnimatorSet animatorSet3 = jz0Var.B0;
                if (z8) {
                    animatorSet3.setDuration(250L);
                    jz0Var.B0.setInterpolator(i83.f);
                } else {
                    animatorSet3.setDuration(jz0Var.l0);
                    jz0Var.B0.setInterpolator(i83Var);
                }
                jz0Var.B0.setStartDelay(jz0Var.y ? 0L : 20L);
                jz0Var.B0.setInterpolator(i83Var);
                jz0Var.N0.d();
                jz0Var.B0.addListener(new cz0(jz0Var, (byte) 0));
                if (jz0Var.M0) {
                    v18.e().k(101, 512);
                }
                jz0Var.B0.start();
                return;
            case 11:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (cm.q2(true)) {
                        if (g31.a) {
                            pj4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (g31.a) {
                        pj4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 12:
                qc1 qc1Var = (qc1) this.b;
                CameraView cameraView = qc1Var.d;
                if (cameraView == null || qc1Var.S || cameraView.getCameraSession() == null) {
                    return;
                }
                qc1Var.f.post(new rt0(this, (byte) 18));
                return;
            case 13:
                ed1 ed1Var = (ed1) this.b;
                ed1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                ed1Var.f.performHapticFeedback(0);
                Runnable runnable = ed1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 14:
                ke1 ke1Var = (ke1) this.b;
                pe1 pe1Var = ke1Var.f;
                if (pe1Var == null || ke1Var.e == null) {
                    return;
                }
                float[] fArr = ke1Var.h;
                float[] fArr2 = ke1Var.g;
                float width = pe1Var.getWidth();
                float height = pe1Var.getHeight();
                float f6 = Float.MAX_VALUE;
                float f7 = -3.4028235E38f;
                int i8 = 0;
                while (i8 < 4) {
                    ke1Var.d(pe1Var, i8 % 2 == 0 ? 0.0f : width, i8 < 2 ? 0.0f : height);
                    f6 = Math.min(f6, fArr2[1]);
                    f7 = Math.max(f7, fArr2[1]);
                    i8++;
                }
                float f8 = width / 2.0f;
                float f9 = height / 2.0f;
                float d = ke1Var.d(pe1Var, f8, f9);
                float f10 = fArr2[1];
                float d2 = ke1Var.d(pe1Var, width, f9) - d;
                float f11 = fArr2[1] - f10;
                float hypot = width <= 0.0f ? 1.0f : ((float) Math.hypot(d2, f11)) / f8;
                ke1.g(pe1Var, fArr);
                ke1Var.e.d(d, f10, f6, f7, (float) Math.toDegrees(Math.atan2(f11, d2)), hypot, pe1Var.getEditText().getPaint(), pe1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], pe1Var.getEditText().getLayout() != null ? pe1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = pe1Var.getParent();
                fe1 fe1Var = ke1Var.e;
                if (parent == null) {
                    fe1Var.e(null, null);
                } else {
                    fe1Var.e(pe1Var.x(-1), pe1Var.x(1));
                }
                ke1Var.e.postOnAnimation(this);
                return;
            case 15:
                pe1 pe1Var2 = (pe1) this.b;
                if (pe1Var2.isAttachedToWindow()) {
                    pe1Var2.z();
                    pe1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 16:
                d42 d42Var2 = (d42) this.b;
                if (d42Var2.F4 == this) {
                    d42Var2.F4 = null;
                    d42Var2.P0();
                    return;
                }
                return;
            case 17:
                i62 i62Var = (i62) this.b;
                if (i62Var.W) {
                    i62Var.R.clear();
                    i62Var.T.clear();
                    i62Var.U.clear();
                    i62Var.f();
                    return;
                }
                return;
            case 18:
                x82 x82Var = (x82) this.b;
                y82 y82Var = x82Var.T;
                if (y82Var.b0 == null || y82Var.c0) {
                    return;
                }
                int computeVerticalScrollOffset = y82Var.N.computeVerticalScrollOffset();
                boolean z9 = y82Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (x82Var.e() - x82Var.r) + x82Var.n;
                float max = Math.max(0.0f, (y82Var.T - Math.max(0, computeVerticalScrollOffset - y82Var.getListTopPadding())) - cm.M(52.0f));
                float max2 = Math.max(0.0f, ((y82Var.N.getMeasuredHeight() - (y82Var.T - computeVerticalScrollOffset)) - y82Var.getListTopPadding()) - cm.M(84.0f));
                float M = cm.M(32.0f);
                float M2 = (max >= M || computeVerticalScrollOffset <= y82Var.getListTopPadding()) ? max2 < M ? cm.M(6.0f) * (1.0f - (max2 / M)) : 0.0f : (-(1.0f - (max / M))) * cm.M(6.0f);
                int i9 = (int) M2;
                if (Math.abs(i9) > 0 && y82Var.N.canScrollVertically(i9) && (M2 <= 0.0f || !z9)) {
                    y82Var.T += M2;
                    y82Var.N.scrollBy(0, i9);
                    x82Var.invalidate();
                }
                x82Var.P = true;
                x82Var.postDelayed(this, 15L);
                return;
            case 19:
                y92 y92Var = (y92) this.b;
                o1 o1Var = y92Var.j1;
                d42 d42Var3 = y92Var.d;
                nx8 nx8Var = y92Var.v1;
                if (nx8Var != null) {
                    EditTextBoldCursor editField = nx8Var.getEditField();
                    if (y92Var.W || editField == null || !y92Var.V || y92Var.t1 || cm.D || cm.E || !d42Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    d42Var3.v(editField);
                    cm.r(o1Var);
                    cm.g3(o1Var, 100L);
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
                dl3 dl3Var = (dl3) this.b;
                dl3Var.r0.onDismiss(dl3Var.z0);
                return;
            case 23:
                cm.r(this);
                ns3 ns3Var = (ns3) this.b;
                if (ns3Var.r != 1 || ns3Var.s == null) {
                    return;
                }
                Editable text = ns3Var.f.a.I0.getText();
                boolean z10 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                boolean z11 = ns3Var.s.getRightMode() == 2;
                long j4 = ns3Var.v0;
                if (uptimeMillis2 - j4 >= 300) {
                    if (z11) {
                        if (!z10 || ns3Var.Y > j4) {
                            ns3Var.s.setRightMode(0);
                            ns3Var.v0 = uptimeMillis2;
                        }
                    } else if (z10 && uptimeMillis2 - ns3Var.Y > 1200 && uptimeMillis2 - ns3Var.u0 > 1200) {
                        ns3Var.s.setRightMode(2);
                        ns3Var.v0 = uptimeMillis2;
                    }
                }
                cm.g3(this, 50L);
                return;
            case 24:
                qs3 qs3Var = (qs3) this.b;
                qs3Var.m1 = false;
                if (qs3Var.isAttachedToWindow() && qs3Var.getVisibility() == 0) {
                    qs3Var.invalidate();
                    qs3Var.m1 = true;
                    qs3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                vt3 vt3Var = (vt3) this.b;
                TextView textView = vt3Var.a;
                Editable editableText = textView.getEditableText();
                if (editableText == null) {
                    vt3Var.g = false;
                    return;
                }
                long uptimeMillis3 = SystemClock.uptimeMillis();
                tt3[] tt3VarArr = (tt3[]) editableText.getSpans(0, editableText.length(), tt3.class);
                int length = tt3VarArr.length;
                int i10 = 0;
                boolean z12 = false;
                while (true) {
                    int i11 = 33;
                    if (i10 >= length) {
                        boolean z13 = z6;
                        float f12 = 0.5f;
                        st3[] st3VarArr2 = (st3[]) editableText.getSpans(0, editableText.length(), st3.class);
                        int length2 = st3VarArr2.length;
                        int i12 = 0;
                        while (i12 < length2) {
                            st3 st3Var = st3VarArr2[i12];
                            int spanStart = editableText.getSpanStart(st3Var);
                            int spanEnd = editableText.getSpanEnd(st3Var);
                            if (spanStart < 0 || spanEnd <= spanStart) {
                                st3VarArr = st3VarArr2;
                                i = length2;
                                i2 = i12;
                                f = f2;
                                editableText.removeSpan(st3Var);
                            } else if (ny6.x(uptimeMillis3 - st3Var.a, 750.0f, 1.0f, f2) >= 1.0f) {
                                editableText.removeSpan(st3Var);
                                st3VarArr = st3VarArr2;
                                i = length2;
                                i2 = i12;
                                f = f2;
                            } else {
                                long j5 = st3Var.b;
                                if (j5 <= 0) {
                                    j5 = st3Var.a;
                                }
                                if (uptimeMillis3 >= j5 - 16) {
                                    if (!st3Var.e) {
                                        st3Var.e = z13;
                                        gs3 gs3Var = vt3Var.h;
                                        if (gs3Var != null) {
                                            ns3 ns3Var2 = gs3Var.b;
                                            float[] fArr3 = ns3Var2.H0;
                                            hn hnVar = ns3Var2.c0;
                                            if (hnVar == null || hnVar.c < 0.2f || !ns3Var2.u(fArr3) || (layout = ns3Var2.f.a.I0.getLayout()) == null || spanEnd > layout.getText().length()) {
                                                st3VarArr = st3VarArr2;
                                                i = length2;
                                                i2 = i12;
                                                f = f2;
                                            } else {
                                                int lineForOffset = layout.getLineForOffset(spanStart);
                                                f = f2;
                                                float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                                float primaryHorizontal2 = layout.getLineForOffset(spanEnd) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd) : layout.getLineRight(lineForOffset);
                                                st3VarArr = st3VarArr2;
                                                rs3 rs3Var = ns3Var2.x;
                                                float f13 = primaryHorizontal + fArr3[0];
                                                i = length2;
                                                float lineTop = layout.getLineTop(lineForOffset) + fArr3[1];
                                                float max3 = Math.max(primaryHorizontal, primaryHorizontal2) + fArr3[0];
                                                float lineBottom = layout.getLineBottom(lineForOffset) + fArr3[1];
                                                int i13 = ((int) (ns3Var2.U * 2.5f)) + 2;
                                                Random random = rs3Var.t;
                                                int i14 = i13 + (random.nextFloat() < f12 ? 1 : 0);
                                                int i15 = 0;
                                                while (i15 < i14) {
                                                    rs3 rs3Var2 = rs3Var;
                                                    float max4 = (Math.max(1.0f, max3 - f13) * random.nextFloat()) + f13;
                                                    float z14 = nk4.z(lineBottom, lineTop, wz8.e(random, 0.85f, 0.15f), lineTop);
                                                    float M3 = cm.M((random.nextFloat() * 7.0f) + 3.0f);
                                                    double nextFloat = ((random.nextFloat() - f12) * 2.2f) - 1.5707963267948966d;
                                                    rs3Var2.j(max4, z14, ((float) Math.cos(nextFloat)) * M3, ((float) Math.sin(nextFloat)) * M3, wz8.e(random, 0.55f, 0.45f), wz8.e(random, f12, 0.55f));
                                                    i15++;
                                                    lineTop = lineTop;
                                                    rs3Var = rs3Var2;
                                                    i12 = i12;
                                                    f12 = 0.5f;
                                                }
                                                i2 = i12;
                                            }
                                            i3 = 33;
                                            editableText.setSpan(st3Var, spanStart, spanEnd, i3);
                                        }
                                    }
                                    st3VarArr = st3VarArr2;
                                    i = length2;
                                    i2 = i12;
                                    f = f2;
                                    i3 = i11;
                                    editableText.setSpan(st3Var, spanStart, spanEnd, i3);
                                } else {
                                    st3VarArr = st3VarArr2;
                                    i = length2;
                                    i2 = i12;
                                    f = f2;
                                }
                                z12 = true;
                            }
                            i12 = i2 + 1;
                            st3VarArr2 = st3VarArr;
                            length2 = i;
                            f2 = f;
                            i11 = 33;
                            z13 = true;
                            f12 = 0.5f;
                        }
                        float f14 = f2;
                        for (rt3 rt3Var : (rt3[]) editableText.getSpans(0, editableText.length(), rt3.class)) {
                            if (rt3Var.a != 0) {
                                int spanStart2 = editableText.getSpanStart(rt3Var);
                                int spanEnd2 = editableText.getSpanEnd(rt3Var);
                                if (spanStart2 >= 0 && spanEnd2 > spanStart2) {
                                    long j6 = rt3Var.a;
                                    if (j6 == 0 || uptimeMillis3 < j6 + 300) {
                                        editableText.setSpan(rt3Var, spanStart2, spanEnd2, 33);
                                        z12 = true;
                                    }
                                }
                                editableText.removeSpan(rt3Var);
                            }
                        }
                        ut3 ut3Var = vt3Var.j;
                        if (ut3Var == null || vt3Var.m <= f14 || editableText.getSpanStart(ut3Var) < 0) {
                            z3 = false;
                            z4 = z12;
                        } else {
                            z3 = false;
                            editableText.setSpan(vt3Var.j, 0, editableText.length(), 18);
                            z4 = true;
                        }
                        if (z4) {
                            textView.postOnAnimation(this);
                            return;
                        } else {
                            vt3Var.g = z3;
                            return;
                        }
                    }
                    tt3 tt3Var = tt3VarArr[i10];
                    int spanStart3 = editableText.getSpanStart(tt3Var);
                    int spanEnd3 = editableText.getSpanEnd(tt3Var);
                    if (spanStart3 < 0 || spanEnd3 <= spanStart3) {
                        z5 = z6;
                    } else {
                        z5 = z6;
                        if (uptimeMillis3 < (Math.max((int) b2, tt3Var.c - 1) * 22) + tt3Var.a + 320) {
                            editableText.setSpan(tt3Var, spanStart3, spanEnd3, 33);
                            z12 = z5;
                            i10++;
                            z6 = z5;
                            b2 = 0;
                        }
                    }
                    editableText.removeSpan(tt3Var);
                    i10++;
                    z6 = z5;
                    b2 = 0;
                }
                break;
            case 26:
                if (!((ku3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((ku3) this.b).a.size()) {
                        ju3 ju3Var = (ju3) ((ku3) this.b).a.get(i16);
                        if (ju3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            ju3Var.recycle();
                            ((ku3) this.b).a.remove(i16);
                            ((ku3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((ku3) this.b).a.isEmpty() && ((ku3) this.b).c.isEmpty()) {
                    ((ku3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((ku3) this.b).h = true;
                    return;
                }
            case 27:
                bw3 bw3Var = (bw3) this.b;
                bw3Var.M.clear();
                bw3Var.getNotificationCenter().k(v18.g5, new Object[0]);
                return;
            case 28:
                yn ynVar = (yn) this.b;
                ynVar.a(true);
                ynVar.invalidateSelf();
                return;
            default:
                jx3 jx3Var2 = (jx3) this.b;
                jx3Var2.x = null;
                jx3Var2.drawableStateChanged();
                return;
        }
    }
}
