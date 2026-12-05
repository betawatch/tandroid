// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
