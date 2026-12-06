// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uv1 extends TextView implements kvb {
    public final kg0 a;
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
        qwb.X(this, svb.Hi, gw1Var.getResourceProvider());
        int themedColor = gw1Var.getThemedColor(svb.Di);
        this.b = themedColor;
        kg0 e = jvb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(ul.o());
        setGravity(17);
        setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (ul.q.x * 0.45f)), TLObject.FLAG_31), i2);
    }

    @Override // kvb
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(svb.Di);
            if (themedColor == this.b && this.c == svb.I.o()) {
                return;
            }
            Drawable background = getBackground();
            kg0 kg0Var = this.a;
            if (background == kg0Var) {
                this.c = svb.I.o();
                svb.H1(kg0Var, themedColor, false);
                svb.H1(kg0Var, jvb.b(themedColor), true);
                this.b = themedColor;
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
