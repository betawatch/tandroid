// default package

import android.app.Activity;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mw extends HorizontalScrollView {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ik5 b;
    public final /* synthetic */ FrameLayout c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw(FrameLayout frameLayout, Activity activity, ik5 ik5Var, byte b) {
        super(activity);
        this.a = b;
        this.c = frameLayout;
        this.b = ik5Var;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                boolean onInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                ((zw) this.c).e.getMeasuredWidth();
                getMeasuredWidth();
                Typeface typeface = pm.a;
                return onInterceptTouchEvent;
            default:
                return super.onInterceptTouchEvent(motionEvent);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                kqe kqeVar = ((zw) this.c).e;
                kqeVar.measure(View.MeasureSpec.makeMeasureSpec((View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight(), 0), i2);
                setMeasuredDimension(View.MeasureSpec.getSize(i), kqeVar.getMeasuredHeight());
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        nw nwVar;
        dkc dkcVar;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        ik5 ik5Var = this.b;
        switch (b) {
            case 0:
                super.onScrollChanged(i, i2, i3, i4);
                if (ik5Var.d != null) {
                    ik5Var.d = null;
                    ik5Var.f = null;
                }
                nw nwVar2 = (nw) frameLayout;
                dkc dkcVar2 = nwVar2.f;
                if (dkcVar2 != null && dkcVar2.diff && !nwVar2.n) {
                    hy hyVar = nwVar2.b;
                    if (hyVar != null) {
                        hyVar.L = i;
                    }
                    if (nwVar2.getParent() instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) nwVar2.getParent();
                        for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                            View childAt = viewGroup.getChildAt(i5);
                            if (childAt != nwVar2 && (childAt instanceof nw) && (dkcVar = (nwVar = (nw) childAt).f) != null && dkcVar.diff) {
                                nwVar.n = true;
                                nwVar.d.scrollTo(i, 0);
                                nwVar.n = false;
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                super.onScrollChanged(i, i2, i3, i4);
                if (ik5Var.d != null) {
                    ik5Var.d = null;
                    ik5Var.f = null;
                }
                ((zw) frameLayout).a();
                fte fteVar = ((l) ik5Var).T0;
                if (fteVar != null && fteVar.w()) {
                    fteVar.v();
                    break;
                }
                break;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 1:
                if (((zw) this.c).e.getMeasuredWidth() > getMeasuredWidth() - pm.M(36.0f)) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        switch (this.a) {
            case 1:
                l.R(this.b);
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            default:
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
    }
}
