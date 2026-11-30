// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lg8 extends FrameLayout implements hq7 {
    public final FrameLayout a;
    public final b6 b;
    public final xpa[] c;
    public final in d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public lg8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(hl.M(56.0f), 0, 0, 0);
        addView(frameLayout, rwe.e(-1, -1, lq7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(hl.M(16.0f));
        b6Var.setPadding(hl.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, rwe.e(-1, -1, lq7.D1));
        this.c = new xpa[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new xpa(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(hl.o());
            this.c[i].setDrawablePadding(hl.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], rwe.e(-1, -2, 19));
        }
        in inVar = new in(activity, true, false, false);
        this.d = inVar;
        inVar.b(0.4f, 320L, v43.h);
        inVar.setTextSize(hl.M(14.0f));
        inVar.setGravity(19);
        inVar.setTextColor(-1);
        inVar.setEllipsizeByGradient(true);
        inVar.setImportantForAccessibility(1);
        inVar.setAccessibilityLiveRegion(1);
        this.a.addView(inVar, rwe.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        in inVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = hl.q;
            int M = hl.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(inVar, (Property<in, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(inVar, (Property<in, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : hl.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(v43.h);
                this.f.start();
            } else {
                inVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                inVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : hl.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        inVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        inVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        xpa[] xpaVarArr = this.c;
        xpaVarArr[0].getPaint().setShadowLayer(hl.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        xpaVarArr[1].getPaint().setShadowLayer(hl.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(hl.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        xpa[] xpaVarArr = this.c;
        xpaVarArr[1].setAlpha(0.0f);
        xpaVarArr[1].setVisibility(8);
        CharSequence text = xpaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            xpa xpaVar = xpaVarArr[0];
            xpaVar.S = 0.0f;
            xpaVar.b();
        }
        xpaVarArr[0].k(charSequence);
        xpaVarArr[0].setAlpha(1.0f);
        xpaVarArr[0].setTranslationX(0.0f);
        xpaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        xpa[] xpaVarArr = this.c;
        CharSequence text = xpaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        xpa xpaVar = xpaVarArr[1];
        xpa xpaVar2 = xpaVarArr[0];
        xpaVar.getClass();
        xpaVar.S = xpaVar2.S;
        xpaVar.b();
        xpaVarArr[1].k(xpaVarArr[0].getText());
        xpaVarArr[1].setRightPadding((int) this.r);
        xpa xpaVar3 = xpaVarArr[0];
        xpaVar3.S = 0.0f;
        xpaVar3.b();
        xpaVarArr[0].k(charSequence);
        float M = hl.M(8.0f) * (z2 ? 1 : -1);
        xpaVarArr[1].setTranslationX(0.0f);
        xpaVarArr[1].setTranslationY(0.0f);
        if (z) {
            xpaVarArr[0].setTranslationX(0.0f);
            xpaVarArr[0].setTranslationY(-M);
        } else {
            xpaVarArr[0].setTranslationX(-M);
            xpaVarArr[0].setTranslationY(0.0f);
        }
        xpaVarArr[0].setAlpha(0.0f);
        xpaVarArr[1].setAlpha(1.0f);
        xpaVarArr[0].setVisibility(0);
        xpaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(xpaVarArr[1], (Property<xpa, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(xpaVarArr[0], (Property<xpa, Float>) property, 1.0f));
        xpa xpaVar4 = xpaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(xpaVar4, (Property<xpa, Float>) (z ? property3 : property2), M));
        xpa xpaVar5 = xpaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(xpaVar5, (Property<xpa, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new sb8(this, (byte) 11));
        this.e.setDuration(320L);
        this.e.setInterpolator(v43.h);
        this.e.start();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            xpa[] xpaVarArr = this.c;
            xpaVarArr[0].invalidate();
            xpaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.e().b(this, lq7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.e().n(this, lq7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, hl.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = hl.m;
        int i4 = this.s;
        int i5 = hl.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
