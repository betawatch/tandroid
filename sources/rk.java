// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rk extends t58 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(Context context, z6c z6cVar, int[] iArr) {
        super(context, z6cVar);
        this.C0 = iArr;
    }

    @Override // t58
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? uo6.M0(2131747941, null) : i2 < 60 ? uo6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? uo6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? uo6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? uo6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? uo6.G(i2 / 44640, "Months", new Object[0]) : uo6.G(i2 / 525600, "Years", new Object[0]);
    }
}
