// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class mu1 extends TextView implements tue {
    public final rq9 a;
    public int b;
    public boolean c;
    public final /* synthetic */ wu1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu1(wu1 wu1Var, Activity activity) {
        super(activity);
        this.d = wu1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(this, ave.Bi, wu1Var.getResourceProvider());
        int themedColor = wu1Var.getThemedColor(ave.xi);
        this.b = themedColor;
        rq9 e = sue.e(themedColor, 16.0f);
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

    @Override // tue
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(ave.xi);
            if (themedColor == this.b && this.c == ave.I.o()) {
                return;
            }
            Drawable background = getBackground();
            rq9 rq9Var = this.a;
            if (background == rq9Var) {
                this.c = ave.I.o();
                ave.G1(rq9Var, themedColor, false);
                ave.G1(rq9Var, sue.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
