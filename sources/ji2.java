// default package

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ji2 extends FrameLayout {
    public final View a;
    public final TextView b;

    public ji2(Activity activity) {
        super(activity);
        View view = new View(activity);
        this.a = view;
        int M = pm.M(4.0f);
        int i = eve.xi;
        int v0 = eve.v0(null, i, false);
        int i2 = eve.zi;
        int v02 = eve.v0(null, i2, false);
        Drawable h0 = eve.h0(M, M, M, M, v0, v02, v02);
        bwe M2 = fwe.M(i);
        bwe M3 = fwe.M(i2);
        view.setBackground(h0);
        fwe.j(view, h0, M2, M3, null);
        addView(view, f2i.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        vd4.x(textView, eve.Bi, null, 1, 14.0f);
        addView(textView, f2i.e(-2, -2, 17));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), TLObject.FLAG_30));
    }

    public void setText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
