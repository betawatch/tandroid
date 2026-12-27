// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ScrollView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class le extends ScrollView {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le(Context context, qk5 qk5Var) {
        super(context, null, 0, R.style.scrollbarShapeStyle);
        this.a = (byte) 2;
        this.b = qk5Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 0:
                boolean drawChild = super.drawChild(canvas, view, j);
                BitmapDrawable[] bitmapDrawableArr = ((df) this.b).H;
                if (bitmapDrawableArr[0].getPaint().getAlpha() != 0) {
                    bitmapDrawableArr[0].setBounds(0, getScrollY(), getMeasuredWidth(), an.M(3.0f) + getScrollY());
                    bitmapDrawableArr[0].draw(canvas);
                }
                if (bitmapDrawableArr[1].getPaint().getAlpha() != 0) {
                    bitmapDrawableArr[1].setBounds(0, (getMeasuredHeight() + getScrollY()) - an.M(3.0f), getMeasuredWidth(), getMeasuredHeight() + getScrollY());
                    bitmapDrawableArr[1].draw(canvas);
                }
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                super.onMeasure(i, i2);
                setMeasuredDimension(((qk5) obj).getMeasuredWidth(), getMeasuredHeight());
                break;
            case 3:
                a66 a66Var = (a66) obj;
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                if (an.S1() || size2 > size) {
                    M = an.M(144.0f);
                    a66Var.l2 = M;
                } else {
                    M = an.M(56.0f);
                    a66Var.l2 = M;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
                break;
            case 4:
            default:
                super.onMeasure(i, i2);
                break;
            case 5:
                ((rg8) obj).w0 = View.MeasureSpec.getSize(i2) - an.M(30.0f);
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i, Rect rect) {
        switch (this.a) {
            case 5:
                return false;
            default:
                return super.onRequestFocusInDescendants(i, rect);
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onScrollChanged(i, i2, i3, i4);
                ((fu0) this.b).a();
                break;
            default:
                super.onScrollChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                int i = ((vu6) obj).a;
                if (i == 1 || i == 2 || i == 4) {
                    rect.bottom = an.M(40.0f) + rect.bottom;
                }
                break;
            case 5:
                byte b2 = ((rg8) obj).M1;
                if (b2 == 1 || b2 == 2 || b2 == 4) {
                    rect.bottom = an.M(40.0f) + rect.bottom;
                }
                break;
            case 6:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (!usersSelectActivity.w) {
                    rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
                    rect.top = dd9.v(20.0f, usersSelectActivity.V, rect.top);
                    rect.bottom = dd9.v(50.0f, usersSelectActivity.V, rect.bottom);
                    break;
                } else {
                    usersSelectActivity.w = false;
                    break;
                }
        }
        return super.requestChildRectangleOnScreen(view, rect, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le(Context context, fu0 fu0Var) {
        super(context);
        this.a = (byte) 1;
        this.b = fu0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ le(m28 m28Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = m28Var;
    }
}
