// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class o06 extends FrameLayout implements xsb {
    public final era a;
    public final tc0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ p06 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o06(p06 p06Var, Context context) {
        super(context);
        this.e = p06Var;
        int i = etb.i6;
        this.d = etb.w0(null, i, false);
        era eraVar = new era(context);
        this.a = eraVar;
        eraVar.setTextSize(16);
        eraVar.setEllipsizeByGradient(true);
        eraVar.setRightPadding(gl.M(68.0f));
        cub.W(eraVar, etb.j5, null);
        addView(eraVar, vxe.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        tc0 tc0Var = new tc0(context, false);
        this.b = tc0Var;
        tc0Var.a.a = true;
        tc0Var.setStyle(11);
        tc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(tc0Var, vxe.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(etb.Y(etb.w0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        era eraVar = this.a;
        eraVar.setVisibility(8);
        super.onMeasure(i, i2);
        eraVar.setVisibility(0);
        eraVar.getLayoutParams().width = getMeasuredWidth();
        this.c = false;
        this.e.g();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // xsb
    public final void updateColors() {
        try {
            int w0 = etb.w0(null, etb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                etb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
