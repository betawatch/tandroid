// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class qj extends uz7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(Context context, k0c k0cVar, int[] iArr) {
        super(context, k0cVar);
        this.z0 = iArr;
    }

    @Override // uz7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? wi6.M0(2131747969, null) : i2 < 60 ? wi6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? wi6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? wi6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? wi6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? wi6.G(i2 / 44640, "Months", new Object[0]) : wi6.G(i2 / 525600, "Years", new Object[0]);
    }
}
