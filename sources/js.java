// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class js extends is {
    @Override // is, ks
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // ks
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
