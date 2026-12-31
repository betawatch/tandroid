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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ji8 extends FrameLayout implements ss7 {
    public final FrameLayout a;
    public final r6g b;
    public final kpa[] c;
    public final xo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public ji8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(pm.M(56.0f), 0, 0, 0);
        addView(frameLayout, g2i.e(-1, -1, ws7.D1));
        r6g r6gVar = new r6g(activity, (byte) 1);
        this.b = r6gVar;
        r6gVar.setPivotX(pm.M(16.0f));
        r6gVar.setPadding(pm.M(16.0f), 0, 0, 0);
        r6gVar.setClipToPadding(false);
        frameLayout.addView(r6gVar, g2i.e(-1, -1, ws7.D1));
        this.c = new kpa[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new kpa(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(pm.o());
            this.c[i].setDrawablePadding(pm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], g2i.e(-1, -2, 19));
        }
        xo xoVar = new xo(activity, true, false, false);
        this.d = xoVar;
        xoVar.b(0.4f, 320L, t43.h);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(19);
        xoVar.setTextColor(-1);
        xoVar.setEllipsizeByGradient(true);
        xoVar.setImportantForAccessibility(1);
        xoVar.setAccessibilityLiveRegion(1);
        this.a.addView(xoVar, g2i.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        xo xoVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = pm.q;
            int M = pm.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            r6g r6gVar = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(xoVar, (Property<xo, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(xoVar, (Property<xo, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(r6gVar, (Property<r6g, Float>) property, isEmpty ? 0.0f : pm.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(r6gVar, (Property<r6g, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(r6gVar, (Property<r6g, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(t43.h);
                this.f.start();
            } else {
                xoVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                xoVar.setTranslationY(M);
                r6gVar.setTranslationY(isEmpty ? 0.0f : pm.M(-12.0f));
                r6gVar.setScaleX(!isEmpty ? 0.87f : 1.0f);
                r6gVar.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        xoVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        xoVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        kpa[] kpaVarArr = this.c;
        kpaVarArr[0].getPaint().setShadowLayer(pm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        kpaVarArr[1].getPaint().setShadowLayer(pm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(pm.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        kpa[] kpaVarArr = this.c;
        kpaVarArr[1].setAlpha(0.0f);
        kpaVarArr[1].setVisibility(8);
        CharSequence text = kpaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            kpa kpaVar = kpaVarArr[0];
            kpaVar.V = 0.0f;
            kpaVar.b();
        }
        kpaVarArr[0].k(charSequence);
        kpaVarArr[0].setAlpha(1.0f);
        kpaVarArr[0].setTranslationX(0.0f);
        kpaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        kpa[] kpaVarArr = this.c;
        CharSequence text = kpaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        kpa kpaVar = kpaVarArr[1];
        kpa kpaVar2 = kpaVarArr[0];
        kpaVar.getClass();
        kpaVar.V = kpaVar2.V;
        kpaVar.b();
        kpaVarArr[1].k(kpaVarArr[0].getText());
        kpaVarArr[1].setRightPadding((int) this.r);
        kpa kpaVar3 = kpaVarArr[0];
        kpaVar3.V = 0.0f;
        kpaVar3.b();
        kpaVarArr[0].k(charSequence);
        float M = pm.M(8.0f) * (z2 ? 1 : -1);
        kpaVarArr[1].setTranslationX(0.0f);
        kpaVarArr[1].setTranslationY(0.0f);
        if (z) {
            kpaVarArr[0].setTranslationX(0.0f);
            kpaVarArr[0].setTranslationY(-M);
        } else {
            kpaVarArr[0].setTranslationX(-M);
            kpaVarArr[0].setTranslationY(0.0f);
        }
        kpaVarArr[0].setAlpha(0.0f);
        kpaVarArr[1].setAlpha(1.0f);
        kpaVarArr[0].setVisibility(0);
        kpaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(kpaVarArr[1], (Property<kpa, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(kpaVarArr[0], (Property<kpa, Float>) property, 1.0f));
        kpa kpaVar4 = kpaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(kpaVar4, (Property<kpa, Float>) (z ? property3 : property2), M));
        kpa kpaVar5 = kpaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(kpaVar5, (Property<kpa, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new eu7(this, (byte) 23));
        this.e.setDuration(320L);
        this.e.setInterpolator(t43.h);
        this.e.start();
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            kpa[] kpaVarArr = this.c;
            kpaVarArr[0].invalidate();
            kpaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.e().b(this, ws7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.e().n(this, ws7.r4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, pm.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = pm.m;
        int i4 = this.s;
        int i5 = pm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
