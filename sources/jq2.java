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
public final class jq2 extends LinearLayout implements bwb {
    public final ewb a;
    public final za7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public jq2(ewb ewbVar, Context context, boolean z) {
        super(context);
        this.a = ewbVar;
        this.h = z;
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
        m.setGravity(17);
        m.setMinWidth(am.M(20.66f));
        m.setPadding(am.M(6.33f), 0, am.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (jh6.a0) {
            addView(m, b1f.j(13.33f, 0.0f));
            addView(j, b1f.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, b1f.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, b1f.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, b1f.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, b1f.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? am.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.U8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? am.o() : null);
            int i = z ? jwb.W8 : jwb.n6;
            ewb ewbVar = this.a;
            hxb.X(textView, i, ewbVar);
            textView.setBackground(z ? jwb.b0(am.M(10.33f), jwb.w0(jwb.U8, ewbVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // bwb
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.e.setTextColor(jwb.w0(i, ewbVar));
        int w0 = jwb.w0(this.n ? jwb.W8 : jwb.n6, ewbVar);
        TextView textView = this.f;
        textView.setTextColor(w0);
        textView.setBackground(this.n ? jwb.b0(am.M(10.33f), jwb.w0(jwb.U8, ewbVar)) : null);
        this.b.b = ewbVar != null ? ewbVar.b() : jwb.I.o();
    }
}
