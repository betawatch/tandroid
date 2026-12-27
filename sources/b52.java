// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b52 extends FrameLayout implements ypd {
    public final bqd a;
    public final TextView b;
    public final TextView c;

    public b52(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        setPadding(0, an.M(42.0f), 0, an.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, hyg.r(-1, -2, 17));
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageDrawable(new qi9(R.raw.utyan_empty, an.M(120.0f), an.M(120.0f)));
        linearLayout.addView(vg0Var, hyg.t(q28.E1, q28.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        TextView l = dd9.l(linearLayout, textView, hyg.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        linearLayout.addView(l, hyg.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.s6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // ypd
    public final void updateColors() {
        int i = fqd.A6;
        bqd bqdVar = this.a;
        this.b.setTextColor(fqd.u0(i, bqdVar));
        this.c.setTextColor(fqd.u0(fqd.s6, bqdVar));
    }
}
