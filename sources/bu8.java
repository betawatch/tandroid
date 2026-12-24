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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bu8 extends FrameLayout implements f38 {
    public final FrameLayout a;
    public final b6 b;
    public final p5b[] c;
    public final kp d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public bu8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(cn.M(56.0f), 0, 0, 0);
        addView(frameLayout, mgf.e(-1, -1, j38.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(cn.M(16.0f));
        b6Var.setPadding(cn.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, mgf.e(-1, -1, j38.D1));
        this.c = new p5b[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new p5b(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(cn.o());
            this.c[i].setDrawablePadding(cn.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], mgf.e(-1, -2, 19));
        }
        kp kpVar = new kp(activity, true, false, false);
        this.d = kpVar;
        kpVar.b(0.4f, 320L, m93.h);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(19);
        kpVar.setTextColor(-1);
        kpVar.setEllipsizeByGradient(true);
        kpVar.setImportantForAccessibility(1);
        kpVar.setAccessibilityLiveRegion(1);
        this.a.addView(kpVar, mgf.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        kp kpVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = cn.q;
            int M = cn.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(kpVar, (Property<kp, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(kpVar, (Property<kp, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : cn.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(m93.h);
                this.f.start();
            } else {
                kpVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                kpVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : cn.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        kpVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        kpVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        p5b[] p5bVarArr = this.c;
        p5bVarArr[0].getPaint().setShadowLayer(cn.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        p5bVarArr[1].getPaint().setShadowLayer(cn.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(cn.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        p5b[] p5bVarArr = this.c;
        p5bVarArr[1].setAlpha(0.0f);
        p5bVarArr[1].setVisibility(8);
        CharSequence text = p5bVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            p5b p5bVar = p5bVarArr[0];
            p5bVar.V = 0.0f;
            p5bVar.b();
        }
        p5bVarArr[0].k(charSequence);
        p5bVarArr[0].setAlpha(1.0f);
        p5bVarArr[0].setTranslationX(0.0f);
        p5bVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        p5b[] p5bVarArr = this.c;
        CharSequence text = p5bVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        p5b p5bVar = p5bVarArr[1];
        p5b p5bVar2 = p5bVarArr[0];
        p5bVar.getClass();
        p5bVar.V = p5bVar2.V;
        p5bVar.b();
        p5bVarArr[1].k(p5bVarArr[0].getText());
        p5bVarArr[1].setRightPadding((int) this.r);
        p5b p5bVar3 = p5bVarArr[0];
        p5bVar3.V = 0.0f;
        p5bVar3.b();
        p5bVarArr[0].k(charSequence);
        float M = cn.M(8.0f) * (z2 ? 1 : -1);
        p5bVarArr[1].setTranslationX(0.0f);
        p5bVarArr[1].setTranslationY(0.0f);
        if (z) {
            p5bVarArr[0].setTranslationX(0.0f);
            p5bVarArr[0].setTranslationY(-M);
        } else {
            p5bVarArr[0].setTranslationX(-M);
            p5bVarArr[0].setTranslationY(0.0f);
        }
        p5bVarArr[0].setAlpha(0.0f);
        p5bVarArr[1].setAlpha(1.0f);
        p5bVarArr[0].setVisibility(0);
        p5bVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(p5bVarArr[1], (Property<p5b, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(p5bVarArr[0], (Property<p5b, Float>) property, 1.0f));
        p5b p5bVar4 = p5bVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(p5bVar4, (Property<p5b, Float>) (z ? property3 : property2), M));
        p5b p5bVar5 = p5bVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(p5bVar5, (Property<p5b, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new o58(this, (byte) 22));
        this.e.setDuration(320L);
        this.e.setInterpolator(m93.h);
        this.e.start();
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            p5b[] p5bVarArr = this.c;
            p5bVarArr[0].invalidate();
            p5bVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.e().b(this, j38.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.e().n(this, j38.r4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, cn.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = cn.m;
        int i4 = this.s;
        int i5 = cn.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
