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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fva extends FrameLayout {
    public final bwa[] a;
    public bwa b;
    public bwa c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final /* synthetic */ gva w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fva(gva gvaVar, Context context) {
        super(context);
        this.w = gvaVar;
        this.a = new bwa[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(bwa bwaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31);
        bwaVar.forceLayout();
        bwaVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_31), makeMeasureSpec);
        int min = Math.min(i, bwaVar.getPaddingRight() + bwaVar.getSideDrawablesSize() + bwaVar.getTextWidth() + bwaVar.getPaddingLeft());
        if (min != bwaVar.getMeasuredWidth()) {
            bwaVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        bwa bwaVar = this.a[i];
        if (bwaVar != null) {
            this.r[i] = this.n;
            bwaVar.i(null);
            bwaVar.setLeftDrawable((Drawable) null);
            bwaVar.setDrawablePadding(nm.M(4.0f));
            byte b = this.n;
            gva gvaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(gvaVar.s0, PorterDuff.Mode.SRC_IN));
                bwaVar.i(new InsetDrawable(mutate, -nm.M(7.0f), 0, -nm.M(7.0f), 0));
                bwaVar.setRightDrawableTopPadding(-nm.M(1.0f));
                bwaVar.setDrawablePadding(nm.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.n == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(gvaVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    bwaVar.i(mutate2);
                    bwaVar.setRightDrawableTopPadding(nm.M(1.0f));
                } else {
                    bwaVar.setLeftDrawable(mutate2);
                    bwaVar.setLeftDrawableTopPadding(nm.M(1.0f));
                }
            }
        }
    }

    public final bwa b() {
        bwa bwaVar = new bwa(getContext());
        bwaVar.setGravity(17);
        bwaVar.setTextSize(14);
        bwaVar.setTextColor(this.w.t0);
        addView(bwaVar, euh.e(-2, -2, 51));
        return bwaVar;
    }

    public final void c(int i) {
        bwa[] bwaVarArr = this.a;
        if (bwaVarArr[i] != null) {
            return;
        }
        bwa bwaVar = new bwa(getContext());
        bwaVar.setGravity(17);
        bwaVar.setTypeface(nm.o());
        bwaVar.setTextSize(17);
        gva gvaVar = this.w;
        bwaVar.setTextColor(gvaVar.s0);
        bwaVar.setEmojiColor(gvaVar.s0);
        bwaVar.setDrawablePadding(nm.M(4.0f));
        bwaVar.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        bwaVar.setRightDrawableTopPadding(-nm.M(1.0f));
        bwaVarArr[i] = bwaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(bwaVar, 0, euh.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        bwa bwaVar = this.c;
        if (bwaVar != null) {
            bwaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        bwa bwaVar2 = this.b;
        if (bwaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            bwaVar2 = b();
            this.b = bwaVar2;
        }
        bwaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, i63 i63Var) {
        c(0);
        byte b = 1;
        c(1);
        bwa[] bwaVarArr = this.a;
        bwa bwaVar = bwaVarArr[0];
        bwa bwaVar2 = bwaVarArr[1];
        bwaVarArr[0] = bwaVar2;
        bwaVarArr[1] = bwaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        bwaVar2.animate().cancel();
        bwaVar2.k(charSequence);
        bwaVar2.setVisibility(0);
        bwaVar2.setAlpha(0.0f);
        int M = nm.M(16.0f);
        if (!z) {
            M = -M;
        }
        bwaVar2.setTranslationY(M);
        bwaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(i63Var).start();
        bwaVar.animate().cancel();
        bwaVar.animate().alpha(0.0f).translationY(z ? -nm.M(16.0f) : nm.M(16.0f)).setDuration(j).setInterpolator(i63Var).withEndAction(new eva(bwaVar, b)).start();
        requestLayout();
    }

    public final void g() {
        gva gvaVar;
        int i = 0;
        while (true) {
            bwa[] bwaVarArr = this.a;
            int length = bwaVarArr.length;
            gvaVar = this.w;
            if (i >= length) {
                break;
            }
            bwa bwaVar = bwaVarArr[i];
            if (bwaVar != null) {
                bwaVar.setTextColor(gvaVar.s0);
                bwaVar.setEmojiColor(gvaVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? bwaVar.getLeftDrawable() : bwaVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(gvaVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        bwa bwaVar2 = this.b;
        if (bwaVar2 != null) {
            bwaVar2.setTextColor(gvaVar.t0);
        }
        bwa bwaVar3 = this.c;
        if (bwaVar3 != null) {
            bwaVar3.setTextColor(gvaVar.t0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        bwa bwaVar = this.b;
        boolean z2 = (bwaVar == null || bwaVar.getVisibility() == 8) ? false : true;
        bwa[] bwaVarArr = this.a;
        for (bwa bwaVar2 : bwaVarArr) {
            if (bwaVar2 != null && bwaVar2.getVisibility() != 8) {
                int M = z2 ? nm.M(5.0f) + (((i6 / 2) - bwaVar2.getTextHeight()) / 2) : (i6 - bwaVar2.getTextHeight()) / 2;
                int measuredWidth = bwaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = M - bwaVar2.getPaddingTop();
                bwaVar2.layout(max, paddingTop, bwaVar2.getMeasuredWidth() + max, bwaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            bwa[] bwaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                bwa bwaVar3 = bwaVarArr2[i7];
                if (bwaVar3 != null && bwaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - bwaVar3.getTextHeight()) / 2) + i8) - nm.M(2.0f);
                    int measuredWidth2 = bwaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    bwaVar3.layout(max2, textHeight, bwaVar3.getMeasuredWidth() + max2, bwaVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != bwaVarArr[0] && childAt != bwaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        bwa[] bwaVarArr = this.a;
        for (bwa bwaVar : bwaVarArr) {
            if (bwaVar != null && bwaVar.getVisibility() != 8) {
                d(bwaVar, max, bwaVar.getPaddingBottom() + bwaVar.getPaddingTop() + nm.M(24.0f));
            }
        }
        bwa bwaVar2 = this.b;
        if (bwaVar2 != null && bwaVar2.getVisibility() != 8) {
            d(this.b, max, nm.M(20.0f));
        }
        bwa bwaVar3 = this.c;
        if (bwaVar3 != null && bwaVar3.getVisibility() != 8) {
            d(this.c, max, nm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != bwaVarArr[0] && childAt != bwaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        bwa bwaVar = this.a[0];
        if (this.h == null || bwaVar == null || bwaVar.getVisibility() != 0) {
            this.s = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        gva gvaVar = this.w;
        titlePillLeft = gvaVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = gvaVar.getTitlePillRight();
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
