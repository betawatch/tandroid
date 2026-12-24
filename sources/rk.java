// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rk extends h68 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk(Context context, h8c h8cVar, int[] iArr) {
        super(context, h8cVar);
        this.C0 = iArr;
    }

    @Override // h68
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? xo6.M0(2131747938, null) : i2 < 60 ? xo6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? xo6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? xo6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? xo6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? xo6.G(i2 / 44640, "Months", new Object[0]) : xo6.G(i2 / 525600, "Years", new Object[0]);
    }
}
