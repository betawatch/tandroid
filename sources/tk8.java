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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tk8 extends FrameLayout implements nu7 {
    public final FrameLayout a;
    public final b6 b;
    public final kua[] c;
    public final io d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public tk8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(am.M(56.0f), 0, 0, 0);
        addView(frameLayout, b1f.e(-1, -1, ru7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(am.M(16.0f));
        b6Var.setPadding(am.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, b1f.e(-1, -1, ru7.D1));
        this.c = new kua[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new kua(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(am.o());
            this.c[i].setDrawablePadding(am.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], b1f.e(-1, -2, 19));
        }
        io ioVar = new io(activity, true, false, false);
        this.d = ioVar;
        ioVar.b(0.4f, 320L, r63.h);
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setGravity(19);
        ioVar.setTextColor(-1);
        ioVar.setEllipsizeByGradient(true);
        ioVar.setImportantForAccessibility(1);
        ioVar.setAccessibilityLiveRegion(1);
        this.a.addView(ioVar, b1f.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
            Point point = am.q;
            int M = am.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(ioVar, (Property<io, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(ioVar, (Property<io, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : am.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(r63.h);
                this.f.start();
            } else {
                ioVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                ioVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : am.M(-12.0f));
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
        kua[] kuaVarArr = this.c;
        kuaVarArr[0].getPaint().setShadowLayer(am.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        kuaVarArr[1].getPaint().setShadowLayer(am.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(am.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        kua[] kuaVarArr = this.c;
        kuaVarArr[1].setAlpha(0.0f);
        kuaVarArr[1].setVisibility(8);
        CharSequence text = kuaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            kua kuaVar = kuaVarArr[0];
            kuaVar.S = 0.0f;
            kuaVar.b();
        }
        kuaVarArr[0].k(charSequence);
        kuaVarArr[0].setAlpha(1.0f);
        kuaVarArr[0].setTranslationX(0.0f);
        kuaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        kua[] kuaVarArr = this.c;
        CharSequence text = kuaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        kua kuaVar = kuaVarArr[1];
        kua kuaVar2 = kuaVarArr[0];
        kuaVar.getClass();
        kuaVar.S = kuaVar2.S;
        kuaVar.b();
        kuaVarArr[1].k(kuaVarArr[0].getText());
        kuaVarArr[1].setRightPadding((int) this.r);
        kua kuaVar3 = kuaVarArr[0];
        kuaVar3.S = 0.0f;
        kuaVar3.b();
        kuaVarArr[0].k(charSequence);
        float M = am.M(8.0f) * (z2 ? 1 : -1);
        kuaVarArr[1].setTranslationX(0.0f);
        kuaVarArr[1].setTranslationY(0.0f);
        if (z) {
            kuaVarArr[0].setTranslationX(0.0f);
            kuaVarArr[0].setTranslationY(-M);
        } else {
            kuaVarArr[0].setTranslationX(-M);
            kuaVarArr[0].setTranslationY(0.0f);
        }
        kuaVarArr[0].setAlpha(0.0f);
        kuaVarArr[1].setAlpha(1.0f);
        kuaVarArr[0].setVisibility(0);
        kuaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(kuaVarArr[1], (Property<kua, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(kuaVarArr[0], (Property<kua, Float>) property, 1.0f));
        kua kuaVar4 = kuaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(kuaVar4, (Property<kua, Float>) (z ? property3 : property2), M));
        kua kuaVar5 = kuaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(kuaVar5, (Property<kua, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new j48(this, (byte) 19));
        this.e.setDuration(320L);
        this.e.setInterpolator(r63.h);
        this.e.start();
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.n4) {
            kua[] kuaVarArr = this.c;
            kuaVarArr[0].invalidate();
            kuaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ru7.e().b(this, ru7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ru7.e().n(this, ru7.n4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, am.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = am.m;
        int i4 = this.s;
        int i5 = am.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
