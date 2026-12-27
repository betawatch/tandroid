// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji implements y58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ ji(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // y58
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? qo6.M0(2131753803, null) : i2 < 10080 ? qo6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? qo6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? qo6.G(i2 / 44640, "Months", new Object[0]) : qo6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? qo6.M0(2131747941, null) : i3 < 60 ? qo6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? qo6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? qo6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? qo6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? qo6.G(i3 / 44640, "Months", new Object[0]) : qo6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
