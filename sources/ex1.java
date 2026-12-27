// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ex1 extends TextView implements ypd {
    public final f3a a;
    public int b;
    public boolean c;
    public final /* synthetic */ qx1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex1(qx1 qx1Var, Activity activity) {
        super(activity);
        this.d = qx1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        hrd.X(this, fqd.Bi, qx1Var.getResourceProvider());
        int themedColor = qx1Var.getThemedColor(fqd.xi);
        this.b = themedColor;
        f3a e = xpd.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(an.o());
        setGravity(17);
        setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (an.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(fqd.xi);
            if (themedColor == this.b && this.c == fqd.I.o()) {
                return;
            }
            Drawable background = getBackground();
            f3a f3aVar = this.a;
            if (background == f3aVar) {
                this.c = fqd.I.o();
                fqd.G1(f3aVar, themedColor, false);
                fqd.G1(f3aVar, xpd.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
