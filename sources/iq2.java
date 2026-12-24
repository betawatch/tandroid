// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class iq2 extends pt4 {
    public static int c0;
    public final /* synthetic */ byte b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iq2(Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.b0 = b;
    }

    public static int g(View view) {
        int i = 0;
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int i2 = 0;
            while (i < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof agd) && childAt.getMeasuredHeight() > 0) {
                    i2 = Math.max(i2, childAt.getMeasuredHeight());
                }
                i++;
            }
            i = i2;
        }
        return i > 0 ? i : c0;
    }

    @Override // pt4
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

    @Override // pt4
    public final int getViewType() {
        switch (this.b0) {
            case 3:
                return 2;
            default:
                return super.getViewType();
        }
    }

    @Override // pt4, android.view.View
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(104.0f));
                break;
        }
    }
}
