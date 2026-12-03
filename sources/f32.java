// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class f32 extends FrameLayout implements otb {
    public final rtb a;
    public final TextView b;
    public final TextView c;

    public f32(Context context, rtb rtbVar) {
        super(context);
        this.a = rtbVar;
        setPadding(0, ol.M(42.0f), 0, ol.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.r(-1, -2, 17));
        af0 af0Var = new af0(context);
        af0Var.setImageDrawable(new k79(R.raw.utyan_empty, ol.M(120.0f), ol.M(120.0f)));
        linearLayout.addView(af0Var, sye.t(ds7.E1, ds7.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        TextView m = np8.m(linearLayout, textView, sye.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, sye.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.y6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // otb
    public final void updateColors() {
        int i = wtb.G6;
        rtb rtbVar = this.a;
        this.b.setTextColor(wtb.v0(i, rtbVar));
        this.c.setTextColor(wtb.v0(wtb.y6, rtbVar));
    }
}
