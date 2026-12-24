// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bo2 extends po4 {
    public static int W;
    public final /* synthetic */ byte V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bo2(Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.V = b;
    }

    public static int g(View view) {
        int i = 0;
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int i2 = 0;
            while (i < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof l6d) && childAt.getMeasuredHeight() > 0) {
                    i2 = Math.max(i2, childAt.getMeasuredHeight());
                }
                i++;
            }
            i = i2;
        }
        return i > 0 ? i : W;
    }

    @Override // po4
    public final int getColumnsCount() {
        switch (this.V) {
            case 1:
            case 3:
                return 3;
            case 2:
            default:
                return super.getColumnsCount();
        }
    }

    @Override // po4
    public final int getViewType() {
        switch (this.V) {
            case 3:
                return 2;
            default:
                return super.getViewType();
        }
    }

    @Override // po4, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.V) {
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(104.0f));
                break;
        }
    }
}
