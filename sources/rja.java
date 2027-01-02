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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rja extends FrameLayout {
    public final nka[] a;
    public nka b;
    public nka c;
    public CharSequence d;
    public int e;
    public int f;
    public Runnable h;
    public byte n;
    public final int[] r;
    public boolean s;
    public final /* synthetic */ sja w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rja(sja sjaVar, Context context) {
        super(context);
        this.w = sjaVar;
        this.a = new nka[2];
        this.r = new int[2];
        setClipChildren(false);
    }

    public static void d(nka nkaVar, int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31);
        nkaVar.forceLayout();
        nkaVar.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_31), makeMeasureSpec);
        int min = Math.min(i, nkaVar.getPaddingRight() + nkaVar.getSideDrawablesSize() + nkaVar.getTextWidth() + nkaVar.getPaddingLeft());
        if (min != nkaVar.getMeasuredWidth()) {
            nkaVar.measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), makeMeasureSpec);
        }
    }

    public final void a(int i) {
        nka nkaVar = this.a[i];
        if (nkaVar != null) {
            this.r[i] = this.n;
            nkaVar.i(null);
            nkaVar.setLeftDrawable((Drawable) null);
            nkaVar.setDrawablePadding(pm.M(4.0f));
            byte b = this.n;
            sja sjaVar = this.w;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(sjaVar.s0, PorterDuff.Mode.SRC_IN));
                nkaVar.i(new InsetDrawable(mutate, -pm.M(7.0f), 0, -pm.M(7.0f), 0));
                nkaVar.setRightDrawableTopPadding(-pm.M(1.0f));
                nkaVar.setDrawablePadding(pm.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.n == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(sjaVar.s0, PorterDuff.Mode.SRC_IN));
                if (this.n == 2) {
                    nkaVar.i(mutate2);
                    nkaVar.setRightDrawableTopPadding(pm.M(1.0f));
                } else {
                    nkaVar.setLeftDrawable(mutate2);
                    nkaVar.setLeftDrawableTopPadding(pm.M(1.0f));
                }
            }
        }
    }

    public final nka b() {
        nka nkaVar = new nka(getContext());
        nkaVar.setGravity(17);
        nkaVar.setTextSize(14);
        nkaVar.setTextColor(this.w.t0);
        addView(nkaVar, f2i.e(-2, -2, 51));
        return nkaVar;
    }

    public final void c(int i) {
        nka[] nkaVarArr = this.a;
        if (nkaVarArr[i] != null) {
            return;
        }
        nka nkaVar = new nka(getContext());
        nkaVar.setGravity(17);
        nkaVar.setTypeface(pm.o());
        nkaVar.setTextSize(17);
        sja sjaVar = this.w;
        nkaVar.setTextColor(sjaVar.s0);
        nkaVar.setEmojiColor(sjaVar.s0);
        nkaVar.setDrawablePadding(pm.M(4.0f));
        nkaVar.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        nkaVar.setRightDrawableTopPadding(-pm.M(1.0f));
        nkaVarArr[i] = nkaVar;
        if (this.n != 0) {
            a(i);
        }
        addView(nkaVar, 0, f2i.e(-2, -2, 51));
    }

    public final void e(CharSequence charSequence) {
        this.d = charSequence;
        nka nkaVar = this.c;
        if (nkaVar != null) {
            nkaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        nka nkaVar2 = this.b;
        if (nkaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            nkaVar2 = b();
            this.b = nkaVar2;
        }
        nkaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void f(CharSequence charSequence, boolean z, long j, q33 q33Var) {
        c(0);
        byte b = 1;
        c(1);
        nka[] nkaVarArr = this.a;
        nka nkaVar = nkaVarArr[0];
        nka nkaVar2 = nkaVarArr[1];
        nkaVarArr[0] = nkaVar2;
        nkaVarArr[1] = nkaVar;
        int[] iArr = this.r;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        nkaVar2.animate().cancel();
        nkaVar2.k(charSequence);
        nkaVar2.setVisibility(0);
        nkaVar2.setAlpha(0.0f);
        int M = pm.M(16.0f);
        if (!z) {
            M = -M;
        }
        nkaVar2.setTranslationY(M);
        nkaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(q33Var).start();
        nkaVar.animate().cancel();
        nkaVar.animate().alpha(0.0f).translationY(z ? -pm.M(16.0f) : pm.M(16.0f)).setDuration(j).setInterpolator(q33Var).withEndAction(new qja(nkaVar, b)).start();
        requestLayout();
    }

    public final void g() {
        sja sjaVar;
        int i = 0;
        while (true) {
            nka[] nkaVarArr = this.a;
            int length = nkaVarArr.length;
            sjaVar = this.w;
            if (i >= length) {
                break;
            }
            nka nkaVar = nkaVarArr[i];
            if (nkaVar != null) {
                nkaVar.setTextColor(sjaVar.s0);
                nkaVar.setEmojiColor(sjaVar.s0);
                int i2 = this.r[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? nkaVar.getLeftDrawable() : nkaVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(sjaVar.s0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        nka nkaVar2 = this.b;
        if (nkaVar2 != null) {
            nkaVar2.setTextColor(sjaVar.t0);
        }
        nka nkaVar3 = this.c;
        if (nkaVar3 != null) {
            nkaVar3.setTextColor(sjaVar.t0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        nka nkaVar = this.b;
        boolean z2 = (nkaVar == null || nkaVar.getVisibility() == 8) ? false : true;
        nka[] nkaVarArr = this.a;
        for (nka nkaVar2 : nkaVarArr) {
            if (nkaVar2 != null && nkaVar2.getVisibility() != 8) {
                int M = z2 ? pm.M(5.0f) + (((i6 / 2) - nkaVar2.getTextHeight()) / 2) : (i6 - nkaVar2.getTextHeight()) / 2;
                int measuredWidth = nkaVar2.getMeasuredWidth();
                int max = Math.max(this.e, Math.min((i5 - measuredWidth) / 2, (i5 - this.f) - measuredWidth));
                int paddingTop = M - nkaVar2.getPaddingTop();
                nkaVar2.layout(max, paddingTop, nkaVar2.getMeasuredWidth() + max, nkaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            nka[] nkaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                nka nkaVar3 = nkaVarArr2[i7];
                if (nkaVar3 != null && nkaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - nkaVar3.getTextHeight()) / 2) + i8) - pm.M(2.0f);
                    int measuredWidth2 = nkaVar3.getMeasuredWidth();
                    int max2 = Math.max(this.e, Math.min((i5 - measuredWidth2) / 2, (i5 - this.f) - measuredWidth2));
                    nkaVar3.layout(max2, textHeight, nkaVar3.getMeasuredWidth() + max2, nkaVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != nkaVarArr[0] && childAt != nkaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        nka[] nkaVarArr = this.a;
        for (nka nkaVar : nkaVarArr) {
            if (nkaVar != null && nkaVar.getVisibility() != 8) {
                d(nkaVar, max, nkaVar.getPaddingBottom() + nkaVar.getPaddingTop() + pm.M(24.0f));
            }
        }
        nka nkaVar2 = this.b;
        if (nkaVar2 != null && nkaVar2.getVisibility() != 8) {
            d(this.b, max, pm.M(20.0f));
        }
        nka nkaVar3 = this.c;
        if (nkaVar3 != null && nkaVar3.getVisibility() != 8) {
            d(this.c, max, pm.M(20.0f));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != nkaVarArr[0] && childAt != nkaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        nka nkaVar = this.a[0];
        if (this.h == null || nkaVar == null || nkaVar.getVisibility() != 0) {
            this.s = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        sja sjaVar = this.w;
        titlePillLeft = sjaVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = sjaVar.getTitlePillRight();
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
