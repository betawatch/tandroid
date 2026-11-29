// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p5a extends FrameLayout {
    public final wqb a;
    public final TextView b;

    public p5a(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        asb.h(brb.e7, wqbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        ht2.t(textView, 1, 14.0f);
        asb.X(textView, brb.f7, wqbVar);
        textView.setGravity((nd6.a0 ? 5 : 3) | 16);
        addView(textView, dve.d(-1, -1.0f, (nd6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        asb.X(this.b, i, this.a);
    }
}
