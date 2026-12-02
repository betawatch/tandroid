// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dc2 extends FrameLayout implements xsb {
    public final rt a;
    public final RadialProgressView b;
    public final atb c;
    public float d;
    public int e;

    public dc2(Context context, atb atbVar) {
        super(context);
        this.c = atbVar;
        rt rtVar = new rt(this, context);
        this.a = rtVar;
        rtVar.setWillNotDraw(false);
        addView(rtVar, vxe.e(36, 36, 17));
        RadialProgressView radialProgressView = new RadialProgressView(context, atbVar);
        this.b = radialProgressView;
        radialProgressView.setSize(gl.M(28.0f));
        radialProgressView.setProgressColor(etb.v0(etb.g1(atbVar) ? etb.Ka : etb.Zc, atbVar));
        rtVar.addView(radialProgressView, vxe.e(32, 32, 17));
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

    @Override // xsb
    public final void updateColors() {
        atb atbVar = this.c;
        try {
            this.b.setProgressColor(etb.v0(etb.g1(atbVar) ? etb.Ka : etb.Zc, atbVar));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
