// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kb2 extends FrameLayout implements qrb {
    public final st a;
    public final RadialProgressView b;
    public final trb c;
    public float d;
    public int e;

    public kb2(Context context, trb trbVar) {
        super(context);
        this.c = trbVar;
        st stVar = new st(this, context);
        this.a = stVar;
        stVar.setWillNotDraw(false);
        addView(stVar, rwe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, trbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(hl.M(28.0f));
        radialProgressView.setProgressColor(xrb.v0(xrb.g1(trbVar) ? xrb.Ka : xrb.Zc, trbVar));
        stVar.addView(radialProgressView, rwe.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // qrb
    public final void updateColors() {
        trb trbVar = this.c;
        try {
            this.b.setProgressColor(xrb.v0(xrb.g1(trbVar) ? xrb.Ka : xrb.Zc, trbVar));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
