// default package

import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataSettingsActivity b;

    public /* synthetic */ k73(DataSettingsActivity dataSettingsActivity, byte b) {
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
                dataSettingsActivity.getMediaDataController().G(true);
                break;
            case 1:
                dataSettingsActivity.X = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.q0(r9 == true ? 1 : 0);
                    break;
                }
                break;
            default:
                a71.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                k73 k73Var = new k73(dataSettingsActivity2, b2);
                gl.e3(k73Var, 100L);
                a71.b0(new g7c((Object) dataSettingsActivity2, (Object) k73Var, System.currentTimeMillis(), (byte) 1));
                break;
        }
    }
}
