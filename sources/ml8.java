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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ml8 extends FrameLayout implements uv7 {
    public final FrameLayout a;
    public final cvf b;
    public final hua[] c;
    public final vo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public ml8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(nm.M(56.0f), 0, 0, 0);
        addView(frameLayout, nqh.e(-1, -1, yv7.D1));
        cvf cvfVar = new cvf(activity, (byte) 1);
        this.b = cvfVar;
        cvfVar.setPivotX(nm.M(16.0f));
        cvfVar.setPadding(nm.M(16.0f), 0, 0, 0);
        cvfVar.setClipToPadding(false);
        frameLayout.addView(cvfVar, nqh.e(-1, -1, yv7.D1));
        this.c = new hua[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new hua(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(nm.o());
            this.c[i].setDrawablePadding(nm.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], nqh.e(-1, -2, 19));
        }
        vo voVar = new vo(activity, true, false, false);
        this.d = voVar;
        voVar.b(0.4f, 320L, h63.h);
        voVar.setTextSize(nm.M(14.0f));
        voVar.setGravity(19);
        voVar.setTextColor(-1);
        voVar.setEllipsizeByGradient(true);
        voVar.setImportantForAccessibility(1);
        voVar.setAccessibilityLiveRegion(1);
        this.a.addView(voVar, nqh.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
            cvf cvfVar = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(voVar, (Property<vo, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(voVar, (Property<vo, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(cvfVar, (Property<cvf, Float>) property, isEmpty ? 0.0f : nm.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(cvfVar, (Property<cvf, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(cvfVar, (Property<cvf, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(h63.h);
                this.f.start();
            } else {
                voVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                voVar.setTranslationY(M);
                cvfVar.setTranslationY(isEmpty ? 0.0f : nm.M(-12.0f));
                cvfVar.setScaleX(!isEmpty ? 0.87f : 1.0f);
                cvfVar.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        voVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        voVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        hua[] huaVarArr = this.c;
        huaVarArr[0].getPaint().setShadowLayer(nm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        huaVarArr[1].getPaint().setShadowLayer(nm.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(nm.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        hua[] huaVarArr = this.c;
        huaVarArr[1].setAlpha(0.0f);
        huaVarArr[1].setVisibility(8);
        CharSequence text = huaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            hua huaVar = huaVarArr[0];
            huaVar.V = 0.0f;
            huaVar.b();
        }
        huaVarArr[0].k(charSequence);
        huaVarArr[0].setAlpha(1.0f);
        huaVarArr[0].setTranslationX(0.0f);
        huaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        hua[] huaVarArr = this.c;
        CharSequence text = huaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        hua huaVar = huaVarArr[1];
        hua huaVar2 = huaVarArr[0];
        huaVar.getClass();
        huaVar.V = huaVar2.V;
        huaVar.b();
        huaVarArr[1].k(huaVarArr[0].getText());
        huaVarArr[1].setRightPadding((int) this.r);
        hua huaVar3 = huaVarArr[0];
        huaVar3.V = 0.0f;
        huaVar3.b();
        huaVarArr[0].k(charSequence);
        float M = nm.M(8.0f) * (z2 ? 1 : -1);
        huaVarArr[1].setTranslationX(0.0f);
        huaVarArr[1].setTranslationY(0.0f);
        if (z) {
            huaVarArr[0].setTranslationX(0.0f);
            huaVarArr[0].setTranslationY(-M);
        } else {
            huaVarArr[0].setTranslationX(-M);
            huaVarArr[0].setTranslationY(0.0f);
        }
        huaVarArr[0].setAlpha(0.0f);
        huaVarArr[1].setAlpha(1.0f);
        huaVarArr[0].setVisibility(0);
        huaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(huaVarArr[1], (Property<hua, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(huaVarArr[0], (Property<hua, Float>) property, 1.0f));
        hua huaVar4 = huaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(huaVar4, (Property<hua, Float>) (z ? property3 : property2), M));
        hua huaVar5 = huaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(huaVar5, (Property<hua, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new gx7(this, (byte) 23));
        this.e.setDuration(320L);
        this.e.setInterpolator(h63.h);
        this.e.start();
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            hua[] huaVarArr = this.c;
            huaVarArr[0].invalidate();
            huaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.e().b(this, yv7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.e().n(this, yv7.r4);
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
