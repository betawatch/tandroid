// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rl9 extends LinearLayout {
    public final TextView a;

    public rl9(Context context, cyb cybVar) {
        super(context);
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new gb9(R.raw.utyan_empty, bm.M(130.0f), bm.M(130.0f)));
        addView(mf0Var, l3f.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        izb.X(textView, gyb.u6, cybVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, l3f.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = bm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
