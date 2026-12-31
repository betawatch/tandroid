// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class b22 extends FrameLayout implements tue {
    public final wue a;
    public final TextView b;
    public final TextView c;

    public b22(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        setPadding(0, pm.M(42.0f), 0, pm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.r(-1, -2, 17));
        wf0 wf0Var = new wf0(context);
        wf0Var.setImageDrawable(new a79(R.raw.utyan_empty, pm.M(120.0f), pm.M(120.0f)));
        linearLayout.addView(wf0Var, g2i.t(ws7.E1, ws7.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        linearLayout.addView(l, g2i.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.s6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // tue
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        this.b.setTextColor(ave.u0(i, wueVar));
        this.c.setTextColor(ave.u0(ave.s6, wueVar));
    }
}
