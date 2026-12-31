// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fo2 extends FrameLayout implements tue {
    public final wf0 a;

    public fo2(Context context) {
        super(context);
        wf0 wf0Var = new wf0(context);
        this.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(20.0f));
        addView(wf0Var, g2i.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = ave.P0;
        wf0 wf0Var = this.a;
        ct3.a(canvas, drawable, (wf0Var.getWidth() / 2.0f) + wf0Var.getLeft(), (wf0Var.getHeight() / 2.0f) + wf0Var.getTop(), wf0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(136.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
