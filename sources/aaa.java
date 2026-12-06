// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class aaa extends FrameLayout {
    public final nvb a;
    public final TextView b;

    public aaa(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        qwb.h(svb.e7, nvbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        gu2.s(textView, 1, 14.0f);
        qwb.X(textView, svb.f7, nvbVar);
        textView.setGravity((fg6.a0 ? 5 : 3) | 16);
        addView(textView, n0f.d(-1, -1.0f, (fg6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        qwb.X(this.b, i, this.a);
    }
}
