// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qu1 extends TextView implements qrb {
    public final hf0 a;
    public int b;
    public boolean c;
    public final /* synthetic */ cv1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu1(cv1 cv1Var, Activity activity) {
        super(activity);
        this.d = cv1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        vsb.X(this, xrb.Ji, cv1Var.getResourceProvider());
        int themedColor = cv1Var.getThemedColor(xrb.Fi);
        this.b = themedColor;
        hf0 e = prb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(hl.o());
        setGravity(17);
        setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (hl.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(xrb.Fi);
            if (themedColor == this.b && this.c == xrb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            hf0 hf0Var = this.a;
            if (background == hf0Var) {
                this.c = xrb.I.o();
                xrb.F1(hf0Var, themedColor, false);
                xrb.F1(hf0Var, prb.b(themedColor), true);
                this.b = themedColor;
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
