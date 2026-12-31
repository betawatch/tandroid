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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ng1 extends cqa {
    public final /* synthetic */ vg1 a0;
    public final f4g b0;
    public final /* synthetic */ vg1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ng1(vg1 vg1Var, Context context) {
        super(context, null);
        this.c0 = vg1Var;
        this.a0 = vg1Var;
        this.b0 = new f4g();
    }

    @Override // cqa
    public final void M(Drawable drawable) {
        f4g f4gVar = this.b0;
        b45 c = f4gVar.c(drawable);
        f4gVar.a(c);
        Typeface typeface = pm.a;
        vg1 vg1Var = this.c0;
        vg1Var.a.a = c;
        kz1 kz1Var = vg1Var.a0;
        if (kz1Var != null) {
            kz1Var.invalidate();
        }
    }

    public final void R(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        vg1 vg1Var = this.a0;
        if (vg1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, vg1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, vg1Var.w.getY());
        vg1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = vg1Var.w.getChildCount();
            pv pvVar = vg1Var.w;
            if (i >= childCount) {
                pvVar.getClass();
                canvas.restore();
                return;
            }
            View childAt = pvVar.getChildAt(i);
            RectF rectF2 = vg1Var.T0;
            if (rectF == null || vg1Var.w == null || childAt == null) {
                z = false;
            } else {
                rectF2.set(childAt.getX(), vg1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), vg1Var.w.getY() + childAt.getY() + childAt.getHeight());
                z = !rectF2.intersect(rectF);
            }
            if (!z) {
                if (childAt instanceof hc2) {
                    canvas.save();
                    canvas.translate(childAt.getX(), childAt.getY());
                    hc2 hc2Var = (hc2) childAt;
                    if (hc2Var.M0()) {
                        canvas.save();
                        canvas.translate(0.0f, hc2Var.c0);
                        hc2Var.N0(canvas, true, false);
                        canvas.restore();
                    }
                    canvas.restore();
                    vg1Var.w.drawChild(canvas, childAt, uptimeMillis);
                    if (hc2Var.v2()) {
                        canvas.save();
                        canvas.translate(hc2Var.getX(), hc2Var.getY());
                        hc2Var.k1(canvas);
                        canvas.restore();
                    }
                } else {
                    boolean z2 = childAt instanceof wl1;
                    pv pvVar2 = vg1Var.w;
                    if (z2) {
                        pvVar2.drawChild(canvas, childAt, uptimeMillis);
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        ((wl1) childAt).F(canvas);
                        canvas.restore();
                    } else {
                        pvVar2.drawChild(canvas, childAt, uptimeMillis);
                    }
                }
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        gk4 gk4Var = gk4.h;
        if (gk4Var == null || !gk4Var.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        pd0 pd0Var = (pd0) gk4.u().e;
        if (pd0Var == null) {
            return true;
        }
        pd0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z77 z77Var = MediaController.x().y0;
        if (z77Var == null || !z77Var.u4() || z77Var.T == 0) {
            return;
        }
        long E0 = z77.E0(z77Var.k);
        vg1 vg1Var = this.c0;
        if (E0 == (-vg1Var.f.id)) {
            MediaController.x().o0(vg1Var.V0(false), vg1Var.i0, vg1Var.h0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
            vg1 vg1Var = this.c0;
            if (i12 >= childCount) {
                vg1Var.p1();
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
                int i14 = i13 & ws7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) vg1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) vg1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) vg1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == vg1Var.L) {
                            int M = pm.M(24.0f);
                            aVar2 = ((e) vg1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) vg1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) vg1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.P || childAt == vg1Var.a0) {
                                i10 = 0;
                            } else if (childAt == vg1Var.w) {
                                i10 = -vg1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == vg1Var.L) {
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
                if (childAt == vg1Var.L) {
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
        vg1 vg1Var = this.c0;
        b45 b45Var = vg1Var.a.a;
        if (b45Var instanceof f45) {
            f45 f45Var = (f45) b45Var;
            f45Var.h = size;
            f45Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) vg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) vg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) vg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) vg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == vg1Var.w || childAt == vg1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), View.MeasureSpec.getSize(i2)) + (vg1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == vg1Var.L) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
