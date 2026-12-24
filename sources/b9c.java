// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b9c extends uo9 {
    public final /* synthetic */ byte i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9c(Context context) {
        super(context);
        this.i3 = (byte) 12;
    }

    @Override // uo9
    public final Integer d1(int i) {
        switch (this.i3) {
            case 1:
                return 0;
            case 2:
                return 0;
            case 5:
                return 0;
            case 8:
                return 0;
            case 13:
                return 0;
            default:
                return super.d1(i);
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 0:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
                }
                break;
            case 6:
                if (getParent() != null && getParent().getParent() != null) {
                    ViewParent parent = getParent().getParent();
                    boolean z = true;
                    if (!canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                        z = false;
                    }
                    parent.requestDisallowInterceptTouchEvent(z);
                }
                break;
            case 11:
                if (getParent() != null && getParent().getParent() != null) {
                    ViewParent parent2 = getParent().getParent();
                    boolean z2 = true;
                    if (!canScrollHorizontally(-1) && !canScrollHorizontally(1)) {
                        z2 = false;
                    }
                    parent2.requestDisallowInterceptTouchEvent(z2);
                }
                break;
            case 14:
                if (getParent() != null && getParent().getParent() != null) {
                    getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
                }
                break;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.i3) {
            case 4:
                int size = View.MeasureSpec.getSize(i2);
                int b = (getAdapter().b() * cn.M(50.0f)) + cn.M(4.0f);
                if (b <= size) {
                    size = b;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
                break;
            case 9:
                int size2 = View.MeasureSpec.getSize(i2);
                int b2 = (getAdapter().b() * cn.M(50.0f)) + cn.M(4.0f);
                if (b2 <= size2) {
                    size2 = b2;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 12:
                if (motionEvent.getAction() == 0) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        switch (this.i3) {
            case 3:
                rect.bottom = cn.M(60.0f) + rect.bottom;
                break;
            case 10:
                rect.bottom = cn.M(60.0f) + rect.bottom;
                break;
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        switch (this.i3) {
            case 7:
                return false;
            default:
                return super.requestFocus(i, rect);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void x0(View view, View view2) {
        switch (this.i3) {
            case 3:
                if (view instanceof az8) {
                    super.x0(view, view2);
                    break;
                }
                break;
            case 10:
                if (view instanceof az8) {
                    super.x0(view, view2);
                    break;
                }
                break;
            default:
                super.x0(view, view2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9c(Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.i3 = b;
    }
}
