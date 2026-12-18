// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g96 extends FrameLayout implements c6c {
    public final t3b a;
    public final de0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ h96 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g96(h96 h96Var, Context context) {
        super(context);
        this.e = h96Var;
        int i = j6c.c6;
        this.d = j6c.v0(null, i, false);
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        t3bVar.setTextSize(16);
        t3bVar.setEllipsizeByGradient(true);
        t3bVar.setRightPadding(cm.M(68.0f));
        m7c.W(t3bVar, j6c.d5, null);
        addView(t3bVar, zdf.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        de0 de0Var = new de0(context, false);
        this.b = de0Var;
        de0Var.a.a = true;
        de0Var.setStyle(11);
        de0Var.setAvatarsTextSize(cm.M(22.0f));
        addView(de0Var, zdf.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(j6c.V(j6c.v0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        t3b t3bVar = this.a;
        t3bVar.setVisibility(8);
        super.onMeasure(i, i2);
        t3bVar.setVisibility(0);
        t3bVar.getLayoutParams().width = getMeasuredWidth();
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

    @Override // c6c
    public final void updateColors() {
        try {
            int v0 = j6c.v0(null, j6c.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                j6c.F1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
