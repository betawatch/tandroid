// default package

import android.text.StaticLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class lr {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) mr.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
