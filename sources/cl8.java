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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cl8 extends FrameLayout implements zu7 {
    public final FrameLayout a;
    public final b6 b;
    public final qua[] c;
    public final io d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public cl8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(bm.M(56.0f), 0, 0, 0);
        addView(frameLayout, k1f.e(-1, -1, dv7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(bm.M(16.0f));
        b6Var.setPadding(bm.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, k1f.e(-1, -1, dv7.D1));
        this.c = new qua[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new qua(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(bm.o());
            this.c[i].setDrawablePadding(bm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], k1f.e(-1, -2, 19));
        }
        io ioVar = new io(activity, true, false, false);
        this.d = ioVar;
        ioVar.b(0.4f, 320L, t63.h);
        ioVar.setTextSize(bm.M(14.0f));
        ioVar.setGravity(19);
        ioVar.setTextColor(-1);
        ioVar.setEllipsizeByGradient(true);
        ioVar.setImportantForAccessibility(1);
        ioVar.setAccessibilityLiveRegion(1);
        this.a.addView(ioVar, k1f.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        io ioVar = this.d;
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
                arrayList.add(ObjectAnimator.ofFloat(ioVar, (Property<io, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ioVar, (Property<io, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : bm.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(t63.h);
                this.f.start();
            } else {
                ioVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                ioVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : bm.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        ioVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        ioVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        qua[] quaVarArr = this.c;
        quaVarArr[0].getPaint().setShadowLayer(bm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        quaVarArr[1].getPaint().setShadowLayer(bm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(bm.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        qua[] quaVarArr = this.c;
        quaVarArr[1].setAlpha(0.0f);
        quaVarArr[1].setVisibility(8);
        CharSequence text = quaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            qua quaVar = quaVarArr[0];
            quaVar.S = 0.0f;
            quaVar.b();
        }
        quaVarArr[0].k(charSequence);
        quaVarArr[0].setAlpha(1.0f);
        quaVarArr[0].setTranslationX(0.0f);
        quaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        qua[] quaVarArr = this.c;
        CharSequence text = quaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        qua quaVar = quaVarArr[1];
        qua quaVar2 = quaVarArr[0];
        quaVar.getClass();
        quaVar.S = quaVar2.S;
        quaVar.b();
        quaVarArr[1].k(quaVarArr[0].getText());
        quaVarArr[1].setRightPadding((int) this.r);
        qua quaVar3 = quaVarArr[0];
        quaVar3.S = 0.0f;
        quaVar3.b();
        quaVarArr[0].k(charSequence);
        float M = bm.M(8.0f) * (z2 ? 1 : -1);
        quaVarArr[1].setTranslationX(0.0f);
        quaVarArr[1].setTranslationY(0.0f);
        if (z) {
            quaVarArr[0].setTranslationX(0.0f);
            quaVarArr[0].setTranslationY(-M);
        } else {
            quaVarArr[0].setTranslationX(-M);
            quaVarArr[0].setTranslationY(0.0f);
        }
        quaVarArr[0].setAlpha(0.0f);
        quaVarArr[1].setAlpha(1.0f);
        quaVarArr[0].setVisibility(0);
        quaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(quaVarArr[1], (Property<qua, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(quaVarArr[0], (Property<qua, Float>) property, 1.0f));
        qua quaVar4 = quaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(quaVar4, (Property<qua, Float>) (z ? property3 : property2), M));
        qua quaVar5 = quaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(quaVar5, (Property<qua, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new v48(this, (byte) 19));
        this.e.setDuration(320L);
        this.e.setInterpolator(t63.h);
        this.e.start();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.n4) {
            qua[] quaVarArr = this.c;
            quaVarArr[0].invalidate();
            quaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.e().b(this, dv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.e().n(this, dv7.n4);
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
