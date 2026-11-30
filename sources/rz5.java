// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rz5 extends FrameLayout implements qrb {
    public final xpa a;
    public final jc0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ sz5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz5(sz5 sz5Var, Context context) {
        super(context);
        this.e = sz5Var;
        int i = xrb.i6;
        this.d = xrb.w0(null, i, false);
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        xpaVar.setTextSize(16);
        xpaVar.setEllipsizeByGradient(true);
        xpaVar.setRightPadding(hl.M(68.0f));
        vsb.W(xpaVar, xrb.j5, null);
        addView(xpaVar, rwe.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        jc0 jc0Var = new jc0(context, false);
        this.b = jc0Var;
        jc0Var.a.a = true;
        jc0Var.setStyle(11);
        jc0Var.setAvatarsTextSize(hl.M(22.0f));
        addView(jc0Var, rwe.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(xrb.Y(xrb.w0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        xpa xpaVar = this.a;
        xpaVar.setVisibility(8);
        super.onMeasure(i, i2);
        xpaVar.setVisibility(0);
        xpaVar.getLayoutParams().width = getMeasuredWidth();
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

    @Override // qrb
    public final void updateColors() {
        try {
            int w0 = xrb.w0(null, xrb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                xrb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
