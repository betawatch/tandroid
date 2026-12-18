// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nw1 extends TextView implements c6c {
    public final w2a a;
    public int b;
    public boolean c;
    public final /* synthetic */ zw1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw1(zw1 zw1Var, Activity activity) {
        super(activity);
        this.d = zw1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(this, j6c.Bi, zw1Var.getResourceProvider());
        int themedColor = zw1Var.getThemedColor(j6c.xi);
        this.b = themedColor;
        w2a e = b6c.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(cm.o());
        setGravity(17);
        setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (cm.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(j6c.xi);
            if (themedColor == this.b && this.c == j6c.I.o()) {
                return;
            }
            Drawable background = getBackground();
            w2a w2aVar = this.a;
            if (background == w2aVar) {
                this.c = j6c.I.o();
                j6c.F1(w2aVar, themedColor, false);
                j6c.F1(w2aVar, b6c.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
