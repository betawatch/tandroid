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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bq2 extends LinearLayout implements ptb {
    public final stb a;
    public final r97 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public bq2(stb stbVar, Context context, boolean z) {
        super(context);
        this.a = stbVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        r97 r97Var = new r97((byte) 1);
        this.b = r97Var;
        frameLayout.setBackground(r97Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, sye.e(24, 24, 17));
        LinearLayout i = ep9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = op8.m(i, textView, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(pl.M(20.66f));
        m.setPadding(pl.M(6.33f), 0, pl.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (qf6.a0) {
            addView(m, sye.j(13.33f, 0.0f));
            addView(i, sye.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, sye.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, sye.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(i, sye.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, sye.j(0.0f, 13.33f));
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

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.U8));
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
            int i = z ? wtb.W8 : wtb.n6;
            stb stbVar = this.a;
            uub.X(textView, i, stbVar);
            textView.setBackground(z ? wtb.b0(pl.M(10.33f), wtb.v0(wtb.U8, stbVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // ptb
    public final void updateColors() {
        int i = wtb.G6;
        stb stbVar = this.a;
        this.e.setTextColor(wtb.v0(i, stbVar));
        int v0 = wtb.v0(this.n ? wtb.W8 : wtb.n6, stbVar);
        TextView textView = this.f;
        textView.setTextColor(v0);
        textView.setBackground(this.n ? wtb.b0(pl.M(10.33f), wtb.v0(wtb.U8, stbVar)) : null);
        this.b.b = stbVar != null ? stbVar.b() : wtb.I.o();
    }
}
