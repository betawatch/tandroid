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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hq2 extends LinearLayout implements tie {
    public final wie a;
    public final rb7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public hq2(wie wieVar, Context context, boolean z) {
        super(context);
        this.a = wieVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        rb7 rb7Var = new rb7((byte) 1);
        this.b = rb7Var;
        frameLayout.setBackground(rb7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, nqh.e(24, 24, 17));
        LinearLayout j = g59.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = g59.l(j, textView, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setGravity(17);
        l.setMinWidth(nm.M(20.66f));
        l.setPadding(nm.M(6.33f), 0, nm.M(6.33f), 0);
        l.setTextSize(1, 16.0f);
        if (ki6.a0) {
            addView(l, nqh.j(13.33f, 0.0f));
            addView(j, nqh.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, nqh.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, nqh.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, nqh.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(l, nqh.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? nm.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.O8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? nm.o() : null);
            int i = z ? aje.Q8 : aje.h6;
            wie wieVar = this.a;
            cke.X(textView, i, wieVar);
            textView.setBackground(z ? aje.Z(nm.M(10.33f), aje.u0(aje.O8, wieVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // tie
    public final void updateColors() {
        int i = aje.A6;
        wie wieVar = this.a;
        this.e.setTextColor(aje.u0(i, wieVar));
        int u0 = aje.u0(this.n ? aje.Q8 : aje.h6, wieVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? aje.Z(nm.M(10.33f), aje.u0(aje.O8, wieVar)) : null);
        this.b.b = wieVar != null ? wieVar.a() : aje.I.o();
    }
}
