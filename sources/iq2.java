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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class iq2 extends LinearLayout implements rle {
    public final ule a;
    public final xc7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public iq2(ule uleVar, Context context, boolean z) {
        super(context);
        this.a = uleVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        xc7 xc7Var = new xc7((byte) 1);
        this.b = xc7Var;
        frameLayout.setBackground(xc7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, euh.e(24, 24, 17));
        LinearLayout j = y69.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView l = y69.l(j, textView, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = l;
        l.setGravity(17);
        l.setMinWidth(nm.M(20.66f));
        l.setPadding(nm.M(6.33f), 0, nm.M(6.33f), 0);
        l.setTextSize(1, 16.0f);
        if (fj6.a0) {
            addView(l, euh.j(13.33f, 0.0f));
            addView(j, euh.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, euh.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, euh.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, euh.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(l, euh.j(0.0f, 13.33f));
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

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.O8));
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
            int i = z ? yle.Q8 : yle.h6;
            ule uleVar = this.a;
            ane.X(textView, i, uleVar);
            textView.setBackground(z ? yle.Z(nm.M(10.33f), yle.u0(yle.O8, uleVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // rle
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        this.e.setTextColor(yle.u0(i, uleVar));
        int u0 = yle.u0(this.n ? yle.Q8 : yle.h6, uleVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? yle.Z(nm.M(10.33f), yle.u0(yle.O8, uleVar)) : null);
        this.b.b = uleVar != null ? uleVar.a() : yle.I.o();
    }
}
