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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tq2 extends LinearLayout implements h0c {
    public final k0c a;
    public final cd7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public tq2(k0c k0cVar, Context context, boolean z) {
        super(context);
        this.a = k0cVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        cd7 cd7Var = new cd7((byte) 1);
        this.b = cd7Var;
        frameLayout.setBackground(cd7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, n6f.e(24, 24, 17));
        LinearLayout i = nu9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView j = nu9.j(i, textView, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = j;
        j.setGravity(17);
        j.setMinWidth(bm.M(20.66f));
        j.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        j.setTextSize(1, 16.0f);
        if (wi6.a0) {
            addView(j, n6f.j(13.33f, 0.0f));
            addView(i, n6f.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, n6f.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, n6f.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(i, n6f.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(j, n6f.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? bm.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.O8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? bm.o() : null);
            int i = z ? p0c.Q8 : p0c.h6;
            k0c k0cVar = this.a;
            r1c.X(textView, i, k0cVar);
            textView.setBackground(z ? p0c.Z(bm.M(10.33f), p0c.u0(p0c.O8, k0cVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // h0c
    public final void updateColors() {
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.e.setTextColor(p0c.u0(i, k0cVar));
        int u0 = p0c.u0(this.n ? p0c.Q8 : p0c.h6, k0cVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? p0c.Z(bm.M(10.33f), p0c.u0(p0c.O8, k0cVar)) : null);
        this.b.b = k0cVar != null ? k0cVar.a() : p0c.I.o();
    }
}
