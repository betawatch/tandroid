// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p6a extends FrameLayout {
    public final trb a;
    public final TextView b;

    public p6a(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        vsb.h(xrb.e7, trbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        ls2.s(textView, 1, 14.0f);
        vsb.X(textView, xrb.f7, trbVar);
        textView.setGravity((xd6.a0 ? 5 : 3) | 16);
        addView(textView, rwe.d(-1, -1.0f, (xd6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        vsb.X(this.b, i, this.a);
    }
}
