// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cla extends FrameLayout {
    public final krd a;
    public final TextView b;

    public cla(Context context, krd krdVar) {
        super(context);
        this.a = krdVar;
        qsd.h(ord.Y6, krdVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        sw2.t(textView, 1, 14.0f);
        qsd.X(textView, ord.Z6, krdVar);
        textView.setGravity((qo6.a0 ? 5 : 3) | 16);
        addView(textView, tzg.d(-1, -1.0f, (qo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        qsd.X(this.b, i, this.a);
    }
}
