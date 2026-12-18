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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class as2 extends LinearLayout implements c6c {
    public final f6c a;
    public final qh7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public as2(f6c f6cVar, Context context, boolean z) {
        super(context);
        this.a = f6cVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        qh7 qh7Var = new qh7((byte) 1);
        this.b = qh7Var;
        frameLayout.setBackground(qh7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, zdf.e(24, 24, 17));
        LinearLayout k = le9.k(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = wz8.m(k, textView, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(cm.M(20.66f));
        m.setPadding(cm.M(6.33f), 0, cm.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (on6.a0) {
            addView(m, zdf.j(13.33f, 0.0f));
            addView(k, zdf.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, zdf.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, zdf.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(k, zdf.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, zdf.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? cm.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.O8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? cm.o() : null);
            int i = z ? j6c.Q8 : j6c.h6;
            f6c f6cVar = this.a;
            m7c.X(textView, i, f6cVar);
            textView.setBackground(z ? j6c.Y(cm.M(10.33f), j6c.u0(j6c.O8, f6cVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // c6c
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.e.setTextColor(j6c.u0(i, f6cVar));
        int u0 = j6c.u0(this.n ? j6c.Q8 : j6c.h6, f6cVar);
        TextView textView = this.f;
        textView.setTextColor(u0);
        textView.setBackground(this.n ? j6c.Y(cm.M(10.33f), j6c.u0(j6c.O8, f6cVar)) : null);
        this.b.b = f6cVar != null ? f6cVar.a() : j6c.I.o();
    }
}
