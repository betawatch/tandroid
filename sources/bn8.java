// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bn8 extends Scroller {
    public final /* synthetic */ cn8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn8(cn8 cn8Var, Context context) {
        super(context);
        this.a = cn8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.B0 ? 3 : 1));
    }
}
