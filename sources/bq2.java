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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bq2 extends LinearLayout implements evb {
    public final hvb a;
    public final ba7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public bq2(hvb hvbVar, Context context, boolean z) {
        super(context);
        this.a = hvbVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        ba7 ba7Var = new ba7((byte) 1);
        this.b = ba7Var;
        frameLayout.setBackground(ba7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, j0f.e(24, 24, 17));
        LinearLayout i = io9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = xq8.m(i, textView, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(pl.M(20.66f));
        m.setPadding(pl.M(6.33f), 0, pl.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (ag6.a0) {
            addView(m, j0f.j(13.33f, 0.0f));
            addView(i, j0f.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, j0f.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, j0f.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(i, j0f.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, j0f.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? pl.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.U8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? pl.o() : null);
            int i = z ? lvb.W8 : lvb.n6;
            hvb hvbVar = this.a;
            jwb.X(textView, i, hvbVar);
            textView.setBackground(z ? lvb.b0(pl.M(10.33f), lvb.v0(lvb.U8, hvbVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // evb
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        this.e.setTextColor(lvb.v0(i, hvbVar));
        int v0 = lvb.v0(this.n ? lvb.W8 : lvb.n6, hvbVar);
        TextView textView = this.f;
        textView.setTextColor(v0);
        textView.setBackground(this.n ? lvb.b0(pl.M(10.33f), lvb.v0(lvb.U8, hvbVar)) : null);
        this.b.b = hvbVar != null ? hvbVar.b() : lvb.I.o();
    }
}
