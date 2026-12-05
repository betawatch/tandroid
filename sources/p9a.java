// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class p9a extends FrameLayout {
    public final hvb a;
    public final TextView b;

    public p9a(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        jwb.h(lvb.e7, hvbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        zt2.s(textView, 1, 14.0f);
        jwb.X(textView, lvb.f7, hvbVar);
        textView.setGravity((ag6.a0 ? 5 : 3) | 16);
        addView(textView, j0f.d(-1, -1.0f, (ag6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        jwb.X(this.b, i, this.a);
    }
}
