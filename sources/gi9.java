// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gi9 extends LinearLayout {
    public final TextView a;

    public gi9(Context context, stb stbVar) {
        super(context);
        setOrientation(1);
        bf0 bf0Var = new bf0(context);
        bf0Var.setImageDrawable(new l79(R.raw.utyan_empty, pl.M(130.0f), pl.M(130.0f)));
        addView(bf0Var, sye.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        uub.X(textView, wtb.A6, stbVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, sye.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = pl.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
