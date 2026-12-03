// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pv1 extends TextView implements otb {
    public final eg0 a;
    public int b;
    public boolean c;
    public final /* synthetic */ bw1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv1(bw1 bw1Var, Activity activity) {
        super(activity);
        this.d = bw1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        uub.X(this, wtb.Ji, bw1Var.getResourceProvider());
        int themedColor = bw1Var.getThemedColor(wtb.Fi);
        this.b = themedColor;
        eg0 e = ntb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(ol.o());
        setGravity(17);
        setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (ol.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // otb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(wtb.Fi);
            if (themedColor == this.b && this.c == wtb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            eg0 eg0Var = this.a;
            if (background == eg0Var) {
                this.c = wtb.I.o();
                wtb.F1(eg0Var, themedColor, false);
                wtb.F1(eg0Var, ntb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
