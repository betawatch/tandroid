// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kj extends by7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(Context context, iwb iwbVar, int[] iArr) {
        super(context, iwbVar);
        this.z0 = iArr;
    }

    @Override // by7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? kh6.M0(2131753834, null) : i2 < 10080 ? kh6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? kh6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? kh6.G(i2 / 10080, "Months", new Object[0]) : kh6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
