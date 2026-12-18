// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lj extends s48 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj(Context context, f6c f6cVar, int[] iArr) {
        super(context, f6cVar);
        this.C0 = iArr;
    }

    @Override // s48
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? on6.M0(2131753835, null) : i2 < 10080 ? on6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? on6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? on6.G(i2 / 10080, "Months", new Object[0]) : on6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
