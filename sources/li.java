// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class li implements ct7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;

    public /* synthetic */ li(int[] iArr, byte b) {
        this.a = b;
        this.b = iArr;
    }

    @Override // ct7
    public final String c(int i) {
        byte b = this.a;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int i2 = iArr[i];
                return i2 == 0 ? md6.M0(2131753803, null) : i2 < 10080 ? md6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? md6.G(i2 / 10080, "Weeks", new Object[0]) : i2 < 525600 ? md6.G(i2 / 44640, "Months", new Object[0]) : md6.G(i2 / 525600, "Years", new Object[0]);
            default:
                int i3 = iArr[i];
                return i3 == 0 ? md6.M0(2131747908, null) : i3 < 60 ? md6.G(i3, "Minutes", new Object[0]) : i3 < 1440 ? md6.G(i3 / 60, "Hours", new Object[0]) : i3 < 10080 ? md6.G(i3 / 1440, "Days", new Object[0]) : i3 < 44640 ? md6.G(i3 / 10080, "Weeks", new Object[0]) : i3 < 525600 ? md6.G(i3 / 44640, "Months", new Object[0]) : md6.G(i3 / 525600, "Years", new Object[0]);
        }
    }
}
