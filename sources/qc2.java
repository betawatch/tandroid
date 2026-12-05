// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qc2 extends FrameLayout implements evb {
    public final fu a;
    public final RadialProgressView b;
    public final hvb c;
    public float d;
    public int e;

    public qc2(Context context, hvb hvbVar) {
        super(context);
        this.c = hvbVar;
        fu fuVar = new fu(this, context);
        this.a = fuVar;
        fuVar.setWillNotDraw(false);
        addView(fuVar, j0f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, hvbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(pl.M(28.0f));
        radialProgressView.setProgressColor(lvb.v0(lvb.g1(hvbVar) ? lvb.Ka : lvb.Zc, hvbVar));
        fuVar.addView(radialProgressView, j0f.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // evb
    public final void updateColors() {
        hvb hvbVar = this.c;
        try {
            this.b.setProgressColor(lvb.v0(lvb.g1(hvbVar) ? lvb.Ka : lvb.Zc, hvbVar));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
