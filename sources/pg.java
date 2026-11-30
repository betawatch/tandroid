// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg implements gt7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ pg(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // gt7
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? xd6.M0(2131753834, null) : i2 < 10080 ? xd6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? xd6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? xd6.G(i2 / 44640, "Months", new Object[0]) : xd6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? xd6.M0(2131748053, null) : i3 < 60 ? xd6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? xd6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? xd6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? xd6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? xd6.G(i3 / 44640, "Months", new Object[0]) : xd6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
