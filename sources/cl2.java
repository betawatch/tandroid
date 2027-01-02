// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cl2 extends fl4 {
    public static int c0;
    public final /* synthetic */ byte b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cl2(Context context, ave aveVar, byte b) {
        super(context, aveVar);
        this.b0 = b;
    }

    public static int g(View view) {
        int i = 0;
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int i2 = 0;
            while (i < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof k1g) && childAt.getMeasuredHeight() > 0) {
                    i2 = Math.max(i2, childAt.getMeasuredHeight());
                }
                i++;
            }
            i = i2;
        }
        return i > 0 ? i : c0;
    }

    @Override // fl4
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

    @Override // fl4
    public final int getViewType() {
        switch (this.b0) {
            case 3:
                return 2;
            default:
                return super.getViewType();
        }
    }

    @Override // fl4, android.view.View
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
                setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(104.0f));
                break;
        }
    }
}
