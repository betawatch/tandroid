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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ct2 extends LinearLayout implements w6c {
    public final z6c a;
    public final ni7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public ct2(z6c z6cVar, Context context, boolean z) {
        super(context);
        this.a = z6cVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        ni7 ni7Var = new ni7((byte) 1);
        this.b = ni7Var;
        frameLayout.setBackground(ni7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, eff.e(24, 24, 17));
        LinearLayout j = hd9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = hd9.l(j, textView, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setGravity(17);
        l.setMinWidth(cn.M(20.66f));
        l.setPadding(cn.M(6.33f), 0, cn.M(6.33f), 0);
        l.setTextSize(1, 16.0f);
        if (uo6.a0) {
            addView(l, eff.j(13.33f, 0.0f));
            addView(j, eff.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, eff.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, eff.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, eff.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(l, eff.j(0.0f, 13.33f));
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

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.O8));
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
            int i = z ? d7c.Q8 : d7c.h6;
            z6c z6cVar = this.a;
            f8c.X(textView, i, z6cVar);
            textView.setBackground(z ? d7c.Z(cn.M(10.33f), d7c.u0(d7c.O8, z6cVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // w6c
    public final void updateColors() {
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.e.setTextColor(d7c.u0(i, z6cVar));
        int u0 = d7c.u0(this.n ? d7c.Q8 : d7c.h6, z6cVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? d7c.Z(cn.M(10.33f), d7c.u0(d7c.O8, z6cVar)) : null);
        this.b.b = z6cVar != null ? z6cVar.a() : d7c.I.o();
    }
}
