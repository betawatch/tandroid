// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ch1 extends uwa {
    public final /* synthetic */ kh1 a0;
    public final lwf b0;
    public final /* synthetic */ kh1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch1(kh1 kh1Var, Context context) {
        super(context, null);
        this.c0 = kh1Var;
        this.a0 = kh1Var;
        this.b0 = new lwf();
    }

    @Override // uwa
    public final void M(Drawable drawable) {
        lwf lwfVar = this.b0;
        v65 c = lwfVar.c(drawable);
        lwfVar.a(c);
        Typeface typeface = nm.a;
        kh1 kh1Var = this.c0;
        kh1Var.a.a = c;
        o02 o02Var = kh1Var.a0;
        if (o02Var != null) {
            o02Var.invalidate();
        }
    }

    public final void Q(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        kh1 kh1Var = this.a0;
        if (kh1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, kh1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, kh1Var.w.getY());
        kh1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = kh1Var.w.getChildCount();
            ov ovVar = kh1Var.w;
            if (i >= childCount) {
                ovVar.getClass();
                canvas.restore();
                return;
            }
            View childAt = ovVar.getChildAt(i);
            RectF rectF2 = kh1Var.T0;
            if (rectF == null || kh1Var.w == null || childAt == null) {
                z = false;
            } else {
                rectF2.set(childAt.getX(), kh1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), kh1Var.w.getY() + childAt.getY() + childAt.getHeight());
                z = !rectF2.intersect(rectF);
            }
            if (!z) {
                if (childAt instanceof pd2) {
                    canvas.save();
                    canvas.translate(childAt.getX(), childAt.getY());
                    pd2 pd2Var = (pd2) childAt;
                    if (pd2Var.M0()) {
                        canvas.save();
                        canvas.translate(0.0f, pd2Var.c0);
                        pd2Var.N0(canvas, true, false);
                        canvas.restore();
                    }
                    canvas.restore();
                    kh1Var.w.drawChild(canvas, childAt, uptimeMillis);
                    if (pd2Var.v2()) {
                        canvas.save();
                        canvas.translate(pd2Var.getX(), pd2Var.getY());
                        pd2Var.k1(canvas);
                        canvas.restore();
                    }
                } else {
                    boolean z2 = childAt instanceof pm1;
                    ov ovVar2 = kh1Var.w;
                    if (z2) {
                        ovVar2.drawChild(canvas, childAt, uptimeMillis);
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        ((pm1) childAt).K(canvas);
                        canvas.restore();
                    } else {
                        ovVar2.drawChild(canvas, childAt, uptimeMillis);
                    }
                }
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        tm4 tm4Var = tm4.h;
        if (tm4Var == null || !tm4Var.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        ud0 ud0Var = (ud0) tm4.t().e;
        if (ud0Var == null) {
            return true;
        }
        ud0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // uwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dc7 dc7Var = MediaController.x().y0;
        if (dc7Var == null || !dc7Var.u4() || dc7Var.T == 0) {
            return;
        }
        long E0 = dc7.E0(dc7Var.k);
        kh1 kh1Var = this.c0;
        if (E0 == (-kh1Var.f.id)) {
            MediaController.x().o0(kh1Var.V0(false), kh1Var.i0, kh1Var.h0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        a aVar;
        a aVar2;
        int i11;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        int childCount = getChildCount();
        int i12 = 0;
        while (true) {
            kh1 kh1Var = this.c0;
            if (i12 >= childCount) {
                kh1Var.p1();
                K();
                return;
            }
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = layoutParams.gravity;
                if (i13 == -1) {
                    i13 = 51;
                }
                int i14 = i13 & ex7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) kh1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) kh1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) kh1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == kh1Var.L) {
                            int M = nm.M(24.0f);
                            aVar2 = ((e) kh1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) kh1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) kh1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.P || childAt == kh1Var.a0) {
                                i10 = 0;
                            } else if (childAt == kh1Var.w) {
                                i10 = -kh1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == kh1Var.L) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = i3 - measuredWidth;
                    i6 = layoutParams.rightMargin;
                }
                i7 = i5 - i6;
                if (i14 == 16) {
                }
                i10 = i8 - i9;
                if (childAt == kh1Var.L) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
            i12++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a aVar;
        a aVar2;
        a aVar3;
        a aVar4;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        kh1 kh1Var = this.c0;
        v65 v65Var = kh1Var.a.a;
        if (v65Var instanceof z65) {
            z65 z65Var = (z65) v65Var;
            z65Var.h = size;
            z65Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) kh1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) kh1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) kh1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) kh1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == kh1Var.w || childAt == kh1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(nm.M(10.0f), View.MeasureSpec.getSize(i2)) + (kh1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == kh1Var.L) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
