// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class t7a extends FrameLayout {
    public final atb a;
    public final TextView b;

    public t7a(Context context, atb atbVar) {
        super(context);
        this.a = atbVar;
        cub.h(etb.e7, atbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        et2.s(textView, 1, 14.0f);
        cub.X(textView, etb.f7, atbVar);
        textView.setGravity((ue6.a0 ? 5 : 3) | 16);
        addView(textView, vxe.d(-1, -1.0f, (ue6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        cub.X(this.b, i, this.a);
    }
}
