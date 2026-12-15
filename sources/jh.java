// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh implements ly7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ jh(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // ly7
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? ii6.M0(2131753835, null) : i2 < 10080 ? ii6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ii6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? ii6.G(i2 / 44640, "Months", new Object[0]) : ii6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? ii6.M0(2131748018, null) : i3 < 60 ? ii6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? ii6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? ii6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? ii6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? ii6.G(i3 / 44640, "Months", new Object[0]) : ii6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
