// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh implements hy7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ jh(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // hy7
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? fi6.M0(2131753835, null) : i2 < 10080 ? fi6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? fi6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? fi6.G(i2 / 44640, "Months", new Object[0]) : fi6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? fi6.M0(2131748018, null) : i3 < 60 ? fi6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? fi6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? fi6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? fi6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? fi6.G(i3 / 44640, "Months", new Object[0]) : fi6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
