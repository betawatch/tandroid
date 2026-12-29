// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi implements yz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ hi(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // yz7
    public final String b(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? fj6.M0(2131753803, null) : i2 < 10080 ? fj6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? fj6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? fj6.G(i2 / 44640, "Months", new Object[0]) : fj6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? fj6.M0(2131747908, null) : i3 < 60 ? fj6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? fj6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? fj6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? fj6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? fj6.G(i3 / 44640, "Months", new Object[0]) : fj6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
