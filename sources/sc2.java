// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sc2 extends FrameLayout implements rle {
    public final p8a a;
    public final RadialProgressView b;
    public final ule c;
    public final xia d;
    public float e;
    public int f;

    public sc2(Context context, ule uleVar) {
        super(context);
        this.c = uleVar;
        this.d = new xia(uleVar);
        p8a p8aVar = new p8a(this, context);
        this.a = p8aVar;
        p8aVar.setWillNotDraw(false);
        addView(p8aVar, euh.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, uleVar);
        this.b = radialProgressView;
        radialProgressView.setSize(nm.M(28.0f));
        radialProgressView.setProgressColor(yle.u0(yle.h1(uleVar) ? yle.Ea : yle.Tc, uleVar));
        p8aVar.addView(radialProgressView, euh.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // rle
    public final void updateColors() {
        ule uleVar = this.c;
        try {
            this.b.setProgressColor(yle.u0(yle.h1(uleVar) ? yle.Ea : yle.Tc, uleVar));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
