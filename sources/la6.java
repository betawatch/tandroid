// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class la6 extends FrameLayout implements w6c {
    public final q4b a;
    public final df0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ ma6 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la6(ma6 ma6Var, Context context) {
        super(context);
        this.e = ma6Var;
        int i = d7c.c6;
        this.d = d7c.v0(null, i, false);
        q4b q4bVar = new q4b(context);
        this.a = q4bVar;
        q4bVar.setTextSize(16);
        q4bVar.setEllipsizeByGradient(true);
        q4bVar.setRightPadding(cn.M(68.0f));
        f8c.W(q4bVar, d7c.d5, null);
        addView(q4bVar, eff.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        df0 df0Var = new df0(context, false);
        this.b = df0Var;
        df0Var.a.a = true;
        df0Var.setStyle(11);
        df0Var.setAvatarsTextSize(cn.M(22.0f));
        addView(df0Var, eff.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(d7c.W(d7c.v0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        q4b q4bVar = this.a;
        q4bVar.setVisibility(8);
        super.onMeasure(i, i2);
        q4bVar.setVisibility(0);
        q4bVar.getLayoutParams().width = getMeasuredWidth();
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

    @Override // w6c
    public final void updateColors() {
        try {
            int v0 = d7c.v0(null, d7c.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                d7c.G1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
