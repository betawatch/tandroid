// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class dd2 extends FrameLayout implements oxb {
    public final j7a a;
    public final RadialProgressView b;
    public final rxb c;
    public final uha d;
    public float e;
    public int f;

    public dd2(Context context, rxb rxbVar) {
        super(context);
        this.c = rxbVar;
        this.d = new uha(rxbVar);
        j7a j7aVar = new j7a(this, context);
        this.a = j7aVar;
        j7aVar.setWillNotDraw(false);
        addView(j7aVar, x2f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, rxbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        radialProgressView.setProgressColor(vxb.u0(vxb.g1(rxbVar) ? vxb.Ea : vxb.Tc, rxbVar));
        j7aVar.addView(radialProgressView, x2f.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // oxb
    public final void updateColors() {
        rxb rxbVar = this.c;
        try {
            this.b.setProgressColor(vxb.u0(vxb.g1(rxbVar) ? vxb.Ea : vxb.Tc, rxbVar));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
