// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
