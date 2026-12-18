// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ge2 extends FrameLayout implements c6c {
    public final gfa a;
    public final RadialProgressView b;
    public final f6c c;
    public final xpa d;
    public float e;
    public int f;

    public ge2(Context context, f6c f6cVar) {
        super(context);
        this.c = f6cVar;
        this.d = new xpa(f6cVar);
        gfa gfaVar = new gfa(this, context);
        this.a = gfaVar;
        gfaVar.setWillNotDraw(false);
        addView(gfaVar, zdf.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, f6cVar);
        this.b = radialProgressView;
        radialProgressView.setSize(cm.M(28.0f));
        radialProgressView.setProgressColor(j6c.u0(j6c.g1(f6cVar) ? j6c.Ea : j6c.Tc, f6cVar));
        gfaVar.addView(radialProgressView, zdf.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // c6c
    public final void updateColors() {
        f6c f6cVar = this.c;
        try {
            this.b.setProgressColor(j6c.u0(j6c.g1(f6cVar) ? j6c.Ea : j6c.Tc, f6cVar));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
