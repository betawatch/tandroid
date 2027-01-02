// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class cn2 extends FrameLayout implements xue {
    public final vf0 a;
    public final ave b;
    public final TextView c;
    public final TextView d;

    public cn2(Context context, ave aveVar) {
        super(context);
        this.b = aveVar;
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(20.0f));
        addView(vf0Var, f2i.d(72, 72.0f, 49, 0.0f, 36.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        addView(textView, f2i.d(-1, -2.0f, 49, 24.0f, 123.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        textView2.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView2, f2i.d(-1, -2.0f, 49, 32.0f, 157.0f, 32.0f, 0.0f));
        updateColors();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.t6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = eve.P0;
        vf0 vf0Var = this.a;
        sr3.a(canvas, drawable, (vf0Var.getWidth() / 2.0f) + vf0Var.getLeft(), (vf0Var.getHeight() / 2.0f) + vf0Var.getTop(), vf0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(218.0f), TLObject.FLAG_30));
    }

    public void setSubtitle(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    public void setTitle(CharSequence charSequence) {
        this.c.setText(charSequence);
    }

    @Override // xue
    public final void updateColors() {
        int i = eve.A6;
        ave aveVar = this.b;
        this.c.setTextColor(eve.u0(i, aveVar));
        this.d.setTextColor(eve.u0(eve.t6, aveVar));
    }
}
