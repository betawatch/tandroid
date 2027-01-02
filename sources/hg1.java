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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hg1 extends gla {
    public final /* synthetic */ pg1 a0;
    public final c4g b0;
    public final /* synthetic */ pg1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg1(pg1 pg1Var, Context context) {
        super(context, null);
        this.c0 = pg1Var;
        this.a0 = pg1Var;
        this.b0 = new c4g();
    }

    @Override // gla
    public final void M(Drawable drawable) {
        c4g c4gVar = this.b0;
        f25 c = c4gVar.c(drawable);
        c4gVar.a(c);
        Typeface typeface = pm.a;
        pg1 pg1Var = this.c0;
        pg1Var.a.a = c;
        xy1 xy1Var = pg1Var.a0;
        if (xy1Var != null) {
            xy1Var.invalidate();
        }
    }

    public final void Q(Canvas canvas, RectF rectF) {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        pg1 pg1Var = this.a0;
        if (pg1Var.w.f1()) {
            canvas.save();
            canvas.clipRect(rectF);
            drawChild(canvas, pg1Var.w, uptimeMillis);
            canvas.restore();
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        canvas.translate(0.0f, pg1Var.w.getY());
        pg1Var.w.getClass();
        int i = 0;
        while (true) {
            int childCount = pg1Var.w.getChildCount();
            pv pvVar = pg1Var.w;
            if (i >= childCount) {
                pvVar.getClass();
                canvas.restore();
                return;
            }
            View childAt = pvVar.getChildAt(i);
            RectF rectF2 = pg1Var.T0;
            if (rectF == null || pg1Var.w == null || childAt == null) {
                z = false;
            } else {
                rectF2.set(childAt.getX(), pg1Var.w.getY() + childAt.getY(), childAt.getX() + childAt.getWidth(), pg1Var.w.getY() + childAt.getY() + childAt.getHeight());
                z = !rectF2.intersect(rectF);
            }
            if (!z) {
                if (childAt instanceof nb2) {
                    canvas.save();
                    canvas.translate(childAt.getX(), childAt.getY());
                    nb2 nb2Var = (nb2) childAt;
                    if (nb2Var.L0()) {
                        canvas.save();
                        canvas.translate(0.0f, nb2Var.c0);
                        nb2Var.M0(canvas, true, false);
                        canvas.restore();
                    }
                    canvas.restore();
                    pg1Var.w.drawChild(canvas, childAt, uptimeMillis);
                    if (nb2Var.v2()) {
                        canvas.save();
                        canvas.translate(nb2Var.getX(), nb2Var.getY());
                        nb2Var.k1(canvas);
                        canvas.restore();
                    }
                } else {
                    boolean z2 = childAt instanceof pl1;
                    pv pvVar2 = pg1Var.w;
                    if (z2) {
                        pvVar2.drawChild(canvas, childAt, uptimeMillis);
                        canvas.save();
                        canvas.translate(childAt.getX(), childAt.getY());
                        ((pl1) childAt).G(canvas);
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
        mi4 mi4Var = mi4.h;
        if (mi4Var == null || !mi4Var.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        od0 od0Var = (od0) mi4.G().e;
        if (od0Var == null) {
            return true;
        }
        od0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // gla, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        n57 n57Var = MediaController.x().y0;
        if (n57Var == null || !n57Var.u4() || n57Var.T == 0) {
            return;
        }
        long E0 = n57.E0(n57Var.k);
        pg1 pg1Var = this.c0;
        if (E0 == (-pg1Var.f.id)) {
            MediaController.x().o0(pg1Var.V0(false), pg1Var.i0, pg1Var.h0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
            pg1 pg1Var = this.c0;
            if (i12 >= childCount) {
                pg1Var.p1();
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
                int i14 = i13 & jq7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) pg1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) pg1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) pg1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == pg1Var.L) {
                            int M = pm.M(24.0f);
                            aVar2 = ((e) pg1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) pg1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) pg1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.P || childAt == pg1Var.a0) {
                                i10 = 0;
                            } else if (childAt == pg1Var.w) {
                                i10 = -pg1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == pg1Var.L) {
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
                if (childAt == pg1Var.L) {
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
        pg1 pg1Var = this.c0;
        f25 f25Var = pg1Var.a.a;
        if (f25Var instanceof j25) {
            j25 j25Var = (j25) f25Var;
            j25Var.h = size;
            j25Var.n = size2;
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) pg1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) pg1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) pg1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) pg1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == pg1Var.w || childAt == pg1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(pm.M(10.0f), View.MeasureSpec.getSize(i2)) + (pg1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == pg1Var.L) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
