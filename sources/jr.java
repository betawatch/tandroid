// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
