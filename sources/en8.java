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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class en8 extends FrameLayout implements ax7 {
    public final FrameLayout a;
    public final zyf b;
    public final bwa[] c;
    public final vo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public en8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(nm.M(56.0f), 0, 0, 0);
        addView(frameLayout, euh.e(-1, -1, ex7.D1));
        zyf zyfVar = new zyf(activity, (byte) 1);
        this.b = zyfVar;
        zyfVar.setPivotX(nm.M(16.0f));
        zyfVar.setPadding(nm.M(16.0f), 0, 0, 0);
        zyfVar.setClipToPadding(false);
        frameLayout.addView(zyfVar, euh.e(-1, -1, ex7.D1));
        this.c = new bwa[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new bwa(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(nm.o());
            this.c[i].setDrawablePadding(nm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], euh.e(-1, -2, 19));
        }
        vo voVar = new vo(activity, true, false, false);
        this.d = voVar;
        voVar.b(0.4f, 320L, i63.h);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(19);
        voVar.setTextColor(-1);
        voVar.setEllipsizeByGradient(true);
        voVar.setImportantForAccessibility(1);
        voVar.setAccessibilityLiveRegion(1);
        this.a.addView(voVar, euh.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        vo voVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = nm.q;
            int M = nm.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            zyf zyfVar = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(voVar, (Property<vo, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(voVar, (Property<vo, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(zyfVar, (Property<zyf, Float>) property, isEmpty ? 0.0f : nm.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(zyfVar, (Property<zyf, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(zyfVar, (Property<zyf, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(i63.h);
                this.f.start();
            } else {
                voVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                voVar.setTranslationY(M);
                zyfVar.setTranslationY(isEmpty ? 0.0f : nm.M(-12.0f));
                zyfVar.setScaleX(!isEmpty ? 0.87f : 1.0f);
                zyfVar.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        voVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        voVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        bwa[] bwaVarArr = this.c;
        bwaVarArr[0].getPaint().setShadowLayer(nm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        bwaVarArr[1].getPaint().setShadowLayer(nm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(nm.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        bwa[] bwaVarArr = this.c;
        bwaVarArr[1].setAlpha(0.0f);
        bwaVarArr[1].setVisibility(8);
        CharSequence text = bwaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            bwa bwaVar = bwaVarArr[0];
            bwaVar.V = 0.0f;
            bwaVar.b();
        }
        bwaVarArr[0].k(charSequence);
        bwaVarArr[0].setAlpha(1.0f);
        bwaVarArr[0].setTranslationX(0.0f);
        bwaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        bwa[] bwaVarArr = this.c;
        CharSequence text = bwaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        bwa bwaVar = bwaVarArr[1];
        bwa bwaVar2 = bwaVarArr[0];
        bwaVar.getClass();
        bwaVar.V = bwaVar2.V;
        bwaVar.b();
        bwaVarArr[1].k(bwaVarArr[0].getText());
        bwaVarArr[1].setRightPadding((int) this.r);
        bwa bwaVar3 = bwaVarArr[0];
        bwaVar3.V = 0.0f;
        bwaVar3.b();
        bwaVarArr[0].k(charSequence);
        float M = nm.M(8.0f) * (z2 ? 1 : -1);
        bwaVarArr[1].setTranslationX(0.0f);
        bwaVarArr[1].setTranslationY(0.0f);
        if (z) {
            bwaVarArr[0].setTranslationX(0.0f);
            bwaVarArr[0].setTranslationY(-M);
        } else {
            bwaVarArr[0].setTranslationX(-M);
            bwaVarArr[0].setTranslationY(0.0f);
        }
        bwaVarArr[0].setAlpha(0.0f);
        bwaVarArr[1].setAlpha(1.0f);
        bwaVarArr[0].setVisibility(0);
        bwaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(bwaVarArr[1], (Property<bwa, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(bwaVarArr[0], (Property<bwa, Float>) property, 1.0f));
        bwa bwaVar4 = bwaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(bwaVar4, (Property<bwa, Float>) (z ? property3 : property2), M));
        bwa bwaVar5 = bwaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(bwaVar5, (Property<bwa, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new my7(this, (byte) 23));
        this.e.setDuration(320L);
        this.e.setInterpolator(i63.h);
        this.e.start();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
            bwa[] bwaVarArr = this.c;
            bwaVarArr[0].invalidate();
            bwaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.e().b(this, ex7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.e().n(this, ex7.r4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, nm.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = nm.m;
        int i4 = this.s;
        int i5 = nm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
