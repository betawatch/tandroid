// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class kk extends c68 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk(Context context, krd krdVar, int[] iArr) {
        super(context, krdVar);
        this.C0 = iArr;
    }

    @Override // c68
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? qo6.M0(2131753803, null) : i2 < 10080 ? qo6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? qo6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? qo6.G(i2 / 10080, "Months", new Object[0]) : qo6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
