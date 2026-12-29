// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rk2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public rk2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = nm.M(4.0f);
        int i = yle.xi;
        int v0 = yle.v0(null, i, false);
        int i2 = yle.zi;
        int v02 = yle.v0(null, i2, false);
        Drawable h0 = yle.h0(M, M, M, M, v0, v02, v02);
        wme M2 = ane.M(i);
        wme M3 = ane.M(i2);
        view.setBackground(h0);
        ane.j(view, h0, M2, M3, null);
        addView(view, euh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        sh4.w(textView, yle.Bi, null, 1, 14.0f);
        addView(textView, euh.e(-2, -2, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
