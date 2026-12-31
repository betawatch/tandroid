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
public final class to2 extends LinearLayout implements tue {
    public final wue a;
    public final t87 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public to2(wue wueVar, Context context, boolean z) {
        super(context);
        this.a = wueVar;
        this.h = z;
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
        l.setGravity(17);
        l.setMinWidth(pm.M(20.66f));
        l.setPadding(pm.M(6.33f), 0, pm.M(6.33f), 0);
        l.setTextSize(1, 16.0f);
        if (rf6.a0) {
            addView(l, g2i.j(13.33f, 0.0f));
            addView(j, g2i.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, g2i.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, g2i.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, g2i.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(l, g2i.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? pm.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.O8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? pm.o() : null);
            int i = z ? ave.Q8 : ave.h6;
            wue wueVar = this.a;
            bwe.X(textView, i, wueVar);
            textView.setBackground(z ? ave.Z(pm.M(10.33f), ave.u0(ave.O8, wueVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // tue
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        this.e.setTextColor(ave.u0(i, wueVar));
        int u0 = ave.u0(this.n ? ave.Q8 : ave.h6, wueVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? ave.Z(pm.M(10.33f), ave.u0(ave.O8, wueVar)) : null);
        this.b.b = wueVar != null ? wueVar.a() : ave.I.o();
    }
}
