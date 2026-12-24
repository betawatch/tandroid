// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cd2 extends FrameLayout implements h0c {
    public final k9a a;
    public final RadialProgressView b;
    public final k0c c;
    public final wja d;
    public float e;
    public int f;

    public cd2(Context context, k0c k0cVar) {
        super(context);
        this.c = k0cVar;
        this.d = new wja(k0cVar);
        k9a k9aVar = new k9a(this, context);
        this.a = k9aVar;
        k9aVar.setWillNotDraw(false);
        addView(k9aVar, n6f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, k0cVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        radialProgressView.setProgressColor(p0c.u0(p0c.g1(k0cVar) ? p0c.Ea : p0c.Tc, k0cVar));
        k9aVar.addView(radialProgressView, n6f.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // h0c
    public final void updateColors() {
        k0c k0cVar = this.c;
        try {
            this.b.setProgressColor(p0c.u0(p0c.g1(k0cVar) ? p0c.Ea : p0c.Tc, k0cVar));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
