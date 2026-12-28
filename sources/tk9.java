// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tk9 extends LinearLayout {
    public final TextView a;

    public tk9(Context context, wie wieVar) {
        super(context);
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        cg0Var.setImageDrawable(new pa9(R.raw.utyan_empty, nm.M(130.0f), nm.M(130.0f)));
        addView(cg0Var, nqh.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        cke.X(textView, aje.u6, wieVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, nqh.t(-1, -2, 7, 12, 12, 12, 24));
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
