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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gfa extends LinearLayout implements tue {
    public final wue a;
    public final t87 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public gfa(Context context, wue wueVar) {
        super(context);
        this.n = true;
        this.a = wueVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        t87 t87Var = new t87((byte) 1);
        this.b = t87Var;
        frameLayout.setBackground(t87Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, g2i.e(24, 24, 17));
        LinearLayout j = dd8.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = dd8.l(j, textView, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setTextSize(1, 13.0f);
        TextView l2 = dd8.l(j, l, g2i.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = l2;
        l2.setTextSize(1, 16.0f);
        if (rf6.a0) {
            addView(l2, g2i.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, g2i.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, g2i.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, g2i.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, g2i.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(l2, g2i.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.h6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // tue
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        this.e.setTextColor(ave.u0(i, wueVar));
        this.f.setTextColor(ave.u0(ave.s6, wueVar));
        this.h.setTextColor(ave.u0(ave.h6, wueVar));
        this.b.b = this.n && (wueVar == null ? ave.I.o() : wueVar.a());
    }
}
