// default package

import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a93 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataSettingsActivity b;

    public /* synthetic */ a93(DataSettingsActivity dataSettingsActivity, byte b) {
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
                    dataSettingsActivity.s0(r9 == true ? 1 : 0);
                    break;
                }
                break;
            default:
                x71.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                a93 a93Var = new a93(dataSettingsActivity2, b2);
                ol.e3(a93Var, 100L);
                x71.d0(new oac((Object) dataSettingsActivity2, (Object) a93Var, System.currentTimeMillis(), (byte) 1));
                break;
        }
    }
}
