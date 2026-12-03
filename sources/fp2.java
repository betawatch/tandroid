// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class fp2 extends FrameLayout implements otb {
    public final af0 a;
    public final rtb b;
    public final TextView c;
    public final TextView d;

    public fp2(Context context, rtb rtbVar) {
        super(context);
        this.b = rtbVar;
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var, sye.d(72, 72.0f, 49, 0.0f, 36.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        addView(textView, sye.d(-1, -2.0f, 49, 24.0f, 123.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView2, sye.d(-1, -2.0f, 49, 32.0f, 157.0f, 32.0f, 0.0f));
        updateColors();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.z6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = wtb.R0;
        af0 af0Var = this.a;
        ct3.a(canvas, drawable, (af0Var.getWidth() / 2.0f) + af0Var.getLeft(), (af0Var.getHeight() / 2.0f) + af0Var.getTop(), af0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(218.0f), TLObject.FLAG_30));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // otb
    public final void updateColors() {
        int i = wtb.G6;
        rtb rtbVar = this.b;
        this.c.setTextColor(wtb.v0(i, rtbVar));
        this.d.setTextColor(wtb.v0(wtb.z6, rtbVar));
    }
}
