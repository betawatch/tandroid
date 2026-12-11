// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class naa extends FrameLayout {
    public final ewb a;
    public final TextView b;

    public naa(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        hxb.h(jwb.e7, ewbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        ku2.s(textView, 1, 14.0f);
        hxb.X(textView, jwb.f7, ewbVar);
        textView.setGravity((jh6.a0 ? 5 : 3) | 16);
        addView(textView, b1f.d(-1, -1.0f, (jh6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        hxb.X(this.b, i, this.a);
    }
}
