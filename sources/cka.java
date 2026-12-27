// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cka extends FrameLayout {
    public final bqd a;
    public final TextView b;

    public cka(Context context, bqd bqdVar) {
        super(context);
        this.a = bqdVar;
        hrd.h(fqd.Y6, bqdVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        rw2.t(textView, 1, 14.0f);
        hrd.X(textView, fqd.Z6, bqdVar);
        textView.setGravity((oo6.a0 ? 5 : 3) | 16);
        addView(textView, hyg.d(-1, -1.0f, (oo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        hrd.X(this.b, i, this.a);
    }
}
