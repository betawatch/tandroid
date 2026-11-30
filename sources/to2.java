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
public final class to2 extends LinearLayout implements hqb {
    public final kqb a;
    public final u67 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public to2(kqb kqbVar, Context context, boolean z) {
        super(context);
        this.a = kqbVar;
        this.h = z;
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
        m.setGravity(17);
        m.setMinWidth(gl.M(20.66f));
        m.setPadding(gl.M(6.33f), 0, gl.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (sc6.a0) {
            addView(m, que.j(13.33f, 0.0f));
            addView(j, que.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, que.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, que.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(j, que.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, que.j(0.0f, 13.33f));
        }
        updateColors();
        setUnreadMode(true);
    }

    public final void a(int i, int i2, int i3, CharSequence charSequence, CharSequence charSequence2, boolean z) {
        this.c.setVisibility(i3 != 0 ? 0 : 8);
        this.e.setTranslationX(i3 == 0 ? gl.M(2.0f) : 0.0f);
        this.b.b(i, i2);
        this.d.setImageResource(i3);
        setTitle(charSequence);
        setValue(charSequence2);
        setUnreadMode(z);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.U8));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.h ? 44.0f : 50.0f), TLObject.FLAG_30));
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
            textView.setTypeface(z ? gl.o() : null);
            int i = z ? pqb.W8 : pqb.n6;
            kqb kqbVar = this.a;
            nrb.X(textView, i, kqbVar);
            textView.setBackground(z ? pqb.b0(gl.M(10.33f), pqb.v0(pqb.U8, kqbVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // hqb
    public final void updateColors() {
        int i = pqb.G6;
        kqb kqbVar = this.a;
        this.e.setTextColor(pqb.v0(i, kqbVar));
        int v0 = pqb.v0(this.n ? pqb.W8 : pqb.n6, kqbVar);
        TextView textView = this.f;
        textView.setTextColor(v0);
        textView.setBackground(this.n ? pqb.b0(gl.M(10.33f), pqb.v0(pqb.U8, kqbVar)) : null);
        this.b.b = kqbVar != null ? kqbVar.a() : pqb.I.o();
    }
}
