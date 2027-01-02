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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pf8 extends FrameLayout implements fq7 {
    public final FrameLayout a;
    public final n6g b;
    public final nka[] c;
    public final xo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public pf8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(pm.M(56.0f), 0, 0, 0);
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
        n6g n6gVar = new n6g(activity, (byte) 1);
        this.b = n6gVar;
        n6gVar.setPivotX(pm.M(16.0f));
        n6gVar.setPadding(pm.M(16.0f), 0, 0, 0);
        n6gVar.setClipToPadding(false);
        frameLayout.addView(n6gVar, f2i.e(-1, -1, jq7.D1));
        this.c = new nka[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new nka(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(pm.o());
            this.c[i].setDrawablePadding(pm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], f2i.e(-1, -2, 19));
        }
        xo xoVar = new xo(activity, true, false, false);
        this.d = xoVar;
        xoVar.b(0.4f, 320L, q33.h);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(19);
        xoVar.setTextColor(-1);
        xoVar.setEllipsizeByGradient(true);
        xoVar.setImportantForAccessibility(1);
        xoVar.setAccessibilityLiveRegion(1);
        this.a.addView(xoVar, f2i.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
            n6g n6gVar = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(xoVar, (Property<xo, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(xoVar, (Property<xo, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(n6gVar, (Property<n6g, Float>) property, isEmpty ? 0.0f : pm.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(n6gVar, (Property<n6g, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(n6gVar, (Property<n6g, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(q33.h);
                this.f.start();
            } else {
                xoVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                xoVar.setTranslationY(M);
                n6gVar.setTranslationY(isEmpty ? 0.0f : pm.M(-12.0f));
                n6gVar.setScaleX(!isEmpty ? 0.87f : 1.0f);
                n6gVar.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        xoVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        xoVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        nka[] nkaVarArr = this.c;
        nkaVarArr[0].getPaint().setShadowLayer(pm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        nkaVarArr[1].getPaint().setShadowLayer(pm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(pm.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        nka[] nkaVarArr = this.c;
        nkaVarArr[1].setAlpha(0.0f);
        nkaVarArr[1].setVisibility(8);
        CharSequence text = nkaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            nka nkaVar = nkaVarArr[0];
            nkaVar.V = 0.0f;
            nkaVar.b();
        }
        nkaVarArr[0].k(charSequence);
        nkaVarArr[0].setAlpha(1.0f);
        nkaVarArr[0].setTranslationX(0.0f);
        nkaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        nka[] nkaVarArr = this.c;
        CharSequence text = nkaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        nka nkaVar = nkaVarArr[1];
        nka nkaVar2 = nkaVarArr[0];
        nkaVar.getClass();
        nkaVar.V = nkaVar2.V;
        nkaVar.b();
        nkaVarArr[1].k(nkaVarArr[0].getText());
        nkaVarArr[1].setRightPadding((int) this.r);
        nka nkaVar3 = nkaVarArr[0];
        nkaVar3.V = 0.0f;
        nkaVar3.b();
        nkaVarArr[0].k(charSequence);
        float M = pm.M(8.0f) * (z2 ? 1 : -1);
        nkaVarArr[1].setTranslationX(0.0f);
        nkaVarArr[1].setTranslationY(0.0f);
        if (z) {
            nkaVarArr[0].setTranslationX(0.0f);
            nkaVarArr[0].setTranslationY(-M);
        } else {
            nkaVarArr[0].setTranslationX(-M);
            nkaVarArr[0].setTranslationY(0.0f);
        }
        nkaVarArr[0].setAlpha(0.0f);
        nkaVarArr[1].setAlpha(1.0f);
        nkaVarArr[0].setVisibility(0);
        nkaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(nkaVarArr[1], (Property<nka, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(nkaVarArr[0], (Property<nka, Float>) property, 1.0f));
        nka nkaVar4 = nkaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(nkaVar4, (Property<nka, Float>) (z ? property3 : property2), M));
        nka nkaVar5 = nkaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(nkaVar5, (Property<nka, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new rr7(this, (byte) 23));
        this.e.setDuration(320L);
        this.e.setInterpolator(q33.h);
        this.e.start();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            nka[] nkaVarArr = this.c;
            nkaVarArr[0].invalidate();
            nkaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.e().b(this, jq7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.e().n(this, jq7.r4);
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
