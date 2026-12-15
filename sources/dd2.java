// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dd2 extends FrameLayout implements xxb {
    public final n7a a;
    public final RadialProgressView b;
    public final ayb c;
    public final yha d;
    public float e;
    public int f;

    public dd2(Context context, ayb aybVar) {
        super(context);
        this.c = aybVar;
        this.d = new yha(aybVar);
        n7a n7aVar = new n7a(this, context);
        this.a = n7aVar;
        n7aVar.setWillNotDraw(false);
        addView(n7aVar, j3f.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, aybVar);
        this.b = radialProgressView;
        radialProgressView.setSize(bm.M(28.0f));
        radialProgressView.setProgressColor(eyb.u0(eyb.g1(aybVar) ? eyb.Ea : eyb.Tc, aybVar));
        n7aVar.addView(radialProgressView, j3f.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // xxb
    public final void updateColors() {
        ayb aybVar = this.c;
        try {
            this.b.setProgressColor(eyb.u0(eyb.g1(aybVar) ? eyb.Ea : eyb.Tc, aybVar));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
