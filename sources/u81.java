// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u81 extends r81 {
    public final /* synthetic */ c91 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u81(c91 c91Var, Context context) {
        super(context);
        this.d = c91Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = cm.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 28));
    }
}
