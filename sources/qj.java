// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qj extends by7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(Context context, iwb iwbVar, int[] iArr) {
        super(context, iwbVar);
        this.z0 = iArr;
    }

    @Override // by7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? kh6.M0(2131748042, null) : i2 < 60 ? kh6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? kh6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? kh6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? kh6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? kh6.G(i2 / 44640, "Months", new Object[0]) : kh6.G(i2 / 525600, "Years", new Object[0]);
    }
}
