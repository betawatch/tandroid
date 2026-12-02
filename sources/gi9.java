// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gi9 extends LinearLayout {
    public final TextView a;

    public gi9(Context context, stb stbVar) {
        super(context);
        setOrientation(1);
        af0 af0Var = new af0(context);
        af0Var.setImageDrawable(new l79(R.raw.utyan_empty, ol.M(130.0f), ol.M(130.0f)));
        addView(af0Var, tye.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        vub.X(textView, xtb.A6, stbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, tye.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = ol.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
