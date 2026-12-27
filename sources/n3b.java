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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n3b extends FrameLayout {
    public final j4b[] a;
    public j4b b;
    public j4b c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final /* synthetic */ o3b w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3b(o3b o3bVar, Context context) {
        super(context);
        this.w = o3bVar;
        this.a = new j4b[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(j4b j4bVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31);
        j4bVar.forceLayout();
        j4bVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_31), makeMeasureSpec);
        int min = Math.min(i, j4bVar.getPaddingRight() + j4bVar.getSideDrawablesSize() + j4bVar.getTextWidth() + j4bVar.getPaddingLeft());
        if (min != j4bVar.getMeasuredWidth()) {
            j4bVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        j4b j4bVar = this.a[i];
        if (j4bVar != null) {
            this.r[i] = this.n;
            j4bVar.i(null);
            j4bVar.setLeftDrawable((Drawable) null);
            j4bVar.setDrawablePadding(an.M(4.0f));
            byte b = this.n;
            o3b o3bVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(o3bVar.s0, PorterDuff.Mode.SRC_IN));
                j4bVar.i(new InsetDrawable(mutate, -an.M(7.0f), 0, -an.M(7.0f), 0));
                j4bVar.setRightDrawableTopPadding(-an.M(1.0f));
                j4bVar.setDrawablePadding(an.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.n == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(o3bVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    j4bVar.i(mutate2);
                    j4bVar.setRightDrawableTopPadding(an.M(1.0f));
                } else {
                    j4bVar.setLeftDrawable(mutate2);
                    j4bVar.setLeftDrawableTopPadding(an.M(1.0f));
                }
            }
        }
    }

    public final j4b b() {
        j4b j4bVar = new j4b(getContext());
        j4bVar.setGravity(17);
        j4bVar.setTextSize(14);
        j4bVar.setTextColor(this.w.t0);
        addView(j4bVar, hyg.e(-2, -2, 51));
        return j4bVar;
    }

    public final void c(int i) {
        j4b[] j4bVarArr = this.a;
        if (j4bVarArr[i] != null) {
            return;
        }
        j4b j4bVar = new j4b(getContext());
        j4bVar.setGravity(17);
        j4bVar.setTypeface(an.o());
        j4bVar.setTextSize(17);
        o3b o3bVar = this.w;
        j4bVar.setTextColor(o3bVar.s0);
        j4bVar.setEmojiColor(o3bVar.s0);
        j4bVar.setDrawablePadding(an.M(4.0f));
        j4bVar.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
        j4bVar.setRightDrawableTopPadding(-an.M(1.0f));
        j4bVarArr[i] = j4bVar;
        if (this.n != 0) {
            a(i);
        }
        addView(j4bVar, 0, hyg.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        j4b j4bVar = this.c;
        if (j4bVar != null) {
            j4bVar.animate().cancel();
            this.c.setVisibility(8);
        }
        j4b j4bVar2 = this.b;
        if (j4bVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            j4bVar2 = b();
            this.b = j4bVar2;
        }
        j4bVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, c93 c93Var) {
        c(0);
        byte b = 1;
        c(1);
        j4b[] j4bVarArr = this.a;
        j4b j4bVar = j4bVarArr[0];
        j4b j4bVar2 = j4bVarArr[1];
        j4bVarArr[0] = j4bVar2;
        j4bVarArr[1] = j4bVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        j4bVar2.animate().cancel();
        j4bVar2.k(charSequence);
        j4bVar2.setVisibility(0);
        j4bVar2.setAlpha(0.0f);
        int M = an.M(16.0f);
        if (!z) {
            M = -M;
        }
        j4bVar2.setTranslationY(M);
        j4bVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(c93Var).start();
        j4bVar.animate().cancel();
        j4bVar.animate().alpha(0.0f).translationY(z ? -an.M(16.0f) : an.M(16.0f)).setDuration(j).setInterpolator(c93Var).withEndAction(new m3b(j4bVar, b)).start();
        requestLayout();
    }

    public final void g() {
        o3b o3bVar;
        int i = 0;
        while (true) {
            j4b[] j4bVarArr = this.a;
            int length = j4bVarArr.length;
            o3bVar = this.w;
            if (i >= length) {
                break;
            }
            j4b j4bVar = j4bVarArr[i];
            if (j4bVar != null) {
                j4bVar.setTextColor(o3bVar.s0);
                j4bVar.setEmojiColor(o3bVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? j4bVar.getLeftDrawable() : j4bVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(o3bVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        j4b j4bVar2 = this.b;
        if (j4bVar2 != null) {
            j4bVar2.setTextColor(o3bVar.t0);
        }
        j4b j4bVar3 = this.c;
        if (j4bVar3 != null) {
            j4bVar3.setTextColor(o3bVar.t0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        j4b j4bVar = this.b;
        boolean z2 = (j4bVar == null || j4bVar.getVisibility() == 8) ? false : true;
        j4b[] j4bVarArr = this.a;
        for (j4b j4bVar2 : j4bVarArr) {
            if (j4bVar2 != null && j4bVar2.getVisibility() != 8) {
                int M = z2 ? an.M(5.0f) + (((i6 / 2) - j4bVar2.getTextHeight()) / 2) : (i6 - j4bVar2.getTextHeight()) / 2;
                int measuredWidth = j4bVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = M - j4bVar2.getPaddingTop();
                j4bVar2.layout(max, paddingTop, j4bVar2.getMeasuredWidth() + max, j4bVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            j4b[] j4bVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                j4b j4bVar3 = j4bVarArr2[i7];
                if (j4bVar3 != null && j4bVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - j4bVar3.getTextHeight()) / 2) + i8) - an.M(2.0f);
                    int measuredWidth2 = j4bVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    j4bVar3.layout(max2, textHeight, j4bVar3.getMeasuredWidth() + max2, j4bVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != j4bVarArr[0] && childAt != j4bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        j4b[] j4bVarArr = this.a;
        for (j4b j4bVar : j4bVarArr) {
            if (j4bVar != null && j4bVar.getVisibility() != 8) {
                d(j4bVar, max, j4bVar.getPaddingBottom() + j4bVar.getPaddingTop() + an.M(24.0f));
            }
        }
        j4b j4bVar2 = this.b;
        if (j4bVar2 != null && j4bVar2.getVisibility() != 8) {
            d(this.b, max, an.M(20.0f));
        }
        j4b j4bVar3 = this.c;
        if (j4bVar3 != null && j4bVar3.getVisibility() != 8) {
            d(this.c, max, an.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != j4bVarArr[0] && childAt != j4bVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        j4b j4bVar = this.a[0];
        if (this.h == null || j4bVar == null || j4bVar.getVisibility() != 0) {
            this.s = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        o3b o3bVar = this.w;
        titlePillLeft = o3bVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = o3bVar.getTitlePillRight();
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
