// default package

import android.content.Context;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s61 extends p61 {
    public final /* synthetic */ a71 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s61(a71 a71Var, Context context) {
        super(context);
        this.d = a71Var;
        ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).topMargin = hl.M(5.0f);
        this.a.setOnClickListener(new k1(this, (byte) 27));
    }
}
