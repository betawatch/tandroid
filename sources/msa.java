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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class msa extends FrameLayout {
    public final gta[] a;
    public gta b;
    public gta c;
    public CharSequence d;
    public int e;
    public Runnable f;
    public byte h;
    public final int[] n;
    public boolean r;
    public final /* synthetic */ nsa s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public msa(nsa nsaVar, Context context) {
        super(context);
        this.s = nsaVar;
        this.a = new gta[2];
        this.n = new int[2];
        setClipChildren(false);
    }

    public final void a(int i) {
        gta gtaVar = this.a[i];
        if (gtaVar != null) {
            this.n[i] = this.h;
            gtaVar.i(null);
            gtaVar.setLeftDrawable((Drawable) null);
            gtaVar.setDrawablePadding(pl.M(4.0f));
            byte b = this.h;
            nsa nsaVar = this.s;
            if (b == 1) {
                Drawable mutate = getContext().getDrawable(R.drawable.ic_arrow_drop_down).mutate();
                mutate.setColorFilter(new PorterDuffColorFilter(nsaVar.p0, PorterDuff.Mode.SRC_IN));
                gtaVar.i(new InsetDrawable(mutate, -pl.M(7.0f), 0, -pl.M(7.0f), 0));
                gtaVar.setRightDrawableTopPadding(-pl.M(1.0f));
                gtaVar.setDrawablePadding(pl.M(6.0f));
                return;
            }
            if (b == 2 || b == 3) {
                Drawable mutate2 = getContext().getDrawable(this.h == 2 ? R.drawable.attach_arrow_right : R.drawable.attach_arrow_left).mutate();
                mutate2.setColorFilter(new PorterDuffColorFilter(nsaVar.p0, PorterDuff.Mode.SRC_IN));
                if (this.h == 2) {
                    gtaVar.i(mutate2);
                    gtaVar.setRightDrawableTopPadding(pl.M(1.0f));
                } else {
                    gtaVar.setLeftDrawable(mutate2);
                    gtaVar.setLeftDrawableTopPadding(pl.M(1.0f));
                }
            }
        }
    }

    public final gta b() {
        gta gtaVar = new gta(getContext());
        gtaVar.setGravity(17);
        gtaVar.setTextSize(14);
        gtaVar.setTextColor(this.s.q0);
        addView(gtaVar, j0f.e(-2, -2, 51));
        return gtaVar;
    }

    public final void c(int i) {
        gta[] gtaVarArr = this.a;
        if (gtaVarArr[i] != null) {
            return;
        }
        gta gtaVar = new gta(getContext());
        gtaVar.setGravity(17);
        gtaVar.setTypeface(pl.o());
        gtaVar.setTextSize(17);
        nsa nsaVar = this.s;
        gtaVar.setTextColor(nsaVar.p0);
        gtaVar.setEmojiColor(nsaVar.p0);
        gtaVar.setDrawablePadding(pl.M(4.0f));
        gtaVar.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        gtaVar.setRightDrawableTopPadding(-pl.M(1.0f));
        gtaVarArr[i] = gtaVar;
        if (this.h != 0) {
            a(i);
        }
        addView(gtaVar, 0, j0f.e(-2, -2, 51));
    }

    public final void d(CharSequence charSequence) {
        this.d = charSequence;
        gta gtaVar = this.c;
        if (gtaVar != null) {
            gtaVar.animate().cancel();
            this.c.setVisibility(8);
        }
        gta gtaVar2 = this.b;
        if (gtaVar2 == null) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            gtaVar2 = b();
            this.b = gtaVar2;
        }
        gtaVar2.animate().cancel();
        this.b.setAlpha(1.0f);
        this.b.setTranslationY(0.0f);
        this.b.k(charSequence);
        this.b.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
        requestLayout();
    }

    public final void e(CharSequence charSequence, boolean z, long j, j63 j63Var) {
        c(0);
        byte b = 1;
        c(1);
        gta[] gtaVarArr = this.a;
        gta gtaVar = gtaVarArr[0];
        gta gtaVar2 = gtaVarArr[1];
        gtaVarArr[0] = gtaVar2;
        gtaVarArr[1] = gtaVar;
        int[] iArr = this.n;
        int i = iArr[0];
        iArr[0] = iArr[1];
        iArr[1] = i;
        gtaVar2.animate().cancel();
        gtaVar2.k(charSequence);
        gtaVar2.setVisibility(0);
        gtaVar2.setAlpha(0.0f);
        int M = pl.M(16.0f);
        if (!z) {
            M = -M;
        }
        gtaVar2.setTranslationY(M);
        gtaVar2.animate().alpha(1.0f).translationY(0.0f).setDuration(j).setInterpolator(j63Var).start();
        gtaVar.animate().cancel();
        gtaVar.animate().alpha(0.0f).translationY(z ? -pl.M(16.0f) : pl.M(16.0f)).setDuration(j).setInterpolator(j63Var).withEndAction(new lsa(gtaVar, b)).start();
        requestLayout();
    }

    public final void f() {
        nsa nsaVar;
        int i = 0;
        while (true) {
            gta[] gtaVarArr = this.a;
            int length = gtaVarArr.length;
            nsaVar = this.s;
            if (i >= length) {
                break;
            }
            gta gtaVar = gtaVarArr[i];
            if (gtaVar != null) {
                gtaVar.setTextColor(nsaVar.p0);
                gtaVar.setEmojiColor(nsaVar.p0);
                int i2 = this.n[i];
                if (i2 != 0) {
                    Drawable leftDrawable = i2 == 3 ? gtaVar.getLeftDrawable() : gtaVar.getRightDrawable();
                    if (leftDrawable != null) {
                        leftDrawable.setColorFilter(new PorterDuffColorFilter(nsaVar.p0, PorterDuff.Mode.SRC_IN));
                    }
                }
            }
            i++;
        }
        gta gtaVar2 = this.b;
        if (gtaVar2 != null) {
            gtaVar2.setTextColor(nsaVar.q0);
        }
        gta gtaVar3 = this.c;
        if (gtaVar3 != null) {
            gtaVar3.setTextColor(nsaVar.q0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        gta gtaVar = this.b;
        boolean z2 = (gtaVar == null || gtaVar.getVisibility() == 8) ? false : true;
        gta[] gtaVarArr = this.a;
        for (gta gtaVar2 : gtaVarArr) {
            if (gtaVar2 != null && gtaVar2.getVisibility() != 8) {
                int M = z2 ? pl.M(5.0f) + (((i6 / 2) - gtaVar2.getTextHeight()) / 2) : (i6 - gtaVar2.getTextHeight()) / 2;
                int measuredWidth = (i5 - gtaVar2.getMeasuredWidth()) / 2;
                int paddingTop = M - gtaVar2.getPaddingTop();
                gtaVar2.layout(measuredWidth, paddingTop, gtaVar2.getMeasuredWidth() + measuredWidth, gtaVar2.getMeasuredHeight() + paddingTop);
            }
        }
        if (z2) {
            gta[] gtaVarArr2 = {this.b, this.c};
            for (int i7 = 0; i7 < 2; i7++) {
                gta gtaVar3 = gtaVarArr2[i7];
                if (gtaVar3 != null && gtaVar3.getVisibility() != 8) {
                    int i8 = i6 / 2;
                    int textHeight = (((i8 - gtaVar3.getTextHeight()) / 2) + i8) - pl.M(2.0f);
                    int measuredWidth2 = (i5 - gtaVar3.getMeasuredWidth()) / 2;
                    gtaVar3.layout(measuredWidth2, textHeight, gtaVar3.getMeasuredWidth() + measuredWidth2, gtaVar3.getTextHeight() + textHeight);
                }
            }
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt != gtaVarArr[0] && childAt != gtaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        gta[] gtaVarArr = this.a;
        for (gta gtaVar : gtaVarArr) {
            if (gtaVar != null && gtaVar.getVisibility() != 8) {
                gtaVar.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gtaVar.getPaddingBottom() + gtaVar.getPaddingTop() + pl.M(24.0f), TLObject.FLAG_31));
            }
        }
        gta gtaVar2 = this.b;
        if (gtaVar2 != null && gtaVar2.getVisibility() != 8) {
            this.b.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_31));
        }
        gta gtaVar3 = this.c;
        if (gtaVar3 != null && gtaVar3.getVisibility() != 8) {
            this.c.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_31));
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != gtaVarArr[0] && childAt != gtaVarArr[1] && childAt != this.b && childAt != this.c && childAt.getVisibility() != 8) {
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
        gta gtaVar = this.a[0];
        if (this.f == null || gtaVar == null || gtaVar.getVisibility() != 0) {
            this.r = false;
            return false;
        }
        float x = getX() + motionEvent.getX();
        float y = motionEvent.getY();
        nsa nsaVar = this.s;
        titlePillLeft = nsaVar.getTitlePillLeft();
        if (x >= titlePillLeft) {
            titlePillRight = nsaVar.getTitlePillRight();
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
