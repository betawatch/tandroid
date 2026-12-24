// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mx1 extends TextView implements e8c {
    public final l4a a;
    public int b;
    public boolean c;
    public final /* synthetic */ yx1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mx1(yx1 yx1Var, Activity activity) {
        super(activity);
        this.d = yx1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        n9c.X(this, l8c.Bi, yx1Var.getResourceProvider());
        int themedColor = yx1Var.getThemedColor(l8c.xi);
        this.b = themedColor;
        l4a e = d8c.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(cn.o());
        setGravity(17);
        setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (cn.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(l8c.xi);
            if (themedColor == this.b && this.c == l8c.I.o()) {
                return;
            }
            Drawable background = getBackground();
            l4a l4aVar = this.a;
            if (background == l4aVar) {
                this.c = l8c.I.o();
                l8c.G1(l4aVar, themedColor, false);
                l8c.G1(l4aVar, d8c.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
