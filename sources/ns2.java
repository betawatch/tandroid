// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ns2 extends FrameLayout implements w6c {
    public final yg0 a;

    public ns2(Context context) {
        super(context);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var, eff.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = d7c.P0;
        yg0 yg0Var = this.a;
        wx3.a(canvas, drawable, (yg0Var.getWidth() / 2.0f) + yg0Var.getLeft(), (yg0Var.getHeight() / 2.0f) + yg0Var.getTop(), yg0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(136.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
