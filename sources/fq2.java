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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fq2 extends LinearLayout implements kvb {
    public final nvb a;
    public final ha7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public fq2(nvb nvbVar, Context context, boolean z) {
        super(context);
        this.a = nvbVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        ha7 ha7Var = new ha7((byte) 1);
        this.b = ha7Var;
        frameLayout.setBackground(ha7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, n0f.e(24, 24, 17));
        LinearLayout j = to9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = er8.m(j, textView, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(ul.M(20.66f));
        m.setPadding(ul.M(6.33f), 0, ul.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (fg6.a0) {
            addView(m, n0f.j(13.33f, 0.0f));
            addView(j, n0f.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, n0f.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, n0f.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, n0f.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, n0f.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? ul.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.U8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setTitle(CharSequence charSequence) {
        this.e.setText(charSequence);
    }

    public void setUnreadMode(boolean z) {
        if (this.n != z) {
            this.n = z;
            float f = z ? 13.0f : 16.0f;
            TextView textView = this.f;
            textView.setTextSize(1, f);
            textView.setTypeface(z ? ul.o() : null);
            int i = z ? svb.W8 : svb.n6;
            nvb nvbVar = this.a;
            qwb.X(textView, i, nvbVar);
            textView.setBackground(z ? svb.b0(ul.M(10.33f), svb.w0(svb.U8, nvbVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // kvb
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.e.setTextColor(svb.w0(i, nvbVar));
        int w0 = svb.w0(this.n ? svb.W8 : svb.n6, nvbVar);
        TextView textView = this.f;
        textView.setTextColor(w0);
        textView.setBackground(this.n ? svb.b0(ul.M(10.33f), svb.w0(svb.U8, nvbVar)) : null);
        this.b.b = nvbVar != null ? nvbVar.b() : svb.I.o();
    }
}
