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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uo2 extends LinearLayout implements qrb {
    public final trb a;
    public final w77 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public uo2(trb trbVar, Context context, boolean z) {
        super(context);
        this.a = trbVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        w77 w77Var = new w77((byte) 1);
        this.b = w77Var;
        frameLayout.setBackground(w77Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, rwe.e(24, 24, 17));
        LinearLayout i = jl9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = tn8.m(i, textView, rwe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(hl.M(20.66f));
        m.setPadding(hl.M(6.33f), 0, hl.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (xd6.a0) {
            addView(m, rwe.j(13.33f, 0.0f));
            addView(i, rwe.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, rwe.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, rwe.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(i, rwe.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, rwe.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? hl.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.U8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? hl.o() : null);
            int i = z ? xrb.W8 : xrb.n6;
            trb trbVar = this.a;
            vsb.X(textView, i, trbVar);
            textView.setBackground(z ? xrb.b0(hl.M(10.33f), xrb.v0(xrb.U8, trbVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // qrb
    public final void updateColors() {
        int i = xrb.G6;
        trb trbVar = this.a;
        this.e.setTextColor(xrb.v0(i, trbVar));
        int v0 = xrb.v0(this.n ? xrb.W8 : xrb.n6, trbVar);
        TextView textView = this.f;
        textView.setTextColor(v0);
        textView.setBackground(this.n ? xrb.b0(hl.M(10.33f), xrb.v0(xrb.U8, trbVar)) : null);
        this.b.b = trbVar != null ? trbVar.a() : xrb.I.o();
    }
}
