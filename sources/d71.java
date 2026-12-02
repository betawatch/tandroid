// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
