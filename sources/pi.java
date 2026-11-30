// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class pi extends cs7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi(Context context, kqb kqbVar, int[] iArr) {
        super(context, kqbVar);
        this.z0 = iArr;
    }

    @Override // cs7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? sc6.M0(2131753834, null) : i2 < 10080 ? sc6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? sc6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? sc6.G(i2 / 10080, "Months", new Object[0]) : sc6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
