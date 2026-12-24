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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class et2 extends LinearLayout implements e8c {
    public final h8c a;
    public final bj7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public et2(h8c h8cVar, Context context, boolean z) {
        super(context);
        this.a = h8cVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        bj7 bj7Var = new bj7((byte) 1);
        this.b = bj7Var;
        frameLayout.setBackground(bj7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, mgf.e(24, 24, 17));
        LinearLayout j = dg9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = dg9.l(j, textView, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setGravity(17);
        l.setMinWidth(cn.M(20.66f));
        l.setPadding(cn.M(6.33f), 0, cn.M(6.33f), 0);
        l.setTextSize(1, 16.0f);
        if (xo6.a0) {
            addView(l, mgf.j(13.33f, 0.0f));
            addView(j, mgf.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, mgf.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, mgf.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, mgf.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(l, mgf.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? cn.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.O8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? cn.o() : null);
            int i = z ? l8c.Q8 : l8c.h6;
            h8c h8cVar = this.a;
            n9c.X(textView, i, h8cVar);
            textView.setBackground(z ? l8c.Z(cn.M(10.33f), l8c.u0(l8c.O8, h8cVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // e8c
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.e.setTextColor(l8c.u0(i, h8cVar));
        int u0 = l8c.u0(this.n ? l8c.Q8 : l8c.h6, h8cVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? l8c.Z(cn.M(10.33f), l8c.u0(l8c.O8, h8cVar)) : null);
        this.b.b = h8cVar != null ? h8cVar.a() : l8c.I.o();
    }
}
