// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qa2 extends FrameLayout implements xue {
    public final ey9 a;
    public final RadialProgressView b;
    public final ave c;
    public final d8a d;
    public float e;
    public int f;

    public qa2(Context context, ave aveVar) {
        super(context);
        this.c = aveVar;
        this.d = new d8a(aveVar);
        ey9 ey9Var = new ey9(this, context);
        this.a = ey9Var;
        ey9Var.setWillNotDraw(false);
        addView(ey9Var, f2i.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, aveVar);
        this.b = radialProgressView;
        radialProgressView.setSize(pm.M(28.0f));
        radialProgressView.setProgressColor(eve.u0(eve.h1(aveVar) ? eve.Ea : eve.Tc, aveVar));
        ey9Var.addView(radialProgressView, f2i.e(32, 32, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(44.0f), TLObject.FLAG_30));
    }

    public void setProgressVisible(boolean z) {
        this.a.setVisibility(z ? 0 : 4);
    }

    @Override // xue
    public final void updateColors() {
        ave aveVar = this.c;
        try {
            this.b.setProgressColor(eve.u0(eve.h1(aveVar) ? eve.Ea : eve.Tc, aveVar));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
