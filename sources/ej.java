// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class ej extends fv7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(Context context, stb stbVar, int[] iArr) {
        super(context, stbVar);
        this.z0 = iArr;
    }

    @Override // fv7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? qf6.M0(2131748050, null) : i2 < 60 ? qf6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? qf6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? qf6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? qf6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? qf6.G(i2 / 44640, "Months", new Object[0]) : qf6.G(i2 / 525600, "Years", new Object[0]);
    }
}
