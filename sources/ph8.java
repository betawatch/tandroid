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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ph8 extends FrameLayout implements jr7 {
    public final FrameLayout a;
    public final b6 b;
    public final dra[] c;
    public final hn d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public ph8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(gl.M(56.0f), 0, 0, 0);
        addView(frameLayout, uxe.e(-1, -1, nr7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(gl.M(16.0f));
        b6Var.setPadding(gl.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, uxe.e(-1, -1, nr7.D1));
        this.c = new dra[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new dra(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(gl.o());
            this.c[i].setDrawablePadding(gl.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], uxe.e(-1, -2, 19));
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
        this.a.addView(hnVar, uxe.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
        dra[] draVarArr = this.c;
        draVarArr[0].getPaint().setShadowLayer(gl.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        draVarArr[1].getPaint().setShadowLayer(gl.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(gl.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        dra[] draVarArr = this.c;
        draVarArr[1].setAlpha(0.0f);
        draVarArr[1].setVisibility(8);
        CharSequence text = draVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            dra draVar = draVarArr[0];
            draVar.S = 0.0f;
            draVar.b();
        }
        draVarArr[0].k(charSequence);
        draVarArr[0].setAlpha(1.0f);
        draVarArr[0].setTranslationX(0.0f);
        draVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        dra[] draVarArr = this.c;
        CharSequence text = draVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        dra draVar = draVarArr[1];
        dra draVar2 = draVarArr[0];
        draVar.getClass();
        draVar.S = draVar2.S;
        draVar.b();
        draVarArr[1].k(draVarArr[0].getText());
        draVarArr[1].setRightPadding((int) this.r);
        dra draVar3 = draVarArr[0];
        draVar3.S = 0.0f;
        draVar3.b();
        draVarArr[0].k(charSequence);
        float M = gl.M(8.0f) * (z2 ? 1 : -1);
        draVarArr[1].setTranslationX(0.0f);
        draVarArr[1].setTranslationY(0.0f);
        if (z) {
            draVarArr[0].setTranslationX(0.0f);
            draVarArr[0].setTranslationY(-M);
        } else {
            draVarArr[0].setTranslationX(-M);
            draVarArr[0].setTranslationY(0.0f);
        }
        draVarArr[0].setAlpha(0.0f);
        draVarArr[1].setAlpha(1.0f);
        draVarArr[0].setVisibility(0);
        draVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(draVarArr[1], (Property<dra, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(draVarArr[0], (Property<dra, Float>) property, 1.0f));
        dra draVar4 = draVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(draVar4, (Property<dra, Float>) (z ? property3 : property2), M));
        dra draVar5 = draVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(draVar5, (Property<dra, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new ta8(this, (byte) 13));
        this.e.setDuration(320L);
        this.e.setInterpolator(q53.h);
        this.e.start();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.l4) {
            dra[] draVarArr = this.c;
            draVarArr[0].invalidate();
            draVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.e().b(this, nr7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.e().n(this, nr7.l4);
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
