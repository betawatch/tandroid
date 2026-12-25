// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki implements p58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ ki(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // p58
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? uo6.M0(2131753803, null) : i2 < 10080 ? uo6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? uo6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? uo6.G(i2 / 44640, "Months", new Object[0]) : uo6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? uo6.M0(2131747941, null) : i3 < 60 ? uo6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? uo6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? uo6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? uo6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? uo6.G(i3 / 44640, "Months", new Object[0]) : uo6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
