// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class il2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public il2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = bm.M(4.0f);
        int i = gyb.xi;
        int v0 = gyb.v0(null, i, false);
        int i2 = gyb.zi;
        int v02 = gyb.v0(null, i2, false);
        Drawable g0 = gyb.g0(M, M, M, M, v0, v02, v02);
        ezb M2 = izb.M(i);
        ezb M3 = izb.M(i2);
        view.setBackground(g0);
        izb.j(view, g0, M2, M3, null);
        addView(view, l3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        zu2.s(textView, gyb.Bi, null, 1, 14.0f);
        addView(textView, l3f.e(-2, -2, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), TLObject.FLAG_30));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
