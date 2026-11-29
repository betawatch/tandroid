// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qj extends ns7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(Context context, wqb wqbVar, int[] iArr) {
        super(context, wqbVar);
        this.z0 = iArr;
    }

    @Override // ns7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? nd6.M0(2131753810, null) : i2 < 10080 ? nd6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? nd6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? nd6.G(i2 / 10080, "Months", new Object[0]) : nd6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
