// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
