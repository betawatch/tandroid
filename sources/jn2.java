// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jn2 extends FrameLayout implements xue {
    public final vf0 a;

    public jn2(Context context) {
        super(context);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(20.0f));
        addView(vf0Var, f2i.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = eve.P0;
        vf0 vf0Var = this.a;
        sr3.a(canvas, drawable, (vf0Var.getWidth() / 2.0f) + vf0Var.getLeft(), (vf0Var.getHeight() / 2.0f) + vf0Var.getTop(), vf0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(136.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
