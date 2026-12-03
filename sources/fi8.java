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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fi8 extends FrameLayout implements zr7 {
    public final FrameLayout a;
    public final b6 b;
    public final tra[] c;
    public final un d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public fi8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(ol.M(56.0f), 0, 0, 0);
        addView(frameLayout, sye.e(-1, -1, ds7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(ol.M(16.0f));
        b6Var.setPadding(ol.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, sye.e(-1, -1, ds7.D1));
        this.c = new tra[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new tra(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(ol.o());
            this.c[i].setDrawablePadding(ol.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], sye.e(-1, -2, 19));
        }
        un unVar = new un(activity, true, false, false);
        this.d = unVar;
        unVar.b(0.4f, 320L, j63.h);
        unVar.setTextSize(ol.M(14.0f));
        unVar.setGravity(19);
        unVar.setTextColor(-1);
        unVar.setEllipsizeByGradient(true);
        unVar.setImportantForAccessibility(1);
        unVar.setAccessibilityLiveRegion(1);
        this.a.addView(unVar, sye.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        un unVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = ol.q;
            int M = ol.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(unVar, (Property<un, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(unVar, (Property<un, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : ol.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(j63.h);
                this.f.start();
            } else {
                unVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                unVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : ol.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        unVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        unVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        tra[] traVarArr = this.c;
        traVarArr[0].getPaint().setShadowLayer(ol.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        traVarArr[1].getPaint().setShadowLayer(ol.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(ol.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        tra[] traVarArr = this.c;
        traVarArr[1].setAlpha(0.0f);
        traVarArr[1].setVisibility(8);
        CharSequence text = traVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            tra traVar = traVarArr[0];
            traVar.S = 0.0f;
            traVar.b();
        }
        traVarArr[0].k(charSequence);
        traVarArr[0].setAlpha(1.0f);
        traVarArr[0].setTranslationX(0.0f);
        traVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        tra[] traVarArr = this.c;
        CharSequence text = traVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        tra traVar = traVarArr[1];
        tra traVar2 = traVarArr[0];
        traVar.getClass();
        traVar.S = traVar2.S;
        traVar.b();
        traVarArr[1].k(traVarArr[0].getText());
        traVarArr[1].setRightPadding((int) this.r);
        tra traVar3 = traVarArr[0];
        traVar3.S = 0.0f;
        traVar3.b();
        traVarArr[0].k(charSequence);
        float M = ol.M(8.0f) * (z2 ? 1 : -1);
        traVarArr[1].setTranslationX(0.0f);
        traVarArr[1].setTranslationY(0.0f);
        if (z) {
            traVarArr[0].setTranslationX(0.0f);
            traVarArr[0].setTranslationY(-M);
        } else {
            traVarArr[0].setTranslationX(-M);
            traVarArr[0].setTranslationY(0.0f);
        }
        traVarArr[0].setAlpha(0.0f);
        traVarArr[1].setAlpha(1.0f);
        traVarArr[0].setVisibility(0);
        traVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(traVarArr[1], (Property<tra, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(traVarArr[0], (Property<tra, Float>) property, 1.0f));
        tra traVar4 = traVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(traVar4, (Property<tra, Float>) (z ? property3 : property2), M));
        tra traVar5 = traVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(traVar5, (Property<tra, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new jb8(this, (byte) 13));
        this.e.setDuration(320L);
        this.e.setInterpolator(j63.h);
        this.e.start();
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.l4) {
            tra[] traVarArr = this.c;
            traVarArr[0].invalidate();
            traVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ds7.e().b(this, ds7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.e().n(this, ds7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, ol.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = ol.m;
        int i4 = this.s;
        int i5 = ol.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
