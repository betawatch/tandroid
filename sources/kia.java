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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kia extends LinearLayout implements evb {
    public final hvb a;
    public final ba7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public kia(Context context, hvb hvbVar) {
        super(context);
        this.n = true;
        this.a = hvbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        ba7 ba7Var = new ba7((byte) 1);
        this.b = ba7Var;
        frameLayout.setBackground(ba7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, j0f.e(24, 24, 17));
        LinearLayout i = io9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = xq8.m(i, textView, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = xq8.m(i, m, j0f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (ag6.a0) {
            addView(m2, j0f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(i, j0f.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, j0f.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, j0f.t(28, 28, 19, 18, 0, 0, 0));
            addView(i, j0f.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, j0f.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.n6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // evb
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        this.e.setTextColor(lvb.v0(i, hvbVar));
        this.f.setTextColor(lvb.v0(lvb.y6, hvbVar));
        this.h.setTextColor(lvb.v0(lvb.n6, hvbVar));
        this.b.b = this.n && (hvbVar == null ? lvb.I.o() : hvbVar.b());
    }
}
