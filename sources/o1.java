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
import android.util.Log;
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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        boolean z;
        boolean z2;
        int i;
        dq3[] dq3VarArr;
        int i2;
        Layout layout;
        long j;
        gq3 gq3Var = (gq3) this.b;
        TextView textView = gq3Var.a;
        Editable editableText = textView.getEditableText();
        int i3 = 0;
        if (editableText == null) {
            gq3Var.g = false;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        eq3[] eq3VarArr = (eq3[]) editableText.getSpans(0, editableText.length(), eq3.class);
        int length = eq3VarArr.length;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < length) {
            eq3 eq3Var = eq3VarArr[i4];
            int spanStart = editableText.getSpanStart(eq3Var);
            int spanEnd = editableText.getSpanEnd(eq3Var);
            if (spanStart < 0 || spanEnd <= spanStart) {
                j = uptimeMillis;
            } else {
                j = uptimeMillis;
                if (j < (Math.max(0, eq3Var.c - 1) * 22) + eq3Var.a + 320) {
                    editableText.setSpan(eq3Var, spanStart, spanEnd, 33);
                    z3 = true;
                    i4++;
                    uptimeMillis = j;
                }
            }
            editableText.removeSpan(eq3Var);
            i4++;
            uptimeMillis = j;
        }
        long j2 = uptimeMillis;
        boolean z4 = true;
        dq3[] dq3VarArr2 = (dq3[]) editableText.getSpans(0, editableText.length(), dq3.class);
        int i5 = 0;
        for (int length2 = dq3VarArr2.length; i5 < length2; length2 = i2) {
            dq3 dq3Var = dq3VarArr2[i5];
            int spanStart2 = editableText.getSpanStart(dq3Var);
            int spanEnd2 = editableText.getSpanEnd(dq3Var);
            if (spanStart2 < 0 || spanEnd2 <= spanStart2) {
                i = i3;
                dq3VarArr = dq3VarArr2;
                i2 = length2;
                editableText.removeSpan(dq3Var);
            } else if (zo6.z(j2 - dq3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                editableText.removeSpan(dq3Var);
                i = i3;
                dq3VarArr = dq3VarArr2;
                i2 = length2;
            } else {
                long j3 = dq3Var.b;
                if (j3 <= 0) {
                    j3 = dq3Var.a;
                }
                if (j2 >= j3 - 16) {
                    if (dq3Var.e) {
                        i = i3;
                        dq3VarArr = dq3VarArr2;
                        i2 = length2;
                    } else {
                        dq3Var.e = z4;
                        qo3 qo3Var = gq3Var.h;
                        if (qo3Var != null) {
                            xo3 xo3Var = qo3Var.b;
                            float[] fArr = xo3Var.H0;
                            un unVar = xo3Var.c0;
                            if (unVar != null && unVar.c >= 0.2f && xo3Var.v(fArr) && (layout = xo3Var.f.a.I0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                int lineForOffset = layout.getLineForOffset(spanStart2);
                                i = i3;
                                float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                float primaryHorizontal2 = layout.getLineForOffset(spanEnd2) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd2) : layout.getLineRight(lineForOffset);
                                dq3VarArr = dq3VarArr2;
                                bp3 bp3Var = xo3Var.x;
                                float f = primaryHorizontal + fArr[i];
                                i2 = length2;
                                z4 = true;
                                float lineTop = layout.getLineTop(lineForOffset) + fArr[1];
                                float max = Math.max(primaryHorizontal, primaryHorizontal2) + fArr[i];
                                float lineBottom = layout.getLineBottom(lineForOffset) + fArr[1];
                                int i6 = ((int) (xo3Var.U * 2.5f)) + 2;
                                Random random = bp3Var.t;
                                float f2 = 0.5f;
                                int i7 = i6 + (random.nextFloat() < 0.5f ? 1 : i);
                                int i8 = i;
                                while (i8 < i7) {
                                    float f3 = f2;
                                    float f4 = max;
                                    float max2 = (Math.max(1.0f, max - f) * random.nextFloat()) + f;
                                    float A = of4.A(lineBottom, lineTop, qp8.f(random, 0.85f, 0.15f), lineTop);
                                    float M = pm.M((random.nextFloat() * 7.0f) + 3.0f);
                                    bp3 bp3Var2 = bp3Var;
                                    double nextFloat = ((random.nextFloat() - f3) * 2.2f) - 1.5707963267948966d;
                                    bp3Var2.j(max2, A, ((float) Math.cos(nextFloat)) * M, ((float) Math.sin(nextFloat)) * M, qp8.f(random, 0.55f, 0.45f), qp8.f(random, f3, 0.55f));
                                    i8++;
                                    f2 = f3;
                                    bp3Var = bp3Var2;
                                    max = f4;
                                }
                            }
                        }
                        i = i3;
                        dq3VarArr = dq3VarArr2;
                        i2 = length2;
                        z4 = true;
                    }
                    editableText.setSpan(dq3Var, spanStart2, spanEnd2, 33);
                } else {
                    i = i3;
                    dq3VarArr = dq3VarArr2;
                    i2 = length2;
                }
                z3 = z4;
            }
            i5++;
            i3 = i;
            dq3VarArr2 = dq3VarArr;
        }
        for (cq3 cq3Var : (cq3[]) editableText.getSpans(i3, editableText.length(), cq3.class)) {
            if (cq3Var.a != 0) {
                int spanStart3 = editableText.getSpanStart(cq3Var);
                int spanEnd3 = editableText.getSpanEnd(cq3Var);
                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                    long j4 = cq3Var.a;
                    if (j4 == 0 || j2 < j4 + 300) {
                        editableText.setSpan(cq3Var, spanStart3, spanEnd3, 33);
                        z3 = z4;
                    }
                }
                editableText.removeSpan(cq3Var);
            }
        }
        fq3 fq3Var = gq3Var.j;
        if (fq3Var == null || gq3Var.m <= 0.0f || editableText.getSpanStart(fq3Var) < 0) {
            z = false;
            z2 = z3;
        } else {
            z = false;
            editableText.setSpan(gq3Var.j, 0, editableText.length(), 18);
            z2 = z4;
        }
        if (z2) {
            textView.postOnAnimation(this);
        } else {
            gq3Var.g = z;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        vm vmVar;
        boolean z2;
        float f;
        float f2;
        float hypot;
        float f3;
        float f4;
        int M;
        int i;
        byte b;
        long j;
        int i2;
        byte b2 = 4;
        char c = 2;
        byte b3 = 0;
        switch (this.a) {
            case 0:
                s1 s1Var = (s1) this.b;
                ba6 ba6Var = s1Var.x;
                if (ba6Var != null) {
                    CharacterStyle characterStyle = ba6Var.i;
                    final String url = characterStyle instanceof eff ? ((eff) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        s1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = s1Var.H;
                    final float f5 = s1Var.y;
                    if (s1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) s1Var.x.i;
                        sy0 g = dd8.g(1, null, s1Var.getContext(), false);
                        g.R = url;
                        g.S = false;
                        CharSequence[] charSequenceArr = {rf6.M0(2131747349, null), rf6.M0(2131751690, null)};
                        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: m1
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i3) {
                                s1 s1Var2 = (s1) o1.this.b;
                                e eVar = s1Var2.L;
                                if (i3 == 0) {
                                    s1Var2.d(clickableSpan, staticLayout, f5);
                                    return;
                                }
                                if (i3 == 1) {
                                    String str = url;
                                    pm.g(str);
                                    if (pm.H3()) {
                                        if (str.startsWith("@")) {
                                            os2.v(null, 2131743078, j41.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            os2.v(null, 2131749004, j41.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            os2.v(null, 2131748557, j41.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        g.O = charSequenceArr;
                        g.N = onClickListener;
                        g.J0 = new n1(this, (byte) 0);
                        g.show();
                    }
                    s1Var.x = null;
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
                tz tzVar = (tz) this.b;
                if (tzVar.R != this || (z = tzVar.Q)) {
                    return;
                }
                tzVar.R = null;
                if (!tzVar.W.a) {
                    tzVar.S = true;
                    return;
                }
                if (z) {
                    return;
                }
                tzVar.d.setVisibility(0);
                s12 s12Var = (s12) tzVar;
                s12Var.s1.setTranslationX(0.0f);
                s12Var.d.setTranslationY(s12Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                s12Var.V3 = animatorSet;
                a12 a12Var = s12Var.T3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(s12Var, a12Var, 0.0f, 400.0f));
                s12Var.V3.setDuration(400L);
                s12Var.V3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                a12Var.getClass();
                a12Var.a(s12Var, valueOf);
                s12Var.V3.start();
                ata ataVar = s12Var.U3;
                if (ataVar != null) {
                    ataVar.d();
                }
                ata ataVar2 = new ata((Object) s12Var.d, (bn4) ata.p, 0.0f);
                s12Var.U3 = ataVar2;
                ataVar2.m.a(s12Var.L0 ? 0.86f : 0.75f);
                s12Var.U3.m.b(350.0f);
                s12Var.U3.h();
                s12Var.H = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                s12Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(s12Var.f, hp.d, s12Var.h ? s12Var.n : 0));
                s12Var.y.setDuration(400L);
                s12Var.y.setStartDelay(20L);
                s12Var.y.setInterpolator(s12Var.I);
                ep epVar = new ep((int[]) null);
                s12Var.W3 = new qo1((Object) s12Var, (Object) epVar, (Object) s12Var.x, (byte) 12);
                s12Var.U3.a(new nx0(s12Var, b2));
                s12Var.y.addListener(new nz(s12Var, (byte) 2));
                epVar.d();
                ws7.e().k(101, 512);
                s12Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                s12Var.F();
                s12Var.b.invalidate();
                ofFloat.addUpdateListener(new zz1(s12Var, r11));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(t43.f);
                ofFloat.start();
                return;
            case 4:
                k30 k30Var = (k30) this.b;
                e40 e40Var = k30Var.H;
                if (MediaController.x().y0 != null) {
                    int i3 = e40Var.B2 + 1;
                    e40Var.B2 = i3;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            MediaController.x().k0(true, 13.0f);
                            return;
                        } else {
                            MediaController.x().k0(true, 7.0f);
                            pm.i3(this, 2000L);
                            return;
                        }
                    }
                    k30Var.w = true;
                    e40Var.z2 = 1;
                    if (MediaController.x().G()) {
                        e40Var.O0();
                    } else if (e40Var.z2 == 1) {
                        pm.r(e40Var.G2);
                        e40Var.D2 = 0L;
                    }
                    MediaController.x().k0(true, 4.0f);
                    pm.i3(this, 2000L);
                    return;
                }
                return;
            case 5:
                e40 e40Var2 = (e40) this.b;
                bof bofVar = MediaController.x().m0;
                long U = bofVar == null ? 0L : bofVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    e40Var2.C2 = System.currentTimeMillis();
                    return;
                }
                float f6 = e40Var2.A2;
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = currentTimeMillis - e40Var2.C2;
                e40Var2.C2 = currentTimeMillis;
                long j3 = currentTimeMillis - e40Var2.D2;
                int i4 = e40Var2.B2;
                float f7 = ((long) ((f6 * r1) + (((i4 == 1 ? 3L : i4 == 2 ? 6L : 12L) * j2) - j2))) / U;
                if (f7 < 0.0f) {
                    f7 = 0.0f;
                }
                e40Var2.A2 = f7;
                z77 z77Var = MediaController.x().y0;
                if (z77Var != null && z77Var.W3()) {
                    if (!MediaController.x().G()) {
                        MediaController.x().y0.b0 = e40Var2.A2;
                    }
                    e40Var2.S0(z77Var, false);
                }
                if (e40Var2.z2 == 1 && e40Var2.B2 > 0 && MediaController.x().G()) {
                    if (j3 > 200 || e40Var2.A2 == 0.0f) {
                        e40Var2.D2 = currentTimeMillis;
                        MediaController.x().f0(MediaController.x().y0, f7);
                    }
                    if (e40Var2.B2 <= 0 || e40Var2.A2 <= 0.0f) {
                        return;
                    }
                    pm.i3(e40Var2.G2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.S = new bm6();
                usersSelectActivity.T = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.K = false;
                t80 t80Var = (t80) this.b;
                usersSelectActivity.W = t80Var.e0();
                usersSelectActivity.n = new l0(this, (byte) 27);
                t80Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                hb6 hb6Var = (hb6) this.b;
                vt3 vt3Var = hb6Var.c;
                m90 m90Var = hb6Var.a;
                if (hb6Var.H) {
                    if (hb6Var.x) {
                        hb6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        m90Var.d = currentAnimationTimeMillis;
                        m90Var.f = -1L;
                        m90Var.e = currentAnimationTimeMillis;
                        m90Var.g = 0.5f;
                    }
                    if ((m90Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > m90Var.f + m90Var.h) || !hb6Var.e()) {
                        hb6Var.H = false;
                        return;
                    }
                    if (hb6Var.y) {
                        hb6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        vt3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (m90Var.e == 0) {
                        tk4.h("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = m90Var.a(currentAnimationTimeMillis2);
                    long j4 = currentAnimationTimeMillis2 - m90Var.e;
                    m90Var.e = currentAnimationTimeMillis2;
                    hb6Var.J.scrollListBy((int) (j4 * ((a * 4.0f) + ((-4.0f) * a * a)) * m90Var.c));
                    WeakHashMap weakHashMap = fqf.a;
                    vt3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                b62 b62Var = (b62) this.b;
                pm.i3(b62Var.H, 1000L);
                pwb pwbVar = b62Var.n;
                if (pwbVar == null || pwbVar.document_id.isEmpty() || b62Var.x != 1.0f) {
                    return;
                }
                if (b62Var.y || ((vmVar = b62Var.b.k) != null && vmVar.B())) {
                    int i5 = b62Var.w + 1;
                    b62Var.w = i5;
                    b62Var.s++;
                    if (i5 > pwbVar.document_id.size() - 1) {
                        b62Var.w = 0;
                    }
                    int i6 = b62Var.s;
                    int[][] iArr = ld0.i0;
                    if (i6 > 6) {
                        b62Var.s = 0;
                    }
                    en enVar = new en(4, b62Var.r, pwbVar.document_id.get(b62Var.w).longValue());
                    b62Var.a = enVar;
                    b62Var.d.setAnimatedEmojiDrawable(enVar);
                    int[] iArr2 = iArr[b62Var.s];
                    int i7 = iArr2[0];
                    int i8 = iArr2[1];
                    int i9 = iArr2[2];
                    int i10 = iArr2[3];
                    g65 g65Var = new g65();
                    b62Var.f = g65Var;
                    g65Var.d(i7, i8, i9, i10);
                    b62Var.x = 0.0f;
                    b62Var.b();
                    b62Var.invalidate();
                    return;
                }
                return;
            case 9:
                bh0 bh0Var = (bh0) this.b;
                zg0 zg0Var = bh0Var.b;
                if (zg0Var == null) {
                    zg0Var = new zg0(bh0Var, b3);
                    bh0Var.b = zg0Var;
                }
                int i11 = bh0Var.c + 1;
                bh0Var.c = i11;
                zg0Var.b = i11;
                bh0Var.postDelayed(zg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 10:
                for (Thread thread : zl0.w.keySet()) {
                    if (!thread.isAlive()) {
                        zl0.w.remove(thread);
                    }
                }
                if (zl0.w.isEmpty()) {
                    zl0.x = false;
                    return;
                } else {
                    pm.i3(((zl0) this.b).p, 5000L);
                    return;
                }
            case 11:
                sy0 sy0Var = (sy0) this.b;
                if (sy0Var.J != this || (z2 = sy0Var.L)) {
                    return;
                }
                sy0Var.J = null;
                t43 t43Var = sy0Var.m0;
                if (z2) {
                    return;
                }
                sy0Var.b.setVisibility(0);
                sy0Var.f0();
                if (sy0Var.M) {
                    sy0Var.c.setLayerType(2, null);
                }
                boolean z3 = sy0Var.W0;
                ViewGroup viewGroup = sy0Var.b;
                if (z3) {
                    viewGroup.setTranslationX(pm.M(48.0f));
                    sy0Var.b.setAlpha(0.0f);
                    sy0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(pm.n, sy0Var.I())) + pm.M(10.0f) + sy0Var.K() + sy0Var.e);
                }
                sy0Var.b0();
                sy0Var.C0 = (byte) 1;
                ValueAnimator valueAnimator2 = sy0Var.D0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(sy0Var.E0, 1.0f);
                sy0Var.D0 = ofFloat2;
                ofFloat2.addUpdateListener(new gy0(sy0Var, (byte) 0));
                sy0Var.B0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(sy0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(sy0Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(sy0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new gy0(sy0Var, (byte) 1));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(sy0Var.b0, hp.d, sy0Var.q0 ? sy0Var.r0 : 0));
                arrayList.add(sy0Var.D0);
                sy0Var.y(arrayList, true);
                sy0Var.B0.playTogether(arrayList);
                boolean z4 = sy0Var.W0;
                AnimatorSet animatorSet3 = sy0Var.B0;
                if (z4) {
                    animatorSet3.setDuration(250L);
                    sy0Var.B0.setInterpolator(t43.f);
                } else {
                    animatorSet3.setDuration(sy0Var.l0);
                    sy0Var.B0.setInterpolator(t43Var);
                }
                sy0Var.B0.setStartDelay(sy0Var.y ? 0L : 20L);
                sy0Var.B0.setInterpolator(t43Var);
                sy0Var.N0.d();
                sy0Var.B0.addListener(new ly0(sy0Var, (byte) 0));
                if (sy0Var.M0) {
                    ws7.e().k(101, 512);
                }
                sy0Var.B0.start();
                return;
            case 12:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (pm.r2(true)) {
                        if (n21.a) {
                            qe4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (n21.a) {
                        qe4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 13:
                nb1 nb1Var = (nb1) this.b;
                CameraView cameraView = nb1Var.d;
                if (cameraView == null || nb1Var.S || cameraView.getCameraSession() == null) {
                    return;
                }
                nb1Var.f.post(new ct0(this, (byte) 20));
                return;
            case 14:
                bc1 bc1Var = (bc1) this.b;
                bc1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                bc1Var.f.performHapticFeedback(0);
                Runnable runnable = bc1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                int i12 = 2;
                hd1 hd1Var = (hd1) this.b;
                md1 md1Var = hd1Var.f;
                if (md1Var == null || hd1Var.e == null) {
                    return;
                }
                float[] fArr = hd1Var.h;
                float[] fArr2 = hd1Var.g;
                float width = md1Var.getWidth();
                float height = md1Var.getHeight();
                float f8 = Float.MAX_VALUE;
                float f9 = -3.4028235E38f;
                int i13 = 0;
                while (i13 < 4) {
                    hd1Var.d(md1Var, i13 % 2 == 0 ? 0.0f : width, i13 < i12 ? 0.0f : height);
                    f8 = Math.min(f8, fArr2[1]);
                    f9 = Math.max(f9, fArr2[1]);
                    i13++;
                    i12 = 2;
                }
                float f10 = width / 2.0f;
                float f11 = height / 2.0f;
                float d = hd1Var.d(md1Var, f10, f11);
                float f12 = fArr2[1];
                float d2 = hd1Var.d(md1Var, width, f11) - d;
                float f13 = fArr2[1] - f12;
                if (width <= 0.0f) {
                    f = f8;
                    f2 = f9;
                    hypot = 1.0f;
                } else {
                    f = f8;
                    f2 = f9;
                    hypot = ((float) Math.hypot(d2, f13)) / f10;
                }
                hd1.g(md1Var, fArr);
                hd1Var.e.d(d, f12, f, f2, (float) Math.toDegrees(Math.atan2(f13, d2)), hypot, md1Var.getEditText().getPaint(), md1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], md1Var.getEditText().getLayout() != null ? md1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = md1Var.getParent();
                cd1 cd1Var = hd1Var.e;
                if (parent == null) {
                    cd1Var.e(null, null);
                } else {
                    cd1Var.e(md1Var.x(-1), md1Var.x(1));
                }
                hd1Var.e.postOnAnimation(this);
                return;
            case 16:
                md1 md1Var2 = (md1) this.b;
                if (md1Var2.isAttachedToWindow()) {
                    md1Var2.z();
                    md1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                s12 s12Var2 = (s12) this.b;
                if (s12Var2.F4 == this) {
                    s12Var2.F4 = null;
                    s12Var2.P0();
                    return;
                }
                return;
            case 18:
                x32 x32Var = (x32) this.b;
                if (x32Var.W) {
                    x32Var.R.clear();
                    x32Var.T.clear();
                    x32Var.U.clear();
                    x32Var.f();
                    return;
                }
                return;
            case 19:
                j62 j62Var = (j62) this.b;
                k62 k62Var = j62Var.T;
                if (k62Var.b0 == null || k62Var.c0) {
                    return;
                }
                int computeVerticalScrollOffset = k62Var.N.computeVerticalScrollOffset();
                boolean z5 = k62Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (j62Var.e() - j62Var.r) + j62Var.n;
                float max = Math.max(0.0f, (k62Var.T - Math.max(0, computeVerticalScrollOffset - k62Var.getListTopPadding())) - pm.M(52.0f));
                float max2 = Math.max(0.0f, ((k62Var.N.getMeasuredHeight() - (k62Var.T - computeVerticalScrollOffset)) - k62Var.getListTopPadding()) - pm.M(84.0f));
                float M2 = pm.M(32.0f);
                if (max < M2 && computeVerticalScrollOffset > k62Var.getListTopPadding()) {
                    f4 = -(1.0f - (max / M2));
                    M = pm.M(6.0f);
                } else {
                    if (max2 >= M2) {
                        f3 = 0.0f;
                        i = (int) f3;
                        if (Math.abs(i) > 0 && k62Var.N.canScrollVertically(i) && (f3 <= 0.0f || !z5)) {
                            k62Var.T += f3;
                            k62Var.N.scrollBy(0, i);
                            j62Var.invalidate();
                        }
                        j62Var.P = true;
                        j62Var.postDelayed(this, 15L);
                        return;
                    }
                    f4 = 1.0f - (max2 / M2);
                    M = pm.M(6.0f);
                }
                f3 = f4 * M;
                i = (int) f3;
                if (Math.abs(i) > 0) {
                    k62Var.T += f3;
                    k62Var.N.scrollBy(0, i);
                    j62Var.invalidate();
                }
                j62Var.P = true;
                j62Var.postDelayed(this, 15L);
                return;
            case 20:
                i72 i72Var = (i72) this.b;
                o1 o1Var = i72Var.j1;
                s12 s12Var3 = i72Var.d;
                in8 in8Var = i72Var.v1;
                if (in8Var != null) {
                    EditTextBoldCursor editField = in8Var.getEditField();
                    if (i72Var.W || editField == null || !i72Var.V || i72Var.t1 || pm.D || pm.E || !s12Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    s12Var3.v(editField);
                    pm.r(o1Var);
                    pm.i3(o1Var, 100L);
                    return;
                }
                return;
            case 21:
                ed2 ed2Var = (ed2) this.b;
                bm6 bm6Var = ed2Var.P;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                int i14 = 0;
                boolean z6 = false;
                while (i14 < bm6Var.m()) {
                    long j5 = bm6Var.j(i14);
                    char c2 = c;
                    int i15 = i14;
                    if (uptimeMillis2 - ((xyb) bm6Var.f(j5)).lastSpeakTime >= 500) {
                        bm6Var.l(j5);
                        l5 l5Var = ed2Var.C;
                        if (j5 > 0) {
                            s8d b22 = gg7.w1(l5Var.a).b2(Long.valueOf(j5));
                            StringBuilder o = qp8.o(j5, "remove from speaking ", " ");
                            o.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o.toString());
                            b = b3;
                            j = uptimeMillis2;
                        } else {
                            b = b3;
                            j = uptimeMillis2;
                            iqb O0 = gg7.w1(l5Var.a).O0(Long.valueOf(-j5));
                            StringBuilder o2 = qp8.o(j5, "remove from speaking ", " ");
                            o2.append(O0 == null ? null : O0.title);
                            Log.d("GroupCall", o2.toString());
                        }
                        i2 = i15 - 1;
                        z6 = true;
                    } else {
                        b = b3;
                        j = uptimeMillis2;
                        i2 = i15;
                    }
                    i14 = i2 + 1;
                    uptimeMillis2 = j;
                    c = c2;
                    b3 = b;
                }
                byte b4 = b3;
                char c3 = c;
                if (bm6Var.m() > 0) {
                    pm.i3(ed2Var.Q, 550L);
                }
                if (z6) {
                    ws7 f14 = ws7.f(ed2Var.C.a);
                    Long valueOf2 = Long.valueOf(ed2Var.c);
                    Long valueOf3 = Long.valueOf(ed2Var.b.id);
                    Object[] objArr = new Object[3];
                    objArr[b4] = valueOf2;
                    objArr[1] = valueOf3;
                    objArr[c3] = Boolean.FALSE;
                    f14.k(ws7.z2, objArr);
                    return;
                }
                return;
            case 22:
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
            case 23:
                ContactsActivity contactsActivity = (ContactsActivity) this.b;
                contactsActivity.b.Z();
                contactsActivity.j0 = false;
                return;
            case 24:
                nh3 nh3Var = (nh3) this.b;
                nh3Var.r0.onDismiss(nh3Var.z0);
                return;
            case 25:
                pm.r(this);
                xo3 xo3Var = (xo3) this.b;
                if (xo3Var.r != 1 || xo3Var.s == null) {
                    return;
                }
                Editable text = xo3Var.f.a.I0.getText();
                boolean z7 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis3 = SystemClock.uptimeMillis();
                r11 = xo3Var.s.getRightMode() != 2 ? (byte) 0 : (byte) 1;
                long j6 = xo3Var.v0;
                if (uptimeMillis3 - j6 >= 300) {
                    if (r11 == 0) {
                        if (z7 && uptimeMillis3 - xo3Var.Y > 1200 && uptimeMillis3 - xo3Var.u0 > 1200) {
                            xo3Var.s.setRightMode(2);
                            xo3Var.v0 = uptimeMillis3;
                        }
                    } else if (!z7 || xo3Var.Y > j6) {
                        xo3Var.s.setRightMode(0);
                        xo3Var.v0 = uptimeMillis3;
                    }
                }
                pm.i3(this, 50L);
                return;
            case 26:
                ap3 ap3Var = (ap3) this.b;
                ap3Var.m1 = false;
                if (ap3Var.isAttachedToWindow() && ap3Var.getVisibility() == 0) {
                    ap3Var.invalidate();
                    ap3Var.m1 = true;
                    ap3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                if (!((vq3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((vq3) this.b).a.size()) {
                        uq3 uq3Var = (uq3) ((vq3) this.b).a.get(i16);
                        if (uq3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            uq3Var.recycle();
                            ((vq3) this.b).a.remove(i16);
                            ((vq3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((vq3) this.b).a.isEmpty() && ((vq3) this.b).c.isEmpty()) {
                    ((vq3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((vq3) this.b).h = true;
                    return;
                }
            default:
                ls3 ls3Var = (ls3) this.b;
                ls3Var.M.clear();
                ls3Var.getNotificationCenter().k(ws7.k5, new Object[0]);
                return;
        }
    }
}
