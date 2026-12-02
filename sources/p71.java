// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class p71 extends m71 {
    public final /* synthetic */ x71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p71(x71 x71Var, Context context) {
        super(context);
        this.d = x71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = ol.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
