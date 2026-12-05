// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ej extends pw7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(Context context, hvb hvbVar, int[] iArr) {
        super(context, hvbVar);
        this.z0 = iArr;
    }

    @Override // pw7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? ag6.M0(2131748050, null) : i2 < 60 ? ag6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? ag6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? ag6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ag6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? ag6.G(i2 / 44640, "Months", new Object[0]) : ag6.G(i2 / 525600, "Years", new Object[0]);
    }
}
