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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dha extends LinearLayout implements ptb {
    public final stb a;
    public final q97 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public dha(Context context, stb stbVar) {
        super(context);
        this.n = true;
        this.a = stbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        q97 q97Var = new q97((byte) 1);
        this.b = q97Var;
        frameLayout.setBackground(q97Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, tye.e(24, 24, 17));
        LinearLayout j = dn9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = op8.m(j, textView, tye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = op8.m(j, m, tye.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (pf6.a0) {
            addView(m2, tye.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, tye.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, tye.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, tye.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, tye.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, tye.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.n6));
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

    @Override // ptb
    public final void updateColors() {
        int i = xtb.G6;
        stb stbVar = this.a;
        this.e.setTextColor(xtb.v0(i, stbVar));
        this.f.setTextColor(xtb.v0(xtb.y6, stbVar));
        this.h.setTextColor(xtb.v0(xtb.n6, stbVar));
        this.b.b = this.n && (stbVar == null ? xtb.I.o() : stbVar.b());
    }
}
