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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        tr3[] tr3VarArr;
        int i2;
        Layout layout;
        long j;
        wr3 wr3Var = (wr3) this.b;
        TextView textView = wr3Var.a;
        Editable editableText = textView.getEditableText();
        int i3 = 0;
        if (editableText == null) {
            wr3Var.g = false;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        ur3[] ur3VarArr = (ur3[]) editableText.getSpans(0, editableText.length(), ur3.class);
        int length = ur3VarArr.length;
        int i4 = 0;
        boolean z3 = false;
        while (i4 < length) {
            ur3 ur3Var = ur3VarArr[i4];
            int spanStart = editableText.getSpanStart(ur3Var);
            int spanEnd = editableText.getSpanEnd(ur3Var);
            if (spanStart < 0 || spanEnd <= spanStart) {
                j = uptimeMillis;
            } else {
                j = uptimeMillis;
                if (j < (Math.max(0, ur3Var.c - 1) * 22) + ur3Var.a + 320) {
                    editableText.setSpan(ur3Var, spanStart, spanEnd, 33);
                    z3 = true;
                    i4++;
                    uptimeMillis = j;
                }
            }
            editableText.removeSpan(ur3Var);
            i4++;
            uptimeMillis = j;
        }
        long j2 = uptimeMillis;
        boolean z4 = true;
        tr3[] tr3VarArr2 = (tr3[]) editableText.getSpans(0, editableText.length(), tr3.class);
        int i5 = 0;
        for (int length2 = tr3VarArr2.length; i5 < length2; length2 = i2) {
            tr3 tr3Var = tr3VarArr2[i5];
            int spanStart2 = editableText.getSpanStart(tr3Var);
            int spanEnd2 = editableText.getSpanEnd(tr3Var);
            if (spanStart2 < 0 || spanEnd2 <= spanStart2) {
                i = i3;
                tr3VarArr = tr3VarArr2;
                i2 = length2;
                editableText.removeSpan(tr3Var);
            } else if (zt6.z(j2 - tr3Var.a, 750.0f, 1.0f, 0.0f) >= 1.0f) {
                editableText.removeSpan(tr3Var);
                i = i3;
                tr3VarArr = tr3VarArr2;
                i2 = length2;
            } else {
                long j3 = tr3Var.b;
                if (j3 <= 0) {
                    j3 = tr3Var.a;
                }
                if (j2 >= j3 - 16) {
                    if (tr3Var.e) {
                        i = i3;
                        tr3VarArr = tr3VarArr2;
                        i2 = length2;
                    } else {
                        tr3Var.e = z4;
                        gq3 gq3Var = wr3Var.h;
                        if (gq3Var != null) {
                            nq3 nq3Var = gq3Var.b;
                            float[] fArr = nq3Var.H0;
                            sn snVar = nq3Var.c0;
                            if (snVar != null && snVar.c >= 0.2f && nq3Var.t(fArr) && (layout = nq3Var.f.a.I0.getLayout()) != null && spanEnd2 <= layout.getText().length()) {
                                int lineForOffset = layout.getLineForOffset(spanStart2);
                                i = i3;
                                float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                                float primaryHorizontal2 = layout.getLineForOffset(spanEnd2) == lineForOffset ? layout.getPrimaryHorizontal(spanEnd2) : layout.getLineRight(lineForOffset);
                                tr3VarArr = tr3VarArr2;
                                rq3 rq3Var = nq3Var.x;
                                float f = primaryHorizontal + fArr[i];
                                i2 = length2;
                                z4 = true;
                                float lineTop = layout.getLineTop(lineForOffset) + fArr[1];
                                float max = Math.max(primaryHorizontal, primaryHorizontal2) + fArr[i];
                                float lineBottom = layout.getLineBottom(lineForOffset) + fArr[1];
                                int i6 = ((int) (nq3Var.U * 2.5f)) + 2;
                                Random random = rq3Var.t;
                                float f2 = 0.5f;
                                int i7 = i6 + (random.nextFloat() < 0.5f ? 1 : i);
                                int i8 = i;
                                while (i8 < i7) {
                                    float f3 = f2;
                                    float f4 = max;
                                    float max2 = (Math.max(1.0f, max - f) * random.nextFloat()) + f;
                                    float z5 = sh4.z(lineBottom, lineTop, nu8.f(random, 0.85f, 0.15f), lineTop);
                                    float M = nm.M((random.nextFloat() * 7.0f) + 3.0f);
                                    rq3 rq3Var2 = rq3Var;
                                    double nextFloat = ((random.nextFloat() - f3) * 2.2f) - 1.5707963267948966d;
                                    rq3Var2.j(max2, z5, ((float) Math.cos(nextFloat)) * M, ((float) Math.sin(nextFloat)) * M, nu8.f(random, 0.55f, 0.45f), nu8.f(random, f3, 0.55f));
                                    i8++;
                                    f2 = f3;
                                    rq3Var = rq3Var2;
                                    max = f4;
                                }
                            }
                        }
                        i = i3;
                        tr3VarArr = tr3VarArr2;
                        i2 = length2;
                        z4 = true;
                    }
                    editableText.setSpan(tr3Var, spanStart2, spanEnd2, 33);
                } else {
                    i = i3;
                    tr3VarArr = tr3VarArr2;
                    i2 = length2;
                }
                z3 = z4;
            }
            i5++;
            i3 = i;
            tr3VarArr2 = tr3VarArr;
        }
        for (sr3 sr3Var : (sr3[]) editableText.getSpans(i3, editableText.length(), sr3.class)) {
            if (sr3Var.a != 0) {
                int spanStart3 = editableText.getSpanStart(sr3Var);
                int spanEnd3 = editableText.getSpanEnd(sr3Var);
                if (spanStart3 >= 0 && spanEnd3 > spanStart3) {
                    long j4 = sr3Var.a;
                    if (j4 == 0 || j2 < j4 + 300) {
                        editableText.setSpan(sr3Var, spanStart3, spanEnd3, 33);
                        z3 = z4;
                    }
                }
                editableText.removeSpan(sr3Var);
            }
        }
        vr3 vr3Var = wr3Var.j;
        if (vr3Var == null || wr3Var.m <= 0.0f || editableText.getSpanStart(vr3Var) < 0) {
            z = false;
            z2 = z3;
        } else {
            z = false;
            editableText.setSpan(wr3Var.j, 0, editableText.length(), 18);
            z2 = z4;
        }
        if (z2) {
            textView.postOnAnimation(this);
        } else {
            wr3Var.g = z;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        tm tmVar;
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
                pd6 pd6Var = s1Var.x;
                if (pd6Var != null) {
                    CharacterStyle characterStyle = pd6Var.i;
                    final String url = characterStyle instanceof z6f ? ((z6f) characterStyle).getURL() : characterStyle instanceof URLSpan ? ((URLSpan) characterStyle).getURL() : characterStyle.toString();
                    try {
                        s1Var.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    final StaticLayout staticLayout = s1Var.H;
                    final float f5 = s1Var.y;
                    if (s1Var.getContext() != null) {
                        final ClickableSpan clickableSpan = (ClickableSpan) s1Var.x.i;
                        dz0 h = y69.h(1, null, s1Var.getContext(), false);
                        h.R = url;
                        h.S = false;
                        CharSequence[] charSequenceArr = {fj6.M0(2131747349, null), fj6.M0(2131751690, null)};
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
                                    nm.g(str);
                                    if (nm.H3()) {
                                        if (str.startsWith("@")) {
                                            eu2.v(null, 2131743080, v41.b0(eVar), R.raw.copy, 36);
                                        } else if (str.startsWith("#") || str.startsWith("$")) {
                                            eu2.v(null, 2131749004, v41.b0(eVar), R.raw.copy, 36);
                                        } else {
                                            eu2.v(null, 2131748557, v41.b0(eVar), R.raw.copy, 36);
                                        }
                                    }
                                }
                            }
                        };
                        h.O = charSequenceArr;
                        h.N = onClickListener;
                        h.J0 = new n1(this, (byte) 0);
                        h.show();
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
                ib ibVar = (ib) this.b;
                ValueAnimator valueAnimator = ibVar.m;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                ibVar.m.start();
                return;
            case 3:
                xz xzVar = (xz) this.b;
                if (xzVar.R != this || (z = xzVar.Q)) {
                    return;
                }
                xzVar.R = null;
                if (!xzVar.W.a) {
                    xzVar.S = true;
                    return;
                }
                if (z) {
                    return;
                }
                xzVar.d.setVisibility(0);
                w22 w22Var = (w22) xzVar;
                w22Var.s1.setTranslationX(0.0f);
                w22Var.d.setTranslationY(w22Var.d.getMeasuredHeight());
                AnimatorSet animatorSet = new AnimatorSet();
                w22Var.V3 = animatorSet;
                e22 e22Var = w22Var.T3;
                animatorSet.playTogether(ObjectAnimator.ofFloat(w22Var, e22Var, 0.0f, 400.0f));
                w22Var.V3.setDuration(400L);
                w22Var.V3.setStartDelay(20L);
                Float valueOf = Float.valueOf(0.0f);
                e22Var.getClass();
                e22Var.a(w22Var, valueOf);
                w22Var.V3.start();
                sza szaVar = w22Var.U3;
                if (szaVar != null) {
                    szaVar.d();
                }
                sza szaVar2 = new sza((Object) w22Var.d, (np4) sza.p, 0.0f);
                w22Var.U3 = szaVar2;
                szaVar2.m.a(w22Var.L0 ? 0.86f : 0.75f);
                w22Var.U3.m.b(350.0f);
                w22Var.U3.h();
                w22Var.H = (byte) 1;
                AnimatorSet animatorSet2 = new AnimatorSet();
                w22Var.y = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofInt(w22Var.f, fp.d, w22Var.h ? w22Var.n : 0));
                w22Var.y.setDuration(400L);
                w22Var.y.setStartDelay(20L);
                w22Var.y.setInterpolator(w22Var.I);
                cp cpVar = new cp((int[]) null);
                w22Var.W3 = new ip1((Object) w22Var, (Object) cpVar, (Object) w22Var.x, (byte) 12);
                w22Var.U3.a(new yx0(w22Var, b2));
                w22Var.y.addListener(new rz(w22Var, (byte) 2));
                cpVar.d();
                ex7.e().k(101, 512);
                w22Var.y.start();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                w22Var.F();
                w22Var.b.invalidate();
                ofFloat.addUpdateListener(new d12(w22Var, r11));
                ofFloat.setStartDelay(25L);
                ofFloat.setDuration(200L);
                ofFloat.setInterpolator(i63.f);
                ofFloat.start();
                return;
            case 4:
                p30 p30Var = (p30) this.b;
                j40 j40Var = p30Var.H;
                if (MediaController.x().y0 != null) {
                    int i3 = j40Var.B2 + 1;
                    j40Var.B2 = i3;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            MediaController.x().k0(true, 13.0f);
                            return;
                        } else {
                            MediaController.x().k0(true, 7.0f);
                            nm.i3(this, 2000L);
                            return;
                        }
                    }
                    p30Var.w = true;
                    j40Var.z2 = 1;
                    if (MediaController.x().G()) {
                        j40Var.O0();
                    } else if (j40Var.z2 == 1) {
                        nm.r(j40Var.G2);
                        j40Var.D2 = 0L;
                    }
                    MediaController.x().k0(true, 4.0f);
                    nm.i3(this, 2000L);
                    return;
                }
                return;
            case 5:
                j40 j40Var2 = (j40) this.b;
                yff yffVar = MediaController.x().m0;
                long U = yffVar == null ? 0L : yffVar.U();
                if (U == 0 || U == -9223372036854775807L) {
                    j40Var2.C2 = System.currentTimeMillis();
                    return;
                }
                float f6 = j40Var2.A2;
                long currentTimeMillis = System.currentTimeMillis();
                long j2 = currentTimeMillis - j40Var2.C2;
                j40Var2.C2 = currentTimeMillis;
                long j3 = currentTimeMillis - j40Var2.D2;
                int i4 = j40Var2.B2;
                float f7 = ((long) ((f6 * r1) + (((i4 == 1 ? 3L : i4 == 2 ? 6L : 12L) * j2) - j2))) / U;
                if (f7 < 0.0f) {
                    f7 = 0.0f;
                }
                j40Var2.A2 = f7;
                dc7 dc7Var = MediaController.x().y0;
                if (dc7Var != null && dc7Var.W3()) {
                    if (!MediaController.x().G()) {
                        MediaController.x().y0.b0 = j40Var2.A2;
                    }
                    j40Var2.S0(dc7Var, false);
                }
                if (j40Var2.z2 == 1 && j40Var2.B2 > 0 && MediaController.x().G()) {
                    if (j3 > 200 || j40Var2.A2 == 0.0f) {
                        j40Var2.D2 = currentTimeMillis;
                        MediaController.x().f0(MediaController.x().y0, f7);
                    }
                    if (j40Var2.B2 <= 0 || j40Var2.A2 <= 0.0f) {
                        return;
                    }
                    nm.i3(j40Var2.G2, 16L);
                    return;
                }
                return;
            case 6:
                UsersSelectActivity usersSelectActivity = new UsersSelectActivity(null);
                usersSelectActivity.S = new sp6();
                usersSelectActivity.T = new ArrayList();
                usersSelectActivity.y = (byte) 1;
                usersSelectActivity.K = false;
                y80 y80Var = (y80) this.b;
                usersSelectActivity.W = y80Var.h0();
                usersSelectActivity.n = new l0(this, (byte) 27);
                y80Var.presentFragment(usersSelectActivity);
                return;
            case 7:
                ve6 ve6Var = (ve6) this.b;
                lv3 lv3Var = ve6Var.c;
                r90 r90Var = ve6Var.a;
                if (ve6Var.H) {
                    if (ve6Var.x) {
                        ve6Var.x = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        r90Var.d = currentAnimationTimeMillis;
                        r90Var.f = -1L;
                        r90Var.e = currentAnimationTimeMillis;
                        r90Var.g = 0.5f;
                    }
                    if ((r90Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > r90Var.f + r90Var.h) || !ve6Var.e()) {
                        ve6Var.H = false;
                        return;
                    }
                    if (ve6Var.y) {
                        ve6Var.y = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        lv3Var.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (r90Var.e == 0) {
                        gn4.h("Cannot compute scroll delta before calling start()");
                        return;
                    }
                    long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float a = r90Var.a(currentAnimationTimeMillis2);
                    long j4 = currentAnimationTimeMillis2 - r90Var.e;
                    r90Var.e = currentAnimationTimeMillis2;
                    ve6Var.J.scrollListBy((int) (j4 * ((a * 4.0f) + ((-4.0f) * a * a)) * r90Var.c));
                    WeakHashMap weakHashMap = cif.a;
                    lv3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 8:
                g72 g72Var = (g72) this.b;
                nm.i3(g72Var.H, 1000L);
                a2c a2cVar = g72Var.n;
                if (a2cVar == null || a2cVar.document_id.isEmpty() || g72Var.x != 1.0f) {
                    return;
                }
                if (g72Var.y || ((tmVar = g72Var.b.k) != null && tmVar.B())) {
                    int i5 = g72Var.w + 1;
                    g72Var.w = i5;
                    g72Var.s++;
                    if (i5 > a2cVar.document_id.size() - 1) {
                        g72Var.w = 0;
                    }
                    int i6 = g72Var.s;
                    int[][] iArr = qd0.i0;
                    if (i6 > 6) {
                        g72Var.s = 0;
                    }
                    cn cnVar = new cn(4, g72Var.r, a2cVar.document_id.get(g72Var.w).longValue());
                    g72Var.a = cnVar;
                    g72Var.d.setAnimatedEmojiDrawable(cnVar);
                    int[] iArr2 = iArr[g72Var.s];
                    int i7 = iArr2[0];
                    int i8 = iArr2[1];
                    int i9 = iArr2[2];
                    int i10 = iArr2[3];
                    b95 b95Var = new b95();
                    g72Var.f = b95Var;
                    b95Var.d(i7, i8, i9, i10);
                    g72Var.x = 0.0f;
                    g72Var.b();
                    g72Var.invalidate();
                    return;
                }
                return;
            case 9:
                hh0 hh0Var = (hh0) this.b;
                fh0 fh0Var = hh0Var.b;
                if (fh0Var == null) {
                    fh0Var = new fh0(hh0Var, b3);
                    hh0Var.b = fh0Var;
                }
                int i11 = hh0Var.c + 1;
                hh0Var.c = i11;
                fh0Var.b = i11;
                hh0Var.postDelayed(fh0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 10:
                for (Thread thread : fm0.w.keySet()) {
                    if (!thread.isAlive()) {
                        fm0.w.remove(thread);
                    }
                }
                if (fm0.w.isEmpty()) {
                    fm0.x = false;
                    return;
                } else {
                    nm.i3(((fm0) this.b).p, 5000L);
                    return;
                }
            case 11:
                dz0 dz0Var = (dz0) this.b;
                if (dz0Var.J != this || (z2 = dz0Var.L)) {
                    return;
                }
                dz0Var.J = null;
                i63 i63Var = dz0Var.m0;
                if (z2) {
                    return;
                }
                dz0Var.b.setVisibility(0);
                dz0Var.g0();
                if (dz0Var.M) {
                    dz0Var.c.setLayerType(2, null);
                }
                boolean z3 = dz0Var.W0;
                ViewGroup viewGroup = dz0Var.b;
                if (z3) {
                    viewGroup.setTranslationX(nm.M(48.0f));
                    dz0Var.b.setAlpha(0.0f);
                    dz0Var.b.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationY(Math.max(0, Math.min(nm.n, dz0Var.J())) + nm.M(10.0f) + dz0Var.L() + dz0Var.e);
                }
                dz0Var.c0();
                dz0Var.C0 = (byte) 1;
                ValueAnimator valueAnimator2 = dz0Var.D0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(dz0Var.E0, 1.0f);
                dz0Var.D0 = ofFloat2;
                ofFloat2.addUpdateListener(new ry0(dz0Var, (byte) 0));
                dz0Var.B0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(dz0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_X, 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(dz0Var.b, (Property<ViewGroup, Float>) View.ALPHA, 1.0f));
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(dz0Var.b, (Property<ViewGroup, Float>) View.TRANSLATION_Y, 0.0f);
                ofFloat3.addUpdateListener(new ry0(dz0Var, r11));
                arrayList.add(ofFloat3);
                arrayList.add(ObjectAnimator.ofInt(dz0Var.b0, fp.d, dz0Var.q0 ? dz0Var.r0 : 0));
                arrayList.add(dz0Var.D0);
                dz0Var.y(arrayList, true);
                dz0Var.B0.playTogether(arrayList);
                boolean z4 = dz0Var.W0;
                AnimatorSet animatorSet3 = dz0Var.B0;
                if (z4) {
                    animatorSet3.setDuration(250L);
                    dz0Var.B0.setInterpolator(i63.f);
                } else {
                    animatorSet3.setDuration(dz0Var.l0);
                    dz0Var.B0.setInterpolator(i63Var);
                }
                dz0Var.B0.setStartDelay(dz0Var.y ? 0L : 20L);
                dz0Var.B0.setInterpolator(i63Var);
                dz0Var.N0.d();
                dz0Var.B0.addListener(new wy0(dz0Var, (byte) 0));
                if (dz0Var.M0) {
                    ex7.e().k(101, 512);
                }
                dz0Var.B0.start();
                return;
            case 12:
                BubbleActivity bubbleActivity = (BubbleActivity) this.b;
                if (bubbleActivity.c0 == this) {
                    if (nm.r2(true)) {
                        if (z21.a) {
                            ug4.b("lock app");
                        }
                        bubbleActivity.A();
                    } else if (z21.a) {
                        ug4.b("didn't pass lock check");
                    }
                    bubbleActivity.c0 = null;
                    return;
                }
                return;
            case 13:
                cc1 cc1Var = (cc1) this.b;
                CameraView cameraView = cc1Var.d;
                if (cameraView == null || cc1Var.S || cameraView.getCameraSession() == null) {
                    return;
                }
                cc1Var.f.post(new nt0(this, (byte) 20));
                return;
            case 14:
                qc1 qc1Var = (qc1) this.b;
                qc1Var.b(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                qc1Var.f.performHapticFeedback(0);
                Runnable runnable = qc1Var.j;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                int i12 = 2;
                wd1 wd1Var = (wd1) this.b;
                be1 be1Var = wd1Var.f;
                if (be1Var == null || wd1Var.e == null) {
                    return;
                }
                float[] fArr = wd1Var.h;
                float[] fArr2 = wd1Var.g;
                float width = be1Var.getWidth();
                float height = be1Var.getHeight();
                float f8 = Float.MAX_VALUE;
                float f9 = -3.4028235E38f;
                int i13 = 0;
                while (i13 < 4) {
                    wd1Var.d(be1Var, i13 % 2 == 0 ? 0.0f : width, i13 < i12 ? 0.0f : height);
                    f8 = Math.min(f8, fArr2[1]);
                    f9 = Math.max(f9, fArr2[1]);
                    i13++;
                    i12 = 2;
                }
                float f10 = width / 2.0f;
                float f11 = height / 2.0f;
                float d = wd1Var.d(be1Var, f10, f11);
                float f12 = fArr2[1];
                float d2 = wd1Var.d(be1Var, width, f11) - d;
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
                wd1.g(be1Var, fArr);
                wd1Var.e.d(d, f12, f, f2, (float) Math.toDegrees(Math.atan2(f13, d2)), hypot, be1Var.getEditText().getPaint(), be1Var.getEditText().getCurrentTextColor(), fArr[0], fArr[1], fArr[2], be1Var.getEditText().getLayout() != null ? be1Var.getEditText().getLayout().getAlignment() : null);
                ViewParent parent = be1Var.getParent();
                rd1 rd1Var = wd1Var.e;
                if (parent == null) {
                    rd1Var.e(null, null);
                } else {
                    rd1Var.e(be1Var.x(-1), be1Var.x(1));
                }
                wd1Var.e.postOnAnimation(this);
                return;
            case 16:
                be1 be1Var2 = (be1) this.b;
                if (be1Var2.isAttachedToWindow()) {
                    be1Var2.z();
                    be1Var2.postOnAnimation(this);
                    return;
                }
                return;
            case 17:
                w22 w22Var2 = (w22) this.b;
                if (w22Var2.F4 == this) {
                    w22Var2.F4 = null;
                    w22Var2.P0();
                    return;
                }
                return;
            case 18:
                b52 b52Var = (b52) this.b;
                if (b52Var.W) {
                    b52Var.R.clear();
                    b52Var.T.clear();
                    b52Var.U.clear();
                    b52Var.f();
                    return;
                }
                return;
            case 19:
                o72 o72Var = (o72) this.b;
                p72 p72Var = o72Var.T;
                if (p72Var.b0 == null || p72Var.c0) {
                    return;
                }
                int computeVerticalScrollOffset = p72Var.N.computeVerticalScrollOffset();
                boolean z5 = p72Var.N.computeVerticalScrollExtent() + computeVerticalScrollOffset >= (o72Var.e() - o72Var.r) + o72Var.n;
                float max = Math.max(0.0f, (p72Var.T - Math.max(0, computeVerticalScrollOffset - p72Var.getListTopPadding())) - nm.M(52.0f));
                float max2 = Math.max(0.0f, ((p72Var.N.getMeasuredHeight() - (p72Var.T - computeVerticalScrollOffset)) - p72Var.getListTopPadding()) - nm.M(84.0f));
                float M2 = nm.M(32.0f);
                if (max < M2 && computeVerticalScrollOffset > p72Var.getListTopPadding()) {
                    f4 = -(1.0f - (max / M2));
                    M = nm.M(6.0f);
                } else {
                    if (max2 >= M2) {
                        f3 = 0.0f;
                        i = (int) f3;
                        if (Math.abs(i) > 0 && p72Var.N.canScrollVertically(i) && (f3 <= 0.0f || !z5)) {
                            p72Var.T += f3;
                            p72Var.N.scrollBy(0, i);
                            o72Var.invalidate();
                        }
                        o72Var.P = true;
                        o72Var.postDelayed(this, 15L);
                        return;
                    }
                    f4 = 1.0f - (max2 / M2);
                    M = nm.M(6.0f);
                }
                f3 = f4 * M;
                i = (int) f3;
                if (Math.abs(i) > 0) {
                    p72Var.T += f3;
                    p72Var.N.scrollBy(0, i);
                    o72Var.invalidate();
                }
                o72Var.P = true;
                o72Var.postDelayed(this, 15L);
                return;
            case 20:
                p82 p82Var = (p82) this.b;
                o1 o1Var = p82Var.j1;
                w22 w22Var3 = p82Var.d;
                ds8 ds8Var = p82Var.v1;
                if (ds8Var != null) {
                    EditTextBoldCursor editField = ds8Var.getEditField();
                    if (p82Var.W || editField == null || !p82Var.V || p82Var.t1 || nm.D || nm.E || !w22Var3.m()) {
                        return;
                    }
                    editField.requestFocus();
                    w22Var3.v(editField);
                    nm.r(o1Var);
                    nm.i3(o1Var, 100L);
                    return;
                }
                return;
            case 21:
                oe2 oe2Var = (oe2) this.b;
                sp6 sp6Var = oe2Var.P;
                long uptimeMillis2 = SystemClock.uptimeMillis();
                int i14 = 0;
                boolean z6 = false;
                while (i14 < sp6Var.m()) {
                    long j5 = sp6Var.j(i14);
                    char c2 = c;
                    int i15 = i14;
                    if (uptimeMillis2 - ((u3c) sp6Var.f(j5)).lastSpeakTime >= 500) {
                        sp6Var.l(j5);
                        j5 j5Var = oe2Var.C;
                        if (j5 > 0) {
                            k2d b22 = mk7.w1(j5Var.a).b2(Long.valueOf(j5));
                            StringBuilder o = nu8.o(j5, "remove from speaking ", " ");
                            o.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o.toString());
                            b = b3;
                            j = uptimeMillis2;
                        } else {
                            b = b3;
                            j = uptimeMillis2;
                            bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(-j5));
                            StringBuilder o2 = nu8.o(j5, "remove from speaking ", " ");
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
                if (sp6Var.m() > 0) {
                    nm.i3(oe2Var.Q, 550L);
                }
                if (z6) {
                    ex7 f14 = ex7.f(oe2Var.C.a);
                    Long valueOf2 = Long.valueOf(oe2Var.c);
                    Long valueOf3 = Long.valueOf(oe2Var.b.id);
                    Object[] objArr = new Object[3];
                    objArr[b4] = valueOf2;
                    objArr[1] = valueOf3;
                    objArr[c3] = Boolean.FALSE;
                    f14.k(ex7.z2, objArr);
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
                dj3 dj3Var = (dj3) this.b;
                dj3Var.r0.onDismiss(dj3Var.z0);
                return;
            case 25:
                nm.r(this);
                nq3 nq3Var = (nq3) this.b;
                if (nq3Var.r != 1 || nq3Var.s == null) {
                    return;
                }
                Editable text = nq3Var.f.a.I0.getText();
                boolean z7 = text != null && text.toString().trim().length() > 0;
                long uptimeMillis3 = SystemClock.uptimeMillis();
                r11 = nq3Var.s.getRightMode() != 2 ? (byte) 0 : (byte) 1;
                long j6 = nq3Var.v0;
                if (uptimeMillis3 - j6 >= 300) {
                    if (r11 == 0) {
                        if (z7 && uptimeMillis3 - nq3Var.Y > 1200 && uptimeMillis3 - nq3Var.u0 > 1200) {
                            nq3Var.s.setRightMode(2);
                            nq3Var.v0 = uptimeMillis3;
                        }
                    } else if (!z7 || nq3Var.Y > j6) {
                        nq3Var.s.setRightMode(0);
                        nq3Var.v0 = uptimeMillis3;
                    }
                }
                nm.i3(this, 50L);
                return;
            case 26:
                qq3 qq3Var = (qq3) this.b;
                qq3Var.m1 = false;
                if (qq3Var.isAttachedToWindow() && qq3Var.getVisibility() == 0) {
                    qq3Var.invalidate();
                    qq3Var.m1 = true;
                    qq3Var.postOnAnimation(this);
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                if (!((ls3) this.b).a.isEmpty()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i16 = 0;
                    while (i16 < ((ls3) this.b).a.size()) {
                        ks3 ks3Var = (ks3) ((ls3) this.b).a.get(i16);
                        if (ks3Var.getLastTaskTime() < elapsedRealtime - 30000) {
                            ks3Var.recycle();
                            ((ls3) this.b).a.remove(i16);
                            ((ls3) this.b).e--;
                            i16--;
                        }
                        i16++;
                    }
                }
                if (((ls3) this.b).a.isEmpty() && ((ls3) this.b).c.isEmpty()) {
                    ((ls3) this.b).h = false;
                    return;
                } else {
                    Utilities.e.c(this, 30000L);
                    ((ls3) this.b).h = true;
                    return;
                }
            default:
                bu3 bu3Var = (bu3) this.b;
                bu3Var.M.clear();
                bu3Var.getNotificationCenter().k(ex7.k5, new Object[0]);
                return;
        }
    }
}
