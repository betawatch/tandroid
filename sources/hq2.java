// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hq2 extends FrameLayout implements oxb {
    public final mf0 a;

    public hq2(Context context) {
        super(context);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var, x2f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = vxb.P0;
        mf0 mf0Var = this.a;
        yt3.a(canvas, drawable, (mf0Var.getWidth() / 2.0f) + mf0Var.getLeft(), (mf0Var.getHeight() / 2.0f) + mf0Var.getTop(), mf0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(136.0f), TLObject.FLAG_30));
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // oxb
    public final void updateColors() {
    }
}
