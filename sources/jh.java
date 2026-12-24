// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh implements qz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ jh(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // qz7
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? wi6.M0(2131753835, null) : i2 < 10080 ? wi6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? wi6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? wi6.G(i2 / 44640, "Months", new Object[0]) : wi6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? wi6.M0(2131747969, null) : i3 < 60 ? wi6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? wi6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? wi6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? wi6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? wi6.G(i3 / 44640, "Months", new Object[0]) : wi6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
