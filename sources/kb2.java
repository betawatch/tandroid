// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kb2 extends FrameLayout implements tue {
    public final o2a a;
    public final RadialProgressView b;
    public final wue c;
    public final qca d;
    public float e;
    public int f;

    public kb2(Context context, wue wueVar) {
        super(context);
        this.c = wueVar;
        this.d = new qca(wueVar);
        o2a o2aVar = new o2a(this, context);
        this.a = o2aVar;
        o2aVar.setWillNotDraw(false);
        addView(o2aVar, g2i.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, wueVar);
        this.b = radialProgressView;
        radialProgressView.setSize(pm.M(28.0f));
        radialProgressView.setProgressColor(ave.u0(ave.h1(wueVar) ? ave.Ea : ave.Tc, wueVar));
        o2aVar.addView(radialProgressView, g2i.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // tue
    public final void updateColors() {
        wue wueVar = this.c;
        try {
            this.b.setProgressColor(ave.u0(ave.h1(wueVar) ? ave.Ea : ave.Tc, wueVar));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
