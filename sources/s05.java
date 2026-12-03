// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class s05 extends laa {
    public final /* synthetic */ h15 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s05(h15 h15Var, Context context, int i, TL_stars.StarGift starGift, long j, n05 n05Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, n05Var, z, z2);
        this.q2 = h15Var;
    }

    @Override // laa
    public final b41 U0() {
        h15 h15Var = this.q2;
        return new b41(h15Var.c, h15Var.H0);
    }
}
