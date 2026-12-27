// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fn2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public fn2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = an.M(4.0f);
        int i = fqd.xi;
        int v0 = fqd.v0(null, i, false);
        int i2 = fqd.zi;
        int v02 = fqd.v0(null, i2, false);
        Drawable h0 = fqd.h0(M, M, M, M, v0, v02, v02);
        drd M2 = hrd.M(i);
        drd M3 = hrd.M(i2);
        view.setBackground(h0);
        hrd.j(view, h0, M2, M3, null);
        addView(view, hyg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        jl4.w(textView, fqd.Bi, null, 1, 14.0f);
        addView(textView, hyg.e(-2, -2, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(80.0f), TLObject.FLAG_30));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
