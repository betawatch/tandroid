// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mn2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public mn2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = cn.M(4.0f);
        int i = d7c.xi;
        int v0 = d7c.v0(null, i, false);
        int i2 = d7c.zi;
        int v02 = d7c.v0(null, i2, false);
        Drawable h0 = d7c.h0(M, M, M, M, v0, v02, v02);
        b8c M2 = f8c.M(i);
        b8c M3 = f8c.M(i2);
        view.setBackground(h0);
        f8c.j(view, h0, M2, M3, null);
        addView(view, eff.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        pl4.w(textView, d7c.Bi, null, 1, 14.0f);
        addView(textView, eff.e(-2, -2, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(80.0f), TLObject.FLAG_30));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
