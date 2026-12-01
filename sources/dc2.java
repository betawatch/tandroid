// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dc2 extends FrameLayout implements vsb {
    public final rt a;
    public final RadialProgressView b;
    public final ysb c;
    public float d;
    public int e;

    public dc2(Context context, ysb ysbVar) {
        super(context);
        this.c = ysbVar;
        rt rtVar = new rt(this, context);
        this.a = rtVar;
        rtVar.setWillNotDraw(false);
        addView(rtVar, uxe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, ysbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        radialProgressView.setProgressColor(ctb.v0(ctb.g1(ysbVar) ? ctb.Ka : ctb.Zc, ysbVar));
        rtVar.addView(radialProgressView, uxe.e(32, 32, 17));
    }

    public final void a(float f, int i) {
        if (this.d != f) {
            invalidate();
        }
        this.d = f;
        this.e = i;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // vsb
    public final void updateColors() {
        ysb ysbVar = this.c;
        try {
            this.b.setProgressColor(ctb.v0(ctb.g1(ysbVar) ? ctb.Ka : ctb.Zc, ysbVar));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
