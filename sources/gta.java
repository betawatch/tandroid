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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gta extends LinearLayout implements ypd {
    public final bqd a;
    public final ei7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public gta(Context context, bqd bqdVar) {
        super(context);
        this.n = true;
        this.a = bqdVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        ei7 ei7Var = new ei7((byte) 1);
        this.b = ei7Var;
        frameLayout.setBackground(ei7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, hyg.e(24, 24, 17));
        LinearLayout j = dd9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = dd9.l(j, textView, hyg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setTextSize(1, 13.0f);
        TextView l2 = dd9.l(j, l, hyg.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = l2;
        l2.setTextSize(1, 16.0f);
        if (oo6.a0) {
            addView(l2, hyg.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, hyg.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, hyg.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, hyg.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, hyg.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(l2, hyg.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.s6));
        hashSet.add(Integer.valueOf(fqd.h6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.e.setTextColor(fqd.u0(i, bqdVar));
        this.f.setTextColor(fqd.u0(fqd.s6, bqdVar));
        this.h.setTextColor(fqd.u0(fqd.h6, bqdVar));
        this.b.b = this.n && (bqdVar == null ? fqd.I.o() : bqdVar.a());
    }
}
