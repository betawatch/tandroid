// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pf9 extends LinearLayout {
    public final TextView a;

    public pf9(Context context, wqb wqbVar) {
        super(context);
        setOrientation(1);
        df0 df0Var = new df0(context);
        df0Var.setImageDrawable(new q49(R.raw.utyan_empty, hm.L(130.0f), hm.L(130.0f)));
        addView(df0Var, dve.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        asb.X(textView, brb.A6, wqbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, dve.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = hm.L(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
