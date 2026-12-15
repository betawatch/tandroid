// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class k32 extends FrameLayout implements oxb {
    public final rxb a;
    public final TextView b;
    public final TextView c;

    public k32(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        setPadding(0, bm.M(42.0f), 0, bm.M(42.0f));
        setTag(-33024);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, x2f.r(-1, -2, 17));
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new ab9(R.raw.utyan_empty, bm.M(120.0f), bm.M(120.0f)));
        linearLayout.addView(mf0Var, x2f.t(ov7.E1, ov7.E1, 17, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        TextView m = zs8.m(linearLayout, textView, x2f.t(-1, -2, 17, 32, 12, 32, 8), context);
        this.c = m;
        m.setTextSize(1, 14.0f);
        m.setGravity(17);
        linearLayout.addView(m, x2f.t(-1, -2, 17, 32, 0, 32, 0));
        updateColors();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.s6));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // oxb
    public final void updateColors() {
        int i = vxb.A6;
        rxb rxbVar = this.a;
        this.b.setTextColor(vxb.u0(i, rxbVar));
        this.c.setTextColor(vxb.u0(vxb.s6, rxbVar));
    }
}
