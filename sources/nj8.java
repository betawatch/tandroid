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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class nj8 extends FrameLayout implements nt7 {
    public final FrameLayout a;
    public final b6 b;
    public final gta[] c;
    public final vn d;
    public AnimatorSet e;
    public AnimatorSet f;
    public boolean h;
    public ValueAnimator n;
    public float r;
    public int s;

    public nj8(Activity activity) {
        super(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.a = frameLayout;
        frameLayout.setPadding(pl.M(56.0f), 0, 0, 0);
        addView(frameLayout, j0f.e(-1, -1, rt7.D1));
        b6 b6Var = new b6(activity, (byte) 25);
        this.b = b6Var;
        b6Var.setPivotX(pl.M(16.0f));
        b6Var.setPadding(pl.M(16.0f), 0, 0, 0);
        b6Var.setClipToPadding(false);
        frameLayout.addView(b6Var, j0f.e(-1, -1, rt7.D1));
        this.c = new gta[2];
        for (int i = 0; i < 2; i++) {
            this.c[i] = new gta(activity);
            this.c[i].setGravity(19);
            this.c[i].setTextColor(-1);
            this.c[i].setTextSize(20);
            this.c[i].setTypeface(pl.o());
            this.c[i].setDrawablePadding(pl.M(4.0f));
            this.c[i].setScrollNonFitText(true);
            this.b.addView(this.c[i], j0f.e(-1, -2, 19));
        }
        vn vnVar = new vn(activity, true, false, false);
        this.d = vnVar;
        vnVar.b(0.4f, 320L, j63.h);
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setGravity(19);
        vnVar.setTextColor(-1);
        vnVar.setEllipsizeByGradient(true);
        vnVar.setImportantForAccessibility(1);
        vnVar.setAccessibilityLiveRegion(1);
        this.a.addView(vnVar, j0f.d(-1, 20.0f, 51, 16.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(CharSequence charSequence, boolean z) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        boolean z2 = !isEmpty;
        boolean z3 = this.h;
        vn vnVar = this.d;
        if (z2 != z3) {
            this.h = z2;
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            Point point = pl.q;
            int M = pl.M((!isEmpty ? 30 : 33) - (point.x > point.y ? 6 : 0));
            b6 b6Var = this.b;
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(ObjectAnimator.ofFloat(vnVar, (Property<vn, Float>) View.ALPHA, !isEmpty ? 1.0f : 0.0f));
                float[] fArr = {M};
                Property property = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(vnVar, (Property<vn, Float>) property, fArr));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) property, isEmpty ? 0.0f : pl.M(-12.0f)));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_X, !isEmpty ? 0.87f : 1.0f));
                arrayList.add(ObjectAnimator.ofFloat(b6Var, (Property<b6, Float>) View.SCALE_Y, isEmpty ? 1.0f : 0.87f));
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.f = animatorSet2;
                animatorSet2.playTogether(arrayList);
                this.f.setInterpolator(j63.h);
                this.f.start();
            } else {
                vnVar.setAlpha(!isEmpty ? 1.0f : 0.0f);
                vnVar.setTranslationY(M);
                b6Var.setTranslationY(isEmpty ? 0.0f : pl.M(-12.0f));
                b6Var.setScaleX(!isEmpty ? 0.87f : 1.0f);
                b6Var.setScaleY(isEmpty ? 1.0f : 0.87f);
            }
        }
        vnVar.c(charSequence, z, true);
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = null;
        }
        vnVar.setContentDescription(charSequence);
    }

    public final void b(boolean z) {
        gta[] gtaVarArr = this.c;
        gtaVarArr[0].getPaint().setShadowLayer(pl.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        gtaVarArr[1].getPaint().setShadowLayer(pl.O(0.66f), 0.0f, 1.0f, z ? 1912602624 : 0);
        this.d.getDrawable().s(pl.O(0.66f), 1.0f, z ? 1912602624 : 0);
    }

    public final void c(CharSequence charSequence) {
        gta[] gtaVarArr = this.c;
        gtaVarArr[1].setAlpha(0.0f);
        gtaVarArr[1].setVisibility(8);
        CharSequence text = gtaVarArr[0].getText();
        if (!(text == null ? false : TextUtils.equals(text.toString(), charSequence.toString()))) {
            gta gtaVar = gtaVarArr[0];
            gtaVar.S = 0.0f;
            gtaVar.b();
        }
        gtaVarArr[0].k(charSequence);
        gtaVarArr[0].setAlpha(1.0f);
        gtaVarArr[0].setTranslationX(0.0f);
        gtaVarArr[0].setTranslationY(0.0f);
    }

    public final void d(CharSequence charSequence, boolean z, boolean z2) {
        gta[] gtaVarArr = this.c;
        CharSequence text = gtaVarArr[0].getText();
        if (text == null ? false : TextUtils.equals(text.toString(), charSequence.toString())) {
            return;
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.e = null;
        }
        gta gtaVar = gtaVarArr[1];
        gta gtaVar2 = gtaVarArr[0];
        gtaVar.getClass();
        gtaVar.S = gtaVar2.S;
        gtaVar.b();
        gtaVarArr[1].k(gtaVarArr[0].getText());
        gtaVarArr[1].setRightPadding((int) this.r);
        gta gtaVar3 = gtaVarArr[0];
        gtaVar3.S = 0.0f;
        gtaVar3.b();
        gtaVarArr[0].k(charSequence);
        float M = pl.M(8.0f) * (z2 ? 1 : -1);
        gtaVarArr[1].setTranslationX(0.0f);
        gtaVarArr[1].setTranslationY(0.0f);
        if (z) {
            gtaVarArr[0].setTranslationX(0.0f);
            gtaVarArr[0].setTranslationY(-M);
        } else {
            gtaVarArr[0].setTranslationX(-M);
            gtaVarArr[0].setTranslationY(0.0f);
        }
        gtaVarArr[0].setAlpha(0.0f);
        gtaVarArr[1].setAlpha(1.0f);
        gtaVarArr[0].setVisibility(0);
        gtaVarArr[1].setVisibility(0);
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        arrayList.add(ObjectAnimator.ofFloat(gtaVarArr[1], (Property<gta, Float>) property, 0.0f));
        arrayList.add(ObjectAnimator.ofFloat(gtaVarArr[0], (Property<gta, Float>) property, 1.0f));
        gta gtaVar4 = gtaVarArr[1];
        Property property2 = View.TRANSLATION_X;
        Property property3 = View.TRANSLATION_Y;
        arrayList.add(ObjectAnimator.ofFloat(gtaVar4, (Property<gta, Float>) (z ? property3 : property2), M));
        gta gtaVar5 = gtaVarArr[0];
        if (z) {
            property2 = property3;
        }
        arrayList.add(ObjectAnimator.ofFloat(gtaVar5, (Property<gta, Float>) property2, 0.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.playTogether(arrayList);
        this.e.addListener(new e58(this, (byte) 17));
        this.e.setDuration(320L);
        this.e.setInterpolator(j63.h);
        this.e.start();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.n4) {
            gta[] gtaVarArr = this.c;
            gtaVarArr[0].invalidate();
            gtaVarArr[1].invalidate();
            this.d.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.e().n(this, rt7.n4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.a.layout(0, pl.m, i3 - i, i4 - i2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = pl.m;
        int i4 = this.s;
        int i5 = pl.q.y;
        if (i4 != i5) {
            this.s = i5;
            this.h = !this.h;
            a(this.d.getText(), false);
        }
        this.a.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2 - i3, TLObject.FLAG_30));
        setMeasuredDimension(size, size2);
    }
}
