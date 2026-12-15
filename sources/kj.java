// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kj extends ly7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(Context context, rxb rxbVar, int[] iArr) {
        super(context, rxbVar);
        this.z0 = iArr;
    }

    @Override // ly7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? fi6.M0(2131753835, null) : i2 < 10080 ? fi6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? fi6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? fi6.G(i2 / 10080, "Months", new Object[0]) : fi6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
