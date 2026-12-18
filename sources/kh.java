// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh implements o48 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ kh(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // o48
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? on6.M0(2131753835, null) : i2 < 10080 ? on6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? on6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? on6.G(i2 / 44640, "Months", new Object[0]) : on6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? on6.M0(2131747982, null) : i3 < 60 ? on6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? on6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? on6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? on6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? on6.G(i3 / 44640, "Months", new Object[0]) : on6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
