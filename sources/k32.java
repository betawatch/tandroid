// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k32 extends FrameLayout implements zxb {
    public final cyb a;
    public final TextView b;
    public final TextView c;

    public k32(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        setPadding(0, bm.M(42.0f), 0, bm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, l3f.r(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new gb9(R.raw.utyan_empty, bm.M(120.0f), bm.M(120.0f)));
        linearLayout.addView(mf0Var, l3f.t(uv7.E1, uv7.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        TextView m = ft8.m(linearLayout, textView, l3f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, l3f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.s6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // zxb
    public final void updateColors() {
        int i = gyb.A6;
        cyb cybVar = this.a;
        this.b.setTextColor(gyb.u0(i, cybVar));
        this.c.setTextColor(gyb.u0(gyb.s6, cybVar));
    }
}
