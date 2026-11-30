// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i5a extends FrameLayout {
    public final kqb a;
    public final TextView b;

    public i5a(Context context, kqb kqbVar) {
        super(context);
        this.a = kqbVar;
        nrb.h(pqb.e7, kqbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        ks2.t(textView, 1, 14.0f);
        nrb.X(textView, pqb.f7, kqbVar);
        textView.setGravity((sc6.a0 ? 5 : 3) | 16);
        addView(textView, que.d(-1, -1.0f, (sc6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        nrb.X(this.b, i, this.a);
    }
}
