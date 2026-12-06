// default package

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tg1 extends bh1 {
    public final k3d U;
    public final /* synthetic */ dh1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg1(dh1 dh1Var, Context context) {
        super(dh1Var, context);
        this.V = dh1Var;
        this.U = new k3d();
    }

    @Override // kua
    public final void N(Drawable drawable) {
        k3d k3dVar = this.U;
        l35 c = k3dVar.c(drawable);
        k3dVar.a(c);
        Typeface typeface = ul.a;
        dh1 dh1Var = this.V;
        dh1Var.a.a = c;
        p02 p02Var = dh1Var.X;
        if (p02Var != null) {
            p02Var.invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        dl4 dl4Var = dl4.f;
        if (dl4Var == null || !dl4Var.a) {
            return super.dispatchTouchEvent(motionEvent);
        }
        wc0 wc0Var = (wc0) dl4.t().d;
        if (wc0Var == null) {
            return true;
        }
        wc0Var.onTouchEvent(motionEvent);
        return true;
    }

    @Override // kua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        k97 k97Var = MediaController.z().v0;
        if (k97Var == null || !k97Var.h4() || k97Var.T == 0) {
            return;
        }
        long B0 = k97.B0(k97Var.k);
        dh1 dh1Var = this.V;
        if (B0 == (-dh1Var.f.id)) {
            MediaController.z().s0(dh1Var.N0(false), dh1Var.f0, dh1Var.e0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
            dh1 dh1Var = this.V;
            if (i12 >= childCount) {
                dh1Var.h1();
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
                int i14 = i13 & yt7.w1;
                int i15 = i13 & 7;
                if (i15 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i15 != 5) {
                    i7 = layoutParams.leftMargin;
                    if (i14 == 16) {
                        if (i14 == 48) {
                            i10 = layoutParams.topMargin + getPaddingTop();
                            aVar4 = ((e) dh1Var).actionBar;
                            if (childAt != aVar4) {
                                aVar5 = ((e) dh1Var).actionBar;
                                if (aVar5.getVisibility() == 0) {
                                    aVar6 = ((e) dh1Var).actionBar;
                                    i10 += aVar6.getMeasuredHeight();
                                }
                            }
                        } else if (i14 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = (i4 - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt == dh1Var.I) {
                            int M = ul.M(24.0f);
                            aVar2 = ((e) dh1Var).actionBar;
                            if (aVar2.getVisibility() == 0) {
                                aVar3 = ((e) dh1Var).actionBar;
                                i11 = aVar3.getMeasuredHeight() / 2;
                            } else {
                                i11 = 0;
                            }
                            i10 -= M - i11;
                        } else {
                            aVar = ((e) dh1Var).actionBar;
                            if (childAt == aVar) {
                                i10 -= getPaddingTop();
                            } else if (childAt == this.M || childAt == dh1Var.X) {
                                i10 = 0;
                            } else if (childAt == dh1Var.w) {
                                i10 = -dh1Var.e;
                            }
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = (((i4 - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt == dh1Var.I) {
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
                if (childAt == dh1Var.I) {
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
        dh1 dh1Var = this.V;
        l35 l35Var = dh1Var.a.a;
        if (l35Var instanceof m35) {
            ((m35) l35Var).c(size, size2);
        }
        setMeasuredDimension(size, size2);
        int paddingTop = size2 - getPaddingTop();
        aVar = ((e) dh1Var).actionBar;
        measureChildWithMargins(aVar, i, 0, i2, 0);
        aVar2 = ((e) dh1Var).actionBar;
        int measuredHeight = aVar2.getMeasuredHeight();
        aVar3 = ((e) dh1Var).actionBar;
        if (aVar3.getVisibility() == 0) {
            paddingTop -= measuredHeight;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() != 8) {
                aVar4 = ((e) dh1Var).actionBar;
                if (childAt != aVar4) {
                    if (childAt == dh1Var.w || childAt == dh1Var.n) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.max(ul.M(10.0f), View.MeasureSpec.getSize(i2)) + (dh1Var.e << 1), TLObject.FLAG_30));
                    } else if (childAt == dh1Var.I) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
                    } else {
                        measureChildWithMargins(childAt, i, 0, i2, 0);
                    }
                }
            }
        }
    }
}
