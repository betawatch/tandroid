// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gf2 extends FrameLayout implements w6c {
    public final xfa a;
    public final RadialProgressView b;
    public final z6c c;
    public final oqa d;
    public float e;
    public int f;

    public gf2(Context context, z6c z6cVar) {
        super(context);
        this.c = z6cVar;
        this.d = new oqa(z6cVar);
        xfa xfaVar = new xfa(this, context);
        this.a = xfaVar;
        xfaVar.setWillNotDraw(false);
        addView(xfaVar, eff.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, z6cVar);
        this.b = radialProgressView;
        radialProgressView.setSize(cn.M(28.0f));
        radialProgressView.setProgressColor(d7c.u0(d7c.h1(z6cVar) ? d7c.Ea : d7c.Tc, z6cVar));
        xfaVar.addView(radialProgressView, eff.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // w6c
    public final void updateColors() {
        z6c z6cVar = this.c;
        try {
            this.b.setProgressColor(d7c.u0(d7c.h1(z6cVar) ? d7c.Ea : d7c.Tc, z6cVar));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
