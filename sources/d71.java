// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class d71 extends a71 {
    public final /* synthetic */ l71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d71(l71 l71Var, Context context) {
        super(context);
        this.d = l71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = gl.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
