// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r71 extends o71 {
    public final /* synthetic */ z71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r71(z71 z71Var, Context context) {
        super(context);
        this.d = z71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = hm.L(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 28));
    }
}
