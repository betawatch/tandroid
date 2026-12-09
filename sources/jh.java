// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh implements xx7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ jh(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // xx7
    public final String d(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? kh6.M0(2131753834, null) : i2 < 10080 ? kh6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? kh6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? kh6.G(i2 / 44640, "Months", new Object[0]) : kh6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? kh6.M0(2131748042, null) : i3 < 60 ? kh6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? kh6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? kh6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? kh6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? kh6.G(i3 / 44640, "Months", new Object[0]) : kh6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
