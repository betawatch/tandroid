// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pv1 extends TextView implements ptb {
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
        vub.X(this, xtb.Ji, bw1Var.getResourceProvider());
        int themedColor = bw1Var.getThemedColor(xtb.Fi);
        this.b = themedColor;
        eg0 e = otb.e(themedColor, 16.0f);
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

    @Override // ptb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(xtb.Fi);
            if (themedColor == this.b && this.c == xtb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            eg0 eg0Var = this.a;
            if (background == eg0Var) {
                this.c = xtb.I.o();
                xtb.F1(eg0Var, themedColor, false);
                xtb.F1(eg0Var, otb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
