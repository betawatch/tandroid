// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
