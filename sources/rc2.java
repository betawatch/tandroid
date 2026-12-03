// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class rc2 extends FrameLayout implements ptb {
    public final fu a;
    public final RadialProgressView b;
    public final stb c;
    public float d;
    public int e;

    public rc2(Context context, stb stbVar) {
        super(context);
        this.c = stbVar;
        fu fuVar = new fu(this, context);
        this.a = fuVar;
        fuVar.setWillNotDraw(false);
        addView(fuVar, sye.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, stbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(pl.M(28.0f));
        radialProgressView.setProgressColor(wtb.v0(wtb.g1(stbVar) ? wtb.Ka : wtb.Zc, stbVar));
        fuVar.addView(radialProgressView, sye.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // ptb
    public final void updateColors() {
        stb stbVar = this.c;
        try {
            this.b.setProgressColor(wtb.v0(wtb.g1(stbVar) ? wtb.Ka : wtb.Zc, stbVar));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
