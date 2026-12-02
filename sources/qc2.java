// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qc2 extends FrameLayout implements ptb {
    public final eu a;
    public final RadialProgressView b;
    public final stb c;
    public float d;
    public int e;

    public qc2(Context context, stb stbVar) {
        super(context);
        this.c = stbVar;
        eu euVar = new eu(this, context);
        this.a = euVar;
        euVar.setWillNotDraw(false);
        addView(euVar, tye.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, stbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(ol.M(28.0f));
        radialProgressView.setProgressColor(xtb.v0(xtb.g1(stbVar) ? xtb.Ka : xtb.Zc, stbVar));
        euVar.addView(radialProgressView, tye.e(32, 32, 17));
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

    @Override // ptb
    public final void updateColors() {
        stb stbVar = this.c;
        try {
            this.b.setProgressColor(xtb.v0(xtb.g1(stbVar) ? xtb.Ka : xtb.Zc, stbVar));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
