// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class tda extends FrameLayout {
    public final k0c a;
    public final TextView b;

    public tda(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        r1c.h(p0c.Y6, k0cVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        xu2.r(textView, 1, 14.0f);
        r1c.X(textView, p0c.Z6, k0cVar);
        textView.setGravity((wi6.a0 ? 5 : 3) | 16);
        addView(textView, n6f.d(-1, -1.0f, (wi6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        r1c.X(this.b, i, this.a);
    }
}
