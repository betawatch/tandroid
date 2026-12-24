// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fu9 extends LinearLayout {
    public final TextView a;

    public fu9(Context context, h8c h8cVar) {
        super(context);
        setOrientation(1);
        yg0 yg0Var = new yg0(context);
        yg0Var.setImageDrawable(new vj9(R.raw.utyan_empty, cn.M(130.0f), cn.M(130.0f)));
        addView(yg0Var, mgf.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        n9c.X(textView, l8c.u6, h8cVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, mgf.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = cn.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
