// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qj extends oy7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(Context context, yxb yxbVar, int[] iArr) {
        super(context, yxbVar);
        this.z0 = iArr;
    }

    @Override // oy7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? hi6.M0(2131748018, null) : i2 < 60 ? hi6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? hi6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? hi6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? hi6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? hi6.G(i2 / 44640, "Months", new Object[0]) : hi6.G(i2 / 525600, "Years", new Object[0]);
    }
}
