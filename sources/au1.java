// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class au1 extends TextView implements xue {
    public final km9 a;
    public int b;
    public boolean c;
    public final /* synthetic */ ku1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au1(ku1 ku1Var, Activity activity) {
        super(activity);
        this.d = ku1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        fwe.X(this, eve.Bi, ku1Var.getResourceProvider());
        int themedColor = ku1Var.getThemedColor(eve.xi);
        this.b = themedColor;
        km9 e = wue.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(pm.o());
        setGravity(17);
        setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (pm.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // xue
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(eve.xi);
            if (themedColor == this.b && this.c == eve.I.o()) {
                return;
            }
            Drawable background = getBackground();
            km9 km9Var = this.a;
            if (background == km9Var) {
                this.c = eve.I.o();
                eve.G1(km9Var, themedColor, false);
                eve.G1(km9Var, wue.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
