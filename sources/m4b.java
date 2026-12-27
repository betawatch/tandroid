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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m4b extends FrameLayout {
    public final i5b[] a;
    public i5b b;
    public i5b c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final /* synthetic */ n4b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4b(n4b n4bVar, Context context) {
        super(context);
        this.w = n4bVar;
        this.a = new i5b[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(i5b i5bVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31);
        i5bVar.forceLayout();
        i5bVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_31), makeMeasureSpec);
        int min = Math.min(i, i5bVar.getPaddingRight() + i5bVar.getSideDrawablesSize() + i5bVar.getTextWidth() + i5bVar.getPaddingLeft());
        if (min != i5bVar.getMeasuredWidth()) {
            i5bVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        i5b i5bVar = this.a[i];
        if (i5bVar != null) {
            this.r[i] = this.n;
            i5bVar.i(null);
            i5bVar.setLeftDrawable((Drawable) null);
            i5bVar.setDrawablePadding(an.M(4.0f));
            byte b = this.n;
            n4b n4bVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(n4bVar.s0, PorterDuff.Mode.SRC_IN));
                i5bVar.i(new InsetDrawable(mutate, -an.M(7.0f), 0, -an.M(7.0f), 0));
                i5bVar.setRightDrawableTopPadding(-an.M(1.0f));
                i5bVar.setDrawablePadding(an.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.n == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(n4bVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    i5bVar.i(mutate2);
                    i5bVar.setRightDrawableTopPadding(an.M(1.0f));
                } else {
                    i5bVar.setLeftDrawable(mutate2);
                    i5bVar.setLeftDrawableTopPadding(an.M(1.0f));
                }
            }
        }
    }

    public final i5b b() {
        i5b i5bVar = new i5b(getContext());
        i5bVar.setGravity(17);
        i5bVar.setTextSize(14);
        i5bVar.setTextColor(this.w.t0);
        addView(i5bVar, tzg.e(-2, -2, 51));
        return i5bVar;
    }

    public final void c(int i) {
        i5b[] i5bVarArr = this.a;
        if (i5bVarArr[i] != null) {
            return;
        }
        i5b i5bVar = new i5b(getContext());
        i5bVar.setGravity(17);
        i5bVar.setTypeface(an.o());
        i5bVar.setTextSize(17);
        n4b n4bVar = this.w;
        i5bVar.setTextColor(n4bVar.s0);
        i5bVar.setEmojiColor(n4bVar.s0);
        i5bVar.setDrawablePadding(an.M(4.0f));
        i5bVar.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        i5bVar.setRightDrawableTopPadding(-an.M(1.0f));
        i5bVarArr[i] = i5bVar;
        if (this.n != 0) {
            a(i);
        }
        addView(i5bVar, 0, tzg.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        i5b i5bVar = this.c;
        if (i5bVar != null) {
            i5bVar.animate().cancel();
            this.c.setVisibility(8);
        }
        i5b i5bVar2 = this.b;
        if (i5bVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            i5bVar2 = b();
            this.b = i5bVar2;
        }
        i5bVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, d93 d93Var) {
        c(0);
        byte b = 1;
        c(1);
        i5b[] i5bVarArr = this.a;
        i5b i5bVar = i5bVarArr[0];
        i5b i5bVar2 = i5bVarArr[1];
        i5bVarArr[0] = i5bVar2;
        i5bVarArr[1] = i5bVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        i5bVar2.animate().cancel();
        i5bVar2.k(charSequence);
        i5bVar2.setVisibility(0);
        i5bVar2.setAlpha(0.0f);
        int M = an.M(16.0f);
        if (!z) {
            M = -M;
        }
        i5bVar2.setTranslationY(M);
        i5bVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(d93Var).start();
        i5bVar.animate().cancel();
        i5bVar.animate().alpha(0.0f).translationY(z ? -an.M(16.0f) : an.M(16.0f)).setDuration(j).setInterpolator(d93Var).withEndAction(new l4b(i5bVar, b)).start();
        requestLayout();
    }

    public final void g() {
        n4b n4bVar;
        int i = 0;
        while (true) {
            i5b[] i5bVarArr = this.a;
            int length = i5bVarArr.length;
            n4bVar = this.w;
            if (i >= length) {
                break;
            }
            i5b i5bVar = i5bVarArr[i];
            if (i5bVar != null) {
                i5bVar.setTextColor(n4bVar.s0);
                i5bVar.setEmojiColor(n4bVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? i5bVar.getLeftDrawable() : i5bVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(n4bVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        i5b i5bVar2 = this.b;
        if (i5bVar2 != null) {
            i5bVar2.setTextColor(n4bVar.t0);
        }
        i5b i5bVar3 = this.c;
        if (i5bVar3 != null) {
            i5bVar3.setTextColor(n4bVar.t0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        i5b i5bVar = this.b;
        boolean z2 = (i5bVar == null || i5bVar.getVisibility() == 8) ? false : true;
        i5b[] i5bVarArr = this.a;
        for (i5b i5bVar2 : i5bVarArr) {
            if (i5bVar2 != null && i5bVar2.getVisibility() != 8) {
                int M = z2 ? an.M(5.0f) + (((i6 / 2) - i5bVar2.getTextHeight()) / 2) : (i6 - i5bVar2.getTextHeight()) / 2;
                int measuredWidth = i5bVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = M - i5bVar2.getPaddingTop();
                i5bVar2.layout(max, paddingTop, i5bVar2.getMeasuredWidth() + max, i5bVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            i5b[] i5bVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                i5b i5bVar3 = i5bVarArr2[i7];
                if (i5bVar3 != null && i5bVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - i5bVar3.getTextHeight()) / 2) + i8) - an.M(2.0f);
                    int measuredWidth2 = i5bVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    i5bVar3.layout(max2, textHeight, i5bVar3.getMeasuredWidth() + max2, i5bVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != i5bVarArr[0] && childAt != i5bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        i5b[] i5bVarArr = this.a;
        for (i5b i5bVar : i5bVarArr) {
            if (i5bVar != null && i5bVar.getVisibility() != 8) {
                d(i5bVar, max, i5bVar.getPaddingBottom() + i5bVar.getPaddingTop() + an.M(24.0f));
            }
        }
        i5b i5bVar2 = this.b;
        if (i5bVar2 != null && i5bVar2.getVisibility() != 8) {
            d(this.b, max, an.M(20.0f));
        }
        i5b i5bVar3 = this.c;
        if (i5bVar3 != null && i5bVar3.getVisibility() != 8) {
            d(this.c, max, an.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != i5bVarArr[0] && childAt != i5bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        i5b i5bVar = this.a[0];
        if (this.h == null || i5bVar == null || i5bVar.getVisibility() != 0) {
            this.s = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        n4b n4bVar = this.w;
        titlePillLeft = n4bVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = n4bVar.getTitlePillRight();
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
