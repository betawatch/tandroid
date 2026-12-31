// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hk extends vv7 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk(Context context, wue wueVar, int[] iArr) {
        super(context, wueVar);
        this.C0 = iArr;
    }

    @Override // vv7
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? rf6.M0(2131747908, null) : i2 < 60 ? rf6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? rf6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? rf6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? rf6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? rf6.G(i2 / 44640, "Months", new Object[0]) : rf6.G(i2 / 525600, "Years", new Object[0]);
    }
}
