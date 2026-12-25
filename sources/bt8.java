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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bt8 extends FrameLayout implements r28 {
    public final FrameLayout a;
    public final b6 b;
    public final q4b[] c;
    public final kp d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public bt8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(cn.M(56.0f), 0, 0, 0);
        addView(frameLayout, eff.e(-1, -1, v28.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(cn.M(16.0f));
        b6Var.setPadding(cn.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, eff.e(-1, -1, v28.D1));
        this.c = new q4b[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new q4b(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(cn.o());
            this.c[i].setDrawablePadding(cn.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], eff.e(-1, -2, 19));
        }
        kp kpVar = new kp(activity, true, false, false);
        this.d = kpVar;
        kpVar.b(0.4f, 320L, k93.h);
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setGravity(19);
        kpVar.setTextColor(-1);
        kpVar.setEllipsizeByGradient(true);
        kpVar.setImportantForAccessibility(1);
        kpVar.setAccessibilityLiveRegion(1);
        this.a.addView(kpVar, eff.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
                this.f.setInterpolator(k93.h);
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
        q4b[] q4bVarArr = this.c;
        q4bVarArr[0].getPaint().setShadowLayer(cn.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        q4bVarArr[1].getPaint().setShadowLayer(cn.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(cn.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        q4b[] q4bVarArr = this.c;
        q4bVarArr[1].setAlpha(0.0f);
        q4bVarArr[1].setVisibility(8);
        CharSequence text = q4bVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            q4b q4bVar = q4bVarArr[0];
            q4bVar.V = 0.0f;
            q4bVar.b();
        }
        q4bVarArr[0].k(charSequence);
        q4bVarArr[0].setAlpha(1.0f);
        q4bVarArr[0].setTranslationX(0.0f);
        q4bVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        q4b[] q4bVarArr = this.c;
        CharSequence text = q4bVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        q4b q4bVar = q4bVarArr[1];
        q4b q4bVar2 = q4bVarArr[0];
        q4bVar.getClass();
        q4bVar.V = q4bVar2.V;
        q4bVar.b();
        q4bVarArr[1].k(q4bVarArr[0].getText());
        q4bVarArr[1].setRightPadding((int) this.r);
        q4b q4bVar3 = q4bVarArr[0];
        q4bVar3.V = 0.0f;
        q4bVar3.b();
        q4bVarArr[0].k(charSequence);
        float M = cn.M(8.0f) * (z2 ? 1 : -1);
        q4bVarArr[1].setTranslationX(0.0f);
        q4bVarArr[1].setTranslationY(0.0f);
        if (z) {
            q4bVarArr[0].setTranslationX(0.0f);
            q4bVarArr[0].setTranslationY(-M);
        } else {
            q4bVarArr[0].setTranslationX(-M);
            q4bVarArr[0].setTranslationY(0.0f);
        }
        q4bVarArr[0].setAlpha(0.0f);
        q4bVarArr[1].setAlpha(1.0f);
        q4bVarArr[0].setVisibility(0);
        q4bVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(q4bVarArr[1], (Property<q4b, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(q4bVarArr[0], (Property<q4b, Float>) property, 1.0f));
        q4b q4bVar4 = q4bVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(q4bVar4, (Property<q4b, Float>) (z ? property3 : property2), M));
        q4b q4bVar5 = q4bVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(q4bVar5, (Property<q4b, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new a58(this, (byte) 22));
        this.e.setDuration(320L);
        this.e.setInterpolator(k93.h);
        this.e.start();
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            q4b[] q4bVarArr = this.c;
            q4bVarArr[0].invalidate();
            q4bVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.e().b(this, v28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.e().n(this, v28.r4);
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
