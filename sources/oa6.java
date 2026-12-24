// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oa6 extends FrameLayout implements e8c {
    public final p5b a;
    public final df0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ pa6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa6(pa6 pa6Var, Context context) {
        super(context);
        this.e = pa6Var;
        int i = l8c.c6;
        this.d = l8c.v0(null, i, false);
        p5b p5bVar = new p5b(context);
        this.a = p5bVar;
        p5bVar.setTextSize(16);
        p5bVar.setEllipsizeByGradient(true);
        p5bVar.setRightPadding(cn.M(68.0f));
        n9c.W(p5bVar, l8c.d5, null);
        addView(p5bVar, mgf.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        df0 df0Var = new df0(context, false);
        this.b = df0Var;
        df0Var.a.a = true;
        df0Var.setStyle(11);
        df0Var.setAvatarsTextSize(cn.M(22.0f));
        addView(df0Var, mgf.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(l8c.W(l8c.v0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        p5b p5bVar = this.a;
        p5bVar.setVisibility(8);
        super.onMeasure(i, i2);
        p5bVar.setVisibility(0);
        p5bVar.getLayoutParams().width = getMeasuredWidth();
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

    @Override // e8c
    public final void updateColors() {
        try {
            int v0 = l8c.v0(null, l8c.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                l8c.G1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
