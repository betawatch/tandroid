// default package

import org.telegram.ui.DataSettingsActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r93 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ DataSettingsActivity b;

    public /* synthetic */ r93(DataSettingsActivity dataSettingsActivity, byte b) {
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
                dataSettingsActivity.X = true;
                if (dataSettingsActivity.a != null && (r9 = dataSettingsActivity.s) >= 0) {
                    dataSettingsActivity.t0(r9 == true ? 1 : 0);
                    break;
                }
                break;
            default:
                i81.k0 = null;
                DataSettingsActivity dataSettingsActivity2 = this.b;
                r93 r93Var = new r93(dataSettingsActivity2, b2);
                bm.h3(r93Var, 100L);
                i81.d0(new ohc((Object) dataSettingsActivity2, (Object) r93Var, System.currentTimeMillis(), (byte) 1));
                break;
        }
    }
}
