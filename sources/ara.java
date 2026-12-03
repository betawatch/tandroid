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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ara extends FrameLayout {
    public final ura[] a;
    public ura b;
    public ura c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final /* synthetic */ bra s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ara(bra braVar, Context context) {
        super(context);
        this.s = braVar;
        this.a = new ura[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        ura uraVar = this.a[i];
        if (uraVar != null) {
            this.n[i] = this.h;
            uraVar.i(null);
            uraVar.setLeftDrawable((Drawable) null);
            uraVar.setDrawablePadding(pl.M(4.0f));
            byte b = this.h;
            bra braVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(braVar.p0, PorterDuff.Mode.SRC_IN));
                uraVar.i(new InsetDrawable(mutate, -pl.M(7.0f), 0, -pl.M(7.0f), 0));
                uraVar.setRightDrawableTopPadding(-pl.M(1.0f));
                uraVar.setDrawablePadding(pl.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.h == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(braVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    uraVar.i(mutate2);
                    uraVar.setRightDrawableTopPadding(pl.M(1.0f));
                } else {
                    uraVar.setLeftDrawable(mutate2);
                    uraVar.setLeftDrawableTopPadding(pl.M(1.0f));
                }
            }
        }
    }

    public final ura b() {
        ura uraVar = new ura(getContext());
        uraVar.setGravity(17);
        uraVar.setTextSize(14);
        uraVar.setTextColor(this.s.q0);
        addView(uraVar, sye.e(-2, -2, 51));
        return uraVar;
    }

    public final void c(int i) {
        ura[] uraVarArr = this.a;
        if (uraVarArr[i] != null) {
            return;
        }
        ura uraVar = new ura(getContext());
        uraVar.setGravity(17);
        uraVar.setTypeface(pl.o());
        uraVar.setTextSize(17);
        bra braVar = this.s;
        uraVar.setTextColor(braVar.p0);
        uraVar.setEmojiColor(braVar.p0);
        uraVar.setDrawablePadding(pl.M(4.0f));
        uraVar.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        uraVar.setRightDrawableTopPadding(-pl.M(1.0f));
        uraVarArr[i] = uraVar;
        if (this.h != 0) {
            a(i);
        }
        addView(uraVar, 0, sye.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        ura uraVar = this.c;
        if (uraVar != null) {
            uraVar.animate().cancel();
            this.c.setVisibility(8);
        }
        ura uraVar2 = this.b;
        if (uraVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            uraVar2 = b();
            this.b = uraVar2;
        }
        uraVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, k63 k63Var) {
        c(0);
        byte b = 1;
        c(1);
        ura[] uraVarArr = this.a;
        ura uraVar = uraVarArr[0];
        ura uraVar2 = uraVarArr[1];
        uraVarArr[0] = uraVar2;
        uraVarArr[1] = uraVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        uraVar2.animate().cancel();
        uraVar2.k(charSequence);
        uraVar2.setVisibility(0);
        uraVar2.setAlpha(0.0f);
        int M = pl.M(16.0f);
        if (!z) {
            M = -M;
        }
        uraVar2.setTranslationY(M);
        uraVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(k63Var).start();
        uraVar.animate().cancel();
        uraVar.animate().alpha(0.0f).translationY(z ? -pl.M(16.0f) : pl.M(16.0f)).setDuration(j).setInterpolator(k63Var).withEndAction(new zqa(uraVar, b)).start();
        requestLayout();
    }

    public final void f() {
        bra braVar;
        int i = 0;
        while (true) {
            ura[] uraVarArr = this.a;
            int length = uraVarArr.length;
            braVar = this.s;
            if (i >= length) {
                break;
            }
            ura uraVar = uraVarArr[i];
            if (uraVar != null) {
                uraVar.setTextColor(braVar.p0);
                uraVar.setEmojiColor(braVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? uraVar.getLeftDrawable() : uraVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(braVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        ura uraVar2 = this.b;
        if (uraVar2 != null) {
            uraVar2.setTextColor(braVar.q0);
        }
        ura uraVar3 = this.c;
        if (uraVar3 != null) {
            uraVar3.setTextColor(braVar.q0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ura uraVar = this.b;
        boolean z2 = (uraVar == null || uraVar.getVisibility() == 8) ? false : true;
        ura[] uraVarArr = this.a;
        for (ura uraVar2 : uraVarArr) {
            if (uraVar2 != null && uraVar2.getVisibility() != 8) {
                int M = z2 ? pl.M(5.0f) + (((i6 / 2) - uraVar2.getTextHeight()) / 2) : (i6 - uraVar2.getTextHeight()) / 2;
                int measuredWidth = (i5 - uraVar2.getMeasuredWidth()) / 2;
                int paddingTop = M - uraVar2.getPaddingTop();
                uraVar2.layout(measuredWidth, paddingTop, uraVar2.getMeasuredWidth() + measuredWidth, uraVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            ura[] uraVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                ura uraVar3 = uraVarArr2[i7];
                if (uraVar3 != null && uraVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - uraVar3.getTextHeight()) / 2) + i8) - pl.M(2.0f);
                    int measuredWidth2 = (i5 - uraVar3.getMeasuredWidth()) / 2;
                    uraVar3.layout(measuredWidth2, textHeight, uraVar3.getMeasuredWidth() + measuredWidth2, uraVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != uraVarArr[0] && childAt != uraVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        int max = Math.max(0, size - (this.e << 1));
        ura[] uraVarArr = this.a;
        for (ura uraVar : uraVarArr) {
            if (uraVar != null && uraVar.getVisibility() != 8) {
                uraVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(uraVar.getPaddingBottom() + uraVar.getPaddingTop() + pl.M(24.0f), TLObject.FLAG_31));
            }
        }
        ura uraVar2 = this.b;
        if (uraVar2 != null && uraVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_31));
        }
        ura uraVar3 = this.c;
        if (uraVar3 != null && uraVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_31));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != uraVarArr[0] && childAt != uraVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        ura uraVar = this.a[0];
        if (this.f == null || uraVar == null || uraVar.getVisibility() != 0) {
            this.r = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        bra braVar = this.s;
        titlePillLeft = braVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = braVar.getTitlePillRight();
            if (x <= titlePillRight && y >= 0.0f && y <= getHeight()) {
                z = true;
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0) {
                    this.r = z;
                    return z;
                }
                if (actionMasked != 1) {
                    if (actionMasked != 3) {
                        return this.r;
                    }
                    this.r = false;
                    return true;
                }
                if (this.r && z) {
                    playSoundEffect(0);
                    this.f.run();
                }
                this.r = false;
                return true;
            }
        }
        z = false;
        actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
        }
    }
}
