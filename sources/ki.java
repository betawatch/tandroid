// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki implements d68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ ki(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // d68
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? xo6.M0(2131753803, null) : i2 < 10080 ? xo6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? xo6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? xo6.G(i2 / 44640, "Months", new Object[0]) : xo6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? xo6.M0(2131747938, null) : i3 < 60 ? xo6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? xo6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? xo6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? xo6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? xo6.G(i3 / 44640, "Months", new Object[0]) : xo6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
