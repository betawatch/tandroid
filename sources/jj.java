// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jj extends ox7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jj(Context context, ewb ewbVar, int[] iArr) {
        super(context, ewbVar);
        this.z0 = iArr;
    }

    @Override // ox7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? jh6.M0(2131753835, null) : i2 < 10080 ? jh6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? jh6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? jh6.G(i2 / 10080, "Months", new Object[0]) : jh6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
