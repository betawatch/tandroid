// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rp2 extends FrameLayout implements kvb {
    public final gf0 a;

    public rp2(Context context) {
        super(context);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        gf0Var.setRoundRadius(ul.M(20.0f));
        addView(gf0Var, n0f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = svb.R0;
        gf0 gf0Var = this.a;
        it3.a(canvas, drawable, (gf0Var.getWidth() / 2.0f) + gf0Var.getLeft(), (gf0Var.getHeight() / 2.0f) + gf0Var.getTop(), gf0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(136.0f), TLObject.FLAG_30));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // kvb
    public final void updateColors() {
    }
}
