// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pta extends FrameLayout {
    public final kua[] a;
    public kua b;
    public kua c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final /* synthetic */ qta w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pta(qta qtaVar, Context context) {
        super(context);
        this.w = qtaVar;
        this.a = new kua[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        kua kuaVar = this.a[i];
        if (kuaVar != null) {
            this.r[i] = this.n;
            kuaVar.i(null);
            kuaVar.setLeftDrawable((Drawable) null);
            kuaVar.setDrawablePadding(am.M(4.0f));
            byte b = this.n;
            qta qtaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(qtaVar.p0, PorterDuff.Mode.SRC_IN));
                kuaVar.i(new InsetDrawable(mutate, -am.M(7.0f), 0, -am.M(7.0f), 0));
                kuaVar.setRightDrawableTopPadding(-am.M(1.0f));
                kuaVar.setDrawablePadding(am.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.n == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(qtaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    kuaVar.i(mutate2);
                    kuaVar.setRightDrawableTopPadding(am.M(1.0f));
                } else {
                    kuaVar.setLeftDrawable(mutate2);
                    kuaVar.setLeftDrawableTopPadding(am.M(1.0f));
                }
            }
        }
    }

    public final kua b() {
        kua kuaVar = new kua(getContext());
        kuaVar.setGravity(17);
        kuaVar.setTextSize(14);
        kuaVar.setTextColor(this.w.q0);
        addView(kuaVar, b1f.e(-2, -2, 51));
        return kuaVar;
    }

    public final void c(int i) {
        kua[] kuaVarArr = this.a;
        if (kuaVarArr[i] != null) {
            return;
        }
        kua kuaVar = new kua(getContext());
        kuaVar.setGravity(17);
        kuaVar.setTypeface(am.o());
        kuaVar.setTextSize(17);
        qta qtaVar = this.w;
        kuaVar.setTextColor(qtaVar.p0);
        kuaVar.setEmojiColor(qtaVar.p0);
        kuaVar.setDrawablePadding(am.M(4.0f));
        kuaVar.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        kuaVar.setRightDrawableTopPadding(-am.M(1.0f));
        kuaVarArr[i] = kuaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(kuaVar, 0, b1f.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        kua kuaVar = this.c;
        if (kuaVar != null) {
            kuaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        kua kuaVar2 = this.b;
        if (kuaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            kuaVar2 = b();
            this.b = kuaVar2;
        }
        kuaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, r63 r63Var) {
        c(0);
        byte b = 1;
        c(1);
        kua[] kuaVarArr = this.a;
        kua kuaVar = kuaVarArr[0];
        kua kuaVar2 = kuaVarArr[1];
        kuaVarArr[0] = kuaVar2;
        kuaVarArr[1] = kuaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        kuaVar2.animate().cancel();
        kuaVar2.k(charSequence);
        kuaVar2.setVisibility(0);
        kuaVar2.setAlpha(0.0f);
        int M = am.M(16.0f);
        if (!z) {
            M = -M;
        }
        kuaVar2.setTranslationY(M);
        kuaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(r63Var).start();
        kuaVar.animate().cancel();
        kuaVar.animate().alpha(0.0f).translationY(z ? -am.M(16.0f) : am.M(16.0f)).setDuration(j).setInterpolator(r63Var).withEndAction(new ota(kuaVar, b)).start();
        requestLayout();
    }

    public final void f() {
        qta qtaVar;
        int i = 0;
        while (true) {
            kua[] kuaVarArr = this.a;
            int length = kuaVarArr.length;
            qtaVar = this.w;
            if (i >= length) {
                break;
            }
            kua kuaVar = kuaVarArr[i];
            if (kuaVar != null) {
                kuaVar.setTextColor(qtaVar.p0);
                kuaVar.setEmojiColor(qtaVar.p0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? kuaVar.getLeftDrawable() : kuaVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(qtaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        kua kuaVar2 = this.b;
        if (kuaVar2 != null) {
            kuaVar2.setTextColor(qtaVar.q0);
        }
        kua kuaVar3 = this.c;
        if (kuaVar3 != null) {
            kuaVar3.setTextColor(qtaVar.q0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        kua kuaVar = this.b;
        boolean z2 = (kuaVar == null || kuaVar.getVisibility() == 8) ? false : true;
        kua[] kuaVarArr = this.a;
        for (kua kuaVar2 : kuaVarArr) {
            if (kuaVar2 != null && kuaVar2.getVisibility() != 8) {
                int M = z2 ? am.M(5.0f) + (((i6 / 2) - kuaVar2.getTextHeight()) / 2) : (i6 - kuaVar2.getTextHeight()) / 2;
                int measuredWidth = kuaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = M - kuaVar2.getPaddingTop();
                kuaVar2.layout(max, paddingTop, kuaVar2.getMeasuredWidth() + max, kuaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            kua[] kuaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                kua kuaVar3 = kuaVarArr2[i7];
                if (kuaVar3 != null && kuaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - kuaVar3.getTextHeight()) / 2) + i8) - am.M(2.0f);
                    int measuredWidth2 = kuaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    kuaVar3.layout(max2, textHeight, kuaVar3.getMeasuredWidth() + max2, kuaVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != kuaVarArr[0] && childAt != kuaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int i10 = layoutParams.leftMargin;
                int measuredHeight = (((i6 - childAt.getMeasuredHeight()) / 2) + layoutParams.topMargin) - layoutParams.bottomMargin;
                childAt.layout(i10, measuredHeight, childAt.getMeasuredWidth() + i10, childAt.getMeasuredHeight() + measuredHeight);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int max = Math.max(0, (size - this.e) - this.f);
        kua[] kuaVarArr = this.a;
        for (kua kuaVar : kuaVarArr) {
            if (kuaVar != null && kuaVar.getVisibility() != 8) {
                kuaVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(kuaVar.getPaddingBottom() + kuaVar.getPaddingTop() + am.M(24.0f), TLObject.FLAG_31));
            }
        }
        kua kuaVar2 = this.b;
        if (kuaVar2 != null && kuaVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_31));
        }
        kua kuaVar3 = this.c;
        if (kuaVar3 != null && kuaVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_31));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != kuaVarArr[0] && childAt != kuaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, 0, i2, 0);
            }
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float titlePillLeft;
        boolean z;
        int actionMasked;
        float titlePillRight;
        kua kuaVar = this.a[0];
        if (this.h == null || kuaVar == null || kuaVar.getVisibility() != 0) {
            this.s = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        qta qtaVar = this.w;
        titlePillLeft = qtaVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = qtaVar.getTitlePillRight();
            if (x <= titlePillRight && y >= 0.0f && y <= getHeight()) {
                z = true;
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    this.s = z;
                    return z;
                }
                if (actionMasked != 1) {
                    if (actionMasked != 3) {
                        return this.s;
                    }
                    this.s = false;
                    return true;
                }
                if (this.s && z) {
                    playSoundEffect(0);
                    this.h.run();
                }
                this.s = false;
                return true;
            }
        }
        z = false;
        actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
        }
    }
}
