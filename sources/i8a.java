// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class i8a extends FrameLayout {
    public final stb a;
    public final TextView b;

    public i8a(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        vub.h(xtb.e7, stbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        wt2.t(textView, 1, 14.0f);
        vub.X(textView, xtb.f7, stbVar);
        textView.setGravity((pf6.a0 ? 5 : 3) | 16);
        addView(textView, tye.d(-1, -1.0f, (pf6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        vub.X(this.b, i, this.a);
    }
}
