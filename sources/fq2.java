// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fq2 extends FrameLayout implements h0c {
    public final mf0 a;

    public fq2(Context context) {
        super(context);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        mf0Var.setRoundRadius(bm.M(20.0f));
        addView(mf0Var, o6f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = p0c.P0;
        mf0 mf0Var = this.a;
        eu3.a(canvas, drawable, (mf0Var.getWidth() / 2.0f) + mf0Var.getLeft(), (mf0Var.getHeight() / 2.0f) + mf0Var.getTop(), mf0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(136.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
