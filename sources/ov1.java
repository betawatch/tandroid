// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ov1 extends TextView implements tie {
    public final wu9 a;
    public int b;
    public boolean c;
    public final /* synthetic */ yv1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ov1(yv1 yv1Var, Activity activity) {
        super(activity);
        this.d = yv1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        cke.X(this, aje.Bi, yv1Var.getResourceProvider());
        int themedColor = yv1Var.getThemedColor(aje.xi);
        this.b = themedColor;
        wu9 e = sie.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(nm.o());
        setGravity(17);
        setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (nm.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // tie
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(aje.xi);
            if (themedColor == this.b && this.c == aje.I.o()) {
                return;
            }
            Drawable background = getBackground();
            wu9 wu9Var = this.a;
            if (background == wu9Var) {
                this.c = aje.I.o();
                aje.G1(wu9Var, themedColor, false);
                aje.G1(wu9Var, sie.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
