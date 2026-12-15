// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dd2 extends FrameLayout implements vxb {
    public final m7a a;
    public final RadialProgressView b;
    public final yxb c;
    public final xha d;
    public float e;
    public int f;

    public dd2(Context context, yxb yxbVar) {
        super(context);
        this.c = yxbVar;
        this.d = new xha(yxbVar);
        m7a m7aVar = new m7a(this, context);
        this.a = m7aVar;
        m7aVar.setWillNotDraw(false);
        addView(m7aVar, h3f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, yxbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        radialProgressView.setProgressColor(cyb.u0(cyb.g1(yxbVar) ? cyb.Ea : cyb.Tc, yxbVar));
        m7aVar.addView(radialProgressView, h3f.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // vxb
    public final void updateColors() {
        yxb yxbVar = this.c;
        try {
            this.b.setProgressColor(cyb.u0(cyb.g1(yxbVar) ? cyb.Ea : cyb.Tc, yxbVar));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
