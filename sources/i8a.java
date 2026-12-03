// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class i8a extends FrameLayout {
    public final stb a;
    public final TextView b;

    public i8a(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        uub.h(wtb.e7, stbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        zt2.s(textView, 1, 14.0f);
        uub.X(textView, wtb.f7, stbVar);
        textView.setGravity((qf6.a0 ? 5 : 3) | 16);
        addView(textView, sye.d(-1, -1.0f, (qf6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        uub.X(this.b, i, this.a);
    }
}
