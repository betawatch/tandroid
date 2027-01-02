// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ck extends gt7 {
    public final /* synthetic */ int[] C0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(Context context, ave aveVar, int[] iArr) {
        super(context, aveVar);
        this.C0 = iArr;
    }

    @Override // gt7
    public final CharSequence d(int i) {
        int i2 = this.C0[i];
        return i2 == 0 ? md6.M0(2131753803, null) : i2 < 10080 ? md6.G(i2 / 1440, "Days", new Object[0]) : i2 < 44640 ? md6.G(i2 / 1440, "Weeks", new Object[0]) : i2 < 525600 ? md6.G(i2 / 10080, "Months", new Object[0]) : md6.G(((i2 * 5) / 31) * 1440, "Years", new Object[0]);
    }
}
