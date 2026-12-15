// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qj extends ry7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(Context context, cyb cybVar, int[] iArr) {
        super(context, cybVar);
        this.z0 = iArr;
    }

    @Override // ry7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? ki6.M0(2131748018, null) : i2 < 60 ? ki6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? ki6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? ki6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ki6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? ki6.G(i2 / 44640, "Months", new Object[0]) : ki6.G(i2 / 525600, "Years", new Object[0]);
    }
}
