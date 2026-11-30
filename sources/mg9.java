// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mg9 extends LinearLayout {
    public final TextView a;

    public mg9(Context context, trb trbVar) {
        super(context);
        setOrientation(1);
        de0 de0Var = new de0(context);
        de0Var.setImageDrawable(new p59(R.raw.utyan_empty, hl.M(130.0f), hl.M(130.0f)));
        addView(de0Var, rwe.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        vsb.X(textView, xrb.A6, trbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, rwe.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = hl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
