// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ad2 extends FrameLayout implements fwb {
    public final pu a;
    public final RadialProgressView b;
    public final iwb c;
    public float d;
    public int e;

    public ad2(Context context, iwb iwbVar) {
        super(context);
        this.c = iwbVar;
        pu puVar = new pu(this, context);
        this.a = puVar;
        puVar.setWillNotDraw(false);
        addView(puVar, k1f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, iwbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        radialProgressView.setProgressColor(nwb.w0(nwb.i1(iwbVar) ? nwb.Ka : nwb.Zc, iwbVar));
        puVar.addView(radialProgressView, k1f.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // fwb
    public final void updateColors() {
        iwb iwbVar = this.c;
        try {
            this.b.setProgressColor(nwb.w0(nwb.i1(iwbVar) ? nwb.Ka : nwb.Zc, iwbVar));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
