// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uv1 extends TextView implements zxb {
    public final zv9 a;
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
        izb.X(this, gyb.Bi, gw1Var.getResourceProvider());
        int themedColor = gw1Var.getThemedColor(gyb.xi);
        this.b = themedColor;
        zv9 e = yxb.e(themedColor, 16.0f);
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

    @Override // zxb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(gyb.xi);
            if (themedColor == this.b && this.c == gyb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            zv9 zv9Var = this.a;
            if (background == zv9Var) {
                this.c = gyb.I.o();
                gyb.F1(zv9Var, themedColor, false);
                gyb.F1(zv9Var, yxb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
