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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class oga extends LinearLayout implements xsb {
    public final atb a;
    public final w87 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public oga(Context context, atb atbVar) {
        super(context);
        this.n = true;
        this.a = atbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        w87 w87Var = new w87((byte) 1);
        this.b = w87Var;
        frameLayout.setBackground(w87Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, vxe.e(24, 24, 17));
        LinearLayout i = nm9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = zo8.m(i, textView, vxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = zo8.m(i, m, vxe.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (ue6.a0) {
            addView(m2, vxe.t(-2, -2, 16, 20, 0, 0, 0));
            addView(i, vxe.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, vxe.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, vxe.t(28, 28, 19, 18, 0, 0, 0));
            addView(i, vxe.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, vxe.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.n6));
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

    @Override // xsb
    public final void updateColors() {
        int i = etb.G6;
        atb atbVar = this.a;
        this.e.setTextColor(etb.v0(i, atbVar));
        this.f.setTextColor(etb.v0(etb.y6, atbVar));
        this.h.setTextColor(etb.v0(etb.n6, atbVar));
        this.b.b = this.n && (atbVar == null ? etb.I.o() : atbVar.b());
    }
}
