// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qj extends py7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(Context context, ayb aybVar, int[] iArr) {
        super(context, aybVar);
        this.z0 = iArr;
    }

    @Override // py7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? ii6.M0(2131748018, null) : i2 < 60 ? ii6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? ii6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? ii6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ii6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? ii6.G(i2 / 44640, "Months", new Object[0]) : ii6.G(i2 / 525600, "Years", new Object[0]);
    }
}
