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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nf8 extends FrameLayout implements kp7 {
    public final FrameLayout a;
    public final b6 b;
    public final yoa[] c;
    public final jo d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public nf8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(hm.L(56.0f), 0, 0, 0);
        addView(frameLayout, dve.e(-1, -1, op7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(hm.L(16.0f));
        b6Var.setPadding(hm.L(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, dve.e(-1, -1, op7.D1));
        this.c = new yoa[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new yoa(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(hm.o());
            this.c[i].setDrawablePadding(hm.L(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], dve.e(-1, -2, 19));
        }
        jo joVar = new jo(activity, true, false, false);
        this.d = joVar;
        joVar.b(0.4f, 320L, r53.h);
        joVar.setTextSize(hm.L(14.0f));
        joVar.setGravity(19);
        joVar.setTextColor(-1);
        joVar.setEllipsizeByGradient(true);
        joVar.setImportantForAccessibility(1);
        joVar.setAccessibilityLiveRegion(1);
        this.a.addView(joVar, dve.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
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
            Point point = hm.q;
            int L = hm.L((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(joVar, (Property<jo, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {L};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(joVar, (Property<jo, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : hm.L(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(r53.h);
                this.f.start();
            } else {
                joVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                joVar.setTranslationY(L);
                b6Var.setTranslationY(isEmpty ? 0.0f : hm.L(-12.0f));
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
        yoa[] yoaVarArr = this.c;
        yoaVarArr[0].getPaint().setShadowLayer(hm.N(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        yoaVarArr[1].getPaint().setShadowLayer(hm.N(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(hm.N(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        yoa[] yoaVarArr = this.c;
        yoaVarArr[1].setAlpha(0.0f);
        yoaVarArr[1].setVisibility(8);
        CharSequence text = yoaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            yoa yoaVar = yoaVarArr[0];
            yoaVar.S = 0.0f;
            yoaVar.b();
        }
        yoaVarArr[0].k(charSequence);
        yoaVarArr[0].setAlpha(1.0f);
        yoaVarArr[0].setTranslationX(0.0f);
        yoaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        yoa[] yoaVarArr = this.c;
        CharSequence text = yoaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        yoa yoaVar = yoaVarArr[1];
        yoa yoaVar2 = yoaVarArr[0];
        yoaVar.getClass();
        yoaVar.S = yoaVar2.S;
        yoaVar.b();
        yoaVarArr[1].k(yoaVarArr[0].getText());
        yoaVarArr[1].setRightPadding((int) this.r);
        yoa yoaVar3 = yoaVarArr[0];
        yoaVar3.S = 0.0f;
        yoaVar3.b();
        yoaVarArr[0].k(charSequence);
        float L = hm.L(8.0f) * (z2 ? 1 : -1);
        yoaVarArr[1].setTranslationX(0.0f);
        yoaVarArr[1].setTranslationY(0.0f);
        if (z) {
            yoaVarArr[0].setTranslationX(0.0f);
            yoaVarArr[0].setTranslationY(-L);
        } else {
            yoaVarArr[0].setTranslationX(-L);
            yoaVarArr[0].setTranslationY(0.0f);
        }
        yoaVarArr[0].setAlpha(0.0f);
        yoaVarArr[1].setAlpha(1.0f);
        yoaVarArr[0].setVisibility(0);
        yoaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(yoaVarArr[1], (Property<yoa, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(yoaVarArr[0], (Property<yoa, Float>) property, 1.0f));
        yoa yoaVar4 = yoaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(yoaVar4, (Property<yoa, Float>) (z ? property3 : property2), L));
        yoa yoaVar5 = yoaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(yoaVar5, (Property<yoa, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new t88(this, (byte) 13));
        this.e.setDuration(320L);
        this.e.setInterpolator(r53.h);
        this.e.start();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            yoa[] yoaVarArr = this.c;
            yoaVarArr[0].invalidate();
            yoaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.e().b(this, op7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.e().n(this, op7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, hm.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = hm.m;
        int i4 = this.s;
        int i5 = hm.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
