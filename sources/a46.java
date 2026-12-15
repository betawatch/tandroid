// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class a46 extends FrameLayout implements xxb {
    public final wva a;
    public final sd0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ b46 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a46(b46 b46Var, Context context) {
        super(context);
        this.e = b46Var;
        int i = eyb.c6;
        this.d = eyb.v0(null, i, false);
        wva wvaVar = new wva(context);
        this.a = wvaVar;
        wvaVar.setTextSize(16);
        wvaVar.setEllipsizeByGradient(true);
        wvaVar.setRightPadding(bm.M(68.0f));
        gzb.W(wvaVar, eyb.d5, null);
        addView(wvaVar, j3f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.a.a = true;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, j3f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(eyb.V(eyb.v0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        wva wvaVar = this.a;
        wvaVar.setVisibility(8);
        super.onMeasure(i, i2);
        wvaVar.setVisibility(0);
        wvaVar.getLayoutParams().width = getMeasuredWidth();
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

    @Override // xxb
    public final void updateColors() {
        try {
            int v0 = eyb.v0(null, eyb.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                eyb.F1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
