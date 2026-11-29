// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gc2 extends FrameLayout implements tqb {
    public final su a;
    public final RadialProgressView b;
    public final wqb c;
    public float d;
    public int e;

    public gc2(Context context, wqb wqbVar) {
        super(context);
        this.c = wqbVar;
        su suVar = new su(this, context);
        this.a = suVar;
        suVar.setWillNotDraw(false);
        addView(suVar, dve.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, wqbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(hm.L(28.0f));
        radialProgressView.setProgressColor(brb.v0(brb.g1(wqbVar) ? brb.Ka : brb.Zc, wqbVar));
        suVar.addView(radialProgressView, dve.e(32, 32, 17));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // tqb
    public final void updateColors() {
        wqb wqbVar = this.c;
        try {
            this.b.setProgressColor(brb.v0(brb.g1(wqbVar) ? brb.Ka : brb.Zc, wqbVar));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
