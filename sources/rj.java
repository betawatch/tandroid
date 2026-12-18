// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rj extends s48 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(Context context, f6c f6cVar, int[] iArr) {
        super(context, f6cVar);
        this.C0 = iArr;
    }

    @Override // s48
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? on6.M0(2131747982, null) : i2 < 60 ? on6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? on6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? on6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? on6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? on6.G(i2 / 44640, "Months", new Object[0]) : on6.G(i2 / 525600, "Years", new Object[0]);
    }
}
