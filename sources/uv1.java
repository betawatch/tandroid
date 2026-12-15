// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uv1 extends TextView implements vxb {
    public final wv9 a;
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
        ezb.X(this, cyb.Bi, gw1Var.getResourceProvider());
        int themedColor = gw1Var.getThemedColor(cyb.xi);
        this.b = themedColor;
        wv9 e = uxb.e(themedColor, 16.0f);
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

    @Override // vxb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(cyb.xi);
            if (themedColor == this.b && this.c == cyb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            wv9 wv9Var = this.a;
            if (background == wv9Var) {
                this.c = cyb.I.o();
                cyb.F1(wv9Var, themedColor, false);
                cyb.F1(wv9Var, uxb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
