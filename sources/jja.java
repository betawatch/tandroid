// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jja extends LinearLayout implements bwb {
    public final ewb a;
    public final za7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public jja(Context context, ewb ewbVar) {
        super(context);
        this.n = true;
        this.a = ewbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        za7 za7Var = new za7((byte) 1);
        this.b = za7Var;
        frameLayout.setBackground(za7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, b1f.e(24, 24, 17));
        LinearLayout j = gp9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = zr8.m(j, textView, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = zr8.m(j, m, b1f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (jh6.a0) {
            addView(m2, b1f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, b1f.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, b1f.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, b1f.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, b1f.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, b1f.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.n6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // bwb
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.e.setTextColor(jwb.w0(i, ewbVar));
        this.f.setTextColor(jwb.w0(jwb.y6, ewbVar));
        this.h.setTextColor(jwb.w0(jwb.n6, ewbVar));
        this.b.b = this.n && (ewbVar == null ? jwb.I.o() : ewbVar.b());
    }
}
