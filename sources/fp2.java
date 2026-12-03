// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class fp2 extends FrameLayout implements ptb {
    public final af0 a;
    public final stb b;
    public final TextView c;
    public final TextView d;

    public fp2(Context context, stb stbVar) {
        super(context);
        this.b = stbVar;
        af0 af0Var = new af0(context);
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(20.0f));
        addView(af0Var, tye.d(72, 72.0f, 49, 0.0f, 36.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        addView(textView, tye.d(-1, -2.0f, 49, 24.0f, 123.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView2, tye.d(-1, -2.0f, 49, 32.0f, 157.0f, 32.0f, 0.0f));
        updateColors();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.z6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = xtb.R0;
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

    @Override // ptb
    public final void updateColors() {
        int i = xtb.G6;
        stb stbVar = this.b;
        this.c.setTextColor(xtb.v0(i, stbVar));
        this.d.setTextColor(xtb.v0(xtb.z6, stbVar));
    }
}
