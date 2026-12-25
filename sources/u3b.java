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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u3b extends FrameLayout {
    public final q4b[] a;
    public q4b b;
    public q4b c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final /* synthetic */ v3b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3b(v3b v3bVar, Context context) {
        super(context);
        this.w = v3bVar;
        this.a = new q4b[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(q4b q4bVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31);
        q4bVar.forceLayout();
        q4bVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_31), makeMeasureSpec);
        int min = Math.min(i, q4bVar.getPaddingRight() + q4bVar.getSideDrawablesSize() + q4bVar.getTextWidth() + q4bVar.getPaddingLeft());
        if (min != q4bVar.getMeasuredWidth()) {
            q4bVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        q4b q4bVar = this.a[i];
        if (q4bVar != null) {
            this.r[i] = this.n;
            q4bVar.i(null);
            q4bVar.setLeftDrawable((Drawable) null);
            q4bVar.setDrawablePadding(cn.M(4.0f));
            byte b = this.n;
            v3b v3bVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(v3bVar.s0, PorterDuff.Mode.SRC_IN));
                q4bVar.i(new InsetDrawable(mutate, -cn.M(7.0f), 0, -cn.M(7.0f), 0));
                q4bVar.setRightDrawableTopPadding(-cn.M(1.0f));
                q4bVar.setDrawablePadding(cn.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.n == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(v3bVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    q4bVar.i(mutate2);
                    q4bVar.setRightDrawableTopPadding(cn.M(1.0f));
                } else {
                    q4bVar.setLeftDrawable(mutate2);
                    q4bVar.setLeftDrawableTopPadding(cn.M(1.0f));
                }
            }
        }
    }

    public final q4b b() {
        q4b q4bVar = new q4b(getContext());
        q4bVar.setGravity(17);
        q4bVar.setTextSize(14);
        q4bVar.setTextColor(this.w.t0);
        addView(q4bVar, eff.e(-2, -2, 51));
        return q4bVar;
    }

    public final void c(int i) {
        q4b[] q4bVarArr = this.a;
        if (q4bVarArr[i] != null) {
            return;
        }
        q4b q4bVar = new q4b(getContext());
        q4bVar.setGravity(17);
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(17);
        v3b v3bVar = this.w;
        q4bVar.setTextColor(v3bVar.s0);
        q4bVar.setEmojiColor(v3bVar.s0);
        q4bVar.setDrawablePadding(cn.M(4.0f));
        q4bVar.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        q4bVar.setRightDrawableTopPadding(-cn.M(1.0f));
        q4bVarArr[i] = q4bVar;
        if (this.n != 0) {
            a(i);
        }
        addView(q4bVar, 0, eff.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        q4b q4bVar = this.c;
        if (q4bVar != null) {
            q4bVar.animate().cancel();
            this.c.setVisibility(8);
        }
        q4b q4bVar2 = this.b;
        if (q4bVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            q4bVar2 = b();
            this.b = q4bVar2;
        }
        q4bVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, k93 k93Var) {
        c(0);
        byte b = 1;
        c(1);
        q4b[] q4bVarArr = this.a;
        q4b q4bVar = q4bVarArr[0];
        q4b q4bVar2 = q4bVarArr[1];
        q4bVarArr[0] = q4bVar2;
        q4bVarArr[1] = q4bVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        q4bVar2.animate().cancel();
        q4bVar2.k(charSequence);
        q4bVar2.setVisibility(0);
        q4bVar2.setAlpha(0.0f);
        int M = cn.M(16.0f);
        if (!z) {
            M = -M;
        }
        q4bVar2.setTranslationY(M);
        q4bVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(k93Var).start();
        q4bVar.animate().cancel();
        q4bVar.animate().alpha(0.0f).translationY(z ? -cn.M(16.0f) : cn.M(16.0f)).setDuration(j).setInterpolator(k93Var).withEndAction(new t3b(q4bVar, b)).start();
        requestLayout();
    }

    public final void g() {
        v3b v3bVar;
        int i = 0;
        while (true) {
            q4b[] q4bVarArr = this.a;
            int length = q4bVarArr.length;
            v3bVar = this.w;
            if (i >= length) {
                break;
            }
            q4b q4bVar = q4bVarArr[i];
            if (q4bVar != null) {
                q4bVar.setTextColor(v3bVar.s0);
                q4bVar.setEmojiColor(v3bVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? q4bVar.getLeftDrawable() : q4bVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(v3bVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        q4b q4bVar2 = this.b;
        if (q4bVar2 != null) {
            q4bVar2.setTextColor(v3bVar.t0);
        }
        q4b q4bVar3 = this.c;
        if (q4bVar3 != null) {
            q4bVar3.setTextColor(v3bVar.t0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        q4b q4bVar = this.b;
        boolean z2 = (q4bVar == null || q4bVar.getVisibility() == 8) ? false : true;
        q4b[] q4bVarArr = this.a;
        for (q4b q4bVar2 : q4bVarArr) {
            if (q4bVar2 != null && q4bVar2.getVisibility() != 8) {
                int M = z2 ? cn.M(5.0f) + (((i6 / 2) - q4bVar2.getTextHeight()) / 2) : (i6 - q4bVar2.getTextHeight()) / 2;
                int measuredWidth = q4bVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = M - q4bVar2.getPaddingTop();
                q4bVar2.layout(max, paddingTop, q4bVar2.getMeasuredWidth() + max, q4bVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            q4b[] q4bVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                q4b q4bVar3 = q4bVarArr2[i7];
                if (q4bVar3 != null && q4bVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - q4bVar3.getTextHeight()) / 2) + i8) - cn.M(2.0f);
                    int measuredWidth2 = q4bVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    q4bVar3.layout(max2, textHeight, q4bVar3.getMeasuredWidth() + max2, q4bVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != q4bVarArr[0] && childAt != q4bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        q4b[] q4bVarArr = this.a;
        for (q4b q4bVar : q4bVarArr) {
            if (q4bVar != null && q4bVar.getVisibility() != 8) {
                d(q4bVar, max, q4bVar.getPaddingBottom() + q4bVar.getPaddingTop() + cn.M(24.0f));
            }
        }
        q4b q4bVar2 = this.b;
        if (q4bVar2 != null && q4bVar2.getVisibility() != 8) {
            d(this.b, max, cn.M(20.0f));
        }
        q4b q4bVar3 = this.c;
        if (q4bVar3 != null && q4bVar3.getVisibility() != 8) {
            d(this.c, max, cn.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != q4bVarArr[0] && childAt != q4bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        q4b q4bVar = this.a[0];
        if (this.h == null || q4bVar == null || q4bVar.getVisibility() != 0) {
            this.s = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        v3b v3bVar = this.w;
        titlePillLeft = v3bVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = v3bVar.getTitlePillRight();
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
