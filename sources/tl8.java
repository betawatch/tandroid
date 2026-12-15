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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tl8 extends FrameLayout implements kv7 {
    public final FrameLayout a;
    public final b6 b;
    public final sva[] c;
    public final jo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public tl8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(bm.M(56.0f), 0, 0, 0);
        addView(frameLayout, x2f.e(-1, -1, ov7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(bm.M(16.0f));
        b6Var.setPadding(bm.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, x2f.e(-1, -1, ov7.D1));
        this.c = new sva[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new sva(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(bm.o());
            this.c[i].setDrawablePadding(bm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], x2f.e(-1, -2, 19));
        }
        jo joVar = new jo(activity, true, false, false);
        this.d = joVar;
        joVar.b(0.4f, 320L, f73.h);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(19);
        joVar.setTextColor(-1);
        joVar.setEllipsizeByGradient(true);
        joVar.setImportantForAccessibility(1);
        joVar.setAccessibilityLiveRegion(1);
        this.a.addView(joVar, x2f.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
                this.f.setInterpolator(f73.h);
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
        sva[] svaVarArr = this.c;
        svaVarArr[0].getPaint().setShadowLayer(bm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        svaVarArr[1].getPaint().setShadowLayer(bm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(bm.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        sva[] svaVarArr = this.c;
        svaVarArr[1].setAlpha(0.0f);
        svaVarArr[1].setVisibility(8);
        CharSequence text = svaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            sva svaVar = svaVarArr[0];
            svaVar.S = 0.0f;
            svaVar.b();
        }
        svaVarArr[0].k(charSequence);
        svaVarArr[0].setAlpha(1.0f);
        svaVarArr[0].setTranslationX(0.0f);
        svaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        sva[] svaVarArr = this.c;
        CharSequence text = svaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        sva svaVar = svaVarArr[1];
        sva svaVar2 = svaVarArr[0];
        svaVar.getClass();
        svaVar.S = svaVar2.S;
        svaVar.b();
        svaVarArr[1].k(svaVarArr[0].getText());
        svaVarArr[1].setRightPadding((int) this.r);
        sva svaVar3 = svaVarArr[0];
        svaVar3.S = 0.0f;
        svaVar3.b();
        svaVarArr[0].k(charSequence);
        float M = bm.M(8.0f) * (z2 ? 1 : -1);
        svaVarArr[1].setTranslationX(0.0f);
        svaVarArr[1].setTranslationY(0.0f);
        if (z) {
            svaVarArr[0].setTranslationX(0.0f);
            svaVarArr[0].setTranslationY(-M);
        } else {
            svaVarArr[0].setTranslationX(-M);
            svaVarArr[0].setTranslationY(0.0f);
        }
        svaVarArr[0].setAlpha(0.0f);
        svaVarArr[1].setAlpha(1.0f);
        svaVarArr[0].setVisibility(0);
        svaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(svaVarArr[1], (Property<sva, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(svaVarArr[0], (Property<sva, Float>) property, 1.0f));
        sva svaVar4 = svaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(svaVar4, (Property<sva, Float>) (z ? property3 : property2), M));
        sva svaVar5 = svaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(svaVar5, (Property<sva, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new x38(this, (byte) 20));
        this.e.setDuration(320L);
        this.e.setInterpolator(f73.h);
        this.e.start();
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.n4) {
            sva[] svaVarArr = this.c;
            svaVarArr[0].invalidate();
            svaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.e().b(this, ov7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.e().n(this, ov7.n4);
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
