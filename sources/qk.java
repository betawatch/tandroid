// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qk extends c68 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk(Context context, krd krdVar, int[] iArr) {
        super(context, krdVar);
        this.C0 = iArr;
    }

    @Override // c68
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? qo6.M0(2131747941, null) : i2 < 60 ? qo6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? qo6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? qo6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? qo6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? qo6.G(i2 / 44640, "Months", new Object[0]) : qo6.G(i2 / 525600, "Years", new Object[0]);
    }
}
