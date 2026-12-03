// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class kr extends jr {
    @Override // jr, lr
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // lr
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
