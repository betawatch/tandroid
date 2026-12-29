// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uca extends FrameLayout {
    public final ule a;
    public final TextView b;

    public uca(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        ane.h(yle.Y6, uleVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        eu2.t(textView, 1, 14.0f);
        ane.X(textView, yle.Z6, uleVar);
        textView.setGravity((fj6.a0 ? 5 : 3) | 16);
        addView(textView, euh.d(-1, -1.0f, (fj6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        ane.X(this.b, i, this.a);
    }
}
