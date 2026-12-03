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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cha extends LinearLayout implements otb {
    public final rtb a;
    public final p97 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public cha(Context context, rtb rtbVar) {
        super(context);
        this.n = true;
        this.a = rtbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        p97 p97Var = new p97((byte) 1);
        this.b = p97Var;
        frameLayout.setBackground(p97Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, sye.e(24, 24, 17));
        LinearLayout j = cn9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = np8.m(j, textView, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = np8.m(j, m, sye.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (of6.a0) {
            addView(m2, sye.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, sye.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, sye.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, sye.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, sye.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, sye.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.n6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // otb
    public final void updateColors() {
        int i = wtb.G6;
        rtb rtbVar = this.a;
        this.e.setTextColor(wtb.v0(i, rtbVar));
        this.f.setTextColor(wtb.v0(wtb.y6, rtbVar));
        this.h.setTextColor(wtb.v0(wtb.n6, rtbVar));
        this.b.b = this.n && (rtbVar == null ? wtb.I.o() : rtbVar.b());
    }
}
