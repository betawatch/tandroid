// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kk extends o58 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(Context context, bqd bqdVar, int[] iArr) {
        super(context, bqdVar);
        this.C0 = iArr;
    }

    @Override // o58
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? oo6.M0(2131753803, null) : i2 < 10080 ? oo6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? oo6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? oo6.G(i2 / 10080, "Months", new Object[0]) : oo6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
