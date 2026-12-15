// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uv1 extends TextView implements xxb {
    public final xv9 a;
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
        gzb.X(this, eyb.Bi, gw1Var.getResourceProvider());
        int themedColor = gw1Var.getThemedColor(eyb.xi);
        this.b = themedColor;
        xv9 e = wxb.e(themedColor, 16.0f);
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

    @Override // xxb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(eyb.xi);
            if (themedColor == this.b && this.c == eyb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            xv9 xv9Var = this.a;
            if (background == xv9Var) {
                this.c = eyb.I.o();
                eyb.F1(xv9Var, themedColor, false);
                eyb.F1(xv9Var, wxb.b(themedColor), true);
                this.b = themedColor;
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
