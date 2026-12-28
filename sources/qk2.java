// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qk2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public qk2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = nm.M(4.0f);
        int i = aje.xi;
        int v0 = aje.v0(null, i, false);
        int i2 = aje.zi;
        int v02 = aje.v0(null, i2, false);
        Drawable h0 = aje.h0(M, M, M, M, v0, v02, v02);
        yje M2 = cke.M(i);
        yje M3 = cke.M(i2);
        view.setBackground(h0);
        cke.j(view, h0, M2, M3, null);
        addView(view, nqh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        rh4.w(textView, aje.Bi, null, 1, 14.0f);
        addView(textView, nqh.e(-2, -2, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
