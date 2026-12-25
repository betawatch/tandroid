// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jka extends FrameLayout {
    public final z6c a;
    public final TextView b;

    public jka(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        f8c.h(d7c.Y6, z6cVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        yw2.t(textView, 1, 14.0f);
        f8c.X(textView, d7c.Z6, z6cVar);
        textView.setGravity((uo6.a0 ? 5 : 3) | 16);
        addView(textView, eff.d(-1, -1.0f, (uo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        f8c.X(this.b, i, this.a);
    }
}
