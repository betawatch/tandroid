// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pl9 extends LinearLayout {
    public final TextView a;

    public pl9(Context context, ayb aybVar) {
        super(context);
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        mf0Var.setImageDrawable(new eb9(R.raw.utyan_empty, bm.M(130.0f), bm.M(130.0f)));
        addView(mf0Var, j3f.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        gzb.X(textView, eyb.u6, aybVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, j3f.t(-1, -2, 7, 12, 12, 12, 24));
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
