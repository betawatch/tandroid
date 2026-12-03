// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class h8a extends FrameLayout {
    public final rtb a;
    public final TextView b;

    public h8a(Context context, rtb rtbVar) {
        super(context);
        this.a = rtbVar;
        uub.h(wtb.e7, rtbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        wt2.t(textView, 1, 14.0f);
        uub.X(textView, wtb.f7, rtbVar);
        textView.setGravity((of6.a0 ? 5 : 3) | 16);
        addView(textView, sye.d(-1, -1.0f, (of6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        uub.X(this.b, i, this.a);
    }
}
