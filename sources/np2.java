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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class np2 extends LinearLayout implements vsb {
    public final ysb a;
    public final x87 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final boolean h;
    public boolean n;

    public np2(ysb ysbVar, Context context, boolean z) {
        super(context);
        this.a = ysbVar;
        this.h = z;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        x87 x87Var = new x87((byte) 1);
        this.b = x87Var;
        frameLayout.setBackground(x87Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, uxe.e(24, 24, 17));
        LinearLayout i = mm9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = yo8.m(i, textView, uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setGravity(17);
        m.setMinWidth(gl.M(20.66f));
        m.setPadding(gl.M(6.33f), 0, gl.M(6.33f), 0);
        m.setTextSize(1, 16.0f);
        if (ve6.a0) {
            addView(m, uxe.j(13.33f, 0.0f));
            addView(i, uxe.q(0, -2, 1.0f, 23, 20, 0, z ? 12 : 16, 0));
            addView(frameLayout, uxe.t(28, 28, 21, 0, 0, z ? 9 : 14, 0));
        } else {
            addView(frameLayout, uxe.t(28, 28, 19, z ? 9 : 14, 0, 0, 0));
            addView(i, uxe.q(0, -2, 1.0f, 23, z ? 12 : 16, 0, 20, 0));
            addView(m, uxe.j(0.0f, 13.33f));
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

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.U8));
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
            int i = z ? ctb.W8 : ctb.n6;
            ysb ysbVar = this.a;
            aub.X(textView, i, ysbVar);
            textView.setBackground(z ? ctb.b0(gl.M(10.33f), ctb.v0(ctb.U8, ysbVar)) : null);
        }
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.f;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // vsb
    public final void updateColors() {
        int i = ctb.G6;
        ysb ysbVar = this.a;
        this.e.setTextColor(ctb.v0(i, ysbVar));
        int v0 = ctb.v0(this.n ? ctb.W8 : ctb.n6, ysbVar);
        TextView textView = this.f;
        textView.setTextColor(v0);
        textView.setBackground(this.n ? ctb.b0(gl.M(10.33f), ctb.v0(ctb.U8, ysbVar)) : null);
        this.b.b = ysbVar != null ? ysbVar.b() : ctb.I.o();
    }
}
