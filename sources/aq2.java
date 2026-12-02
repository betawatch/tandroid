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
public final class aq2 extends LinearLayout implements ptb {
    public final stb a;
    public final q97 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public aq2(stb stbVar, Context context, boolean z) {
        super(context);
        this.a = stbVar;
        this.h = z;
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
        m.setGravity(17);
        m.setMinWidth(ol.M(20.66f));
        m.setPadding(ol.M(6.33f), 0, ol.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (pf6.a0) {
            addView(m, tye.j(13.33f, 0.0f));
            addView(j, tye.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, tye.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, tye.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, tye.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, tye.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? ol.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.U8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? ol.o() : null);
            int i = z ? xtb.W8 : xtb.n6;
            stb stbVar = this.a;
            vub.X(textView, i, stbVar);
            textView.setBackground(z ? xtb.b0(ol.M(10.33f), xtb.v0(xtb.U8, stbVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // ptb
    public final void updateColors() {
        int i = xtb.G6;
        stb stbVar = this.a;
        this.e.setTextColor(xtb.v0(i, stbVar));
        int v0 = xtb.v0(this.n ? xtb.W8 : xtb.n6, stbVar);
        TextView textView = this.f;
        textView.setTextColor(v0);
        textView.setBackground(this.n ? xtb.b0(ol.M(10.33f), xtb.v0(xtb.U8, stbVar)) : null);
        this.b.b = stbVar != null ? stbVar.b() : xtb.I.o();
    }
}
