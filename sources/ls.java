// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ls extends ks {
    @Override // ks, ms
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // ms
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
