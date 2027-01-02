// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gd9 extends LinearLayout {
    public final TextView a;

    public gd9(Context context, ave aveVar) {
        super(context);
        setOrientation(1);
        vf0 vf0Var = new vf0(context);
        vf0Var.setImageDrawable(new n39(R.raw.utyan_empty, pm.M(130.0f), pm.M(130.0f)));
        addView(vf0Var, f2i.t(64, 64, 17, 0, 32, 0, 0));
        TextView textView = new TextView(context);
        this.a = textView;
        fwe.X(textView, eve.u6, aveVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        addView(textView, f2i.t(-1, -2, 7, 12, 12, 12, 24));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = pm.M(250.0f);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
    }

    public void set(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
