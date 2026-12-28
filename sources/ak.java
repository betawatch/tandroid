// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ak extends wy7 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(Context context, wie wieVar, int[] iArr) {
        super(context, wieVar);
        this.C0 = iArr;
    }

    @Override // wy7
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? ki6.M0(2131753803, null) : i2 < 10080 ? ki6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ki6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? ki6.G(i2 / 10080, "Months", new Object[0]) : ki6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
