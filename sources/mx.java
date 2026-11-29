// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.o;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mx extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public boolean c;
    public final boolean d;

    public mx(o oVar, Activity activity, boolean z) {
        super(activity);
        this.d = z;
        setTag(90);
        TextView textView = new TextView(activity);
        this.a = textView;
        te4.u(12.0f, z ? 2131746613 : 2131746614, 1, textView, null);
        textView.setGravity(17);
        textView.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        addView(textView, dve.d(-1, 34.0f, 51, 0.0f, 10.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setGravity(19);
        textView2.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
        addView(textView2, dve.d(-1, 34.0f, 51, 0.0f, 10.0f, 0.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(44.0f), TLObject.FLAG_30));
    }
}
