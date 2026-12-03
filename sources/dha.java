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
public final class dha extends LinearLayout implements ptb {
    public final stb a;
    public final r97 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public dha(Context context, stb stbVar) {
        super(context);
        this.n = true;
        this.a = stbVar;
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
        m.setTextSize(1, 13.0f);
        TextView m2 = op8.m(i, m, sye.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (qf6.a0) {
            addView(m2, sye.t(-2, -2, 16, 20, 0, 0, 0));
            addView(i, sye.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, sye.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, sye.t(28, 28, 19, 18, 0, 0, 0));
            addView(i, sye.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, sye.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.n6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // ptb
    public final void updateColors() {
        int i = wtb.G6;
        stb stbVar = this.a;
        this.e.setTextColor(wtb.v0(i, stbVar));
        this.f.setTextColor(wtb.v0(wtb.y6, stbVar));
        this.h.setTextColor(wtb.v0(wtb.n6, stbVar));
        this.b.b = this.n && (stbVar == null ? wtb.I.o() : stbVar.b());
    }
}
