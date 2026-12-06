// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class pr extends or {
    @Override // or, qr
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // qr
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
