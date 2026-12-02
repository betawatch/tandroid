// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class mp2 extends FrameLayout implements ptb {
    public final af0 a;

    public mp2(Context context) {
        super(context);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var, tye.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = xtb.R0;
        af0 af0Var = this.a;
        ct3.a(canvas, drawable, (af0Var.getWidth() / 2.0f) + af0Var.getLeft(), (af0Var.getHeight() / 2.0f) + af0Var.getTop(), af0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(136.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // ptb
    public final void updateColors() {
    }
}
