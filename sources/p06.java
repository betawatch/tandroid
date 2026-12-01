// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p06 extends FrameLayout implements vsb {
    public final dra a;
    public final tc0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ q06 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p06(q06 q06Var, Context context) {
        super(context);
        this.e = q06Var;
        int i = ctb.i6;
        this.d = ctb.w0(null, i, false);
        dra draVar = new dra(context);
        this.a = draVar;
        draVar.setTextSize(16);
        draVar.setEllipsizeByGradient(true);
        draVar.setRightPadding(gl.M(68.0f));
        aub.W(draVar, ctb.j5, null);
        addView(draVar, uxe.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        tc0 tc0Var = new tc0(context, false);
        this.b = tc0Var;
        tc0Var.a.a = true;
        tc0Var.setStyle(11);
        tc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(tc0Var, uxe.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(ctb.Y(ctb.w0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        dra draVar = this.a;
        draVar.setVisibility(8);
        super.onMeasure(i, i2);
        draVar.setVisibility(0);
        draVar.getLayoutParams().width = getMeasuredWidth();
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

    @Override // vsb
    public final void updateColors() {
        try {
            int w0 = ctb.w0(null, ctb.i6, false);
            if (w0 != this.d) {
                this.d = w0;
                ctb.F1(getBackground(), w0, true);
                invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
