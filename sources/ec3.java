// default package

import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataSettingsActivity b;

    public /* synthetic */ ec3(DataSettingsActivity dataSettingsActivity, byte b) {
        this.a = b;
        this.b = dataSettingsActivity;
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [boolean] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r9;
        byte b = this.a;
        DataSettingsActivity dataSettingsActivity = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                dataSettingsActivity.getMediaDataController().H(true);
                break;
            case 1:
                dataSettingsActivity.a0 = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.A0(r9 == true ? 1 : 0);
                    break;
                }
                break;
            default:
                ba1.n0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                ec3 ec3Var = new ec3(dataSettingsActivity2, b2);
                cn.h3(ec3Var, 100L);
                ba1.k0(new moc((Object) dataSettingsActivity2, (Object) ec3Var, System.currentTimeMillis(), (byte) 1));
                break;
        }
    }
}
