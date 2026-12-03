// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dj extends ev7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(Context context, rtb rtbVar, int[] iArr) {
        super(context, rtbVar);
        this.z0 = iArr;
    }

    @Override // ev7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? of6.M0(2131748050, null) : i2 < 60 ? of6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? of6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? of6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? of6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? of6.G(i2 / 44640, "Months", new Object[0]) : of6.G(i2 / 525600, "Years", new Object[0]);
    }
}
