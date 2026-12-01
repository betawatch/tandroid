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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qh8 extends FrameLayout implements kr7 {
    public final FrameLayout a;
    public final b6 b;
    public final era[] c;
    public final hn d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public qh8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(gl.M(56.0f), 0, 0, 0);
        addView(frameLayout, vxe.e(-1, -1, or7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(gl.M(16.0f));
        b6Var.setPadding(gl.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, vxe.e(-1, -1, or7.D1));
        this.c = new era[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new era(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(gl.o());
            this.c[i].setDrawablePadding(gl.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], vxe.e(-1, -2, 19));
        }
        hn hnVar = new hn(activity, true, false, false);
        this.d = hnVar;
        hnVar.b(0.4f, 320L, q53.h);
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setGravity(19);
        hnVar.setTextColor(-1);
        hnVar.setEllipsizeByGradient(true);
        hnVar.setImportantForAccessibility(1);
        hnVar.setAccessibilityLiveRegion(1);
        this.a.addView(hnVar, vxe.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        hn hnVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = gl.q;
            int M = gl.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(hnVar, (Property<hn, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(hnVar, (Property<hn, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : gl.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(q53.h);
                this.f.start();
            } else {
                hnVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                hnVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : gl.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        hnVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        hnVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        era[] eraVarArr = this.c;
        eraVarArr[0].getPaint().setShadowLayer(gl.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        eraVarArr[1].getPaint().setShadowLayer(gl.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(gl.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        era[] eraVarArr = this.c;
        eraVarArr[1].setAlpha(0.0f);
        eraVarArr[1].setVisibility(8);
        CharSequence text = eraVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            era eraVar = eraVarArr[0];
            eraVar.S = 0.0f;
            eraVar.b();
        }
        eraVarArr[0].k(charSequence);
        eraVarArr[0].setAlpha(1.0f);
        eraVarArr[0].setTranslationX(0.0f);
        eraVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        era[] eraVarArr = this.c;
        CharSequence text = eraVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        era eraVar = eraVarArr[1];
        era eraVar2 = eraVarArr[0];
        eraVar.getClass();
        eraVar.S = eraVar2.S;
        eraVar.b();
        eraVarArr[1].k(eraVarArr[0].getText());
        eraVarArr[1].setRightPadding((int) this.r);
        era eraVar3 = eraVarArr[0];
        eraVar3.S = 0.0f;
        eraVar3.b();
        eraVarArr[0].k(charSequence);
        float M = gl.M(8.0f) * (z2 ? 1 : -1);
        eraVarArr[1].setTranslationX(0.0f);
        eraVarArr[1].setTranslationY(0.0f);
        if (z) {
            eraVarArr[0].setTranslationX(0.0f);
            eraVarArr[0].setTranslationY(-M);
        } else {
            eraVarArr[0].setTranslationX(-M);
            eraVarArr[0].setTranslationY(0.0f);
        }
        eraVarArr[0].setAlpha(0.0f);
        eraVarArr[1].setAlpha(1.0f);
        eraVarArr[0].setVisibility(0);
        eraVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(eraVarArr[1], (Property<era, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(eraVarArr[0], (Property<era, Float>) property, 1.0f));
        era eraVar4 = eraVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(eraVar4, (Property<era, Float>) (z ? property3 : property2), M));
        era eraVar5 = eraVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(eraVar5, (Property<era, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new ua8(this, (byte) 13));
        this.e.setDuration(320L);
        this.e.setInterpolator(q53.h);
        this.e.start();
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.l4) {
            era[] eraVarArr = this.c;
            eraVarArr[0].invalidate();
            eraVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.e().b(this, or7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.e().n(this, or7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, gl.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = gl.m;
        int i4 = this.s;
        int i5 = gl.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
