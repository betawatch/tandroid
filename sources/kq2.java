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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kq2 extends LinearLayout implements fwb {
    public final iwb a;
    public final mb7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public kq2(iwb iwbVar, Context context, boolean z) {
        super(context);
        this.a = iwbVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        mb7 mb7Var = new mb7((byte) 1);
        this.b = mb7Var;
        frameLayout.setBackground(mb7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, k1f.e(24, 24, 17));
        LinearLayout j = op9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = js8.m(j, textView, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(bm.M(20.66f));
        m.setPadding(bm.M(6.33f), 0, bm.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (kh6.a0) {
            addView(m, k1f.j(13.33f, 0.0f));
            addView(j, k1f.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, k1f.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, k1f.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, k1f.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, k1f.j(0.0f, 13.33f));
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

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.U8));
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
            int i = z ? nwb.W8 : nwb.n6;
            iwb iwbVar = this.a;
            lxb.X(textView, i, iwbVar);
            textView.setBackground(z ? nwb.b0(bm.M(10.33f), nwb.w0(nwb.U8, iwbVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // fwb
    public final void updateColors() {
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.e.setTextColor(nwb.w0(i, iwbVar));
        int w0 = nwb.w0(this.n ? nwb.W8 : nwb.n6, iwbVar);
        TextView textView = this.f;
        textView.setTextColor(w0);
        textView.setBackground(this.n ? nwb.b0(bm.M(10.33f), nwb.w0(nwb.U8, iwbVar)) : null);
        this.b.b = iwbVar != null ? iwbVar.b() : nwb.I.o();
    }
}
