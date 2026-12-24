// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class c9d extends FrameLayout implements h0c {
    public final k0c a;
    public final mf0 b;
    public final TextView c;
    public final TextView d;

    public c9d(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(10.0f));
        addView(mf0Var, o6f.d(28, 28.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, o6f.d(-1, -2.0f, 23, 62.0f, 0.0f, 20.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView j = nu9.j(linearLayout, textView, o6f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2), context);
        this.d = j;
        j.setTextSize(1, 14.0f);
        linearLayout.addView(j, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        updateColors();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.t6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(58.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.c.setTextColor(p0c.u0(i, k0cVar));
        this.d.setTextColor(p0c.u0(p0c.t6, k0cVar));
    }
}
