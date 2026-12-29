// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
