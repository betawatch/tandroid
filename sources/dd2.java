// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dd2 extends FrameLayout implements zxb {
    public final p7a a;
    public final RadialProgressView b;
    public final cyb c;
    public final aia d;
    public float e;
    public int f;

    public dd2(Context context, cyb cybVar) {
        super(context);
        this.c = cybVar;
        this.d = new aia(cybVar);
        p7a p7aVar = new p7a(this, context);
        this.a = p7aVar;
        p7aVar.setWillNotDraw(false);
        addView(p7aVar, l3f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, cybVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        radialProgressView.setProgressColor(gyb.u0(gyb.g1(cybVar) ? gyb.Ea : gyb.Tc, cybVar));
        p7aVar.addView(radialProgressView, l3f.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // zxb
    public final void updateColors() {
        cyb cybVar = this.c;
        try {
            this.b.setProgressColor(gyb.u0(gyb.g1(cybVar) ? gyb.Ea : gyb.Tc, cybVar));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
