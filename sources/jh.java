// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh implements ny7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ jh(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // ny7
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? ki6.M0(2131753835, null) : i2 < 10080 ? ki6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? ki6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? ki6.G(i2 / 44640, "Months", new Object[0]) : ki6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? ki6.M0(2131748018, null) : i3 < 60 ? ki6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? ki6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? ki6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? ki6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? ki6.G(i3 / 44640, "Months", new Object[0]) : ki6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
