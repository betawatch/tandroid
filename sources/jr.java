// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jr extends ir {
    @Override // ir, kr
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // kr
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
