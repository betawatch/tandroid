// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fk extends c08 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk(Context context, ule uleVar, int[] iArr) {
        super(context, uleVar);
        this.C0 = iArr;
    }

    @Override // c08
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? fj6.M0(2131747908, null) : i2 < 60 ? fj6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? fj6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? fj6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? fj6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? fj6.G(i2 / 44640, "Months", new Object[0]) : fj6.G(i2 / 525600, "Years", new Object[0]);
    }
}
