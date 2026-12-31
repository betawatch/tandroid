// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki implements rv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ ki(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // rv7
    public final String b(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? rf6.M0(2131753803, null) : i2 < 10080 ? rf6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? rf6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? rf6.G(i2 / 44640, "Months", new Object[0]) : rf6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? rf6.M0(2131747908, null) : i3 < 60 ? rf6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? rf6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? rf6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? rf6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? rf6.G(i3 / 44640, "Months", new Object[0]) : rf6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
