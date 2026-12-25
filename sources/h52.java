// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h52 extends FrameLayout implements w6c {
    public final z6c a;
    public final TextView b;
    public final TextView c;

    public h52(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        setPadding(0, cn.M(42.0f), 0, cn.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.r(-1, -2, 17));
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageDrawable(new vi9(R.raw.utyan_empty, cn.M(120.0f), cn.M(120.0f)));
        linearLayout.addView(yg0Var, eff.t(v28.E1, v28.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        TextView l = hd9.l(linearLayout, textView, eff.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        linearLayout.addView(l, eff.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.s6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // w6c
    public final void updateColors() {
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.b.setTextColor(d7c.u0(i, z6cVar));
        this.c.setTextColor(d7c.u0(d7c.s6, z6cVar));
    }
}
