// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
