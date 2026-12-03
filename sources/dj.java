// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dj extends fv7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(Context context, stb stbVar, int[] iArr) {
        super(context, stbVar);
        this.z0 = iArr;
    }

    @Override // fv7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? pf6.M0(2131748050, null) : i2 < 60 ? pf6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? pf6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? pf6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? pf6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? pf6.G(i2 / 44640, "Months", new Object[0]) : pf6.G(i2 / 525600, "Years", new Object[0]);
    }
}
