// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b22 extends FrameLayout implements qrb {
    public final trb a;
    public final TextView b;
    public final TextView c;

    public b22(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        setPadding(0, hl.M(42.0f), 0, hl.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.r(-1, -2, 17));
        de0 de0Var = new de0(context);
        de0Var.setImageDrawable(new p59(R.raw.utyan_empty, hl.M(120.0f), hl.M(120.0f)));
        linearLayout.addView(de0Var, rwe.t(lq7.E1, lq7.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, rwe.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.y6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // qrb
    public final void updateColors() {
        int i = xrb.G6;
        trb trbVar = this.a;
        this.b.setTextColor(xrb.v0(i, trbVar));
        this.c.setTextColor(xrb.v0(xrb.y6, trbVar));
    }
}
