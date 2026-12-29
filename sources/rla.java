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
public final class rla extends LinearLayout implements rle {
    public final ule a;
    public final xc7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public rla(Context context, ule uleVar) {
        super(context);
        this.n = true;
        this.a = uleVar;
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
        l.setTextSize(1, 13.0f);
        TextView l2 = y69.l(j, l, euh.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = l2;
        l2.setTextSize(1, 16.0f);
        if (fj6.a0) {
            addView(l2, euh.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, euh.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, euh.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, euh.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, euh.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(l2, euh.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.h6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // rle
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        this.e.setTextColor(yle.u0(i, uleVar));
        this.f.setTextColor(yle.u0(yle.s6, uleVar));
        this.h.setTextColor(yle.u0(yle.h6, uleVar));
        this.b.b = this.n && (uleVar == null ? yle.I.o() : uleVar.a());
    }
}
