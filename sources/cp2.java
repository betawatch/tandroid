// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cp2 extends FrameLayout implements tqb {
    public final df0 a;

    public cp2(Context context) {
        super(context);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        df0Var.setRoundRadius(hm.L(20.0f));
        addView(df0Var, dve.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = brb.R0;
        df0 df0Var = this.a;
        is3.a(canvas, drawable, (df0Var.getWidth() / 2.0f) + df0Var.getLeft(), (df0Var.getHeight() / 2.0f) + df0Var.getTop(), df0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(136.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
