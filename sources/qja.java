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
public final class qja extends LinearLayout implements fwb {
    public final iwb a;
    public final mb7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public qja(Context context, iwb iwbVar) {
        super(context);
        this.n = true;
        this.a = iwbVar;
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
        m.setTextSize(1, 13.0f);
        TextView m2 = js8.m(j, m, k1f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (kh6.a0) {
            addView(m2, k1f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(j, k1f.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, k1f.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, k1f.t(28, 28, 19, 18, 0, 0, 0));
            addView(j, k1f.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, k1f.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.n6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // fwb
    public final void updateColors() {
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.e.setTextColor(nwb.w0(i, iwbVar));
        this.f.setTextColor(nwb.w0(nwb.y6, iwbVar));
        this.h.setTextColor(nwb.w0(nwb.n6, iwbVar));
        this.b.b = this.n && (iwbVar == null ? nwb.I.o() : iwbVar.b());
    }
}
