// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class u6a extends FrameLayout {
    public final wue a;
    public final TextView b;

    public u6a(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        bwe.h(ave.Y6, wueVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        os2.t(textView, 1, 14.0f);
        bwe.X(textView, ave.Z6, wueVar);
        textView.setGravity((rf6.a0 ? 5 : 3) | 16);
        addView(textView, g2i.d(-1, -1.0f, (rf6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        bwe.X(this.b, i, this.a);
    }
}
