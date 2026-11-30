// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qu1 extends TextView implements hqb {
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
        nrb.X(this, pqb.Ji, cv1Var.getResourceProvider());
        int themedColor = cv1Var.getThemedColor(pqb.Fi);
        this.b = themedColor;
        hf0 e = gqb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(gl.o());
        setGravity(17);
        setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (gl.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(pqb.Fi);
            if (themedColor == this.b && this.c == pqb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            hf0 hf0Var = this.a;
            if (background == hf0Var) {
                this.c = pqb.I.o();
                pqb.F1(hf0Var, themedColor, false);
                pqb.F1(hf0Var, gqb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
