// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hf2 extends FrameLayout implements e8c {
    public final wga a;
    public final RadialProgressView b;
    public final h8c c;
    public final ora d;
    public float e;
    public int f;

    public hf2(Context context, h8c h8cVar) {
        super(context);
        this.c = h8cVar;
        this.d = new ora(h8cVar);
        wga wgaVar = new wga(this, context);
        this.a = wgaVar;
        wgaVar.setWillNotDraw(false);
        addView(wgaVar, mgf.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, h8cVar);
        this.b = radialProgressView;
        radialProgressView.setSize(cn.M(28.0f));
        radialProgressView.setProgressColor(l8c.u0(l8c.h1(h8cVar) ? l8c.Ea : l8c.Tc, h8cVar));
        wgaVar.addView(radialProgressView, mgf.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // e8c
    public final void updateColors() {
        h8c h8cVar = this.c;
        try {
            this.b.setProgressColor(l8c.u0(l8c.h1(h8cVar) ? l8c.Ea : l8c.Tc, h8cVar));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
