// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kj extends ww7 {
    public final /* synthetic */ int[] z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(Context context, nvb nvbVar, int[] iArr) {
        super(context, nvbVar);
        this.z0 = iArr;
    }

    @Override // ww7
    public final CharSequence d(int i) {
        int i2 = this.z0[i];
        return i2 == 0 ? fg6.M0(2131748051, null) : i2 < 60 ? fg6.G(i2, "Minutes", new Object[0]) : i2 < 1440 ? fg6.G(i2 / 60, "Hours", new Object[0]) : i2 < 10080 ? fg6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? fg6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? fg6.G(i2 / 44640, "Months", new Object[0]) : fg6.G(i2 / 525600, "Years", new Object[0]);
    }
}
