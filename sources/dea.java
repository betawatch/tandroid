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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dea extends LinearLayout implements hqb {
    public final kqb a;
    public final u67 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public dea(Context context, kqb kqbVar) {
        super(context);
        this.n = true;
        this.a = kqbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        u67 u67Var = new u67((byte) 1);
        this.b = u67Var;
        frameLayout.setBackground(u67Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, que.e(24, 24, 17));
        LinearLayout j = ck9.j(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = km8.m(j, textView, que.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = km8.m(j, m, que.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (sc6.a0) {
            addView(m2, que.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, que.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, que.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, que.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, que.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, que.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.n6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // hqb
    public final void updateColors() {
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.e.setTextColor(pqb.v0(i, kqbVar));
        this.f.setTextColor(pqb.v0(pqb.y6, kqbVar));
        this.h.setTextColor(pqb.v0(pqb.n6, kqbVar));
        this.b.b = this.n && (kqbVar == null ? pqb.I.o() : kqbVar.a());
    }
}
