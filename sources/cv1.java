// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cv1 extends TextView implements xsb {
    public final rf0 a;
    public int b;
    public boolean c;
    public final /* synthetic */ ov1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv1(ov1 ov1Var, Activity activity) {
        super(activity);
        this.d = ov1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        cub.X(this, etb.Ji, ov1Var.getResourceProvider());
        int themedColor = ov1Var.getThemedColor(etb.Fi);
        this.b = themedColor;
        rf0 e = wsb.e(themedColor, 16.0f);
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

    @Override // xsb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(etb.Fi);
            if (themedColor == this.b && this.c == etb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            rf0 rf0Var = this.a;
            if (background == rf0Var) {
                this.c = etb.I.o();
                etb.F1(rf0Var, themedColor, false);
                etb.F1(rf0Var, wsb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
