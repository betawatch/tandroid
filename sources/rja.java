// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rja extends FrameLayout {
    public final f6c a;
    public final TextView b;

    public rja(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        m7c.h(j6c.Y6, f6cVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        xv2.t(textView, 1, 14.0f);
        m7c.X(textView, j6c.Z6, f6cVar);
        textView.setGravity((on6.a0 ? 5 : 3) | 16);
        addView(textView, zdf.d(-1, -1.0f, (on6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        m7c.X(this.b, i, this.a);
    }
}
