// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qc2 extends FrameLayout implements otb {
    public final eu a;
    public final RadialProgressView b;
    public final rtb c;
    public float d;
    public int e;

    public qc2(Context context, rtb rtbVar) {
        super(context);
        this.c = rtbVar;
        eu euVar = new eu(this, context);
        this.a = euVar;
        euVar.setWillNotDraw(false);
        addView(euVar, sye.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, rtbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(ol.M(28.0f));
        radialProgressView.setProgressColor(wtb.v0(wtb.g1(rtbVar) ? wtb.Ka : wtb.Zc, rtbVar));
        euVar.addView(radialProgressView, sye.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // otb
    public final void updateColors() {
        rtb rtbVar = this.c;
        try {
            this.b.setProgressColor(wtb.v0(wtb.g1(rtbVar) ? wtb.Ka : wtb.Zc, rtbVar));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
