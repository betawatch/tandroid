// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pv1 extends TextView implements evb {
    public final fg0 a;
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
        jwb.X(this, lvb.Ji, bw1Var.getResourceProvider());
        int themedColor = bw1Var.getThemedColor(lvb.Fi);
        this.b = themedColor;
        fg0 e = dvb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(pl.o());
        setGravity(17);
        setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (pl.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // evb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(lvb.Fi);
            if (themedColor == this.b && this.c == lvb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            fg0 fg0Var = this.a;
            if (background == fg0Var) {
                this.c = lvb.I.o();
                lvb.F1(fg0Var, themedColor, false);
                lvb.F1(fg0Var, dvb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
