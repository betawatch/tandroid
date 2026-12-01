// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class qh9 extends LinearLayout {
    public final TextView a;

    public qh9(Context context, atb atbVar) {
        super(context);
        setOrientation(1);
        ne0 ne0Var = new ne0(context);
        ne0Var.setImageDrawable(new t69(R.raw.utyan_empty, gl.M(130.0f), gl.M(130.0f)));
        addView(ne0Var, vxe.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        cub.X(textView, etb.A6, atbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, vxe.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = gl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
