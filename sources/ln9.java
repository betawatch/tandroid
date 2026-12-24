// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ln9 extends LinearLayout {
    public final TextView a;

    public ln9(Context context, k0c k0cVar) {
        super(context);
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new cd9(R.raw.utyan_empty, bm.M(130.0f), bm.M(130.0f)));
        addView(mf0Var, o6f.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        r1c.X(textView, p0c.u6, k0cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, o6f.t(-1, -2, 7, 12, 12, 12, 24));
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
