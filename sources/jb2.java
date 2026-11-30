// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jb2 extends FrameLayout implements hqb {
    public final st a;
    public final RadialProgressView b;
    public final kqb c;
    public float d;
    public int e;

    public jb2(Context context, kqb kqbVar) {
        super(context);
        this.c = kqbVar;
        st stVar = new st(this, context);
        this.a = stVar;
        stVar.setWillNotDraw(false);
        addView(stVar, que.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, kqbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        radialProgressView.setProgressColor(pqb.v0(pqb.g1(kqbVar) ? pqb.Ka : pqb.Zc, kqbVar));
        stVar.addView(radialProgressView, que.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // hqb
    public final void updateColors() {
        kqb kqbVar = this.c;
        try {
            this.b.setProgressColor(pqb.v0(pqb.g1(kqbVar) ? pqb.Ka : pqb.Zc, kqbVar));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
