// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class aba extends FrameLayout {
    public final wie a;
    public final TextView b;

    public aba(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        cke.h(aje.Y6, wieVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        du2.t(textView, 1, 14.0f);
        cke.X(textView, aje.Z6, wieVar);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        addView(textView, nqh.d(-1, -1.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        cke.X(this.b, i, this.a);
    }
}
