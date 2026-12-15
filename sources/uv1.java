// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uv1 extends TextView implements oxb {
    public final tv9 a;
    public int b;
    public boolean c;
    public final /* synthetic */ gw1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv1(gw1 gw1Var, Activity activity) {
        super(activity);
        this.d = gw1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        xyb.X(this, vxb.Bi, gw1Var.getResourceProvider());
        int themedColor = gw1Var.getThemedColor(vxb.xi);
        this.b = themedColor;
        tv9 e = nxb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(bm.o());
        setGravity(17);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (bm.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // oxb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(vxb.xi);
            if (themedColor == this.b && this.c == vxb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            tv9 tv9Var = this.a;
            if (background == tv9Var) {
                this.c = vxb.I.o();
                vxb.F1(tv9Var, themedColor, false);
                vxb.F1(tv9Var, nxb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
