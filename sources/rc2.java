// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rc2 extends FrameLayout implements tie {
    public final u6a a;
    public final RadialProgressView b;
    public final wie c;
    public final dha d;
    public float e;
    public int f;

    public rc2(Context context, wie wieVar) {
        super(context);
        this.c = wieVar;
        this.d = new dha(wieVar);
        u6a u6aVar = new u6a(this, context);
        this.a = u6aVar;
        u6aVar.setWillNotDraw(false);
        addView(u6aVar, nqh.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, wieVar);
        this.b = radialProgressView;
        radialProgressView.setSize(nm.M(28.0f));
        radialProgressView.setProgressColor(aje.u0(aje.h1(wieVar) ? aje.Ea : aje.Tc, wieVar));
        u6aVar.addView(radialProgressView, nqh.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // tie
    public final void updateColors() {
        wie wieVar = this.c;
        try {
            this.b.setProgressColor(aje.u0(aje.h1(wieVar) ? aje.Ea : aje.Tc, wieVar));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
