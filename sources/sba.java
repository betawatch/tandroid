// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sba extends FrameLayout {
    public final rxb a;
    public final TextView b;

    public sba(Context context, rxb rxbVar) {
        super(context);
        this.a = rxbVar;
        xyb.h(vxb.Y6, rxbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        zu2.r(textView, 1, 14.0f);
        xyb.X(textView, vxb.Z6, rxbVar);
        textView.setGravity((fi6.a0 ? 5 : 3) | 16);
        addView(textView, x2f.d(-1, -1.0f, (fi6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        xyb.X(this.b, i, this.a);
    }
}
