// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class aq2 extends it4 {
    public static int c0;
    public final /* synthetic */ byte b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aq2(Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.b0 = b;
    }

    public static int g(View view) {
        int i = 0;
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int i2 = 0;
            while (i < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof ize) && childAt.getMeasuredHeight() > 0) {
                    i2 = Math.max(i2, childAt.getMeasuredHeight());
                }
                i++;
            }
            i = i2;
        }
        return i > 0 ? i : c0;
    }

    @Override // it4
    public final int getColumnsCount() {
        switch (this.b0) {
            case 1:
            case 3:
                return 3;
            case 2:
            default:
                return super.getColumnsCount();
        }
    }

    @Override // it4
    public final int getViewType() {
        switch (this.b0) {
            case 3:
                return 2;
            default:
                return super.getViewType();
        }
    }

    @Override // it4, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.b0) {
            case 0:
                int g = g(this);
                if (g > 0) {
                    setMeasuredDimension(View.MeasureSpec.getSize(i), g);
                    break;
                } else {
                    super.onMeasure(i, i2);
                    break;
                }
            case 1:
            default:
                super.onMeasure(i, i2);
                break;
            case 2:
                setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(104.0f));
                break;
        }
    }
}
