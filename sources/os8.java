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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class os8 extends FrameLayout implements r18 {
    public final FrameLayout a;
    public final b6 b;
    public final t3b[] c;
    public final ko d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public os8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(cm.M(56.0f), 0, 0, 0);
        addView(frameLayout, zdf.e(-1, -1, v18.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(cm.M(16.0f));
        b6Var.setPadding(cm.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, zdf.e(-1, -1, v18.D1));
        this.c = new t3b[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new t3b(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(cm.o());
            this.c[i].setDrawablePadding(cm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], zdf.e(-1, -2, 19));
        }
        ko koVar = new ko(activity, true, false, false);
        this.d = koVar;
        koVar.b(0.4f, 320L, i83.h);
        koVar.setTextSize(cm.M(14.0f));
        koVar.setGravity(19);
        koVar.setTextColor(-1);
        koVar.setEllipsizeByGradient(true);
        koVar.setImportantForAccessibility(1);
        koVar.setAccessibilityLiveRegion(1);
        this.a.addView(koVar, zdf.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        ko koVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = cm.q;
            int M = cm.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(koVar, (Property<ko, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(koVar, (Property<ko, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : cm.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(i83.h);
                this.f.start();
            } else {
                koVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                koVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : cm.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        koVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        koVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        t3b[] t3bVarArr = this.c;
        t3bVarArr[0].getPaint().setShadowLayer(cm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        t3bVarArr[1].getPaint().setShadowLayer(cm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(cm.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        t3b[] t3bVarArr = this.c;
        t3bVarArr[1].setAlpha(0.0f);
        t3bVarArr[1].setVisibility(8);
        CharSequence text = t3bVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            t3b t3bVar = t3bVarArr[0];
            t3bVar.V = 0.0f;
            t3bVar.b();
        }
        t3bVarArr[0].k(charSequence);
        t3bVarArr[0].setAlpha(1.0f);
        t3bVarArr[0].setTranslationX(0.0f);
        t3bVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        t3b[] t3bVarArr = this.c;
        CharSequence text = t3bVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        t3b t3bVar = t3bVarArr[1];
        t3b t3bVar2 = t3bVarArr[0];
        t3bVar.getClass();
        t3bVar.V = t3bVar2.V;
        t3bVar.b();
        t3bVarArr[1].k(t3bVarArr[0].getText());
        t3bVarArr[1].setRightPadding((int) this.r);
        t3b t3bVar3 = t3bVarArr[0];
        t3bVar3.V = 0.0f;
        t3bVar3.b();
        t3bVarArr[0].k(charSequence);
        float M = cm.M(8.0f) * (z2 ? 1 : -1);
        t3bVarArr[1].setTranslationX(0.0f);
        t3bVarArr[1].setTranslationY(0.0f);
        if (z) {
            t3bVarArr[0].setTranslationX(0.0f);
            t3bVarArr[0].setTranslationY(-M);
        } else {
            t3bVarArr[0].setTranslationX(-M);
            t3bVarArr[0].setTranslationY(0.0f);
        }
        t3bVarArr[0].setAlpha(0.0f);
        t3bVarArr[1].setAlpha(1.0f);
        t3bVarArr[0].setVisibility(0);
        t3bVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(t3bVarArr[1], (Property<t3b, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(t3bVarArr[0], (Property<t3b, Float>) property, 1.0f));
        t3b t3bVar4 = t3bVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(t3bVar4, (Property<t3b, Float>) (z ? property3 : property2), M));
        t3b t3bVar5 = t3bVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(t3bVar5, (Property<t3b, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new ra8(this, (byte) 20));
        this.e.setDuration(320L);
        this.e.setInterpolator(i83.h);
        this.e.start();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            t3b[] t3bVarArr = this.c;
            t3bVarArr[0].invalidate();
            t3bVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.e().b(this, v18.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.e().n(this, v18.n4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, cm.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = cm.m;
        int i4 = this.s;
        int i5 = cm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
