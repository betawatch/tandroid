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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dva extends FrameLayout {
    public final yva[] a;
    public yva b;
    public yva c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final /* synthetic */ eva w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dva(eva evaVar, Context context) {
        super(context);
        this.w = evaVar;
        this.a = new yva[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(yva yvaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31);
        yvaVar.forceLayout();
        yvaVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_31), makeMeasureSpec);
        int min = Math.min(i, yvaVar.getPaddingRight() + yvaVar.getSideDrawablesSize() + yvaVar.getTextWidth() + yvaVar.getPaddingLeft());
        if (min != yvaVar.getMeasuredWidth()) {
            yvaVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        yva yvaVar = this.a[i];
        if (yvaVar != null) {
            this.r[i] = this.n;
            yvaVar.i(null);
            yvaVar.setLeftDrawable((Drawable) null);
            yvaVar.setDrawablePadding(bm.M(4.0f));
            byte b = this.n;
            eva evaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(evaVar.p0, PorterDuff.Mode.SRC_IN));
                yvaVar.i(new InsetDrawable(mutate, -bm.M(7.0f), 0, -bm.M(7.0f), 0));
                yvaVar.setRightDrawableTopPadding(-bm.M(1.0f));
                yvaVar.setDrawablePadding(bm.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.n == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(evaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    yvaVar.i(mutate2);
                    yvaVar.setRightDrawableTopPadding(bm.M(1.0f));
                } else {
                    yvaVar.setLeftDrawable(mutate2);
                    yvaVar.setLeftDrawableTopPadding(bm.M(1.0f));
                }
            }
        }
    }

    public final yva b() {
        yva yvaVar = new yva(getContext());
        yvaVar.setGravity(17);
        yvaVar.setTextSize(14);
        yvaVar.setTextColor(this.w.q0);
        addView(yvaVar, l3f.e(-2, -2, 51));
        return yvaVar;
    }

    public final void c(int i) {
        yva[] yvaVarArr = this.a;
        if (yvaVarArr[i] != null) {
            return;
        }
        yva yvaVar = new yva(getContext());
        yvaVar.setGravity(17);
        yvaVar.setTypeface(bm.o());
        yvaVar.setTextSize(17);
        eva evaVar = this.w;
        yvaVar.setTextColor(evaVar.p0);
        yvaVar.setEmojiColor(evaVar.p0);
        yvaVar.setDrawablePadding(bm.M(4.0f));
        yvaVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        yvaVar.setRightDrawableTopPadding(-bm.M(1.0f));
        yvaVarArr[i] = yvaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(yvaVar, 0, l3f.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        yva yvaVar = this.c;
        if (yvaVar != null) {
            yvaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        yva yvaVar2 = this.b;
        if (yvaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            yvaVar2 = b();
            this.b = yvaVar2;
        }
        yvaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, f73 f73Var) {
        c(0);
        byte b = 1;
        c(1);
        yva[] yvaVarArr = this.a;
        yva yvaVar = yvaVarArr[0];
        yva yvaVar2 = yvaVarArr[1];
        yvaVarArr[0] = yvaVar2;
        yvaVarArr[1] = yvaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        yvaVar2.animate().cancel();
        yvaVar2.k(charSequence);
        yvaVar2.setVisibility(0);
        yvaVar2.setAlpha(0.0f);
        int M = bm.M(16.0f);
        if (!z) {
            M = -M;
        }
        yvaVar2.setTranslationY(M);
        yvaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(f73Var).start();
        yvaVar.animate().cancel();
        yvaVar.animate().alpha(0.0f).translationY(z ? -bm.M(16.0f) : bm.M(16.0f)).setDuration(j).setInterpolator(f73Var).withEndAction(new cva(yvaVar, b)).start();
        requestLayout();
    }

    public final void g() {
        eva evaVar;
        int i = 0;
        while (true) {
            yva[] yvaVarArr = this.a;
            int length = yvaVarArr.length;
            evaVar = this.w;
            if (i >= length) {
                break;
            }
            yva yvaVar = yvaVarArr[i];
            if (yvaVar != null) {
                yvaVar.setTextColor(evaVar.p0);
                yvaVar.setEmojiColor(evaVar.p0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? yvaVar.getLeftDrawable() : yvaVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(evaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        yva yvaVar2 = this.b;
        if (yvaVar2 != null) {
            yvaVar2.setTextColor(evaVar.q0);
        }
        yva yvaVar3 = this.c;
        if (yvaVar3 != null) {
            yvaVar3.setTextColor(evaVar.q0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        yva yvaVar = this.b;
        boolean z2 = (yvaVar == null || yvaVar.getVisibility() == 8) ? false : true;
        yva[] yvaVarArr = this.a;
        for (yva yvaVar2 : yvaVarArr) {
            if (yvaVar2 != null && yvaVar2.getVisibility() != 8) {
                int M = z2 ? bm.M(5.0f) + (((i6 / 2) - yvaVar2.getTextHeight()) / 2) : (i6 - yvaVar2.getTextHeight()) / 2;
                int measuredWidth = yvaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = M - yvaVar2.getPaddingTop();
                yvaVar2.layout(max, paddingTop, yvaVar2.getMeasuredWidth() + max, yvaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            yva[] yvaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                yva yvaVar3 = yvaVarArr2[i7];
                if (yvaVar3 != null && yvaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - yvaVar3.getTextHeight()) / 2) + i8) - bm.M(2.0f);
                    int measuredWidth2 = yvaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    yvaVar3.layout(max2, textHeight, yvaVar3.getMeasuredWidth() + max2, yvaVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != yvaVarArr[0] && childAt != yvaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        yva[] yvaVarArr = this.a;
        for (yva yvaVar : yvaVarArr) {
            if (yvaVar != null && yvaVar.getVisibility() != 8) {
                d(yvaVar, max, yvaVar.getPaddingBottom() + yvaVar.getPaddingTop() + bm.M(24.0f));
            }
        }
        yva yvaVar2 = this.b;
        if (yvaVar2 != null && yvaVar2.getVisibility() != 8) {
            d(this.b, max, bm.M(20.0f));
        }
        yva yvaVar3 = this.c;
        if (yvaVar3 != null && yvaVar3.getVisibility() != 8) {
            d(this.c, max, bm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != yvaVarArr[0] && childAt != yvaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        yva yvaVar = this.a[0];
        if (this.h == null || yvaVar == null || yvaVar.getVisibility() != 0) {
            this.s = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        eva evaVar = this.w;
        titlePillLeft = evaVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = evaVar.getTitlePillRight();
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
