// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c52 extends FrameLayout implements hrd {
    public final krd a;
    public final TextView b;
    public final TextView c;

    public c52(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        setPadding(0, an.M(42.0f), 0, an.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tzg.r(-1, -2, 17));
        vg0 vg0Var = new vg0(context);
        vg0Var.setImageDrawable(new qj9(R.raw.utyan_empty, an.M(120.0f), an.M(120.0f)));
        linearLayout.addView(vg0Var, tzg.t(e38.E1, e38.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = l;
        l.setTextSize(1, 14.0f);
        l.setGravity(17);
        linearLayout.addView(l, tzg.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.s6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // hrd
    public final void updateColors() {
        int i = ord.A6;
        krd krdVar = this.a;
        this.b.setTextColor(ord.u0(i, krdVar));
        this.c.setTextColor(ord.u0(ord.s6, krdVar));
    }
}
