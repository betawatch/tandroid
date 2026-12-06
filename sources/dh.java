// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh implements sw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ dh(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // sw7
    public final String d(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? fg6.M0(2131753834, null) : i2 < 10080 ? fg6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? fg6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? fg6.G(i2 / 44640, "Months", new Object[0]) : fg6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? fg6.M0(2131748051, null) : i3 < 60 ? fg6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? fg6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? fg6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? fg6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? fg6.G(i3 / 44640, "Months", new Object[0]) : fg6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
