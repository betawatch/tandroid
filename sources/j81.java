// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class j81 extends g81 {
    public final /* synthetic */ s81 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j81(s81 s81Var, Context context) {
        super(context);
        this.d = s81Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = nm.M(5.0f);
        this.a.setOnClickListener(new j1(this, (byte) 29));
    }
}
