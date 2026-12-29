// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lm9 extends LinearLayout {
    public final TextView a;

    public lm9(Context context, ule uleVar) {
        super(context);
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageDrawable(new ic9(R.raw.utyan_empty, nm.M(130.0f), nm.M(130.0f)));
        addView(cg0Var, euh.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        ane.X(textView, yle.u6, uleVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, euh.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = nm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
