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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ooa extends FrameLayout {
    public final kpa[] a;
    public kpa b;
    public kpa c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final /* synthetic */ poa w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ooa(poa poaVar, Context context) {
        super(context);
        this.w = poaVar;
        this.a = new kpa[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(kpa kpaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31);
        kpaVar.forceLayout();
        kpaVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_31), makeMeasureSpec);
        int min = Math.min(i, kpaVar.getPaddingRight() + kpaVar.getSideDrawablesSize() + kpaVar.getTextWidth() + kpaVar.getPaddingLeft());
        if (min != kpaVar.getMeasuredWidth()) {
            kpaVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        kpa kpaVar = this.a[i];
        if (kpaVar != null) {
            this.r[i] = this.n;
            kpaVar.i(null);
            kpaVar.setLeftDrawable((Drawable) null);
            kpaVar.setDrawablePadding(pm.M(4.0f));
            byte b = this.n;
            poa poaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(poaVar.s0, PorterDuff.Mode.SRC_IN));
                kpaVar.i(new InsetDrawable(mutate, -pm.M(7.0f), 0, -pm.M(7.0f), 0));
                kpaVar.setRightDrawableTopPadding(-pm.M(1.0f));
                kpaVar.setDrawablePadding(pm.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.n == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(poaVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    kpaVar.i(mutate2);
                    kpaVar.setRightDrawableTopPadding(pm.M(1.0f));
                } else {
                    kpaVar.setLeftDrawable(mutate2);
                    kpaVar.setLeftDrawableTopPadding(pm.M(1.0f));
                }
            }
        }
    }

    public final kpa b() {
        kpa kpaVar = new kpa(getContext());
        kpaVar.setGravity(17);
        kpaVar.setTextSize(14);
        kpaVar.setTextColor(this.w.t0);
        addView(kpaVar, g2i.e(-2, -2, 51));
        return kpaVar;
    }

    public final void c(int i) {
        kpa[] kpaVarArr = this.a;
        if (kpaVarArr[i] != null) {
            return;
        }
        kpa kpaVar = new kpa(getContext());
        kpaVar.setGravity(17);
        kpaVar.setTypeface(pm.o());
        kpaVar.setTextSize(17);
        poa poaVar = this.w;
        kpaVar.setTextColor(poaVar.s0);
        kpaVar.setEmojiColor(poaVar.s0);
        kpaVar.setDrawablePadding(pm.M(4.0f));
        kpaVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        kpaVar.setRightDrawableTopPadding(-pm.M(1.0f));
        kpaVarArr[i] = kpaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(kpaVar, 0, g2i.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        kpa kpaVar = this.c;
        if (kpaVar != null) {
            kpaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        kpa kpaVar2 = this.b;
        if (kpaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            kpaVar2 = b();
            this.b = kpaVar2;
        }
        kpaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, t43 t43Var) {
        c(0);
        byte b = 1;
        c(1);
        kpa[] kpaVarArr = this.a;
        kpa kpaVar = kpaVarArr[0];
        kpa kpaVar2 = kpaVarArr[1];
        kpaVarArr[0] = kpaVar2;
        kpaVarArr[1] = kpaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        kpaVar2.animate().cancel();
        kpaVar2.k(charSequence);
        kpaVar2.setVisibility(0);
        kpaVar2.setAlpha(0.0f);
        int M = pm.M(16.0f);
        if (!z) {
            M = -M;
        }
        kpaVar2.setTranslationY(M);
        kpaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(t43Var).start();
        kpaVar.animate().cancel();
        kpaVar.animate().alpha(0.0f).translationY(z ? -pm.M(16.0f) : pm.M(16.0f)).setDuration(j).setInterpolator(t43Var).withEndAction(new noa(kpaVar, b)).start();
        requestLayout();
    }

    public final void g() {
        poa poaVar;
        int i = 0;
        while (true) {
            kpa[] kpaVarArr = this.a;
            int length = kpaVarArr.length;
            poaVar = this.w;
            if (i >= length) {
                break;
            }
            kpa kpaVar = kpaVarArr[i];
            if (kpaVar != null) {
                kpaVar.setTextColor(poaVar.s0);
                kpaVar.setEmojiColor(poaVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? kpaVar.getLeftDrawable() : kpaVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(poaVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        kpa kpaVar2 = this.b;
        if (kpaVar2 != null) {
            kpaVar2.setTextColor(poaVar.t0);
        }
        kpa kpaVar3 = this.c;
        if (kpaVar3 != null) {
            kpaVar3.setTextColor(poaVar.t0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        kpa kpaVar = this.b;
        boolean z2 = (kpaVar == null || kpaVar.getVisibility() == 8) ? false : true;
        kpa[] kpaVarArr = this.a;
        for (kpa kpaVar2 : kpaVarArr) {
            if (kpaVar2 != null && kpaVar2.getVisibility() != 8) {
                int M = z2 ? pm.M(5.0f) + (((i6 / 2) - kpaVar2.getTextHeight()) / 2) : (i6 - kpaVar2.getTextHeight()) / 2;
                int measuredWidth = kpaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = M - kpaVar2.getPaddingTop();
                kpaVar2.layout(max, paddingTop, kpaVar2.getMeasuredWidth() + max, kpaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            kpa[] kpaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                kpa kpaVar3 = kpaVarArr2[i7];
                if (kpaVar3 != null && kpaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - kpaVar3.getTextHeight()) / 2) + i8) - pm.M(2.0f);
                    int measuredWidth2 = kpaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    kpaVar3.layout(max2, textHeight, kpaVar3.getMeasuredWidth() + max2, kpaVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != kpaVarArr[0] && childAt != kpaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        kpa[] kpaVarArr = this.a;
        for (kpa kpaVar : kpaVarArr) {
            if (kpaVar != null && kpaVar.getVisibility() != 8) {
                d(kpaVar, max, kpaVar.getPaddingBottom() + kpaVar.getPaddingTop() + pm.M(24.0f));
            }
        }
        kpa kpaVar2 = this.b;
        if (kpaVar2 != null && kpaVar2.getVisibility() != 8) {
            d(this.b, max, pm.M(20.0f));
        }
        kpa kpaVar3 = this.c;
        if (kpaVar3 != null && kpaVar3.getVisibility() != 8) {
            d(this.c, max, pm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != kpaVarArr[0] && childAt != kpaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        kpa kpaVar = this.a[0];
        if (this.h == null || kpaVar == null || kpaVar.getVisibility() != 0) {
            this.s = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        poa poaVar = this.w;
        titlePillLeft = poaVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = poaVar.getTitlePillRight();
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
