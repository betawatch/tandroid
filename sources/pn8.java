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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pn8 extends FrameLayout implements tw7 {
    public final FrameLayout a;
    public final b6 b;
    public final xxa[] c;
    public final jo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public pn8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(bm.M(56.0f), 0, 0, 0);
        addView(frameLayout, n6f.e(-1, -1, xw7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(bm.M(16.0f));
        b6Var.setPadding(bm.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, n6f.e(-1, -1, xw7.D1));
        this.c = new xxa[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new xxa(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(bm.o());
            this.c[i].setDrawablePadding(bm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], n6f.e(-1, -2, 19));
        }
        jo joVar = new jo(activity, true, false, false);
        this.d = joVar;
        joVar.b(0.4f, 320L, a73.h);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(19);
        joVar.setTextColor(-1);
        joVar.setEllipsizeByGradient(true);
        joVar.setImportantForAccessibility(1);
        joVar.setAccessibilityLiveRegion(1);
        this.a.addView(joVar, n6f.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        jo joVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = bm.q;
            int M = bm.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(joVar, (Property<jo, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(joVar, (Property<jo, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : bm.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(a73.h);
                this.f.start();
            } else {
                joVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                joVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : bm.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        joVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        joVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        xxa[] xxaVarArr = this.c;
        xxaVarArr[0].getPaint().setShadowLayer(bm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        xxaVarArr[1].getPaint().setShadowLayer(bm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(bm.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        xxa[] xxaVarArr = this.c;
        xxaVarArr[1].setAlpha(0.0f);
        xxaVarArr[1].setVisibility(8);
        CharSequence text = xxaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            xxa xxaVar = xxaVarArr[0];
            xxaVar.S = 0.0f;
            xxaVar.b();
        }
        xxaVarArr[0].k(charSequence);
        xxaVarArr[0].setAlpha(1.0f);
        xxaVarArr[0].setTranslationX(0.0f);
        xxaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        xxa[] xxaVarArr = this.c;
        CharSequence text = xxaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        xxa xxaVar = xxaVarArr[1];
        xxa xxaVar2 = xxaVarArr[0];
        xxaVar.getClass();
        xxaVar.S = xxaVar2.S;
        xxaVar.b();
        xxaVarArr[1].k(xxaVarArr[0].getText());
        xxaVarArr[1].setRightPadding((int) this.r);
        xxa xxaVar3 = xxaVarArr[0];
        xxaVar3.S = 0.0f;
        xxaVar3.b();
        xxaVarArr[0].k(charSequence);
        float M = bm.M(8.0f) * (z2 ? 1 : -1);
        xxaVarArr[1].setTranslationX(0.0f);
        xxaVarArr[1].setTranslationY(0.0f);
        if (z) {
            xxaVarArr[0].setTranslationX(0.0f);
            xxaVarArr[0].setTranslationY(-M);
        } else {
            xxaVarArr[0].setTranslationX(-M);
            xxaVarArr[0].setTranslationY(0.0f);
        }
        xxaVarArr[0].setAlpha(0.0f);
        xxaVarArr[1].setAlpha(1.0f);
        xxaVarArr[0].setVisibility(0);
        xxaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(xxaVarArr[1], (Property<xxa, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(xxaVarArr[0], (Property<xxa, Float>) property, 1.0f));
        xxa xxaVar4 = xxaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(xxaVar4, (Property<xxa, Float>) (z ? property3 : property2), M));
        xxa xxaVar5 = xxaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(xxaVar5, (Property<xxa, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new t58(this, (byte) 20));
        this.e.setDuration(320L);
        this.e.setInterpolator(a73.h);
        this.e.start();
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.q4) {
            xxa[] xxaVarArr = this.c;
            xxaVarArr[0].invalidate();
            xxaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.e().b(this, xw7.q4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.e().n(this, xw7.q4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, bm.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = bm.m;
        int i4 = this.s;
        int i5 = bm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
