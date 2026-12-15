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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ava extends FrameLayout {
    public final vva[] a;
    public vva b;
    public vva c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final /* synthetic */ bva w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ava(bva bvaVar, Context context) {
        super(context);
        this.w = bvaVar;
        this.a = new vva[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(vva vvaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31);
        vvaVar.forceLayout();
        vvaVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_31), makeMeasureSpec);
        int min = Math.min(i, vvaVar.getPaddingRight() + vvaVar.getSideDrawablesSize() + vvaVar.getTextWidth() + vvaVar.getPaddingLeft());
        if (min != vvaVar.getMeasuredWidth()) {
            vvaVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        vva vvaVar = this.a[i];
        if (vvaVar != null) {
            this.r[i] = this.n;
            vvaVar.i(null);
            vvaVar.setLeftDrawable((Drawable) null);
            vvaVar.setDrawablePadding(bm.M(4.0f));
            byte b = this.n;
            bva bvaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(bvaVar.p0, PorterDuff.Mode.SRC_IN));
                vvaVar.i(new InsetDrawable(mutate, -bm.M(7.0f), 0, -bm.M(7.0f), 0));
                vvaVar.setRightDrawableTopPadding(-bm.M(1.0f));
                vvaVar.setDrawablePadding(bm.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.n == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(bvaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    vvaVar.i(mutate2);
                    vvaVar.setRightDrawableTopPadding(bm.M(1.0f));
                } else {
                    vvaVar.setLeftDrawable(mutate2);
                    vvaVar.setLeftDrawableTopPadding(bm.M(1.0f));
                }
            }
        }
    }

    public final vva b() {
        vva vvaVar = new vva(getContext());
        vvaVar.setGravity(17);
        vvaVar.setTextSize(14);
        vvaVar.setTextColor(this.w.q0);
        addView(vvaVar, h3f.e(-2, -2, 51));
        return vvaVar;
    }

    public final void c(int i) {
        vva[] vvaVarArr = this.a;
        if (vvaVarArr[i] != null) {
            return;
        }
        vva vvaVar = new vva(getContext());
        vvaVar.setGravity(17);
        vvaVar.setTypeface(bm.o());
        vvaVar.setTextSize(17);
        bva bvaVar = this.w;
        vvaVar.setTextColor(bvaVar.p0);
        vvaVar.setEmojiColor(bvaVar.p0);
        vvaVar.setDrawablePadding(bm.M(4.0f));
        vvaVar.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        vvaVar.setRightDrawableTopPadding(-bm.M(1.0f));
        vvaVarArr[i] = vvaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(vvaVar, 0, h3f.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        vva vvaVar = this.c;
        if (vvaVar != null) {
            vvaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        vva vvaVar2 = this.b;
        if (vvaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            vvaVar2 = b();
            this.b = vvaVar2;
        }
        vvaVar2.animate().cancel();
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
        vva[] vvaVarArr = this.a;
        vva vvaVar = vvaVarArr[0];
        vva vvaVar2 = vvaVarArr[1];
        vvaVarArr[0] = vvaVar2;
        vvaVarArr[1] = vvaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        vvaVar2.animate().cancel();
        vvaVar2.k(charSequence);
        vvaVar2.setVisibility(0);
        vvaVar2.setAlpha(0.0f);
        int M = bm.M(16.0f);
        if (!z) {
            M = -M;
        }
        vvaVar2.setTranslationY(M);
        vvaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(f73Var).start();
        vvaVar.animate().cancel();
        vvaVar.animate().alpha(0.0f).translationY(z ? -bm.M(16.0f) : bm.M(16.0f)).setDuration(j).setInterpolator(f73Var).withEndAction(new zua(vvaVar, b)).start();
        requestLayout();
    }

    public final void g() {
        bva bvaVar;
        int i = 0;
        while (true) {
            vva[] vvaVarArr = this.a;
            int length = vvaVarArr.length;
            bvaVar = this.w;
            if (i >= length) {
                break;
            }
            vva vvaVar = vvaVarArr[i];
            if (vvaVar != null) {
                vvaVar.setTextColor(bvaVar.p0);
                vvaVar.setEmojiColor(bvaVar.p0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? vvaVar.getLeftDrawable() : vvaVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(bvaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        vva vvaVar2 = this.b;
        if (vvaVar2 != null) {
            vvaVar2.setTextColor(bvaVar.q0);
        }
        vva vvaVar3 = this.c;
        if (vvaVar3 != null) {
            vvaVar3.setTextColor(bvaVar.q0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        vva vvaVar = this.b;
        boolean z2 = (vvaVar == null || vvaVar.getVisibility() == 8) ? false : true;
        vva[] vvaVarArr = this.a;
        for (vva vvaVar2 : vvaVarArr) {
            if (vvaVar2 != null && vvaVar2.getVisibility() != 8) {
                int M = z2 ? bm.M(5.0f) + (((i6 / 2) - vvaVar2.getTextHeight()) / 2) : (i6 - vvaVar2.getTextHeight()) / 2;
                int measuredWidth = vvaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = M - vvaVar2.getPaddingTop();
                vvaVar2.layout(max, paddingTop, vvaVar2.getMeasuredWidth() + max, vvaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            vva[] vvaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                vva vvaVar3 = vvaVarArr2[i7];
                if (vvaVar3 != null && vvaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - vvaVar3.getTextHeight()) / 2) + i8) - bm.M(2.0f);
                    int measuredWidth2 = vvaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    vvaVar3.layout(max2, textHeight, vvaVar3.getMeasuredWidth() + max2, vvaVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != vvaVarArr[0] && childAt != vvaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        vva[] vvaVarArr = this.a;
        for (vva vvaVar : vvaVarArr) {
            if (vvaVar != null && vvaVar.getVisibility() != 8) {
                d(vvaVar, max, vvaVar.getPaddingBottom() + vvaVar.getPaddingTop() + bm.M(24.0f));
            }
        }
        vva vvaVar2 = this.b;
        if (vvaVar2 != null && vvaVar2.getVisibility() != 8) {
            d(this.b, max, bm.M(20.0f));
        }
        vva vvaVar3 = this.c;
        if (vvaVar3 != null && vvaVar3.getVisibility() != 8) {
            d(this.c, max, bm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != vvaVarArr[0] && childAt != vvaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        vva vvaVar = this.a[0];
        if (this.h == null || vvaVar == null || vvaVar.getVisibility() != 0) {
            this.s = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        bva bvaVar = this.w;
        titlePillLeft = bvaVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = bvaVar.getTitlePillRight();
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
