// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gn2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public gn2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = an.M(4.0f);
        int i = ord.xi;
        int v0 = ord.v0(null, i, false);
        int i2 = ord.zi;
        int v02 = ord.v0(null, i2, false);
        Drawable h0 = ord.h0(M, M, M, M, v0, v02, v02);
        msd M2 = qsd.M(i);
        msd M3 = qsd.M(i2);
        view.setBackground(h0);
        qsd.j(view, h0, M2, M3, null);
        addView(view, tzg.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        kl4.w(textView, ord.Bi, null, 1, 14.0f);
        addView(textView, tzg.e(-2, -2, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(80.0f), TLObject.FLAG_30));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
